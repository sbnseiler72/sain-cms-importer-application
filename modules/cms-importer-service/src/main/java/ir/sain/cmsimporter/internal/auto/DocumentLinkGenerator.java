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
			String name = params.get(_NAME);
			String groupId = params.getOrDefault(_GROUP_ID, "default");

			_validateParameter(_FOLDER_ID, folderId);
			_validateParameter(_NAME, name);

			return String.format(
				"%s/%s/%s/%s", _BASE_PATH, groupId, folderId, name);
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
						String name = params.getOrDefault(_NAME, "undefined");

						return Optional.of(
							String.format(
								"%s/%s/%s/%s", _BASE_PATH, groupId, folderId,
								name));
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

	/**
	 * Required parameters for different link types
	 */
	private static final String _UUID = "uuid";

}