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

package ir.sain.cmsimporter.internal.iic;

import com.liferay.asset.display.page.model.AssetDisplayPageEntry;
import com.liferay.dynamic.data.mapping.model.DDMStructure;
import com.liferay.dynamic.data.mapping.model.DDMTemplate;
import com.liferay.journal.model.JournalFolder;
import com.liferay.layout.page.template.model.LayoutPageTemplateEntry;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.configuration.metatype.bnd.util.ConfigurableUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.xml.Document;
import com.liferay.portal.kernel.xml.Element;
import com.liferay.portal.kernel.xml.SAXReaderUtil;

import ir.sain.cmsimporter.convert.ConvertProcess;
import ir.sain.cmsimporter.internal.iic.configuration.IICInsuranceJournalArticleConvertConfiguration;
import ir.sain.cmsimporter.internal.liferay6.Liferay6BaseJournalConvert;
import ir.sain.cmsimporter.model.OrganizationMap;
import ir.sain.cmsimporter.source.SourceJournalArticle;
import ir.sain.cmsimporter.util.JournalUtil;
import ir.sain.cmsimporter.util.XMLLUtil;

import java.io.File;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;

/**
 * @author Mokhtar Hatampoor
 */
@Component(
        configurationPid = {
                "ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6Configuration",
                "ir.sain.cmsimporter.internal.iic.configuration.IICInsuranceJournalArticleConvertConfiguration",
                "ir.sain.cmsimporter.internal.liferay6.configuration.Liferay6DocumentConvertConfiguration"
        },
        immediate = true,
//		enabled = false,
        property = {
                "cms.importer.source.organization.key=" + IICOrganizationService.JOURNAL_KEY,
                "cms.importer.convert.resource.key=" + IICInsuranceJournalArticleConvert.KEY
        },
        service = ConvertProcess.class
)
//ساختار بیمه نامه ها
public class IICInsuranceJournalArticleConvert extends Liferay6BaseJournalConvert {
	public static final String KEY = "iic-insurance";

	@Override
	public String getKey() {
		return KEY;
	}

	@Override
	public boolean isEnabled() {
		return true;
	}

	@Activate
	@Modified
	protected void activate(Map<String, Object> properties) {
		Class<? extends IICInsuranceJournalArticleConvert> selClass =
			getClass();

		_log.warn(selClass.getName() + " has been Activated successfully");

		iicInsuranceJournalArticleConvertConfiguration =
			ConfigurableUtil.createConfigurable(
				IICInsuranceJournalArticleConvertConfiguration.class,
				properties);

		super.activate(properties);
	}

	@Override
	protected void doConvert(
			OrganizationMap organizationMap,
			HttpServletRequest httpServletRequest)
		throws Exception {

		_log.warn("Call " + getClass().getName() + "  doConvert ");

		_ddmStructureId =
			iicInsuranceJournalArticleConvertConfiguration.structureId();
		_ddmTemplateId =
			iicInsuranceJournalArticleConvertConfiguration.templateId();

		System.out.println("_ddmStructureId = " + _ddmStructureId);
		System.out.println("_ddmTemplateId = " + _ddmTemplateId);

		DDMStructure ddmStructure = ddmStructureLocalService.getDDMStructure(
			_ddmStructureId);
		DDMTemplate ddmTemplate = ddmTemplateLocalService.getDDMTemplate(
			_ddmTemplateId);

		_ddmStructureKey = ddmStructure.getStructureKey();
		_ddmTemplateKey = ddmTemplate.getTemplateKey();

		//        Service contexts

		ServiceContext layoutPageTemplateEntryServiceContext =
			getServiceContext(
				LayoutPageTemplateEntry.class.getName(), httpServletRequest);

		ServiceContext journalFolderServiceContext = getServiceContext(
			JournalFolder.class.getName(), httpServletRequest);

		ServiceContext assetDisplayPageEntryServiceContext = getServiceContext(
			AssetDisplayPageEntry.class.getName(), httpServletRequest);

		LayoutPageTemplateEntry layoutPageTemplateEntry =
			addOrFetchLayoutPageTemplateEntry(
				_ddmStructureId, ddmStructure.getName(getDefaultLocale()),
				organizationMap.getDesGroupId(),
				layoutPageTemplateEntryServiceContext);

		String[] journalArticleIds = getJournalArticleIds(
			getSourceOrganizationCompanyId(), organizationMap.getSrcGroupId(),
			_SRC_STRUCTURE_ID);

		_log.warn(
			"STARTING Convert Journal Articles with size : " +
				journalArticleIds.length);

		for (String journalArticleId : journalArticleIds) {
			try {
				_log.warn(
					"START converting Journal Article Id: " + journalArticleId);

				SourceJournalArticle sourceJournalArticle = getJournalArticle(
					getSourceOrganizationCompanyId(),
					organizationMap.getSrcGroupId(), journalArticleId);

				if (journalMapLocalService.alreadyConverted(
						sourceJournalArticle.getExternalReferenceCode())) {

					continue;
				}

				ServiceContext journalServiceContext =
					getJournalArticleServiceContext(
						sourceJournalArticle, httpServletRequest);

				String smallImageURL = getSmallImageURL(sourceJournalArticle);
				File smallImageFile = getSmallImageFile(sourceJournalArticle);

				String content = sourceJournalArticle.getContent();

				String[] availableLocals = XMLLUtil.getAvailableLocals(content);

				Element rootElement = XMLLUtil.readRootElement(content);

				Document document = SAXReaderUtil.createDocument();

				Element newRootElement = JournalUtil.getRootElement(
					document, availableLocals);

				Map<String, String> insTozihatMokhtasar =
					XMLLUtil.getFieldValuesMap(
						rootElement, "ins-tozihat-mokhtasar");

				Map<String, String> insAhdaf = XMLLUtil.getFieldValuesMap(
					rootElement, "ins-ahdaf");

				Map<String, String> insMoshtarian = XMLLUtil.getFieldValuesMap(
					rootElement, "ins-moshtarian");

				Map<String, String> insEstelahat = XMLLUtil.getFieldValuesMap(
					rootElement, "ins-estelahat");

				Map<String, String> insElzamGhanooni =
					XMLLUtil.getFieldValuesMap(
						rootElement, "ins-elzam-ghanooni");

				Map<String, String> insKhataratKhesarat =
					XMLLUtil.getFieldValuesMap(
						rootElement, "ins-khatarat-khesarat");

				Map<String, String> insSharayetOmoomi =
					XMLLUtil.getFieldValuesMap(
						rootElement, "ins-sharayet-omoomi");

				Map<String, String> insSharayetEkhtesasi =
					XMLLUtil.getFieldValuesMap(
						rootElement, "ins-sharayet-ekhtesasi");

				Map<String, String> insTosiye = XMLLUtil.getFieldValuesMap(
					rootElement, "ins-tosiye");

				Map<String, String> insKhesaratPardakhti =
					XMLLUtil.getFieldValuesMap(
						rootElement, "ins-khesarat-pardakhti");

				Map<String, String> insFaskh = XMLLUtil.getFieldValuesMap(
					rootElement, "ins-faskh");

				Map<String, String> insMadarekSodoor =
					XMLLUtil.getFieldValuesMap(
						rootElement, "ins-madarek-sodoor");

				Map<String, String> insMarahelSodoor =
					XMLLUtil.getFieldValuesMap(
						rootElement, "ins-marahel-sodoor");

				Map<String, String> insHadeaghalTaahodat =
					XMLLUtil.getFieldValuesMap(
						rootElement, "ins-hadeaghal-taahodat");

				Map<String, String> insJadvalMohasebe =
					XMLLUtil.getFieldValuesMap(
						rootElement, "ins-jadval-mohasebe");

				Map<String, String> insSharayetTashilat =
					XMLLUtil.getFieldValuesMap(
						rootElement, "ins-sharayet-tashilat");

				Map<String, String> insTakhfifatJaraem =
					XMLLUtil.getFieldValuesMap(
						rootElement, "ins-takhfifat-jaraem");

				Map<String, String> insMarakezKharid =
					XMLLUtil.getFieldValuesMap(
						rootElement, "ins-marakez-kharid");

				Map<String, String> insFormDasti = XMLLUtil.getFieldValuesMap(
					rootElement, "ins-form-dasti");

				Map<String, String> insLinkKharid = XMLLUtil.getFieldValuesMap(
					rootElement, "ins-link-kharid");

				Map<String, String> insMadarekKhesarat =
					XMLLUtil.getFieldValuesMap(
						rootElement, "ins-madarek-khesarat");

				Map<String, String> insDaryaftKhesarat =
					XMLLUtil.getFieldValuesMap(
						rootElement, "ins-daryaft-khesarat");

				Map<String, String> insSaghfPardakht =
					XMLLUtil.getFieldValuesMap(
						rootElement, "ins-saghf-pardakht");

				Map<String, String> insMahdoodeShomool =
					XMLLUtil.getFieldValuesMap(
						rootElement, "ins-mahdoode-shomool");

				Map<String, String> insMohasebeKhesarat =
					XMLLUtil.getFieldValuesMap(
						rootElement, "ins-mohasebe-khesarat");

				Map<String, String> insFarayandDakheli =
					XMLLUtil.getFieldValuesMap(
						rootElement, "ins-farayand-dakheli");

				Map<String, String> insMohasebeBime =
					XMLLUtil.getFieldValuesMap(
						rootElement, "ins-mohasebe-bime");

				Map<String, String> insNarmafzarSodoor =
					XMLLUtil.getFieldValuesMap(
						rootElement, "ins-narmafzar-sodoor");

				Map<String, String> insFarayandKhesarat =
					XMLLUtil.getFieldValuesMap(
						rootElement, "ins-farayand-khesarat");

				Map<String, String> insKarshenasiHadese =
					XMLLUtil.getFieldValuesMap(
						rootElement, "ins-karshenasi-hadese");

				Map<String, String> insSodorElhaghi =
					XMLLUtil.getFieldValuesMap(
						rootElement, "ins-sodor-elhaghi");

				Map<String, String> insTamdid = XMLLUtil.getFieldValuesMap(
					rootElement, "ins-tamdid");

				Map<String, String> insPorseshPasokh =
					XMLLUtil.getFieldValuesMap(
						rootElement, "ins-porsesh-pasokh");

				Map<String, String> insEshkaldar = XMLLUtil.getFieldValuesMap(
					rootElement, "ins-eshkaldar");

				Map<String, String> insAmozeshiFani =
					XMLLUtil.getFieldValuesMap(
						rootElement, "ins-amozeshi-fani");

				Map<String, String> insKhesaratMotedavel =
					XMLLUtil.getFieldValuesMap(
						rootElement, "ins-khesarat-motedavel");

				Map<String, String> insForsatTejari =
					XMLLUtil.getFieldValuesMap(
						rootElement, "ins-forsat-tejari");

				Map<String, String> insRiskForsat = XMLLUtil.getFieldValuesMap(
					rootElement, "ins-risk-forsat");

				Map<String, String> insModiriatRisk =
					XMLLUtil.getFieldValuesMap(
						rootElement, "ins-modiriat-risk");

				Map<String, String> insHiteKarshenasan =
					XMLLUtil.getFieldValuesMap(
						rootElement, "ins-hite-karshenasan");

				String insTasvir = XMLLUtil.getFieldValue(
					rootElement, "ins-tasvir");

				String insTasvirDakhel = XMLLUtil.getFieldValue(
					rootElement, "ins-tasvir-dakhel");

				String insTasvirKharej = XMLLUtil.getFieldValue(
					rootElement, "ins-tasvir-kharej");

				Map<String, String> insTozihat = XMLLUtil.getFieldValuesMap(
					rootElement, "ins-tozihat");

				if (insTozihatMokhtasar != null) {
					insTozihatMokhtasar = replaceOldLinks(insTozihatMokhtasar);
				}

				if (insAhdaf != null) {
					insAhdaf = replaceOldLinks(insAhdaf);
				}

				if (insMoshtarian != null) {
					insMoshtarian = replaceOldLinks(insMoshtarian);
				}

				if (insEstelahat != null) {
					insEstelahat = replaceOldLinks(insEstelahat);
				}

				if (insElzamGhanooni != null) {
					insElzamGhanooni = replaceOldLinks(insElzamGhanooni);
				}

				if (insKhataratKhesarat != null) {
					insKhataratKhesarat = replaceOldLinks(insKhataratKhesarat);
				}

				if (insSharayetOmoomi != null) {
					insSharayetOmoomi = replaceOldLinks(insSharayetOmoomi);
				}

				if (insSharayetEkhtesasi != null) {
					insSharayetEkhtesasi = replaceOldLinks(
						insSharayetEkhtesasi);
				}

				if (insTosiye != null) {
					insTosiye = replaceOldLinks(insTosiye);
				}

				if (insKhesaratPardakhti != null) {
					insKhesaratPardakhti = replaceOldLinks(
						insKhesaratPardakhti);
				}

				if (insFaskh != null) {
					insFaskh = replaceOldLinks(insFaskh);
				}

				if (insMadarekSodoor != null) {
					insMadarekSodoor = replaceOldLinks(insMadarekSodoor);
				}

				if (insMarahelSodoor != null) {
					insMarahelSodoor = replaceOldLinks(insMarahelSodoor);
				}

				if (insHadeaghalTaahodat != null) {
					insHadeaghalTaahodat = replaceOldLinks(
						insHadeaghalTaahodat);
				}

				if (insJadvalMohasebe != null) {
					insJadvalMohasebe = replaceOldLinks(insJadvalMohasebe);
				}

				if (insSharayetTashilat != null) {
					insSharayetTashilat = replaceOldLinks(insSharayetTashilat);
				}

				if (insTakhfifatJaraem != null) {
					insTakhfifatJaraem = replaceOldLinks(insTakhfifatJaraem);
				}

				if (insMarakezKharid != null) {
					insMarakezKharid = replaceOldLinks(insMarakezKharid);
				}

				if (insFormDasti != null) {
					insFormDasti = replaceOldLinks(insFormDasti);
				}

				if (insLinkKharid != null) {
					insLinkKharid = replaceOldLinks(insLinkKharid);
				}

				if (insMadarekKhesarat != null) {
					insMadarekKhesarat = replaceOldLinks(insMadarekKhesarat);
				}

				if (insDaryaftKhesarat != null) {
					insDaryaftKhesarat = replaceOldLinks(insDaryaftKhesarat);
				}

				if (insSaghfPardakht != null) {
					insSaghfPardakht = replaceOldLinks(insSaghfPardakht);
				}

				if (insMahdoodeShomool != null) {
					insMahdoodeShomool = replaceOldLinks(insMahdoodeShomool);
				}

				if (insMohasebeKhesarat != null) {
					insMohasebeKhesarat = replaceOldLinks(insMohasebeKhesarat);
				}

				if (insFarayandDakheli != null) {
					insFarayandDakheli = replaceOldLinks(insFarayandDakheli);
				}

				if (insMohasebeBime != null) {
					insMohasebeBime = replaceOldLinks(insMohasebeBime);
				}

				if (insNarmafzarSodoor != null) {
					insNarmafzarSodoor = replaceOldLinks(insNarmafzarSodoor);
				}

				if (insFarayandKhesarat != null) {
					insFarayandKhesarat = replaceOldLinks(insFarayandKhesarat);
				}

				if (insKarshenasiHadese != null) {
					insKarshenasiHadese = replaceOldLinks(insKarshenasiHadese);
				}

				if (insSodorElhaghi != null) {
					insSodorElhaghi = replaceOldLinks(insSodorElhaghi);
				}

				if (insTamdid != null) {
					insTamdid = replaceOldLinks(insTamdid);
				}

				if (insPorseshPasokh != null) {
					insPorseshPasokh = replaceOldLinks(insPorseshPasokh);
				}

				if (insEshkaldar != null) {
					insEshkaldar = replaceOldLinks(insEshkaldar);
				}

				if (insAmozeshiFani != null) {
					insAmozeshiFani = replaceOldLinks(insAmozeshiFani);
				}

				if (insKhesaratMotedavel != null) {
					insKhesaratMotedavel = replaceOldLinks(
						insKhesaratMotedavel);
				}

				if (insForsatTejari != null) {
					insForsatTejari = replaceOldLinks(insForsatTejari);
				}

				if (insRiskForsat != null) {
					insRiskForsat = replaceOldLinks(insRiskForsat);
				}

				if (insModiriatRisk != null) {
					insModiriatRisk = replaceOldLinks(insModiriatRisk);
				}

				if (insHiteKarshenasan != null) {
					insHiteKarshenasan = replaceOldLinks(insHiteKarshenasan);
				}

				if (insTozihat != null) {
					insTozihat = replaceOldLinks(insTozihat);
				}

				addDynamicElement(
					newRootElement, "ins_tozihat_mokhtasar",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insTozihatMokhtasar);

				addDynamicElement(
					newRootElement, "ins_ahdaf",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insAhdaf);

				addDynamicElement(
					newRootElement, "ins_moshtarian",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insMoshtarian);

				addDynamicElement(
					newRootElement, "ins_estelahat",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insEstelahat);

				addDynamicElement(
					newRootElement, "ins_elzam_ghanooni",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insElzamGhanooni);

				addDynamicElement(
					newRootElement, "ins_khatarat_khesarat",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insKhataratKhesarat);

				addDynamicElement(
					newRootElement, "ins_sharayet_omoomi",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insSharayetOmoomi);

				addDynamicElement(
					newRootElement, "ins_sharayet_ekhtesasi",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insSharayetEkhtesasi);

				addDynamicElement(
					newRootElement, "ins_tosiye",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insTosiye);

				addDynamicElement(
					newRootElement, "ins_khesarat_pardakhti",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insKhesaratPardakhti);

				addDynamicElement(
					newRootElement, "ins_faskh",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insFaskh);

				addDynamicElement(
					newRootElement, "ins_madarek_sodoor",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insMadarekSodoor);

				addDynamicElement(
					newRootElement, "ins_marahel_sodoor",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insMarahelSodoor);

				addDynamicElement(
					newRootElement, "ins_hadeaghal_taahodat",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insHadeaghalTaahodat);

				addDynamicElement(
					newRootElement, "ins_jadval_mohasebe",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insJadvalMohasebe);

				addDynamicElement(
					newRootElement, "ins_sharayet_tashilat",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insSharayetTashilat);

				addDynamicElement(
					newRootElement, "ins_takhfifat_jaraem",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insTakhfifatJaraem);

				addDynamicElement(
					newRootElement, "ins_marakez_kharid",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insMarakezKharid);

				addDynamicElement(
					newRootElement, "ins_form_dasti",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insFormDasti);

				addDynamicElement(
					newRootElement, "ins_link_kharid",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insLinkKharid);

				addDynamicElement(
					newRootElement, "ins_madarek_khesarat",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insMadarekKhesarat);

				addDynamicElement(
					newRootElement, "ins_daryaft_khesarat",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insDaryaftKhesarat);

				addDynamicElement(
					newRootElement, "ins_saghf_pardakht",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insSaghfPardakht);

				addDynamicElement(
					newRootElement, "ins_mahdoode_shomool",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insMahdoodeShomool);

				addDynamicElement(
					newRootElement, "ins_mohasebe_khesarat",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insMohasebeKhesarat);

				addDynamicElement(
					newRootElement, "ins_farayand_dakheli",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insFarayandDakheli);

				addDynamicElement(
					newRootElement, "ins_mohasebe_bime",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insMohasebeBime);

				addDynamicElement(
					newRootElement, "ins_narmafzar_sodoor",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insNarmafzarSodoor);

				addDynamicElement(
					newRootElement, "ins_farayand_khesarat",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insFarayandKhesarat);

				addDynamicElement(
					newRootElement, "ins_karshenasi_hadese",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insKarshenasiHadese);

				addDynamicElement(
					newRootElement, "ins_sodor_elhaghi",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insSodorElhaghi);

				addDynamicElement(
					newRootElement, "ins_tamdid",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insTamdid);

				addDynamicElement(
					newRootElement, "ins_porsesh_pasokh",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insPorseshPasokh);

				addDynamicElement(
					newRootElement, "ins_eshkaldar",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insEshkaldar);

				addDynamicElement(
					newRootElement, "ins_amozeshi_fani",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insAmozeshiFani);

				addDynamicElement(
					newRootElement, "ins_khesarat_motedavel",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insKhesaratMotedavel);

				addDynamicElement(
					newRootElement, "ins_forsat_tejari",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insForsatTejari);

				addDynamicElement(
					newRootElement, "ins_risk_forsat",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insRiskForsat);

				addDynamicElement(
					newRootElement, "ins_modiriat_risk",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insModiriatRisk);

				addDynamicElement(
					newRootElement, "ins_hite_karshenasan",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insHiteKarshenasan);

				addDynamicDocumentElement(
					newRootElement, "ins_tasvir",
					JournalUtil.DOCUMENT_TYPE_DOCUMENT,
					JournalUtil.ELEMENT_TYPE_DOCUMENT_LIBRARY,
					JournalUtil.ELEMENT_INDEX_TYPE_NONE, getInstanceId(),
					getLiferayFileEntry(insTasvir));

				addDynamicDocumentElement(
					newRootElement, "ins_tasvir_dakhel",
					JournalUtil.DOCUMENT_TYPE_DOCUMENT,
					JournalUtil.ELEMENT_TYPE_DOCUMENT_LIBRARY,
					JournalUtil.ELEMENT_INDEX_TYPE_NONE, getInstanceId(),
					getLiferayFileEntry(insTasvirDakhel));

				addDynamicDocumentElement(
					newRootElement, "ins_tasvir_kharej",
					JournalUtil.DOCUMENT_TYPE_DOCUMENT,
					JournalUtil.ELEMENT_TYPE_DOCUMENT_LIBRARY,
					JournalUtil.ELEMENT_INDEX_TYPE_NONE, getInstanceId(),
					getLiferayFileEntry(insTasvirKharej));

				addDynamicElement(
					newRootElement, "ins_tozihat",
					JournalUtil.ELEMENT_TYPE_TEXT_AREA,
					JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
					insTozihat);

				_log.info("Final Content: " + document.asXML());

				//				if (true) {
				//					continue;
				//				}

				journalMapLocalService.addJournalMap(
					organizationMap.getSrcGroupId(),
					sourceJournalArticle.getExternalReferenceCode(), getKey(),
					organizationMap.getDesGroupId(), StringPool.BLANK,
					ddmStructure.getName(getDefaultLocale()),
					getFieldMap(sourceJournalArticle.getTitleMap()),
					getFieldMap(sourceJournalArticle.getDescriptionMap()),
					document.asXML(), _ddmStructureKey, _ddmStructureId,
					_ddmTemplateKey, sourceJournalArticle.getModifiedDate(),
					sourceJournalArticle.getModifiedDate(),
					sourceJournalArticle.getModifiedDate(),
					layoutPageTemplateEntry, true,
					((smallImageFile != null) && smallImageFile.exists()) ||
					Validator.isNotNull(smallImageURL),
					smallImageURL, smallImageFile, journalFolderServiceContext,
					journalServiceContext, assetDisplayPageEntryServiceContext);

				_log.warn(
					"Finished converting of Journal Article with Id: " +
						journalArticleId);
			}
			catch (Exception exception) {
				_log.error(exception);
			}
		}

		_log.warn(
			"Completed - Finished Converting Journal Articles with size: " +
				journalArticleIds.length);
	}

	protected volatile IICInsuranceJournalArticleConvertConfiguration
		iicInsuranceJournalArticleConvertConfiguration;

	private static final String _SRC_STRUCTURE_ID = "31481";

	private static final Log _log = LogFactoryUtil.getLog(
		IICArticleJournalArticleConvert.class);

	private long _ddmStructureId;
	private String _ddmStructureKey;
	private long _ddmTemplateId;
	private String _ddmTemplateKey;

}