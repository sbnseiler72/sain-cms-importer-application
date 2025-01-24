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

package ir.sain.cmsimporter.internal.auto;

import com.liferay.asset.display.page.model.AssetDisplayPageEntry;
import com.liferay.dynamic.data.mapping.constants.DDMStructureConstants;
import com.liferay.dynamic.data.mapping.constants.DDMTemplateConstants;
import com.liferay.dynamic.data.mapping.model.DDMForm;
import com.liferay.dynamic.data.mapping.model.DDMFormLayout;
import com.liferay.dynamic.data.mapping.model.DDMStructure;
import com.liferay.dynamic.data.mapping.model.DDMTemplate;
import com.liferay.dynamic.data.mapping.service.DDMStructureLocalServiceUtil;
import com.liferay.dynamic.data.mapping.service.DDMTemplateLocalServiceUtil;
import com.liferay.journal.model.JournalArticle;
import com.liferay.journal.model.JournalFolder;
import com.liferay.layout.page.template.model.LayoutPageTemplateEntry;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Group;
import com.liferay.portal.kernel.repository.model.FileEntry;
import com.liferay.portal.kernel.service.ClassNameLocalServiceUtil;
import com.liferay.portal.kernel.service.GroupLocalServiceUtil;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.LocaleUtil;
import com.liferay.portal.kernel.util.Validator;

import ir.sain.cmsimporter.convert.ConvertProcess;
import ir.sain.cmsimporter.exception.NoSuchStructureMapException;
import ir.sain.cmsimporter.finders.oy.Liferay6Finder;
import ir.sain.cmsimporter.finders.oy.Liferay6FinderUtils;
import ir.sain.cmsimporter.internal.liferay6.Liferay6BaseJournalConvert;
import ir.sain.cmsimporter.model.JournalMap;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.model.StructureMap;
import ir.sain.cmsimporter.service.JournalMapLocalService;
import ir.sain.cmsimporter.service.StructureMapLocalService;
import ir.sain.cmsimporter.source.SourceJournalArticle;
import ir.sain.cmsimporter.util.LiferayJournalTransformer;
import ir.sain.cmsimporter.util.UnicodePropertiesSettingUtil;
import ir.sain.cmsimporter.util.XMLParserUtil;
import ir.sain.cmsimporter.util.XSDToDDMFormConverter;

import java.io.File;
import java.io.IOException;

import java.sql.SQLException;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

/**
 * @author S.Abolfazl Eftekhari
 */
@Component(
	configurationPid = {
		"ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration",
		"ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6DocumentConvertConfiguration"
	},
	immediate = true,
	property = {
		"cms.importer.source.organization.key=" + AutoOrganizationService.JOURNAL_KEY,
		"cms.importer.convert.resource.key=" + AutoJournalConvert.KEY
	},
	service = ConvertProcess.class
)
public class AutoJournalConvert extends Liferay6BaseJournalConvert {

	public static final String KEY = "auto-structure-template-journal";

	@Override
	public String getKey() {
		return KEY;
	}

	@Override
	public boolean isEnabled() {
		return super.isEnabled();
	}

	@Override
	protected void doConvert(
			OrganizationMap organizationMap,
			HttpServletRequest httpServletRequest)
		throws ClassNotFoundException, IOException, PortalException,
			   SQLException {

		_log.warn("Call AutoJournalConvert.doConvert");

		try {
			ServiceContext ddmStrutureServiceContext = getServiceContext(
				DDMStructure.class.getName(), httpServletRequest);

			Group globalGroup = groupLocalService.getCompanyGroup(
				organizationMap.getCompanyId());

			Liferay6Finder liferay6Finder = _liferay6FinderUtils.getFinder();

			List<HashMap<String, Object>> liferay6Structures =
				liferay6Finder.findJournalStructureByGroupId(
					organizationMap.getSrcGroupId());

			List<Long> exceptionStructures =
				UnicodePropertiesSettingUtil.getExceptionStructures();

			if (globalGroup.getGroupId() == organizationMap.getDesGroupId()) {
				for (HashMap<String, Object> liferay6Structure :
						liferay6Structures) {

					long srcStructureId = GetterUtil.getLong(
						String.valueOf(liferay6Structure.get("structureid")));

					StructureMap structureMap = null;

					try {
						structureMap =
							_structureMapLocalService.getStructureMapBySG_SS(
								organizationMap.getSrcGroupId(),
								String.valueOf(
									liferay6Structure.get("structureid")));
					}
					catch (NoSuchStructureMapException
								noSuchStructureMapException) {
					}

					if (structureMap != null) {
						long desStructureId = structureMap.getDesStructureId();

						String title = structureMap.getTitle(
							LocaleUtil.getDefault());

						_log.info(
							"Structure with id " + srcStructureId +
								" Already converted! Structure: " +
									desStructureId + " :: " + title);

						continue;
					}

					if (!_exception(exceptionStructures, srcStructureId)) {
						_log.info(
							"Process convert structure with src ID:: " +
								srcStructureId);
						_processStructure(
							liferay6Structure, ddmStrutureServiceContext,
							organizationMap, liferay6Finder);
					}
				}
			}

			// Convert journals for organizations which don't have structure

			Group group = GroupLocalServiceUtil.getGroup(
				organizationMap.getDesGroupId());

			if (group.getGroupId() != globalGroup.getGroupId()) {
				_convertAllStructure(
					organizationMap, httpServletRequest,
					ddmStrutureServiceContext, globalGroup,
					exceptionStructures);
			}

			//TODO: Handle site based structures

			/*
						_convertAllStructure(organizationMap, httpServletRequest, serviceContext,group , exceptionStructures);
			*/

		}
		catch (Exception exception) {
			exception.printStackTrace();

			_log.error(exception.getMessage());
		}
	}

	private void _convertAllStructure(
			OrganizationMap organizationMap,
			HttpServletRequest httpServletRequest,
			ServiceContext serviceContext, Group structureGroup,
			List<Long> exceptionStructures)
		throws ClassNotFoundException, NoSuchStructureMapException,
			   SQLException {

		List<DDMStructure> ddmStructures =
			DDMStructureLocalServiceUtil.getStructures(
				structureGroup.getGroupId());

		for (DDMStructure ddmStructure : ddmStructures) {
			long desStructureId = ddmStructure.getStructureId();

			StructureMap structureMap = null;

			try {
				structureMap = _structureMapLocalService.getStructureMapByDG_DS(
					structureGroup.getGroupId(), desStructureId);
			}
			catch (NoSuchStructureMapException noSuchStructureMapException) {
				_log.warn(
					"No structure map for this structure: " + desStructureId +
						"::" + ddmStructure.getName(LocaleUtil.getDefault()));

				continue;
			}

			_log.warn(
				">>> Start convert journals for this structure: " +
					desStructureId + "::" +
						ddmStructure.getName(LocaleUtil.getDefault()));

			long srcStructureId = GetterUtil.getLong(
				structureMap.getSrcStructureId());

			if (!_exception(exceptionStructures, srcStructureId)) {
				List<DDMTemplate> ddmTemplates =
					DDMTemplateLocalServiceUtil.getTemplates(
						structureGroup.getGroupId(),
						ClassNameLocalServiceUtil.getClassNameId(
							DDMStructure.class.getName()),
						desStructureId);

				_log.warn(
					"DDM Templates size: " +
						((ddmTemplates == null) ? 0 : ddmTemplates.size()));

				for (DDMTemplate ddmTemplate : ddmTemplates) {
					_log.info(
						"Convert " + ddmTemplate.getTemplateKey() + "::" +
							ddmTemplate.getName(LocaleUtil.getDefault()));
					_processJournal(
						organizationMap.getSrcGroupId(), srcStructureId,
						ddmStructure, ddmTemplate, httpServletRequest,
						organizationMap, serviceContext);
				}
			}

			_log.warn(
				"<<< Finish convert journals for this structure: " +
					desStructureId + "::" +
						ddmStructure.getName(LocaleUtil.getDefault()));
		}
	}

	private boolean _exception(
		List<Long> exceptionStructures, long srcStructureId) {

		boolean exception = false;

		for (long exceptionStructure : exceptionStructures) {
			if (srcStructureId == exceptionStructure) {
				exception = true;
				_log.info("Skip: " + srcStructureId);

				break;
			}
		}

		return exception;
	}

	private String _getSuccessMessage(
		String type, long id, Map<Locale, String> names, Locale locale) {

		return String.format(
			"Created new %s with id::: %d and Name::: %s successfully.", type,
			id, names.get(locale));
	}

	private void _processJournal(
			String srcGroupId, long srcStructureId, DDMStructure ddmStructure,
			DDMTemplate ddmTemplate, HttpServletRequest httpServletRequest,
			OrganizationMap organizationMap, ServiceContext serviceContext)
		throws ClassNotFoundException, SQLException {

		String[] journalArticleIds = getJournalArticleIds(
			getSourceOrganizationCompanyId(), srcGroupId,
			String.valueOf(srcStructureId));

		try {
			for (String journalArticleId : journalArticleIds) {

				/*if (!journalArticleId.equals("78527845")) {
					continue;
				}*/

				SourceJournalArticle sourceJournalArticle = getJournalArticle(
					getSourceOrganizationCompanyId(), srcGroupId,
					journalArticleId);

				String templateId = sourceJournalArticle.getTemplateId();

				if (!templateId.equals(ddmTemplate.getTemplateKey())) {
					_log.debug("Skip " + sourceJournalArticle.getStructureId());

					continue;
				}

				if (journalMapLocalService.alreadyConverted(
						sourceJournalArticle.getExternalReferenceCode())) {

					continue;
				}

				_log.warn(
					"START converting Journal Article Id: " + journalArticleId);

				String smallImageURL = getSmallImageURL(sourceJournalArticle);

				System.out.println("smallImageURL = " + smallImageURL);

				File smallImageFile = getSmallImageFile(sourceJournalArticle);

				FileEntry defaultFileEntry = getDefaultFileEntry(
					organizationMap);

				System.out.println(sourceJournalArticle.getSmallImageURL());

				String content = sourceJournalArticle.getContent();

				LiferayJournalTransformer journalTransformer =
					new LiferayJournalTransformer();

				System.out.println("Before content = " + content);

				System.out.println(
					"-----------------------------------------------------");

				content = journalTransformer.transformXml(
					content, defaultFileEntry);

				System.out.println(
					"-----------------------------------------------------");

				System.out.println("After content = " + content);

				ServiceContext journalServiceContext =
					getJournalArticleServiceContext(
						sourceJournalArticle, httpServletRequest);

				ServiceContext journalFolderServiceContext = getServiceContext(
					JournalFolder.class.getName(), httpServletRequest);

				ServiceContext assetDisplayPageEntryServiceContext =
					getServiceContext(
						AssetDisplayPageEntry.class.getName(),
						httpServletRequest);

				ServiceContext layoutPageTemplateEntryServiceContext =
					getServiceContext(
						LayoutPageTemplateEntry.class.getName(),
						httpServletRequest);

				LayoutPageTemplateEntry layoutPageTemplateEntry =
					addOrFetchLayoutPageTemplateEntry(
						ddmStructure.getStructureId(),
						ddmStructure.getName(getDefaultLocale()),
						organizationMap.getDesGroupId(),
						layoutPageTemplateEntryServiceContext);

				JournalMap journalMap = _journalMapLocalService.addJournalMap(
					organizationMap.getSrcGroupId(),
					sourceJournalArticle.getExternalReferenceCode(),
					"type-" + srcStructureId, organizationMap.getDesGroupId(),
					StringPool.BLANK, ddmStructure.getName(getDefaultLocale()),
					getFieldMap(sourceJournalArticle.getTitleMap()),
					getFieldMap(sourceJournalArticle.getDescriptionMap()),
					content, ddmStructure.getStructureKey(),
					ddmStructure.getStructureId(), ddmTemplate.getTemplateKey(),
					sourceJournalArticle.getModifiedDate(),
					sourceJournalArticle.getModifiedDate(),
					sourceJournalArticle.getModifiedDate(),
					layoutPageTemplateEntry, true,
					((smallImageFile != null) && smallImageFile.exists()) ||
					Validator.isNotNull(smallImageURL),
					smallImageURL, smallImageFile, journalFolderServiceContext,
					journalServiceContext, assetDisplayPageEntryServiceContext);

				String successMessage = _getSuccessMessage(
					"JournalArticle", journalMap.getDesJournalId(),
					getFieldMap(sourceJournalArticle.getTitleMap()),
					serviceContext.getLocale());

				_log.info(successMessage);
			}
		}
		catch (Exception exception) {
			_log.error("Journal Was Failed: " + exception.getMessage());
		}
	}

	private void _processStructure(
			HashMap<String, Object> liferay6Structure,
			ServiceContext serviceContext, OrganizationMap organizationMap,
			Liferay6Finder liferay6Finder)
		throws Exception {

		long srcStructureId = GetterUtil.getLong(
			String.valueOf(liferay6Structure.get("structureid")));

		Map<Locale, String> structureName =
			XMLParserUtil.getElementNameToHashMap(
				String.valueOf(liferay6Structure.get("name")), "Name");

		Map<Locale, String> structureDescription =
			XMLParserUtil.getElementNameToHashMap(
				String.valueOf(liferay6Structure.get("description")),
				"Description");

		Map<Locale, String> newStructureDescription = new HashMap<>();

		for (Map.Entry<Locale, String> entry :
				structureDescription.entrySet()) {

			newStructureDescription.put(
				entry.getKey(), entry.getValue() + " Auto Generated");
		}

		if (newStructureDescription.isEmpty()) {
			newStructureDescription.put(
				LocaleUtil.getDefault(), "Auto Generated");
		}

		String xsd = String.valueOf(liferay6Structure.get("xsd"));

		DDMForm ddmForm = XSDToDDMFormConverter.convertXSDToDDMForm(xsd);

		DDMFormLayout ddmFormLayout = new DDMFormLayout();

		ddmFormLayout.setDefaultLocale(LocaleUtil.getSiteDefault());

		long structureClassId = ClassNameLocalServiceUtil.getClassNameId(
			JournalArticle.class);

		DDMStructure ddmStructure;

		try {
			ddmStructure = DDMStructureLocalServiceUtil.addStructure(
				serviceContext.getUserId(), organizationMap.getDesGroupId(),
				DDMStructureConstants.DEFAULT_PARENT_STRUCTURE_ID,
				structureClassId, null, structureName, newStructureDescription,
				ddmForm, ddmFormLayout, "json",
				DDMStructureConstants.TYPE_DEFAULT, serviceContext);

			_structureMapLocalService.addStructureMap(
				String.valueOf(srcStructureId), organizationMap.getSrcGroupId(),
				ddmStructure.getStructureId(), organizationMap.getDesGroupId(),
				structureName.get(LocaleUtil.getDefault()), serviceContext);

			_log.info(
				_getSuccessMessage(
					"DDMStructure", ddmStructure.getStructureId(),
					structureName, serviceContext.getLocale()));

			_processTemplates(
				srcStructureId, ddmStructure, structureClassId, serviceContext,
				organizationMap, liferay6Finder);
		}
		catch (Exception exception) {
			_log.error(
				exception.getMessage() + " - Liferay6StructureId: " +
					srcStructureId);
			exception.printStackTrace();
		}
	}

	private void _processTemplate(
		HashMap<String, Object> liferay6Template, DDMStructure ddmStructure,
		long structureClassId, ServiceContext serviceContext,
		OrganizationMap organizationMap) {

		long templateClassId = ClassNameLocalServiceUtil.getClassNameId(
			DDMStructure.class);

		long srcTemplateId = GetterUtil.getLong(
			String.valueOf(liferay6Template.get("templateid")));

		Map<Locale, String> templateName =
			XMLParserUtil.getElementNameToHashMap(
				String.valueOf(liferay6Template.get("name")), "Name");

		Map<Locale, String> templateDescription =
			XMLParserUtil.getElementNameToHashMap(
				String.valueOf(liferay6Template.get("description")),
				"Description");

		Map<Locale, String> newTemplateDescription = new HashMap<>();

		for (Map.Entry<Locale, String> entry : templateDescription.entrySet()) {
			newTemplateDescription.put(
				entry.getKey(), entry.getValue() + " Auto Generated");
		}

		if (newTemplateDescription.isEmpty()) {
			newTemplateDescription.put(
				LocaleUtil.getDefault(), "Auto Generated");
		}

		String xsl = String.valueOf(liferay6Template.get("xsl"));

		Map<String, String> fieldsName =
			XSDToDDMFormConverter.getAllFieldsName();

		for (Map.Entry<String, String> entry : fieldsName.entrySet()) {
			xsl = xsl.replace(entry.getKey(), entry.getValue());
		}

		try {
			DDMTemplate ddmTemplate = DDMTemplateLocalServiceUtil.addTemplate(
				serviceContext.getUserId(), organizationMap.getDesGroupId(),
				templateClassId, ddmStructure.getStructureId(),
				structureClassId, String.valueOf(srcTemplateId), templateName,
				newTemplateDescription,
				DDMTemplateConstants.TEMPLATE_TYPE_DISPLAY, null, "vm", xsl,
				true, false, null, null, serviceContext);

			String successMessage = _getSuccessMessage(
				"DDMTemplate", ddmTemplate.getTemplateId(), templateName,
				serviceContext.getLocale());

			_log.info(successMessage);
		}
		catch (Exception exception) {
			_log.error(
				exception.getMessage() + " - Liferay6TemplateId: " +
					srcTemplateId);
		}
	}

	private void _processTemplates(
			long srcStructureId, DDMStructure ddmStructure,
			long structureClassId, ServiceContext serviceContext,
			OrganizationMap organizationMap, Liferay6Finder liferay6Finder)
		throws Exception {

		List<HashMap<String, Object>> liferay6Templates =
			liferay6Finder.findJournalTemplateByGroupIdAndStructureId(
				organizationMap.getSrcGroupId(), srcStructureId);

		for (HashMap<String, Object> liferay6Template : liferay6Templates) {
			_processTemplate(
				liferay6Template, ddmStructure, structureClassId,
				serviceContext, organizationMap);
		}
	}

	//	private static final long _DES_GLOBAL_GROUP_ID = 45008;

	private static final Log _log = LogFactoryUtil.getLog(
		AutoJournalConvert.class);

	@Reference
	private JournalMapLocalService _journalMapLocalService;

	@Reference
	private Liferay6FinderUtils _liferay6FinderUtils;

	@Reference
	private StructureMapLocalService _structureMapLocalService;

}