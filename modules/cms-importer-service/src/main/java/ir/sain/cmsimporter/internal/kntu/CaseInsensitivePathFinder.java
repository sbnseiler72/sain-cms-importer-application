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
 *//**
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

package ir.sain.cmsimporter.internal.kntu;

import java.io.File;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Nader Jafari
 */
public class CaseInsensitivePathFinder {

	/**
	 * Find all possible variations of an absolute path that exist
	 * @param absolutePath The absolute path to find variations for
	 * @return List of all existing path variations
	 */
	public static List<String> findAllVariations(String absolutePath) {
		List<String> results = new ArrayList<>();

		// Normalize path separators

		absolutePath = absolutePath.replace('\\', '/');

		String[] pathParts = absolutePath.split("/");

		// Handle root directory or drive letter

		String root = "";
		int startIndex = 0;

		if (absolutePath.startsWith("/")) {
			root = "/";
			startIndex = 1;
		}
		else if ((pathParts.length > 0) && pathParts[0].endsWith(":")) {
			root = pathParts[0] + "/";
			startIndex = 1;
		}

		File rootDir = new File(root);

		_findAllVariationsRecursive(
			rootDir, pathParts, startIndex, root, results);

		return results;
	}

	/**
	 * Find a file by checking all case variations of the absolute path
	 * @param absolutePath The absolute path to find
	 * @return File object if found, null if not found
	 */
	public static File findFile(String absolutePath) {

		// Normalize path separators

		absolutePath = absolutePath.replace('\\', '/');

		String[] pathParts = absolutePath.split("/");

		// Handle root directory or drive letter for Windows

		String root = "";
		int startIndex = 0;

		if (absolutePath.startsWith("/")) {
			root = "/";
			startIndex = 1;
		}
		else if ((pathParts.length > 0) && pathParts[0].endsWith(":")) {
			root = pathParts[0] + "/";
			startIndex = 1;
		}

		// Start with root directory

		File currentDir = new File(root);

		return _findFileRecursive(currentDir, pathParts, startIndex);
	}

	/**
	 * Get the actual case-sensitive path if it exists
	 * @param absolutePath The absolute path to resolve
	 * @return The actual case-sensitive path or null if not found
	 */
	public static String getActualPath(String absolutePath) {
		File file = findFile(absolutePath);

		if (file != null) {
			return file.getAbsolutePath();
		}

		return null;
	}

	public static void main(String[] args) {
		String path = "/opt/liferay/dorsa/datau/Data/Sub_7/File/18cc.jpg";

		File found = findFile(path);

		if ((found != null) && found.exists()) {
			System.out.println(
				"found.getAbsolutePath() = " + found.getAbsolutePath());
		}
	}

	/**
	 * Verify if a specific path variation exists
	 * @param absolutePath The absolute path to check
	 * @return boolean indicating if the path exists
	 */
	public static boolean pathExists(String absolutePath) {
		if (findFile(absolutePath) != null) {
			return true;
		}

		return false;
	}

	private static void _findAllVariationsRecursive(
		File currentDir, String[] pathParts, int depth, String currentPath,
		List<String> results) {

		if (depth == pathParts.length) {
			results.add(currentPath);

			return;
		}

		File[] entries = currentDir.listFiles();

		if (entries == null) {
			return;
		}

		String targetName = pathParts[depth];

		for (File entry : entries) {
			String name = entry.getName();

			if (name.equalsIgnoreCase(targetName)) {
				String newPath =
					currentPath + (currentPath.endsWith("/") ? "" : "/") +
						entry.getName();

				_findAllVariationsRecursive(
					entry, pathParts, depth + 1, newPath, results);
			}
		}
	}

	private static File _findFileRecursive(
		File currentDir, String[] pathParts, int depth) {

		if (depth == pathParts.length) {
			return currentDir;
		}

		File[] entries = currentDir.listFiles();

		if (entries == null) {
			return null;
		}

		String targetName = pathParts[depth];

		for (File entry : entries) {
			String entryName = entry.getName();

			if (entryName.equalsIgnoreCase(targetName)) {
				File result = _findFileRecursive(entry, pathParts, depth + 1);

				if (result != null) {
					return result;
				}
			}
		}

		return null;
	}

}