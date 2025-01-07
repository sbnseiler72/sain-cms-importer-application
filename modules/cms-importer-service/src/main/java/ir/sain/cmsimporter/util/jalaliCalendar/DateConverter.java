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

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Month;

/**
 * Created by Eloy on 4/17/2017.
 * <p>
 * This class is a main class of jeloy calendar as it converts jalali to gregorian and gregorian to jalali.
 * In order to handel gregorian's date it uses java8's LocalDate, for converted jalali date it uses JalaliDate class
 * which is a class that holds attributes of specific jalali date.
 *
 * @author Eloy (Elyas Hadizadeh Tasbiti)
 * @see LocalDate
 * @see JalaliDate
 */
public class DateConverter {

	/*	public static void main(String[] args) {
			DateConverter dateConverter = new DateConverter();
			String date = "1403/06/24";

			String[] dateParts = date.split(StringPool.SLASH);
			int year = Integer.parseInt(dateParts[0]);
			int month = Integer.parseInt(dateParts[1]);
			int day = Integer.parseInt(dateParts[2]);
			LocalDate localDate = dateConverter.jalaliToGregorian(year, month, day);

			ZonedDateTime zonedDateTime = localDate.atStartOfDay(
				ZoneId.systemDefault());

			Date finalDate = Date.from(zonedDateTime.toInstant());
			System.out.println("finalDate = " + finalDate);
		}*/

	/**
	 * converts gregorian date based on input arguments to jalali date.
	 * It's smart enough to calculate target date with every input so instead of month from 1 to 12 it's possible to enter
	 * 13 in this case it automatically shift to next year, it works for days in a same way. although, for your own
	 * comfort it is recommended to use proper values
	 *
	 * @param year  gregorian positive year
	 * @param month starts from 1 to 12, but it can be more than 12 as it tires to shift to next year
	 * @param day   positive gregorian day, it can be more than 31 and automatically it tries to shift to next month
	 *
	 * @throws IllegalArgumentException if values are negative.
	 * @return JalaliDate object
	 * @see JalaliDate
	 */
	public JalaliDate gregorianToJalali(int year, int month, int day) {
		_validateDateValues(year, month, day);

		_updateFromGregorian(year, month - 1, day);

		int persianYear = (int)_persianaYearValue;
		int persianMonth = (int)_persianaMonthSelectedIndex;
		int persianDay = (int)_persianaDayValue;

		JalaliDate jalaliDate = new JalaliDate();

		jalaliDate.set_year(persianYear);
		jalaliDate.set_monthPersian(MonthPersian.getEnum(persianMonth));
		jalaliDate.set_day(persianDay);
		jalaliDate.set_dayOfWeekPersian(
			DayOfWeekPersian.getEnum(_persianaWeekDay));

		return jalaliDate;
	}

	/**
	 * converts gregorian date based on input arguments to jalali date.
	 *
	 * @param year  gregorian positive year
	 * @param month is Java8's {@link Month} object
	 * @param day   positive gregorian day, it can be more than 31 and automatically it tries to shift to next month
	 *
	 * @throws IllegalArgumentException if values are negative.
	 * @return JalaliDate object
	 * @see JalaliDate
	 */
	public JalaliDate gregorianToJalali(int year, Month month, int day) {
		_validateDateValues(year, day);

		return gregorianToJalali(year, month.getValue(), day);
	}

	/**
	 * converts jalali date based on input arguments to gregorian date.
	 * <p>
	 * It's smart enough to calculate target date with every input so instead of month from 1 to 12 it's possible to enter
	 * 13 in this case it automatically shift to next year, it works for days in a same way. although, for your own
	 * comfort it is recommended to use proper values
	 *
	 * @param year  positive jalali year value
	 * @param month starts from 1 to 12, but it can be more than 12 as it tires to shift to next year
	 * @param day   positive jalali day, it can be more than 31 and automatically it tries to shift to next month
	 * @return JalaliDate object
	 * @throws IllegalArgumentException if values are negative.
	 * @see JalaliDate
	 */
	public LocalDate jalaliToGregorian(int year, int month, int day) {
		_validateDateValues(year, month, day);

		_persianaYearValue = year;
		_persianaMonthSelectedIndex = month - 1;
		_persianaDayValue = day;

		double temp = _persianaToJd(
			_persianaYearValue, _persianaMonthSelectedIndex + 1,
			_persianaDayValue);

		_setJulian(temp + 0.5);

		return LocalDate.of(
			(int)_gregorianYearValue, (int)_gregorianMonthSelectedIndex + 1,
			(int)_gregorianDayValue);
	}

	/**
	 * converts jalali date based on input arguments to gregorian date.
	 *
	 * @param year  positive jalali year value
	 * @param month is jeloy's {@link MonthPersian} which is similar to java8's {@link Month}
	 * @param day   positive jalali day, it can be more than 31 and automatically it tries to shift to next month
	 * @return {@link LocalDate} version of gregorian date will be returned.
	 * @throws IllegalArgumentException if values are negative.
	 */
	public LocalDate jalaliToGregorian(int year, MonthPersian month, int day) {
		_validateDateValues(year, day);

		return jalaliToGregorian(year, month.getValue(), day);
	}

	/**
	 * converts jalali date based on input arguments to gregorian date.
	 *
	 * @param jalaliDate will be converted to suitable form of gregorian date.
	 * @return {@link LocalDate} version of gregorian date will be returned.
	 */
	public LocalDate jalaliToGregorian(JalaliDate jalaliDate) {
		MonthPersian monthPersian = jalaliDate.get_monthPersian();

		int monthPersianNumber = monthPersian.getValue();

		return jalaliToGregorian(
			jalaliDate.get_year(), monthPersianNumber, jalaliDate.get_day());
	}

	/**
	 * returns current gregorian date based on Java8's LocalDate.
	 * <p>
	 * This method created just for convenient, of-course it is possible to directly use LocalDate class.
	 *
	 * @return LocalDate object
	 * @see LocalDate
	 */
	public LocalDate nowAsGregorian() {
		return LocalDate.now();
	}

	/**
	 * returns current date based on jalali Date.
	 * <p>
	 * This method works based on {@link LocalDate}, it first gets current date of os-system as
	 * gregorian and then casts it to Jalali.
	 *
	 * @return today's JalaliDate
	 * @see JalaliDate
	 */
	public JalaliDate nowAsJalali() {
		LocalDate localDate = LocalDate.now();

		return gregorianToJalali(
			localDate.getYear(), localDate.getMonth(),
			localDate.getDayOfMonth());
	}

	protected DayOfWeekPersian getDayOfWeekPersian(JalaliDate jalaliDate) {
		LocalDate localDate = jalaliToGregorian(jalaliDate);

		DayOfWeek day = localDate.getDayOfWeek();

		int getDayOfWeek = day.getValue();

		return DayOfWeekPersian.getEnum(getDayOfWeek);
	}

	/**
	 * checks whether provided year is leap year or not.
	 * <p>
	 * This method should not be used by other classes or methods outside of this package.
	 *
	 * @param year positive jalali year
	 * @return if provided year was leap it returns true
	 */
	protected boolean leapPersiana(double year) {
		if ((_persianaToJd(year + 1, 1, 1) - _persianaToJd(year, 1, 1)) > 365) {
			return true;
		}

		return false;
	}

	private void _calcJulian() {
		double j = _juliandayDayValue;

		double[] date = _jdToGregorian(j);

		_gregorianYearValue = date[0];

		_gregorianMonthSelectedIndex = date[1] - 1;

		_gregorianDayValue = date[2];
	}

	private double _dcos(double d) {
		return Math.cos(_dtr(d));
	}

	private double _deltat(double year) {
		double dt = 0.0;

		if ((year >= 1620) && (year <= 2000)) {
			int i = (int)Math.floor((year - 1620) / 2);

			double f = ((year - 1620) / 2) - i;

			dt = _deltaTtab[i] + ((_deltaTtab[i + 1] - _deltaTtab[i]) * f);
		}
		else {
			double t = (year - 2000) / 100;

			if (year < 948) {
				dt = 2177 + (497 * t) + (44.1 * t * t);
			}
			else {
				dt = 102 + (102 * t) + (25.3 * t * t);

				if ((year > 2000) && (year < 2100)) {
					dt += 0.37 * (year - 2100);
				}
			}
		}

		return dt;
	}

	private double _dsin(double d) {
		return Math.sin(_dtr(d));
	}

	private double _dtr(double d) {
		return (d * Math.PI) / 180.0;
	}

	private double _equationOfTime(double jd) {
		double tau = (jd - _j2000) / _julianMillennium;

		double l0 =
			280.4664567 + (360007.6982779 * tau) + (0.03032028 * tau * tau) +
				((tau * tau * tau) / 49931) +
					-((tau * tau * tau * tau) / 15300) +
						-((tau * tau * tau * tau * tau) / 2000000);

		l0 = _fixangle(l0);

		double alpha = _sunpos(jd)[10];

		double deltaPsi = _nutation(jd)[0];

		double epsilon = _obliqeq(jd) + _nutation(jd)[1];

		double e = l0 + -0.0057183 + -alpha + (deltaPsi * _dcos(epsilon));
		e = e - (20.0 * Math.floor(e / 20.0));
		e = e / (24 * 60);

		return e;
	}

	private double _equinox(double year, int which) {
		double y = 0.0;

		int j = 0;

		double[][] jde0Tab = null;

		if (year < 1000) {
			jde0Tab = _jde0Tab1000;
			y = year / 1000;
		}
		else {
			jde0Tab = _jde0Tab2000;
			y = (year - 2000) / 1000;
		}

		double jde0 =
			jde0Tab[which][0] + (jde0Tab[which][1] * y) +
				(jde0Tab[which][2] * y * y) + (jde0Tab[which][3] * y * y * y) +
					(jde0Tab[which][4] * y * y * y * y);

		double t = (jde0 - 2451545.0) / 36525;

		double w = (35999.373 * t) - 2.47;

		double deltaL = 1 + (0.0334 * _dcos(w)) + (0.0007 * _dcos(2 * w));

		double s = 0;

		for (int i = j = 0; i < 24; i++) {
			s +=
				_equinoxpTerms[j] *
					_dcos(_equinoxpTerms[j + 1] + (_equinoxpTerms[j + 2] * t));
			j += 3;
		}

		return jde0 + ((s * 0.00001) / deltaL);
	}

	private double _fixangle(double a) {
		return a - (360.0 * Math.floor(a / 360.0));
	}

	private double _fixangr(double a) {
		return a - ((2 * Math.PI) * Math.floor(a / (2 * Math.PI)));
	}

	private double _gregorianToJd(double year, double month, double day) {
		double temp = Math.floor(
			(((367 * month) - 362) / 12) +
				((month <= 2) ? 0 : (_leapGregorian(year) ? -1 : -2)) + day);

		return (_gregorianEpoch - 1) + (365 * (year - 1)) +
			Math.floor((year - 1) / 4) + -Math.floor((year - 1) / 100) +
				Math.floor((year - 1) / 400) + temp;
	}

	private double[] _jdToGregorian(double jd) {
		double wjd = Math.floor(jd - 0.5) + 0.5;

		double depoch = wjd - _gregorianEpoch;

		double quadricent = Math.floor(depoch / 146097);

		double dqc = _mod(depoch, 146097);

		double cent = Math.floor(dqc / 36524);

		double dcent = _mod(dqc, 36524);

		double quad = Math.floor(dcent / 1461);

		double dquad = _mod(dcent, 1461);

		double yindex = Math.floor(dquad / 365);

		double year = (quadricent * 400) + (cent * 100) + (quad * 4) + yindex;

		if (!((cent == 4) || (yindex == 4))) {
			year++;
		}

		double yearday = wjd - _gregorianToJd(year, 1, 1);

		double leapadj =
			(wjd < _gregorianToJd(year, 3, 1)) ? 0 :
				(_leapGregorian(year) ? 1 : 2);

		double month = Math.floor((((yearday + leapadj) * 12) + 373) / 367);

		double day = (wjd - _gregorianToJd(year, month, 1)) + 1;

		return new double[] {year, month, day};
	}

	private double[] _jdToPersian(double jd) {
		double ycycle = 0.0;

		jd = Math.floor(jd) + 0.5;

		double depoch = jd - _persianToJd(475, 1, 1);

		double cycle = Math.floor(depoch / 1029983);

		double cyear = _mod(depoch, 1029983);

		if (cyear == 1029982) {
			ycycle = 2820;
		}
		else {
			double aux1 = Math.floor(cyear / 366);

			double aux2 = _mod(cyear, 366);

			ycycle =
				Math.floor(((2134 * aux1) + (2816 * aux2) + 2815) / 1028522) +
					aux1 + 1;
		}

		double year = ycycle + (2820 * cycle) + 474;

		if (year <= 0) {
			year--;
		}

		double yday = (jd - _persianToJd(year, 1, 1)) + 1;

		double month =
			(yday <= 186) ? Math.ceil(yday / 31) : Math.ceil((yday - 6) / 30);

		double day = (jd - _persianToJd(year, month, 1)) + 1;

		return new double[] {year, month, day};
	}

	private double[] _jdToPersiana(double jd) {
		jd = Math.floor(jd) + 0.5;

		double[] adr = _persianaYear(jd);

		double year = adr[0];

		double yday = (Math.floor(jd) - _persianaToJd(year, 1, 1)) + 1;

		double month =
			(yday <= 186) ? Math.ceil(yday / 31) : Math.ceil((yday - 6) / 30);

		double day = (Math.floor(jd) - _persianaToJd(year, month, 1)) + 1;

		return new double[] {year, month, day};
	}

	private double _jwday(double j) {
		return _mod(Math.floor(j + 1.5), 7);
	}

	private boolean _leapGregorian(double year) {
		if (((year % 4) == 0) &&
			!(((year % 100) == 0) && ((year % 400) != 0))) {

			return true;
		}

		return false;
	}

	private double _mod(double a, double b) {
		return a - (b * Math.floor(a / b));
	}

	private double[] _nutation(double jd) {
		double t1 = (jd - 2451545.0) / 36525.0;

		double t2 = 0.0;

		double dp = 0.0;

		double de = 0.0;

		double ang = 0.0;

		double[] ta = new double[5];

		double t3 = t1 * (t2 = t1 * t1);

		ta[0] = _dtr(
			297.850363 + (445267.11148 * t1) - (0.0019142 * t2) +
				(t3 / 189474.0));

		ta[1] = _dtr(
			357.52772 + (35999.05034 * t1) - (0.0001603 * t2) -
				(t3 / 300000.0));

		ta[2] = _dtr(
			134.96298 + (477198.867398 * t1) + (0.0086972 * t2) +
				(t3 / 56250.0));

		ta[3] = _dtr(
			93.27191 + (483202.017538 * t1) - (0.0036825 * t2) + (t3 / 327270));

		ta[4] = _dtr(
			125.04452 - (1934.136261 * t1) + (0.0020708 * t2) +
				(t3 / 450000.0));

		for (int i = 0; i < 5; i++) {
			ta[i] = _fixangr(ta[i]);
		}

		double to10 = t1 / 10.0;

		for (int i = 0; i < 63; i++) {
			ang = 0;

			for (int j = 0; j < 5; j++) {
				if (_nutArgMult[(i * 5) + j] != 0) {
					ang += _nutArgMult[(i * 5) + j] * ta[j];
				}
			}

			dp +=
				(_nutArgCoeff[i * 4] + (_nutArgCoeff[(i * 4) + 1] * to10)) *
					Math.sin(ang);

			double temp =
				_nutArgCoeff[(i * 4) + 2] + (_nutArgCoeff[(i * 4) + 3] * to10);

			de += temp * Math.cos(ang);
		}

		double deltaPsi = dp / (3600.0 * 10000.0);

		double deltaEpsilon = de / (3600.0 * 10000.0);

		return new double[] {deltaPsi, deltaEpsilon};
	}

	private double _obliqeq(double jd) {
		double u = 0.0;

		double v = u = (jd - _j2000) / (_julianCentury * 100);

		double eps = 23 + (26 / 60.0) + (21.448 / 3600.0);

		if (Math.abs(u) < 1.0) {
			for (int i = 0; i < 10; i++) {
				eps += (_oterms[i] / 3600.0) * v;

				v *= u;
			}
		}

		return eps;
	}

	private double _persianaToJd(double year, double month, double day) {
		double[] adr = {year - 1, 0};

		double guess = (_persianEpoch - 1) + (_tropicalYear * ((year - 1) - 1));

		while (adr[0] < year) {
			adr = _persianaYear(guess);

			guess = adr[1] + (_tropicalYear + 2);
		}

		double equinox = adr[1];

		return equinox +
			((month <= 7) ? ((month - 1) * 31) : (((month - 1) * 30) + 6)) +
				(day - 1);
	}

	private double[] _persianaYear(double jd) {
		double guess = _jdToGregorian(jd)[0] - 2;

		double lasteq = _tehranEquinoxJd(guess);

		while (lasteq > jd) {
			guess--;
			lasteq = _tehranEquinoxJd(guess);
		}

		double nexteq = lasteq - 1;

		while (!((lasteq <= jd) && (jd < nexteq))) {
			lasteq = nexteq;
			guess++;
			nexteq = _tehranEquinoxJd(guess);
		}

		double adr = Math.round((lasteq - _persianEpoch) / _tropicalYear) + 1;

		return new double[] {adr, lasteq};
	}

	private double _persianToJd(double year, double month, double day) {
		double epbase = year - ((year >= 0) ? 474 : 473);

		double epyear = 474 + _mod(epbase, 2820);

		return day +
			((month <= 7) ? ((month - 1) * 31) : (((month - 1) * 30) + 6)) +
				Math.floor(((epyear * 682) - 110) / 2816) +
					((epyear - 1) * 365) +
						(Math.floor(epbase / 2820) * 1029983) +
							(_persianEpoch - 1);
	}

	private double _rtd(double r) {
		return (r * 180.0) / Math.PI;
	}

	private void _setJulian(double j) {
		_juliandayDayValue = j;
		_calcJulian();
	}

	private double[] _sunpos(double jd) {
		double t1 = (jd - _j2000) / _julianCentury;

		double t2 = t1 * t1;

		double l0 = 280.46646 + (36000.76983 * t1) + (0.0003032 * t2);

		l0 = _fixangle(l0);

		double m = 357.52911 + (35999.05029 * t1) + (-0.0001537 * t2);

		m = _fixangle(m);

		double e = 0.016708634 + (-0.000042037 * t1) + (-0.0000001267 * t2);

		double c =
			((1.914602 + (-0.004817 * t1) + (-0.000014 * t2)) * _dsin(m)) +
				((0.019993 - (0.000101 * t1)) * _dsin(2 * m)) +
					(0.000289 * _dsin(3 * m));

		double sunLong = l0 + c;

		double sunAnomaly = m + c;

		double sunR =
			(1.000001018 * (1 - (e * e))) / (1 + (e * _dcos(sunAnomaly)));

		double omega = 125.04 - (1934.136 * t1);

		double lambda = sunLong + -0.00569 + (-0.00478 * _dsin(omega));

		double epsilon0 = _obliqeq(jd);

		double epsilon = epsilon0 + (0.00256 * _dcos(omega));

		double alpha = _rtd(
			Math.atan2(_dcos(epsilon0) * _dsin(sunLong), _dcos(sunLong)));
		alpha = _fixangle(alpha);

		double delta = _rtd(Math.asin(_dsin(epsilon0) * _dsin(sunLong)));

		double alphaApp = _rtd(
			Math.atan2(_dcos(epsilon) * _dsin(lambda), _dcos(lambda)));

		alphaApp = _fixangle(alphaApp);

		double deltaApp = _rtd(Math.asin(_dsin(epsilon) * _dsin(lambda)));

		return new double[] {
			l0, m, e, c, sunLong, sunAnomaly, sunR, lambda, alpha, delta,
			alphaApp, deltaApp
		};
	}

	private double _tehranEquinox(double year) {
		double equJED = _equinox(year, 0);

		double equJD = equJED - (_deltat(year) / (24 * 60 * 60));

		double equAPP = equJD + _equationOfTime(equJED);

		double dtTehran = (52 + (30 / 60.0) + (0 / (60.0 * 60.0))) / 360;

		return equAPP + dtTehran;
	}

	private double _tehranEquinoxJd(double year) {
		double ep = _tehranEquinox(year);

		return Math.floor(ep);
	}

	private void _updateFromGregorian(
		int gregorianYear, int gregorianMonth, int gregorianDay) {

		double year = _gregorianYearValue = gregorianYear;

		double mon = _gregorianMonthSelectedIndex = gregorianMonth;

		double mday = _gregorianDayValue + gregorianDay;

		double j = _gregorianToJd(year, mon + 1, mday);

		_juliandayDayValue = j;

		double weekday = _jwday(j);

		_persianaWeekDay = (int)weekday;

		_perscal = _jdToPersian(j);

		_perscal = _jdToPersiana(j);

		_persianaYearValue = _perscal[0];

		_persianaMonthSelectedIndex = _perscal[1] - 1;

		_persianaDayValue = _perscal[2];
	}

	private void _validateDateValues(int year, int day) {
		if ((year < 0) || (day < 0))

			throw new IllegalArgumentException(
				"Wrong value(s). date's year-month-day can not be negative");
	}

	private void _validateDateValues(int year, int month, int day) {
		if ((year < 0) || (month < 0) || (day < 0))

			throw new IllegalArgumentException(
				"Wrong value(s). date's year-month-day can not be negative");
	}

	private double[] _deltaTtab = {
		121, 112, 103, 95, 88, 82, 77, 72, 68, 63, 60, 56, 53, 51, 48, 46, 44,
		42, 40, 38, 35, 33, 31, 29, 26, 24, 22, 20, 18, 16, 14, 12, 11, 10, 9,
		8, 7, 7, 7, 7, 7, 7, 8, 8, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 10,
		10, 11, 11, 11, 11, 11, 12, 12, 12, 12, 13, 13, 13, 14, 14, 14, 14, 15,
		15, 15, 15, 15, 16, 16, 16, 16, 16, 16, 16, 16, 15, 15, 14, 13, 13.1,
		12.5, 12.2, 12, 12, 12, 12, 12, 12, 11.9, 11.6, 11, 10.2, 9.2, 8.2, 7.1,
		6.2, 5.6, 5.4, 5.3, 5.4, 5.6, 5.9, 6.2, 6.5, 6.8, 7.1, 7.3, 7.5, 7.6,
		7.7, 7.3, 6.2, 5.2, 2.7, 1.4, -1.2, -2.8, -3.8, -4.8, -5.5, -5.3, -5.6,
		-5.7, -5.9, -6, -6.3, -6.5, -6.2, -4.7, -2.8, -0.1, 2.6, 5.3, 7.7, 10.4,
		13.3, 16, 18.2, 20.2, 21.1, 22.4, 23.5, 23.8, 24.3, 24, 23.9, 23.9,
		23.7, 24, 24.3, 25.3, 26.2, 27.3, 28.2, 29.1, 30, 30.7, 31.4, 32.2,
		33.1, 34, 35, 36.5, 38.3, 40.2, 42.2, 44.5, 46.5, 48.5, 50.5, 52.2,
		53.8, 54.9, 55.8, 56.9, 58.3, 60, 61.6, 63, 65, 66.6
	};
	private double[] _equinoxpTerms = {
		485, 324.96, 1934.136, 203, 337.23, 32964.467, 199, 342.08, 20.186, 182,
		27.85, 445267.112, 156, 73.14, 45036.886, 136, 171.52, 22518.443, 77,
		222.54, 65928.934, 74, 296.72, 3034.906, 70, 243.58, 9037.513, 58,
		119.81, 33718.147, 52, 297.17, 150.678, 50, 21.02, 2281.226, 45, 247.54,
		29929.562, 44, 325.15, 31555.956, 29, 60.93, 4443.417, 18, 155.12,
		67555.328, 17, 288.79, 4562.452, 16, 198.04, 62894.029, 14, 199.76,
		31436.921, 12, 95.39, 14577.848, 12, 287.11, 31931.756, 12, 320.81,
		34777.259, 9, 227.73, 1222.114, 8, 15.45, 16859.074
	};
	private double _gregorianDayValue;
	private double _gregorianEpoch = 1721425.5;
	private double _gregorianMonthSelectedIndex;
	private double _gregorianYearValue;
	private double _j2000 = 2451545.0;
	private double[][] _jde0Tab1000 = {
		{1721139.29189, 365242.13740, 0.06134, 0.00111, -0.00071},
		{1721233.25401, 365241.72562, -0.05323, 0.00907, 0.00025},
		{1721325.70455, 365242.49558, -0.11677, -0.00297, 0.00074},
		{1721414.39987, 365242.88257, -0.00769, -0.00933, -0.00006}
	};
	private double[][] _jde0Tab2000 = {
		{2451623.80984, 365242.37404, 0.05169, -0.00411, -0.00057},
		{2451716.56767, 365241.62603, 0.00325, 0.00888, -0.00030},
		{2451810.21715, 365242.01767, -0.11575, 0.00337, 0.00078},
		{2451900.05952, 365242.74049, -0.06223, -0.00823, 0.00032}
	};
	private double _julianCentury = 36525.0;
	private double _juliandayDayValue;
	private double _julianMillennium = _julianCentury * 10;
	//	private String[] _normLeap = {"Normal year", "Leap year"};
	private double[] _nutArgCoeff = {
		-171996, -1742, 92095, 89, -13187, -16, 5736, -31, -2274, -2, 977, -5,
		2062, 2, -895, 5, 1426, -34, 54, -1, 712, 1, -7, 0, -517, 12, 224, -6,
		-386, -4, 200, 0, -301, 0, 129, -1, 217, -5, -95, 3, -158, 0, 0, 0, 129,
		1, -70, 0, 123, 0, -53, 0, 63, 0, 0, 0, 63, 1, -33, 0, -59, 0, 26, 0,
		-58, -1, 32, 0, -51, 0, 27, 0, 48, 0, 0, 0, 46, 0, -24, 0, -38, 0, 16,
		0, -31, 0, 13, 0, 29, 0, 0, 0, 29, 0, -12, 0, 26, 0, 0, 0, -22, 0, 0, 0,
		21, 0, -10, 0, 17, -1, 0, 0, 16, 0, -8, 0, -16, 1, 7, 0, -15, 0, 9, 0,
		-13, 0, 7, 0, -12, 0, 6, 0, 11, 0, 0, 0, -10, 0, 5, 0, -8, 0, 3, 0, 7,
		0, -3, 0, -7, 0, 0, 0, -7, 0, 3, 0, -7, 0, 3, 0, 6, 0, 0, 0, 6, 0, -3,
		0, 6, 0, -3, 0, -6, 0, 3, 0, -6, 0, 3, 0, 5, 0, 0, 0, -5, 0, 3, 0, -5,
		0, 3, 0, -5, 0, 3, 0, 4, 0, 0, 0, 4, 0, 0, 0, 4, 0, 0, 0, -4, 0, 0, 0,
		-4, 0, 0, 0, -4, 0, 0, 0, 3, 0, 0, 0, -3, 0, 0, 0, -3, 0, 0, 0, -3, 0,
		0, 0, -3, 0, 0, 0, -3, 0, 0, 0, -3, 0, 0, 0, -3, 0, 0, 0
	};
	private double[] _nutArgMult = {
		0, 0, 0, 0, 1, -2, 0, 0, 2, 2, 0, 0, 0, 2, 2, 0, 0, 0, 0, 2, 0, 1, 0, 0,
		0, 0, 0, 1, 0, 0, -2, 1, 0, 2, 2, 0, 0, 0, 2, 1, 0, 0, 1, 2, 2, -2, -1,
		0, 2, 2, -2, 0, 1, 0, 0, -2, 0, 0, 2, 1, 0, 0, -1, 2, 2, 2, 0, 0, 0, 0,
		0, 0, 1, 0, 1, 2, 0, -1, 2, 2, 0, 0, -1, 0, 1, 0, 0, 1, 2, 1, -2, 0, 2,
		0, 0, 0, 0, -2, 2, 1, 2, 0, 0, 2, 2, 0, 0, 2, 2, 2, 0, 0, 2, 0, 0, -2,
		0, 1, 2, 2, 0, 0, 0, 2, 0, -2, 0, 0, 2, 0, 0, 0, -1, 2, 1, 0, 2, 0, 0,
		0, 2, 0, -1, 0, 1, -2, 2, 0, 2, 2, 0, 1, 0, 0, 1, -2, 0, 1, 0, 1, 0, -1,
		0, 0, 1, 0, 0, 2, -2, 0, 2, 0, -1, 2, 1, 2, 0, 1, 2, 2, 0, 1, 0, 2, 2,
		-2, 1, 1, 0, 0, 0, -1, 0, 2, 2, 2, 0, 0, 2, 1, 2, 0, 1, 0, 0, -2, 0, 2,
		2, 2, -2, 0, 1, 2, 1, 2, 0, -2, 0, 1, 2, 0, 0, 0, 1, 0, -1, 1, 0, 0, -2,
		-1, 0, 2, 1, -2, 0, 0, 0, 1, 0, 0, 2, 2, 1, -2, 0, 2, 0, 1, -2, 1, 0, 2,
		1, 0, 0, 1, -2, 0, -1, 0, 1, 0, 0, -2, 1, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0,
		1, 2, 0, -1, -1, 1, 0, 0, 0, 1, 1, 0, 0, 0, -1, 1, 2, 2, 2, -1, -1, 2,
		2, 0, 0, -2, 2, 2, 0, 0, 3, 2, 2, 2, -1, 0, 2, 2
	};
	private double[] _oterms = {
		-4680.93, -1.55, 1999.25, -51.38, -249.67, -39.05, 7.12, 27.87, 5.79,
		2.45
	};
	private double[] _perscal;
	private double _persianaDayValue;
	private double _persianaMonthSelectedIndex;
	private int _persianaWeekDay;
	private double _persianaYearValue;
	private double _persianEpoch = 1948320.5;
	private double _tropicalYear = 365.24219878;

}