/*
 * Zmanim Java API
 * Copyright © 2011 - 2026 Eliyahu Hershfeld
 * Copyright © September 2002 Avrom Finkelstein
 * Copyright © 2019 - 2022 Y Paritcher
 * Copyright © 2026 Moshe Dicker
 *
 * This library is free software; you can redistribute it and/or modify it under the terms of the GNU Lesser General
 * Public License as published by the Free Software Foundation; version 2.1 of the License.
 *
 * This library is distributed in the hope that it will be useful,but WITHOUT ANY WARRANTY; without even the implied
 * warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU Lesser General Public License for more
 * details.
 * You should have received a copy of the GNU Lesser General Public License along with this library; if not, write to
 * the Free Software Foundation, Inc., 51 Franklin Street, Fifth Floor, Boston, MA  02110-1301  USA,
 * or connect to: http://www.gnu.org/licenses/old-licenses/lgpl-2.1.html
 */
package com.kosherjava.zmanim.hebrewcalendar;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Calendar; // We still use the old Calendar.WEEKDAY constants

/**
 * The JewishCalendar extends the JewishDate class and adds calendar methods.
 * 
 * This open source Java code was originally ported by <a href="https://www.linkedin.com/in/avromf/">Avrom Finkelstein</a>
 * from his C++ code. It was refactored to fit the KosherJava Zmanim API with simplification of the code, enhancements
 * and some bug fixing. The class allows setting whether the holiday and <em>parshah</em> scheme follows the Israel scheme
 * or outside Israel scheme. The default is the outside Israel scheme.
 * The parshah code was ported by Y. Paritcher from his <a href="https://github.com/yparitcher/libzmanim">libzmanim</a> code.
 * 
 * @todo Some do not belong in this class, but here is a partial list of what should still be implemented in some form:
 * <ol>
 * <li>Mishna yomis etc</li>
 * </ol>
 * 
 * @see java.util.Date
 * @see java.util.Calendar
 * @author © Y. Paritcher 2019 - 2022
 * @author © Avrom Finkelstein 2002
 * @author © Moshe Dicker 2026
 * @author © Eliyahu Hershfeld 2011 - 2026
 */
public class JewishCalendar extends JewishDate {
	/** The 14th day of Nissan, the day before Pesach (Passover).*/
	public static final int EREV_PESACH = 0;
	/** The holiday of Pesach (Passover) on the 15th (and 16th out of Israel) day of Nissan.*/
	public static final int PESACH = 1;
	/** Chol Hamoed (interim days) of Pesach (Passover)*/
	public static final int CHOL_HAMOED_PESACH = 2;
	/** Pesach Sheni, the 14th day of Iyar, a minor holiday.*/
	public static final int PESACH_SHENI = 3;
	/** Erev Shavuos (the day before Shavuos), the 5th of Sivan*/
	public static final int EREV_SHAVUOS = 4;
	/** Shavuos (Pentecost), the 6th of Sivan*/
	public static final int SHAVUOS = 5;
	/** The fast of the 17th day of Tammuz*/
	public static final int SEVENTEEN_OF_TAMMUZ = 6;
	/** The fast of the 9th of Av*/
	public static final int TISHA_BEAV = 7;
	/** The 15th day of Av, a minor holiday*/
	public static final int TU_BEAV = 8;
	/** Erev Rosh Hashana (the day before Rosh Hashana), the 29th of Elul*/
	public static final int EREV_ROSH_HASHANA = 9;
	/** Rosh Hashana, the first and second days of Tishrei.*/
	public static final int ROSH_HASHANA = 10;
	/** The fast of Gedalyah, the 3rd of Tishrei.*/
	public static final int FAST_OF_GEDALYAH = 11;
	/** The 9th day of Tishrei, the day before of Yom Kippur.*/
	public static final int EREV_YOM_KIPPUR = 12;
	/** The holiday of Yom Kippur, the 10th day of Tishrei*/
	public static final int YOM_KIPPUR = 13;
	/** The 14th day of Tishrei, the day before of Succos/Sukkos (Tabernacles).*/
	public static final int EREV_SUCCOS = 14;
	/** The holiday of Succos/Sukkos (Tabernacles), the 15th (and 16th out of Israel) day of Tishrei */
	public static final int SUCCOS = 15;
	/** Chol Hamoed (interim days) of Succos/Sukkos (Tabernacles)*/
	public static final int CHOL_HAMOED_SUCCOS = 16;
	/** Hoshana Rabba, the 7th day of Succos/Sukkos that occurs on the 21st of Tishrei. */
	public static final int HOSHANA_RABBA = 17;
	/** Shmini Atzeres, the 8th day of Succos/Sukkos is an independent holiday that occurs on the 22nd of Tishrei. */
	public static final int SHEMINI_ATZERES = 18;
	/** Simchas Torah, the 9th day of Succos/Sukkos, or the second day of Shmini Atzeres that is celebrated
	 * {@link #getInIsrael() out of Israel} on the 23rd of Tishrei.
	 */
	public static final int SIMCHAS_TORAH = 19;
	// public static final int EREV_CHANUKAH = 20;// probably remove this
	/** The holiday of Chanukah. 8 days starting on the 25th day Kislev.*/
	public static final int CHANUKAH = 21;
	/** The fast of the 10th day of Teves.*/
	public static final int TENTH_OF_TEVES = 22;
	/** Tu Bishvat on the 15th day of Shevat, a minor holiday.*/
	public static final int TU_BESHVAT = 23;
	/** The fast of Esther, usually on the 13th day of Adar (or Adar II on leap years). It is earlier on some years.*/
	public static final int FAST_OF_ESTHER = 24;
	/** The holiday of Purim on the 14th day of Adar (or Adar II on leap years).*/
	public static final int PURIM = 25;
	/** The holiday of Shushan Purim on the 15th day of Adar (or Adar II on leap years).*/
	public static final int SHUSHAN_PURIM = 26;
	/** The holiday of Purim Katan on the 14th day of Adar I on a leap year when Purim is on Adar II, a minor holiday.*/
	public static final int PURIM_KATAN = 27;
	/**
	 * Rosh Chodesh, the new moon on the first day of the Jewish month, and the 30th day of the previous month in the
	 * case of a month with 30 days.
	 */
	public static final int ROSH_CHODESH = 28;
	/** Yom HaShoah, Holocaust Remembrance Day, usually held on the 27th of Nissan. If it falls on a Friday, it is moved
	 * to the 26th, and if it falls on a Sunday it is moved to the 28th. A {@link #isUseModernHolidays() modern holiday}.
	 */
	public static final int YOM_HASHOAH = 29;
	/**
	 * Yom HaZikaron, Israeli Memorial Day, held a day before Yom Ha'atzmaut.  A {@link #isUseModernHolidays() modern holiday}.
	 */
	public static final int YOM_HAZIKARON = 30;
	
	/** Yom Ha'atzmaut, Israel Independence Day, the 5th of Iyar, but if it occurs on a Friday or Saturday, the holiday is
	 * moved back to Thursday, the 3rd of 4th of Iyar, and if it falls on a Monday, it is moved forward to Tuesday the
	 * 6th of Iyar.  A {@link #isUseModernHolidays() modern holiday}.*/
	public static final int YOM_HAATZMAUT = 31;
	/**
	 * Yom Yerushalayim or Jerusalem Day, on 28 Iyar. A {@link #isUseModernHolidays() modern holiday}.
	 */
	public static final int YOM_YERUSHALAYIM = 32;
	
	/** The 33rd day of the Omer, the 18th of Iyar, a minor holiday.*/
	public static final int LAG_BAOMER = 33;
	
	/** The holiday of Purim Katan on the 15th day of Adar I on a leap year when Purim is on Adar II, a minor holiday.*/
	public static final int SHUSHAN_PURIM_KATAN = 34;
	
	/** The day following the last day of Pesach, Shavuos and Sukkos.*/
	public static final int ISRU_CHAG = 35;
	
	/**
	 * The day before <em>Rosh Chodesh</em> (moved to Thursday if <em>Rosh Chodesh</em> is on a Friday or <em>Shabbos</em>) in most months.
	 * This constant is not actively in use.
	 * @see #isYomKippurKatan()
	 */
	public static final int YOM_KIPPUR_KATAN = 36;
	
	/**
	 * The Monday, Thursday and Monday after the first <em>Shabbos</em> after <em>Rosh Chodesh Cheshvan</em> and <em>Iyar</em>) are BeHab
	 * days. This constant is not actively in use.
	 * @see #isBeHaB()
	 */
	public static final int BEHAB = 37;

	/**
	 * <em>Purim Meshulash</em>, the Sunday 16th of Adar (or Adar II on leap years) after {@link #SHUSHAN_PURIM} falls on
	 * <em>Shabbos</em>. In walled cities such as Yerushalayim, Purim is then spread over three days: the <em>Megillah</em>
	 * is read and <em>matanos la'evyonim</em> are given on Friday, <em>Al Hanissim</em> is said on <em>Shabbos</em>, and
	 * the <em>seudah</em> and <em>mishloach manos</em> are on Sunday. This is returned by {@link #getYomTovIndex()}
	 * whether or not the location is a {@link #getIsMukafChoma() mukaf choma}.
	 * @see #isPurimMeshulash()
	 */
	public static final int PURIM_MESHULASH = 38;

	/**
	 * Is the calendar set to Israel, where some holidays have different rules.
	 * @see #getInIsrael()
	 * @see #setInIsrael(boolean)
	 */
	private boolean inIsrael = false;
	
	/**
	 * Is the calendar set to have Purim <em>demukafim</em>, where Purim is celebrated on Shushan Purim.
	 * @see #getIsMukafChoma()
	 * @see #setIsMukafChoma(boolean)
	 */
	private boolean isMukafChoma = false;

	/**
	 * Is the calendar set to have a safek (doubtful) Purim <em>demukafim</em>, where Purim is celebrated (mainly) on the 14th and the 15th of Adar.
	 * @see #getIsSafekMukafChoma()
	 * @see #setIsSafekMukafChoma(boolean)
	 */
	private boolean isSafekMukafChoma = false;

	/**
	 * Is the calendar set to use modern Israeli holidays such as Yom Haatzmaut.
	 * @see #isUseModernHolidays()
	 * @see #setUseModernHolidays(boolean)
	 */
	private boolean useModernHolidays = false;

	/**
	 * List of <em>parshiyos</em> or special <em>Shabasos</em>. {@link #NONE} indicates a week without a <em>parshah</em>, while the enum for
	 * the <em>parshah</em> of {@link #VZOS_HABERACHA} exists for consistency, but is not currently used. The special <em>Shabasos</em> of
	 * Shekalim, Zachor, Para, Hachodesh, as well as Shabbos Shuva, Shira, Hagadol, Chazon and Nachamu are also represented in this collection
	 * of <em>parshiyos</em>.
	 * @see #getSpecialShabbos()
	 * @see #getParshah()
	 */
	public enum Parshah {
		/**NONE A week without any <em>parshah</em> such as <em>Shabbos Chol Hamoed</em> */NONE,
		/**BERESHIS*/BERESHIS, /**NOACH*/NOACH, /**LECH_LECHA*/LECH_LECHA, /**VAYERA*/VAYERA, /**CHAYEI_SARA*/CHAYEI_SARA, /**TOLDOS*/TOLDOS, 
		/**VAYETZEI*/VAYETZEI, /**VAYISHLACH*/VAYISHLACH, /**VAYESHEV*/VAYESHEV, /**MIKETZ*/MIKETZ, /**VAYIGASH*/VAYIGASH, /**VAYECHI*/VAYECHI,
		/**SHEMOS*/SHEMOS, /**VAERA*/VAERA, /**BO*/BO, /**BESHALACH*/BESHALACH, /**YISRO*/YISRO, /**MISHPATIM*/MISHPATIM, /**TERUMAH*/TERUMAH,
		/**TETZAVEH*/TETZAVEH, /***KI_SISA*/KI_SISA, /**VAYAKHEL*/VAYAKHEL, /**PEKUDEI*/PEKUDEI, /**VAYIKRA*/VAYIKRA, /**TZAV*/TZAV, /**SHMINI*/SHMINI, 
		/**TAZRIA*/TAZRIA, /**METZORA*/METZORA, /**ACHREI_MOS*/ACHREI_MOS, /**KEDOSHIM*/KEDOSHIM, /**EMOR*/EMOR, /**BEHAR*/BEHAR, /**BECHUKOSAI*/BECHUKOSAI,
		/**BAMIDBAR*/BAMIDBAR, /**NASSO*/NASSO, /**BEHAALOSCHA*/BEHAALOSCHA, /**SHLACH*/SHLACH, /**KORACH*/KORACH, /**CHUKAS*/CHUKAS, /**BALAK*/BALAK,
		/**PINCHAS*/PINCHAS, /**MATOS*/MATOS, /**MASEI*/MASEI, /**DEVARIM*/DEVARIM, /**VAESCHANAN*/VAESCHANAN, /**EIKEV*/EIKEV, /**REEH*/REEH,
		/**SHOFTIM*/SHOFTIM, /**KI_SEITZEI*/KI_SEITZEI, /**KI_SAVO*/KI_SAVO, /**NITZAVIM*/NITZAVIM, /**VAYEILECH*/VAYEILECH, /**HAAZINU*/HAAZINU,
		/**VZOS_HABERACHA*/VZOS_HABERACHA, /**The double parshah of Vayakhel &amp; Pekudei*/VAYAKHEL_PEKUDEI, /**The double <em>parshah</em> of Tazria
		 * &amp; Metzora*/TAZRIA_METZORA,/**The double <em>parshah</em> of Achrei Mos &amp; Kedoshim*/ACHREI_MOS_KEDOSHIM,/**The double <em>parshah</em>
		 * of Behar &amp; Bechukosai*/BEHAR_BECHUKOSAI,/**The double <em>parshah</em> of Chukas &amp; Balak*/CHUKAS_BALAK, /**The double
		 * <em>parshah</em> of Matos &amp; Masei*/MATOS_MASEI,/**The double <em>parshah</em> of Nitzavim &amp; Vayelech*/NITZAVIM_VAYEILECH,
		 /**The special <em>parshah</em> of Shekalim*/SHKALIM, /** The special <em>parshah</em> of Zachor*/ZACHOR, /**The special <em>parshah</em> of
		  * Para*/PARA, /** The special <em>parshah</em> of Hachodesh*/HACHODESH, /**<em>Shabbos</em> Shuva*/SHUVA, /**<em>Shabbos</em> Shira*/SHIRA, 
		  /**<em>Shabbos</em> Hagadol*/HAGADOL, /**<em>Shabbos</em> Chazon*/CHAZON, /**<em>Shabbos</em> Nachamu*/NACHAMU
	};
	
	/**
	 * An array of <em>parshiyos</em> in the 17 possible combinations.
	 */
	public static final Parshah[][] parshahList = {
		{Parshah.NONE, Parshah.VAYEILECH, Parshah.HAAZINU, Parshah.NONE, Parshah.BERESHIS, Parshah.NOACH, Parshah.LECH_LECHA, Parshah.VAYERA, Parshah.CHAYEI_SARA, Parshah.TOLDOS, Parshah.VAYETZEI, Parshah.VAYISHLACH, Parshah.VAYESHEV, Parshah.MIKETZ, Parshah.VAYIGASH, Parshah.VAYECHI, Parshah.SHEMOS, Parshah.VAERA, Parshah.BO, Parshah.BESHALACH, Parshah.YISRO, Parshah.MISHPATIM, Parshah.TERUMAH, Parshah.TETZAVEH, Parshah.KI_SISA, Parshah.VAYAKHEL_PEKUDEI, Parshah.VAYIKRA, Parshah.TZAV, Parshah.NONE, Parshah.SHMINI, Parshah.TAZRIA_METZORA, Parshah.ACHREI_MOS_KEDOSHIM, Parshah.EMOR, Parshah.BEHAR_BECHUKOSAI, Parshah.BAMIDBAR, Parshah.NASSO, Parshah.BEHAALOSCHA, Parshah.SHLACH, Parshah.KORACH, Parshah.CHUKAS, Parshah.BALAK, Parshah.PINCHAS, Parshah.MATOS_MASEI, Parshah.DEVARIM, Parshah.VAESCHANAN, Parshah.EIKEV, Parshah.REEH, Parshah.SHOFTIM, Parshah.KI_SEITZEI, Parshah.KI_SAVO, Parshah.NITZAVIM_VAYEILECH},
		{Parshah.NONE, Parshah.VAYEILECH, Parshah.HAAZINU, Parshah.NONE, Parshah.BERESHIS, Parshah.NOACH, Parshah.LECH_LECHA, Parshah.VAYERA, Parshah.CHAYEI_SARA, Parshah.TOLDOS, Parshah.VAYETZEI, Parshah.VAYISHLACH, Parshah.VAYESHEV, Parshah.MIKETZ, Parshah.VAYIGASH, Parshah.VAYECHI, Parshah.SHEMOS, Parshah.VAERA, Parshah.BO, Parshah.BESHALACH, Parshah.YISRO, Parshah.MISHPATIM, Parshah.TERUMAH, Parshah.TETZAVEH, Parshah.KI_SISA, Parshah.VAYAKHEL_PEKUDEI, Parshah.VAYIKRA, Parshah.TZAV, Parshah.NONE, Parshah.SHMINI, Parshah.TAZRIA_METZORA, Parshah.ACHREI_MOS_KEDOSHIM, Parshah.EMOR, Parshah.BEHAR_BECHUKOSAI, Parshah.BAMIDBAR, Parshah.NONE, Parshah.NASSO, Parshah.BEHAALOSCHA, Parshah.SHLACH, Parshah.KORACH, Parshah.CHUKAS_BALAK, Parshah.PINCHAS, Parshah.MATOS_MASEI, Parshah.DEVARIM, Parshah.VAESCHANAN, Parshah.EIKEV, Parshah.REEH, Parshah.SHOFTIM, Parshah.KI_SEITZEI, Parshah.KI_SAVO, Parshah.NITZAVIM_VAYEILECH},
		{Parshah.NONE, Parshah.HAAZINU, Parshah.NONE, Parshah.NONE, Parshah.BERESHIS, Parshah.NOACH, Parshah.LECH_LECHA, Parshah.VAYERA, Parshah.CHAYEI_SARA, Parshah.TOLDOS, Parshah.VAYETZEI, Parshah.VAYISHLACH, Parshah.VAYESHEV, Parshah.MIKETZ, Parshah.VAYIGASH, Parshah.VAYECHI, Parshah.SHEMOS, Parshah.VAERA, Parshah.BO, Parshah.BESHALACH, Parshah.YISRO, Parshah.MISHPATIM, Parshah.TERUMAH, Parshah.TETZAVEH, Parshah.KI_SISA, Parshah.VAYAKHEL_PEKUDEI, Parshah.VAYIKRA, Parshah.TZAV, Parshah.NONE, Parshah.NONE, Parshah.SHMINI, Parshah.TAZRIA_METZORA, Parshah.ACHREI_MOS_KEDOSHIM, Parshah.EMOR, Parshah.BEHAR_BECHUKOSAI, Parshah.BAMIDBAR, Parshah.NASSO, Parshah.BEHAALOSCHA, Parshah.SHLACH, Parshah.KORACH, Parshah.CHUKAS, Parshah.BALAK, Parshah.PINCHAS, Parshah.MATOS_MASEI, Parshah.DEVARIM, Parshah.VAESCHANAN, Parshah.EIKEV, Parshah.REEH, Parshah.SHOFTIM, Parshah.KI_SEITZEI, Parshah.KI_SAVO, Parshah.NITZAVIM},
		{Parshah.NONE, Parshah.HAAZINU, Parshah.NONE, Parshah.NONE, Parshah.BERESHIS, Parshah.NOACH, Parshah.LECH_LECHA, Parshah.VAYERA, Parshah.CHAYEI_SARA, Parshah.TOLDOS, Parshah.VAYETZEI, Parshah.VAYISHLACH, Parshah.VAYESHEV, Parshah.MIKETZ, Parshah.VAYIGASH, Parshah.VAYECHI, Parshah.SHEMOS, Parshah.VAERA, Parshah.BO, Parshah.BESHALACH, Parshah.YISRO, Parshah.MISHPATIM, Parshah.TERUMAH, Parshah.TETZAVEH, Parshah.KI_SISA, Parshah.VAYAKHEL, Parshah.PEKUDEI, Parshah.VAYIKRA, Parshah.TZAV, Parshah.NONE, Parshah.SHMINI, Parshah.TAZRIA_METZORA, Parshah.ACHREI_MOS_KEDOSHIM, Parshah.EMOR, Parshah.BEHAR_BECHUKOSAI, Parshah.BAMIDBAR, Parshah.NASSO, Parshah.BEHAALOSCHA, Parshah.SHLACH, Parshah.KORACH, Parshah.CHUKAS, Parshah.BALAK, Parshah.PINCHAS, Parshah.MATOS_MASEI, Parshah.DEVARIM, Parshah.VAESCHANAN, Parshah.EIKEV, Parshah.REEH, Parshah.SHOFTIM, Parshah.KI_SEITZEI, Parshah.KI_SAVO, Parshah.NITZAVIM},
		{Parshah.NONE, Parshah.NONE, Parshah.HAAZINU, Parshah.NONE, Parshah.NONE, Parshah.BERESHIS, Parshah.NOACH, Parshah.LECH_LECHA, Parshah.VAYERA, Parshah.CHAYEI_SARA, Parshah.TOLDOS, Parshah.VAYETZEI, Parshah.VAYISHLACH, Parshah.VAYESHEV, Parshah.MIKETZ, Parshah.VAYIGASH, Parshah.VAYECHI, Parshah.SHEMOS, Parshah.VAERA, Parshah.BO, Parshah.BESHALACH, Parshah.YISRO, Parshah.MISHPATIM, Parshah.TERUMAH, Parshah.TETZAVEH, Parshah.KI_SISA, Parshah.VAYAKHEL_PEKUDEI, Parshah.VAYIKRA, Parshah.TZAV, Parshah.NONE, Parshah.SHMINI, Parshah.TAZRIA_METZORA, Parshah.ACHREI_MOS_KEDOSHIM, Parshah.EMOR, Parshah.BEHAR_BECHUKOSAI, Parshah.BAMIDBAR, Parshah.NASSO, Parshah.BEHAALOSCHA, Parshah.SHLACH, Parshah.KORACH, Parshah.CHUKAS, Parshah.BALAK, Parshah.PINCHAS, Parshah.MATOS_MASEI, Parshah.DEVARIM, Parshah.VAESCHANAN, Parshah.EIKEV, Parshah.REEH, Parshah.SHOFTIM, Parshah.KI_SEITZEI, Parshah.KI_SAVO, Parshah.NITZAVIM},
		{Parshah.NONE, Parshah.NONE, Parshah.HAAZINU, Parshah.NONE, Parshah.NONE, Parshah.BERESHIS, Parshah.NOACH, Parshah.LECH_LECHA, Parshah.VAYERA, Parshah.CHAYEI_SARA, Parshah.TOLDOS, Parshah.VAYETZEI, Parshah.VAYISHLACH, Parshah.VAYESHEV, Parshah.MIKETZ, Parshah.VAYIGASH, Parshah.VAYECHI, Parshah.SHEMOS, Parshah.VAERA, Parshah.BO, Parshah.BESHALACH, Parshah.YISRO, Parshah.MISHPATIM, Parshah.TERUMAH, Parshah.TETZAVEH, Parshah.KI_SISA, Parshah.VAYAKHEL_PEKUDEI, Parshah.VAYIKRA, Parshah.TZAV, Parshah.NONE, Parshah.SHMINI, Parshah.TAZRIA_METZORA, Parshah.ACHREI_MOS_KEDOSHIM, Parshah.EMOR, Parshah.BEHAR_BECHUKOSAI, Parshah.BAMIDBAR, Parshah.NASSO, Parshah.BEHAALOSCHA, Parshah.SHLACH, Parshah.KORACH, Parshah.CHUKAS, Parshah.BALAK, Parshah.PINCHAS, Parshah.MATOS_MASEI, Parshah.DEVARIM, Parshah.VAESCHANAN, Parshah.EIKEV, Parshah.REEH, Parshah.SHOFTIM, Parshah.KI_SEITZEI, Parshah.KI_SAVO, Parshah.NITZAVIM_VAYEILECH},
		{Parshah.NONE, Parshah.VAYEILECH, Parshah.HAAZINU, Parshah.NONE, Parshah.BERESHIS, Parshah.NOACH, Parshah.LECH_LECHA, Parshah.VAYERA, Parshah.CHAYEI_SARA, Parshah.TOLDOS, Parshah.VAYETZEI, Parshah.VAYISHLACH, Parshah.VAYESHEV, Parshah.MIKETZ, Parshah.VAYIGASH, Parshah.VAYECHI, Parshah.SHEMOS, Parshah.VAERA, Parshah.BO, Parshah.BESHALACH, Parshah.YISRO, Parshah.MISHPATIM, Parshah.TERUMAH, Parshah.TETZAVEH, Parshah.KI_SISA, Parshah.VAYAKHEL, Parshah.PEKUDEI, Parshah.VAYIKRA, Parshah.TZAV, Parshah.SHMINI, Parshah.TAZRIA, Parshah.METZORA, Parshah.NONE, Parshah.ACHREI_MOS, Parshah.KEDOSHIM, Parshah.EMOR, Parshah.BEHAR, Parshah.BECHUKOSAI, Parshah.BAMIDBAR, Parshah.NONE, Parshah.NASSO, Parshah.BEHAALOSCHA, Parshah.SHLACH, Parshah.KORACH, Parshah.CHUKAS_BALAK, Parshah.PINCHAS, Parshah.MATOS_MASEI, Parshah.DEVARIM, Parshah.VAESCHANAN, Parshah.EIKEV, Parshah.REEH, Parshah.SHOFTIM, Parshah.KI_SEITZEI, Parshah.KI_SAVO, Parshah.NITZAVIM_VAYEILECH},
		{Parshah.NONE, Parshah.VAYEILECH, Parshah.HAAZINU, Parshah.NONE, Parshah.BERESHIS, Parshah.NOACH, Parshah.LECH_LECHA, Parshah.VAYERA, Parshah.CHAYEI_SARA, Parshah.TOLDOS, Parshah.VAYETZEI, Parshah.VAYISHLACH, Parshah.VAYESHEV, Parshah.MIKETZ, Parshah.VAYIGASH, Parshah.VAYECHI, Parshah.SHEMOS, Parshah.VAERA, Parshah.BO, Parshah.BESHALACH, Parshah.YISRO, Parshah.MISHPATIM, Parshah.TERUMAH, Parshah.TETZAVEH, Parshah.KI_SISA, Parshah.VAYAKHEL, Parshah.PEKUDEI, Parshah.VAYIKRA, Parshah.TZAV, Parshah.SHMINI, Parshah.TAZRIA, Parshah.METZORA, Parshah.NONE, Parshah.NONE, Parshah.ACHREI_MOS, Parshah.KEDOSHIM, Parshah.EMOR, Parshah.BEHAR, Parshah.BECHUKOSAI, Parshah.BAMIDBAR, Parshah.NASSO, Parshah.BEHAALOSCHA, Parshah.SHLACH, Parshah.KORACH, Parshah.CHUKAS, Parshah.BALAK, Parshah.PINCHAS, Parshah.MATOS_MASEI, Parshah.DEVARIM, Parshah.VAESCHANAN, Parshah.EIKEV, Parshah.REEH, Parshah.SHOFTIM, Parshah.KI_SEITZEI, Parshah.KI_SAVO, Parshah.NITZAVIM},
		{Parshah.NONE, Parshah.HAAZINU, Parshah.NONE, Parshah.NONE, Parshah.BERESHIS, Parshah.NOACH, Parshah.LECH_LECHA, Parshah.VAYERA, Parshah.CHAYEI_SARA, Parshah.TOLDOS, Parshah.VAYETZEI, Parshah.VAYISHLACH, Parshah.VAYESHEV, Parshah.MIKETZ, Parshah.VAYIGASH, Parshah.VAYECHI, Parshah.SHEMOS, Parshah.VAERA, Parshah.BO, Parshah.BESHALACH, Parshah.YISRO, Parshah.MISHPATIM, Parshah.TERUMAH, Parshah.TETZAVEH, Parshah.KI_SISA, Parshah.VAYAKHEL, Parshah.PEKUDEI, Parshah.VAYIKRA, Parshah.TZAV, Parshah.SHMINI, Parshah.TAZRIA, Parshah.METZORA, Parshah.ACHREI_MOS, Parshah.NONE, Parshah.KEDOSHIM, Parshah.EMOR, Parshah.BEHAR, Parshah.BECHUKOSAI, Parshah.BAMIDBAR, Parshah.NASSO, Parshah.BEHAALOSCHA, Parshah.SHLACH, Parshah.KORACH, Parshah.CHUKAS, Parshah.BALAK, Parshah.PINCHAS, Parshah.MATOS, Parshah.MASEI, Parshah.DEVARIM, Parshah.VAESCHANAN, Parshah.EIKEV, Parshah.REEH, Parshah.SHOFTIM, Parshah.KI_SEITZEI, Parshah.KI_SAVO, Parshah.NITZAVIM},
		{Parshah.NONE, Parshah.HAAZINU, Parshah.NONE, Parshah.NONE, Parshah.BERESHIS, Parshah.NOACH, Parshah.LECH_LECHA, Parshah.VAYERA, Parshah.CHAYEI_SARA, Parshah.TOLDOS, Parshah.VAYETZEI, Parshah.VAYISHLACH, Parshah.VAYESHEV, Parshah.MIKETZ, Parshah.VAYIGASH, Parshah.VAYECHI, Parshah.SHEMOS, Parshah.VAERA, Parshah.BO, Parshah.BESHALACH, Parshah.YISRO, Parshah.MISHPATIM, Parshah.TERUMAH, Parshah.TETZAVEH, Parshah.KI_SISA, Parshah.VAYAKHEL, Parshah.PEKUDEI, Parshah.VAYIKRA, Parshah.TZAV, Parshah.SHMINI, Parshah.TAZRIA, Parshah.METZORA, Parshah.ACHREI_MOS, Parshah.NONE, Parshah.KEDOSHIM, Parshah.EMOR, Parshah.BEHAR, Parshah.BECHUKOSAI, Parshah.BAMIDBAR, Parshah.NASSO, Parshah.BEHAALOSCHA, Parshah.SHLACH, Parshah.KORACH, Parshah.CHUKAS, Parshah.BALAK, Parshah.PINCHAS, Parshah.MATOS, Parshah.MASEI, Parshah.DEVARIM, Parshah.VAESCHANAN, Parshah.EIKEV, Parshah.REEH, Parshah.SHOFTIM, Parshah.KI_SEITZEI, Parshah.KI_SAVO, Parshah.NITZAVIM_VAYEILECH},
		{Parshah.NONE, Parshah.NONE, Parshah.HAAZINU, Parshah.NONE, Parshah.NONE, Parshah.BERESHIS, Parshah.NOACH, Parshah.LECH_LECHA, Parshah.VAYERA, Parshah.CHAYEI_SARA, Parshah.TOLDOS, Parshah.VAYETZEI, Parshah.VAYISHLACH, Parshah.VAYESHEV, Parshah.MIKETZ, Parshah.VAYIGASH, Parshah.VAYECHI, Parshah.SHEMOS, Parshah.VAERA, Parshah.BO, Parshah.BESHALACH, Parshah.YISRO, Parshah.MISHPATIM, Parshah.TERUMAH, Parshah.TETZAVEH, Parshah.KI_SISA, Parshah.VAYAKHEL, Parshah.PEKUDEI, Parshah.VAYIKRA, Parshah.TZAV, Parshah.SHMINI, Parshah.TAZRIA, Parshah.METZORA, Parshah.NONE, Parshah.ACHREI_MOS, Parshah.KEDOSHIM, Parshah.EMOR, Parshah.BEHAR, Parshah.BECHUKOSAI, Parshah.BAMIDBAR, Parshah.NASSO, Parshah.BEHAALOSCHA, Parshah.SHLACH, Parshah.KORACH, Parshah.CHUKAS, Parshah.BALAK, Parshah.PINCHAS, Parshah.MATOS_MASEI, Parshah.DEVARIM, Parshah.VAESCHANAN, Parshah.EIKEV, Parshah.REEH, Parshah.SHOFTIM, Parshah.KI_SEITZEI, Parshah.KI_SAVO, Parshah.NITZAVIM_VAYEILECH},
		{Parshah.NONE, Parshah.NONE, Parshah.HAAZINU, Parshah.NONE, Parshah.NONE, Parshah.BERESHIS, Parshah.NOACH, Parshah.LECH_LECHA, Parshah.VAYERA, Parshah.CHAYEI_SARA, Parshah.TOLDOS, Parshah.VAYETZEI, Parshah.VAYISHLACH, Parshah.VAYESHEV, Parshah.MIKETZ, Parshah.VAYIGASH, Parshah.VAYECHI, Parshah.SHEMOS, Parshah.VAERA, Parshah.BO, Parshah.BESHALACH, Parshah.YISRO, Parshah.MISHPATIM, Parshah.TERUMAH, Parshah.TETZAVEH, Parshah.KI_SISA, Parshah.VAYAKHEL, Parshah.PEKUDEI, Parshah.VAYIKRA, Parshah.TZAV, Parshah.SHMINI, Parshah.TAZRIA, Parshah.METZORA, Parshah.NONE, Parshah.ACHREI_MOS, Parshah.KEDOSHIM, Parshah.EMOR, Parshah.BEHAR, Parshah.BECHUKOSAI, Parshah.BAMIDBAR, Parshah.NONE, Parshah.NASSO, Parshah.BEHAALOSCHA, Parshah.SHLACH, Parshah.KORACH, Parshah.CHUKAS_BALAK, Parshah.PINCHAS, Parshah.MATOS_MASEI, Parshah.DEVARIM, Parshah.VAESCHANAN, Parshah.EIKEV, Parshah.REEH, Parshah.SHOFTIM, Parshah.KI_SEITZEI, Parshah.KI_SAVO, Parshah.NITZAVIM_VAYEILECH},
		{Parshah.NONE, Parshah.VAYEILECH, Parshah.HAAZINU, Parshah.NONE, Parshah.BERESHIS, Parshah.NOACH, Parshah.LECH_LECHA, Parshah.VAYERA, Parshah.CHAYEI_SARA, Parshah.TOLDOS, Parshah.VAYETZEI, Parshah.VAYISHLACH, Parshah.VAYESHEV, Parshah.MIKETZ, Parshah.VAYIGASH, Parshah.VAYECHI, Parshah.SHEMOS, Parshah.VAERA, Parshah.BO, Parshah.BESHALACH, Parshah.YISRO, Parshah.MISHPATIM, Parshah.TERUMAH, Parshah.TETZAVEH, Parshah.KI_SISA, Parshah.VAYAKHEL_PEKUDEI, Parshah.VAYIKRA, Parshah.TZAV, Parshah.NONE, Parshah.SHMINI, Parshah.TAZRIA_METZORA, Parshah.ACHREI_MOS_KEDOSHIM, Parshah.EMOR, Parshah.BEHAR_BECHUKOSAI, Parshah.BAMIDBAR, Parshah.NASSO, Parshah.BEHAALOSCHA, Parshah.SHLACH, Parshah.KORACH, Parshah.CHUKAS, Parshah.BALAK, Parshah.PINCHAS, Parshah.MATOS_MASEI, Parshah.DEVARIM, Parshah.VAESCHANAN, Parshah.EIKEV, Parshah.REEH, Parshah.SHOFTIM, Parshah.KI_SEITZEI, Parshah.KI_SAVO, Parshah.NITZAVIM_VAYEILECH},
		{Parshah.NONE, Parshah.HAAZINU, Parshah.NONE, Parshah.NONE, Parshah.BERESHIS, Parshah.NOACH, Parshah.LECH_LECHA, Parshah.VAYERA, Parshah.CHAYEI_SARA, Parshah.TOLDOS, Parshah.VAYETZEI, Parshah.VAYISHLACH, Parshah.VAYESHEV, Parshah.MIKETZ, Parshah.VAYIGASH, Parshah.VAYECHI, Parshah.SHEMOS, Parshah.VAERA, Parshah.BO, Parshah.BESHALACH, Parshah.YISRO, Parshah.MISHPATIM, Parshah.TERUMAH, Parshah.TETZAVEH, Parshah.KI_SISA, Parshah.VAYAKHEL_PEKUDEI, Parshah.VAYIKRA, Parshah.TZAV, Parshah.NONE, Parshah.SHMINI, Parshah.TAZRIA_METZORA, Parshah.ACHREI_MOS_KEDOSHIM, Parshah.EMOR, Parshah.BEHAR, Parshah.BECHUKOSAI, Parshah.BAMIDBAR, Parshah.NASSO, Parshah.BEHAALOSCHA, Parshah.SHLACH, Parshah.KORACH, Parshah.CHUKAS, Parshah.BALAK, Parshah.PINCHAS, Parshah.MATOS_MASEI, Parshah.DEVARIM, Parshah.VAESCHANAN, Parshah.EIKEV, Parshah.REEH, Parshah.SHOFTIM, Parshah.KI_SEITZEI, Parshah.KI_SAVO, Parshah.NITZAVIM},
		{Parshah.NONE, Parshah.VAYEILECH, Parshah.HAAZINU, Parshah.NONE, Parshah.BERESHIS, Parshah.NOACH, Parshah.LECH_LECHA, Parshah.VAYERA, Parshah.CHAYEI_SARA, Parshah.TOLDOS, Parshah.VAYETZEI, Parshah.VAYISHLACH, Parshah.VAYESHEV, Parshah.MIKETZ, Parshah.VAYIGASH, Parshah.VAYECHI, Parshah.SHEMOS, Parshah.VAERA, Parshah.BO, Parshah.BESHALACH, Parshah.YISRO, Parshah.MISHPATIM, Parshah.TERUMAH, Parshah.TETZAVEH, Parshah.KI_SISA, Parshah.VAYAKHEL, Parshah.PEKUDEI, Parshah.VAYIKRA, Parshah.TZAV, Parshah.SHMINI, Parshah.TAZRIA, Parshah.METZORA, Parshah.NONE, Parshah.ACHREI_MOS, Parshah.KEDOSHIM, Parshah.EMOR, Parshah.BEHAR, Parshah.BECHUKOSAI, Parshah.BAMIDBAR, Parshah.NASSO, Parshah.BEHAALOSCHA, Parshah.SHLACH, Parshah.KORACH, Parshah.CHUKAS, Parshah.BALAK, Parshah.PINCHAS, Parshah.MATOS_MASEI, Parshah.DEVARIM, Parshah.VAESCHANAN, Parshah.EIKEV, Parshah.REEH, Parshah.SHOFTIM, Parshah.KI_SEITZEI, Parshah.KI_SAVO, Parshah.NITZAVIM_VAYEILECH},
		{Parshah.NONE, Parshah.VAYEILECH, Parshah.HAAZINU, Parshah.NONE, Parshah.BERESHIS, Parshah.NOACH, Parshah.LECH_LECHA, Parshah.VAYERA, Parshah.CHAYEI_SARA, Parshah.TOLDOS, Parshah.VAYETZEI, Parshah.VAYISHLACH, Parshah.VAYESHEV, Parshah.MIKETZ, Parshah.VAYIGASH, Parshah.VAYECHI, Parshah.SHEMOS, Parshah.VAERA, Parshah.BO, Parshah.BESHALACH, Parshah.YISRO, Parshah.MISHPATIM, Parshah.TERUMAH, Parshah.TETZAVEH, Parshah.KI_SISA, Parshah.VAYAKHEL, Parshah.PEKUDEI, Parshah.VAYIKRA, Parshah.TZAV, Parshah.SHMINI, Parshah.TAZRIA, Parshah.METZORA, Parshah.NONE, Parshah.ACHREI_MOS, Parshah.KEDOSHIM, Parshah.EMOR, Parshah.BEHAR, Parshah.BECHUKOSAI, Parshah.BAMIDBAR, Parshah.NASSO, Parshah.BEHAALOSCHA, Parshah.SHLACH, Parshah.KORACH, Parshah.CHUKAS, Parshah.BALAK, Parshah.PINCHAS, Parshah.MATOS, Parshah.MASEI, Parshah.DEVARIM, Parshah.VAESCHANAN, Parshah.EIKEV, Parshah.REEH, Parshah.SHOFTIM, Parshah.KI_SEITZEI, Parshah.KI_SAVO, Parshah.NITZAVIM},
		{Parshah.NONE, Parshah.NONE, Parshah.HAAZINU, Parshah.NONE, Parshah.NONE, Parshah.BERESHIS, Parshah.NOACH, Parshah.LECH_LECHA, Parshah.VAYERA, Parshah.CHAYEI_SARA, Parshah.TOLDOS, Parshah.VAYETZEI, Parshah.VAYISHLACH, Parshah.VAYESHEV, Parshah.MIKETZ, Parshah.VAYIGASH, Parshah.VAYECHI, Parshah.SHEMOS, Parshah.VAERA, Parshah.BO, Parshah.BESHALACH, Parshah.YISRO, Parshah.MISHPATIM, Parshah.TERUMAH, Parshah.TETZAVEH, Parshah.KI_SISA, Parshah.VAYAKHEL, Parshah.PEKUDEI, Parshah.VAYIKRA, Parshah.TZAV, Parshah.SHMINI, Parshah.TAZRIA, Parshah.METZORA, Parshah.NONE, Parshah.ACHREI_MOS, Parshah.KEDOSHIM, Parshah.EMOR, Parshah.BEHAR, Parshah.BECHUKOSAI, Parshah.BAMIDBAR, Parshah.NASSO, Parshah.BEHAALOSCHA, Parshah.SHLACH, Parshah.KORACH, Parshah.CHUKAS, Parshah.BALAK, Parshah.PINCHAS, Parshah.MATOS_MASEI, Parshah.DEVARIM, Parshah.VAESCHANAN, Parshah.EIKEV, Parshah.REEH, Parshah.SHOFTIM, Parshah.KI_SEITZEI, Parshah.KI_SAVO, Parshah.NITZAVIM_VAYEILECH}
	};

	/**
	 * Is this calendar set to return modern Israeli national holidays. By default, this value is false. The holidays
	 * are {@link #YOM_HASHOAH <em>Yom HaShoah</em>}, {@link #YOM_HAZIKARON <em>Yom Hazikaron</em>}, {@link
	 * #YOM_HAATZMAUT <em>Yom Ha'atzmaut</em>} and {@link #YOM_YERUSHALAYIM <em>Yom Yerushalayim</em>}.
	 * 
	 * @return the useModernHolidays true if set to return modern Israeli national holidays
	 * 
	 * @see #setUseModernHolidays(boolean)
	 */
	public boolean isUseModernHolidays() {
		return useModernHolidays;
	}

	/**
	 * Sets the calendar to return modern Israeli national holidays. By default, this value is false. The holidays are:
	 * {@link #YOM_HASHOAH <em>Yom HaShoah</em>}, {@link #YOM_HAZIKARON <em>Yom Hazikaron</em>}, {@link
	 * #YOM_HAATZMAUT <em>Yom Ha'atzmaut</em>} and {@link #YOM_YERUSHALAYIM <em>Yom Yerushalayim</em>}.
	 * 
	 * @param useModernHolidays
	 *            the useModernHolidays to set
	 * 
	 * @see #isUseModernHolidays()
	 */
	public void setUseModernHolidays(boolean useModernHolidays) {
		this.useModernHolidays = useModernHolidays;
	}

	/**
	 * Default constructor will set a default date to the current system date.
	 */
	public JewishCalendar() {
		super();
	}

	/**
	 * A constructor that initializes the date to the {@link java.util.Calendar Calendar} parameter.
	 * 
	 * @param zonedDateTime
	 *            the <code>ZonedDateTime</code> to set the calendar to
	 */
	public JewishCalendar(ZonedDateTime zonedDateTime) {
		super(zonedDateTime);
	}

	/**
	 * A constructor that initializes the date to the {@link java.time.LocalDate LocalDate} parameter.
	 * 
	 * @param localDate
	 *            the <code>LocalDate</code> to set the calendar to
	 */
	public JewishCalendar(LocalDate localDate) {
		super(localDate);
	}

	/**
	 * Creates a Jewish date based on a Jewish year, month and day of month.
	 * 
	 * @param jewishYear
	 *            the Jewish year
	 * @param jewishMonth
	 *            the Jewish month. The method expects a 1 for Nissan ... 12 for Adar and 13 for Adar II. Use the
	 *            constants {@link #NISSAN} ... {@link #ADAR} (or {@link #ADAR_II} for a leap year Adar II) to avoid any
	 *            confusion.
	 * @param jewishDayOfMonth
	 *            the Jewish day of month. If 30 is passed in for a month with only 29 days (for example {@link #IYAR},
	 *            or {@link #KISLEV} in a year that {@link #isKislevShort()}), the 29th (last valid date of the month)
	 *            will be set
	 * @throws IllegalArgumentException
	 *             if the day of month is &lt; 1 or &gt; 30, or a year of &lt; 0 is passed in.
	 */
	public JewishCalendar(int jewishYear, int jewishMonth, int jewishDayOfMonth) {
		super(jewishYear, jewishMonth, jewishDayOfMonth);
	}

	/**
	 * Creates a Jewish date based on a Jewish date and whether in Israel
	 * 
	 * @param jewishYear
	 *            the Jewish year
	 * @param jewishMonth
	 *            the Jewish month. The method expects a 1 for <em>Nissan</em> ... 12 for <em>Adar</em> and 13 for
	 *            <em>Adar II</em>. Use the constants {@link #NISSAN} ... {@link #ADAR} (or {@link #ADAR_II} for a
	 *            leap year Adar II) to avoid any confusion.
	 * @param jewishDayOfMonth
	 *            the Jewish day of month. If 30 is passed in for a month with only 29 days (for example {@link #IYAR},
	 *            or {@link #KISLEV} in a year that {@link #isKislevShort()}), the 29th (last valid date of the month)
	 *            will be set.
	 * @param inIsrael
	 *            whether in Israel. This affects <em>Yom Tov</em> calculations
	 */
	public JewishCalendar(int jewishYear, int jewishMonth, int jewishDayOfMonth, boolean inIsrael) {
		super(jewishYear, jewishMonth, jewishDayOfMonth);
		setInIsrael(inIsrael);
	}

	/**
	 * Sets whether to use Israel holiday scheme or not. Default is false.
	 * 
	 * @param inIsrael
	 *            set to true for calculations for Israel
	 * 
	 * @see #getInIsrael()
	 */
	public void setInIsrael(boolean inIsrael) {
		this.inIsrael = inIsrael;
	}

	/**
	 * Gets whether Israel holiday scheme is used or not. The default (if not set) is false.
	 * 
	 * @return if the calendar is set to Israel
	 * 
	 * @see #setInIsrael(boolean)
	 */
	public boolean getInIsrael() {
		return inIsrael;
	}
	
	/**
	 * Returns if the city is set as a city surrounded by a wall from the time of Yehoshua, and Shushan Purim
	 * should be celebrated as opposed to regular Purim.
	 * @return if the city is set as a city surrounded by a wall from the time of Yehoshua, and Shushan Purim
	 *         should be celebrated as opposed to regular Purim.
	 * @see #setIsMukafChoma(boolean)
	 */
	public boolean getIsMukafChoma() {
		return isMukafChoma;
	}

	/**
	 * Sets if the location is surrounded by a wall from the time of Yehoshua, and Shushan Purim should be
	 * celebrated as opposed to regular Purim. This should be set for Yerushalayim, Shushan and other cities.
	 * @param isMukafChoma is the city surrounded by a wall from the time of Yehoshua.
	 * 
	 * @see #getIsMukafChoma()
	 */
	public void setIsMukafChoma(boolean isMukafChoma) {
		this.isMukafChoma = isMukafChoma;
	}


	/**
	 * Returns if the city is set as a city that may have been surrounded by a wall from the time of Yehoshua, and
	 * Shushan Purim should be celebrated as well as regular Purim.
	 * @return if the city is set as a city that may have been surrounded by a wall from the time of Yehoshua, and
	 * Shushan Purim should be celebrated as well as regular Purim.
	 * @see #setIsSafekMukafChoma(boolean)
	 */
	public boolean getIsSafekMukafChoma() {
		return isSafekMukafChoma;
	}

	/**
	 * Sets if the location may have been surrounded by a wall from the time of Yehoshua, and Shushan Purim should be
	 * celebrated as well as regular Purim. This can be set for Baghdad Iraq, or other cities around the world that
	 * have the status of a "Safek Mukaf Choma". There are multiple cities in Israel that have this status.
	 * The exception being Yerushalayim.
	 * @param isSafekMukafChoma if the city may have been surrounded by a wall from the time of Yehoshua.
	 * @see #getIsSafekMukafChoma()
	 */
	public void setIsSafekMukafChoma(boolean isSafekMukafChoma) {
		this.isSafekMukafChoma = isSafekMukafChoma;
	}
	
	/**
	 * <a href="https://en.wikipedia.org/wiki/Birkat_Hachama">Birkas Hachamah</a> is recited every 28 years based on
	 * <em>Tekufas Shmuel</em> (Julian years) that a year is 365.25 days. The <a href="https://en.wikipedia.org/wiki/Maimonides"
	 * >Rambam</a> in <a href="http://hebrewbooks.org/pdfpager.aspx?req=14278&amp;st=&amp;pgnum=323">Hilchos Kiddush Hachodesh 9:3</a>
	 * states that <em>tekufas Nissan</em> of year 1 was 7 days + 9 hours before <em>molad Nissan</em>. This is calculated as every
	 * 10,227 days (28 * 365.25).  
	 * @return true for a day that <em>Birkas Hachamah</em> is recited.
	 */
	public boolean isBirkasHachamah() {
		int elapsedDays = getJewishCalendarElapsedDays(getJewishYear()); //elapsed days since molad ToHu
		elapsedDays = elapsedDays + getDaysSinceStartOfJewishYear(); //elapsed days to the current calendar date
		
		/* Molad Nissan year 1 was 177 days after molad tohu of Tishrei. We multiply 29.5 days * 6 months from Tishrei
		 * to Nissan = 177. Subtract 7 days since tekufas Nissan was 7 days and 9 hours before the molad as stated in the Rambam
		 * and we are now at 170 days. Because getJewishCalendarElapsedDays and getDaysSinceStartOfJewishYear use the value for
		 * Rosh Hashana as 1, we have to add 1 day for a total of 171. To this add a day since the tekufah is on a Tuesday
		 * night, and we push off the bracha to Wednesday morning resulting in the 172 used in the calculation.
		 */
		// Pure integer math prevents implicit promotion to double. 28 * 365.25 is exactly 10227 days.
		// Using "return elapsedDays % (28 * 365.25) == 172" would break with an integer overflow in Jewish year >= 5,879,101 😀
		return elapsedDays % 10227 == 172; // 28 years of 365.25 days + the offset from molad tohu mentioned above
	}

	/**
	 * Return the type of year for <em>parshah</em> calculations. The algorithm follows the
	 * <a href="http://hebrewbooks.org/pdfpager.aspx?req=14268&amp;st=&amp;pgnum=222">Luach Arba'ah Shearim</a> in the Tur Ohr Hachaim.
	 * @return the type of year for <em>parshah</em> calculations.
	 */
	private int getParshahYearType() {
		int roshHashanaDayOfWeek = (getJewishCalendarElapsedDays(getJewishYear()) + 1) % 7; // plus one to the original Rosh Hashana of year 1 to get a week starting on Sunday
		if (roshHashanaDayOfWeek == 0) {
			roshHashanaDayOfWeek = 7; // convert 0 to 7 for Shabbos for readability
		}
		if (isJewishLeapYear()) {
			switch (roshHashanaDayOfWeek) {
			case Calendar.MONDAY:
				if (isKislevShort()) { //BaCh
					if (getInIsrael()) {
						return 14;
					}
					return 6;
				}
				if (isCheshvanLong()) { //BaSh
					if (getInIsrael()) {
						return 15;
					}
					return 7;
				}
				break;
			case Calendar.TUESDAY: //Gak
				if (getInIsrael()) {
					return 15;
				}
				return 7;
			case Calendar.THURSDAY:
				if (isKislevShort()) { //HaCh
					return 8;
				}
				if (isCheshvanLong()) { //HaSh
					return 9;
				}
				break;
			case Calendar.SATURDAY:
				if (isKislevShort()) { //ZaCh
					return 10;
				}
				if (isCheshvanLong()) { //ZaSh
					if (getInIsrael()) {
						return 16;
					}
					return 11;
				}
				break;
			}
		} else { //not a leap year
			switch (roshHashanaDayOfWeek) {
			case Calendar.MONDAY:
				if (isKislevShort()) { //BaCh
					return 0;
				}
				if (isCheshvanLong()) { //BaSh
					if (getInIsrael()) {
						return 12;
					}
					return 1;
				}
				break;
			case Calendar.TUESDAY: //GaK
				if (getInIsrael()) {
					return 12;
				}
				return 1;
			case Calendar.THURSDAY:
				if (isCheshvanLong()) { //HaSh
					return 3;
				}
				if (!isKislevShort()) { //Hak
					if (getInIsrael()) {
						return 13;
					}
					return 2;
				}
				break;
			case Calendar.SATURDAY:
				if (isKislevShort()) { //ZaCh
					return 4;
				}
				if (isCheshvanLong()) { //ZaSh
					return 5;
				}
				break;
			}
		}
		return -1; //keep the compiler happy
	}

	/**
	 * Returns this week's {@link Parshah <em>Parshah</em>} if it is <em>Shabbos</em>. It returns {@link Parshah#NONE} if the date
	 * is a weekday or if there is no <em>parshah</em> that week (for example <em>Yom Tov</em> that falls on a <em>Shabbos</em>).
	 * 
	 * @return the current <em>parshah</em>.
	 */
	public synchronized Parshah getParshah() {
		if (getDayOfWeek() != Calendar.SATURDAY) {
			return Parshah.NONE;
		}
		
		int yearType = getParshahYearType();
		int roshHashanaDayOfWeek = getJewishCalendarElapsedDays(getJewishYear()) % 7;
		int day = roshHashanaDayOfWeek + getDaysSinceStartOfJewishYear();
		
		if (yearType >= 0) { // negative year should be impossible, but let's cover all bases
			return parshahList[yearType][day/7];
		}
		return Parshah.NONE; //keep the compiler happy
	}
	
	/**
	 * Returns the upcoming {@link Parshah <em>Parshah</em>} regardless of if it is the weekday or <em>Shabbos</em> (where next
	 * Shabbos's <em>Parshah</em> will be returned. This is unlike {@link #getParshah()} that returns {@link Parshah#NONE} if
	 * the date is not <em>Shabbos</em>. If the upcoming <em>Shabbos</em> is a <em>Yom Tov</em> and has no <em>Parshah</em>, the
	 * following week's <em>parshah</em> will be returned.
	 * 
	 * @return the upcoming <em>parshah</em>.
	 */
	public Parshah getUpcomingParshah() {
		JewishCalendar clone = (JewishCalendar) clone();
		int daysToShabbos = (Calendar.SATURDAY - getDayOfWeek()  + 7) % 7;
		if (getDayOfWeek() != Calendar.SATURDAY) {
            clone.plusDays(daysToShabbos);
		} else {
			clone.plusDays( 7);
		}
		while(clone.getParshah() == Parshah.NONE) { //Yom Kippur / Sukkos or Pesach with 2 potential non-parshah Shabbosim in a row
			clone.plusDays(7);
		}
		return clone.getParshah();
	}
	
	/**
	 * Returns a {@link Parshah <em>Parshah</em>} enum if the <em>Shabbos</em> is one of the four <em>parshiyos</em> of {@link
	 * Parshah#SHKALIM <em>Shkalim</em>}, {@link Parshah#ZACHOR <em>Zachor</em>}, {@link Parshah#PARA <em>Para</em>}, {@link
	 * Parshah#HACHODESH <em>Hachodesh</em>}, or five other special <em>Shabbasos</em> of {@link Parshah#HAGADOL <em>Hagadol</em>},
	 * {@link Parshah#CHAZON <em>Chazon</em>}, {@link Parshah#NACHAMU <em>Nachamu</em>}, {@link Parshah#SHUVA <em>Shuva</em>},
	 * {@link Parshah#SHIRA <em>Shira</em>}, or {@link Parshah#NONE Parshah.NONE} for a regular <em>Shabbos</em> (or any weekday).
	 * 
	 * @return one of the four <em>parshiyos</em> of {@link	Parshah#SHKALIM <em>Shkalim</em>}, {@link Parshah#ZACHOR <em>Zachor</em>},
	 * 		{@link Parshah#PARA <em>Para</em>}, {@link Parshah#HACHODESH <em>Hachodesh</em>}, or five other special <em>Shabbasos</em>
	 * 		of {@link Parshah#HAGADOL <em>Hagadol</em>}, {@link Parshah#CHAZON <em>Chazon</em>}, {@link Parshah#NACHAMU <em>Nachamu</em>},
	 * 		{@link Parshah#SHUVA <em>Shuva</em>}, {@link Parshah#SHIRA <em>Shira</em>}, or {@link Parshah#NONE Parshah.NONE} for a regular
	 * 		<em>Shabbos</em> (or any weekday).
	 */
	public synchronized Parshah getSpecialShabbos() {
		if (getDayOfWeek() == Calendar.SATURDAY) {
			if ((getJewishMonth() == SHEVAT && !isJewishLeapYear()) || (getJewishMonth() == ADAR && isJewishLeapYear())) {
				if (getJewishDayOfMonth() == 25 || getJewishDayOfMonth() == 27 || getJewishDayOfMonth() == 29) {
					return Parshah.SHKALIM;
				}
			}
			if ((getJewishMonth() == ADAR && !isJewishLeapYear()) || getJewishMonth() == ADAR_II) {
				if (getJewishDayOfMonth() == 1) {
					return Parshah.SHKALIM;
				}
				if (getJewishDayOfMonth() == 8 || getJewishDayOfMonth() == 9 || getJewishDayOfMonth() == 11 || getJewishDayOfMonth() == 13) {
					return Parshah.ZACHOR;
				}
				if (getJewishDayOfMonth() == 18 || getJewishDayOfMonth() == 20 || getJewishDayOfMonth() == 22 || getJewishDayOfMonth() == 23) {
					return Parshah.PARA;
				}
				if (getJewishDayOfMonth() == 25 || getJewishDayOfMonth() == 27 || getJewishDayOfMonth() == 29) {
					return Parshah.HACHODESH;
				}
			}
			if (getJewishMonth() == NISSAN) {
				if (getJewishDayOfMonth() == 1) {
					return Parshah.HACHODESH;
				}
				if (getJewishDayOfMonth() >= 8 && getJewishDayOfMonth() <= 14) {
					return Parshah.HAGADOL;
				}
			}
			if (getJewishMonth() == AV) {
				if (getJewishDayOfMonth() >= 4 && getJewishDayOfMonth() <= 9) {
					return Parshah.CHAZON;
				}
				if (getJewishDayOfMonth() >= 10 && getJewishDayOfMonth() <= 16) {
					return Parshah.NACHAMU;
				}
			}
			if (getJewishMonth() == TISHREI) {
				if (getJewishDayOfMonth() >= 3 && getJewishDayOfMonth() <= 8) {
					return Parshah.SHUVA;
				}
				
			}
			if (getParshah() == Parshah.BESHALACH) {
				return Parshah.SHIRA;
			}
		}
		return Parshah.NONE;
	}

	/**
	 * Returns an index of the Jewish holiday or fast day for the current day, or a -1 if there is no holiday for this day.
	 * There are constants in this class representing each <em>Yom Tov</em>. Formatting of the <em>Yomim tovim</em> is done
	 * in the {@link HebrewDateFormatter#formatYomTov(JewishCalendar)}.
	 * 
	 * @todo Consider using enums instead of the constant ints.
	 * 
	 * @return the index of the holiday such as the constant {@link #LAG_BAOMER} or {@link #YOM_KIPPUR} or a -1 if it is not a holiday.
	 * 
	 * @see HebrewDateFormatter#formatYomTov(JewishCalendar)
	 */
	public synchronized int getYomTovIndex() {
		final int day = getJewishDayOfMonth();
		final int dayOfWeek = getDayOfWeek();

		// check by month (starting from Nissan)
		switch (getJewishMonth()) {
		case NISSAN:
			if (day == 14) {
				return EREV_PESACH;
			}
			if (day == 15 || day == 21
					|| (!inIsrael && (day == 16 || day == 22))) {
				return PESACH;
			}
			if (day >= 17 && day <= 20 || day == 16) {
				return CHOL_HAMOED_PESACH;
			}
			if ((day == 22 && inIsrael) || (day == 23 && !inIsrael)) {
				return ISRU_CHAG;
			}
			if (isUseModernHolidays()
					&& ((day == 26 && dayOfWeek == Calendar.THURSDAY)
							|| (day == 28 && dayOfWeek == Calendar.MONDAY)
							|| (day == 27 && dayOfWeek != Calendar.SUNDAY && dayOfWeek != Calendar.FRIDAY))) {
				return YOM_HASHOAH;
			}
			break;
		case IYAR:
			if (isUseModernHolidays()
					&& ((day == 4 && dayOfWeek == Calendar.TUESDAY)
							|| ((day == 3 || day == 2) && dayOfWeek == Calendar.WEDNESDAY) || (day == 5 && dayOfWeek == Calendar.MONDAY))) {
				return YOM_HAZIKARON;
			}
			// if 5 Iyar falls on Wed, Yom Haatzmaut is that day. If it falls on Friday or Shabbos, it is moved back to
			// Thursday. If it falls on Monday it is moved to Tuesday
			if (isUseModernHolidays()
					&& ((day == 5 && dayOfWeek == Calendar.WEDNESDAY)
							|| ((day == 4 || day == 3) && dayOfWeek == Calendar.THURSDAY) || (day == 6 && dayOfWeek == Calendar.TUESDAY))) {
				return YOM_HAATZMAUT;
			}
			if (day == 14) {
				return PESACH_SHENI;
			}
			if (day == 18) {
				return LAG_BAOMER;
			}
			if (isUseModernHolidays() && day == 28) {
				return YOM_YERUSHALAYIM;
			}
			break;
		case SIVAN:
			if (day == 5) {
				return EREV_SHAVUOS;
			}
			if (day == 6 || (day == 7 && !inIsrael)) { 
				return SHAVUOS; 
		    }
		    if ((day == 7 && inIsrael) || (day == 8 && !inIsrael)) { 
		    	return ISRU_CHAG; 
		    }
			break;
		case TAMMUZ:
			// push off the fast day if it falls on Shabbos
			if ((day == 17 && dayOfWeek != Calendar.SATURDAY)
					|| (day == 18 && dayOfWeek == Calendar.SUNDAY)) {
				return SEVENTEEN_OF_TAMMUZ;
			}
			break;
		case AV:
			// if Tisha B'av falls on Shabbos, push off until Sunday
			if ((dayOfWeek == Calendar.SUNDAY && day == 10)
					|| (dayOfWeek != Calendar.SATURDAY && day == 9)) {
				return TISHA_BEAV;
			}
			if (day == 15) {
				return TU_BEAV;
			}
			break;
		case ELUL:
			if (day == 29) {
				return EREV_ROSH_HASHANA;
			}
			break;
		case TISHREI:
			if (day == 1 || day == 2) {
				return ROSH_HASHANA;
			}
			if ((day == 3 && dayOfWeek != Calendar.SATURDAY) || (day == 4 && dayOfWeek == Calendar.SUNDAY)) {
				// push off Tzom Gedalia if it falls on Shabbos
				return FAST_OF_GEDALYAH;
			}
			if (day == 9) {
				return EREV_YOM_KIPPUR;
			}
			if (day == 10) {
				return YOM_KIPPUR;
			}
			if (day == 14) {
				return EREV_SUCCOS;
			}
			if (day == 15 || (day == 16 && !inIsrael)) {
				return SUCCOS;
			}
			if (day >= 16 && day <= 20) {
				return CHOL_HAMOED_SUCCOS;
			}
			if (day == 21) {
				return HOSHANA_RABBA;
			}
			if (day == 22) {
				return SHEMINI_ATZERES;
			}
			if (day == 23 && !inIsrael) {
				return SIMCHAS_TORAH;
			}
			if ((day == 23 && inIsrael) || (day == 24 && !inIsrael)) {
				return ISRU_CHAG;
			}
			break;
		case KISLEV: // no yomtov in CHESHVAN
			if (day >= 25) {
				return CHANUKAH;
			}
			break;
		case TEVES:
			if (day == 1 || day == 2
					|| (day == 3 && isKislevShort())) {
				return CHANUKAH;
			}
			if (day == 10) {
				return TENTH_OF_TEVES;
			}
			break;
		case SHEVAT:
			if (day == 15) {
				return TU_BESHVAT;
			}
			break;
		case ADAR:
			if (!isJewishLeapYear()) {
				// if 13th Adar falls on Friday or Shabbos, push back to Thursday
				if (((day == 11 || day == 12) && dayOfWeek == Calendar.THURSDAY)
						|| (day == 13 && !(dayOfWeek == Calendar.FRIDAY || dayOfWeek == Calendar.SATURDAY))) {
					return FAST_OF_ESTHER;
				}
				if (day == 14) {
					return PURIM;
				}
				if (day == 15) {
					return SHUSHAN_PURIM;
				}
				if (day == 16 && dayOfWeek == Calendar.SUNDAY) {
					return PURIM_MESHULASH;
				}
			} else { // else if a leap year
				if (day == 14) {
					return PURIM_KATAN;
				}
				if (day == 15) {
					return SHUSHAN_PURIM_KATAN;
				}
			}
			break;
		case ADAR_II:
			// if 13th Adar falls on Friday or Shabbos, push back to Thursday
			if (((day == 11 || day == 12) && dayOfWeek == Calendar.THURSDAY)
					|| (day == 13 && !(dayOfWeek == Calendar.FRIDAY || dayOfWeek == Calendar.SATURDAY))) {
				return FAST_OF_ESTHER;
			}
			if (day == 14) {
				return PURIM;
			}
			if (day == 15) {
				return SHUSHAN_PURIM;
			}
			if (day == 16 && dayOfWeek == Calendar.SUNDAY) {
				return PURIM_MESHULASH;
			}
			break;
		}
		// if we get to this stage, then there are no holidays for the given date return -1
		return -1;
	}

	/**
	 * Returns true if the current day is <em>Yom Tov</em>. The method returns true even for holidays such as {@link #CHANUKAH}
	 * and minor ones such as {@link #TU_BEAV} and {@link #PESACH_SHENI}. <em>Erev Yom Tov</em> (with the exception of
	 * {@link #HOSHANA_RABBA} and <em>erev</em> the second days of {@link #PESACH}) returns false, as do {@link #isTaanis() fast
	 * days} besides {@link #YOM_KIPPUR}. Use {@link #isAssurBemelacha()} to find the days that have a prohibition of work. 
	 * 
	 * @return true if the current day is a Yom Tov
	 * 
	 * @see #getYomTovIndex()
	 * @see #isErevYomTov()
	 * @see #isErevYomTovSheni()
	 * @see #isTaanis()
	 * @see #isAssurBemelacha()
	 * @see #isCholHamoed()
	 */
	public boolean isYomTov() {
		int holidayIndex = getYomTovIndex();
		if ((isErevYomTov() && ! ( holidayIndex == HOSHANA_RABBA || holidayIndex == CHOL_HAMOED_PESACH))
				|| (isTaanis() && holidayIndex != YOM_KIPPUR) || holidayIndex == ISRU_CHAG) {
			return false;
		}
		return getYomTovIndex() != -1;
	}

	/**
	 * Returns true if the <em>Yom Tov</em> day has a <em>melacha</em> (work)  prohibition. This method will return false for a
	 * non-<em>Yom Tov</em> day, even if it is <em>Shabbos</em>.
	 *
	 * @return if the <em>Yom Tov</em> day has a <em>melacha</em> (work)  prohibition.
	 */
	public boolean isYomTovAssurBemelacha() {
		int holidayIndex = getYomTovIndex();
		return holidayIndex == PESACH || holidayIndex == SHAVUOS || holidayIndex == SUCCOS || holidayIndex == SHEMINI_ATZERES ||
				holidayIndex == SIMCHAS_TORAH || holidayIndex == ROSH_HASHANA  || holidayIndex == YOM_KIPPUR;
	}
	
	/**
	 * Returns true if it is <em>Shabbos</em> or if it is a <em>Yom Tov</em> day that has a <em>melacha</em> (work)  prohibition.
	 * 
	 * @return if the day is a <em>Yom Tov</em> that is <em>assur bemlacha</em> or <em>Shabbos</em>
	 */
	public boolean isAssurBemelacha() {
		return getDayOfWeek() == Calendar.SATURDAY || isYomTovAssurBemelacha();
	}
	
	/**
	 * Returns if <em>melacha</em> is permissible at night at the end of a day that was {@link #isAssurBemelacha()} (i.e. that the
	 * following day is not <em>assur bemelacha</em>). If it is a case of a <em>Yom Tov</em> night that falls on a <em>motzai
	 * Shabbos</em> that has <em>havdalah</em> in <em>kiddush</em>, false will be returned. Don't rely on this to determine if
	 * <em>havdalah</em> should be recited.
	 *
	 * @return {@code true} if <em>melacha</em> is permissible at night at the end of a day that was {@link #isAssurBemelacha()}.
	 * @see #isAssurBemelacha()
	 */
	public boolean isTonightMutarBemelacha() {
		if (!isAssurBemelacha()) {
			return false;
		}
		JewishCalendar tomorrow = (JewishCalendar) clone();
		tomorrow.plusDays(1);
		return !tomorrow.isAssurBemelacha();
	}
	
	/**
	 * Returns true if the day has candle lighting. This will return true on <em>Erev Shabbos</em>, <em>Erev Yom Tov</em>, the
	 * first day of <em>Rosh Hashana</em> and the first days of <em>Yom Tov</em> out of Israel. It is identical
	 * to calling {@link #isTomorrowShabbosOrYomTov()}.
	 * 
	 * @return if the day has candle lighting.
	 * 
	 * @see #isTomorrowShabbosOrYomTov()
	 */
	public boolean hasCandleLighting() {
		return isTomorrowShabbosOrYomTov();
	}
	
	/**
	 * Returns true if tomorrow is <em>Shabbos</em> or <em>Yom Tov</em>. This will return true on <em>Erev Shabbos</em>,
	 * <em>Erev Yom Tov</em>, the first day of <em>Rosh Hashana</em> and <em>erev</em> the first days of <em>Yom Tov</em>
	 * out of Israel. It is identical to calling {@link #hasCandleLighting()}.
	 * 
	 * @return will return if the next day is <em>Shabbos</em> or <em>Yom Tov</em>.
	 * 
	 * @see #hasCandleLighting()
	 */
	public boolean isTomorrowShabbosOrYomTov() {
		return getDayOfWeek() == Calendar.FRIDAY || isErevYomTov() || isErevYomTovSheni();
	}
	
	/**
	 * Returns true if the day is the second day of <em>Yom Tov</em>. This impacts the second day of <em>Rosh Hashana</em> everywhere and
	 * the second days of Yom Tov in <em>chutz laaretz</em> (out of Israel).
	 * 
	 * @return  if the day is the second day of <em>Yom Tov</em>.
	 */
	public boolean isErevYomTovSheni() {
		return (getJewishMonth() == TISHREI && (getJewishDayOfMonth() == 1))
		|| (! getInIsrael()
				&& ((getJewishMonth() == NISSAN && (getJewishDayOfMonth() == 15 || getJewishDayOfMonth() == 21))
				|| (getJewishMonth() == TISHREI && (getJewishDayOfMonth() == 15 || getJewishDayOfMonth() == 22))
				|| (getJewishMonth() == SIVAN && getJewishDayOfMonth() == 6 )));
	}

	/**
	 * Returns true if the current day is <em>Aseres Yemei Teshuva</em>.
	 * 
	 * @return if the current day is <em>Aseres Yemei Teshuva</em>
	 */
	public boolean isAseresYemeiTeshuva() {
		return getJewishMonth() == TISHREI && getJewishDayOfMonth() <= 10;
	}
	
	/**
	 * Returns true if the current day is <em>Pesach</em> (either  the <em>Yom Tov</em> of <em>Pesach</em> or<em>Chol Hamoed Pesach</em>).
	 * 
	 * @return true if the current day is <em>Pesach</em> (either  the <em>Yom Tov</em> of <em>Pesach</em> or<em>Chol Hamoed Pesach</em>).
	 * @see #isYomTov()
	 * @see #isCholHamoedPesach()
	 * @see #PESACH
	 * @see #CHOL_HAMOED_PESACH
	 */
	public boolean isPesach() {
		int holidayIndex = getYomTovIndex();
		return holidayIndex == PESACH || holidayIndex == CHOL_HAMOED_PESACH;
	}
	
	/**
	 * Returns true if the current day is <em>Chol Hamoed</em> of <em>Pesach</em>.
	 *
	 * @return true if the current day is <em>Chol Hamoed</em> of <em>Pesach</em>
	 * @see #isYomTov()
	 * @see #isPesach()
	 * @see #CHOL_HAMOED_PESACH
	 */
	public boolean isCholHamoedPesach() {
		int holidayIndex = getYomTovIndex();
		return holidayIndex == CHOL_HAMOED_PESACH;
	}
	
	/**
	 * Returns true if the current day is <em>Shavuos</em>.
	 *
	 * @return true if the current day is <em>Shavuos</em>.
	 * @see #isYomTov()
	 * @see #SHAVUOS
	 */
	public boolean isShavuos() {
		int holidayIndex = getYomTovIndex();
		return holidayIndex == SHAVUOS;
	}
	
	/**
	 * Returns true if the current day is <em>Rosh Hashana</em>.
	 *
	 * @return true if the current day is <em>Rosh Hashana</em>.
	 * @see #isYomTov()
	 * @see #ROSH_HASHANA
	 */
	public boolean isRoshHashana() {
		int holidayIndex = getYomTovIndex();
		return holidayIndex == ROSH_HASHANA;
	}
	
	/**
	 * Returns true if the current day is <em>Yom Kippur</em>.
	 *
	 * @return true if the current day is <em>Yom Kippur</em>.
	 * @see #isYomTov()
	 * @see #YOM_KIPPUR
	 */
	public boolean isYomKippur() {
		int holidayIndex = getYomTovIndex();
		return holidayIndex == YOM_KIPPUR;
	}
	
	/**
	 * Returns true if the current day is <em>Succos</em> (either  the <em>Yom Tov</em> of <em>Succos</em> or<em>Chol Hamoed Succos</em>).
	 * It will return false for {@link #isShminiAtzeres() Shmini Atzeres} and {@link #isSimchasTorah() Simchas Torah}.
	 * 
	 * @return true if the current day is <em>Succos</em> (either  the <em>Yom Tov</em> of <em>Succos</em> or<em>Chol Hamoed Succos</em>.
	 * @see #isYomTov()
	 * @see #isCholHamoedSuccos()
	 * @see #isHoshanaRabba()
	 * @see #SUCCOS
	 * @see #CHOL_HAMOED_SUCCOS
	 * @see #HOSHANA_RABBA
	 */
	public boolean isSuccos() {
		int holidayIndex = getYomTovIndex();
		return holidayIndex == SUCCOS || holidayIndex == CHOL_HAMOED_SUCCOS || holidayIndex == HOSHANA_RABBA;
	}
	
	/**
	 * Returns true if the current day is <em>Hoshana Rabba</em>.
	 *
	 * @return true if the current day is <em>Hoshana Rabba</em>.
	 * @see #isYomTov()
	 * @see #HOSHANA_RABBA
	 */
	public boolean isHoshanaRabba() {
		int holidayIndex = getYomTovIndex();
		return holidayIndex == HOSHANA_RABBA;
	}
	
	/**
	 * Returns true if the current day is <em>Shmini Atzeres</em>.
	 *
	 * @return true if the current day is <em>Shmini Atzeres</em>.
	 * @see #isYomTov()
	 * @see #SHEMINI_ATZERES
	 */
	public boolean isShminiAtzeres() {
		int holidayIndex = getYomTovIndex();
		return holidayIndex == SHEMINI_ATZERES;
	}
	
	/**
	 * Returns true if the current day is <em>Simchas Torah</em>. This will always return false if {@link #getInIsrael() in Israel}
	 *
	 * @return true if the current day is <em>Shmini Atzeres</em>.
	 * @see #isYomTov()
	 * @see #SIMCHAS_TORAH
	 */
	public boolean isSimchasTorah() {
		int holidayIndex = getYomTovIndex();
		//if in Israel, Holiday index of SIMCHAS_TORAH will not be returned by getYomTovIndex()
		return holidayIndex == SIMCHAS_TORAH;
	}
	
	/**
	 * Returns true if the current day is <em>Chol Hamoed</em> of <em>Succos</em>.
	 *
	 * @return true if the current day is <em>Chol Hamoed</em> of <em>Succos</em>
	 * @see #isYomTov()
	 * @see #CHOL_HAMOED_SUCCOS
	 */
	public boolean isCholHamoedSuccos() {
		int holidayIndex = getYomTovIndex();
		return holidayIndex == CHOL_HAMOED_SUCCOS || holidayIndex == HOSHANA_RABBA;
	}
	
	/**
	 * Returns true if the current day is <em>Chol Hamoed</em> of <em>Pesach</em> or <em>Succos</em>.
	 * 
	 * @return true if the current day is <em>Chol Hamoed</em> of <em>Pesach</em> or <em>Succos</em>
	 * @see #isYomTov()
	 * @see #CHOL_HAMOED_PESACH
	 * @see #CHOL_HAMOED_SUCCOS
	 */
	public boolean isCholHamoed() {
		return isCholHamoedPesach() || isCholHamoedSuccos();
	}

	/**
	 * Returns true if the current day is <em>Erev Yom Tov</em>. The method returns true for <em>Erev</em> - <em>Pesach</em>
	 * (first and last days), <em>Shavuos</em>, <em>Rosh Hashana</em>, <em>Yom Kippur</em>, <em>Succos</em> and <em>Hoshana
	 * Rabba</em>.
	 * 
	 * @return true if the current day is <em>Erev</em> - <em>Pesach</em>, <em>Shavuos</em>, <em>Rosh Hashana</em>, <em>Yom
	 * Kippur</em>, <em>Succos</em> and <em>Hoshana Rabba</em>.
	 * @see #isYomTov()
	 * @see #isErevYomTovSheni()
	 */
	public boolean isErevYomTov() {
		int holidayIndex = getYomTovIndex();
		return holidayIndex == EREV_PESACH || holidayIndex == EREV_SHAVUOS || holidayIndex == EREV_ROSH_HASHANA
				|| holidayIndex == EREV_YOM_KIPPUR || holidayIndex == EREV_SUCCOS || holidayIndex == HOSHANA_RABBA
				|| (holidayIndex == CHOL_HAMOED_PESACH && getJewishDayOfMonth() == 20);
	}

	/**
	 * Returns true if the current day is <em>Erev Rosh Chodesh</em>. Returns false for <em>Erev Rosh Hashana</em>.
	 * 
	 * @return true if the current day is <em>Erev Rosh Chodesh</em>. Returns false for <em>Erev Rosh Hashana</em>.
	 * @see #isRoshChodesh()
	 */
	public boolean isErevRoshChodesh() {
		// Erev Rosh Hashana is not Erev Rosh Chodesh.
		return (getJewishDayOfMonth() == 29 && getJewishMonth() != ELUL);
	}
	
	
	/**
	 * Returns true if the current day is <em>Yom Kippur Katan</em>. Returns false for <em>Erev Rosh Hashana</em>,
	 * <em>Erev Rosh Chodesh Cheshvan</em>, <em>Teves</em> and <em>Iyyar</em>. If <em>Erev Rosh Chodesh</em> occurs
	 * on a Friday or <em>Shabbos</em>, <em>Yom Kippur Katan</em> is moved back to Thursday.
	 * 
	 * @return true if the current day is <em>Erev Rosh Chodesh</em>. Returns false for <em>Erev Rosh Hashana</em>.
	 * @see #isRoshChodesh()
	 */
	public boolean isYomKippurKatan() {
		int dayOfWeek = getDayOfWeek();
		int month = getJewishMonth();
		int day = getJewishDayOfMonth();
		if (month == JewishDate.ELUL || month == JewishDate.TISHREI || month == JewishDate.KISLEV || month == JewishDate.NISSAN) {
			return false;
		}

		if (day == 29 && dayOfWeek != Calendar.FRIDAY && dayOfWeek != Calendar.SATURDAY) {
			return true;
		}
		return (day == 27 || day == 28) && dayOfWeek == Calendar.THURSDAY;
	}
	
	/**
	 * The Monday, Thursday and Monday after the first <em>Shabbos</em> after {@link #isRoshChodesh() <em>Rosh Chodesh</em>}
	 * {@link JewishDate#CHESHVAN <em>Cheshvan</em>} and {@link JewishDate#IYAR <em>Iyar</em>} are <a href=
	 * "https://outorah.org/p/41334/"> <em>BeHaB</em></a> days. If the last Monday of Iyar's BeHaB coincides with {@link
	 * #PESACH_SHENI <em>Pesach Sheni</em>}, the method currently considers it both <em>Pesach Sheni</em> and <em>BeHaB</em>.
	 * As seen in an Ohr Sameach  article on the subject <a href="https://ohr.edu/this_week/insights_into_halacha/9340">The
	 * unknown Days: BeHaB Vs. Pesach Sheini?</a> there are some customs that delay the day to various points in the future.
	 * @return true if the day is <em>BeHaB</em>.
	 */
	public boolean isBeHaB() {
		int dayOfWeek = getDayOfWeek();
		int month = getJewishMonth();
		int day = getJewishDayOfMonth();
		
		if (month == JewishDate.CHESHVAN || month == JewishDate.IYAR) {
			return (dayOfWeek == Calendar.MONDAY && day > 4 && day < 18)
					|| (dayOfWeek == Calendar.THURSDAY && day > 7 && day < 14);
		}
		return false;
	}

	/**
	 * Return true if the day is a Taanis (fast day). Return true for <em>17 of Tammuz</em>, <em>Tisha B'Av</em>,
	 * <em>Yom Kippur</em>, <em>Fast of Gedalyah</em>, <em>10 of Teves</em> and the <em>Fast of Esther</em>.
	 * 
	 * @return true if today is a fast day
	 */
	public boolean isTaanis() {
		int holidayIndex = getYomTovIndex();
		return holidayIndex == SEVENTEEN_OF_TAMMUZ || holidayIndex == TISHA_BEAV || holidayIndex == YOM_KIPPUR
				|| holidayIndex == FAST_OF_GEDALYAH || holidayIndex == TENTH_OF_TEVES || holidayIndex == FAST_OF_ESTHER;
	}
	
	/**
	 * Return true if the day is <em>Taanis Bechoros</em> (on <em>Erev Pesach</em>). It will return true for the 14th
	 * of <em>Nissan</em> if it is not on <em>Shabbos</em>, or if the 12th of <em>Nissan</em> occurs on a Thursday.
	 * 
	 * @return true if today is <em>Taanis Bechoros</em>.
	 */
	public boolean isTaanisBechoros() {
	    final int day = getJewishDayOfMonth();
	    final int dayOfWeek = getDayOfWeek();
	    // on 14 Nissan unless that is Shabbos where the fast is moved back to Thursday
	    return getJewishMonth() == NISSAN && ((day == 14 && dayOfWeek != Calendar.SATURDAY) ||
	    		(day == 12 && dayOfWeek == Calendar.THURSDAY ));
	}

	/**
	 * Returns the day of <em>Chanukah</em> or -1 if it is not <em>Chanukah</em>.
	 * 
	 * @return the day of <em>Chanukah</em> or -1 if it is not <em>Chanukah</em>.
	 * @see #isChanukah()
	 */
	public int getDayOfChanukah() {
		final int day = getJewishDayOfMonth();
		if (isChanukah()) {
			if (getJewishMonth() == KISLEV) {
				return day - 24;
			} else { // teves
				return isKislevShort() ? day + 5 : day + 6;
			}
		} else {
			return -1;
		}
	}

	/**
	 * Returns true if the current day is one of the 8 days of <em>Chanukah</em>.
	 * 
	 * @return if the current day is one of the 8 days of <em>Chanukah</em>.
	 * 
	 * @see #getDayOfChanukah()
	 */
	public boolean isChanukah() {
		return getYomTovIndex() == CHANUKAH;
	}
	
	/**
	 * Returns if the day is Purim (<a href="https://en.wikipedia.org/wiki/Purim#Shushan_Purim">Shushan Purim</a>
	 * in a mukaf choma and regular Purim in a non-mukaf choma. On both days if {@link #setIsSafekMukafChoma(boolean)} is true).
	 * @return if the day is Purim (Shushan Purim in a mukaf choma and regular Purim in a non-mukaf choma or on both days
	 * if {@link #setIsSafekMukafChoma(boolean)} is true)
	 *
	 * @see #getIsMukafChoma()
	 * @see #setIsMukafChoma(boolean)
	 * @see #getIsSafekMukafChoma()
	 * @see #setIsSafekMukafChoma(boolean)
	 */
	public boolean isPurim() {
		if (isMukafChoma) {
			return getYomTovIndex() == SHUSHAN_PURIM;
		} else if (isSafekMukafChoma) {
			return getYomTovIndex() == PURIM || getYomTovIndex() == SHUSHAN_PURIM;
		} else {
			return getYomTovIndex() == PURIM;
		}
	}

	/**
	 * Returns if the day is <em>Purim Meshulash</em>, the Sunday 16th of Adar (or Adar II on leap years) after
	 * <em>Shushan Purim</em> falls on <em>Shabbos</em>. This is returned regardless of {@link #getIsMukafChoma()}, and
	 * {@link #isPurim()} returns false on this day.
	 * @return if the day is <em>Purim Meshulash</em>
	 * @see #PURIM_MESHULASH
	 */
	public boolean isPurimMeshulash() {
		return getYomTovIndex() == PURIM_MESHULASH;
	}

	/**
	 * Returns if the day is Rosh Chodesh. Rosh Hashana will return false
	 * 
	 * @return true if it is Rosh Chodesh. Rosh Hashana will return false
	 */
	public boolean isRoshChodesh() {
		// Rosh Hashana is not rosh chodesh. Elul never has 30 days
		return (getJewishDayOfMonth() == 1 && getJewishMonth() != TISHREI) || getJewishDayOfMonth() == 30;
	}

	/**
	 * Returns if the day is <em>Shabbos</em> and Sunday is <em>Rosh Chodesh</em>.
	 *
	 * @return true if it is <em>Shabbos</em> and Sunday is <em>Rosh Chodesh</em>.
	 * @todo There is more to tweak in this method (it does not cover all cases and opinions), and it may be removed.
	 */
	public boolean isMacharChodesh() {
		return (getDayOfWeek() == Calendar.SATURDAY && (getJewishDayOfMonth() == 30 || getJewishDayOfMonth() == 29));
	}

	/**
	 * Returns if the day is <em>Shabbos Mevorchim</em>.
	 *
	 * @return true if it is <em>Shabbos Mevorchim</em>.
	 */
	public boolean isShabbosMevorchim() {
		return (getDayOfWeek() == Calendar.SATURDAY && getJewishDayOfMonth() >= 23 && getJewishDayOfMonth() <= 29 && getJewishMonth() != ELUL);
	}

	/**
	 * Returns the int value of the <em>Omer</em> day or -1 if the day is not in the <em>Omer</em>.
	 * 
	 * @return The <em>Omer</em> count as an int or -1 if it is not a day of the <em>Omer</em>.
	 */
	public int getDayOfOmer() {
		int omer = -1; // not a day of the Omer
		int month = getJewishMonth();
		int day = getJewishDayOfMonth();

		// if Nissan and second day of Pesach and on
		if (month == NISSAN && day >= 16) {
			omer = day - 15;
			// if Iyar
		} else if (month == IYAR) {
			omer = day + 15;
			// if Sivan and before Shavuos
		} else if (month == SIVAN && day < 6) {
			omer = day + 44;
		}
		return omer;
	}
	
	/**
	 * Returns if the day is Tisha Be'Av (the 9th of Av).
	 * @return if the day is Tisha Be'Av (the 9th of Av).
	 */
	public boolean isTishaBav() {
	    int holidayIndex = getYomTovIndex();
	    return holidayIndex == TISHA_BEAV;
	}

	/**
	 * Returns the <em>molad</em> in Standard Time in Yerushalayim as a Date. The traditional calculation uses local time.
	 * This method subtracts 20.94 minutes (20 minutes and 56.496 seconds) from the local time (of <em>Har Habayis</em>
	 * with a longitude of 35.2354&deg; is 5.2354&deg; away from the %15 timezone longitude) to get to standard time. This
	 * method intentionally uses standard time and not daylight savings time. Java will implicitly format the time to the
	 * default (or set) Timezone.
	 * 
	 * @return the Date representing the moment of the <em>molad</em> in Yerushalayim standard time (GMT + 2)
	 */
	public Instant getMoladAsInstant() {
	    JewishDate molad = getMolad();

	    // Standard time offset for Jerusalem: GMT+2
	    // The raw point in time must be generated using standard time. Using "Asia/Jerusalem" timezone will result in the time
	    // being incorrectly off by an hour in the summer due to DST. Proper adjustment for the actual time in DST will be done
	    // by the formatter class used to display the Instant.
	    ZoneId jerusalemStandardOffset = ZoneId.of("GMT+2");

	    double moladSeconds = molad.getMoladChalakim() * 10.0 / 3.0; // Compute molad seconds from chalakim
	    int seconds = (int) moladSeconds;
	    int nanos = (int) ((moladSeconds - seconds) * 1_000_000_000); // convert remainder to nanos

        LocalTime time = LocalTime.of(molad.getMoladHours(),molad.getMoladMinutes(),seconds,nanos);

	    ZonedDateTime moladZdt = ZonedDateTime.of(molad.getLocalDate(),time,jerusalemStandardOffset);

	    // Har Habayis at a longitude of 35.2354 offset vs longitude 35 in standard time, so we subtract the time difference
	    // of 20.94 minutes (20 minutes and 56 seconds and 496 millis) to get to Standard time from local mean time
	    Duration jerusalemStandardTimeOffset = Duration.ofMinutes(20)
	            .plusSeconds(56)
	            .plusMillis(496);

	    return moladZdt.toInstant().minus(jerusalemStandardTimeOffset);
	}

	/**
	 * Returns the earliest time of <em>Kiddush Levana</em> calculated as 3 days after the molad. This method returns the time
	 * even if it is during the day when <em>Kiddush Levana</em> can't be said. Callers of this method should consider
	 * displaying the next <em>tzais</em> if the <em>zman</em> is between <em>alos</em> and <em>tzais</em>.
	 * 
	 * @return the Date representing the moment 3 days after the molad.
	 * 
	 * @see com.kosherjava.zmanim.ComprehensiveZmanimCalendar#getTchilasZmanKidushLevana3Days()
	 * @see com.kosherjava.zmanim.ComprehensiveZmanimCalendar#getTchilasZmanKidushLevana3Days(Instant, Instant)
	 */
	public Instant getTchilasZmanKidushLevana3Days() {
	    return getMoladAsInstant().plus(Duration.ofHours(72)); // 3 days after the molad
	}

	/**
	 * Returns the earliest time of <em>Kiddush Levana</em> calculated as 7 days after the <em>molad</em> as mentioned
	 * by the <a href="http://en.wikipedia.org/wiki/Yosef_Karo">Mechaber</a>. See the <a
	 * href="http://en.wikipedia.org/wiki/Yoel_Sirkis">Bach's</a> opinion on this time. This method returns the time
	 * even if it is during the day when <em>Kiddush Levana</em> can't be said. Callers of this method should consider
	 * displaying the next <em>tzais</em> if the <em>zman</em> is between <em>alos</em> and <em>tzais</em>.
	 * 
	 * @return the Date representing the moment 7 days after the molad.
	 * 
	 * @see com.kosherjava.zmanim.ComprehensiveZmanimCalendar#getTchilasZmanKidushLevana7Days()
	 * @see com.kosherjava.zmanim.ComprehensiveZmanimCalendar#getTchilasZmanKidushLevana7Days(Instant, Instant)
	 */
	public Instant getTchilasZmanKidushLevana7Days() {
	    return getMoladAsInstant().plus(Duration.ofHours(168)); // 7 days after the molad
	}

	/**
	 * Returns the latest time of Kiddush Levana according to the <a
	 * href="http://en.wikipedia.org/wiki/Yaakov_ben_Moshe_Levi_Moelin">Maharil's</a> opinion that it is calculated as
	 * halfway between <em>molad</em> and <em>molad</em>. This adds half the 29 days, 12 hours and 793 <em>chalakim</em>
	 * time between <em>molad</em> and <em>molad</em> (14 days, 18 hours, 22 minutes and 666 milliseconds) to the month's
	 * <em>molad</em>. This method returns the time even if it is during the day when <em>Kiddush Levana</em> can't be
	 * recited. Callers of this method should consider displaying <em>alos</em> before this time if the <em>zman</em> is
	 * between <em>alos</em> and <em>tzais</em>.
	 * 
	 * @return the Date representing the moment halfway between <em>molad</em> and <em>molad</em>.
	 * 
	 * @see #getSofZmanKidushLevana15Days()
	 * @see com.kosherjava.zmanim.ComprehensiveZmanimCalendar#getSofZmanKidushLevanaBetweenMoldos()
	 * @see com.kosherjava.zmanim.ComprehensiveZmanimCalendar#getSofZmanKidushLevanaBetweenMoldos(Instant, Instant)
	 */
	public Instant getSofZmanKidushLevanaBetweenMoldos() {
	    Instant molad = getMoladAsInstant();

	    // Duration for half of the lunar month:
	    // 14 days, 18 hours, 22 minutes, 1 second, 666 milliseconds
	    Duration halfLunarMonth = Duration.ofDays(14)
	            .plusHours(18)
	            .plusMinutes(22)
	            .plusSeconds(1)
	            .plusMillis(666);

	    return molad.plus(halfLunarMonth);
	}

	/**
	 * Returns the latest time of <em>Kiddush Levana</em> calculated as 15 days after the <em>molad.</em> This is the
	 * opinion brought down in the Shulchan Aruch (Orach Chaim 426). It should be noted that some opinions hold that
	 * the <a href="http://en.wikipedia.org/wiki/Moses_Isserles">Rema</a> who brings down the <a
	 * href="http://en.wikipedia.org/wiki/Yaakov_ben_Moshe_Levi_Moelin">Maharil's</a> opinion of calculating it as
	 * {@link #getSofZmanKidushLevanaBetweenMoldos() half way between <em>molad</em> and <em>molad</em>} is of the
	 * opinion of the Mechaber as well. Also see the Aruch Hashulchan. For additional details on the subject, See Rabbi
	 * Dovid Heber's very detailed writeup in Siman Daled (chapter 4) of <a
	 * href="http://www.worldcat.org/oclc/461326125">Shaarei Zmanim</a>. This method returns the time even if it is during
	 * the day when <em>Kiddush Levana</em> can't be said. Callers of this method should consider displaying <em>alos</em>
	 * before this time if the <em>zman</em> is between <em>alos</em> and <em>tzais</em>.
	 * 
	 * @return the Date representing the moment 15 days after the <em>molad</em>.
	 * @see #getSofZmanKidushLevanaBetweenMoldos()
	 * @see com.kosherjava.zmanim.ComprehensiveZmanimCalendar#getSofZmanKidushLevana15Days()
	 * @see com.kosherjava.zmanim.ComprehensiveZmanimCalendar#getSofZmanKidushLevana15Days(Instant, Instant)
	 */
	public Instant getSofZmanKidushLevana15Days() {
	    return getMoladAsInstant().plus(Duration.ofHours(24 * 15));
	}

	/**
	 * Returns the <em>Daf Yomi (Bavli)</em> for the date that the calendar is set to. See the
	 * {@link HebrewDateFormatter#formatDafYomiBavli(Daf)} for the ability to format the <em>daf</em> in
	 * Hebrew or transliterated <em>masechta</em> names.
	 * 
	 * @return the daf as a {@link Daf}
	 */
	public Daf getDafYomiBavli() {
		return YomiCalculator.getDafYomiBavli(this);
	}
	/**
	 * Returns the <em>Daf Yomi (Yerushalmi)</em> for the date that the calendar is set to. See the
	 * {@link HebrewDateFormatter#formatDafYomiYerushalmi(Daf)} for the ability to format the <em>daf</em>
	 * in Hebrew or transliterated <em>masechta</em> names.
	 *
	 * @return the daf as a {@link Daf}
	 */
	public Daf getDafYomiYerushalmi() {
		return YerushalmiYomiCalculator.getDafYomiYerushalmi(this);
	}
	
	/**
	 * Returns the elapsed days since <em>Tekufas Tishrei</em>. This uses <em>Tekufas Shmuel</em> (identical to the <a href=
	 * "https://en.wikipedia.org/wiki/Julian_year_(astronomy)">Julian Year</a> with a solar year length of 365.25 days).
	 * The notation used below is D = days, H = hours and C = chalakim. <em><a href="https://en.wikipedia.org/wiki/Molad"
	 * >Molad</a> BaHaRad</em> was 2D,5H,204C or 5H,204C from the start of <em>Rosh Hashana</em> year 1. For <em>molad
	 * Nissan</em> add 177D, 4H and 438C (6 * 29D, 12H and 793C), or 177D,9H,642C after <em>Rosh Hashana</em> year 1.
	 * <em>Tekufas Nissan</em> was 7D, 9H and 642C before <em>molad Nissan</em> according to the Rambam, or 170D, 0H and
	 * 0C after <em>Rosh Hashana</em> year 1. <em>Tekufas Tishrei</em> was 182D and 3H (365.25 / 2) before <em>tekufas
	 * Nissan</em>, or 12D and 15H before <em>Rosh Hashana</em> of year 1. Outside of Israel we start reciting <em>Tal
	 * Umatar</em> in <em>Birkas Hashanim</em> from 60 days after <em>tekufas Tishrei</em>. The 60 days include the day of
	 * the <em>tekufah</em> and the day we start reciting <em>Tal Umatar</em>. 60 days from the tekufah == 47D and 9H
	 * from <em>Rosh Hashana</em> year 1.
	 * 
	 * @return the number of elapsed days since <em>tekufas Tishrei</em>.
	 * 
	 * @see com.kosherjava.zmanim.hebrewcalendar.TefilaRules#isVeseinTalUmatarStartDate(JewishCalendar)
	 * @see com.kosherjava.zmanim.hebrewcalendar.TefilaRules#isVeseinTalUmatarStartingTonight(JewishCalendar)
	 * @see com.kosherjava.zmanim.hebrewcalendar.TefilaRules#isYaalehVeyavoRecited(JewishCalendar)
	 * @see #getTekufa()
	 * @see #getTekufaAsInstant(boolean)
	 */
	public int getTekufasTishreiElapsedDays() {
		// Days since Rosh Hashana year 1. Add 1/2 day as the first tekufas tishrei was 9 hours into the day. This allows all
		// 4 years of the secular leap year cycle to share 47 days. Truncate 47D and 9H to 47D for simplicity.
		double days = getJewishCalendarElapsedDays(getJewishYear()) + (getDaysSinceStartOfJewishYear()-1) + 0.5;
		// days of completed solar years
		double solar = (getJewishYear() - 1) * 365.25;
		return (int) Math.floor(days - solar);
	}

	/**
	 * Calculates the hours for when the <a href="https://en.wikipedia.org/wiki/Tekufah"><em>Tekufa</em></a> (season) changes.
	 * There are 4 <em>tekufos</em> a year: Nissan/Spring, Tammuz/Summer, Tishri/Fall, and Teves/Winter. This calculation is
	 * according to <a href="https://en.wikipedia.org/wiki/Samuel_of_Nehardea">Shmuel</a> in <a href=
	 * "https://hebrewbooks.org/shas.aspx?mesechta=3&daf=56">Eruvin 56a</a>, which is a more rounded up version of <a href=
	 * "https://en.wikipedia.org/wiki/Adda_bar_Ahavah">Rav Adda's</a> calculation. This calculation follows the Levush in the end of Siman 428,
	 * who writes that the hours to calculate the tekufa are based on regular clock hours and not proportional hours, and that the time
	 * for the tekufa are based on 6 hours after the previous day's Midday. The <a href=
	 * "https://en.wikipedia.org/wiki/Moses_Isserles">Rama</a> writes in <a href=
	 * "https://hebrewbooks.org/pdfpager.aspx?req=67715&st=&pgnum=218">Yoreh De'ah 116:5</a> that one should not drink water during
	 * the <em>tekufa</em> change. <a href="https://en.wikipedia.org/wiki/Ovadia_Yosef">Rabbi Ovadia Yosef</a> (Halichot Olam,
	 * Chelek 7, Page 183) recommends to abstain from drinking water for a range of 1 hour (30 minutes before and after the
	 * <em>tekufa</em> event).
	 *
	 * @return the number of hours into the Hebrew day that the <em>tekufa</em> (season) change takes place as a {code Double}, or
	 *         {@code null} if the <em>tekufa</em> does not occur on current day. For example: 19.5 would mean that the
	 *         <em>tekufa</em> occurs 19 hours and a half into the Hebrew date, or 13 and a half hours (-6 hours) into the Gregorian
	 *         date.
	 */
	private Double getTekufa() {
		double INITIAL_TEKUFA_OFFSET = 12.625;  // the number of days Tekufas Tishrei occurs before JEWISH_EPOCH

		double days = getJewishCalendarElapsedDays(getJewishYear()) + getDaysSinceStartOfJewishYear() + INITIAL_TEKUFA_OFFSET - 1;  // total days since first Tekufas Tishrei event

		double solarDaysElapsed = days % 365.25;  // total days elapsed since the start of solar year
		double tekufaDaysElapsed = solarDaysElapsed % 91.3125;  // the number of days that have passed since a tekufa event
		if (tekufaDaysElapsed > 0 && tekufaDaysElapsed <= 1) {  // if the tekufa happens in the upcoming 24 hours
			return ((1.0 - tekufaDaysElapsed) * 24.0) % 24;// rationalize the tekufa event to number of hours since start of jewish day
		} else {
			return null;
		}
	}

	/**
	 * Returns an {@code Instant} if the current day has a <a href="https://en.wikipedia.org/wiki/Tekufah"><em>Tekufa</em></a>
	 * (season) change. The {@code Instant} will contain the time that the <em>tekufa</em> (season) is arriving. If this method is
	 * called on a day without a <em>tekufa</em> change, it will return a {@code null}. The default implementation of this method
	 * will return the <em>tekufa</em> change according to the calculations of the <a href="https://zmanim.online/">Luach Itim
	 * Lebinah</a> following <a href="https://en.wikipedia.org/wiki/Yechiel_Michel_Tucazinsky">Rabbi Yechiel Michel Tucazinsky</a>.
	 * However, there is also the opinion of <a href=
	 * "https://he.wikipedia.org/wiki/%D7%99%D7%95%D7%A0%D7%94_%D7%9E%D7%A8%D7%A6%D7%91%D7%9A">Rabbi Yonah Merzbach</a>, who
	 * calculates the <em>tekufa</em> based on Local Mean Time (LMT) in Israel which causes a ~21-minute difference. It should be
	 * noted that this method only covers two opinions of how to calculate the tekufa (based on 6 hours after Midday of the day
	 * before the tekufa). The <a href="https://en.wikipedia.org/wiki/Asher_ben_Jehiel">Rosh</a> (Tosafos HaRosh <a href=
	 * "https://www.sefaria.org/Tosafot_HaRosh_on_Berakhot.3b.6?lang=he">Berachos 3b</a>) is of the opinion that the calculation
	 * starts at sunset and to use proportional hours. While the <a href="https://en.wikipedia.org/wiki/Simeon_ben_Zemah_Duran"
	 * >Tashbetz</a> (Shut Tashbetz <a href="https://hebrewbooks.org/pdfpager.aspx?req=1381&st=&pgnum=91">Chelek 1, Siman 109</a>)
	 * is also of the opinion that the calculation starts at sunset, however, his opinion is to use regular hours.
	 * @param useLocalMeanTime if true, removes ~21 minutes from the time of the <em>tekufa</em> calculated by Rabbi Yechiel Michel
	 *         Tucazinsky, and will follow the opinion of Rabbi Yonah Merzbach.
	 * @return an Instant with the time that the <em>tekufa</em> (season) changes or a {@code null} on a day with no <em>tekufa</em>
	 *         change.
	 * @see #getTekufa()
	 */
	public Instant getTekufaAsInstant(boolean useLocalMeanTime) {
		Double hours = getTekufa();
		if (hours == null) {
			return null;
		}
		// The tekufa Date must be generated using standard time. Using "Asia/Jerusalem" timezone will result in the time being
		// incorrectly off by an hour in the summer due to DST. Proper adjustment for the actual time in DST will be done by the
		// formatter class used to display the Instant.
		ZoneId yerushalayimStandardTZ = ZoneId.of("GMT+2");

		hours -= 6; // minus 6 hours because the hebrew date starts at sunset which is at 6PM

		LocalDate tekufaDate = getLocalDate();
		if (hours < 0) {
			hours += 24;
			tekufaDate = tekufaDate.minusDays(1);
		}

		int minutes = (int) ((hours - hours.intValue()) * 60);

		LocalTime time = LocalTime.of(hours.intValue(), minutes);
		ZonedDateTime tekufaZDT = ZonedDateTime.of(tekufaDate, time, yerushalayimStandardTZ);

		// Har Habayis at a longitude of 35.2354 offset vs longitude 35 in standard time, so we subtract the time difference
	    // of 20.94 minutes (20 minutes and 56 seconds and 496 millis) to get to Standard time from local mean time
		if (useLocalMeanTime) {
			Duration jerusalemStandardTimeOffset = Duration.ofMinutes(20)
					.plusSeconds(56)
					.plusMillis(496);
			return tekufaZDT.minus(jerusalemStandardTimeOffset).toInstant();
		} else {
			return tekufaZDT.toInstant();
		}
	}
	
	/**
	 * Returns true if the current day is <em>Isru Chag</em>. The method returns true for the day following <em>Pesach</em>
	 * <em>Shavuos</em> and <em>Succos</em>. It utilizes {@see #getInIsrael()} to return the proper date.
	 * 
	 * @return true if the current day is <em>Isru Chag</em>. The method returns true for the day following <em>Pesach</em>
	 * <em>Shavuos</em> and <em>Succos</em>. It utilizes {@see #getInIsrael()} to return the proper date.
	 */
	public boolean isIsruChag() {
		int holidayIndex = getYomTovIndex();
		return holidayIndex == ISRU_CHAG;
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
		JewishCalendar jewishCalendar = (JewishCalendar) object;
		return getAbsDate() == jewishCalendar.getAbsDate() && getInIsrael() == jewishCalendar.getInIsrael();
	}

	/**
	 * Overrides {@link Object#hashCode()}.
	 * @see Object#hashCode()
	 */
	public int hashCode() {
        int result = Integer.hashCode(getAbsDate());
        result = 31 * result + Boolean.hashCode(getInIsrael());
        return result;
	}
}
