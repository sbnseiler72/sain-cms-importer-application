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

import java.util.Objects;

/**
 * Created By Eloy on 5/6/18.
 * <p>
 * This class holds some data about specific date in Jalali's Date format like year, month, day, day of week and
 * leap year
 *
 * @author Eloy (Elyas Hadizadeh Tasbiti)
 */
public class JalaliDate {

	private int _year;
	private MonthPersian _monthPersian;
	private int _day;
	private DayOfWeekPersian _dayOfWeekPersian;
	private boolean _leapYear = false;

	/**
	 * Only DateConverter is allowed to create an object of JalaliDate with empty constructor's argument
	 * <p>
	 * Other classes and methods must use another version.
	 */
	protected JalaliDate() {
	}

	/**
	 * creates an object of jalali date.
	 *
	 * @param year  jalali year
	 * @param month from 1 to 12
	 * @param day   from 1 to 31
	 *
	 * @exception IllegalArgumentException if values are negative.
	 * @exception IllegalArgumentException if requested date is not possible.
	 */
	public JalaliDate(int year, int month, int day) {
		_basicArgumentValidating(year, month, day);

		set_year(year);
		_day = day;

		_monthPersian = MonthPersian.of(month);

		if (!_leapYear && (month == 12) && (day >= 30))

			throw new IllegalArgumentException(
				"Wrong value for day, just in leap year last month must be greater than 29");
	}

	private void _basicArgumentValidating(int year, int month, int day) {
		if ((month <= 0) || (month > 12))

			throw new IllegalArgumentException(
				"Wrong value for month, it must be from 1 to 12");

		if ((day <= 0) || (day > 32))

			throw new IllegalArgumentException(
				"Wrong value for day, it must be from 1 to 31");

		if (year <= 0)

			throw new IllegalArgumentException(
				"Wrong value for Year, it must be positive ");

		if ((month >= 7) && (month <= 12) && (day == 31))

			throw new IllegalArgumentException(
				"Wrong value for day. in second half of year, months have less than 31 days ");
	}

	/**
	 * reformats jalali date with provided format. the result will be a string in either persian or english.
	 *
	 * @param jalaliDateFormatter an object that shows preferred format for jalali date.
	 * @return string formatted date either in persian or english
	 */
	public String format(JalaliDateFormatter jalaliDateFormatter) {
		Objects.requireNonNull(jalaliDateFormatter, "formatter");

		return jalaliDateFormatter.format(this);
	}

	/**
	 * Transforms date to ISO-8601 standard contains year, month and day
	 *
	 * @return String format of date
	 */
	@Override
	public String toString() {
		return _year + "/" + ((_monthPersian.getValue() < 10) ? "0" : "") +
			_monthPersian.getValue() + "/" + ((_day < 10) ? "0" : "") + _day;
	}

	public int get_year() {
		return _year;
	}

	/**
	 * set year of jalali date and then checks is it a leap year or not.
	 * <p>
	 * Note: only classes of this package needs this method, you'll never need it. use constructor instead.
	 *
	 *
	 * @param year input year
	 */
	protected void set_year(int year) {
		_year = year;

		DateConverter dateConverter = new DateConverter();

		set_leapYear(dateConverter.leapPersiana(_year));
	}

	/**
	 * gets current day of week
	 *
	 * @return DayOfWeekPersian object will be returned that user can get its persian or english string version by
	 * calling getStringInXXX() method.
	 */
	public DayOfWeekPersian getDayOfWeek() {
		if (_dayOfWeekPersian == null) {
			DateConverter dateConverter = new DateConverter();

			return dateConverter.getDayOfWeekPersian(this);
		}

		else

		return _dayOfWeekPersian;
	}

	public MonthPersian get_monthPersian() {
		return _monthPersian;
	}

	protected void set_monthPersian(MonthPersian monthPersian) {
		_monthPersian = monthPersian;
	}

	public int get_day() {
		return _day;
	}

	protected void set_day(int day) {
		_day = day;
	}

	public boolean is_leapYear() {
		return _leapYear;
	}

	protected void set_leapYear(boolean leapYear) {
		_leapYear = leapYear;
	}

	protected void set_dayOfWeekPersian(DayOfWeekPersian dayOfWeekPersian) {
		_dayOfWeekPersian = dayOfWeekPersian;
	}

	/**
	 * Checks if this date is equal to another date.
	 * <p>
	 * Compares this {@link JalaliDate} with another for ensuring that the date is the same.
	 * <p>
	 * Only object type of {@link JalaliDate} are compared, other types return false.
	 *
	 * @param obj the object to check, null returns false
	 * @return true if this is equal to the other date
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)

			return true;

		if (obj instanceof JalaliDate)

			return _compare((JalaliDate)obj);

		return false;
	}

	private boolean _compare(JalaliDate otherDate) {
		DayOfWeekPersian dayOfWeekPersian1 = otherDate.getDayOfWeek();

		DayOfWeekPersian dayOfWeekPersian2 = getDayOfWeek();

		return (_year == otherDate.get_year()) &&
			   (_monthPersian.getValue() ==
				   otherDate._monthPersian.getValue()) &&
			   (_day == otherDate._day) &&
			   (dayOfWeekPersian2.getValue() == dayOfWeekPersian1.getValue()) &&
			   (_leapYear == otherDate._leapYear);
	}

}