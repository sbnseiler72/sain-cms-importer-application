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

import com.liferay.petra.string.StringPool;
import com.liferay.petra.xml.XMLUtil;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.ArrayUtil;
import com.liferay.portal.kernel.util.LocaleUtil;
import com.liferay.portal.kernel.util.StringUtil;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.xml.Document;
import com.liferay.portal.kernel.xml.DocumentException;
import com.liferay.portal.kernel.xml.Element;
import com.liferay.portal.kernel.xml.SAXReaderUtil;

import java.io.IOException;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Stream;

/**
 * @author Nader Jafari
 */
public class XMLLUtil {

	public static String[] getAvailableLocals(Locale[] locales) {
		Stream<Locale> stream = Arrays.stream(locales);

		return stream.map(
			LanguageUtil::getLanguageId
		).toArray(
			String[]::new
		);
	}

	public static String[] getAvailableLocals(String xmlDocument) {
		if (Validator.isNull(xmlDocument)) {
			return new String[0];
		}

		Element rootElement = readRootElement(xmlDocument);

		if (rootElement == null) {
			return new String[0];
		}

		String availableLocales = rootElement.attributeValue(
			"available-locales");

		if (availableLocales == null) {
			return new String[0];
		}

		return StringUtil.split(availableLocales);
	}

	public static String getContent(Element element)
		throws DocumentException, IOException {

		String fieldValue = null;

		Element contentElement = element.element("dynamic-content");

		if (contentElement != null) {
			fieldValue = contentElement.getText();
		}

		return fieldValue;
	}

	public static String getDefaultLocal(String xmlDocument) {
		if (Validator.isNull(xmlDocument)) {
			return null;
		}

		Element rootElement = readRootElement(xmlDocument);

		if (rootElement == null) {
			return StringPool.BLANK;
		}

		return rootElement.attributeValue("default-locale");
	}

	public static Element getElement(
			Element rootElement, String elementNameAttribute)
		throws DocumentException, IOException {

		Element element = null;

		for (Element selElement : rootElement.elements()) {
			String elName = selElement.attributeValue("name", StringPool.BLANK);

			if (elName.equals(elementNameAttribute)) {
				element = selElement;
			}
		}

		return element;
	}

	public static Element[] getElements(
		Element rootElement, String elementName) {

		Element[] elements = new Element[0];

		for (Element element : rootElement.elements()) {
			String elName = element.attributeValue("name", StringPool.BLANK);

			if (elName.equals(elementName)) {
				elements = ArrayUtil.append(elements, element);
			}
		}

		return elements;
	}

	public static String getElementValue(
		String xmlDocument, String elementName) {

		if (Validator.isNull(xmlDocument)) {
			return StringPool.BLANK;
		}

		Element rootElement = readRootElement(xmlDocument);
		String fieldValue = null;

		Element element = rootElement.element(elementName);

		if (element != null) {
			fieldValue = element.getText();
		}

		return fieldValue;
	}

	public static String getElementValue(
		String xmlDocument, String elementName, String languageId) {

		if (Validator.isNull(xmlDocument)) {
			return StringPool.BLANK;
		}

		Element rootElement = readRootElement(xmlDocument);

		if (rootElement == null) {
			return StringPool.BLANK;
		}

		String fieldValue = null;

		List<Element> elements = rootElement.elements();

		for (Element element : elements) {
			String elementLanguageId = element.attributeValue("language-id");

			String name = element.getName();

			if (name.equals(elementName) &&
				elementLanguageId.equals(languageId)) {

				fieldValue = element.getText();

				break;
			}
		}

		return fieldValue;
	}

	public static Map<String, String> getElementValues(
		String xmlDocument, String elementName) {

		if (Validator.isNull(xmlDocument)) {
			return new HashMap<>(0);
		}

		String[] languageIds = getAvailableLocals(xmlDocument);

		Map<String, String> fieldValues = new HashMap<>(0);

		for (String languageId : languageIds) {
			String fieldValue = getElementValue(
				xmlDocument, elementName, languageId);

			if (Validator.isNotNull(fieldValue)) {
				fieldValues.put(languageId, fieldValue);
			}
		}

		return fieldValues;
	}

	public static Map<String, String> getElementValues(
		String xmlDocument, String elementName, String[] languageIds) {

		if (Validator.isNull(xmlDocument)) {
			return new HashMap<>(0);
		}

		String defaultSiteLanguageId = LanguageUtil.getLanguageId(
			LocaleUtil.getSiteDefault());

		Map<String, String> fieldValues = new HashMap<>(0);

		if (!Validator.isXml(xmlDocument)) {
			for (String languageId : languageIds) {
				fieldValues.put(languageId, xmlDocument);
			}
		}

		for (String languageId : languageIds) {
			String fieldValue = getElementValue(
				xmlDocument, elementName, languageId);

			if (Validator.isNotNull(fieldValue)) {
				fieldValues.put(languageId, fieldValue);
			}
		}

		if (!fieldValues.containsKey(defaultSiteLanguageId) &&
			!fieldValues.isEmpty()) {

			Collection<String> values = fieldValues.values();

			Iterator<String> iteratored = values.iterator();

			fieldValues.put(defaultSiteLanguageId, iteratored.next());
		}

		return fieldValues;
	}

	public static String getFieldDynamicContent(Element element) {
		Element dynamicContentElement = element.element("dynamic-content");

		return dynamicContentElement.getText();
	}

	public static Map<String, String> getFieldDynamicContentMap(
		Element element) {

		Locale defaultLocale = LocaleUtil.getDefault();
		Map<String, String> fieldValues = new HashMap<>(0);
		List<Element> elements = element.elements("dynamic-content");

		for (Element dynamicContentElement : elements) {
			String elementLanguageId = dynamicContentElement.attributeValue(
				"language-id");
           _log.info("elementLanguageId = " + elementLanguageId);

			if (Validator.isNull(elementLanguageId)) {
				elementLanguageId = LocaleUtil.toLanguageId(defaultLocale);
			}

			String fieldValue = dynamicContentElement.getText();

            _log.info("fieldValue = " + fieldValue);

			if (Validator.isNotNull(fieldValue)) {
				fieldValues.put(elementLanguageId, fieldValue);
			}
		}

		return fieldValues;
	}

	public static String getFieldValue(
			Element rootElement, String elementNameAttribute)
		throws DocumentException, IOException {

		String fieldValue = null;

		for (Element element : rootElement.elements()) {
			String elName = element.attributeValue("name", StringPool.BLANK);

			if (elName.equals(elementNameAttribute)) {
				Element contentElement = element.element("dynamic-content");

				fieldValue = contentElement.getText();
			}
		}

		return fieldValue;
	}

	public static String[] getFieldValues(
		Element rootElement, String elementName) {

		String[] fieldNames = {};

		for (Element element : rootElement.elements()) {
			String elName = element.attributeValue("name", StringPool.BLANK);

			if (elName.equals(elementName)) {
				Element contentElement = element.element("dynamic-content");

				fieldNames = ArrayUtil.append(
					fieldNames, contentElement.getText());
			}
		}

		return fieldNames;
	}

	public static Map<String, String> getFieldValuesMap(
		Element rootElement, String elementNameAttribute) {

		Map<String, String> fieldValues = new HashMap<>(0);

		for (Element element : rootElement.elements()) {
			String elName = element.attributeValue("name", StringPool.BLANK);

			if (elName.equals(elementNameAttribute)) {
				fieldValues = getFieldDynamicContentMap(element);
			}
		}

		return fieldValues;
	}

	public static Element readRootElement(String xmlContent) {
		if (!Validator.isXml(xmlContent)) {
			return null;
		}

		Document document = null;

		try {
			xmlContent = XMLUtil.fixProlog(xmlContent);
			xmlContent = XMLUtil.stripInvalidChars(xmlContent);

			document = SAXReaderUtil.read(xmlContent);

			return document.getRootElement();
		}
		catch (DocumentException documentException) {
			_log.warn("Unable to pars " + xmlContent);
			_log.error(documentException.getMessage());
		}

		return null;
	}

	private static final Log _log = LogFactoryUtil.getLog(XMLLUtil.class);

}
