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

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.LocaleUtil;

import java.io.ByteArrayInputStream;
import java.io.IOException;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import org.xml.sax.SAXException;

/**
 * @author S.Abolfazl Eftekhari
 */
public class XMLParserUtil {

	public static Map<Locale, String> getElementNameToHashMap(
		String xml, String element) {

		Map<Locale, String> localeStringMap = new HashMap<>();

		if ((xml == null) || xml.isEmpty() || (element == null) ||
			element.isEmpty()) {

			_log.warn("Invalid input: XML or element name is empty");

			return localeStringMap;
		}

		try {
			Document document = _parseXmlDocument(xml);

			NodeList nameNodes = document.getElementsByTagName(element);

			_populateLocaleStringMap(nameNodes, localeStringMap);

			_handleSingleElementCase(localeStringMap);
		}
		catch (Exception exception) {
			String nameValue = xml;

			Locale faIrLocale = LocaleUtil.fromLanguageId("fa_IR");

			localeStringMap.put(faIrLocale, nameValue);

			_log.warn("Error parsing XML" + exception.getMessage());
			_log.warn("XML: " + xml);
		}

		return localeStringMap;
	}

	private static void _handleSingleElementCase(
		Map<Locale, String> localeStringMap) {

		if (localeStringMap.size() == 1) {
			Locale faIrLocale = LocaleUtil.fromLanguageId("fa_IR");

			if (localeStringMap.containsKey(faIrLocale)) {
				localeStringMap.put(Locale.US, localeStringMap.get(faIrLocale));
			}
		}
	}

	private static Document _parseXmlDocument(String xml)
		throws IOException, ParserConfigurationException, SAXException {

		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();

		DocumentBuilder builder = factory.newDocumentBuilder();

		return builder.parse(new ByteArrayInputStream(xml.getBytes()));
	}

	private static void _populateLocaleStringMap(
		NodeList nameNodes, Map<Locale, String> localeStringMap) {

		for (int i = 0; i < nameNodes.getLength(); i++) {
			Element nameElement = (Element)nameNodes.item(i);

			String languageId = nameElement.getAttribute("language-id");
			String nameValue = nameElement.getTextContent();

			Locale locale = Locale.forLanguageTag(languageId.replace('_', '-'));

			localeStringMap.put(locale, nameValue);
		}
	}

	private static final Log _log = LogFactoryUtil.getLog(XMLParserUtil.class);

}