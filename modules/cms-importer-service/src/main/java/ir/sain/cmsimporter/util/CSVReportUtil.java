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

import com.liferay.petra.io.OutputStreamWriter;
import com.liferay.petra.io.unsync.UnsyncBufferedWriter;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.util.GetterUtil;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Writer;

/**
 * @author Nader Jafari
 */
public class CSVReportUtil implements AutoCloseable {

	public static String createHyperLink(String link) {
		//		return "=HYPERLINK(\"" + link + "\")";

		return link;
	}

	public CSVReportUtil(String csvFileName) throws FileNotFoundException {
		File outputDir = new File(
			System.getProperty("liferay.home") + "/data/cms-importer-reports");

		outputDir.mkdirs();

		_csvFileName = csvFileName;

		_csvWriter = new UnsyncBufferedWriter(
			new OutputStreamWriter(
				new FileOutputStream(
					new File(outputDir, csvFileName.concat(".csv")))),
			_WRITER_BUFFER_SIZE);
	}

	public void addRecord(Object... values) {
		if (_content.length() != 0) {
			_content.append(StringPool.NEW_LINE);
		}

		for (int i = 0; i < values.length; i++) {
			_content.append(
				(i == 0) ? _getValue(values[i]) :
					StringPool.COMMA + _getValue(values[i]));
		}
	}

	@Override
	public void close() throws Exception {
		writeToFile();
		_csvWriter.close();
	}

	public void writeToFile() throws IOException {
		Writer writer = _csvWriter;

		if (writer == null) {
			throw new IllegalArgumentException(
				"Unknown CSV file name: " + _csvFileName);
		}

		writer.append(_content.toString());
	}

	private String _getValue(Object obj) {
		if (obj == null) {
			return StringPool.BLANK;
		}

		if (obj instanceof Boolean || obj instanceof Double ||
			obj instanceof Float || obj instanceof Integer ||
			obj instanceof Long || obj instanceof String) {

			return String.valueOf(obj);
		}

		return GetterUtil.getString(obj);
	}

	private static final int _WRITER_BUFFER_SIZE = 16 * 1024;

	private StringBuffer _content = new StringBuffer();
	private final String _csvFileName;
	private final Writer _csvWriter;

}