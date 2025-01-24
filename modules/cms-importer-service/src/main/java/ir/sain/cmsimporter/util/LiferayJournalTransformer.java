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

import com.liferay.portal.kernel.repository.model.FileEntry;
import com.liferay.portal.kernel.util.LocaleUtil;
import com.liferay.portal.kernel.util.PwdGenerator;
import com.liferay.portal.kernel.xml.Document;
import com.liferay.portal.kernel.xml.Element;
import com.liferay.portal.kernel.xml.SAXReaderUtil;

import ir.sain.cmsimporter.internal.liferay6.Liferay6BaseJournalConvert;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
 * @author S.Abolfazl Eftekhari
 */
public class LiferayJournalTransformer extends Liferay6BaseJournalConvert {

	public String getInstanceId() {
		return PwdGenerator.getPassword(PwdGenerator.KEY3, 8, false);
	}

	public String transformXml(String inputXml, FileEntry defaultFileEntry)
		throws Exception {

		try {

			// Parse input XML and get available locales

			String[] availableLocals = XMLLUtil.getAvailableLocals(inputXml);
			Element rootElement = XMLLUtil.readRootElement(inputXml);

			// Create new document and root element

			Document document = SAXReaderUtil.createDocument();

			Element newRootElement = JournalUtil.getRootElement(
				document, availableLocals);

			// Transform all dynamic elements recursively

			_processElement(rootElement, newRootElement, defaultFileEntry, "");

			return document.asXML();
		}
		catch (Exception exception) {
			_log.error("Error transforming XML", exception);

			throw exception;
		}
	}

	private String _mapType(String liferay6Type) {
		switch (liferay6Type) {
			case "text_area":
				return "text_area";
			case "image":
				return "image";
			case "document_library":
				return "document_library";
			case "boolean":
				return "boolean";
			case "list":
				return "list";
			case "multi-list":
				return "multi-list";
			case "link_to_layout":
				return "link_to_layout";
			default:
				return "text";
		}
	}

	private void _processElement(
		Element rootElement, Element newRootElement, FileEntry defaultFileEntry,
		String parentName) {

		try {

			// Process all direct dynamic-elements

			for (Element element : rootElement.elements("dynamic-element")) {
				String name = element.attributeValue("name");
				String type = element.attributeValue("type");

				Map<String, String> fieldValues =
					XMLLUtil.getFieldDynamicContentMap(element);

				for (Map.Entry<String, String> stringStringEntry :
						fieldValues.entrySet()) {

					String key = stringStringEntry.getKey();
					String value = stringStringEntry.getValue();

					_log.info(
						parentName + "/" + name + "@" + type + "[" + key +
							"]:: " + value);
				}

				String liferay7ElementName =
					XSDToDDMFormConverter.generateUniqueName(name, parentName);

				// Get field values based on type

				Element newNestedParent = null;

				if (type.equals(JournalUtil.ELEMENT_TYPE_DOCUMENT_LIBRARY) ||
					type.equals(JournalUtil.ELEMENT_TYPE_IMAGE)) {

					// Handle document/image type

					String fieldValue = XMLLUtil.getFieldValue(
						rootElement, name);

					FileEntry fileEntry = getLiferayFileEntry(fieldValue);

					if ((fileEntry == null) && (defaultFileEntry != null)) {
						fileEntry = defaultFileEntry;
					}

					//					if (fileEntry != null) {
					Map<String, FileEntry> fileEntries = new HashMap<>();

					String defaultLocale = rootElement.attributeValue(
						"default-locale");

					if (defaultLocale == null) {
						defaultLocale = LocaleUtil.toLanguageId(
							LocaleUtil.getDefault());
					}

					fileEntries.put(defaultLocale, fileEntry);

					newNestedParent = addDynamicDocumentElement(
						newRootElement, liferay7ElementName,
						JournalUtil.DOCUMENT_TYPE_DOCUMENT, type,
						JournalUtil.ELEMENT_INDEX_TYPE_NONE, getInstanceId(),
						fileEntries);
				}
				else {
					if (type.equals(JournalUtil.ELEMENT_TYPE_TEXT_AREA)) {
						fieldValues = replaceOldLinks(fieldValues);
					}

					// Add the element

					newNestedParent = addDynamicElement(
						newRootElement, liferay7ElementName, _mapType(type),
						JournalUtil.ELEMENT_INDEX_TYPE_TEXT, getInstanceId(),
						fieldValues);
				}

				// Process nested dynamic-elements recursively

				List<Element> nestedDynamicElements = element.elements(
					"dynamic-element");

				if (!nestedDynamicElements.isEmpty()) {
					_processElement(
						element, newNestedParent, defaultFileEntry,
						liferay7ElementName);
				}
			}
		}
		catch (Exception exception) {
			_log.error("Error processing element", exception);
		}
	}

	private static final Log _log = LogFactory.getLog(
		LiferayJournalTransformer.class);

}