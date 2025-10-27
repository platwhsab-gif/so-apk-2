package p2;

import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.Display;
import android.view.WindowManager;
import ir.tapsell.sdk.models.requestModels.userExtraInfo.AppInfo;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import v0.m2;
import v0.r1;
import v0.u2;

/* loaded from: classes.dex */
public final class m0 {

    /* renamed from: a, reason: collision with root package name */
    public static final int f15859a;

    /* renamed from: b, reason: collision with root package name */
    public static final String f15860b;

    /* renamed from: c, reason: collision with root package name */
    public static final String f15861c;

    /* renamed from: d, reason: collision with root package name */
    public static final String f15862d;

    /* renamed from: e, reason: collision with root package name */
    public static final String f15863e;

    /* renamed from: f, reason: collision with root package name */
    public static final byte[] f15864f;

    /* renamed from: g, reason: collision with root package name */
    private static final Pattern f15865g;

    /* renamed from: h, reason: collision with root package name */
    private static final Pattern f15866h;

    /* renamed from: i, reason: collision with root package name */
    private static final Pattern f15867i;

    /* renamed from: j, reason: collision with root package name */
    private static final Pattern f15868j;

    /* renamed from: k, reason: collision with root package name */
    private static HashMap<String, String> f15869k;

    /* renamed from: l, reason: collision with root package name */
    private static final String[] f15870l;

    /* renamed from: m, reason: collision with root package name */
    private static final String[] f15871m;

    /* renamed from: n, reason: collision with root package name */
    private static final int[] f15872n;

    /* renamed from: o, reason: collision with root package name */
    private static final int[] f15873o;

    static {
        int i8 = Build.VERSION.SDK_INT;
        f15859a = i8;
        String str = Build.DEVICE;
        f15860b = str;
        String str2 = Build.MANUFACTURER;
        f15861c = str2;
        String str3 = Build.MODEL;
        f15862d = str3;
        f15863e = str + ", " + str3 + ", " + str2 + ", " + i8;
        f15864f = new byte[0];
        f15865g = Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");
        f15866h = Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        f15867i = Pattern.compile("%([A-Fa-f0-9]{2})");
        f15868j = Pattern.compile("(?:.*\\.)?isml?(?:/(manifest(.*))?)?", 2);
        f15870l = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", "de", "gre", "el", "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "arb", "ar-arb", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        f15871m = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        f15872n = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        f15873o = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, 112, 119, 126, 121, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, 233, 252, 251, 242, 245, 216, 223, 214, 209, 196, 195, 202, 205, 144, 151, 158, 153, 140, 139, 130, 133, 168, 175, 166, 161, 180, 179, 186, 189, 199, 192, 201, 206, 219, 220, 213, 210, 255, 248, 241, 246, 227, 228, 237, 234, 183, 176, 185, 190, 171, 172, 165, 162, 143, 136, 129, 134, 147, 148, 157, 154, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, 104, 97, 102, 115, 116, 125, 122, 137, 142, 135, 128, 149, 146, 155, 156, 177, 182, 191, 184, 173, 170, 163, 164, 249, 254, 247, 240, 229, 226, 235, 236, 193, 198, 207, 200, 221, 218, 211, 212, 105, 110, 103, 96, 117, 114, 123, 124, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, 120, 127, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, 174, 169, 160, 167, 178, 181, 188, 187, 150, 145, 152, 159, 138, 141, 132, 131, 222, 217, 208, 215, 194, 197, 204, 203, 230, 225, 232, 239, 250, 253, 244, 243};
    }

    private static HashMap<String, String> A() {
        String[] iSOLanguages = Locale.getISOLanguages();
        HashMap<String, String> map = new HashMap<>(iSOLanguages.length + f15870l.length);
        int i8 = 0;
        for (String str : iSOLanguages) {
            try {
                String iSO3Language = new Locale(str).getISO3Language();
                if (!TextUtils.isEmpty(iSO3Language)) {
                    map.put(iSO3Language, str);
                }
            } catch (MissingResourceException unused) {
            }
        }
        while (true) {
            String[] strArr = f15870l;
            if (i8 >= strArr.length) {
                return map;
            }
            map.put(strArr[i8], strArr[i8 + 1]);
            i8 += 2;
        }
    }

    public static <T> void A0(List<T> list, int i8, int i9, int i10) {
        ArrayDeque arrayDeque = new ArrayDeque();
        for (int i11 = (i9 - i8) - 1; i11 >= 0; i11--) {
            arrayDeque.addFirst(list.remove(i8 + i11));
        }
        list.addAll(Math.min(i10, list.size()), arrayDeque);
    }

    public static Uri B(Uri uri) {
        String path = uri.getPath();
        if (path == null) {
            return uri;
        }
        Matcher matcher = f15868j.matcher(path);
        return (matcher.matches() && matcher.group(1) == null) ? Uri.withAppendedPath(uri, "Manifest") : uri;
    }

    public static long B0(long j8) {
        return (j8 == -9223372036854775807L || j8 == Long.MIN_VALUE) ? j8 : j8 * 1000;
    }

    public static String C(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    public static ExecutorService C0(final String str) {
        return Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: p2.l0
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return m0.x0(str, runnable);
            }
        });
    }

    public static String D(byte[] bArr) {
        return new String(bArr, s2.d.f16430c);
    }

    public static String D0(String str) {
        if (str == null) {
            return null;
        }
        String strReplace = str.replace('_', '-');
        if (!strReplace.isEmpty() && !strReplace.equals("und")) {
            str = strReplace;
        }
        String strE = s2.b.e(str);
        String str2 = R0(strE, "-")[0];
        if (f15869k == null) {
            f15869k = A();
        }
        String str3 = f15869k.get(str2);
        if (str3 != null) {
            strE = str3 + strE.substring(str2.length());
            str2 = str3;
        }
        return ("no".equals(str2) || "i".equals(str2) || "zh".equals(str2)) ? z0(strE) : strE;
    }

    public static String E(byte[] bArr, int i8, int i9) {
        return new String(bArr, i8, i9, s2.d.f16430c);
    }

    public static <T> T[] E0(T[] tArr, T t8) {
        Object[] objArrCopyOf = Arrays.copyOf(tArr, tArr.length + 1);
        objArrCopyOf[tArr.length] = t8;
        return (T[]) k(objArrCopyOf);
    }

    public static int F(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager == null) {
            return -1;
        }
        return audioManager.generateAudioSessionId();
    }

    public static <T> T[] F0(T[] tArr, T[] tArr2) {
        T[] tArr3 = (T[]) Arrays.copyOf(tArr, tArr.length + tArr2.length);
        System.arraycopy(tArr2, 0, tArr3, tArr.length, tArr2.length);
        return tArr3;
    }

    public static int G(int i8) {
        if (i8 == 12) {
            return f15859a >= 32 ? 743676 : 0;
        }
        switch (i8) {
            case 1:
                return 4;
            case 2:
                return 12;
            case 3:
                return 28;
            case 4:
                return 204;
            case 5:
                return 220;
            case 6:
                return 252;
            case 7:
                return 1276;
            case 8:
                int i9 = f15859a;
                return (i9 < 23 && i9 < 21) ? 0 : 6396;
            default:
                return 0;
        }
    }

    public static <T> T[] G0(T[] tArr, int i8) {
        a.a(i8 <= tArr.length);
        return (T[]) Arrays.copyOf(tArr, i8);
    }

    public static u2.b H(u2 u2Var, u2.b bVar) {
        boolean zG = u2Var.g();
        boolean zS = u2Var.s();
        boolean zL = u2Var.l();
        boolean zV = u2Var.v();
        boolean zE = u2Var.E();
        boolean zY = u2Var.y();
        boolean zU = u2Var.A().u();
        boolean z8 = false;
        u2.b.a aVarD = new u2.b.a().b(bVar).d(4, !zG).d(5, zS && !zG).d(6, zL && !zG).d(7, !zU && (zL || !zE || zS) && !zG).d(8, zV && !zG).d(9, !zU && (zV || (zE && zY)) && !zG).d(10, !zG).d(11, zS && !zG);
        if (zS && !zG) {
            z8 = true;
        }
        return aVarD.d(12, z8).e();
    }

    public static <T> T[] H0(T[] tArr, int i8, int i9) {
        a.a(i8 >= 0);
        a.a(i9 <= tArr.length);
        return (T[]) Arrays.copyOfRange(tArr, i8, i9);
    }

    public static int I(ByteBuffer byteBuffer, int i8) {
        int i9 = byteBuffer.getInt(i8);
        return byteBuffer.order() == ByteOrder.BIG_ENDIAN ? i9 : Integer.reverseBytes(i9);
    }

    public static long I0(String str) throws m2 {
        Matcher matcher = f15865g.matcher(str);
        if (!matcher.matches()) {
            throw m2.a("Invalid date/time format: " + str, null);
        }
        int i8 = 0;
        if (matcher.group(9) != null && !matcher.group(9).equalsIgnoreCase("Z")) {
            i8 = (Integer.parseInt(matcher.group(12)) * 60) + Integer.parseInt(matcher.group(13));
            if ("-".equals(matcher.group(11))) {
                i8 *= -1;
            }
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone("GMT"));
        gregorianCalendar.clear();
        gregorianCalendar.set(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)) - 1, Integer.parseInt(matcher.group(3)), Integer.parseInt(matcher.group(4)), Integer.parseInt(matcher.group(5)), Integer.parseInt(matcher.group(6)));
        if (!TextUtils.isEmpty(matcher.group(8))) {
            gregorianCalendar.set(14, new BigDecimal("0." + matcher.group(8)).movePointRight(3).intValue());
        }
        long timeInMillis = gregorianCalendar.getTimeInMillis();
        return i8 != 0 ? timeInMillis - (i8 * 60000) : timeInMillis;
    }

    public static byte[] J(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i8 = 0; i8 < length; i8++) {
            int i9 = i8 * 2;
            bArr[i8] = (byte) ((Character.digit(str.charAt(i9), 16) << 4) + Character.digit(str.charAt(i9 + 1), 16));
        }
        return bArr;
    }

    public static long J0(String str) {
        Matcher matcher = f15866h.matcher(str);
        if (!matcher.matches()) {
            return (long) (Double.parseDouble(str) * 3600.0d * 1000.0d);
        }
        boolean zIsEmpty = true ^ TextUtils.isEmpty(matcher.group(1));
        String strGroup = matcher.group(3);
        double d8 = strGroup != null ? Double.parseDouble(strGroup) * 3.1556908E7d : 0.0d;
        String strGroup2 = matcher.group(5);
        double d9 = d8 + (strGroup2 != null ? Double.parseDouble(strGroup2) * 2629739.0d : 0.0d);
        String strGroup3 = matcher.group(7);
        double d10 = d9 + (strGroup3 != null ? Double.parseDouble(strGroup3) * 86400.0d : 0.0d);
        String strGroup4 = matcher.group(10);
        double d11 = d10 + (strGroup4 != null ? Double.parseDouble(strGroup4) * 3600.0d : 0.0d);
        String strGroup5 = matcher.group(12);
        double d12 = d11 + (strGroup5 != null ? Double.parseDouble(strGroup5) * 60.0d : 0.0d);
        String strGroup6 = matcher.group(14);
        long j8 = (long) ((d12 + (strGroup6 != null ? Double.parseDouble(strGroup6) : 0.0d)) * 1000.0d);
        return zIsEmpty ? -j8 : j8;
    }

    public static int K(String str, int i8) {
        int i9 = 0;
        for (String str2 : S0(str)) {
            if (i8 == v.m(str2)) {
                i9++;
            }
        }
        return i9;
    }

    public static boolean K0(Handler handler, Runnable runnable) {
        if (!handler.getLooper().getThread().isAlive()) {
            return false;
        }
        if (handler.getLooper() != Looper.myLooper()) {
            return handler.post(runnable);
        }
        runnable.run();
        return true;
    }

    public static String L(String str, int i8) {
        String[] strArrS0 = S0(str);
        if (strArrS0.length == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (String str2 : strArrS0) {
            if (i8 == v.m(str2)) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(str2);
            }
        }
        if (sb.length() > 0) {
            return sb.toString();
        }
        return null;
    }

    public static boolean L0(Parcel parcel) {
        return parcel.readInt() != 0;
    }

    public static String M(Object[] objArr) {
        StringBuilder sb = new StringBuilder();
        for (int i8 = 0; i8 < objArr.length; i8++) {
            sb.append(objArr[i8].getClass().getSimpleName());
            if (i8 < objArr.length - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }

    public static <T> void M0(List<T> list, int i8, int i9) {
        if (i8 < 0 || i9 > list.size() || i8 > i9) {
            throw new IllegalArgumentException();
        }
        if (i8 != i9) {
            list.subList(i8, i9).clear();
        }
    }

    public static String N(Context context) {
        TelephonyManager telephonyManager;
        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (!TextUtils.isEmpty(networkCountryIso)) {
                return s2.b.f(networkCountryIso);
            }
        }
        return s2.b.f(Locale.getDefault().getCountry());
    }

    public static long N0(long j8, long j9, long j10) {
        if (j10 >= j9 && j10 % j9 == 0) {
            return j8 / (j10 / j9);
        }
        if (j10 < j9 && j9 % j10 == 0) {
            return j8 * (j9 / j10);
        }
        double d8 = j9;
        double d9 = j10;
        Double.isNaN(d8);
        Double.isNaN(d9);
        double d10 = j8;
        Double.isNaN(d10);
        return (long) (d10 * (d8 / d9));
    }

    public static Point O(Context context) {
        DisplayManager displayManager;
        Display display = (f15859a < 17 || (displayManager = (DisplayManager) context.getSystemService("display")) == null) ? null : displayManager.getDisplay(0);
        if (display == null) {
            display = ((WindowManager) a.e((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
        }
        return P(context, display);
    }

    public static long[] O0(List<Long> list, long j8, long j9) {
        int size = list.size();
        long[] jArr = new long[size];
        int i8 = 0;
        if (j9 >= j8 && j9 % j8 == 0) {
            long j10 = j9 / j8;
            while (i8 < size) {
                jArr[i8] = list.get(i8).longValue() / j10;
                i8++;
            }
        } else if (j9 >= j8 || j8 % j9 != 0) {
            double d8 = j8;
            double d9 = j9;
            Double.isNaN(d8);
            Double.isNaN(d9);
            double d10 = d8 / d9;
            while (i8 < size) {
                double dLongValue = list.get(i8).longValue();
                Double.isNaN(dLongValue);
                jArr[i8] = (long) (dLongValue * d10);
                i8++;
            }
        } else {
            long j11 = j8 / j9;
            while (i8 < size) {
                jArr[i8] = list.get(i8).longValue() * j11;
                i8++;
            }
        }
        return jArr;
    }

    public static Point P(Context context, Display display) {
        if (display.getDisplayId() == 0 && w0(context)) {
            String strJ0 = j0(f15859a < 28 ? "sys.display-size" : "vendor.display-size");
            if (!TextUtils.isEmpty(strJ0)) {
                try {
                    String[] strArrQ0 = Q0(strJ0.trim(), "x");
                    if (strArrQ0.length == 2) {
                        int i8 = Integer.parseInt(strArrQ0[0]);
                        int i9 = Integer.parseInt(strArrQ0[1]);
                        if (i8 > 0 && i9 > 0) {
                            return new Point(i8, i9);
                        }
                    }
                } catch (NumberFormatException unused) {
                }
                r.c("Util", "Invalid display size: " + strJ0);
            }
            if ("Sony".equals(f15861c) && f15862d.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                return new Point(3840, 2160);
            }
        }
        Point point = new Point();
        int i10 = f15859a;
        if (i10 >= 23) {
            T(display, point);
        } else if (i10 >= 17) {
            S(display, point);
        } else {
            R(display, point);
        }
        return point;
    }

    public static void P0(long[] jArr, long j8, long j9) {
        int i8 = 0;
        if (j9 >= j8 && j9 % j8 == 0) {
            long j10 = j9 / j8;
            while (i8 < jArr.length) {
                jArr[i8] = jArr[i8] / j10;
                i8++;
            }
            return;
        }
        if (j9 < j8 && j8 % j9 == 0) {
            long j11 = j8 / j9;
            while (i8 < jArr.length) {
                jArr[i8] = jArr[i8] * j11;
                i8++;
            }
            return;
        }
        double d8 = j8;
        double d9 = j9;
        Double.isNaN(d8);
        Double.isNaN(d9);
        double d10 = d8 / d9;
        while (i8 < jArr.length) {
            double d11 = jArr[i8];
            Double.isNaN(d11);
            jArr[i8] = (long) (d11 * d10);
            i8++;
        }
    }

    public static Looper Q() {
        Looper looperMyLooper = Looper.myLooper();
        return looperMyLooper != null ? looperMyLooper : Looper.getMainLooper();
    }

    public static String[] Q0(String str, String str2) {
        return str.split(str2, -1);
    }

    private static void R(Display display, Point point) {
        display.getSize(point);
    }

    public static String[] R0(String str, String str2) {
        return str.split(str2, 2);
    }

    private static void S(Display display, Point point) {
        display.getRealSize(point);
    }

    public static String[] S0(String str) {
        return TextUtils.isEmpty(str) ? new String[0] : Q0(str.trim(), "(\\s*,\\s*)");
    }

    private static void T(Display display, Point point) {
        Display.Mode mode = display.getMode();
        point.x = mode.getPhysicalWidth();
        point.y = mode.getPhysicalHeight();
    }

    public static long T0(long j8, long j9, long j10) {
        long j11 = j8 - j9;
        return ((j8 ^ j11) & (j9 ^ j8)) < 0 ? j10 : j11;
    }

    public static int U(int i8) {
        if (i8 == 2 || i8 == 4) {
            return 6005;
        }
        if (i8 == 10) {
            return 6004;
        }
        if (i8 == 7) {
            return 6005;
        }
        if (i8 == 8) {
            return 6003;
        }
        switch (i8) {
            case 15:
                return 6003;
            case 16:
            case 18:
                return 6005;
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                return 6004;
            default:
                switch (i8) {
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                        return 6002;
                    default:
                        return 6006;
                }
        }
    }

    public static byte[] U0(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[4096];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int i8 = inputStream.read(bArr);
            if (i8 == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i8);
        }
    }

    public static int V(String str) {
        String[] strArrQ0;
        int length;
        if (str == null || (length = (strArrQ0 = Q0(str, "_")).length) < 2) {
            return 0;
        }
        String str2 = strArrQ0[length - 1];
        boolean z8 = length >= 3 && "neg".equals(strArrQ0[length - 2]);
        try {
            int i8 = Integer.parseInt((String) a.e(str2));
            return z8 ? -i8 : i8;
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    public static long V0(int i8, int i9) {
        return W0(i9) | (W0(i8) << 32);
    }

    public static String W(int i8) {
        if (i8 == 0) {
            return "NO";
        }
        if (i8 == 1) {
            return "NO_UNSUPPORTED_TYPE";
        }
        if (i8 == 2) {
            return "NO_UNSUPPORTED_DRM";
        }
        if (i8 == 3) {
            return "NO_EXCEEDS_CAPABILITIES";
        }
        if (i8 == 4) {
            return "YES";
        }
        throw new IllegalStateException();
    }

    public static long W0(int i8) {
        return i8 & 4294967295L;
    }

    public static String X(Locale locale) {
        return f15859a >= 21 ? Y(locale) : locale.toString();
    }

    public static CharSequence X0(CharSequence charSequence, int i8) {
        return charSequence.length() <= i8 ? charSequence : charSequence.subSequence(0, i8);
    }

    private static String Y(Locale locale) {
        return locale.toLanguageTag();
    }

    public static long Y0(long j8) {
        return (j8 == -9223372036854775807L || j8 == Long.MIN_VALUE) ? j8 : j8 / 1000;
    }

    public static long Z(long j8, float f8) {
        if (f8 == 1.0f) {
            return j8;
        }
        double d8 = j8;
        double d9 = f8;
        Double.isNaN(d8);
        Double.isNaN(d9);
        return Math.round(d8 * d9);
    }

    public static void Z0(Parcel parcel, boolean z8) {
        parcel.writeInt(z8 ? 1 : 0);
    }

    public static long a0(long j8) {
        return j8 == -9223372036854775807L ? System.currentTimeMillis() : j8 + SystemClock.elapsedRealtime();
    }

    public static long b(long j8, long j9, long j10) {
        long j11 = j8 + j9;
        return ((j8 ^ j11) & (j9 ^ j11)) < 0 ? j10 : j11;
    }

    public static int b0(int i8) {
        if (i8 == 8) {
            return 3;
        }
        if (i8 == 16) {
            return 2;
        }
        if (i8 != 24) {
            return i8 != 32 ? 0 : 805306368;
        }
        return 536870912;
    }

    public static boolean c(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public static r1 c0(int i8, int i9, int i10) {
        return new r1.b().e0("audio/raw").H(i9).f0(i10).Y(i8).E();
    }

    public static <T extends Comparable<? super T>> int d(List<? extends Comparable<? super T>> list, T t8, boolean z8, boolean z9) {
        int i8;
        int iBinarySearch = Collections.binarySearch(list, t8);
        if (iBinarySearch < 0) {
            i8 = iBinarySearch ^ (-1);
        } else {
            int size = list.size();
            do {
                iBinarySearch++;
                if (iBinarySearch >= size) {
                    break;
                }
            } while (list.get(iBinarySearch).compareTo(t8) == 0);
            i8 = z8 ? iBinarySearch - 1 : iBinarySearch;
        }
        return z9 ? Math.min(list.size() - 1, i8) : i8;
    }

    public static int d0(int i8, int i9) {
        if (i8 != 2) {
            if (i8 == 3) {
                return i9;
            }
            if (i8 != 4) {
                if (i8 != 268435456) {
                    if (i8 == 536870912) {
                        return i9 * 3;
                    }
                    if (i8 != 805306368) {
                        throw new IllegalArgumentException();
                    }
                }
            }
            return i9 * 4;
        }
        return i9 * 2;
    }

    public static int e(long[] jArr, long j8, boolean z8, boolean z9) {
        int i8;
        int iBinarySearch = Arrays.binarySearch(jArr, j8);
        if (iBinarySearch < 0) {
            i8 = iBinarySearch ^ (-1);
        } else {
            do {
                iBinarySearch++;
                if (iBinarySearch >= jArr.length) {
                    break;
                }
            } while (jArr[iBinarySearch] == j8);
            i8 = z8 ? iBinarySearch - 1 : iBinarySearch;
        }
        return z9 ? Math.min(jArr.length - 1, i8) : i8;
    }

    public static long e0(long j8, float f8) {
        if (f8 == 1.0f) {
            return j8;
        }
        double d8 = j8;
        double d9 = f8;
        Double.isNaN(d8);
        Double.isNaN(d9);
        return Math.round(d8 / d9);
    }

    public static <T extends Comparable<? super T>> int f(List<? extends Comparable<? super T>> list, T t8, boolean z8, boolean z9) {
        int i8;
        int iBinarySearch = Collections.binarySearch(list, t8);
        if (iBinarySearch < 0) {
            i8 = -(iBinarySearch + 2);
        } else {
            do {
                iBinarySearch--;
                if (iBinarySearch < 0) {
                    break;
                }
            } while (list.get(iBinarySearch).compareTo(t8) == 0);
            i8 = z8 ? iBinarySearch + 1 : iBinarySearch;
        }
        return z9 ? Math.max(0, i8) : i8;
    }

    public static int f0(int i8) {
        if (i8 == 13) {
            return 1;
        }
        switch (i8) {
            case 2:
                return 0;
            case 3:
                return 8;
            case 4:
                return 4;
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
                return 5;
            case 6:
                return 2;
            default:
                return 3;
        }
    }

    public static int g(s sVar, long j8, boolean z8, boolean z9) {
        int i8;
        int iC = sVar.c() - 1;
        int i9 = 0;
        while (i9 <= iC) {
            int i10 = (i9 + iC) >>> 1;
            if (sVar.b(i10) < j8) {
                i9 = i10 + 1;
            } else {
                iC = i10 - 1;
            }
        }
        if (z8 && (i8 = iC + 1) < sVar.c() && sVar.b(i8) == j8) {
            return i8;
        }
        if (z9 && iC == -1) {
            return 0;
        }
        return iC;
    }

    public static String[] g0() {
        String[] strArrH0 = h0();
        for (int i8 = 0; i8 < strArrH0.length; i8++) {
            strArrH0[i8] = D0(strArrH0[i8]);
        }
        return strArrH0;
    }

    public static int h(int[] iArr, int i8, boolean z8, boolean z9) {
        int i9;
        int iBinarySearch = Arrays.binarySearch(iArr, i8);
        if (iBinarySearch < 0) {
            i9 = -(iBinarySearch + 2);
        } else {
            do {
                iBinarySearch--;
                if (iBinarySearch < 0) {
                    break;
                }
            } while (iArr[iBinarySearch] == i8);
            i9 = z8 ? iBinarySearch + 1 : iBinarySearch;
        }
        return z9 ? Math.max(0, i9) : i9;
    }

    private static String[] h0() {
        Configuration configuration = Resources.getSystem().getConfiguration();
        return f15859a >= 24 ? i0(configuration) : new String[]{X(configuration.locale)};
    }

    public static int i(long[] jArr, long j8, boolean z8, boolean z9) {
        int i8;
        int iBinarySearch = Arrays.binarySearch(jArr, j8);
        if (iBinarySearch < 0) {
            i8 = -(iBinarySearch + 2);
        } else {
            do {
                iBinarySearch--;
                if (iBinarySearch < 0) {
                    break;
                }
            } while (jArr[iBinarySearch] == j8);
            i8 = z8 ? iBinarySearch + 1 : iBinarySearch;
        }
        return z9 ? Math.max(0, i8) : i8;
    }

    private static String[] i0(Configuration configuration) {
        return Q0(configuration.getLocales().toLanguageTags(), ",");
    }

    public static <T> T j(T t8) {
        return t8;
    }

    private static String j0(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception e8) {
            r.d("Util", "Failed to read system property " + str, e8);
            return null;
        }
    }

    public static <T> T[] k(T[] tArr) {
        return tArr;
    }

    public static String k0(int i8) {
        switch (i8) {
            case -2:
                return "none";
            case AppInfo.STATUS_NOT_FOUND /* -1 */:
                return "unknown";
            case 0:
                return "default";
            case 1:
                return "audio";
            case 2:
                return "video";
            case 3:
                return "text";
            case 4:
                return "image";
            case 5:
                return "metadata";
            case 6:
                return "camera motion";
            default:
                if (i8 < 10000) {
                    return "?";
                }
                return "custom (" + i8 + ")";
        }
    }

    public static int l(int i8, int i9) {
        return ((i8 + i9) - 1) / i9;
    }

    public static String l0(Context context, String str) {
        String str2;
        try {
            str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            str2 = "?";
        }
        return str + "/" + str2 + " (Linux;Android " + Build.VERSION.RELEASE + ") ExoPlayerLib/2.18.0";
    }

    public static long m(long j8, long j9) {
        return ((j8 + j9) - 1) / j9;
    }

    public static byte[] m0(String str) {
        return str.getBytes(s2.d.f16430c);
    }

    public static void n(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static int n0(Uri uri) {
        int iO0;
        String scheme = uri.getScheme();
        if (scheme != null && s2.b.a("rtsp", scheme)) {
            return 3;
        }
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return 4;
        }
        int iLastIndexOf = lastPathSegment.lastIndexOf(46);
        if (iLastIndexOf >= 0 && (iO0 = o0(lastPathSegment.substring(iLastIndexOf + 1))) != 4) {
            return iO0;
        }
        Matcher matcher = f15868j.matcher((CharSequence) a.e(uri.getPath()));
        if (!matcher.matches()) {
            return 4;
        }
        String strGroup = matcher.group(2);
        if (strGroup != null) {
            if (strGroup.contains("format=mpd-time-csf")) {
                return 0;
            }
            if (strGroup.contains("format=m3u8-aapl")) {
                return 2;
            }
        }
        return 1;
    }

    public static int o(long j8, long j9) {
        if (j8 < j9) {
            return -1;
        }
        return j8 == j9 ? 0 : 1;
    }

    public static int o0(String str) {
        String strE = s2.b.e(str);
        strE.hashCode();
        switch (strE) {
            case "ism":
            case "isml":
                return 1;
            case "mpd":
                return 0;
            case "m3u8":
                return 2;
            default:
                return 4;
        }
    }

    public static float p(float f8, float f9, float f10) {
        return Math.max(f9, Math.min(f8, f10));
    }

    public static int p0(Uri uri, String str) {
        if (str == null) {
            return n0(uri);
        }
        switch (str) {
            case "application/x-mpegURL":
                return 2;
            case "application/vnd.ms-sstr+xml":
                return 1;
            case "application/dash+xml":
                return 0;
            case "application/x-rtsp":
                return 3;
            default:
                return 4;
        }
    }

    public static int q(int i8, int i9, int i10) {
        return Math.max(i9, Math.min(i8, i10));
    }

    public static boolean q0(a0 a0Var, a0 a0Var2, Inflater inflater) {
        if (a0Var.a() <= 0) {
            return false;
        }
        if (a0Var2.b() < a0Var.a()) {
            a0Var2.c(a0Var.a() * 2);
        }
        if (inflater == null) {
            inflater = new Inflater();
        }
        inflater.setInput(a0Var.d(), a0Var.e(), a0Var.a());
        int iInflate = 0;
        while (true) {
            try {
                iInflate += inflater.inflate(a0Var2.d(), iInflate, a0Var2.b() - iInflate);
                if (!inflater.finished()) {
                    if (inflater.needsDictionary() || inflater.needsInput()) {
                        break;
                    }
                    if (iInflate == a0Var2.b()) {
                        a0Var2.c(a0Var2.b() * 2);
                    }
                } else {
                    a0Var2.N(iInflate);
                    return true;
                }
            } catch (DataFormatException unused) {
                return false;
            } finally {
                inflater.reset();
            }
        }
        return false;
    }

    public static long r(long j8, long j9, long j10) {
        return Math.max(j9, Math.min(j8, j10));
    }

    public static boolean r0(Context context) {
        return f15859a >= 23 && context.getPackageManager().hasSystemFeature("android.hardware.type.automotive");
    }

    public static boolean s(Object[] objArr, Object obj) {
        for (Object obj2 : objArr) {
            if (c(obj2, obj)) {
                return true;
            }
        }
        return false;
    }

    public static boolean s0(int i8) {
        return i8 == 536870912 || i8 == 805306368 || i8 == 4;
    }

    public static int t(byte[] bArr, int i8, int i9, int i10) {
        while (i8 < i9) {
            i10 = f15872n[((i10 >>> 24) ^ (bArr[i8] & 255)) & 255] ^ (i10 << 8);
            i8++;
        }
        return i10;
    }

    public static boolean t0(int i8) {
        return i8 == 3 || i8 == 2 || i8 == 268435456 || i8 == 536870912 || i8 == 805306368 || i8 == 4;
    }

    public static int u(byte[] bArr, int i8, int i9, int i10) {
        while (i8 < i9) {
            i10 = f15873o[i10 ^ (bArr[i8] & 255)];
            i8++;
        }
        return i10;
    }

    public static boolean u0(int i8) {
        return i8 == 10 || i8 == 13;
    }

    public static Handler v(Looper looper, Handler.Callback callback) {
        return new Handler(looper, callback);
    }

    public static boolean v0(Uri uri) {
        String scheme = uri.getScheme();
        return TextUtils.isEmpty(scheme) || "file".equals(scheme);
    }

    public static Handler w() {
        return x(null);
    }

    public static boolean w0(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    public static Handler x(Handler.Callback callback) {
        return v((Looper) a.h(Looper.myLooper()), callback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread x0(String str, Runnable runnable) {
        return new Thread(runnable, str);
    }

    public static Handler y() {
        return z(null);
    }

    public static int y0(int[] iArr, int i8) {
        for (int i9 = 0; i9 < iArr.length; i9++) {
            if (iArr[i9] == i8) {
                return i9;
            }
        }
        return -1;
    }

    public static Handler z(Handler.Callback callback) {
        return v(Q(), callback);
    }

    private static String z0(String str) {
        int i8 = 0;
        while (true) {
            String[] strArr = f15871m;
            if (i8 >= strArr.length) {
                return str;
            }
            if (str.startsWith(strArr[i8])) {
                return strArr[i8 + 1] + str.substring(strArr[i8].length());
            }
            i8 += 2;
        }
    }
}
