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

/**
 * Created By Eloy on 5/6/18.
 * <p>
 * This enum contains all days-of-week in both persian and english, this class mainly used in JalaliDate.
 * <p>
 * Notice: Yekshanbe has got the numberic value of 1 and shanbe has got 7, so beginning of the week is yekshanbe
 * @author Eloy (Elyas Hadizadeh Tasbiti)
 * @see JalaliDate
 */
public enum DayOfWeekPersian {

	/**
	 * The singleton instance for the day of Chaharshanbeh
	 * This has the numeric value of {@code 4}.
	 */
	Chaharshanbeh,

	/**
	 * The singleton instance for the day of Doshanbeh
	 * This has the numeric value of {@code 2}.
	 */
	Doshanbeh,

	/**
	 * The singleton instance for the day of Jomeh
	 * This has the numeric value of {@code 6}.
	 */
	Jomeh,

	/**
	 * The singleton instance for the day of Panjshanbeh
	 * This has the numeric value of {@code 5}.
	 */
	Panjshanbeh,

	/**
	 * The singleton instance for the day of Seshhanbeh
	 * This has the numeric value of {@code 3}.
	 */
	Seshhanbeh,

	/**
	 * The singleton instance for the day of Shanbeh
	 * This has the numeric value of {@code 7}.
	 */
	Shanbeh,

	/**
	 * The singleton instance for the day of Yekshanbeh
	 * This has the numeric value of {@code 1}.
	 */
	Yekshanbeh;

	public static DayOfWeekPersian getEnum(int value) {
		for (DayOfWeekPersian dayOfWeekPersian : DayOfWeekPersian.values()) {
			if (dayOfWeekPersian.getValue() == value)

				return dayOfWeekPersian;
		}

		return null; //For values out of enum scope
	}

	public String getStringInEnglish() {
		return PERSIAN_WEEKDAYS_EN[getValue()];
	}

	//-----------------------------------------------------------------------

	public String getStringInPersian() {
		return PERSIAN_WEEKDAYS_FA[getValue()];
	}

	/**
	 * Gets the days-of-week {@code int} value.
	 * <p>
	 * The values are numbered following the ISO-8601 standard,
	 * from 1 (Yekshanbeh) to 7 (Shanbe).
	 *
	 * @return the days-of-week, from 1 (Yekshanbeh) to 12 (Shanbe)
	 */
	public int getValue() {

		// return PERSIAN_WEEKDAYS_EN[ordinal()];

		return ordinal();
	}

	protected static final String[] PERSIAN_WEEKDAYS_EN = {
		"Yekshanbeh", "Doshanbeh", "Seshhanbeh", "Chaharshanbeh", "Panjshanbeh",
		"Jomeh", "Shanbeh"
	};

	protected static final String[] PERSIAN_WEEKDAYS_FA = {
		"یک‌شنبه", "دوشنبه", "سه شنبه", "چهارشنبه", "پنج شنبه", "جمعه", "شنبه"
	};

}