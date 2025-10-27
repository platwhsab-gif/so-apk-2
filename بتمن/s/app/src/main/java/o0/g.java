package o0;

import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    private static final ThreadLocal<SimpleDateFormat> f15139a = new ThreadLocal<>();

    /* renamed from: b, reason: collision with root package name */
    private static final long f15140b = TimeUnit.DAYS.toMillis(1);

    /* renamed from: c, reason: collision with root package name */
    private static final d f15141c = new d("JobUtil");

    public static boolean a(Context context) {
        return b(context, "android.permission.RECEIVE_BOOT_COMPLETED", 0);
    }

    private static boolean b(Context context, String str, int i8) {
        try {
            return context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
        } catch (Exception e8) {
            f15141c.f(e8);
            return i8 < 1 && b(context.getApplicationContext(), str, i8 + 1);
        }
    }

    public static boolean c(Context context) {
        return b(context, "android.permission.WAKE_LOCK", 0);
    }

    public static String d(long j8) {
        ThreadLocal<SimpleDateFormat> threadLocal = f15139a;
        SimpleDateFormat simpleDateFormat = threadLocal.get();
        if (simpleDateFormat == null) {
            simpleDateFormat = new SimpleDateFormat("HH:mm:ss", Locale.US);
            threadLocal.set(simpleDateFormat);
        }
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        String str = simpleDateFormat.format(new Date(j8));
        long j9 = j8 / f15140b;
        if (j9 == 1) {
            return str + " (+1 day)";
        }
        if (j9 <= 1) {
            return str;
        }
        return str + " (+" + j9 + " days)";
    }
}
