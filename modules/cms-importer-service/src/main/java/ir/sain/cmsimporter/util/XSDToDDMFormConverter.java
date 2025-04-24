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

package ir.sain.cmsimporter.util;

import com.liferay.dynamic.data.mapping.model.DDMForm;
import com.liferay.dynamic.data.mapping.model.DDMFormField;
import com.liferay.dynamic.data.mapping.model.DDMFormFieldOptions;
import com.liferay.dynamic.data.mapping.model.LocalizedValue;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.LocaleUtil;
import com.liferay.portal.kernel.util.Validator;

import java.io.StringReader;

import java.net.URLDecoder;

import java.nio.charset.StandardCharsets;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import org.xml.sax.InputSource;

/**
 * @author S.Abolfazl Eftekhari
 */
public class XSDToDDMFormConverter {

	public static DDMForm convertXSDToDDMForm(String xsd) throws Exception {
		_fieldNameMap.clear();

		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();

		DocumentBuilder builder = factory.newDocumentBuilder();

		Document document = builder.parse(
			new InputSource(new StringReader(xsd)));

		Element rootElement = document.getDocumentElement();

		DDMForm ddmForm = _createBaseDDMForm();

		NodeList dynamicElements = _getRootElements(
			rootElement, "dynamic-element");

		for (int i = 0; i < dynamicElements.getLength(); i++) {
			Element element = (Element)dynamicElements.item(i);

			String name = _decodeFieldName(element.getAttribute("name"));
			String type = _decodeFieldName(element.getAttribute("type"));

			_log.info("Root Element " + name);

			DDMFormField ddmFormField = _convertElementToDDMFormField(
				element, "");

			if (ddmFormField != null) {
				ddmForm.addDDMFormField(ddmFormField);
			}
			else {
				_log.warn("Not supported " + name + "::" + type);
			}
		}

		return ddmForm;
	}

	public static String generateUniqueName(String name, String parentName) {
		String uniqueName =
			Validator.isNull(parentName) ? name : parentName + "_" + name;

		uniqueName = uniqueName.replace('-', '_');
		uniqueName = uniqueName.replace(' ', '_');

		_fieldNameMap.putIfAbsent(name, uniqueName);

		//		return URLEncoder.encode(uniqueName);

		return uniqueName;
	}

	public static Map<String, String> getAllFieldsName() {
		return new HashMap<>(_fieldNameMap);
	}

	private static void _addNestedFields(
		DDMFormField ddmFormField, Element element, String parentName) {

		NodeList nestedElements = _getRootElements(element, "dynamic-element");

		for (int i = 0; i < nestedElements.getLength(); i++) {
			Element nestedElement = (Element)nestedElements.item(i);

			DDMFormField selDDLFOrmField = _convertElementToDDMFormField(
				nestedElement, parentName);

			if (selDDLFOrmField != null) {
				ddmFormField.addNestedDDMFormField(selDDLFOrmField);
			}
		}
	}

	private static DDMFormField _convertElementToDDMFormField(
		Element element, String parentName) {

		String name = _decodeFieldName(element.getAttribute("name"));

		String liferay6Type = element.getAttribute("type");

		_log.info(
			"Convert Filed " + parentName + " > " + name + "::" + liferay6Type);

		String type = _mapType(liferay6Type);

		String uniqueName = generateUniqueName(name, parentName);

		DDMFormField ddmFormField = new DDMFormField(uniqueName, type);

		_setFieldProperties(ddmFormField, element);
		_setFieldValues(ddmFormField, element);

		if (liferay6Type.equals("select") || liferay6Type.equals("list")) {
			_setFieldOptions(ddmFormField, element);
		}

		if (liferay6Type.equals("select") || liferay6Type.equals("list") ||
			liferay6Type.equals("text") ||
			liferay6Type.equals("link_to_layout") ||
			liferay6Type.equals("wcm-image") ||
			liferay6Type.equals("ddm-text-html") ||
			liferay6Type.equals("ddm-documentlibrary") ||
			liferay6Type.equals("textarea") ||
			liferay6Type.equals(JournalUtil.ELEMENT_TYPE_DOCUMENT_LIBRARY) ||
			liferay6Type.equals(JournalUtil.ELEMENT_TYPE_IMAGE) ||
			liferay6Type.equals(JournalUtil.ELEMENT_TYPE_TEXT_AREA) ||
			liferay6Type.equals(JournalUtil.ELEMENT_TYPE_TEXT_BOX) ||
			liferay6Type.equals(JournalUtil.ELEMENT_TYPE_BOOLEAN)) {

			_addNestedFields(ddmFormField, element, uniqueName);
		}
		else {
			return null;
		}

		return ddmFormField;
	}

	private static DDMForm _createBaseDDMForm() {
		DDMForm ddmForm = new DDMForm();

		ddmForm.addAvailableLocale(LocaleUtil.US);
		ddmForm.addAvailableLocale(_FARSI_LOCALE);
		ddmForm.setDefaultLocale(_FARSI_LOCALE);

		return ddmForm;
	}

	private static String _decodeFieldName(String name) {
		//TODO: Why???

		try {
			return URLDecoder.decode(name, StandardCharsets.UTF_8.name());
		}
		catch (Exception exception) {
			return name;
		}
	}

	private static NodeList _getRootElements(
		Element rootElement, String tagName) {

		List<Element> rootElements = new ArrayList<>();
		NodeList allElements = rootElement.getChildNodes();

		for (int i = 0; i < allElements.getLength(); i++) {
			if (allElements.item(i) instanceof Element) {
				Element element = (Element)allElements.item(i);

				String tagName1 = element.getTagName();

				if (tagName1.equals(tagName)) {
					rootElements.add(element);
				}
			}
		}

		return new NodeList() {

			@Override
			public int getLength() {
				return rootElements.size();
			}

			@Override
			public Node item(int index) {
				return rootElements.get(index);
			}

		};
	}

	private static String _mapDataType(String liferay6Type) {
		switch (liferay6Type) {
			case "image":
				return "image";
			case "document_library":
				return "document-library";
			case "boolean":
				return "boolean";
			case "link_to_layout":
				return "link-to-page";
			default:
				return "string";
		}
	}

	private static String _mapType(String liferay6Type) {
		switch (liferay6Type) {
			case "text_area":
			case "ddm-text-html":
				return "ddm-text-html";
			case "text_box":
			case "textarea":
				return "textarea";
			case "image":
			case "wcm-image":
				return "ddm-image";
			case "document_library":
			case "ddm-documentlibrary":
				return "ddm-documentlibrary";
			case "checkbox":
			case "boolean":
				return "checkbox";
			case "list":
			case "select":
			case "multi-list":
				return "select";
			case "link_to_layout":
				return "ddm-link-to-page";
			default:
				return "text";
		}
	}

	private static void _processMetaDataEntry(
		Element entry, LocalizedValue label, LocalizedValue predefinedValue,
		LocalizedValue tip, DDMFormField ddmFormField) {

		String entryName = entry.getAttribute("name");
		String value = entry.getTextContent();

		switch (entryName) {
			case "label":
				label.addString(_FARSI_LOCALE, value);
				label.addString(LocaleUtil.US, value);

				break;
			case "predefinedValue":
				predefinedValue.addString(_FARSI_LOCALE, value);
				predefinedValue.addString(LocaleUtil.US, value);

				break;
			case "tip":
				tip.addString(_FARSI_LOCALE, value);
				tip.addString(LocaleUtil.US, value);

				break;
			case "required":
				ddmFormField.setRequired(Boolean.parseBoolean(value));

				break;
		}
	}

	private static void _setDefaultValues(
		LocalizedValue label, LocalizedValue predefinedValue, String name) {

		label.addString(_FARSI_LOCALE, name);
		label.addString(LocaleUtil.US, name);
		predefinedValue.addString(_FARSI_LOCALE, "");
		predefinedValue.addString(LocaleUtil.US, "");
	}

	private static void _setFieldOptions(
		DDMFormField ddmFormField, Element element) {

		DDMFormFieldOptions options = new DDMFormFieldOptions();

		options.setDefaultLocale(_FARSI_LOCALE);

		NodeList optionElements = _getRootElements(element, "dynamic-element");

		for (int i = 0; i < optionElements.getLength(); i++) {
			Element optionElement = (Element)optionElements.item(i);

			//			String optionName = optionElement.getAttribute("name");
			String optionValue = optionElement.getAttribute("value");

			options.addOptionLabel(
				optionValue, _FARSI_LOCALE, _decodeFieldName(optionValue));
			options.addOptionLabel(optionValue, LocaleUtil.US, optionValue);
		}

		ddmFormField.setDDMFormFieldOptions(options);
	}

	private static void _setFieldProperties(
		DDMFormField ddmFormField, Element element) {

		ddmFormField.setDataType(_mapDataType(element.getAttribute("type")));

		String indexType = element.getAttribute("index-type");

		if (indexType.isEmpty()) {
			indexType = "keyword";
		}

		ddmFormField.setIndexType(indexType);
		ddmFormField.setLocalizable(true);
		ddmFormField.setReadOnly(false);
		ddmFormField.setRepeatable(
			Boolean.parseBoolean(element.getAttribute("repeatable")));
		ddmFormField.setRequired(false);
		ddmFormField.setShowLabel(true);
	}

	private static void _setFieldValues(
		DDMFormField ddmFormField, Element element) {

		LocalizedValue label = new LocalizedValue(_FARSI_LOCALE);
		LocalizedValue predefinedValue = new LocalizedValue(_FARSI_LOCALE);
		LocalizedValue tip = new LocalizedValue(_FARSI_LOCALE);

		NodeList metaData = _getRootElements(element, "meta-data");

		if (metaData.getLength() > 0) {
			Element metaDataElement = (Element)metaData.item(0);

			NodeList entries = _getRootElements(metaDataElement, "entry");

			for (int i = 0; i < entries.getLength(); i++) {
				Element entry = (Element)entries.item(i);

				_processMetaDataEntry(
					entry, label, predefinedValue, tip, ddmFormField);
			}
		}
		else {
			_setDefaultValues(
				label, predefinedValue, element.getAttribute("name"));
		}

		ddmFormField.setLabel(label);
		ddmFormField.setPredefinedValue(predefinedValue);
		ddmFormField.setTip(tip);
	}

	private static final Locale _FARSI_LOCALE = LocaleUtil.fromLanguageId(
		"fa_IR");

	private static final Log _log = LogFactoryUtil.getLog(
		XSDToDDMFormConverter.class);

	private static final Map<String, String> _fieldNameMap = new HashMap<>();

}