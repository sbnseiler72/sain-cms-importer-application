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
 * Created By Eloy on 5/7/18.
 *
 * This class is a place holder for each date pattern element, for example each yyyy is considered az a one temporal
 * field. each object of this class has two important value 'type' and 'count'. type shows type of each field and count
 * shows the number of it. for example 'mm' will be MONTH_FIELD and its count will be two.
 *
 * This class is protected by this package and just will be used by JalaliDateFormatter class.
 *
 * @author Eloy (Elyas Hadizadeh Tasbiti)
 * @see JalaliDateFormatter
 */
public class DateFormatterTemporalField {

	protected DateFormatterTemporalField(int count, int type) {
		_count = count;
		_type = type;
	}

	protected int get_count() {
		return _count;
	}

	protected int get_type() {
		return _type;
	}

	protected static final int DASH_FIELD = 7;

	protected static final int DAY_FIELD = 4;

	protected static final int DAY_STRING_FIELD = 5;

	protected static final int MONTH_FIELD = 2;

	protected static final int MONTH_STRING_FIELD = 3;

	protected static final int SLASH_FIELD = 8;

	protected static final int SPACE_FIELD = 6;

	protected static final int YEAR_FIELD = 1;

	private int _count = 0;
	private int _type = 0;

}