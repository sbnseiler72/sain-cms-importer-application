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

package ir.sain.cmsimporter.internal.liferay6;

import com.liferay.document.library.kernel.service.DLAppService;
import com.liferay.dynamic.data.mapping.service.DDMStructureLocalService;
import com.liferay.dynamic.data.mapping.service.DDMTemplateLocalService;
import com.liferay.journal.model.JournalArticle;
import com.liferay.journal.service.JournalArticleLocalServiceUtil;
import com.liferay.layout.page.template.model.LayoutPageTemplateEntry;
import com.liferay.layout.page.template.service.LayoutPageTemplateEntryService;
import com.liferay.petra.io.StreamUtil;
import com.liferay.petra.string.CharPool;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.configuration.metatype.bnd.util.ConfigurableUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Group;
import com.liferay.portal.kernel.repository.model.FileEntry;
import com.liferay.portal.kernel.service.ClassNameLocalService;
import com.liferay.portal.kernel.service.GroupLocalService;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextFactory;
import com.liferay.portal.kernel.util.ArrayUtil;
import com.liferay.portal.kernel.util.FileUtil;
import com.liferay.portal.kernel.util.LocaleUtil;
import com.liferay.portal.kernel.util.PwdGenerator;
import com.liferay.portal.kernel.util.StringUtil;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.xml.DocumentException;
import com.liferay.portlet.asset.util.AssetUtil;

import ir.sain.cmsimporter.constants.ConvertSettingConstants;
import ir.sain.cmsimporter.convert.ConvertProcess;
import ir.sain.cmsimporter.convert.ConvertProcessUtils;
import ir.sain.cmsimporter.finders.oy.Liferay6Finder;
import ir.sain.cmsimporter.finders.oy.Liferay6FinderUtils;
import ir.sain.cmsimporter.internal.auto.DLURLParameterExtractor;
import ir.sain.cmsimporter.internal.auto.DocumentLinkGenerator;
import ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration;
import ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6DocumentConvertConfiguration;
import ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6JournalArticleConfiguration;
import ir.sain.cmsimporter.model.CategoryMap;
import ir.sain.cmsimporter.model.DocumentMap;
import ir.sain.cmsimporter.model.JournalMap;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.service.CategoryMapLocalService;
import ir.sain.cmsimporter.service.ConvertSettingLocalService;
import ir.sain.cmsimporter.service.DocumentMapLocalService;
import ir.sain.cmsimporter.service.DocumentMapLocalServiceUtil;
import ir.sain.cmsimporter.service.JournalMapLocalService;
import ir.sain.cmsimporter.source.SourceJournalArticle;
import ir.sain.cmsimporter.util.JournalUtil;
import ir.sain.cmsimporter.util.XMLLUtil;
import ir.sain.cmsimporter.util.impl.BaseConvertProcess;
import ir.sain.cmsimporter.util.impl.SourceJournalArticleImpl;

import java.io.File;
import java.io.IOException;

import java.net.URLDecoder;

import java.sql.Blob;
import java.sql.SQLException;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;

import net.htmlparser.jericho.Attribute;
import net.htmlparser.jericho.Attributes;
import net.htmlparser.jericho.Element;
import net.htmlparser.jericho.HTMLElementName;
import net.htmlparser.jericho.OutputDocument;
import net.htmlparser.jericho.Source;
import net.htmlparser.jericho.StartTag;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.component.annotations.Reference;

/**
 * @author Nader Jafari
 */
@Component(
	configurationPid = {
		"ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration",
		"ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6JournalArticleConfiguration",
		"ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6DocumentConvertConfiguration"
	},
	immediate = true,
	property = {
		"cms.importer.source.organization.key=" + Liferay6BaseOrganizationService.KEY,
		"cms.importer.convert.resource.key=" + Liferay6BaseJournalConvert.KEY
	},
	service = ConvertProcess.class
)
public class Liferay6BaseJournalConvert extends BaseConvertProcess {

	public static final char[] INVALID_CHARACTERS = {
		CharPool.AMPERSAND, CharPool.APOSTROPHE, CharPool.AT,
		CharPool.BACK_SLASH, CharPool.CLOSE_BRACKET, CharPool.CLOSE_CURLY_BRACE,
		CharPool.COLON, CharPool.COMMA, CharPool.EQUAL, CharPool.GREATER_THAN,
		CharPool.FORWARD_SLASH, CharPool.LESS_THAN, CharPool.NEW_LINE,
		CharPool.OPEN_BRACKET, CharPool.OPEN_CURLY_BRACE, CharPool.PERCENT,
		CharPool.PIPE, CharPool.PLUS, CharPool.POUND, CharPool.PRIME,
		CharPool.QUESTION, CharPool.QUOTE, CharPool.RETURN, CharPool.SEMICOLON,
		CharPool.SLASH, CharPool.STAR, CharPool.TILDE
	};

	public static final String KEY = "liferay-6-journal";

	/**
	 * Extracts the img_id parameter value from a URL string.
	 *
	 * @param url The URL containing the img_id parameter
	 * @return An Optional containing the img_id value if found, or empty Optional if not found
	 */
	public static Optional<String> extractImgId(String url) {
		if ((url == null) || url.isEmpty()) {
			return Optional.empty();
		}

		// Pattern to match img_id parameter followed by its value

		Pattern pattern = Pattern.compile(_IMAGE_ID_REGEX);

		Matcher matcher = pattern.matcher(url);

		if (matcher.find()) {

			// Group 1 contains the captured digits

			return Optional.of(matcher.group(1));
		}

		return Optional.empty();
	}

	public static DocumentMap getDocumentMap(String url) {
		_log.warn("The Original URL :" + url);

		boolean liferayResource = _isLiferayResource(url);

		_log.warn("Is liferay resource : " + liferayResource);

		if (!liferayResource) {
			return null;
		}

		url = getCleanResourceURL(url);

		url = URLDecoder.decode(url);

		_log.warn("The clean and decoded URL : " + url);

		return DocumentMapLocalServiceUtil.getDocumentMapBySrcUrl(url);
	}

	public static String getLiferayFileLink(
		String url, boolean returnOriginal) {

		DocumentMap documentMap = getDocumentMap(url);

		if ((documentMap == null) || (documentMap.getDesFileEntryId() == 0)) {
			if (_isLiferayResource(url)) {
				_log.error("We could not found file link: " + url);
			}

			if (returnOriginal) {
				return url;
			}

			return StringPool.BLANK;
		}

		return documentMap.getDesUrl();
	}

	public static String replaceInvalidCharacters(String input) {
		if ((input == null) || input.isEmpty()) {
			return input;
		}

		StringBuilder result = new StringBuilder(input);

		for (int i = 0; i < result.length(); i++) {
			char currentChar = result.charAt(i);

			for (char invalidChar : INVALID_CHARACTERS) {
				if (currentChar == invalidChar) {
					result.setCharAt(i, '_');

					break;
				}
			}
		}

		return result.toString();
	}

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

	protected static String getCleanResourceURL(String url) {
		if (Validator.isNull(url)) {
			return StringPool.BLANK;
		}

		int pos1 = url.indexOf(StringPool.QUESTION);
		int pos2 = url.indexOf(
			Liferay6DocumentConvert.LIFERAY_DOCUMENTS_URL_PREFIX);

		if (pos1 >= 0) {
			url = url.substring(0, pos1);
		}

		if (pos2 > 0) {
			url = url.substring(pos2);
		}

		return url;
	}

	@Activate
	@Modified
	protected void activate(Map<String, Object> properties) {
		liferay6Configuration = ConfigurableUtil.createConfigurable(
			Liferay6Configuration.class, properties);
		liferay6JournalArticleConfiguration =
			ConfigurableUtil.createConfigurable(
				Liferay6JournalArticleConfiguration.class, properties);
		liferay6DocumentConvertConfiguration =
			ConfigurableUtil.createConfigurable(
				Liferay6DocumentConvertConfiguration.class, properties);
	}

	protected com.liferay.portal.kernel.xml.Element addDynamicDocumentElement(
		com.liferay.portal.kernel.xml.Element rootElement, String fieldName,
		String documentType, String elementType, String indexType,
		String instanceId, FileEntry fileEntry) {

		if ((fileEntry == null) || (rootElement == null)) {
			return null;
		}

		return JournalUtil.addDynamicDocumentElement(
			rootElement, fieldName, documentType, elementType, indexType,
			instanceId, getDocumentFieldValues(_LANGUAGE_ID_FA, fileEntry));
	}

	protected com.liferay.portal.kernel.xml.Element addDynamicDocumentElement(
		com.liferay.portal.kernel.xml.Element rootElement, String fieldName,
		String documentType, String elementType, String indexType,
		String instanceId, Map<String, FileEntry> fileEntryMap) {

		if ((fileEntryMap == null) || (rootElement == null)) {
			return null;
		}

		return JournalUtil.addDynamicDocumentElement(
			rootElement, fieldName, documentType, elementType, indexType,
			instanceId, fileEntryMap);
	}

	protected com.liferay.portal.kernel.xml.Element addDynamicElement(
		com.liferay.portal.kernel.xml.Element rootElement, String fieldName,
		String type, String indexType, String instanceId,
		Map<String, String> fieldValueMap) {

		_log.info(
			"Adding " + fieldName + " to " + instanceId + " of type " + type +
				" with indexType " + indexType);

		if (rootElement == null) {
			return null;
		}

		return JournalUtil.addDynamicElementElement(
			rootElement, fieldName, type, indexType, instanceId, fieldValueMap);
	}

	protected com.liferay.portal.kernel.xml.Element addDynamicElement(
		com.liferay.portal.kernel.xml.Element rootElement, String fieldName,
		String type, String indexType, String instanceId, String value) {

		if (Validator.isNull(value) || (rootElement == null)) {
			return null;
		}

		return JournalUtil.addDynamicElementElement(
			rootElement, fieldName, type, indexType, instanceId,
			getFieldValues(_LANGUAGE_ID_FA, value));
	}

	protected void addMultipleDocumentElements(
			com.liferay.portal.kernel.xml.Element newRootElement,
			String newFieldName,
			com.liferay.portal.kernel.xml.Element[] elements,
			FileEntry defaultFileEntry)
		throws ClassNotFoundException, PortalException, SQLException {

		for (com.liferay.portal.kernel.xml.Element element : elements) {
			Map<String, String> elementContent =
				XMLLUtil.getFieldDynamicContentMap(element);

			Map<String, FileEntry> fileEntryMap = getLiferayFileEntryMap(
				elementContent, defaultFileEntry);

			if ((elementContent != null) && (fileEntryMap != null) &&
				!fileEntryMap.isEmpty()) {

				addDynamicDocumentElement(
					newRootElement, newFieldName,
					JournalUtil.DOCUMENT_TYPE_DOCUMENT,
					JournalUtil.ELEMENT_TYPE_DOCUMENT_LIBRARY,
					JournalUtil.ELEMENT_INDEX_TYPE_NONE, getInstanceId(),
					fileEntryMap);
			}
		}
	}

	protected void addMultipleDynamicElements(
			com.liferay.portal.kernel.xml.Element newRootElement,
			String newFieldName,
			com.liferay.portal.kernel.xml.Element[] elements)
		throws PortalException {

		for (com.liferay.portal.kernel.xml.Element element : elements) {
			Map<String, String> elementContent =
				XMLLUtil.getFieldDynamicContentMap(element);

			addDynamicElement(
				newRootElement, newFieldName, JournalUtil.ELEMENT_TYPE_TEXT,
				JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
				elementContent);
		}
	}

	protected void addMultipleImageElements(
			com.liferay.portal.kernel.xml.Element newRootElement,
			String newFieldName,
			com.liferay.portal.kernel.xml.Element[] elements,
			FileEntry defaultFileEntry)
		throws ClassNotFoundException, PortalException, SQLException {

		for (com.liferay.portal.kernel.xml.Element element : elements) {
			Map<String, String> elementContent =
				XMLLUtil.getFieldDynamicContentMap(element);

			Map<String, FileEntry> fileEntryMap = getLiferayFileEntryMap(
				elementContent, defaultFileEntry);

			if ((elementContent != null) && (fileEntryMap != null) &&
				!fileEntryMap.isEmpty()) {

				addDynamicDocumentElement(
					newRootElement, newFieldName,
					JournalUtil.DOCUMENT_TYPE_DOCUMENT,
					JournalUtil.ELEMENT_TYPE_IMAGE,
					JournalUtil.ELEMENT_INDEX_TYPE_NONE, getInstanceId(),
					fileEntryMap);
			}
		}
	}

	protected LayoutPageTemplateEntry addOrFetchLayoutPageTemplateEntry(
			long structureId, String name, long desGroupId,
			ServiceContext serviceContext)
		throws PortalException {

		long classNameId = classNameLocalService.getClassNameId(
			JournalArticle.class.getName());

		LayoutPageTemplateEntry layout =
			layoutPageTemplateEntryService.fetchDefaultLayoutPageTemplateEntry(
				desGroupId, classNameId, structureId);

		if (layout == null) {
			layout = layoutPageTemplateEntryService.addLayoutPageTemplateEntry(
				desGroupId, 0, classNameId, structureId, name, 0, 0,
				serviceContext);
			layout =
				layoutPageTemplateEntryService.updateLayoutPageTemplateEntry(
					layout.getLayoutPageTemplateEntryId(), true);
		}

		return layout;
	}

	@Override
	protected void doConvert(
			OrganizationMap organizationMap,
			HttpServletRequest httpServletRequest)
		throws Exception {

		Map<String, ConvertProcess> convertProcessMap = _getConvertProcesses();

		String[] keyArrays;

		if (convertProcessMap == null) {
			keyArrays = new String[0];
		}
		else {
			Set<String> keySet = convertProcessMap.keySet();

			keyArrays = keySet.toArray(new String[0]);
		}

		_log.warn(
			"Start running all Journal Convert Processes for Organization " +
				"map: " + organizationMap.getTitle());

		for (String key : keyArrays) {
			_log.warn("Convert Process Key = " + key);

			ConvertProcess convertProcess = convertProcessMap.get(key);

			_log.warn("is Enable? " + convertProcess.isEnabled());

			//			if (!key.equals(UTNewsJournalArticleConvert.KEY)) {
			//				continue;
			//			}

			if (!convertProcess.isEnabled()) {
				_log.error(key + " is disable.");

				continue;
			}

			convertProcess.convert(organizationMap, httpServletRequest);
		}

		_log.warn(
			"End running all Journal Convert Processes for Organization map: " +
				organizationMap.getTitle());
	}

	protected FileEntry getDefaultFileEntry(OrganizationMap organizationMap)
		throws PortalException {

		Group globalGroup = groupLocalService.getCompanyGroup(
			organizationMap.getCompanyId());
		String fakeFileEntryUUID =
			liferay6DocumentConvertConfiguration.fakeFileEntryUUID();
		FileEntry defaultFileEntry = null;

		try {
			defaultFileEntry = dlAppService.getFileEntryByUuidAndGroupId(
				fakeFileEntryUUID, globalGroup.getGroupId());
		}
		catch (PortalException portalException) {
			_log.error(portalException.getMessage());
		}

		return defaultFileEntry;
	}

	protected Locale getDefaultLocale() {
		return LocaleUtil.getDefault();
	}

	protected long[] getDesCategoryIds(long[] srcCategoryIds)
		throws PortalException {

		long[] categoryIds = new long[0];

		for (long srcCategoryId : srcCategoryIds) {
			CategoryMap categoryMap = categoryMapLocalService.getCategoryMap(
				srcCategoryId);

			if (categoryMap != null) {
				categoryIds = ArrayUtil.append(
					categoryIds, categoryMap.getDesCategoryId());
			}
		}

		return categoryIds;
	}

	protected HashMap<String, FileEntry> getDocumentFieldValues(
		String languageId, FileEntry fileEntry) {

		HashMap<String, FileEntry> fieldValues = new HashMap<>();

		fieldValues.put(languageId, fileEntry);

		return fieldValues;
	}

	protected Map<Locale, String> getFieldMap(Map<String, String> valueMap) {
		Map<Locale, String> resultValueMap = new HashMap<>();

		String anotherTitle = StringPool.BLANK;

		String languageId = LocaleUtil.toLanguageId(LocaleUtil.getDefault());

		String sourceTitle = valueMap.get(languageId);

		for (Map.Entry<String, String> entry : valueMap.entrySet()) {
			if (Validator.isNotNull(valueMap.get(entry.getKey()))) {
				anotherTitle = valueMap.get(entry.getKey());
			}

			Locale locale = LocaleUtil.fromLanguageId(entry.getKey());

			resultValueMap.put(locale, valueMap.get(entry.getKey()));
		}

		if (Validator.isNull(sourceTitle) &&
			Validator.isNotNull(anotherTitle)) {

			resultValueMap.put(LocaleUtil.getDefault(), anotherTitle);
		}

		return resultValueMap;
	}

	protected HashMap<String, String> getFieldValues(
		String languageId, String value) {

		HashMap<String, String> fieldValues = new HashMap<>();

		fieldValues.put(languageId, value);

		return fieldValues;
	}

	protected String getInstanceId() {
		return PwdGenerator.getPassword(PwdGenerator.KEY3, 8, false);
	}

	protected SourceJournalArticle getJournalArticle(
			long companyId, String groupId, String articleId)
		throws ClassNotFoundException, DocumentException, IOException,
			   SQLException {

		SourceJournalArticle sourceJournalArticle = null;

		Liferay6Finder liferay6Finder = liferay6FinderUtils.getFinder();

		List<HashMap<String, Object>> journalArticles =
			liferay6Finder.findJournalArticle(companyId, groupId, articleId);

		if ((journalArticles != null) && !journalArticles.isEmpty()) {
			HashMap<String, Object> journalArticle = journalArticles.get(0);

			String title = (String)journalArticle.get("title");

			//set max length 400 for title that liferay supported

			if (Validator.isNotNull(title) && (title.length() > 400)) {
				title = title.substring(0, 399);
			}

			String structureId = (String)journalArticle.get("structureid");
			String templateId = (String)journalArticle.get("templateid");
			String description = (String)journalArticle.get("description");
			String content = (String)journalArticle.get("content");
			String smallImageURL = (String)journalArticle.get("smallimageurl");
			String[] availableLocals = XMLLUtil.getAvailableLocals(content);

			long smallImageId = (long)journalArticle.get("smallimageid");
			long resourcePrimKey = (long)journalArticle.get("resourceprimkey");
			Date displayDate = (Date)journalArticle.get("displaydate");
			Map<String, String> titleMap = XMLLUtil.getElementValues(
				title, _ELEMENT_TITLE_NAME, availableLocals);
			Map<String, String> descriptionMap = XMLLUtil.getElementValues(
				description, _ELEMENT_DESCRIPTION_NAME, availableLocals);
			long[] categoryIds = _getAssetCategoryIds(resourcePrimKey);
			String[] tagNames = _getAssetTagNames(resourcePrimKey);

			sourceJournalArticle = new SourceJournalArticleImpl(
				titleMap, articleId, String.valueOf(resourcePrimKey), content,
				_LANGUAGE_ID_FA, smallImageURL, smallImageId, displayDate,
				descriptionMap, categoryIds, tagNames, templateId, structureId);
		}

		return sourceJournalArticle;
	}

	protected String[] getJournalArticleIds(
			long companyId, String groupId, String structureId)
		throws ClassNotFoundException, SQLException {

		String[] journalArticleIds = new String[0];

		Liferay6Finder liferay6Finder = liferay6FinderUtils.getFinder();

		List<HashMap<String, Object>> journalArticleHashMap =
			liferay6Finder.findJournalArticles(companyId, groupId, structureId);

		if ((journalArticleHashMap != null) &&
			!journalArticleHashMap.isEmpty()) {

			for (HashMap<String, Object> journalArticleIdMap :
					journalArticleHashMap) {

				String articleId = (String)journalArticleIdMap.get("articleid");

				journalArticleIds = ArrayUtil.append(
					journalArticleIds, articleId);
			}
		}

		return journalArticleIds;
	}

	protected ServiceContext getJournalArticleServiceContext(
			SourceJournalArticle sourceJournalArticle,
			HttpServletRequest httpServletRequest)
		throws PortalException {

		ServiceContext journalServiceContext = getServiceContext(
			JournalArticle.class.getName(), httpServletRequest);
		long[] categoryIds = getDesCategoryIds(
			sourceJournalArticle.getCategoryIds());

		journalServiceContext.setAssetCategoryIds(categoryIds);

		journalServiceContext.setAssetTagNames(
			sourceJournalArticle.getTagNames());

		return journalServiceContext;
	}

	protected String getJournalKey() {
		throw new UnsupportedOperationException();
	}

	protected FileEntry getLiferayFileEntry(String url)
		throws ClassNotFoundException, PortalException, SQLException {

		String normalizedURL = _normalizeLiferay62DocumentURL(url);

		_log.info("Normalized URL: " + normalizedURL);

		DocumentMap documentMap = getDocumentMap(normalizedURL);

		if ((documentMap == null) || (documentMap.getDesFileEntryId() == 0)) {
			if (_isLiferayResource(normalizedURL)) {
				_log.error("We could not found File : " + url);
			}

			return null;
		}

		return dlAppService.getFileEntry(documentMap.getDesFileEntryId());
	}

	protected Map<String, FileEntry> getLiferayFileEntryMap(
			Map<String, String> urlMap, FileEntry defaultFileEntry)
		throws ClassNotFoundException, PortalException, SQLException {

		Map<String, FileEntry> fileEntryMap = new HashMap<>(0);

		for (Map.Entry<String, String> entry : urlMap.entrySet()) {
			FileEntry fileEntry = getLiferayFileEntry(entry.getValue());

			if (fileEntry != null) {
				fileEntryMap.put(entry.getKey(), fileEntry);
			}
			else if (defaultFileEntry != null) {
				fileEntryMap.put(entry.getKey(), defaultFileEntry);
			}
		}

		return fileEntryMap;
	}

	protected ServiceContext getServiceContext(
			String className, HttpServletRequest httpServletRequest)
		throws PortalException {

		ServiceContext serviceContext = ServiceContextFactory.getInstance(
			className, httpServletRequest);

		serviceContext.setAddGroupPermissions(true);
		serviceContext.setAddGuestPermissions(true);

		return serviceContext;
	}

	protected File getSmallImageFile(long smallImageId)
		throws ClassNotFoundException, SQLException {

		Liferay6Finder liferay6Finder = liferay6FinderUtils.getFinder();

		HashMap<String, Object> smallImage = liferay6Finder.findImageBy(
			smallImageId);

		File file = null;

		if (smallImage != null) {
			String type = (String)smallImage.get("type_");

			String fullName = smallImageId + StringPool.PERIOD + type;

			_log.warn("Small Image Full Name:" + fullName);

			if (liferay6DocumentConvertConfiguration.dbStore()) {
				HashMap<String, Object> dlContent =
					liferay6Finder.findDLContent("0", fullName, "1.0");

				if (dlContent != null) {
					Blob data = (Blob)dlContent.get("data_");

					if ((data != null) && (data.length() > 0)) {
						try {
							byte[] fileInByte = StreamUtil.toByteArray(
								data.getBinaryStream());

							file = FileUtil.createTempFile(fileInByte);
						}
						catch (IOException ioException) {
							throw new RuntimeException(ioException);
						}
					}
				}
			}
			else {
				file = Liferay6Util.getImageFile(
					liferay6DocumentConvertConfiguration.
						sourceDocumentRootPath(),
					fullName, type);
			}

			if ((file != null) && file.exists()) {
				return file;
			}
		}

		return null;
	}

	protected File getSmallImageFile(SourceJournalArticle sourceJournalArticle)
		throws ClassNotFoundException, SQLException {

		File smallImageFile = null;

		if (Validator.isNotNull(sourceJournalArticle.getSmallImageId())) {
			smallImageFile = getSmallImageFile(
				sourceJournalArticle.getSmallImageId());
		}

		return smallImageFile;
	}

	//    Todo: just for test purpose, remember to delete
	//     and replace with correct configurations ...

	protected String getSmallImageURL(
		SourceJournalArticle sourceJournalArticle) {

		String smallImageURL = StringPool.BLANK;

		if (Validator.isNotNull(sourceJournalArticle.getSmallImageURL())) {
			smallImageURL = getLiferayFileLink(
				sourceJournalArticle.getSmallImageURL(), false);
		}

		return smallImageURL;
	}

	protected long getSourceOrganizationCompanyId() {
		return liferay6Configuration.sourceCompanyId();
	}

	protected boolean isRemote() {
		String userName = convertSettingLocalService.getSetting(
			ConvertSettingConstants.PERSIAN_DATABASE_SETTING,
			ConvertSettingConstants.PERSIAN_DATABASE_USER_NAME, null);

		return userName.equals("liferay");
	}

	protected Map<String, String> replaceOldLinks(Map<String, String> xmlMap) {
		Map<String, String> resultMap = new HashMap<>(0);

		for (Map.Entry<String, String> entry : xmlMap.entrySet()) {
			resultMap.put(entry.getKey(), replaceOldLinks(entry.getValue()));
		}

		return resultMap;
	}

	protected String replaceOldLinks(String xml) {
		if (xml == null) {
			return null;
		}

		Source source = new Source(xml);

		OutputDocument outputDocument = new OutputDocument(source);
		List<Element> elements = source.getAllElements();

		try {
			for (Element element : elements) {
				String name1 = element.getName();

				if (name1.equals(HTMLElementName.IMG)) {
					StartTag startTag = element.getStartTag();

					Attributes attributes = startTag.getAttributes();

					Attribute srcAttribute = attributes.get("src");

					String src = srcAttribute.getValue();

					_log.warn("HTML img Tage found: " + src);

					src = _normalizeLiferay62DocumentURL(src);

					_log.warn("normalized img src URL: " + src);

					String desUrl = getLiferayFileLink(src, true);

					if (src.equals(desUrl)) {
						continue;
					}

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
						String name = attribute.getName();

						if (name.equals("src")) {
							continue;
						}

						builder.append(" ");
						builder.append(attribute);
					}

					builder.append("/>");

					outputDocument.replace(startTag, builder);
				}
				else {
					String elementName = element.getName();

					if (elementName.equals(HTMLElementName.A)) {
						StartTag startTag = element.getStartTag();

						Attributes attributes = startTag.getAttributes();

						Attribute srcAttribute = attributes.get("href");

						if ((srcAttribute != null) &&
							(srcAttribute.getValue() != null)) {

							String src = srcAttribute.getValue();

							_log.warn("HTML a Tage found: " + src);

							src = _normalizeLiferay62DocumentURL(src);

							_log.warn("normalized src URL: " + src);

							String desUrl = getLiferayFileLink(src, true);

							if (src.equals(desUrl)) {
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
								String name = attribute.getName();

								if (name.equals("href")) {
									continue;
								}

								builder.append(" ");
								builder.append(attribute);
							}

							builder.append(">");

							outputDocument.replace(startTag, builder);
						}
						else {
							_log.error("Invalid A tag ");
						}
					}
				}
			}
		}
		catch (Exception exception) {
			_log.error(exception);
		}

		return outputDocument.toString();
	}

	@Override
	protected void revertConvert(
			OrganizationMap organizationMap,
			HttpServletRequest httpServletRequest)
		throws Exception {

		_log.warn(
			"Start Revert JournalArticles for organization: " +
				organizationMap.getTitle() + " By desOrganizationId: " +
					organizationMap.getDesOrganizationId());

		List<JournalMap> journalMapList =
			journalMapLocalService.getJournalMapBySrcGroupId(
				organizationMap.getSrcGroupId());

		for (JournalMap journalMap : journalMapList) {
			JournalArticle journalArticle =
				JournalArticleLocalServiceUtil.fetchLatestArticle(
					journalMap.getDesJournalId());

			if (journalArticle != null) {
				JournalArticleLocalServiceUtil.deleteArticle(journalArticle);

				journalMapLocalService.deleteJournalMap(
					journalMap.getJournalMapId());

				_log.info(
					"Delete successfully journalArticle by " +
						"resourcePrimaryKey: " +
							journalArticle.getResourcePrimKey());
			}
			else {
				_log.warn(
					"Not found journal article by " +
						journalMap.getDesJournalId());

				journalMapLocalService.deleteJournalMap(
					journalMap.getJournalMapId());
			}
		}

		_log.info("Finished Revert JournalArticles");
	}

	@Reference(unbind = "-")
	protected void setDdmStructureLocalService(
		DDMStructureLocalService ddmStructureLocalService) {

		this.ddmStructureLocalService = ddmStructureLocalService;
	}

	@Reference(unbind = "-")
	protected void setDocumentMapLocalService(
		DocumentMapLocalService documentMapLocalService) {

		this.documentMapLocalService = documentMapLocalService;
	}

	@Reference(unbind = "-")
	protected void setGroupLocalService(GroupLocalService groupLocalService) {
		this.groupLocalService = groupLocalService;
	}

	@Reference(unbind = "-")
	protected void setJournalMapLocalService(
		JournalMapLocalService journalMapLocalService) {

		this.journalMapLocalService = journalMapLocalService;
	}

	@Reference(unbind = "-")
	protected void setLiferay6FinderUtils(
		Liferay6FinderUtils liferay6FinderUtils) {

		this.liferay6FinderUtils = liferay6FinderUtils;
	}

	protected void validateSourceJournalArticle(
			SourceJournalArticle sourceJournalArticle, String structureId)
		throws PortalException {

		String srcArticleStructureId = sourceJournalArticle.getStructureId();

		if (Validator.isNull(srcArticleStructureId)) {
			srcArticleStructureId = StringPool.BLANK;
		}

		if (!srcArticleStructureId.equals(structureId)) {
			throw new PortalException("Structure id does not match");
		}
	}

	@Reference
	protected CategoryMapLocalService categoryMapLocalService;

	@Reference
	protected ClassNameLocalService classNameLocalService;

	@Reference
	protected ConvertProcessUtils convertProcessUtils;

	@Reference
	protected ConvertSettingLocalService convertSettingLocalService;

	@Reference
	protected DDMStructureLocalService ddmStructureLocalService;

	@Reference
	protected DDMTemplateLocalService ddmTemplateLocalService;

	@Reference
	protected DLAppService dlAppService;

	@Reference
	protected DocumentMapLocalService documentMapLocalService;

	@Reference
	protected GroupLocalService groupLocalService;

	@Reference
	protected JournalMapLocalService journalMapLocalService;

	@Reference
	protected LayoutPageTemplateEntryService layoutPageTemplateEntryService;

	protected volatile Liferay6Configuration liferay6Configuration;
	protected volatile Liferay6DocumentConvertConfiguration
		liferay6DocumentConvertConfiguration;

	@Reference
	protected Liferay6FinderUtils liferay6FinderUtils;

	protected volatile Liferay6JournalArticleConfiguration
		liferay6JournalArticleConfiguration;

	private static boolean _isLiferayResource(String url) {
		if (Validator.isNull(url)) {
			return false;
		}

		if (url.indexOf(Liferay6DocumentConvert.LIFERAY_DOCUMENTS_URL_PREFIX) >=
				0) {

			return true;
		}

		return false;
	}

	private long[] _getAssetCategoryIds(long resourcePrimaryKey)
		throws ClassNotFoundException, SQLException {

		Liferay6Finder liferay6Finder = liferay6FinderUtils.getFinder();

		List<HashMap<String, Object>> assetCategories =
			liferay6Finder.findAssetEntriesAssetCategories(resourcePrimaryKey);

		long[] categoryIds = new long[0];

		for (HashMap<String, Object> assetCategory : assetCategories) {
			long categoryId = (long)assetCategory.get("categoryid");

			categoryIds = ArrayUtil.append(categoryIds, categoryId);
		}

		if (categoryIds.length > 0) {
			_log.warn("Asset category Size: " + categoryIds.length);
		}

		return categoryIds;
	}

	private String[] _getAssetTagNames(long resourcePrimaryKey)
		throws ClassNotFoundException, SQLException {

		Liferay6Finder liferay6Finder = liferay6FinderUtils.getFinder();

		List<HashMap<String, Object>> assetTags =
			liferay6Finder.findAssetEntriesAssetTagsByC(resourcePrimaryKey);

		String[] tagNames = new String[0];

		for (HashMap<String, Object> assetTag : assetTags) {
			String name = (String)assetTag.get("name");

			if (Validator.isNotNull(name) && AssetUtil.isValidWord(name)) {
				tagNames = ArrayUtil.append(tagNames, name);
				_log.warn("Asset Tag Name: " + name);
			}
		}

		if (tagNames.length > 0) {
			_log.warn("Asset Tag Name Size: " + tagNames.length);
		}

		return tagNames;
	}

	private Map<String, ConvertProcess> _getConvertProcesses() {
		Map<String, ConvertProcess> result = new HashMap<>();

		//TODO: Temporary disable convert basis journal articles

		Map<String, ConvertProcess> generalConvertProcessMap =
			convertProcessUtils.getConvertProcesses(
				Liferay6BaseOrganizationService.JOURNAL_KEY);
		Map<String, ConvertProcess> convertProcessMap =
			convertProcessUtils.getConvertProcesses(getJournalKey());

		result.putAll(generalConvertProcessMap);
		result.putAll(convertProcessMap);

		return result;
	}

	private String _normalizeLiferay62DocumentURL(String url)
		throws ClassNotFoundException, SQLException {

		if (liferay6Configuration.sourceLiferayVersion() == 6.2) {
			url = DocumentLinkGenerator.removeLastSlashAfterExtension(url);
		}

		if ((liferay6Configuration.sourceLiferayVersion() == 6.2) &&
			(url.contains("/c/document_library") ||
			 url.contains("/image/image_gallery"))) {

			Map<String, String> params =
				DLURLParameterExtractor.extractParametersRobust(url);

			if (!params.isEmpty()) {
				if (params.containsKey("name")) {
					String name = params.get("name");

					if (name.contains("DLFE-")) {
						name = name.replace("DLFE-", "");

						String[] nameParts = StringUtil.split(name, ".");

						String actualName = nameParts[0];

						Liferay6Finder liferay6Finder =
							liferay6FinderUtils.getFinder();

						HashMap<String, Object> dlFileEntry =
							liferay6Finder.findDlFileEntry(actualName);

						if (dlFileEntry != null) {
							_log.info(
								"Found dl file with name: " + actualName +
									", Title: " + dlFileEntry.get("title") +
										", url: " + url);
							params.put(
								"title", (String)dlFileEntry.get("title"));

							if (!params.containsKey("groupId")) {
								long groupId = (long)dlFileEntry.get("groupid");

								params.put("groupId", String.valueOf(groupId));
							}
						}
					}
				}

				Optional<String> liferay61DocumentLinks =
					DocumentLinkGenerator.tryGenerateDocumentLink(params);

				if (liferay61DocumentLinks.isPresent()) {
					url = liferay61DocumentLinks.get();

					_log.info(
						"New liferay 6.1 document links generated https://" +
							liferay6Configuration.sourcePortalDomain() + url);
				}
			}
			else {
				_log.error(
					"We could not generate the liferay 6.1 links for old " +
						"liferay document links: https://" +
							liferay6Configuration.sourcePortalDomain() + url);
			}
		}

		return url;
	}

	private static final String _ELEMENT_DESCRIPTION_NAME = "Description";

	private static final String _ELEMENT_TITLE_NAME = "Title";

	private static final String _IMAGE_ID_REGEX = "img_id=(\\d+)";

	private static final String _LANGUAGE_ID_FA = "fa_IR";

	private static final Log _log = LogFactoryUtil.getLog(
		Liferay6BaseJournalConvert.class);

}