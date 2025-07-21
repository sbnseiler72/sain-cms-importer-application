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
import com.liferay.portal.kernel.json.JSONUtil;
import com.liferay.portal.kernel.repository.model.FileEntry;
import com.liferay.portal.kernel.util.LocaleUtil;
import com.liferay.portal.kernel.util.StringUtil;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.xml.Document;
import com.liferay.portal.kernel.xml.Element;
import com.liferay.portal.kernel.xml.SAXReader;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import org.osgi.service.component.annotations.Reference;

/**
 * @author Nader Jafari
 */
public class JournalUtil {

	public static final String DOCUMENT_TYPE_DOCUMENT = "document";

	public static final String DOCUMENT_TYPE_JOURNAL = "journal";

	public static final String ELEMENT_INDEX_TYPE_KEYWORD = "keyword";

	public static final String ELEMENT_INDEX_TYPE_NONE = StringPool.BLANK;

	public static final String ELEMENT_INDEX_TYPE_TEXT = "text";

	public static final String ELEMENT_OTHER_IMAGE_FILED_NAME = "otherImages";

	public static final String ELEMENT_TYPE_BOOLEAN = "boolean";

	public static final String ELEMENT_TYPE_DOCUMENT_LIBRARY =
		"document_library";

	public static final String ELEMENT_TYPE_IMAGE = "image";

	public static final String ELEMENT_TYPE_TEXT = "text";

	public static final String ELEMENT_TYPE_TEXT_AREA = "text_area";

	public static final String ELEMENT_TYPE_TEXT_BOX = "text_box";

	public static Element addDynamicDocumentElement(
		Element rootElement, String fieldName, String documentType,
		String elementType, String indexType, String instanceId,
		Map<String, FileEntry> fileEntries) {

		Element dynamicElementElement = createDynamicElementElement(
			rootElement, fieldName, elementType, indexType, instanceId);

		for (Map.Entry<String, FileEntry> entry : fileEntries.entrySet()) {
			if (entry != null) {
				addDynamicDocumentContentElement(
					dynamicElementElement, entry.getValue(), documentType,
					entry.getKey());
			}
		}

		return dynamicElementElement;
	}

	public static Element addDynamicElement(
		Element rootElement, String fieldName, String type, String indexType,
		String instanceId, HashMap<String, String> filedValues) {

		Element dynamicElementElement = createDynamicElementElement(
			rootElement, fieldName, type, indexType, instanceId);

		for (Map.Entry<String, String> entry : filedValues.entrySet()) {
			addDynamicContentElement(
				dynamicElementElement, entry.getValue(), entry.getKey());
		}

		return dynamicElementElement;
	}

	public static Element addDynamicElementElement(
		Element rootElement, String fieldName, String type, String indexType,
		String instanceId, Map<String, String> filedValues) {

		Element dynamicElementElement = createDynamicElementElement(
			rootElement, fieldName, type, indexType, instanceId);

		String anotherContent = StringPool.BLANK;

		String languageId = LocaleUtil.toLanguageId(LocaleUtil.getDefault());

		String sourceContent = filedValues.get(languageId);

		if (filedValues.isEmpty()) {
			addDynamicContentElement(dynamicElementElement, "", languageId);
		}

		for (Map.Entry<String, String> entry : filedValues.entrySet()) {
			if (Validator.isNotNull(entry.getValue())) {
				anotherContent = entry.getValue();
			}

			addDynamicContentElement(
				dynamicElementElement, entry.getValue(), entry.getKey());
		}

		if (Validator.isNull(sourceContent) &&
			Validator.isNotNull(anotherContent)) {

			addDynamicContentElement(
				dynamicElementElement, anotherContent, languageId);
		}

		return dynamicElementElement;
	}

	public static String generateDocumentJSONOString(
		FileEntry fileEntry, String type) {

		return JSONUtil.put(
			"alt", fileEntry.getTitle()
		).put(
			"classPK", fileEntry.getFileEntryId()
		).put(
			"fileEntryId", fileEntry.getFileEntryId()
		).put(
			"groupId", fileEntry.getGroupId()
		).put(
			"name", fileEntry.getFileName()
		).put(
			"title", fileEntry.getTitle()
		).put(
			"type", type
		).put(
			"uuid", fileEntry.getUuid()
		).toString();
	}

	public static Element getRootElement(
		Document document, String[] availableLocales) {

		Element rootElement = document.addElement("root");

		rootElement.addAttribute(
			"default-locale", _getLanguageId(LocaleUtil.getDefault()));
		rootElement.addAttribute(
			"available-locales", StringUtil.merge(availableLocales));

		return rootElement;
	}

	protected static void addDynamicContentElement(
		Element dynamicElementElement, String dynamicContent,
		String languageId) {

		Element dynamicContentElement = dynamicElementElement.addElement(
			"dynamic-content");

		dynamicContentElement.addAttribute("language-id", languageId);
		dynamicContentElement.addCDATA(dynamicContent);
	}

	protected static void addDynamicDocumentContentElement(
		Element dynamicElementElement, FileEntry fileEntry, String documentType,
		String languageId) {

		Element dynamicContentElement = dynamicElementElement.addElement(
			"dynamic-content");

		dynamicContentElement.addAttribute("language-id", languageId);

		if (fileEntry != null) {
			String json = generateDocumentJSONOString(fileEntry, documentType);

			dynamicContentElement.addCDATA(json);
		}
	}

	protected static Element createDynamicElementElement(
		Element rootElement, String fieldName, String elementType,
		String indexType, String instanceId) {

		Element dynamicElementElement = rootElement.addElement(
			"dynamic-element");

		dynamicElementElement.addAttribute(
			"default-language-id", _getLanguageId(LocaleUtil.getDefault()));
		dynamicElementElement.addAttribute("name", fieldName);
		dynamicElementElement.addAttribute("type", elementType);
		dynamicElementElement.addAttribute("index-type", indexType);
		dynamicElementElement.addAttribute("instance-id", instanceId);

		return dynamicElementElement;
	}

	private static String _getLanguageId(Locale locale) {
		return LocaleUtil.toLanguageId(locale);
	}

	@Reference
	private static SAXReader _saxReader;

}