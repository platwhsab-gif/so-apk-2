package com.b4a.manamsoftware.PersianDate;

import anywheresoftware.b4a.BA;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import okhttp3.internal.http.StatusLine;
import org.apache.commons.net.ftp.FTPReply;

@BA.ShortName("ManamPersianDate")
/* loaded from: classes.dex */
public class ManamPersianDate {
    private int JDN;
    private int day;
    private int gD;
    private int gDay;
    private int gM;
    private int gMonth;
    private int gY;
    private int gYear;
    private int irDay;
    private int irMonth;
    private int irYear;
    private int jD;
    private int jM;
    private int jY;
    private int juDay;
    private int juMonth;
    private int juYear;
    private int leap;
    private int march;
    private int month;
    private int year;

    public ManamPersianDate() {
        Calendar calendar = new GregorianCalendar();
        setGregorianDate(calendar.get(1), calendar.get(2) + 1, calendar.get(5));
    }

    public ManamPersianDate(int year, int month, int day) {
        setGregorianDate(year, month, day);
    }

    static double gmod(double n, double m) {
        return ((n % m) + m) % m;
    }

    static double[] kuwaiticalendar(boolean adjust) {
        int adj;
        Calendar today = Calendar.getInstance();
        if (adjust) {
            adj = 0;
        } else {
            adj = 1;
        }
        if (adjust) {
            int adjustmili = 86400000 * adj;
            long todaymili = today.getTimeInMillis() + adjustmili;
            today.setTimeInMillis(todaymili);
        }
        double day = today.get(5);
        double month = today.get(2);
        double year = today.get(1);
        double m = month + 1.0d;
        double y = year;
        if (m < 3.0d) {
            y -= 1.0d;
            m += 12.0d;
        }
        double a = Math.floor(y / 100.0d);
        double b = (2.0d - a) + Math.floor(a / 4.0d);
        if (y < 1583.0d) {
            b = 0.0d;
        }
        if (y == 1582.0d) {
            if (m > 10.0d) {
                b = -10.0d;
            }
            if (m == 10.0d) {
                b = 0.0d;
                if (day > 4.0d) {
                    b = -10.0d;
                }
            }
        }
        double jd = (((Math.floor(365.25d * (4716.0d + y)) + Math.floor(30.6001d * (1.0d + m))) + day) + b) - 1524.0d;
        double b2 = 0.0d;
        if (jd > 2299160.0d) {
            double a2 = Math.floor((jd - 1867216.25d) / 36524.25d);
            b2 = (1.0d + a2) - Math.floor(a2 / 4.0d);
        }
        double bb = jd + b2 + 1524.0d;
        double cc = Math.floor((bb - 122.1d) / 365.25d);
        double dd = Math.floor(365.25d * cc);
        double ee = Math.floor((bb - dd) / 30.6001d);
        double day2 = (bb - dd) - Math.floor(30.6001d * ee);
        double month2 = ee - 1.0d;
        if (ee > 13.0d) {
            cc += 1.0d;
            month2 = ee - 13.0d;
        }
        double year2 = cc - 4716.0d;
        double wd = gmod(1.0d + jd, 7.0d) + 1.0d;
        double z = jd - 1948084.0d;
        double cyc = Math.floor(z / 10631.0d);
        double z2 = z - (10631.0d * cyc);
        double j = Math.floor((z2 - 0.1335d) / 354.3666666666667d);
        double iy = (30.0d * cyc) + j;
        double z3 = z2 - Math.floor((j * 354.3666666666667d) + 0.1335d);
        double im = Math.floor((28.5001d + z3) / 29.5d);
        if (im == 13.0d) {
            im = 12.0d;
        }
        double id = z3 - Math.floor((29.5001d * im) - 29.0d);
        double[] myRes = {day2, month2 - 1.0d, year2, jd - 1.0d, wd - 1.0d, id, im - 1.0d, iy};
        return myRes;
    }

    public String getIslamicShortDate() {
        String[] iMonthNames = {"Muharram", "Safar", "Rabi'ul Awwal", "Rabi'ul Akhir", "Jumadal Ula", "Jumadal Akhira", "Rajab", "Sha'ban", "Ramadan", "Shawwal", "Dhul Qa'ada", "Dhul Hijja"};
        double[] iDate = kuwaiticalendar(true);
        String nMah = iMonthNames[(int) iDate[6]];
        int Rooz = nMah == "Muharram" ? ((int) iDate[5]) - 2 : 0;
        if (nMah == "Safar") {
            Rooz = ((int) iDate[5]) - 1;
        }
        if (nMah == "Rabi'ul Awwal") {
            Rooz = ((int) iDate[5]) - 2;
        }
        if (nMah == "Rabi'ul Akhir") {
            Rooz = ((int) iDate[5]) - 1;
        }
        if (nMah == "Jumadal Ula") {
            Rooz = ((int) iDate[5]) - 1;
        }
        if (nMah == "Jumadal Akhira") {
            Rooz = (int) iDate[5];
        }
        if (nMah == "Rajab") {
            Rooz = ((int) iDate[5]) - 1;
        }
        if (nMah == "Sha'ban") {
            Rooz = (int) iDate[5];
        }
        if (nMah == "Ramadan") {
            Rooz = ((int) iDate[5]) - 1;
        }
        if (nMah == "Shawwal") {
            Rooz = ((int) iDate[5]) - 1;
        }
        if (nMah == "Dhul Qa'ada") {
            Rooz = ((int) iDate[5]) - 2;
        }
        if (nMah == "Dhul Hijja") {
            Rooz = ((int) iDate[5]) - 1;
        }
        return String.format("%04d/%02d/%02d", Integer.valueOf((int) iDate[7]), Integer.valueOf((int) iDate[6]), Integer.valueOf(Rooz));
    }

    public int getIslamicDay() {
        String[] iMonthNames = {"Muharram", "Safar", "Rabi'ul Awwal", "Rabi'ul Akhir", "Jumadal Ula", "Jumadal Akhira", "Rajab", "Sha'ban", "Ramadan", "Shawwal", "Dhul Qa'ada", "Dhul Hijja"};
        double[] iDate = kuwaiticalendar(true);
        String nMah = iMonthNames[(int) iDate[6]];
        int Rooz = nMah == "Muharram" ? ((int) iDate[5]) - 2 : 0;
        if (nMah == "Safar") {
            Rooz = ((int) iDate[5]) - 1;
        }
        if (nMah == "Rabi'ul Awwal") {
            Rooz = ((int) iDate[5]) - 2;
        }
        if (nMah == "Rabi'ul Akhir") {
            Rooz = ((int) iDate[5]) - 1;
        }
        if (nMah == "Jumadal Ula") {
            Rooz = ((int) iDate[5]) - 1;
        }
        if (nMah == "Jumadal Akhira") {
            Rooz = (int) iDate[5];
        }
        if (nMah == "Rajab") {
            Rooz = ((int) iDate[5]) - 1;
        }
        if (nMah == "Sha'ban") {
            Rooz = (int) iDate[5];
        }
        if (nMah == "Ramadan") {
            Rooz = ((int) iDate[5]) - 1;
        }
        if (nMah == "Shawwal") {
            Rooz = ((int) iDate[5]) - 1;
        }
        if (nMah == "Dhul Qa'ada") {
            Rooz = ((int) iDate[5]) - 2;
        }
        if (nMah == "Dhul Hijja") {
            int Rooz2 = ((int) iDate[5]) - 1;
            return Rooz2;
        }
        return Rooz;
    }

    public int getDaysOfYear() {
        return IsLeap(getPersianYear()) ? 366 : 365;
    }

    public int getDaysRemain() {
        int totalDays = IsLeap(getPersianYear()) ? 366 : 365;
        return totalDays - getDayOfYear();
    }

    public int getDayOfYear() {
        Calendar calendar = Calendar.getInstance();
        int dayOfYear = calendar.get(6);
        return dayOfYear;
    }

    public int getIslamicMonth() {
        String[] iMonthNames = {"Muharram", "Safar", "Rabi'ul Awwal", "Rabi'ul Akhir", "Jumadal Ula", "Jumadal Akhira", "Rajab", "Sha'ban", "Ramadan", "Shawwal", "Dhul Qa'ada", "Dhul Hijja"};
        double[] iDate = kuwaiticalendar(true);
        String nMah = iMonthNames[(int) iDate[6]];
        if (nMah == "Muharram") {
            int Rooz = ((int) iDate[5]) - 2;
        }
        if (nMah == "Safar") {
            int Rooz2 = ((int) iDate[5]) - 1;
        }
        if (nMah == "Rabi'ul Awwal") {
            int Rooz3 = ((int) iDate[5]) - 2;
        }
        if (nMah == "Rabi'ul Akhir") {
            int Rooz4 = ((int) iDate[5]) - 1;
        }
        if (nMah == "Jumadal Ula") {
            int Rooz5 = ((int) iDate[5]) - 1;
        }
        if (nMah == "Jumadal Akhira") {
        }
        if (nMah == "Rajab") {
            int Rooz6 = ((int) iDate[5]) - 1;
        }
        if (nMah == "Sha'ban") {
        }
        if (nMah == "Ramadan") {
            int Rooz7 = ((int) iDate[5]) - 1;
        }
        if (nMah == "Shawwal") {
            int Rooz8 = ((int) iDate[5]) - 1;
        }
        if (nMah == "Dhul Qa'ada") {
            int Rooz9 = ((int) iDate[5]) - 2;
        }
        if (nMah == "Dhul Hijja") {
            int Rooz10 = ((int) iDate[5]) - 1;
        }
        return (int) iDate[6];
    }

    public String getIslamicLongDate() {
        String[] wdNames = {"Ahad", "Ithnin", "Thulatha", "Arbaa", "Khams", "Jumuah", "Sabt"};
        String[] iMonthNames = {"Muharram", "Safar", "Rabi'ul Awwal", "Rabi'ul Akhir", "Jumadal Ula", "Jumadal Akhira", "Rajab", "Sha'ban", "Ramadan", "Shawwal", "Dhul Qa'ada", "Dhul Hijja"};
        double[] iDate = kuwaiticalendar(true);
        int Rooz = 0;
        String nMah = iMonthNames[(int) iDate[6]];
        String Mah = "";
        if (nMah == "Muharram") {
            Rooz = ((int) iDate[5]) - 2;
            Mah = "محرم";
        }
        if (nMah == "Safar") {
            Rooz = ((int) iDate[5]) - 1;
            Mah = "صفر";
        }
        if (nMah == "Rabi'ul Awwal") {
            Rooz = ((int) iDate[5]) - 2;
            Mah = "ربیع الاول";
        }
        if (nMah == "Rabi'ul Akhir") {
            Rooz = ((int) iDate[5]) - 1;
            Mah = "ربیع الثانی";
        }
        if (nMah == "Jumadal Ula") {
            Rooz = ((int) iDate[5]) - 1;
            Mah = "جمادی الاول";
        }
        if (nMah == "Jumadal Akhira") {
            Rooz = (int) iDate[5];
            Mah = "جمادی الثانی";
        }
        if (nMah == "Rajab") {
            Rooz = ((int) iDate[5]) - 1;
            Mah = "رجب";
        }
        if (nMah == "Sha'ban") {
            Rooz = (int) iDate[5];
            Mah = "شعبان";
        }
        if (nMah == "Ramadan") {
            Rooz = ((int) iDate[5]) - 1;
            Mah = "رمضان";
        }
        if (nMah == "Shawwal") {
            Rooz = ((int) iDate[5]) - 1;
            Mah = "شوال";
        }
        if (nMah == "Dhul Qa'ada") {
            Rooz = ((int) iDate[5]) - 2;
            Mah = "ذیقعده";
        }
        if (nMah == "Dhul Hijja") {
            Rooz = ((int) iDate[5]) - 1;
            Mah = "ذیحجه";
        }
        String Rozname = wdNames[(int) iDate[4]] == "Ahad" ? "الاحد" : "";
        if (wdNames[(int) iDate[4]] == "Ithnin") {
            Rozname = "الاثنین";
        }
        if (wdNames[(int) iDate[4]] == "Thulatha") {
            Rozname = "الثلاثاء";
        }
        if (wdNames[(int) iDate[4]] == "Arbaa") {
            Rozname = "الاربعاء";
        }
        if (wdNames[(int) iDate[4]] == "Khams") {
            Rozname = "الخمیس";
        }
        if (wdNames[(int) iDate[4]] == "Jumuah") {
            Rozname = "الجمعه";
        }
        if (wdNames[(int) iDate[4]] == "Sabt") {
            Rozname = "السبت";
        }
        return String.valueOf(Rozname) + " , " + Rooz + " " + Mah + " " + ((int) iDate[7]);
    }

    public String AddDaysToGregorianDate(String GregorianDate, int days) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd");
        Calendar c = Calendar.getInstance();
        c.setTime(sdf.parse(GregorianDate));
        c.add(5, days);
        String dt = sdf.format(c.getTime());
        return dt;
    }

    public String AddDaysToPersianDate(String PersianDate, int days) throws ParseException {
        String[] parts = PersianDate.split("/");
        String sal = parts[0];
        String mah = parts[1];
        String Rooz = parts[2];
        int jd = Jal2JD(Integer.parseInt(sal), Integer.parseInt(mah), Integer.parseInt(Rooz));
        JD2JG(jd, 0);
        String dt = String.valueOf(this.gY) + "/" + this.gM + "/" + this.gD;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd");
        Calendar c = Calendar.getInstance();
        c.setTime(sdf.parse(dt));
        c.add(5, days);
        String dt2 = sdf.format(c.getTime());
        String[] persian = dt2.split("/");
        String pDate = GregorianToPersian(Integer.parseInt(persian[0]), Integer.parseInt(persian[1]), Integer.parseInt(persian[2]));
        return pDate;
    }

    public int getPersianYear() {
        return this.irYear;
    }

    private void setGregorianDate(int year, int month, int day) {
        this.gYear = year;
        this.gMonth = month;
        this.gDay = day;
        this.JDN = gregorianDateToJDN(year, month, day);
        JDNToIranian();
        JDNToJulian();
        JDNToGregorian();
    }

    public int getPersianMonth() {
        return this.irMonth;
    }

    public String About() {
        return "♥ Manam Persian Date Ver 1.6 ♥ \n_________________________________ \n \nDeveloper : Ali Dakhilzadeh \n\n► For Any Question About This Library Please Contact Me By My Personal Email : \n \nalimanam@gmail.com \n\n Enjoy from your life  ☺ \n";
    }

    public String getPersianLongDate() {
        int mah = this.irMonth;
        String NameMah = mah == 1 ? "فروردین" : "";
        if (mah == 2) {
            NameMah = "اردیبهشت";
        }
        if (mah == 3) {
            NameMah = "خرداد";
        }
        if (mah == 4) {
            NameMah = "تیر";
        }
        if (mah == 5) {
            NameMah = "مرداد";
        }
        if (mah == 6) {
            NameMah = "شهریور";
        }
        if (mah == 7) {
            NameMah = "مهر";
        }
        if (mah == 8) {
            NameMah = "آبان";
        }
        if (mah == 9) {
            NameMah = "آذر";
        }
        if (mah == 10) {
            NameMah = "دی";
        }
        if (mah == 11) {
            NameMah = "بهمن";
        }
        if (mah == 12) {
            NameMah = "اسفند";
        }
        return String.valueOf(getPersianDayName()) + ' ' + this.irDay + ' ' + NameMah + ' ' + getPersianYear();
    }

    public String getPersianMonthName() {
        int mah = this.irMonth;
        String NameMah = mah == 1 ? "فروردین" : "";
        if (mah == 2) {
            NameMah = "اردیبهشت";
        }
        if (mah == 3) {
            NameMah = "خرداد";
        }
        if (mah == 4) {
            NameMah = "تیر";
        }
        if (mah == 5) {
            NameMah = "مرداد";
        }
        if (mah == 6) {
            NameMah = "شهریور";
        }
        if (mah == 7) {
            NameMah = "مهر";
        }
        if (mah == 8) {
            NameMah = "آبان";
        }
        if (mah == 9) {
            NameMah = "آذر";
        }
        if (mah == 10) {
            NameMah = "دی";
        }
        if (mah == 11) {
            NameMah = "بهمن";
        }
        return mah == 12 ? "اسفند" : NameMah;
    }

    public String getGregorianDayName() {
        String[] weekDayStr = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
        return weekDayStr[getDayOfWeek()];
    }

    public int getIslamicYear() {
        double[] iDate = kuwaiticalendar(true);
        return (int) iDate[7];
    }

    public String getIslamicDayName() {
        String[] wdNames = {"Ahad", "Ithnin", "Thulatha", "Arbaa", "Khams", "Jumuah", "Sabt"};
        double[] iDate = kuwaiticalendar(true);
        String Rozname = wdNames[(int) iDate[4]] == "Ahad" ? "الاحد" : "";
        if (wdNames[(int) iDate[4]] == "Ithnin") {
            Rozname = "الاثنین";
        }
        if (wdNames[(int) iDate[4]] == "Thulatha") {
            Rozname = "الثلاثاء";
        }
        if (wdNames[(int) iDate[4]] == "Arbaa") {
            Rozname = "الاربعاء";
        }
        if (wdNames[(int) iDate[4]] == "Khams") {
            Rozname = "الخمیس";
        }
        if (wdNames[(int) iDate[4]] == "Jumuah") {
            Rozname = "الجمعه";
        }
        return wdNames[(int) iDate[4]] == "Sabt" ? "السبت" : Rozname;
    }

    public String getIslamicMonthName() {
        String[] iMonthNames = {"Muharram", "Safar", "Rabi'ul Awwal", "Rabi'ul Akhir", "Jumadal Ula", "Jumadal Akhira", "Rajab", "Sha'ban", "Ramadan", "Shawwal", "Dhul Qa'ada", "Dhul Hijja"};
        double[] iDate = kuwaiticalendar(true);
        String nMah = iMonthNames[(int) iDate[6]];
        String Mah = nMah == "Muharram" ? "محرم" : "";
        if (nMah == "Safar") {
            Mah = "صفر";
        }
        if (nMah == "Rabi'ul Awwal") {
            Mah = "ربیع الاول";
        }
        if (nMah == "Rabi'ul Akhir") {
            Mah = "ربیع الثانی";
        }
        if (nMah == "Jumadal Ula") {
            Mah = "جمادی الاول";
        }
        if (nMah == "Jumadal Akhira") {
            Mah = "جمادی الثانی";
        }
        if (nMah == "Rajab") {
            Mah = "رجب";
        }
        if (nMah == "Sha'ban") {
            Mah = "شعبان";
        }
        if (nMah == "Ramadan") {
            Mah = "رمضان";
        }
        if (nMah == "Shawwal") {
            Mah = "شوال";
        }
        if (nMah == "Dhul Qa'ada") {
            Mah = "ذیقعده";
        }
        return nMah == "Dhul Hijja" ? "ذیحجه" : Mah;
    }

    public String getGregorianMonthNameFarsi() {
        int gm = this.gMonth;
        String ret = gm == 1 ? "ژانویه" : "";
        if (gm == 2) {
            ret = "فوریه";
        }
        if (gm == 3) {
            ret = "مارس";
        }
        if (gm == 4) {
            ret = "آوریل";
        }
        if (gm == 5) {
            ret = "مه";
        }
        if (gm == 6) {
            ret = "ژوئن";
        }
        if (gm == 7) {
            ret = "ژوئیه";
        }
        if (gm == 8) {
            ret = "آگوست";
        }
        if (gm == 9) {
            ret = "سپتامبر";
        }
        if (gm == 10) {
            ret = "اکتبر";
        }
        if (gm == 11) {
            ret = "نوامبر";
        }
        return gm == 12 ? "دسامبر" : ret;
    }

    public String getGregorianMonthNameLatin() {
        int gm = this.gMonth;
        String ret = gm == 1 ? "January" : "";
        if (gm == 2) {
            ret = "February";
        }
        if (gm == 3) {
            ret = "March";
        }
        if (gm == 4) {
            ret = "April";
        }
        if (gm == 5) {
            ret = "May";
        }
        if (gm == 6) {
            ret = "June";
        }
        if (gm == 7) {
            ret = "July";
        }
        if (gm == 8) {
            ret = "August";
        }
        if (gm == 9) {
            ret = "September";
        }
        if (gm == 10) {
            ret = "October";
        }
        if (gm == 11) {
            ret = "November";
        }
        return gm == 12 ? "December" : ret;
    }

    private static long daysBetween(Calendar startDate, Calendar endDate) {
        Calendar date = (Calendar) startDate.clone();
        long daysBetween = 0;
        while (date.before(endDate)) {
            date.add(5, 1);
            daysBetween++;
        }
        return daysBetween;
    }

    public long CalculateDaysBetween(String startDate, String endDate) {
        Date sDate = new Date(startDate);
        Date eDate = new Date(endDate);
        Calendar cal3 = Calendar.getInstance();
        cal3.setTime(sDate);
        Calendar cal4 = Calendar.getInstance();
        cal4.setTime(eDate);
        return daysBetween(cal3, cal4);
    }

    public int getPersianDay() {
        return this.irDay;
    }

    public String getGregorianYear() {
        return String.format("%04d", Integer.valueOf(this.gYear));
    }

    public int getGregorianMonth() {
        return this.gMonth;
    }

    public int getGregorianDay() {
        return this.gDay;
    }

    public String getJulianYear() {
        return String.format("%04d", Integer.valueOf(this.juYear));
    }

    public String getJulianMonth() {
        return String.format("%02d", Integer.valueOf(this.juMonth));
    }

    public int getJulianDay() {
        return this.juDay;
    }

    public String getPersianShortDate() {
        return String.format("%04d/%02d/%02d", Integer.valueOf(this.irYear), Integer.valueOf(this.irMonth), Integer.valueOf(this.irDay));
    }

    public String getGregorianDate() {
        return String.format("%04d/%02d/%02d", Integer.valueOf(this.gYear), Integer.valueOf(this.gMonth), Integer.valueOf(this.gDay));
    }

    public String getJulianDate() {
        return String.format("%04d/%02d/%02d", Integer.valueOf(this.juYear), Integer.valueOf(this.juMonth), Integer.valueOf(this.juDay));
    }

    public String getPersianDayName() {
        String[] weekDayStr = {"دوشنبه", "سه شنبه", "چهارشنبه", "پنجشنبه", "جمعه", "شنبه", "یکشنبه"};
        return weekDayStr[getDayOfWeek()];
    }

    private int getDayOfWeek() {
        return this.JDN % 7;
    }

    private void IranianCalendar() {
        int jm;
        int jump;
        int[] Breaks = {-61, 9, 38, 199, FTPReply.TRANSFER_ABORTED, 686, 756, 818, 1111, 1181, 1210, 1635, 2060, 2097, 2192, 2262, 2324, 2394, 2456, 3178};
        this.gYear = this.irYear + 621;
        int leapJ = -14;
        int jp = Breaks[0];
        int j = 1;
        do {
            jm = Breaks[j];
            jump = jm - jp;
            if (this.irYear >= jm) {
                leapJ += ((jump / 33) * 8) + ((jump % 33) / 4);
                jp = jm;
            }
            j++;
            if (j >= 20) {
                break;
            }
        } while (this.irYear >= jm);
        int N = this.irYear - jp;
        int leapJ2 = leapJ + ((N / 33) * 8) + (((N % 33) + 3) / 4);
        if (jump % 33 == 4 && jump - N == 4) {
            leapJ2++;
        }
        int leapG = ((this.gYear / 4) - ((((this.gYear / 100) + 1) * 3) / 4)) - 150;
        this.march = (leapJ2 + 20) - leapG;
        if (jump - N < 6) {
            N = (N - jump) + (((jump + 4) / 33) * 33);
        }
        this.leap = (((N + 1) % 33) - 1) % 4;
        if (this.leap == -1) {
            this.leap = 4;
        }
    }

    private void JDNToIranian() {
        int k;
        JDNToGregorian();
        this.irYear = this.gYear - 621;
        IranianCalendar();
        int JDN1F = gregorianDateToJDN(this.gYear, 3, this.march);
        int k2 = this.JDN - JDN1F;
        if (k2 >= 0) {
            if (k2 <= 185) {
                this.irMonth = (k2 / 31) + 1;
                this.irDay = (k2 % 31) + 1;
                return;
            }
            k = k2 - 186;
        } else {
            this.irYear--;
            k = k2 + 179;
            if (this.leap == 1) {
                k++;
            }
        }
        this.irMonth = (k / 30) + 7;
        this.irDay = (k % 30) + 1;
    }

    private void JDNToJulian() {
        int j = (this.JDN * 4) + 139361631;
        int i = (((j % 1461) / 4) * 5) + StatusLine.HTTP_PERM_REDIRECT;
        this.juDay = ((i % 153) / 5) + 1;
        this.juMonth = ((i / 153) % 12) + 1;
        this.juYear = ((j / 1461) - 100100) + ((8 - this.juMonth) / 6);
    }

    private int gregorianDateToJDN(int year, int month, int day) {
        int jdn = ((((((((month - 8) / 6) + year) + 100100) * 1461) / 4) + (((((month + 9) % 12) * 153) + 2) / 5)) + day) - 34840408;
        return (jdn - (((((year + 100100) + ((month - 8) / 6)) / 100) * 3) / 4)) + 752;
    }

    private void JDNToGregorian() {
        int j = (this.JDN * 4) + 139361631 + (((((((this.JDN * 4) + 183187720) / 146097) * 3) / 4) * 4) - 3908);
        int i = (((j % 1461) / 4) * 5) + StatusLine.HTTP_PERM_REDIRECT;
        this.gDay = ((i % 153) / 5) + 1;
        this.gMonth = ((i / 153) % 12) + 1;
        this.gYear = ((j / 1461) - 100100) + ((8 - this.gMonth) / 6);
    }

    private int JG2JD(int year, int month, int day, int J1G0) {
        int jd = (((((((year + 4800) + ((month - 14) / 12)) * 1461) / 4) + ((((month - 2) - (((month - 14) / 12) * 12)) * 367) / 12)) - (((((year + 4900) + ((month - 14) / 12)) / 100) * 3) / 4)) + day) - 32075;
        if (J1G0 == 0) {
            return (jd - (((((100100 + year) + ((month - 8) / 6)) / 100) * 3) / 4)) + 752;
        }
        return jd;
    }

    private void JD2JG(int JD, int J1G0) {
        int j = (JD * 4) + 139361631;
        if (J1G0 == 0) {
            j = (((((((JD * 4) + 183187720) / 146097) * 3) / 4) * 4) + j) - 3908;
        }
        int i = (((j % 1461) / 4) * 5) + StatusLine.HTTP_PERM_REDIRECT;
        this.gD = ((i % 153) / 5) + 1;
        this.gM = ((i / 153) % 12) + 1;
        this.gY = ((j / 1461) - 100100) + ((8 - this.gM) / 6);
    }

    private void JD2Jal(int JDN) {
        int k;
        JD2JG(JDN, 0);
        this.jY = this.gY - 621;
        JalCal(this.jY);
        int JDN1F = JG2JD(this.gY, 3, this.march, 0);
        int k2 = JDN - JDN1F;
        if (k2 >= 0) {
            if (k2 <= 185) {
                this.jM = (k2 / 31) + 1;
                this.jD = (k2 % 31) + 1;
                return;
            }
            k = k2 - 186;
        } else {
            this.jY--;
            k = k2 + 179;
            if (this.leap == 1) {
                k++;
            }
        }
        this.jM = (k / 30) + 7;
        this.jD = (k % 30) + 1;
    }

    private int Jal2JD(int jY, int jM, int jD) {
        JalCal(jY);
        int jd = (((JG2JD(this.gY, 3, this.march, 1) + ((jM - 1) * 31)) - ((jM / 7) * (jM - 7))) + jD) - 1;
        return jd;
    }

    private void JalCal(int jY) {
        this.march = 0;
        this.leap = 0;
        int[] breaks = {-61, 9, 38, 199, FTPReply.TRANSFER_ABORTED, 686, 756, 818, 1111, 1181, 1210, 1635, 2060, 2097, 2192, 2262, 2324, 2394, 2456, 3178};
        this.gY = jY + 621;
        int leapJ = -14;
        int jp = breaks[0];
        for (int j = 1; j <= 19; j++) {
            int jm = breaks[j];
            int jump = jm - jp;
            if (jY < jm) {
                int N = jY - jp;
                int leapJ2 = ((N / 33) * 8) + leapJ + (((N % 33) + 3) / 4);
                if (jump % 33 == 4 && jump - N == 4) {
                    leapJ2++;
                }
                int leapG = ((this.gY / 4) - ((((this.gY / 100) + 1) * 3) / 4)) - 150;
                this.march = (leapJ2 + 20) - leapG;
                if (jump - N < 6) {
                    N = (N - jump) + (((jump + 4) / 33) * 33);
                }
                this.leap = (((N + 1) % 33) - 1) % 4;
                if (this.leap == -1) {
                    this.leap = 4;
                    return;
                }
                return;
            }
            leapJ = ((jump / 33) * 8) + leapJ + ((jump % 33) / 4);
            jp = jm;
        }
    }

    public String GregorianToPersian(int year, int month, int day) {
        int jd = JG2JD(year, month, day, 0);
        JD2Jal(jd);
        this.year = this.jY;
        this.month = this.jM;
        this.day = this.jD;
        return String.format("%04d/%02d/%02d", Integer.valueOf(this.year), Integer.valueOf(this.month), Integer.valueOf(this.day));
    }

    public String PersianToGregorian(int year, int month, int day) {
        int jd = Jal2JD(year, month, day);
        JD2JG(jd, 0);
        this.year = this.gY;
        this.month = this.gM;
        this.day = this.gD;
        return String.format("%04d/%02d/%02d", Integer.valueOf(this.year), Integer.valueOf(this.month), Integer.valueOf(this.day));
    }

    public boolean IsLeap(int persianYear) {
        int jm;
        int jump;
        int[] Breaks = {-61, 9, 38, 199, FTPReply.TRANSFER_ABORTED, 686, 756, 818, 1111, 1181, 1210, 1635, 2060, 2097, 2192, 2262, 2324, 2394, 2456, 3178};
        this.gYear = persianYear + 621;
        int leapJ = -14;
        int jp = Breaks[0];
        int j = 1;
        do {
            jm = Breaks[j];
            jump = jm - jp;
            if (persianYear >= jm) {
                leapJ += ((jump / 33) * 8) + ((jump % 33) / 4);
                jp = jm;
            }
            j++;
            if (j >= 20) {
                break;
            }
        } while (persianYear >= jm);
        int N = persianYear - jp;
        int leapJ2 = leapJ + ((N / 33) * 8) + (((N % 33) + 3) / 4);
        if (jump % 33 == 4 && jump - N == 4) {
            leapJ2++;
        }
        int leapG = ((this.gYear / 4) - ((((this.gYear / 100) + 1) * 3) / 4)) - 150;
        this.march = (leapJ2 + 20) - leapG;
        if (jump - N < 6) {
            N = (N - jump) + (((jump + 4) / 33) * 33);
        }
        this.leap = (((N + 1) % 33) - 1) % 4;
        if (this.leap == -1) {
            this.leap = 4;
        }
        return this.leap == 4 || this.leap == 0;
    }
}
