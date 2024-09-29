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

package ir.sain.cmsimporter.util.jalaliCalendar;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.Stream;

/**
 * Created By Eloy on 5/6/18.
 *
 * This class can be used for formatting an existing {@link JalaliDate}
 * <p>
 * Note: for formatting gregorian date based on {@link java.time.LocalDate} you have to use {@link DateTimeFormatter}.
 *
 * @author Eloy (Elyas Hadizadeh Tasbiti)
 */
public class JalaliDateFormatter {

	/**
	 * a flag for configuring the language of formatting.
	 *
	 * <p>
	 * you can call it from outside of the class for setting formatting language. usually can be used in constructor
	 */
	public static int formatInEnglish = 2;

	/**
	 * a flag for configuring the language of formatting.
	 *
	 * <p>
	 * you can call it from outside of the class for setting formatting language. usually can be used in constructor
	 */
	public static int formatInPersian = 1;

	/**
	 * constructor that sets english as a default formatting language.
	 *
	 * @param pattern desired pattern.
	 */
	public JalaliDateFormatter(String pattern) {
		_pattern = pattern;

		_formatLanguage = formatInEnglish;
	}

	/**
	 * constructor that sets desired language for formatting
	 *
	 * @param pattern        desired pattern.
	 * @param formatLanguage shows the selected language which 1 is persian and 2 is english.
	 */
	public JalaliDateFormatter(String pattern, int formatLanguage) {
		_pattern = pattern;
		_formatLanguage = formatLanguage;
	}

	/**
	 * Returns a string that shows given jalali date in a proper formatting, it first parses the given pattern and
	 * creates some place holders for future values then it applies format.
	 *
	 * @param jalaliDate date that will be formatted in a proper way.
	 * @return a formatted date in a string that can be persian or english
	 */
	public String format(JalaliDate jalaliDate) {
		_jalaliDate = jalaliDate;

		_parsePattern(_pattern);

		String result = "";

		if ((_formatLanguage == formatInPersian) && _pattern.contains("M")) {
			for (int i = _dateFormatterTemporalFields.size() - 1; i >= 0; i--) {
				result = result + _applyFormat(i);
			}
		}
		else {
			for (int i = 0; i < _dateFormatterTemporalFields.size(); i++) {
				result = result + _applyFormat(i);
			}
		}

		if (_formatLanguage == formatInPersian) {
			char[] resultChars = result.toCharArray();

			for (int i = 0; i < resultChars.length; i++) {
				resultChars[i] = _replaceWithPersian(resultChars[i]);
			}

			result = String.valueOf(resultChars);
		}

		return result;
	}

	private String _applyFormat(int index) {
		String result = "";

		String temp = "";

		DateFormatterTemporalField dateFormatterTemporalField =
			_dateFormatterTemporalFields.get(index);

		switch (dateFormatterTemporalField.get_type()) {
			case DateFormatterTemporalField.YEAR_FIELD:
				if (dateFormatterTemporalField.get_count() == 2) {
					temp = _jalaliDate.get_year() + "";

					result = result + temp.substring(1, 3);
				}
				else {
					result = result + _jalaliDate.get_year();
				}

				break;
			case DateFormatterTemporalField.MONTH_FIELD:

				MonthPersian monthPersian = _jalaliDate.get_monthPersian();

				int monthValue = monthPersian.getValue();
				//				int monthValue = _jalaliDate.get_monthPersian(
				//				).getValue();

				if (dateFormatterTemporalField.get_count() == 2) {
					if (monthValue < 10) {
						temp = "0";
					}

					result = result + temp + monthValue;
				}
				else {
					if (monthValue < 10) {
						throw new IllegalArgumentException(
							"format of month can not match with value");
					}

					result = result + temp + monthValue;
				}

				break;
			case DateFormatterTemporalField.DAY_FIELD:
				if (dateFormatterTemporalField.get_count() == 2) {
					int dayValue = _jalaliDate.get_day();

					if (dayValue < 10) {
						temp = "0";
					}

					result = result + temp + dayValue;
				} else // count equals to one
				{
					int dayValue = _jalaliDate.get_day();

					if (dayValue < 10) {
						throw new IllegalArgumentException(
							"format of day can not match with value");
					}

					result = result + temp + dayValue;
				}

				break;
			case DateFormatterTemporalField.SPACE_FIELD:
				for (int i = 0; i < dateFormatterTemporalField.get_count();
					 i++) {

					result = result + " ";
				}

				break;
			case DateFormatterTemporalField.DASH_FIELD:
				for (int i = 0; i < dateFormatterTemporalField.get_count();
					 i++) {

					result = result + "-";
				}

				break;
			case DateFormatterTemporalField.SLASH_FIELD:
				for (int i = 0; i < dateFormatterTemporalField.get_count();
					 i++) {

					result = result + "/";
				}

				break;
			//			case DateFormatterTemporalField.MONTH_STRING_FIElD:
			//				String monthString = formatLanguage
			//				== FORMAT_IN_PERSIAN ? jalaliDate.getMonth
			//				Persian().getStringInPersian() : jalali
			//				Date.getMonthPersian().getStringInEnglish();

			//				result = result + monthString;
			//				break;
		}

		return result;
	}

	private boolean _isValidPatternCharacter(String character) {

		// for (String validPatternCharacter : validPatternCharacters)
		// {
		//     if (validPatternCharacter.equals(character))
		//     {
		//         return true;
		//     }
		// }
		// return false;

		Stream<String> arrays = Arrays.stream(_validPatternCharacters);

		return arrays.anyMatch(x -> x.equals(character));
	}

	private void _parseField(char cur, int count) {
		switch (cur) {
			case 'y':
				if (count == 2) {
					throw new IllegalArgumentException(
						"Not enough pattern letters: " + cur);
				}

				if (count == 2) {
					_dateFormatterTemporalFields.add(
						new DateFormatterTemporalField(
							2, DateFormatterTemporalField.YEAR_FIELD));
				}
				else if (count == 4) {
					_dateFormatterTemporalFields.add(
						new DateFormatterTemporalField(
							4, DateFormatterTemporalField.YEAR_FIELD));
				}
				else {
					throw new IllegalArgumentException(
						"Too many pattern letters: " + cur);
				}

				break;

			case 'm':
				if (count == 1) {
					_dateFormatterTemporalFields.add(
						new DateFormatterTemporalField(
							1, DateFormatterTemporalField.MONTH_FIELD));
				}
				else if (count == 2) {
					_dateFormatterTemporalFields.add(
						new DateFormatterTemporalField(
							2, DateFormatterTemporalField.MONTH_FIELD));
				}
				else {
					throw new IllegalArgumentException(
						"Too many pattern letters: " + cur);
				}

				break;

			case 'M':
				if (count == 1) {
					_dateFormatterTemporalFields.add(
						new DateFormatterTemporalField(
							1, DateFormatterTemporalField.MONTH_STRING_FIELD));
				}
				else {
					throw new IllegalArgumentException(
						"Too many pattern letters: " + cur);
				}

				break;

			case 'd':
				if (count == 1) {
					_dateFormatterTemporalFields.add(
						new DateFormatterTemporalField(
							1, DateFormatterTemporalField.DAY_FIELD));
				}
				else if (count == 2) {
					_dateFormatterTemporalFields.add(
						new DateFormatterTemporalField(
							2, DateFormatterTemporalField.DAY_FIELD));
				}
				else {
					throw new IllegalArgumentException(
						"Too many pattern letters: " + cur);
				}

				break;

			case ' ':
				_dateFormatterTemporalFields.add(
					new DateFormatterTemporalField(
						count, DateFormatterTemporalField.SPACE_FIELD));

				break;
			case '-':
				_dateFormatterTemporalFields.add(
					new DateFormatterTemporalField(
						count, DateFormatterTemporalField.DASH_FIELD));

				break;
			case '/':
				_dateFormatterTemporalFields.add(
					new DateFormatterTemporalField(
						count, DateFormatterTemporalField.SLASH_FIELD));

				break;
		}
	}

	/*
        Creates string format of date based on list of temporal fields.
     */
	private void _parsePattern(String pattern) {
		for (int pos = 0; pos < pattern.length(); pos++) {
			char cur = pattern.charAt(pos);

			if (((cur >= 'A') && (cur <= 'Z')) ||
				((cur >= 'a') && (cur <= 'z')) || (cur == ' ') ||
				(cur == '/') || (cur == '-')) {

				int start = pos++;

				while ((pos < pattern.length()) &&
					   (pattern.charAt(pos) == cur)) {

					pos++;
				}

				int count = pos - start;

				if (_isValidPatternCharacter(String.valueOf(cur))) {
					_parseField(cur, count); // create each temporal field
				}

				pos--;
			}
			else {
				throw new IllegalArgumentException(
					"Invalid character for formatting: " + cur);
			}
		}
	}

	/**
	 * Replace english numbers with persian ones.
	 * <p>
	 * It changes each english number with its persian version,
	 * for example 1 becomes ۱.
	 *
	 * @param resultChar an english number that will be changed to persian.
	 * @return the persian version of number
	 */
	private char _replaceWithPersian(char resultChar) {
		if (resultChar == '0')

			return '\u0660';

		if (resultChar == '1')

			return '\u0661';

		if (resultChar == '2')

			return '\u0662';

		if (resultChar == '3')

			return '\u0663';

		if (resultChar == '4')

			return '\u0664';

		if (resultChar == '5')

			return '\u0665';

		if (resultChar == '6')

			return '\u0666';

		if (resultChar == '7')

			return '\u0667';

		if (resultChar == '8')

			return '\u0668';

		if (resultChar == '9')

			return '\u0669';

		return resultChar;
	}

	// validate entered pattern and then inflate
	// the array list of place holders ( temporal fields )

	private ArrayList<DateFormatterTemporalField> _dateFormatterTemporalFields =
		new ArrayList<>();

	// an array list of place holders for each pattern element,
	// each pattern element will be mapped to one temporal field

	private int _formatLanguage;

	/*
        according to position and numbers of each pattern element ( like mm ), it creates one temporal field and add it
        to list of temporal fields.
    */
	private JalaliDate _jalaliDate;
	private String _pattern;

	/**
	 * Valid pattern characters that can be used for formatting jalali date
	 * <p>
	 * y: year              (Note: use yyyy)
	 * m: month in number   (Note: use mm)
	 * M: month in word     (Note: use M)
	 * d: day               (Note: use dd)
	 * ' ', '/' and '-' can be used as a separator.
	 */
	private String[] _validPatternCharacters = {
		"y", "m", "M", "d", " ", "/", "-"
	};

}