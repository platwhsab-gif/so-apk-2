package b4a.example;

import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.keywords.DateTime;
import anywheresoftware.b4a.objects.collections.List;

/* loaded from: classes.dex */
public class dateutils {
    public Common __c = null;
    private static dateutils mostCurrent = new dateutils();
    public static List _dayslist = null;
    public static List _monthslist = null;
    public static String _ad = "";
    public static String _bc = "";

    public static Object getObject() {
        throw new RuntimeException("Code module does not support this method.");
    }

    public static class _period {
        public int Days;
        public int Hours;
        public boolean IsInitialized;
        public int Minutes;
        public int Months;
        public int Seconds;
        public int Years;

        public void Initialize() {
            this.IsInitialized = true;
            this.Years = 0;
            this.Months = 0;
            this.Days = 0;
            this.Hours = 0;
            this.Minutes = 0;
            this.Seconds = 0;
        }

        public String toString() {
            return BA.TypeToString(this, false);
        }
    }

    public static long _addperiod(BA ba, long j, _period _periodVar) throws Exception {
        DateTime dateTime = Common.DateTime;
        long jAdd = DateTime.Add(j, _periodVar.Years, _periodVar.Months, _periodVar.Days);
        long j2 = _periodVar.Hours;
        DateTime dateTime2 = Common.DateTime;
        long j3 = jAdd + (j2 * DateTime.TicksPerHour);
        long j4 = _periodVar.Minutes;
        DateTime dateTime3 = Common.DateTime;
        long j5 = j3 + (j4 * DateTime.TicksPerMinute);
        long j6 = _periodVar.Seconds;
        DateTime dateTime4 = Common.DateTime;
        return j5 + (j6 * 1000);
    }

    public static String _format(BA ba, int i, int i2) throws Exception {
        return Common.NumberFormat2(i, i2, 0, 0, false);
    }

    public static String _getdayofweekname(BA ba, long j) throws Exception {
        DateTime dateTime = Common.DateTime;
        String dateFormat = DateTime.getDateFormat();
        DateTime dateTime2 = Common.DateTime;
        DateTime.setDateFormat("EEEE");
        DateTime dateTime3 = Common.DateTime;
        String strDate = DateTime.Date(j);
        DateTime dateTime4 = Common.DateTime;
        DateTime.setDateFormat(dateFormat);
        return strDate;
    }

    public static List _getdaysnames(BA ba) throws Exception {
        if (_dayslist.IsInitialized()) {
            return _dayslist;
        }
        _dayslist.Initialize();
        DateTime dateTime = Common.DateTime;
        String dateFormat = DateTime.getDateFormat();
        DateTime dateTime2 = Common.DateTime;
        DateTime.setDateFormat("EEEE");
        DateTime dateTime3 = Common.DateTime;
        long now = DateTime.getNow();
        DateTime dateTime4 = Common.DateTime;
        DateTime dateTime5 = Common.DateTime;
        long jAdd = DateTime.Add(now, 0, 0, -(DateTime.GetDayOfWeek(now) - 1));
        for (int i = 1; i <= 7; i = i + 0 + 1) {
            List list = _dayslist;
            DateTime dateTime6 = Common.DateTime;
            list.Add(DateTime.Date(jAdd));
            DateTime dateTime7 = Common.DateTime;
            jAdd = DateTime.Add(jAdd, 0, 0, 1);
        }
        DateTime dateTime8 = Common.DateTime;
        DateTime.setDateFormat(dateFormat);
        return _dayslist;
    }

    public static String _getera(BA ba, boolean z) throws Exception {
        DateTime dateTime = Common.DateTime;
        String dateFormat = DateTime.getDateFormat();
        if (z) {
            if (!_bc.equals("")) {
                return _bc;
            }
            DateTime dateTime2 = Common.DateTime;
            DateTime.setDateFormat("GG");
            DateTime dateTime3 = Common.DateTime;
            _bc = DateTime.Date(-137628808000000L);
            DateTime dateTime4 = Common.DateTime;
            DateTime.setDateFormat(dateFormat);
            return _bc;
        }
        if (!_ad.equals("")) {
            return _ad;
        }
        DateTime dateTime5 = Common.DateTime;
        DateTime.setDateFormat("GG");
        DateTime dateTime6 = Common.DateTime;
        _ad = DateTime.Date(0L);
        DateTime dateTime7 = Common.DateTime;
        DateTime.setDateFormat(dateFormat);
        return _ad;
    }

    public static String _getmonthname(BA ba, long j) throws Exception {
        DateTime dateTime = Common.DateTime;
        String dateFormat = DateTime.getDateFormat();
        DateTime dateTime2 = Common.DateTime;
        DateTime.setDateFormat("MMMM");
        DateTime dateTime3 = Common.DateTime;
        String strDate = DateTime.Date(j);
        DateTime dateTime4 = Common.DateTime;
        DateTime.setDateFormat(dateFormat);
        return strDate;
    }

    public static List _getmonthsnames(BA ba) throws Exception {
        if (_monthslist.IsInitialized()) {
            return _monthslist;
        }
        _monthslist.Initialize();
        DateTime dateTime = Common.DateTime;
        String dateFormat = DateTime.getDateFormat();
        DateTime dateTime2 = Common.DateTime;
        DateTime.setDateFormat("MMMM");
        DateTime dateTime3 = Common.DateTime;
        long now = DateTime.getNow();
        DateTime dateTime4 = Common.DateTime;
        DateTime dateTime5 = Common.DateTime;
        long jAdd = DateTime.Add(now, 0, -(DateTime.GetMonth(now) - 1), 0);
        for (int i = 1; i <= 12; i = i + 0 + 1) {
            List list = _monthslist;
            DateTime dateTime6 = Common.DateTime;
            list.Add(DateTime.Date(jAdd));
            DateTime dateTime7 = Common.DateTime;
            jAdd = DateTime.Add(jAdd, 0, 1, 0);
        }
        DateTime dateTime8 = Common.DateTime;
        DateTime.setDateFormat(dateFormat);
        return _monthslist;
    }

    public static boolean _issameday(BA ba, long j, long j2) throws Exception {
        DateTime dateTime = Common.DateTime;
        int iGetYear = DateTime.GetYear(j);
        DateTime dateTime2 = Common.DateTime;
        if (iGetYear == DateTime.GetYear(j2)) {
            DateTime dateTime3 = Common.DateTime;
            int iGetMonth = DateTime.GetMonth(j);
            DateTime dateTime4 = Common.DateTime;
            if (iGetMonth == DateTime.GetMonth(j2)) {
                DateTime dateTime5 = Common.DateTime;
                int iGetDayOfMonth = DateTime.GetDayOfMonth(j);
                DateTime dateTime6 = Common.DateTime;
                if (iGetDayOfMonth == DateTime.GetDayOfMonth(j2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int _numberofdaysinmonth(BA ba, int i, int i2) throws Exception {
        long j_setdate = _setdate(ba, i2, i, 1);
        DateTime dateTime = Common.DateTime;
        double dAdd = DateTime.Add(j_setdate, 0, 1, 0) - j_setdate;
        DateTime dateTime2 = Common.DateTime;
        return (int) Common.Round(dAdd / 8.64E7d);
    }

    public static _period _periodbetween(BA ba, long j, long j2) throws Exception {
        return _periodbetweenhelper(ba, j, j2, false);
    }

    public static _period _periodbetweenhelper(BA ba, long j, long j2, boolean z) throws Exception {
        _period _periodVar = new _period();
        _periodVar.Initialize();
        DateTime dateTime = Common.DateTime;
        int iGetYear = DateTime.GetYear(j);
        DateTime dateTime2 = Common.DateTime;
        int iGetYear2 = DateTime.GetYear(j2);
        int i = 0;
        if (j2 > j) {
            if (Common.Not(z)) {
                DateTime dateTime3 = Common.DateTime;
                if (DateTime.Add(j, iGetYear2 - iGetYear, 0, 0) > j2) {
                    _periodVar.Years = (iGetYear2 - iGetYear) - 1;
                } else {
                    _periodVar.Years = iGetYear2 - iGetYear;
                }
                DateTime dateTime4 = Common.DateTime;
                long jAdd = DateTime.Add(j, _periodVar.Years, 0, 0);
                int i2 = 1;
                while (true) {
                    if (i2 > 13) {
                        break;
                    }
                    DateTime dateTime5 = Common.DateTime;
                    if (DateTime.Add(jAdd, 0, i2, 0) <= j2) {
                        i2 = i2 + 0 + 1;
                    } else {
                        _periodVar.Months = i2 - 1;
                        break;
                    }
                }
                DateTime dateTime6 = Common.DateTime;
                j = DateTime.Add(jAdd, 0, _periodVar.Months, 0);
            } else {
                DateTime dateTime7 = Common.DateTime;
                i = (int) (((j2 - j) / 8.64E7d) - 3.0d);
            }
            int i3 = i + 32;
            int i4 = i + 1;
            while (true) {
                if (i4 > i3) {
                    break;
                }
                DateTime dateTime8 = Common.DateTime;
                if (DateTime.Add(j, 0, 0, i4) <= j2) {
                    i4 = i4 + 0 + 1;
                } else {
                    _periodVar.Days = i4 - 1;
                    break;
                }
            }
            DateTime dateTime9 = Common.DateTime;
            long jAdd2 = j2 - DateTime.Add(j, 0, 0, _periodVar.Days);
            DateTime dateTime10 = Common.DateTime;
            _periodVar.Hours = (int) (jAdd2 / 3600000.0d);
            DateTime dateTime11 = Common.DateTime;
            double d = jAdd2 % DateTime.TicksPerHour;
            DateTime dateTime12 = Common.DateTime;
            _periodVar.Minutes = (int) (d / 60000.0d);
            DateTime dateTime13 = Common.DateTime;
            double d2 = jAdd2 % DateTime.TicksPerMinute;
            DateTime dateTime14 = Common.DateTime;
            _periodVar.Seconds = (int) (d2 / 1000.0d);
            return _periodVar;
        }
        if (Common.Not(z)) {
            DateTime dateTime15 = Common.DateTime;
            if (DateTime.Add(j, iGetYear2 - iGetYear, 0, 0) < j2) {
                _periodVar.Years = (iGetYear2 - iGetYear) + 1;
            } else {
                _periodVar.Years = iGetYear2 - iGetYear;
            }
            DateTime dateTime16 = Common.DateTime;
            long jAdd3 = DateTime.Add(j, _periodVar.Years, 0, 0);
            int i5 = -1;
            while (true) {
                if (i5 < -13) {
                    break;
                }
                DateTime dateTime17 = Common.DateTime;
                if (DateTime.Add(jAdd3, 0, i5, 0) >= j2) {
                    i5 = (i5 + 0) - 1;
                } else {
                    _periodVar.Months = i5 + 1;
                    break;
                }
            }
            DateTime dateTime18 = Common.DateTime;
            j = DateTime.Add(jAdd3, 0, _periodVar.Months, 0);
        } else {
            DateTime dateTime19 = Common.DateTime;
            i = (int) (((j2 - j) / 8.64E7d) + 3.0d);
        }
        int i6 = i - 32;
        int i7 = i - 1;
        while (true) {
            if (i7 < i6) {
                break;
            }
            DateTime dateTime20 = Common.DateTime;
            if (DateTime.Add(j, 0, 0, i7) >= j2) {
                i7 = (i7 + 0) - 1;
            } else {
                _periodVar.Days = i7 + 1;
                break;
            }
        }
        DateTime dateTime21 = Common.DateTime;
        long jAdd4 = DateTime.Add(j, 0, 0, _periodVar.Days) - j2;
        DateTime dateTime22 = Common.DateTime;
        _periodVar.Hours = (int) ((-jAdd4) / 3600000.0d);
        DateTime dateTime23 = Common.DateTime;
        double d3 = -(jAdd4 % DateTime.TicksPerHour);
        DateTime dateTime24 = Common.DateTime;
        _periodVar.Minutes = (int) (d3 / 60000.0d);
        DateTime dateTime25 = Common.DateTime;
        double d4 = -(jAdd4 % DateTime.TicksPerMinute);
        DateTime dateTime26 = Common.DateTime;
        _periodVar.Seconds = (int) (d4 / 1000.0d);
        return _periodVar;
    }

    public static _period _periodbetweenindays(BA ba, long j, long j2) throws Exception {
        return _periodbetweenhelper(ba, j, j2, true);
    }

    public static String _process_globals() throws Exception {
        _dayslist = new List();
        _monthslist = new List();
        _ad = "";
        _bc = "";
        return "";
    }

    public static long _setdate(BA ba, int i, int i2, int i3) throws Exception {
        return _setdateandtime(ba, i, i2, i3, 0, 0, 0);
    }

    public static long _setdateandtime(BA ba, int i, int i2, int i3, int i4, int i5, int i6) throws Exception {
        DateTime dateTime = Common.DateTime;
        String dateFormat = DateTime.getDateFormat();
        DateTime dateTime2 = Common.DateTime;
        String timeFormat = DateTime.getTimeFormat();
        DateTime dateTime3 = Common.DateTime;
        DateTime.setDateFormat("GGyyyyMMdd");
        DateTime dateTime4 = Common.DateTime;
        DateTime.setTimeFormat("HHmmss");
        String str = _getera(ba, i < 0) + (_format(ba, Common.Abs(i), 4) + _format(ba, i2, 2) + _format(ba, i3, 2));
        String str2 = _format(ba, i4, 2) + _format(ba, i5, 2) + _format(ba, i6, 2);
        try {
            DateTime dateTime5 = Common.DateTime;
            long jDateTimeParse = DateTime.DateTimeParse(str, str2);
            DateTime dateTime6 = Common.DateTime;
            DateTime.setDateFormat(dateFormat);
            DateTime dateTime7 = Common.DateTime;
            DateTime.setTimeFormat(timeFormat);
            return jDateTimeParse;
        } catch (Exception e) {
            if (ba.processBA != null) {
                ba = ba.processBA;
            }
            ba.setLastException(e);
            DateTime dateTime8 = Common.DateTime;
            DateTime.setDateFormat(dateFormat);
            DateTime dateTime9 = Common.DateTime;
            DateTime.setTimeFormat(timeFormat);
            Common.Log("Error: Invalid value: " + str + " " + str2);
            return (long) (Double.parseDouble("invalid date") + 1.0d);
        }
    }

    public static long _setdateandtime2(BA ba, int i, int i2, int i3, int i4, int i5, int i6, double d) throws Exception {
        String str;
        DateTime dateTime = Common.DateTime;
        String dateFormat = DateTime.getDateFormat();
        DateTime dateTime2 = Common.DateTime;
        DateTime.setDateFormat("GGyyyyMMddHHmmssz");
        String str2 = _getera(ba, i < 0) + (_format(ba, Common.Abs(i), 4) + _format(ba, i2, 2) + _format(ba, i3, 2));
        int iAbs = (int) Common.Abs(60.0d * d);
        int i7 = (int) (iAbs / 60.0d);
        if (d >= 0.0d) {
            str = "+";
        } else {
            str = "-";
        }
        String str3 = str2 + _format(ba, i4, 2) + _format(ba, i5, 2) + _format(ba, i6, 2) + "GMT" + str + _format(ba, i7, 2) + ":" + _format(ba, iAbs % 60, 2);
        try {
            DateTime dateTime3 = Common.DateTime;
            long jDateParse = DateTime.DateParse(str3);
            DateTime dateTime4 = Common.DateTime;
            DateTime.setDateFormat(dateFormat);
            return jDateParse;
        } catch (Exception e) {
            if (ba.processBA != null) {
                ba = ba.processBA;
            }
            ba.setLastException(e);
            DateTime dateTime5 = Common.DateTime;
            DateTime.setDateFormat(dateFormat);
            Common.Log("Error: Invalid value: " + str3);
            return (long) (Double.parseDouble("invalid date") + 1.0d);
        }
    }

    public static String _tickstostring(BA ba, long j) throws Exception {
        StringBuilder sb = new StringBuilder();
        DateTime dateTime = Common.DateTime;
        StringBuilder sbAppend = sb.append(DateTime.Date(j)).append(" ");
        DateTime dateTime2 = Common.DateTime;
        return sbAppend.append(DateTime.Time(j)).toString();
    }

    public static long _tickstounixtime(BA ba, long j) throws Exception {
        DateTime dateTime = Common.DateTime;
        return (long) (j / 1000.0d);
    }

    public static long _unixtimetoticks(BA ba, long j) throws Exception {
        DateTime dateTime = Common.DateTime;
        return 1000 * j;
    }
}
