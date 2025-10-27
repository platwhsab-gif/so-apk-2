package f6;

import android.content.Context;
import android.os.Looper;
import ir.tapsell.sdk.utils.g;
import java.lang.Thread;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class c {

    /* renamed from: d, reason: collision with root package name */
    private static c f11621d;

    /* renamed from: b, reason: collision with root package name */
    public final String f11623b = "https://2e885e2cfb054b4eacf9d87641a1f56b@sentry.pegah.tech/api/63/store/";

    /* renamed from: c, reason: collision with root package name */
    public final String f11624c = "Sentry sentry_version=7,sentry_client=sentry-java/1.7.14-548f5,sentry_key=2e885e2cfb054b4eacf9d87641a1f56b";

    /* renamed from: a, reason: collision with root package name */
    public b f11622a = new b();

    class a implements Thread.UncaughtExceptionHandler {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f11625a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Thread.UncaughtExceptionHandler f11626b;

        a(Context context, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            this.f11625a = context;
            this.f11626b = uncaughtExceptionHandler;
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            boolean zG = c.this.g(th);
            StringBuilder sb = new StringBuilder();
            sb.append("Uncaught exception on thread ");
            sb.append(thread.getName());
            sb.append(" - Caused by Tapsell? ");
            sb.append(zG ? "Yes" : "No");
            b6.b.t(false, "SentryManager", sb.toString());
            if (zG) {
                try {
                    String strA = c.this.a();
                    String strB = c.this.b(strA);
                    if (strA == null || strB == null) {
                        d6.b.e(c.this.f11622a.b(this.f11625a, th, f6.a.ERROR), "https://2e885e2cfb054b4eacf9d87641a1f56b@sentry.pegah.tech/api/63/store/", "Sentry sentry_version=7,sentry_client=sentry-java/1.7.14-548f5,sentry_key=2e885e2cfb054b4eacf9d87641a1f56b");
                    } else {
                        d6.b.e(c.this.f11622a.b(this.f11625a, th, f6.a.ERROR), strA, strB);
                    }
                } catch (Throwable th2) {
                    b6.b.g(th2.getMessage(), th2);
                }
            }
            if (zG && !c.this.f(thread)) {
                b6.b.t(false, "SentryManager", "Tapsell related crash on background thread. Application will continue");
                return;
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f11626b;
            if (uncaughtExceptionHandler != null) {
                Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
                this.f11626b.uncaughtException(thread, th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f(Thread thread) {
        return thread.equals(Looper.getMainLooper().getThread());
    }

    public static c h() {
        if (f11621d == null) {
            j();
        }
        return f11621d;
    }

    private void i(Context context) {
        Thread.setDefaultUncaughtExceptionHandler(new a(context, Thread.getDefaultUncaughtExceptionHandler()));
    }

    private static synchronized void j() {
        if (f11621d == null) {
            f11621d = new c();
        }
    }

    public String a() {
        if (g.i() != null) {
            return g.i().getSentryURL();
        }
        return null;
    }

    public String b(String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher = Pattern.compile("https:\\/\\/([a-z0-9]+)@[a-z]+\\.[a-z]+\\.[a-z]+\\/api\\/\\d+\\/store\\/").matcher(str);
        if (!matcher.find()) {
            return null;
        }
        return "Sentry sentry_version=7,sentry_client=sentry-java/1.7.14-548f5,sentry_key=" + matcher.group(1);
    }

    public void c(Context context) {
        i(context);
    }

    public void d(Context context, String str, f6.a aVar) {
        try {
            String strA = a();
            String strB = b(strA);
            if (strA == null || strB == null) {
                d6.b.e(this.f11622a.a(context, str, aVar), "https://2e885e2cfb054b4eacf9d87641a1f56b@sentry.pegah.tech/api/63/store/", "Sentry sentry_version=7,sentry_client=sentry-java/1.7.14-548f5,sentry_key=2e885e2cfb054b4eacf9d87641a1f56b");
            } else {
                d6.b.e(this.f11622a.a(context, str, aVar), strA, strB);
            }
        } catch (Throwable th) {
            b6.b.g(th.getMessage(), th);
        }
    }

    public boolean g(Throwable th) {
        if (th.getCause() != null) {
            th = th.getCause();
        }
        StackTraceElement[] stackTrace = th.getStackTrace();
        for (StackTraceElement stackTraceElement : stackTrace) {
            System.out.println(stackTraceElement.toString());
        }
        return stackTrace[0].toString().contains("ir.tapsell.sdk");
    }
}
