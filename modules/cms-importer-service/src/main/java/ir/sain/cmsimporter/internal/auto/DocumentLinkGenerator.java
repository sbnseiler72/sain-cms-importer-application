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

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author Nader Jafari
 */
public class DocumentLinkGenerator {

	/**
	 * Generates a clean document link based on the provided parameters.
	 *
	 * @param params Map of URL parameters extracted from the original URL
	 * @return A clean document link in the format /documents/[group_id]/[uuid] or
	 *         /documents/[group_id]/[folder_id]/[name]
	 * @throws IllegalArgumentException If required parameters are missing
	 */
	public static String generateDocumentLink(Map<String, String> params) {
		if ((params == null) || params.isEmpty()) {
			throw new IllegalArgumentException(
				"Parameter map cannot be null or empty");
		}

		// Check if we have uuid and groupId (first format)

		if (params.containsKey(_UUID) && params.containsKey(_GROUP_ID)) {
			String uuid = params.get(_UUID);
			String groupId = params.get(_GROUP_ID);

			_validateParameter(_UUID, uuid);
			_validateParameter(_GROUP_ID, groupId);

			return String.format("%s/%s/%s", _BASE_PATH, groupId, uuid);
		}

		// Check if we have folderId and name (second format)

		else if (params.containsKey(_FOLDER_ID) && params.containsKey(_NAME)) {
			String folderId = params.get(_FOLDER_ID);
			String title = params.getOrDefault(_TITLE, "undefined");
			String groupId = params.getOrDefault(_GROUP_ID, "default");

			_validateParameter(_FOLDER_ID, folderId);

			return String.format(
				"%s/%s/%s/%s", _BASE_PATH, groupId, folderId, title);
		}

		// Neither format matches

		else {
			_LOGGER.log(
				Level.WARNING,
				"Unable to generate document link: missing required " +
					"parameters");

			throw new IllegalArgumentException("Missing required parameters");
		}
	}

	/**
	 * Example usage demonstrating the document link generation.
	 */
	public static void main(String[] args) {
		String[] testUrls = {
			"/documents/10136/2558161" +
				"/%D8%A8%D8%A7%D8%BA%D8%B3%D8%AA%D8%A7%D9%86-" +
					"%D9%87%D8%A7%DB%8C-%D8%B3%D9%86%D8%AA%DB%8C.jpg" +
						"/13f98f1c-d8d1-485f-90a3-9d02f241fa7e?t=1538805125193",
			"/documents/10136/3903528/rahnama.jpg" +
				"/8ff22345-6a6e-4708-96de-dba1601bb951?t=1550038793000",
			"/documents/10136/2558161/qazvin+city.pdf" +
				"/9ebca0e6-5112-4e44-ba86-e7507d5d107e",
			"/documents/10136/2558161/no-extension-file/some-id",
			"/documents/10136/2558161/file.txt", "/documents/folder/subfolder/"
		};

		System.out.println("Testing removeLastSlashAfterExtension:");

		for (String url : testUrls) {
			String result = removeLastSlashAfterExtension(url);

			System.out.println("Input:  " + url);
			System.out.println("Output: " + result);
			System.out.println();
		}

		// Create a test parameter map with uuid and groupId

		Map<String, String> uuidParams = new HashMap<>();

		uuidParams.put(_GROUP_ID, "10136");
		uuidParams.put(_UUID, "97591b13-99af-4624-9d80-277925d20a30");

		// Create a test parameter map with folderId and name

		Map<String, String> folderParams = new HashMap<>();

		folderParams.put(_FOLDER_ID, "217120");
		folderParams.put(_GROUP_ID, "default");
		folderParams.put(_NAME, "DLFE-34799.pdf");

		// Create a test parameter map with incomplete parameters

		Map<String, String> incompleteParams = new HashMap<>();

		incompleteParams.put(_FOLDER_ID, "56081");

		// Test the strict method

		try {
			String uuidLink = generateDocumentLink(uuidParams);

			System.out.println("UUID link: " + uuidLink);

			String folderLink = generateDocumentLink(folderParams);

			System.out.println("Folder link: " + folderLink);

			// This will throw an exception

			String incompleteLink = generateDocumentLink(incompleteParams);

			System.out.println("Incomplete link: " + incompleteLink);
		}
		catch (IllegalArgumentException illegalArgumentException) {
			System.err.println(
				"Error: " + illegalArgumentException.getMessage());
		}

		// Test the flexible method

		Optional<String> uuidLinkOpt = tryGenerateDocumentLink(uuidParams);

		uuidLinkOpt.ifPresent(
			link -> System.out.println("Optional UUID link: " + link));

		Optional<String> folderLinkOpt = tryGenerateDocumentLink(folderParams);

		folderLinkOpt.ifPresent(
			link -> System.out.println("Optional folder link: " + link));

		Optional<String> incompleteLinkOpt = tryGenerateDocumentLink(
			incompleteParams);

		incompleteLinkOpt.ifPresent(
			link -> System.out.println("Optional incomplete link: " + link));

		// Test with empty map

		Optional<String> emptyLinkOpt = tryGenerateDocumentLink(
			Collections.emptyMap());

		System.out.println("Empty link present: " + emptyLinkOpt.isPresent());
	}

	public static String removeLastSlashAfterExtension(String url) {
		if ((url == null) || url.isEmpty()) {
			return url;
		}

		// Find the last slash

		int lastSlashIndex = url.lastIndexOf('/');

		if (lastSlashIndex == -1) {
			return url; // No slash found
		}

		// Get the part before the last slash

		String beforeLastSlash = url.substring(0, lastSlashIndex);

		// Find the last slash before the current last slash
		// to get the fileName part

		int secondLastSlashIndex = beforeLastSlash.lastIndexOf('/');

		String fileName;

		if (secondLastSlashIndex == -1) {
			fileName = beforeLastSlash;
		}
		else {
			fileName = beforeLastSlash.substring(secondLastSlashIndex + 1);
		}

		// Check if the fileName has an extension
		// (contains a dot and has characters after it)

		int lastDotIndex = fileName.lastIndexOf('.');

		if ((lastDotIndex != -1) && (lastDotIndex < (fileName.length() - 1))) {
			return beforeLastSlash;
		}

		// No extension found, return original URL

		return url;
	}

	/**
	 * Tries to determine the most appropriate document link format based on available parameters.
	 * Falls back to reasonable defaults when possible.
	 *
	 * @param params Map of URL parameters
	 * @return An Optional containing the generated link, or empty if link cannot be generated
	 */
	public static Optional<String> tryGenerateDocumentLink(
		Map<String, String> params) {

		if ((params == null) || params.isEmpty()) {
			return Optional.empty();
		}

		try {
			return Optional.of(generateDocumentLink(params));
		}
		catch (IllegalArgumentException illegalArgumentException) {
			_LOGGER.log(
				Level.INFO, "Could not generate document link: {0}",
				illegalArgumentException.getMessage());

			// Try to build a partial link with whatever we have

			if (params.containsKey(_UUID)) {
				String uuid = params.get(_UUID);

				if (uuid != null) {
					String trim = uuid.trim();

					if (!trim.isEmpty()) {
						String groupId = params.getOrDefault(
							_GROUP_ID, "unknown");

						return Optional.of(
							String.format(
								"%s/%s/%s", _BASE_PATH, groupId, uuid));
					}
				}
			}
			else if (params.containsKey(_FOLDER_ID)) {
				String folderId = params.get(_FOLDER_ID);

				if (folderId != null) {
					String trim = folderId.trim();

					if (!trim.isEmpty()) {
						String groupId = params.getOrDefault(
							_GROUP_ID, "unknown");
						String title = params.getOrDefault(_TITLE, "undefined");

						return Optional.of(
							String.format(
								"%s/%s/%s/%s", _BASE_PATH, groupId, folderId,
								title));
					}
				}
			}

			return Optional.empty();
		}
	}

	/**
	 * Validates that a parameter is not null or empty.
	 *
	 * @param paramName Name of the parameter
	 * @param paramValue Value of the parameter
	 * @throws IllegalArgumentException If the parameter is null or empty
	 */
	private static void _validateParameter(
		String paramName, String paramValue) {

		String trim = paramValue.trim();

		if ((paramValue == null) || trim.isEmpty()) {
			_LOGGER.log(
				Level.WARNING, "Parameter {0} is null or empty", paramName);

			throw new IllegalArgumentException(
				"Parameter '" + paramName + "' cannot be null or empty");
		}
	}

	/**
	 * Base path for document links
	 */
	private static final String _BASE_PATH = "/documents";

	private static final String _FOLDER_ID = "folderId";

	private static final String _GROUP_ID = "groupId";

	private static final Logger _LOGGER = Logger.getLogger(
		DocumentLinkGenerator.class.getName());

	private static final String _NAME = "name";

	private static final String _TITLE = "title";

	/**
	 * Required parameters for different link types
	 */
	private static final String _UUID = "uuid";

}