package com.kosherjava.zmanim.hebrewcalendar;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import java.time.LocalDate;
import java.util.Calendar;

import org.junit.Test;

/**
 * Checks dates from 1 Tishrei of the Jewish year 1 to January 1, 0001, which were not supported before (see issue #180).
 */
public class DatesBeforeYear1Test {

	/** 1 Tishrei of the year 1: Monday, September 7, 3761 BCE. */
	private static final LocalDate FIRST_DATE = LocalDate.of(-3760, 9, 7);

	private static void assertJewishDate(int year, int month, int day, int dayOfWeek, JewishDate date) {
		assertEquals(year, date.getJewishYear());
		assertEquals(month, date.getJewishMonth());
		assertEquals(day, date.getJewishDayOfMonth());
		assertEquals(dayOfWeek, date.getDayOfWeek());
	}

	@Test
	public void everyDayFollowsTheDayBeforeAndConvertsBothWays() {
		LocalDate localDate = FIRST_DATE;
		int year = 1, month = JewishDate.TISHREI, day = 1, dayOfWeek = Calendar.MONDAY;
		LocalDate end = LocalDate.of(2, 1, 1);
		while (localDate.isBefore(end)) {
			JewishDate fromGregorian = new JewishDate(localDate);
			assertJewishDate(year, month, day, dayOfWeek, fromGregorian);
			assertEquals(localDate, fromGregorian.getLocalDate());
			JewishDate fromJewish = new JewishDate(year, month, day);
			assertJewishDate(year, month, day, dayOfWeek, fromJewish);
			assertEquals(localDate, fromJewish.getLocalDate());

			localDate = localDate.plusDays(1);
			dayOfWeek = dayOfWeek % 7 + 1;
			day++;
			if (day > fromGregorian.getDaysInJewishMonth()) {
				day = 1;
				if (month == JewishDate.ELUL) {
					month = JewishDate.TISHREI;
					year++;
				} else if (month == (fromGregorian.isJewishLeapYear() ? JewishDate.ADAR_II : JewishDate.ADAR)) {
					month = JewishDate.NISSAN;
				} else {
					month++;
				}
			}
		}
	}

	@Test
	public void navigationCrossesYear1() {
		JewishDate date = new JewishDate(LocalDate.of(1, 1, 1));
		date.minusDays(1);
		assertJewishDate(3761, JewishDate.TEVES, 17, Calendar.SUNDAY, date);
		assertEquals(LocalDate.of(0, 12, 31), date.getLocalDate());
		date.minusMonths(1);
		assertEquals(JewishDate.KISLEV, date.getJewishMonth());
		date.minusYears(500, false);
		assertEquals(3261, date.getJewishYear());
		date.plusYears(500, false);
		date.plusMonths(1);
		date.plusDays(1);
		assertEquals(LocalDate.of(1, 1, 1), date.getLocalDate());
	}

	@Test
	public void holidaysBeforeYear1() {
		JewishCalendar pesach = new JewishCalendar(3261, JewishDate.NISSAN, 15);
		assertEquals(JewishCalendar.PESACH, pesach.getYomTovIndex());
		assertEquals(3261, new JewishCalendar(pesach.getLocalDate()).getJewishYear());
		assertEquals(-499, pesach.getLocalDate().getYear()); // 500 BCE
	}

	@Test
	public void datesBeforeTheJewishYear1AreRejected() {
		new JewishDate(FIRST_DATE);
		assertThrows(IllegalArgumentException.class, () -> new JewishDate(FIRST_DATE.minusDays(1)));
		assertThrows(IllegalArgumentException.class, () -> new JewishDate(0, JewishDate.ELUL, 29));
		assertThrows(IllegalArgumentException.class, () -> new JewishDate(-1, JewishDate.NISSAN, 1));
		JewishDate date = new JewishDate(1, JewishDate.TISHREI, 1);
		assertThrows(IllegalArgumentException.class, () -> date.minusDays(1));
		assertThrows(IllegalArgumentException.class, () -> date.minusMonths(1));
		assertThrows(IllegalArgumentException.class, () -> date.minusYears(1, false));
		assertJewishDate(1, JewishDate.TISHREI, 1, Calendar.MONDAY, date);
	}
}
