/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under
 * the terms of the GNU Lesser General Public License as published by the Free
 * Software Foundation; either version 2.1 of the License, or (at your option)
 * any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS
 * FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public License for more
 * details.
 */

package ir.sain.cmsimporter.internal.sbu;

import com.liferay.asset.display.page.model.AssetDisplayPageEntry;
import com.liferay.asset.kernel.model.AssetVocabulary;
import com.liferay.document.library.kernel.util.DLUtil;
import com.liferay.dynamic.data.mapping.model.DDMStructure;
import com.liferay.dynamic.data.mapping.model.DDMTemplate;
import com.liferay.dynamic.data.mapping.service.DDMStructureLocalService;
import com.liferay.dynamic.data.mapping.service.DDMTemplateLocalService;
import com.liferay.layout.page.template.model.LayoutPageTemplateEntry;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.repository.model.FileEntry;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextFactory;
import com.liferay.portal.kernel.util.LocaleUtil;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.xml.Document;
import com.liferay.portal.kernel.xml.SAXReaderUtil;

import ir.sain.cmsimporter.constants.ConvertSettingConstants;
import ir.sain.cmsimporter.convert.ConvertProcess;
import ir.sain.cmsimporter.finders.SBUFinder;
import ir.sain.cmsimporter.finders.SBUFinderUtils;
import ir.sain.cmsimporter.model.CategoryMap;
import ir.sain.cmsimporter.model.DocumentMap;
import ir.sain.cmsimporter.model.JournalMap;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.service.CategoryMapLocalService;
import ir.sain.cmsimporter.service.ConvertSettingLocalService;
import ir.sain.cmsimporter.service.DocumentMapLocalService;
import ir.sain.cmsimporter.service.JournalMapLocalService;
import ir.sain.cmsimporter.util.JournalUtil;
import ir.sain.cmsimporter.util.impl.BaseConvertProcess;

import java.net.URLDecoder;
import java.net.URLEncoder;

import java.sql.SQLException;

import java.util.*;

import javax.servlet.http.HttpServletRequest;

import net.htmlparser.jericho.*;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

/**
 * @author Nader Jafari
 */
@Component(
	immediate = true,
	property = {
		"cms.importer.source.organization.key=" + SBUSourceOrganizationService.KEY,
		"cms.importer.convert.resource.key=" + SBUNewsConvert.KEY
	},
	service = ConvertProcess.class
)
public class SBUNewsConvert extends BaseConvertProcess {

	public static final String KEY = "news";

	@Override
	public String getConfigurationMVCRenderCommand() {
		return null;
	}

	public String getKey() {
		return KEY;
	}

	@Override
	public boolean isEnabled() {
		return true;
	}

	@Override
	protected void doConvert(
			OrganizationMap organizationMap,
			HttpServletRequest httpServletRequest)
		throws Exception {

		_organizationMap = organizationMap;
		_sbuFinder = _sbuFinderUtils.getFinder();

		String rootFolderName = _organizationMap.getSrcURL();

		ServiceContext categoryMapServiceContext =
			ServiceContextFactory.getInstance(
				CategoryMap.class.getName(), httpServletRequest);

		ServiceContext journalMapServiceContext =
			ServiceContextFactory.getInstance(
				JournalMap.class.getName(), httpServletRequest);

		ServiceContext pageTemplateServiceContext =
			ServiceContextFactory.getInstance(
				LayoutPageTemplateEntry.class.getName(), httpServletRequest);

		ServiceContext assetDisplayPageEntryServiceContext =
			ServiceContextFactory.getInstance(
				AssetDisplayPageEntry.class.getName(), httpServletRequest);

		convertCategories(categoryMapServiceContext);
		convertNews(
			rootFolderName, journalMapServiceContext,
			pageTemplateServiceContext, assetDisplayPageEntryServiceContext);
	}

	@Override
	protected void revertConvert(OrganizationMap organizationMap, HttpServletRequest httpServletRequest) throws Exception {
		_log.error("Not implemented");

	}

	@Reference(unbind = "-")
	protected void setCategoryMapLocalService(
		CategoryMapLocalService categoryMapLocalService) {

		_categoryMapLocalService = categoryMapLocalService;
	}

	@Reference(unbind = "-")
	protected void setJournalMapLocalService(
		JournalMapLocalService journalMapLocalService) {

		_journalMapLocalService = journalMapLocalService;
	}

	private void convertCategories(ServiceContext serviceContext)
		throws ClassNotFoundException, PortalException, SQLException {

		convertNewsCategories(serviceContext);
		convertNewsResourceCategories(serviceContext);
	}

	private void convertNews(
			String rootFolderName, ServiceContext serviceContext,
			ServiceContext pageTemplateServiceContext,
			ServiceContext assetDisplayPageEntryServiceContext)
		throws ClassNotFoundException, SQLException {

		int counter = 0;
		int total = _sbuFinder.countUserDataByListId(getNewsListId());
		System.out.println("total = " + total);

		for (int i = 0; i < total; i += _DEFAULT_DELTA) {
			/*if (counter > 10)
			    break;*/
			int start = i - 1;

			if (i == 0) {
				start = i;
			}

			List<HashMap> newsList = _sbuFinder.getUserDataByListId(
				getNewsListId(), "tp_Created", start, _DEFAULT_DELTA);

			for (HashMap news : newsList) {
				/* if (counter > 10)
				     break;*/

				counter++;

				System.out.println("counter = " + counter);

				String pageId = (String)news.get("tp_DocId");
				String content = (String)news.get("ntext2");

				if (Validator.isNull(content)) {
					continue;
				}

				String title = (String)news.get("nvarchar1");
				String categoryContent = (String)news.get("nvarchar3");

				String tagContent = (String)news.get("nvarchar6");

				Integer categoryTpIDObject = (Integer)news.get("int2");
				int categoryTpID = 0;

				if (Validator.isNotNull(categoryTpIDObject)) {
					categoryTpID = categoryTpIDObject;
				}

				String[] tagsName = null;

				if (Validator.isNotNull(tagContent)) {
					tagContent = tagContent.replace("&", "");
					tagContent = tagContent.replace("'", "");
					tagContent = tagContent.replace("@", "");
					tagContent = tagContent.replace("\\", "");
					tagContent = tagContent.replace("]", "");
					tagContent = tagContent.replace("}", "");
					tagContent = tagContent.replace(":", "");

					//                    tagContent = tagContent.replace(",", "");

					tagContent = tagContent.replace("=", "");
					tagContent = tagContent.replace(">", "");
					tagContent = tagContent.replace("/", "");
					tagContent = tagContent.replace("<", "");
					tagContent = tagContent.replace(";", "");
					tagContent = tagContent.replace("/", "");
					tagContent = tagContent.replace("*", "");
					tagContent = tagContent.replace("~", "");
					tagContent = tagContent.replace(".", "");
					tagContent = tagContent.replace("-", "");
					tagContent = tagContent.replace("%", "");
					tagContent = tagContent.replace("{", "");
					tagContent = tagContent.replace("|", "");
					tagContent = tagContent.replace("#", "");
					tagContent = tagContent.replace("`", "");
					tagContent = tagContent.replace("?", "");
					tagContent = tagContent.replace("؟", "");
					tagContent = tagContent.replace("[", "");
					tagContent = tagContent.replace("•", "");
					tagContent = tagContent.replace("\n", "");
					tagContent = tagContent.replace("\r", "");
					tagContent = tagContent.replace("\"", "");
					tagContent = tagContent.replace("\uF0DB", "");

					tagsName = tagContent.split(",");

					for (int tag_i = 0; tag_i < tagsName.length; tag_i++) {
						if (tagsName[tag_i].length() > 75) {
							tagsName[tag_i] = tagsName[tag_i].substring(0, 74);
						}

						tagsName[tag_i] = URLEncoder.encode(tagsName[tag_i]);

						tagsName[tag_i] = URLDecoder.decode(tagsName[tag_i]);
					}
				}

				serviceContext.setAssetTagNames(tagsName);

				long[] assetCategory = getAssetCategoryId(
					_organizationMap.getSrcGroupId(), categoryTpID,
					categoryContent);

				serviceContext.setAssetCategoryIds(assetCategory);

				Date timeCreated = (Date)news.get("tp_Created");
				Date timeLastModified = (Date)news.get("tp_Modified");

				Date defaultDate = new Date();

				Date createDate;
				Date modifiedDate;
				Date displayDate;

				try {
					createDate = timeCreated;
					modifiedDate = timeLastModified;
					displayDate = modifiedDate;
				}
				catch (Exception e) {
					createDate = defaultDate;
					modifiedDate = defaultDate;
					displayDate = defaultDate;
				}

				//                String docId = (String) news.get("tp_DocId");
				//                DocumentMap documentMap = _documentMapLocalService.getFirstDocumentMapBySF(docId);

				content = replaceOldLinks(content);
				convertWebPart(
					content, title, title, createDate, modifiedDate,
					displayDate, pageId, rootFolderName, serviceContext,
					pageTemplateServiceContext,
					assetDisplayPageEntryServiceContext);
			}
		}
	}

	private void convertNewsCategories(ServiceContext serviceContext)
		throws ClassNotFoundException, PortalException, SQLException {

		List<HashMap> hashMapList = _sbuFinder.getListCategories(
			getNewsListId());

		for (HashMap hashMap : hashMapList) {
			String title = (String)hashMap.get("nvarchar3");
			String srcGroupId = _organizationMap.getSrcGroupId();
			long desGroupId = _organizationMap.getDesGroupId();
			AssetVocabulary assetVocabulary =
				_categoryMapLocalService.addOrFetchVocabulary(
					desGroupId, getVocabularyNews(), serviceContext);

			//            _categoryMapLocalService.addCategoryMap(srcGroupId, desGroupId, 0, getVocabularyNews(), title, assetVocabulary.getVocabularyId(), serviceContext);

		}
	}

	private void convertNewsResourceCategories(ServiceContext serviceContext)
		throws ClassNotFoundException, PortalException, SQLException {

		List<HashMap> newsResource = _sbuFinder.getUserDataByListId(
			getNewsResourceListId(), "tp_Created", -1, 0);

		for (HashMap resource : newsResource) {
			String title = (String)resource.get("nvarchar1");
			String srcGroupId = _organizationMap.getSrcGroupId();
			int srcTpID = (int)resource.get("tp_ID");
			long desGroupId = _organizationMap.getDesGroupId();
			AssetVocabulary assetVocabulary =
				_categoryMapLocalService.addOrFetchVocabulary(
					desGroupId, getVocabularyNewsResource(), serviceContext);

			//            _categoryMapLocalService.addCategoryMap(srcGroupId, desGroupId, srcTpID, getVocabularyNewsResource(), title, assetVocabulary.getVocabularyId(), serviceContext);

		}
	}

	private void convertWebPart(
		String content, String title, String description, Date createDate,
		Date modifiedDate, Date displayDate, String pageId,
		String rootFolderName, ServiceContext serviceContext,
		ServiceContext pageTemplateServiceContext,
		ServiceContext assetDisplayPageEntryServiceContext) {

		Locale defaultLocale = LocaleUtil.getDefault();
		Document document = SAXReaderUtil.createDocument();

		com.liferay.portal.kernel.xml.Element rootElement =
			JournalUtil.getRootElement(
				document, new String[] {getLanguageId(defaultLocale), "fa_IR"});
		HashMap<String, String> fieldValues = new HashMap<>();

		fieldValues.put(getLanguageId(defaultLocale), content);
		JournalUtil.addDynamicElementElement(
			rootElement, getFieldName(), getFieldDataType(),
			getFieldIndexType(), "dhpe", fieldValues);

		String enCodeTitle = URLEncoder.encode(title);

		/*while (true){
		    String enCodeTitle = URLEncoder.encode(title);
		    if (enCodeTitle.length() > 254) {
		        title = stringCut(title);
		    }else{
		        break;
		    }
		}*/

		Map<Locale, String> titleMap = getMap(defaultLocale, title);
		Map<Locale, String> descriptionMap = getMap(defaultLocale, description);

		try {
			JournalMap journalMap = _journalMapLocalService.addJournalMap(
				_organizationMap.getSrcGroupId(), pageId, KEY,
				_organizationMap.getDesGroupId(), null, null, titleMap,
				descriptionMap, document.asXML(), getStructureKey(),
				getTemplateKey(), getStructureId(), createDate, modifiedDate,
				displayDate, rootFolderName, serviceContext,
				pageTemplateServiceContext,
				assetDisplayPageEntryServiceContext);

			if (journalMap != null) {
				System.out.println(
					" **** convert successfully journalMap by id  " +
						journalMap.getJournalMapId() + "  **** ");
			}
			else {
				countNullJournal++;
				System.err.println("count null journal : " + countNullJournal);
			}
		}
		catch (Exception e) {
			System.err.println(e.getMessage());
		}
	}

	private long[] getAssetCategoryId(
		String srcGroupId, long srcTpID, String title) {

		CategoryMap newsCategory =
			_categoryMapLocalService.getCategoryMapBySG_V_T(
				srcGroupId, getVocabularyNews(), title);
		long assetNewsCategory = 0;
		long assetNewsResourceCategory = 0;

		if (Validator.isNotNull(newsCategory)) {
			assetNewsCategory = newsCategory.getDesCategoryId();
		}

		CategoryMap newsResourceCategory =
			_categoryMapLocalService.getCategoryMapBySG_STP_V(
				srcGroupId, srcTpID, getVocabularyNewsResource());

		if (Validator.isNotNull(newsResourceCategory)) {
			assetNewsResourceCategory = newsResourceCategory.getDesCategoryId();
		}

		if ((assetNewsCategory > 0) && (assetNewsResourceCategory > 0)) {
			return new long[] {assetNewsCategory, assetNewsResourceCategory};
		}

		if (assetNewsCategory > 0) {
			return new long[] {assetNewsCategory};
		}

		return new long[] {assetNewsResourceCategory};
	}

	private String getFieldDataType() {
		return _convertSettingLocalService.getSetting(
			ConvertSettingConstants.NEWS_SETTING,
			ConvertSettingConstants.NEWS_FIELD_DATA_TYPE, "text-area");
	}

	private String getFieldIndexType() {
		return _convertSettingLocalService.getSetting(
			ConvertSettingConstants.NEWS_SETTING,
			ConvertSettingConstants.NEWS_FIELD_INDEX_TYPE, "text");
	}

	private String getFieldName() {
		return _convertSettingLocalService.getSetting(
			ConvertSettingConstants.NEWS_SETTING,
			ConvertSettingConstants.NEWS_FIELD_NAME, "content");
	}

	private String getLanguageId(Locale locale) {
		return LocaleUtil.toLanguageId(locale);
	}

	private String getLiferayFileLink(String src) throws PortalException {
		src = URLDecoder.decode(src);

		if (src.startsWith("http://") || src.startsWith("https://")) {
			return null;
		}

		DocumentMap documentMap =
			_documentMapLocalService.getDocumentMapBySrcUrl(src);

		if (Validator.isNull(documentMap)) {
			System.err.println("not found file link");

			return null;
		}

		long fileEntryId = documentMap.getDesFileEntryId();
		FileEntry fileEntry = _documentMapLocalService.getFileEntry(
			fileEntryId);

		String previewURL = DLUtil.getDownloadURL(
			fileEntry, fileEntry.getLatestFileVersion(), null, StringPool.BLANK,
			false, false);

		return previewURL;
	}

	private Map<Locale, String> getMap(Locale locale, String value) {
		Map<Locale, String> map = new HashMap<>();

		map.put(locale, value);

		return map;
	}

	private String getNewsListId() {
		String currentDatabase = _convertSettingLocalService.getSetting(
			ConvertSettingConstants.CURRENT_DATABASE_SETTING,
			ConvertSettingConstants.CURRENT_DATABASE, "persian");

		if (currentDatabase.equals("persian")) {
			return _convertSettingLocalService.getSetting(
				ConvertSettingConstants.NEWS_SETTING,
				ConvertSettingConstants.NEWS_PERSIAN_LIST_ID,
				defaultPersianNewsListId);
		}

		return _convertSettingLocalService.getSetting(
			ConvertSettingConstants.NEWS_SETTING,
			ConvertSettingConstants.NEWS_ENGLISH_LIST_ID,
			defaultEnglishNewsListId);
	}

	private String getNewsResourceListId() {
		String currentDatabase = _convertSettingLocalService.getSetting(
			ConvertSettingConstants.CURRENT_DATABASE_SETTING,
			ConvertSettingConstants.CURRENT_DATABASE, "persian");

		if (currentDatabase.equals("persian")) {
			return _convertSettingLocalService.getSetting(
				ConvertSettingConstants.NEWS_SETTING,
				ConvertSettingConstants.NEWS_RESOURCE_PERSIAN_LIST_ID,
				defaultPersianNewsResourceListId);
		}

		return _convertSettingLocalService.getSetting(
			ConvertSettingConstants.NEWS_SETTING,
			ConvertSettingConstants.NEWS_RESOURCE_ENGLISH_LIST_ID,
			defaultEnglishNewsResourceListId);
	}

	private long getStructureId() {
		String structureId = _convertSettingLocalService.getSetting(
			ConvertSettingConstants.WEB_PART_SETTING,
			ConvertSettingConstants.WEB_PART_STRUCTURE_ID, null);

		if (structureId.equals("BASIC-WEB-CONTENT")) {
			return 0;
		}

		return Long.parseLong(structureId);
	}

	private String getStructureKey() {
		String structureId = _convertSettingLocalService.getSetting(
			ConvertSettingConstants.NEWS_SETTING,
			ConvertSettingConstants.NEWS_STRUCTURE_ID, null);

		if (structureId.equals("BASIC-WEB-CONTENT")) {
			return structureId;
		}

		DDMStructure ddmStructure = _ddmStructureLocalService.fetchDDMStructure(
			Long.parseLong(structureId));

		if (Validator.isNull(ddmStructure)) {
			return null;
		}

		return ddmStructure.getStructureKey();
	}

	private String getTemplateKey() {
		String templateId = _convertSettingLocalService.getSetting(
			ConvertSettingConstants.NEWS_SETTING,
			ConvertSettingConstants.NEWS_TEMPLATE_ID, null);

		if (templateId.equals("BASIC-WEB-CONTENT")) {
			return templateId;
		}

		DDMTemplate ddmTemplate = _ddmTemplateLocalService.fetchDDMTemplate(
			Long.parseLong(templateId));

		if (Validator.isNull(ddmTemplate)) {
			return null;
		}

		return ddmTemplate.getTemplateKey();
	}

	private String getVocabularyNews() {
		return _convertSettingLocalService.getSetting(
			ConvertSettingConstants.NEWS_SETTING,
			ConvertSettingConstants.NEWS_VOCABULARY_NAME,
			defaultVocabularyNewsName);
	}

	private String getVocabularyNewsResource() {
		return _convertSettingLocalService.getSetting(
			ConvertSettingConstants.NEWS_SETTING,
			ConvertSettingConstants.NEWS_VOCABULARY_RESOURCE_NAME,
			defaultVocabularyNewsResourceName);
	}

	private String replaceOldLinks(String xml) {
		CharSequence charSequence = xml;

		if (charSequence == null) {
			return null;
		}

		Source source = new Source(charSequence);

		OutputDocument outputDocument = new OutputDocument(source);
		List<Element> elements = source.getAllElements();

		try {
			for (Element element : elements) {
				if (element.getName(
					).equals(
						HTMLElementName.IMG
					)) {

					StartTag startTag = element.getStartTag();

					Attributes attributes = startTag.getAttributes();

					Attribute srcAttribute = attributes.get("src");

					String src = srcAttribute.getValue();

					String desUrl = getLiferayFileLink(src);
					StringBuilder builder = new StringBuilder();

					builder.append(
						"<img"
					).append(
						" "
					).append(
						"src=\""
					).append(
						desUrl
					).append(
						"\""
					);

					for (Attribute attribute : attributes) {
						if (attribute.getName(
							).equals(
								"src"
							)) {

							continue;
						}

						builder.append(" ");
						builder.append(attribute);
					}

					builder.append("/>");
					outputDocument.replace(startTag, builder);
				}
				else if (element.getName(
						).equals(
							HTMLElementName.A
						)) {

					StartTag startTag = element.getStartTag();

					Attributes attributes = startTag.getAttributes();

					Attribute srcAttribute = attributes.get("href");

					if ((srcAttribute != null) &&
						(srcAttribute.getValue() != null)) {

						String src = srcAttribute.getValue();

						String desUrl = getLiferayFileLink(src);

						if (Validator.isNull(desUrl)) {
							continue;
						}

						StringBuilder builder = new StringBuilder();

						builder.append(
							"<a"
						).append(
							" "
						).append(
							"href=\""
						).append(
							desUrl
						).append(
							"\""
						);

						for (Attribute attribute : attributes) {
							if (attribute.getName(
								).equals(
									"href"
								)) {

								continue;
							}

							builder.append(" ");
							builder.append(attribute);
						}

						builder.append("/>");
						outputDocument.replace(startTag, builder);
					}
					else {
						System.out.println("Invalide A tag!!!!!");
					}
				}
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}

		return outputDocument.toString();
	}

	private String stringCut(String str) {
		return str.substring(0, str.length() - 1);
	}

	private int _DEFAULT_DELTA = 100;

	private final String NEWS_LIST_ID = "C8D1FDAC-FDA3-44F6-8BD0-D9CEC46E81A4"; //persian database

//    private final String NEWS_LIST_ID = "5CA9705C-6679-45AF-B039-E3DDE268F03E"; //english database

	private final String defaultPersianNewsResourceListId =
		"72CD0774-D27A-4271-A7F4-A6E1AB4FC8CD"; //persian database
	private final String defaultEnglishNewsResourceListId =
		"B5679C5F-6EB8-4798-992E-41E23D560D3B"; //english database
	private final String STRUCTURE_KEY = "BASIC-WEB-CONTENT";

	private final String TEMPLATE_KEY = "BASIC-WEB-CONTENT";

	private CategoryMapLocalService _categoryMapLocalService;

	@Reference
	private DDMStructureLocalService _ddmStructureLocalService;

	@Reference
	private DDMTemplateLocalService _ddmTemplateLocalService;

	@Reference
	SBUFinderUtils _sbuFinderUtils;

	private JournalMapLocalService _journalMapLocalService;
	private OrganizationMap _organizationMap;
	private SBUFinder _sbuFinder;

	@Reference
	DocumentMapLocalService _documentMapLocalService;

	private int countNullJournal = 0;
	private String defaultEnglishNewsListId =
		"5CA9705C-6679-45AF-B039-E3DDE268F03E";

	@Reference
	ConvertSettingLocalService _convertSettingLocalService;

	private String defaultPersianNewsListId =
		"C8D1FDAC-FDA3-44F6-8BD0-D9CEC46E81A4";
	private final String defaultVocabularyNewsName = "news";
	private final String defaultVocabularyNewsResourceName = "news resource";

	private static final Log _log = LogFactoryUtil.getLog(
			SBUNewsConvert.class);

}
