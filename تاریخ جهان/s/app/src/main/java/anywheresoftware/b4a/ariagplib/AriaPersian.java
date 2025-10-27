package anywheresoftware.b4a.ariagplib;

import anywheresoftware.b4a.BA;

@BA.Author("AminShahedi-AriaGP")
@BA.ShortName("AriaPersian")
/* loaded from: classes.dex */
public class AriaPersian {
    private int Year;
    private int day;
    private int month;

    public String PersianDate(int i, int i2, int i3, String str) {
        Main main;
        if (i == 0 && i2 == 0 && i3 == 0) {
            main = new Main();
        } else {
            main = new Main(i, i2, i3);
        }
        return main.getIranianYear() + str + main.getIranianMonth() + str + main.getIranianDay();
    }

    public int getPersianYear() {
        return new Main().getIranianYear();
    }

    public int getPersianMonth() {
        return new Main().getIranianMonth();
    }

    public int getPersianDay() {
        return new Main().getIranianDay();
    }

    public String getPersianWeekDay() {
        String str = null;
        String weekDayStr = new Main().getWeekDayStr();
        if (weekDayStr == "Monday") {
            str = "دو شنبه";
        }
        if (weekDayStr == "Tuesday") {
            str = "سه شنبه";
        }
        if (weekDayStr == "Wednesday") {
            str = "چهارشنبه";
        }
        if (weekDayStr == "Thursday") {
            str = "پنجشنبه";
        }
        if (weekDayStr == "Friday") {
            str = "جمعه";
        }
        if (weekDayStr == "Saturday") {
            str = "شنبه";
        }
        if (weekDayStr == "Sunday") {
            return "یکشنبه";
        }
        return str;
    }
}
