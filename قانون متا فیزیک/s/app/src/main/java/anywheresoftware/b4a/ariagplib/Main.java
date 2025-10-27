package anywheresoftware.b4a.ariagplib;

import java.util.GregorianCalendar;
import okhttp3.internal.http.StatusLine;
import org.apache.commons.net.ftp.FTPReply;

/* loaded from: classes.dex */
public class Main {
    private int JDN;
    private int gDay;
    private int gMonth;
    private int gYear;
    private int irDay;
    private int irMonth;
    private int irYear;
    private int juDay;
    private int juMonth;
    private int juYear;
    private int leap;
    private int march;

    public Main() {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        setGregorianDate(gregorianCalendar.get(1), gregorianCalendar.get(2) + 1, gregorianCalendar.get(5));
    }

    public Main(int i, int i2, int i3) {
        setGregorianDate(i, i2, i3);
    }

    public int getIranianYear() {
        return this.irYear;
    }

    public int getIranianMonth() {
        return this.irMonth;
    }

    public int getIranianDay() {
        return this.irDay;
    }

    public int getGregorianYear() {
        return this.gYear;
    }

    public int getGregorianMonth() {
        return this.gMonth;
    }

    public int getGregorianDay() {
        return this.gDay;
    }

    public int getJulianYear() {
        return this.juYear;
    }

    public int getJulianMonth() {
        return this.juMonth;
    }

    public int getJulianDay() {
        return this.juDay;
    }

    public String getIranianDate() {
        return this.irYear + "/" + this.irMonth + "/" + this.irDay;
    }

    public String getGregorianDate() {
        return this.gYear + "/" + this.gMonth + "/" + this.gDay;
    }

    public String getJulianDate() {
        return this.juYear + "/" + this.juMonth + "/" + this.juDay;
    }

    public String getWeekDayStr() {
        return new String[]{"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"}[getDayOfWeek()];
    }

    public String toString() {
        return getWeekDayStr() + ", Gregorian:[" + getGregorianDate() + "], Julian:[" + getJulianDate() + "], Iranian:[" + getIranianDate() + "]";
    }

    public int getDayOfWeek() {
        return this.JDN % 7;
    }

    public void nextDay() {
        this.JDN++;
        JDNToIranian();
        JDNToJulian();
        JDNToGregorian();
    }

    public void nextDay(int i) {
        this.JDN += i;
        JDNToIranian();
        JDNToJulian();
        JDNToGregorian();
    }

    public void previousDay() {
        this.JDN--;
        JDNToIranian();
        JDNToJulian();
        JDNToGregorian();
    }

    public void previousDay(int i) {
        this.JDN -= i;
        JDNToIranian();
        JDNToJulian();
        JDNToGregorian();
    }

    public void setIranianDate(int i, int i2, int i3) {
        this.irYear = i;
        this.irMonth = i2;
        this.irDay = i3;
        this.JDN = IranianDateToJDN();
        JDNToIranian();
        JDNToJulian();
        JDNToGregorian();
    }

    public void setGregorianDate(int i, int i2, int i3) {
        this.gYear = i;
        this.gMonth = i2;
        this.gDay = i3;
        this.JDN = gregorianDateToJDN(i, i2, i3);
        JDNToIranian();
        JDNToJulian();
        JDNToGregorian();
    }

    public void setJulianDate(int i, int i2, int i3) {
        this.juYear = i;
        this.juMonth = i2;
        this.juDay = i3;
        this.JDN = julianDateToJDN(i, i2, i3);
        JDNToIranian();
        JDNToJulian();
        JDNToGregorian();
    }

    private void IranianCalendar() {
        int i;
        int i2;
        int[] iArr = {-61, 9, 38, 199, FTPReply.TRANSFER_ABORTED, 686, 756, 818, 1111, 1181, 1210, 1635, 2060, 2097, 2192, 2262, 2324, 2394, 2456, 3178};
        this.gYear = this.irYear + 621;
        int i3 = -14;
        int i4 = iArr[0];
        int i5 = 1;
        do {
            i = iArr[i5];
            i2 = i - i4;
            if (this.irYear >= i) {
                i3 += ((i2 / 33) * 8) + ((i2 % 33) / 4);
                i4 = i;
            }
            i5++;
            if (i5 >= 20) {
                break;
            }
        } while (this.irYear >= i);
        int i6 = this.irYear - i4;
        int i7 = ((i6 / 33) * 8) + (((i6 % 33) + 3) / 4) + i3;
        if (i2 % 33 == 4 && i2 - i6 == 4) {
            i7++;
        }
        this.march = (i7 + 20) - (((this.gYear / 4) - ((((this.gYear / 100) + 1) * 3) / 4)) - 150);
        this.leap = ((((i2 - i6 < 6 ? (i6 - i2) + (((i2 + 4) / 33) * 33) : i6) + 1) % 33) - 1) % 4;
        if (this.leap == -1) {
            this.leap = 4;
        }
    }

    private int IranianDateToJDN() {
        IranianCalendar();
        return (((gregorianDateToJDN(this.gYear, 3, this.march) + ((this.irMonth - 1) * 31)) - ((this.irMonth / 7) * (this.irMonth - 7))) + this.irDay) - 1;
    }

    private void JDNToIranian() {
        int i;
        JDNToGregorian();
        this.irYear = this.gYear - 621;
        IranianCalendar();
        int iGregorianDateToJDN = this.JDN - gregorianDateToJDN(this.gYear, 3, this.march);
        if (iGregorianDateToJDN >= 0) {
            if (iGregorianDateToJDN <= 185) {
                this.irMonth = (iGregorianDateToJDN / 31) + 1;
                this.irDay = (iGregorianDateToJDN % 31) + 1;
                return;
            }
            i = iGregorianDateToJDN - 186;
        } else {
            this.irYear--;
            i = iGregorianDateToJDN + 179;
            if (this.leap == 1) {
                i++;
            }
        }
        this.irMonth = (i / 30) + 7;
        this.irDay = (i % 30) + 1;
    }

    private int julianDateToJDN(int i, int i2, int i3) {
        return ((((((((i2 - 8) / 6) + i) + 100100) * 1461) / 4) + (((((i2 + 9) % 12) * 153) + 2) / 5)) + i3) - 34840408;
    }

    private void JDNToJulian() {
        int i = (this.JDN * 4) + 139361631;
        int i2 = (((i % 1461) / 4) * 5) + StatusLine.HTTP_PERM_REDIRECT;
        this.juDay = ((i2 % 153) / 5) + 1;
        this.juMonth = ((i2 / 153) % 12) + 1;
        this.juYear = ((i / 1461) - 100100) + ((8 - this.juMonth) / 6);
    }

    private int gregorianDateToJDN(int i, int i2, int i3) {
        return ((((((((((i2 - 8) / 6) + i) + 100100) * 1461) / 4) + (((((i2 + 9) % 12) * 153) + 2) / 5)) + i3) - 34840408) - (((((i + 100100) + ((i2 - 8) / 6)) / 100) * 3) / 4)) + 752;
    }

    private void JDNToGregorian() {
        int i = (this.JDN * 4) + 139361631 + (((((((this.JDN * 4) + 183187720) / 146097) * 3) / 4) * 4) - 3908);
        int i2 = (((i % 1461) / 4) * 5) + StatusLine.HTTP_PERM_REDIRECT;
        this.gDay = ((i2 % 153) / 5) + 1;
        this.gMonth = ((i2 / 153) % 12) + 1;
        this.gYear = ((i / 1461) - 100100) + ((8 - this.gMonth) / 6);
    }
}
