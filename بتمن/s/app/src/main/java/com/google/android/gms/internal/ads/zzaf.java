package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public class zzaf {

    /* renamed from: a, reason: collision with root package name */
    private static String f7671a = "Volley";

    /* renamed from: b, reason: collision with root package name */
    public static boolean f7672b = Log.isLoggable("Volley", 2);

    static class a {

        /* renamed from: c, reason: collision with root package name */
        public static final boolean f7673c = zzaf.f7672b;

        /* renamed from: a, reason: collision with root package name */
        private final List<m1> f7674a = new ArrayList();

        /* renamed from: b, reason: collision with root package name */
        private boolean f7675b = false;

        a() {
        }

        public final synchronized void a(String str, long j8) {
            if (this.f7675b) {
                throw new IllegalStateException("Marker added to finished log");
            }
            this.f7674a.add(new m1(str, j8, SystemClock.elapsedRealtime()));
        }

        public final synchronized void b(String str) {
            long j8;
            this.f7675b = true;
            if (this.f7674a.size() == 0) {
                j8 = 0;
            } else {
                long j9 = this.f7674a.get(0).f6888c;
                List<m1> list = this.f7674a;
                j8 = list.get(list.size() - 1).f6888c - j9;
            }
            if (j8 <= 0) {
                return;
            }
            long j10 = this.f7674a.get(0).f6888c;
            zzaf.a("(%-4d ms) %s", Long.valueOf(j8), str);
            for (m1 m1Var : this.f7674a) {
                long j11 = m1Var.f6888c;
                zzaf.a("(+%-4d) [%2d] %s", Long.valueOf(j11 - j10), Long.valueOf(m1Var.f6887b), m1Var.f6886a);
                j10 = j11;
            }
        }

        protected final void finalize() throws Throwable {
            if (this.f7675b) {
                return;
            }
            b("Request on the loose");
            zzaf.b("Marker log finalized without finish() - uncaught exit point for request", new Object[0]);
        }
    }

    public static void a(String str, Object... objArr) {
        Log.d(f7671a, d(str, objArr));
    }

    public static void b(String str, Object... objArr) {
        Log.e(f7671a, d(str, objArr));
    }

    public static void c(String str, Object... objArr) {
        if (f7672b) {
            Log.v(f7671a, d(str, objArr));
        }
    }

    private static String d(String str, Object... objArr) {
        String string;
        if (objArr != null) {
            str = String.format(Locale.US, str, objArr);
        }
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        int i8 = 2;
        while (true) {
            if (i8 >= stackTrace.length) {
                string = "<unknown>";
                break;
            }
            if (!stackTrace[i8].getClass().equals(zzaf.class)) {
                String className = stackTrace[i8].getClassName();
                String strSubstring = className.substring(className.lastIndexOf(46) + 1);
                String strSubstring2 = strSubstring.substring(strSubstring.lastIndexOf(36) + 1);
                String methodName = stackTrace[i8].getMethodName();
                StringBuilder sb = new StringBuilder(String.valueOf(strSubstring2).length() + 1 + String.valueOf(methodName).length());
                sb.append(strSubstring2);
                sb.append(".");
                sb.append(methodName);
                string = sb.toString();
                break;
            }
            i8++;
        }
        return String.format(Locale.US, "[%d] %s: %s", Long.valueOf(Thread.currentThread().getId()), string, str);
    }

    public static void e(Throwable th, String str, Object... objArr) {
        Log.e(f7671a, d(str, objArr), th);
    }
}
