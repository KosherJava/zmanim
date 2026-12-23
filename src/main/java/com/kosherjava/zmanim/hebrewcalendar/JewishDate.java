/*
 * Zmanim Java API
 * Copyright © 2011 - 2026 Eliyahu Hershfeld
 * Copyright © September 2002 Avrom Finkelstein
 * Copyright © 2026 Moshe Dicker
 *
 * This library is free software; you can redistribute it and/or modify it under the terms of the GNU Lesser General
 * Public License as published by the Free Software Foundation; version 2.1 of the License.
 *
 * This library is distributed in the hope that it will be useful,but WITHOUT ANY WARRANTY; without even the implied
 * warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public License for more
 * details.
 * You should have received a copy of the GNU Lesser General Public License along with this library; if not, write to
 * the Free Software Foundation, Inc., 51 Franklin Street, Fifth Floor, Boston, MA 02110-1301 USA,
 * or connect to: http://www.gnu.org/licenses/old-licenses/lgpl-2.1.html
 */
package com.kosherjava.zmanim.hebrewcalendar;

import java.time.LocalDate;
import java.time.ZonedDateTime;

/**
 * The JewishDate is the base calendar class, that supports maintenance of a {@link LocalDate}
 * instance along with the corresponding Jewish date. This class can use the standard Java Date and Calendar
 * classes for setting and maintaining the dates, but it does not subclass these classes or use them internally
 * in any calculations. This class also does not have a concept of a time (which the Date class does). Please
 * note that the calendar does not support dates prior to 1 Tishrei of the Jewish year 1 (September 7, 3761 BCE). Also keep in
 * mind that the Gregorian calendar started on October 15, 1582. Any Gregorian date prior to that is in the <a
 * href="https://en.wikipedia.org/wiki/Proleptic_Gregorian_calendar">proleptic Gregorian calendar</a> that {@link LocalDate}
 * uses, and not in the Julian calendar that historical dates are usually given in. For example, historical (Julian)
 * dates around 500 BCE are about 5 days later than the date in this class. {@link LocalDate} also has a year 0, so 1 BCE is year 0 and 500 BCE
 * is year -499. Any calculations prior to <a
 * href="http://en.wikipedia.org/wiki/Hillel_II">Hillel II's (Hakatan's</a>) calendar (4119 in the Jewish Calendar / 359
 * CE Julian as recorded by <a href="http://en.wikipedia.org/wiki/Hai_Gaon">Rav Hai Gaon</a>) would be just an
 * approximation, since <em>Rosh Chodesh</em> and leap years were set by <em>Beis Din</em> and not by a fixed calculation.
 *
 * This open source Java code was written by <a href="https://www.linkedin.com/in/avromf/">Avrom Finkelstein</a> from his C++
 * code. It was refactored to fit the KosherJava Zmanim API with simplification of the code, enhancements and some bug
 * fixing.
 *
 * Some of Avrom's original C++ code was translated from
 * <a href="https://web.archive.org/web/20120124134148/http://emr.cs.uiuc.edu/~reingold/calendar.C">C/C++ code</a> in
 * <a href="http://www.calendarists.com">Calendrical Calculations</a> by Nachum Dershowitz and Edward M.
 * Reingold, Software-- Practice &amp; Experience, vol. 20, no. 9 (September, 1990), pp. 899- 928. Any method with the mark
 * "ND+ER" indicates that the method was taken from this source with minor modifications.
 *
 * If you are looking for a class that implements a Jewish calendar version of the Calendar class, one is available from
 * the <a href="http://site.icu-project.org/" >ICU (International Components for Unicode)</a> project, formerly part of
 * IBM's DeveloperWorks.
 *
 * @see JewishCalendar
 * @see HebrewDateFormatter
 * @see java.util.Date
 * @see java.util.Calendar
 * @author © Avrom Finkelstein 2002
 * @author © Moshe Dicker 2026
 * @author © Eliyahu Hershfeld 2011 - 2026
 */
public class JewishDate implements Comparable<JewishDate>, Cloneable {
	/**
	 * Value of the month field indicating Nissan, the first numeric month of the year in the Jewish calendar. With the year
	 * starting at {@link #TISHREI}, it would actually be the 7th (or 8th in a {@link #isJewishLeapYear() leap year}) month of
	 * the year.
	 */
	public static final int NISSAN = 1;

	/**
	 * Value of the month field indicating Iyar, the second numeric month of the year in the Jewish calendar. With the year starting
	 * at {@link #TISHREI}, it would actually be the 8th (or 9th in a {@link #isJewishLeapYear() leap year}) month of the year.
	 */
	public static final int IYAR = 2;

	/**
	 * Value of the month field indicating Sivan, the third numeric month of the year in the Jewish calendar. With the year starting
	 * at {@link #TISHREI}, it would actually be the 9th (or 10th in a {@link #isJewishLeapYear() leap year}) month of the year.
	 */
	public static final int SIVAN = 3;

	/**
	 * Value of the month field indicating Tammuz, the fourth numeric month of the year in the Jewish calendar. With the year
	 * starting at {@link #TISHREI}, it would actually be the 10th (or 11th in a {@link #isJewishLeapYear() leap year}) month of the
	 * year.
	 */
	public static final int TAMMUZ = 4;

	/**
	 * Value of the month field indicating Av, the fifth numeric month of the year in the Jewish calendar. With the year starting at
	 * {@link #TISHREI}, it would actually be the 11th (or 12th in a {@link #isJewishLeapYear() leap year}) month of the year.
	 */
	public static final int AV = 5;

	/**
	 * Value of the month field indicating Elul, the sixth numeric month of the year in the Jewish calendar. With the year starting
	 * at {@link #TISHREI}, it would actually be the 12th (or 13th in a {@link #isJewishLeapYear() leap year}) month of the year.
	 */
	public static final int ELUL = 6;

	/**
	 * Value of the month field indicating Tishrei, the seventh numeric month of the year in the Jewish calendar. With the year
	 * starting at this month, it would actually be the 1st month of the year.
	 */
	public static final int TISHREI = 7;

	/**
	 * Value of the month field indicating Cheshvan/marcheshvan, the eighth numeric month of the year in the Jewish calendar. With
	 * the year starting at {@link #TISHREI}, it would actually be the 2nd month of the year.
	 */
	public static final int CHESHVAN = 8;

	/**
	 * Value of the month field indicating Kislev, the ninth numeric month of the year in the Jewish calendar. With the year starting
	 * at {@link #TISHREI}, it would actually be the 3rd month of the year.
	 */
	public static final int KISLEV = 9;

	/**
	 * Value of the month field indicating Teves, the tenth numeric month of the year in the Jewish calendar. With the
	 * year starting at {@link #TISHREI}, it would actually be the 4th month of the year.
	 */
	public static final int TEVES = 10;

	/**
	 * Value of the month field indicating Shevat, the eleventh numeric month of the year in the Jewish calendar. With
	 * the year starting at {@link #TISHREI}, it would actually be the 5th month of the year.
	 */
	public static final int SHEVAT = 11;

	/**
	 * Value of the month field indicating Adar (or Adar I in a {@link #isJewishLeapYear() leap year}), the twelfth
	 * numeric month of the year in the Jewish calendar. With the year starting at {@link #TISHREI}, it would actually
	 * be the 6th month of the year.
	 */
	public static final int ADAR = 12;

	/**
	 * Value of the month field indicating Adar II, the leap (intercalary or embolismic) thirteenth (Undecimber) numeric
	 * month of the year added in Jewish {@link #isJewishLeapYear() leap year}). The leap years are years 3, 6, 8, 11,
	 * 14, 17 and 19 of a 19-year cycle. With the year starting at {@link #TISHREI}, it would actually be the 7th month
	 * of the year.
	 */
	public static final int ADAR_II = 13;

	/**
	 * the Jewish epoch using the RD (Rata Die/Fixed Date or Reingold Dershowitz) day used in Calendrical Calculations.
	 * Day 1 is January 1, 0001 of the Gregorian calendar
	 */
	private static final int JEWISH_EPOCH = -1373429;

	/** The absolute date of 1 Tishrei of the Jewish year 1 (September 7, 3761 BCE), the first date that is supported. */
	private static final int FIRST_ABS_DATE = JEWISH_EPOCH + 2;

	/** The number  of <em>chalakim</em> (18) in a minute.*/
	private static final int CHALAKIM_PER_MINUTE = 18;
	/** The number  of <em>chalakim</em> (1080) in an hour.*/
	private static final int CHALAKIM_PER_HOUR = 1080;
	/** The number of <em>chalakim</em> (25,920) in a 24-hour day .*/
	private static final long CHALAKIM_PER_DAY = 25920; // 24 * 1080
	/** The number  of <em>chalakim</em> in an average Jewish month. A month has 29 days, 12 hours and 793
	 * <em>chalakim</em> (44 minutes and 3.3 seconds) for a total of 765,433 <em>chalakim</em>*/
	private static final long CHALAKIM_PER_MONTH = 765433; // (29 * 24 + 12) * 1080 + 793
	/**
	 * Days from the beginning of Sunday till <em>molad BaHaRaD</em>. Calculated as 1 day, 5 hours and 204 <em>chalakim</em> =
	 * (24 + 5) * 1080 + 204 = 31524
	 */
	private static final int CHALAKIM_MOLAD_TOHU = 31524;

	/**
	 * A short year where both {@link #CHESHVAN} and {@link #KISLEV} are 29 days.
	 *
	 * @see #getCheshvanKislevKviah()
	 * @see HebrewDateFormatter#getFormattedKviah(int)
	 */
	public static final int CHASERIM = 0;

	/**
	 * An ordered year where {@link #CHESHVAN} is 29 days and {@link #KISLEV} is 30 days.
	 *
	 * @see #getCheshvanKislevKviah()
	 * @see HebrewDateFormatter#getFormattedKviah(int)
	 */
	public static final int KESIDRAN = 1;

	/**
	 * A long year where both {@link #CHESHVAN} and {@link #KISLEV} are 30 days.
	 *
	 * @see #getCheshvanKislevKviah()
	 * @see HebrewDateFormatter#getFormattedKviah(int)
	 */
	public static final int SHELAIMIM = 2;

	/** the internal Jewish month.*/
	private int jewishMonth;
	/** the internal Jewish day.*/
	private int jewishDay;
	/** the internal Jewish year.*/
	private int jewishYear;
	/** the internal count of <em>molad</em> hours.*/
	private int moladHours;
	/** the internal count of <em>molad</em> minutes.*/
	private int moladMinutes;
	/** the internal count of <em>molad chalakim</em>.*/
	private int moladChalakim;

	/**
	 * Returns the <em>molad</em> hours. Only a JewishDate object populated with {@link #getMolad()},
	 * {@link #setJewishDate(int, int, int, int, int, int)} or {@link #setMoladHours(int)} will have this field
	 * populated. A regular JewishDate object will have this field set to 0.
	 *
	 * @return the <em>molad</em> hours
	 * @see #setMoladHours(int)
	 * @see #getMolad()
	 * @see #setJewishDate(int, int, int, int, int, int)
	 */
	public int getMoladHours() {
	 	return moladHours;
	}

	/**
	 * Sets the <em>molad</em> hours.
	 *
	 * @param moladHours the <em>molad</em> hours to set
	 * @see #getMoladHours()
	 * @see #getMolad()
	 * @see #setJewishDate(int, int, int, int, int, int)
	 *
	 */
	public void setMoladHours(int moladHours) {
	 	this.moladHours = moladHours;
	}

	/**
	 * Returns the <em>molad</em> minutes. Only an object populated with {@link #getMolad()},
	 * {@link #setJewishDate(int, int, int, int, int, int)} or {@link #setMoladMinutes(int)} will have these fields populated.
	 * A regular JewishDate object will have this field set to 0.
	 *
	 * @return the <em>molad</em> minutes
	 * @see #setMoladMinutes(int)
	 * @see #getMolad()
	 * @see #setJewishDate(int, int, int, int, int, int)
	 */
	public int getMoladMinutes() {
	 	return moladMinutes;
	}

	/**
	 * Sets the <em>molad</em> minutes. The expectation is that the traditional minute-less <em>chalakim</em> will be broken out to
	 * minutes and {@link #setMoladChalakim(int) <em>chalakim</em> / parts} , so 793 (TaShTZaG) parts would have the minutes set to
	 * 44 and <em>chalakim</em> to 1.
	 *
	 * @param moladMinutes the molad minutes to set
	 * @see #getMoladMinutes()
	 * @see #setMoladChalakim(int)
	 * @see #getMolad()
	 * @see #setJewishDate(int, int, int, int, int, int)
	 *
	 */
	public void setMoladMinutes(int moladMinutes) {
	 	this.moladMinutes = moladMinutes;
	}

	/**
	 * Sets the <em>molad</em> chalakim/parts. The expectation is that the traditional minute-less <em>chalakim</em> will be broken
	 * out to {@link #setMoladMinutes(int) minutes} and chalakim, so 793 (TaShTZaG) parts would have the minutes set to 44 and
	 * <em>chalakim</em> to 1.
	 *
	 * @param moladChalakim the <em>molad chalakim</em> / parts to set
	 * @see #getMoladChalakim()
	 * @see #setMoladMinutes(int)
	 * @see #getMolad()
	 * @see #setJewishDate(int, int, int, int, int, int)
	 *
	 */
	public void setMoladChalakim(int moladChalakim) {
	 	this.moladChalakim = moladChalakim;
	}

	/**
	 * Returns the <em>molad chalakim</em> / parts. Only an object populated with {@link #getMolad()},
	 * {@link #setJewishDate(int, int, int, int, int, int)} or {@link #setMoladChalakim(int)} will have these fields
	 * populated. A regular JewishDate object will have this field set to 0.
	 *
	 * @return the <em>molad chalakim</em> / parts
	 * @see #setMoladChalakim(int)
	 * @see #getMolad()
	 * @see #setJewishDate(int, int, int, int, int, int)
	 */
	public int getMoladChalakim() {
	 	return moladChalakim;
	}

	/** 1 == Sunday, 2 == Monday, etc... */
	private int dayOfWeek;

	/** Returns the absolute date (days since January 1, 0001 of the Gregorian calendar).
	 * @see #getAbsDate()
	 * @see #setAbsDate(int)
	 */
	private int gregorianAbsDate;

	/**
	 * The absolute date of 1970-01-01, the epoch day 0 of {@link LocalDate#toEpochDay()}.
	 */
	private static final int ABS_DATE_OF_EPOCH_DAY_0 = 719163;

	/**
	 * Computes the Gregorian date from the absolute date.
	 * @param absDate the absolute date
	 * @return the {@code LocalDate}.
	 */
	private static LocalDate absDateToDate(int absDate) {
	 	// ofEpochDay also handles dates before January 1, 0001 (the proleptic Gregorian year 0 and earlier), such as the
	 	// molad of an early year (see issue #307)
	 	return LocalDate.ofEpochDay((long) absDate - ABS_DATE_OF_EPOCH_DAY_0);
	}

	/**
	 * Returns the absolute date (days since January 1, 0001 of the Gregorian calendar).
	 *
	 * @return the number of days since January 1, 1
	 */
	public int getAbsDate() {
	 	return gregorianAbsDate;
	}

	/**
	 * Computes the absolute date (days since January 1, 0001 of the Gregorian calendar) of a Gregorian date.
	 *
	 * @param localDate the Gregorian date
	 * @return the absolute Gregorian day
	 */
	private static int gregorianDateToAbsDate(LocalDate localDate) {
		return Math.toIntExact(localDate.toEpochDay() + ABS_DATE_OF_EPOCH_DAY_0);
	}

    /**
     * Returns if the year is a Jewish leap year. Years 3, 6, 8, 11, 14, 17 and 19 in the 19-year cycle are leap years.
     *
     * @param year the Jewish year.
     * @return true if it is a leap year
     * @see #isJewishLeapYear()
     */
    public static boolean isJewishLeapYear(int year) {
        return ((7 * year) + 1) % 19 < 7;
    }

    /**
     * Returns if the year the calendar is set to is a Jewish leap year. Years 3, 6, 8, 11, 14, 17 and 19 in the 19-year
     * cycle are leap years.
     *
     * @return true if it is a leap year
     * @see #isJewishLeapYear(int)
     */
    public boolean isJewishLeapYear() {
        return isJewishLeapYear(getJewishYear());
    }

    /**
     * Returns the last month of a given Jewish year. This will be 12 on a non {@link #isJewishLeapYear(int) leap year}
     * or 13 on a leap year.
     *
     * @param year the Jewish year.
     * @return 12 on a non leap year or 13 on a leap year
     * @see #isJewishLeapYear(int)
     */
    private static int getLastMonthOfJewishYear(int year) {
        return isJewishLeapYear(year) ? ADAR_II : ADAR;
    }

    /**
     * Returns the number of days elapsed from the Sunday prior to the start of the Jewish calendar to the mean
     * conjunction of Tishri of the Jewish year.
     *
     * @param year the Jewish year
     * @return the number of days elapsed from prior to the <em>molad Tohu BaHaRaD</em> (Be = Monday, <em>Ha</em> = 5
     *         hours and <em>RaD</em> = 204 <em>chalakim</em> / parts) prior to the start of the Jewish calendar, to
     *         the mean conjunction of Tishri of the Jewish year. BeHaRaD is 23:11:20 on Sunday night(5 hours 204/1080
     *         <em>chalakim</em> after sunset on Sunday evening).
     */
    public static int getJewishCalendarElapsedDays(int year) {
        // Ben Joffe's year_to_rd(), see the comment below this method. Java's int arithmetic wraps like the
        // unsigned 32-bit arithmetic of the original, so only the divisions, remainders and comparisons need care.
        // Metonic cycle (235 months per 19 years)
        int m = year * 235 + SHIFT_M;
        int month = (int) ((Integer.toUnsignedLong(m) * 1808407283L) >>> 35); // m / 19, unsigned
        int monthRemainder = m - 19 * month;
        // Chalakim cycle: the excess chalakim of each month above 29 days, less whole weeks every 2^16 months
        int monthHigh = month >>> 16;
        int d = month * MONTH_EXCESS_CHALAKIM - monthHigh * (WEEKS_PER_2_16_MONTHS_IN_DAYS * (int) CHALAKIM_PER_DAY);
        int dayOfMolad = Integer.divideUnsigned(d, (int) CHALAKIM_PER_DAY);
        int partsOfMolad = Integer.remainderUnsigned(d, (int) CHALAKIM_PER_DAY);
        // Day of the week of the molad, Monday = 0 to Sunday = 6, as (month + dayOfMolad) % 7
        int weekday = ((month + dayOfMolad) * 613566757) >>> 29;
        // The dechiyos. Molad Zaken (the molad at noon or later) and Lo ADU Rosh (Rosh Hashana can't be on Sunday,
        // Wednesday or Friday) are built into the shifted epoch: a molad from noon on is counted from the next day, so
        // the weekday is Wednesday, Friday or Sunday (2, 4 or 6) exactly when Rosh Hashana is postponed a day. GaTRaD (a
        // Tuesday molad of a regular year at 9 hours 204 chalakim or later) and BeTuTaKPaT (a Monday molad after a leap
        // year at 15 hours 589 chalakim or later) postpone a Tuesday molad by 2 days and a Monday molad by 1. As the day
        // here starts at noon, 6 hours more are added to these limits.
        int mondayPostponement = (monthRemainder < 7 && partsOfMolad >= 23269) ? 1 : 0; // BeTuTaKPaT
        int tuesdayPostponement = (monthRemainder < 12 && partsOfMolad >= 16404) ? 2 : 0; // GaTRaD
        int postponement;
        if (weekday > 1) {
            postponement = 1 - (weekday % 2); // Lo ADU Rosh
        } else {
            postponement = weekday != 0 ? tuesdayPostponement : mondayPostponement;
        }
        return month * 29 + monthHigh * WEEKS_PER_2_16_MONTHS_IN_DAYS + dayOfMolad - SHIFT_D + postponement;
    }

    /*
     * The Jewish date is converted to and from the absolute date with Ben Joffe's algorithm described in
     * https://www.benjoffe.com/fast-hebrew-date (MIT License, Copyright (c) 2026 Ben Joffe,
     * https://github.com/benjoffe/fast-world-calendars). It calculates the start of a year in constant time from the
     * molad, with the dechiyos built into the arithmetic, finds the year of a date from one estimate that is corrected by
     * at most one year, and the month and day of the year from one multiplication. The previous implementation searched
     * for the year, and then the month, one at a time from an approximation, calculating the start of the year from the
     * molad each time.
     */

    /** The excess <em>chalakim</em> of a month above 29 days (12 hours and 793 <em>chalakim</em>). */
    private static final int MONTH_EXCESS_CHALAKIM = 12 * 1080 + 793; // 13753

    /** Whole weeks, in days, of the excess <em>chalakim</em> of 2^16 months. */
    private static final int WEEKS_PER_2_16_MONTHS_IN_DAYS = (int) (((long) MONTH_EXCESS_CHALAKIM << 16) / (CHALAKIM_PER_DAY * 7) * 7); // 34769

    /**
     * The months and days (with the absolute date's offsets included) of an epoch shifted back by 423 cycles of
     * 3,447,360 months and 5,358,031 days, to a year that starts on a Monday with a molad at the start of the day, so the
     * arithmetic needs no other offsets and stays positive. The day shift is beyond the range of an int, and the
     * arithmetic wraps.
     */
    private static final int SHIFT_M = 1887378 + 181440 * 19 * 47 * 9; // 1,460,120,658
    private static final int SHIFT_D = (int) (2933804L + 5358031L * 47 * 9); // 2,269,380,917 wrapped to an int

    /** A fixed-point multiplier that turns days into years: 2^40 * 19 * 25920 / (235 * 765433), rounded up. */
    private static final long DAYS_TO_YEARS = ((19L * CHALAKIM_PER_DAY) << 40) / (235L * CHALAKIM_PER_MONTH) + 1;

    /** The offset of the year estimate from the absolute date. */
    private static final int YEAR_ESTIMATE_SHIFT = (int) (((347L - JEWISH_EPOCH - 1) * DAYS_TO_YEARS) >> 32);

    /**
     * Returns the day of the Jewish year (0 for Rosh Hashana) of an absolute date, as an unsigned value: a date before
     * the year gives a value of at least 2^32 - 385.
     * @param absDate the absolute date
     * @param year the Jewish year
     * @return the day of the year, 0 based
     */
    private static int getDayOfJewishYear(int absDate, int year) {
        return absDate - (JEWISH_EPOCH + 1) - getJewishCalendarElapsedDays(year);
    }

    /**
     * Returns the number of <em>chalakim</em> (parts - 1080 to the hour) from the original hypothetical <em>Molad Tohu</em>
     * to the year and month passed in.
     *
     * @param year the Jewish year
     * @param month the Jewish month the Jewish month, with the month numbers starting from Nissan. Use the JewishDate constants such
     *         as {@link JewishDate#TISHREI}.
     * @return the number of <em>chalakim</em> (parts - 1080 to the hour) from the original hypothetical <em>Molad Tohu</em>
     */
    private static long getChalakimSinceMoladTohu(int year, int month) {
    	 int y = year - 1;
		// Jewish lunar month = 29 days, 12 hours and 793 chalakim
		// chalakim since Molad Tohu BeHaRaD - 1 day, 5 hours and 204 chalakim
		int monthOfYear = getJewishMonthOfYear(year, month);
		int monthsElapsed = (235 * (y / 19)) // Months in complete 19-year lunar (Metonic) cycles so far
                 + (12 * (y % 19)) // Regular months in this cycle
                 + ((7 * (y % 19) + 1) / 19) // Leap months this cycle
                 + (monthOfYear - 1); // add elapsed months till the start of the molad of the month
         // return chalakim prior to BeHaRaD + number of chalakim since
         return CHALAKIM_MOLAD_TOHU + (CHALAKIM_PER_MONTH * monthsElapsed);
    }

    /**
     * Returns the number of <em>chalakim</em> (parts - 1080 to the hour) from the original hypothetical <em>Molad Tohu</em>
     * to the Jewish year and month that this Object is set to.
     *
     * @return the number of <em>chalakim</em> (parts - 1080 to the hour) from the original hypothetical <em>Molad Tohu</em>
     */
    public long getChalakimSinceMoladTohu() {
        return getChalakimSinceMoladTohu(jewishYear, jewishMonth);
    }

    /**
     * Converts the {@link JewishDate#NISSAN} based constants used by this class to numeric month starting from
     * {@link JewishDate#TISHREI}. This is required for <em>molad</em> calculations.
     *
     * @param year The Jewish year
     * @param month The Jewish Month
     * @return the Jewish month of the year starting with Tishrei
     */
    private static int getJewishMonthOfYear(int year, int month) {
        boolean isLeapYear = isJewishLeapYear(year);
        return (month + (isLeapYear ? 6 : 5)) % (isLeapYear ? 13 : 12) + 1;
    }

    /**
     * Validates that an absolute date is not before 1 Tishrei of the Jewish year 1, the first date that is supported.
     *
     * @param absDate the absolute date to validate
     * @throws IllegalArgumentException if the date is before 1 Tishrei of the year 1
     */
    private static void validateAbsDate(int absDate) {
        if (absDate < FIRST_ABS_DATE) {
            throw new IllegalArgumentException("Dates before 1 Tishrei of the Jewish year 1 are not supported");
        }
    }

    /**
     * Validates the components of a Jewish date for validity. It will throw an {@link IllegalArgumentException} if the Jewish
     * date is earlier than 1 Tishrei of the year 1, a month &lt; 1 or &gt; 12 (or 13 on a {@link #isJewishLeapYear(int)
     * leap year}), the day of month is &lt; 1 or &gt; 30, an hour &lt; 0 or &gt; 23, a minute &lt; 0 or &gt; 59 or
     * <em>chalakim</em> &lt; 0 or &gt; 17. For larger a larger number of <em>chalakim</em> such as 793 (TaShTzaG) break the
     * <em>chalakim</em> into minutes (18 <em>chalakim</em> per minutes, so it would be 44 minutes and 1 <em>chelek</em> in the
     * case of 793 / <em>TaShTzaG</em>).
     *
     * @param year the Jewish year to validate. It will reject any year &lt; 1.
     * @param month the Jewish month to validate. It will reject a month &lt; 1 or &gt; 12 (or 13 on a leap year) .
     * @param dayOfMonth the day of the Jewish month to validate. It will reject any value &lt; 1 or &gt; 30 TODO: check calling
     *         methods to see if there is any reason that the class can validate that 30 is invalid for some months.
     * @param hours the hours (for <em>molad</em> calculations). It will reject an hour &lt; 0 or &gt; 23
     * @param minutes the minutes (for <em>molad</em> calculations). It will reject a minute &lt; 0 or &gt; 59
     * @param chalakim the <em>chalakim</em> / parts (for <em>molad</em> calculations). It will reject a <em>chalakim</em> &lt; 0 or
     *         &gt; 17. For larger numbers such as 793 (<em>TaShTzaG</em>) break the <em>chalakim</em> into minutes (18
     *         <em>chalakim</em> per minutes, so it would be 44  minutes and 1 <em>chelek</em> in the case of 793 / <em>TaShTzaG</em>)
     *
     * @throws IllegalArgumentException if a Jewish date earlier than 1 Tishrei of the year 1, a month &lt; 1 or &gt; 12 (or
     *         13 on a leap year), the day of month is &lt; 1 or &gt; 30, an hour &lt; 0 or &gt; 23, a minute &lt; 0 or &gt; 59 or
     *         <em>chalakim</em> &lt; 0 or &gt; 17. For larger a larger number of <em>chalakim</em> such as 793 (<em>TaShTzaG</em>)
     *         break the <em>chalakim</em> into minutes (18 <em>chalakim</em> per minutes, so it would be 44 minutes and 1
     *         <em>chelek</em> in the case of 793 (<em>TaShTzaG</em>).
     */
    private static void validateJewishDate(int year, int month, int dayOfMonth, int hours, int minutes, int chalakim) {
        if (year < 1) {
            throw new IllegalArgumentException("A Jewish date earlier than 1 Tishrei of the year 1 can't be set. " + year + ", "
                    + month + ", " + dayOfMonth + " is invalid.");
        }
        if (month < NISSAN || month > getLastMonthOfJewishYear(year)) {
            throw new IllegalArgumentException("The Jewish month has to be between 1 and 12 (or 13 on a leap year). "
                    + month + " is invalid for the year " + year + ".");
        }
        int monthLength = getDaysInJewishMonth(year, month);
        if (dayOfMonth < 1 || dayOfMonth > monthLength) {
        	HebrewDateFormatter hdf = new HebrewDateFormatter();
        	String monthName = hdf.getTransliteratedMonthList()[month];
            throw new IllegalArgumentException(
                    "The Jewish day of month can't be < 1 or > " + monthLength +
                            " for the month index " + monthName + ", day  " + dayOfMonth + " is invalid.");
        }
        if (hours < 0 || hours > 23) {
            throw new IllegalArgumentException("Hours < 0 or > 23 can't be set. " + hours + " is invalid.");
        }

        if (minutes < 0 || minutes > 59) {
            throw new IllegalArgumentException("Minutes < 0 or > 59 can't be set. " + minutes + " is invalid.");
        }

        if (chalakim < 0 || chalakim > 17) {
            throw new IllegalArgumentException(
                    "Chalakim/parts < 0 or > 17 can't be set. "
                            + chalakim
                            + " is invalid. For larger numbers such as 793 (TaShTzaG) break the <em>chalakim</em> into minutes (18 chalakim per minutes, so it would be 44 minutes and 1 chelek in the case of 793 (TaShTzaG)");
        }
    }

    /**
     * Returns the number of days for a given Jewish year. ND+ER
     *
     * @param year the Jewish year
     * @return the number of days for a given Jewish year.
     * @see #isCheshvanLong()
     * @see #isKislevShort()
     */
    public static int getDaysInJewishYear(int year) {
        return getJewishCalendarElapsedDays(year + 1) - getJewishCalendarElapsedDays(year);
    }

    /**
     * Returns the number of days for the current year that the calendar is set to.
     *
     * @return the number of days for the Object's current Jewish year.
     * @see #isCheshvanLong()
     * @see #isKislevShort()
     * @see #isJewishLeapYear()
     */
    public int getDaysInJewishYear() {
        return getDaysInJewishYear(getJewishYear());
    }

    /**
     * Returns if Cheshvan is long in a given Jewish year. The method name isLong is done since in a Kesidran (ordered)
     * year Cheshvan is short. ND+ER
     *
     * @param year the year
     * @return true if Cheshvan is long in Jewish year.
     * @see #isCheshvanLong()
     * @see #getCheshvanKislevKviah()
     */
    private static boolean isCheshvanLong(int year) {
        return getDaysInJewishYear(year) % 10 == 5;
    }

    /**
     * Returns if Cheshvan is long (30 days VS 29 days) for the current year that the calendar is set to. The method
     * name isLong is done since in a Kesidran (ordered) year Cheshvan is short.
     *
     * @return true if Cheshvan is long for the current year that the calendar is set to
     * @see #isCheshvanLong()
     */
    public boolean isCheshvanLong() {
        return isCheshvanLong(getJewishYear());
    }

    /**
     * Returns if Kislev is short (29 days VS 30 days) in a given Jewish year. The method name isShort is done since in
     * a Kesidran (ordered) year Kislev is long. ND+ER
     *
     * @param year the Jewish year
     * @return true if Kislev is short for the given Jewish year.
     * @see #isKislevShort()
     * @see #getCheshvanKislevKviah()
     */
    private static boolean isKislevShort(int year) {
        return getDaysInJewishYear(year) % 10 == 3;
    }

    /**
     * Returns if the Kislev is short for the year that this class is set to. The method name isShort is done since in a
     * Kesidran (ordered) year Kislev is long.
     *
     * @return true if Kislev is short for the year that this class is set to
     */
    public boolean isKislevShort() {
        return isKislevShort(getJewishYear());
    }

    /**
     * Returns the Cheshvan and Kislev kviah (whether a Jewish year is short, regular or long). It will return
     * {@link #SHELAIMIM} if both cheshvan and kislev are 30 days, {@link #KESIDRAN} if Cheshvan is 29 days and Kislev
     * is 30 days and {@link #CHASERIM} if both are 29 days.
     *
     * @return {@link #SHELAIMIM} if both cheshvan and kislev are 30 days, {@link #KESIDRAN} if Cheshvan is 29 days and
     *        Kislev is 30 days and {@link #CHASERIM} if both are 29 days.
     * @see #isCheshvanLong()
     * @see #isKislevShort()
     */
    public int getCheshvanKislevKviah() {
        if (isCheshvanLong() && !isKislevShort()) {
            return SHELAIMIM;
        } else if (!isCheshvanLong() && isKislevShort()) {
            return CHASERIM;
        } else {
            return KESIDRAN;
        }
    }

    /**
     * Returns the number of days of a Jewish month for a given month and year.
     *
     * @param year the Jewish Year
     * @param month the Jewish month
     * @return the number of days for a given Jewish month
     */
    private static int getDaysInJewishMonth(int year, int month) {
        if ((month == IYAR) || (month == TAMMUZ) || (month == ELUL) || ((month == CHESHVAN) && !(isCheshvanLong(year)))
                || ((month == KISLEV) && isKislevShort(year)) || (month == TEVES)
                || ((month == ADAR) && !(isJewishLeapYear(year))) || (month == ADAR_II)) {
            return 29;
        } else {
            return 30;
        }
    }

    /**
     * Returns the number of days of the Jewish month that the calendar is currently set to.
     *
     * @return the number of days for the Jewish month that the calendar is currently set to.
     */
    public int getDaysInJewishMonth() {
        return getDaysInJewishMonth(getJewishYear(), getJewishMonth());
    }

    /**
     * Computes and sets the Jewish date fields based on the provided absolute (Gregorian) date. The date may be before
     * January 1, 0001, as the <em>molad</em> of Teves 3761 is, on December 12, 0000.
     * @param gregorianAbsDate the Gregorian absolute date.
     */
    private synchronized void setAbsDate(int gregorianAbsDate) {
        this.gregorianAbsDate = gregorianAbsDate;
        // An estimate of the year that is never too late, and at most one year too early
        int estimatedYear = ((int) ((long) gregorianAbsDate * DAYS_TO_YEARS >> 32) + YEAR_ESTIMATE_SHIFT) >> 8;
        int dayOfYear = getDayOfJewishYear(gregorianAbsDate, estimatedYear);
        int dayOfNextYear = getDayOfJewishYear(gregorianAbsDate, estimatedYear + 1);
        boolean nextYear = Integer.compareUnsigned(dayOfNextYear, 385) < 0; // the estimate was a year early
        int yearLength = dayOfYear - dayOfNextYear;
        if (nextYear) {
            dayOfYear = dayOfNextYear;
        }
        jewishYear = estimatedYear + (nextYear ? 1 : 0);
        // The month (counting from Tishrei = 0) and day from the day of the year, with a fixed-point step of 2218 per day
        // and an offset for the length of the year, before or after the 88th day (the end of Kislev or start of Teves)
        int p = (yearLength * (dayOfYear < 88 ? 239 : 187)) & 0xFF;
        int n = dayOfYear * 2218 + 62048 + p * 32;
        int monthOfYear = n >>> 16; // 1 for Tishrei
        jewishDay = (n & 0xFFFF) / 2218 + 1;
        // convert from the month of the year (Tishrei = 1) to the month numbering of this class (Nissan = 1)
        int lastMonth = getLastMonthOfJewishYear(jewishYear);
        jewishMonth = monthOfYear + 6 <= lastMonth ? monthOfYear + 6 : monthOfYear + 6 - lastMonth;

        // day of week, with floorMod so that a date before January 1, 0001 gets the right day
        dayOfWeek = Math.floorMod(gregorianAbsDate, 7) + 1;
    }

    /**
     * Returns the absolute date of Jewish date. ND+ER
     *
     * @param year the Jewish year. The year can't be negative
     * @param month the Jewish month starting with Nissan. Nissan expects a value of 1 etc. until Adar with a value of 12. For a
     *         leap year, 13 will be the expected value for Adar II. Use the constants {@link JewishDate#NISSAN} etc.
     * @param dayOfMonth the Jewish day of month. valid values are 1-30. If the day of month is set to 30 for a month that only
     *         has 29 days, the day will be set as 29.
     * @return the absolute date of the Jewish date.
     */
    private static int jewishDateToAbsDate(int year, int month, int dayOfMonth) {
        int yearStart = getJewishCalendarElapsedDays(year);
        int yearLength = getJewishCalendarElapsedDays(year + 1) - yearStart;
        boolean leapYear = isJewishLeapYear(year);
        int monthOfYear = getJewishMonthOfYear(year, month); // 1 for Tishrei
        // days in the months before this one, if Cheshvan and Kislev are 29 and 30 days (a regular year)
        int priorMonthDays = (monthOfYear * 945 - 926 + (leapYear ? 8 : 0)) / 32;
        // -1, 0 or +1 for a short, regular or long year, which changes Cheshvan or Kislev
        int kviah = yearLength - (leapYear ? 384 : 354);
        int day = 5 - monthOfYear * 2 < kviah ? dayOfMonth + kviah : dayOfMonth;
        // add elapsed days this year + Days in prior years + Days elapsed before absolute year 1
        return JEWISH_EPOCH + yearStart + priorMonthDays + day;
    }

    /**
     * Returns the <em>molad</em> for a given year and month. Returns a JewishDate {@link Object} set to the date of the <em>molad</em>
     * with the {@link #getMoladHours() hours}, {@link #getMoladMinutes() minutes} and {@link #getMoladChalakim()
     * chalakim} set. In the current implementation, it sets the <em>molad</em> time based on a midnight date rollover. This
     * means that Rosh Chodesh Adar II, 5771 with a <em>molad</em> of 7 <em>chalakim</em> past midnight on Shabbos 29 Adar I / March 5,
     * 2011 12:00 AM and 7 chalakim, will have the following values: hours: 0, minutes: 0, Chalakim: 7.
     *
     * @return a JewishDate {@link Object} set to the date of the <em>molad</em> with the {@link #getMoladHours() hours},
     *         {@link #getMoladMinutes() minutes} and {@link #getMoladChalakim() <em>chalakim</em>} set.
     */
    public JewishDate getMolad() {
        JewishDate moladDate = new JewishDate(getChalakimSinceMoladTohu());
        if (moladDate.getMoladHours() >= 6) {
            moladDate.plusDays(1);
        }
        moladDate.setMoladHours((moladDate.getMoladHours() + 18) % 24);
        return moladDate;
    }

    /**
     * Returns the number of days from the Jewish epoch from the number of <em>chalakim</em> from the epoch passed in.
     *
     * @param chalakim the number of <em>chalakim</em> since the beginning of Sunday prior to BaHaRaD
     * @return the number of days from the Jewish epoch
     */
    private static int moladToAbsDate(long chalakim) {
        return (int) (chalakim / CHALAKIM_PER_DAY) + JEWISH_EPOCH;
    }

    /**
     * Constructor that creates a JewishDate based on a <em>molad</em> passed in. The <em>molad</em> would be the number of
     * <em>chalakim</em> / parts starting at the beginning of Sunday prior to the <em>Molad Tohu BeHaRaD</em> (<em>Be</em> =
     * Monday, <em>Ha</em> = 5 hours and <em>RaD</em> = 204 <em>chalakim</em> / parts) - prior to the start of the Jewish
     * calendar. <em>BeHaRaD</em> is 23:11:20 on Sunday night(5 hours 204/1080 <em>chalakim</em> after sunset on Sunday evening).
     *
     * @param molad the number of <em>chalakim</em> since the beginning of Sunday prior to BaHaRaD
     */
    public JewishDate(long molad) {
        setAbsDate(moladToAbsDate(molad));
        int conjunctionDay = (int) (molad / CHALAKIM_PER_DAY);
        int chalakim = (int) (molad - conjunctionDay * CHALAKIM_PER_DAY);
        setMoladHours(chalakim / CHALAKIM_PER_HOUR);
        chalakim = chalakim - (getMoladHours() * CHALAKIM_PER_HOUR);
        setMoladMinutes(chalakim / CHALAKIM_PER_MINUTE);
        setMoladChalakim(chalakim - moladMinutes * CHALAKIM_PER_MINUTE);
    }

    /**
     * returns the number of days from Rosh Hashana of the date passed in, to the full date passed in.
     *
     * @param year the Jewish year
     * @param month the Jewish month
     * @param dayOfMonth the day in the Jewish month
     * @return the number of days
     */
    private static int getDaysSinceStartOfJewishYear(int year, int month, int dayOfMonth) {
        int elapsedDays = dayOfMonth;
        // Before Tishrei (from Nissan to Tishrei), add days in prior months
        if (month < TISHREI) {
            // this year before and after Nissan.
            for (int m = TISHREI; m <= getLastMonthOfJewishYear(year); m++) {
                elapsedDays += getDaysInJewishMonth(year, m);
            }
            for (int m = NISSAN; m < month; m++) {
                elapsedDays += getDaysInJewishMonth(year, m);
            }
        } else { // Add days in prior months this year
            for (int m = TISHREI; m < month; m++) {
                elapsedDays += getDaysInJewishMonth(year, m);
            }
        }
        return elapsedDays;
    }

    /**
     * returns the number of days from Rosh Hashana of the date passed in, to the full date passed in.
     *
     * @return the number of days
     */
    public int getDaysSinceStartOfJewishYear() {
        return getDaysSinceStartOfJewishYear(getJewishYear(), getJewishMonth(), getJewishDayOfMonth());
    }

    /**
     * Creates a Jewish date based on a Jewish year, month and day of month.
     *
     * @param jewishYear the Jewish year
     * @param jewishMonth the Jewish month. The method expects a 1 for Nissan ... 12 for Adar and 13 for Adar II. Use the constants
     *         {@link #NISSAN} ... {@link #ADAR} (or {@link #ADAR_II} for a leap year Adar II) to avoid any confusion.
     * @param jewishDayOfMonth the Jewish day of month. If 30 is passed in for a month with only 29 days (for example {@link #IYAR},
     *         or {@link #KISLEV} in a year that {@link #isKislevShort()}), the 29th (last valid date of the month) will be set.
     * @throws IllegalArgumentException if the day of month is &lt; 1 or &gt; 30, or a year of &lt; 0 is passed in.
     */
    public JewishDate(int jewishYear, int jewishMonth, int jewishDayOfMonth) {
        setJewishDate(jewishYear, jewishMonth, jewishDayOfMonth);
    }

    /**
     * Default constructor will set a default date to the current system date.
     */
    public JewishDate() {
        resetDate();
    }

    /**
     * A constructor that initializes the date to the {@link ZonedDateTime} parameter.
     *
     * @param zonedDateTime the <code>ZonedDateTime</code> to set the calendar to
     */
    public JewishDate(ZonedDateTime zonedDateTime) {
        setGregorianDate(zonedDateTime);
    }

    /**
     * A constructor that initializes the date to the {@link LocalDate} parameter.
     *
     * @param localDate the <code>LocalDate</code> to set the calendar to
     */
    public JewishDate(LocalDate localDate) {
        setGregorianDate(localDate);
    }

    /**
     * Sets the date based on a {@link ZonedDateTime} object. Modifies the Jewish date as well.
     *
     * @param zonedDateTime the {@link ZonedDateTime} to set the calendar to
     */
    public void setGregorianDate(ZonedDateTime zonedDateTime) {
        setGregorianDate(zonedDateTime.toLocalDate());
    }

    /**
     * Sets the date based on a {@link LocalDate} object. Modifies the Jewish date as well.
     *
     * @param localDate the <code>LocalDate</code> to set the calendar to
     * @throws IllegalArgumentException if the date is before 1 Tishrei of the Jewish year 1 (September 7, 3761 BCE, year -3760
     *         of a {@link LocalDate}, in the proleptic Gregorian calendar)
     */
    public void setGregorianDate(LocalDate localDate) {
        int absDate = gregorianDateToAbsDate(localDate);
        validateAbsDate(absDate);
        setAbsDate(absDate); // convert to Jewish date
    }

    /**
     * Sets the Jewish Date and updates the Gregorian date accordingly.
     *
     * @param year the Jewish year. The year can't be negative
     * @param month the Jewish month starting with Nissan. A value of 1 is expected for Nissan ... 12 for Adar and 13 for Adar II.
     *         Use the constants {@link #NISSAN} ... {@link #ADAR} (or {@link #ADAR_II} for a leap year Adar II) to avoid any
     *         confusion.
     * @param dayOfMonth the Jewish day of month. valid values are 1-30. If the day of month is set to 30 for a month that only
     *         has 29 days, the day will be set as 29.
     * @throws IllegalArgumentException if a Jewish date earlier than 1 Tishrei of the year 1, a month &lt; 1 or &gt; 12
     *         (or 13 on a leap year) or the day of month is &lt; 1 or &gt; 30 is passed in
     */
    public void setJewishDate(int year, int month, int dayOfMonth) {
        setJewishDate(year, month, dayOfMonth, getMoladHours(), getMoladMinutes(), getMoladChalakim());
    }

    /**
     * Sets the Jewish Date and updates the Gregorian date accordingly.
     *
     * @param year the Jewish year. The year can't be negative
     * @param month the Jewish month starting with Nissan. A value of 1 is expected for Nissan ... 12 for Adar and 13 for Adar II.
     *         Use the constants {@link #NISSAN} ... {@link #ADAR} (or {@link #ADAR_II} for a leap year Adar II) to avoid any
     *         confusion.
     * @param dayOfMonth the Jewish day of month. valid values are 1-30. If the day of month is set to 30 for a month that only
     *         has 29 days, the day will be set as 29.
     * @param hours the hour of the day. Used for <em>molad</em> calculations
     * @param minutes the minutes. Used for <em>molad</em> calculations
     * @param chalakim the <em>chalakim</em> / parts. Used for <em>molad</em> calculations. The <em>chalakim</em> should not exceed
     *         17. Minutes should be used for larger numbers.
     *
     * @throws IllegalArgumentException if a Jewish date earlier than 1 Tishrei of the year 1, a month &lt; 1 or &gt; 12 (or
     *         13 on a leap year), the day of month is &lt; 1 or &gt; 30, an hour &lt; 0 or &gt; 23, a minute &lt; 0 &gt; 59 or
     *         <em>chalakim</em> &lt; 0 &gt; 17. For larger a larger number of <em>chalakim</em> such as 793 (<em>TaShTzaG</em>)
     *         break the <em>chalakim</em> into minutes (18 <em>chalakim</em> per minutes, so it would be 44 minutes and 1
     *         <em>chelek</em> in the case of 793 (<em>TaShTzaG</em>).
     */
    public synchronized void setJewishDate(int year, int month, int dayOfMonth, int hours, int minutes, int chalakim) {

        validateJewishDate(year, month, dayOfMonth, hours, minutes, chalakim);

        jewishYear = year;
        jewishMonth = month;
        jewishDay = dayOfMonth;
        moladHours = hours;
        moladMinutes = minutes;
        moladChalakim = chalakim;

        gregorianAbsDate = jewishDateToAbsDate(jewishYear, jewishMonth, jewishDay); // reset Gregorian date

        // reset day of week, with floorMod so that a date before January 1, 0001 gets the right day
        dayOfWeek = Math.floorMod(gregorianAbsDate, 7) + 1;
    }

    /**
     * Setter for the Jewish day of the month that will be <a href="https://en.wikipedia.org/wiki/Clamp_(function)"
     * >clamped</a> to the lesser of the number passed in or the max number of days in the month.
     * @param dayOfMonth the day of the month to set the date to.
     */
    public void setJewishDayOfMonth(int dayOfMonth){
        setJewishDate(getJewishYear(), getJewishMonth(), dayOfMonth);
    }

    /**
     * Setter for the Jewish month that is passed in. If the day of month is currently the 30th and the month is being set to
     * a month that only has 29 days, the day of month will be <a href="https://en.wikipedia.org/wiki/Clamp_(function)"
     * >clamped</a> to the 29th of the month.
     * @param month the month to be set
     */
    public void setJewishMonth(int month){
        int year = getJewishYear();
        int day = Math.min(getDaysInJewishMonth(year, month), getJewishDayOfMonth());
        setJewishDate(year, month, day);
    }

    /**
     * Setter for the Jewish year of the passed in that will <a href="https://en.wikipedia.org/wiki/Clamp_(function)"
     * >clamp</a> the day to the month to the lesser of the current day and the max number of days in the month (if set
     * to the 30th).
     *
     * Note that if you are using this for a yahrzeit (or any other reason)on the 30th of the month that will not always have
     * 30 days, such as {@link #CHESHVAN} or {@link #KISLEV} or {@link #ADAR ADAR I} on a leap year and the next year is a
     * non-leap year, you must clone your date or once it is set to the 29th, the next time you forward it to a year that has
     * 30 days, the calendar will incorrectly be forwarded a year from the 29th to the 29th and not the 30th that you may expect.
     * @param year the year to set.
     */
    public void setJewishYear(int year){
        int month = Math.min(getJewishMonth(), getLastMonthOfJewishYear(year));
        int day = Math.min(getJewishDayOfMonth(), getDaysInJewishMonth(year, month));
        setJewishDate(year, month, day);
    }


    /**
     * Returns this object's date as a {@link LocalDate} object.
     *
     * @return The {@link LocalDate}
     */
    public LocalDate getLocalDate() {
        return absDateToDate(getAbsDate());
    }

    /**
     * Resets this date to the current system date.
     */
    public void resetDate() {
        LocalDate localDate = LocalDate.now();
        setGregorianDate(localDate);
    }

    /**
     * Subtracts the number of days passed in from the currently set date.
     * @param days the number of days to subtract.
     * @throws IllegalArgumentException if days &lt; 1, or if the date would be before 1 Tishrei of the Jewish year 1
     * @see plusDays(int)
     */
    public void minusDays(int days){
        if (days < 1) {
            throw new IllegalArgumentException("The number of days to subtract must be greater than zero.");
        }
        int absDate = getAbsDate() - days;
        validateAbsDate(absDate);
        setAbsDate(absDate);
    }

    /**
     * Add the number of days passed in to the currently set date.
     * @param days the number of days to add.
     * @see minusDays(int)
     */
    public void plusDays(int days){
        if (days < 1) {
            throw new IllegalArgumentException("The number of days to add must be greater than zero. Use minusDays(int) to subtract days.");
        }
        setAbsDate(getAbsDate() + days);
    }

    /**
     * Add the number of months passed in to the currently set date. If the day of the month prior to addition is the 30th, and
     * the target month only has 29 days, the date will be clamped to the 29th.
     * @param months the number of months to add.
     * @see minusMonths(int)
     */
    public void plusMonths(int months){
        if (months < 1) {
            throw new IllegalArgumentException("The number of months to add must be greater than zero. Use minusMonths(int) to subtract months.");
        }
        int year = getJewishYear();
        int month = getJewishMonth();
        for (int i = 0; i < months; i++) {
            if (month == ELUL) {
                month = TISHREI;
                year++;
            } else if ((! isJewishLeapYear(year) && month == ADAR)
                    || (isJewishLeapYear(year) && month == ADAR_II)){
                month = NISSAN;
            } else {
                month++;
            }
        }
        int day = Math.min(getJewishDayOfMonth(), getDaysInJewishMonth(year, month));
        setJewishDate(year, month, day);
    }

    /**
     * Subtracts the number of months passed in to the currently set date. If the day of the month prior to subtraction
     * is the 30th, and the target month only has 29 days, the date will be clamped to the 29th.
     * @param months the number of months to subtract.
     * @see plusMonths(int)
     */
	public void minusMonths(int months){
    	if (months < 1) {
    		throw new IllegalArgumentException("The number of months to subtract must be greater than zero.");
    	}
    	int year = getJewishYear();
    	int month = getJewishMonth();
    	for (int i = 0; i < months; i++) {
    		if (month == TISHREI) {
    			month = ELUL;
    			year--;
    		} else if (month == NISSAN) {
    			month = getLastMonthOfJewishYear(year);
    		} else if (!isJewishLeapYear(year) && month == ADAR){
    			month = SHEVAT;
    		} else {
    			month--;
    		}
    	}
    	int day = Math.min(getJewishDayOfMonth(), getDaysInJewishMonth(year, month));
    	setJewishDate(year, month, day);
    }

    /**
     * Add the number of years passed in to the currently set date. If the current month is Adar on a non-leap year,
     * and the year after the addition will be a leap year, passing <code>true</code> to the useAdarAlephForLeapYear
     * parameter will set the month to Adar I, and passing <code>false</code> will forward it to Adar II. The
     * useAdarAlephForLeapYear will be ignored if the month is not Adar. If the current year is a leap year and it is
     * currently Adar I or Adar II and the year it is being increased to is also a leap year, the same Adar will be used.
     * If it is being increased to a non-leap year, the month will be set to Adar. It is important to keep in mind when
     * calculating <em>yahrzits</em> that are on the 30th and the target year only has 29 days, that the date will be set
     * to the 29th, something that may nt be desirable.
     * @param years the number of years to add
     * @param useAdarAlephForLeapYear if set to true and the current month is Adar on a non-leap year and it is being moved
     *         forward to a leap year, it will be set to Adar I, and if set to false it will set to Adar II. This will be ignored if
     *         the month is not set to Adar.
     * @see minusYears(int, boolean)
     */
    public void plusYears(int years, boolean useAdarAlephForLeapYear){
        if (years < 1) {
            throw new IllegalArgumentException("The number of years to add has to be greater than zero. Use minusYears(int, boolean) to subtract years.");
        }
        int targetYear = getJewishYear() + years;
        // If we are in the month of Adar in a non-leap year and we are skipping
        // to a year that is a leap year, we will use useAdarAlephInYear do
        // decide which month to skip to.
        int month;
        if (getJewishMonth() == JewishDate.ADAR && !isJewishLeapYear(getJewishYear()) && isJewishLeapYear(targetYear)){
            if (useAdarAlephForLeapYear){
                month = JewishDate.ADAR;
            }else{
                month = JewishDate.ADAR_II;
            }
        } else{
            // If we are in JewishDate.ADAR_II, this will clamp the month to 12 (JewishDate.ADAR)
            month = Math.min(getJewishMonth(), getLastMonthOfJewishYear(targetYear));
        }
        // Clamp to final day of the month
        int day = Math.min(getJewishDayOfMonth(), getDaysInJewishMonth(targetYear, month));
        setJewishDate(targetYear, month, day);
    }

    /**
     * Subtract the number of years passed in to the currently set date. If the current month is Adar on a non-leap year,
     * and the year after the subtraction will be a leap year, passing <code>true</code> to the useAdarAlephForLeapYear
     * parameter will set the month to Adar I, and passing <code>false</code> will set it to Adar II. The
     * useAdarAlephForLeapYear will be ignored if the current month is not Adar on a non-leap year. If the current year
     * is a leap year and it is currently Adar I or Adar II and the year it is being decreased to is also a leap year,
     * the same Adar will be used. If it is being decreased to a non-leap year, the month will be set to Adar.
     * @param years the number of years to subtract
     * @param useAdarAlephForLeapYear if set to true and the current month is Adar on a non-leap year and it is being
     *         subtracted to a leap year, it will be set to Adar I, and if set to false it will set to Adar II. This will
     *         be ignored if the month is not set to Adar.
     * @see plusYears(int, boolean)
     */
    public void minusYears(int years, boolean useAdarAlephForLeapYear){
        if (years < 1) {
            throw new IllegalArgumentException("The number of years to subtract has to be greater than zero.");
        }
        int targetYear = getJewishYear() - years;
        // If we are in the month of Adar in a non-leap year and we are skipping
        // to a year that is a leap year, we will use useAdarAlephInYear do
        // decide which month to skip to.
        int month;
        if (getJewishMonth() == JewishDate.ADAR && !isJewishLeapYear(getJewishYear()) && isJewishLeapYear(targetYear)){
            if (useAdarAlephForLeapYear){
                month = JewishDate.ADAR;
            }else{
                month = JewishDate.ADAR_II;
            }
        } else{
            // If we are in JewishDate.ADAR_II, this will clamp the month to 12 (JewishDate.ADAR)
            month = Math.min(getJewishMonth(), getLastMonthOfJewishYear(targetYear));
        }
        // Clamp to final day of the month
        int day = Math.min(getJewishDayOfMonth(), getDaysInJewishMonth(targetYear, month));
        setJewishDate(targetYear, month, day);
    }

    /**
     * Returns a string containing the Jewish date in the form, "day Month, year" e.g. "21 Shevat, 5729". For more
     * complex formatting, use the formatter classes.
     *
     * @return the Jewish date in the form "day Month, year" e.g. "21 Shevat, 5729"
     * @see HebrewDateFormatter#format(JewishDate)
     */
    @Override
    public String toString() {
        return new HebrewDateFormatter().format(this);
    }

    /**
     * Indicates whether some other object is "equal to" this one.
     * @see Object#equals(Object)
     */
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        JewishDate jewishDate = (JewishDate) object;
        return gregorianAbsDate == jewishDate.getAbsDate();
    }

    /**
     * Compares two dates as per the compareTo() method in the Comparable interface. Returns a value less than 0 if this
     * date is "less than" (before) the date, greater than 0 if this date is "greater than" (after) the date, or 0 if
     * they are equal.
     */
    public int compareTo(JewishDate jewishDate) {
        return Integer.compare(gregorianAbsDate, jewishDate.getAbsDate());
    }

    /**
     * Returns the Jewish month 1-12 (or 13 years in a leap year). The month count starts with 1 for Nissan and goes to
     * 13 for Adar II
     *
     * @return the Jewish month from 1 to 12 (or 13 years in a leap year). The month count starts with 1 for Nissan and
     *         goes to 13 for Adar II
     */
    public int getJewishMonth() {
        return jewishMonth;
    }

    /**
     * Returns the Jewish day of month.
     *
     * @return the Jewish day of the month
     */
    public int getJewishDayOfMonth() {
        return jewishDay;
    }

    /**
     * Returns the Jewish year.
     *
     * @return the Jewish year
     */
    public int getJewishYear() {
        return jewishYear;
    }

    /**
     * Returns the day of the week as a number between 1-7.
     *
     * @return the day of the week as a number between 1-7.
     */
    public int getDayOfWeek() {
        return dayOfWeek;
    }

    /**
     * A method that creates a <a href="http://en.wikipedia.org/wiki/Object_copy#Deep_copy">deep copy</a> of the object.
     *
     * @see Object#clone()
     */
    @Override
    public Object clone() {
        JewishDate clone = null;
        try {
            clone = (JewishDate) super.clone();
        } catch (CloneNotSupportedException cnse) {
            // Required by the compiler. Should never be reached since we implement clone()
        }
        if (clone != null) {
            clone.setAbsDate(getAbsDate());
            clone.setMoladHours(getMoladHours());
            clone.setMoladMinutes(getMoladMinutes());
            clone.setMoladChalakim(getMoladChalakim());
        }
        return clone;
    }

    /**
     * Overrides {@link Object#hashCode()}.
     * @see Object#hashCode()
     */
    @Override
    public int hashCode() {
        return Integer.hashCode(gregorianAbsDate);
    }
}
