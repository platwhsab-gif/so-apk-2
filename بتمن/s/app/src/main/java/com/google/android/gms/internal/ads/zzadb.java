package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.wrappers.Wrappers;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@zzadh
/* loaded from: classes.dex */
public final class zzadb implements zzadf {

    /* renamed from: f, reason: collision with root package name */
    private static final Object f7546f = new Object();

    /* renamed from: g, reason: collision with root package name */
    @VisibleForTesting
    private static zzadf f7547g;

    /* renamed from: h, reason: collision with root package name */
    @VisibleForTesting
    private static zzadf f7548h;

    /* renamed from: a, reason: collision with root package name */
    private final Object f7549a;

    /* renamed from: b, reason: collision with root package name */
    private final Context f7550b;

    /* renamed from: c, reason: collision with root package name */
    private final WeakHashMap<Thread, Boolean> f7551c;

    /* renamed from: d, reason: collision with root package name */
    private final ExecutorService f7552d;

    /* renamed from: e, reason: collision with root package name */
    private final zzang f7553e;

    private zzadb(Context context) {
        this(context, zzang.r());
    }

    private zzadb(Context context, zzang zzangVar) {
        this.f7549a = new Object();
        this.f7551c = new WeakHashMap<>();
        this.f7552d = Executors.newCachedThreadPool();
        this.f7550b = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.f7553e = zzangVar;
    }

    @VisibleForTesting
    private final Uri.Builder c(String str, String str2, String str3, int i8) {
        boolean zF;
        String packageName;
        try {
            zF = Wrappers.a(this.f7550b).f();
        } catch (Throwable th) {
            zzane.d("Error fetching instant app info", th);
            zF = false;
        }
        try {
            packageName = this.f7550b.getPackageName();
        } catch (Throwable unused) {
            zzane.i("Cannot obtain package name, proceeding.");
            packageName = "unknown";
        }
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("https").path("//pagead2.googlesyndication.com/pagead/gen_204").appendQueryParameter("is_aia", Boolean.toString(zF)).appendQueryParameter("id", "gmob-apps-report-exception").appendQueryParameter("os", Build.VERSION.RELEASE).appendQueryParameter("api", String.valueOf(Build.VERSION.SDK_INT));
        String str4 = Build.MANUFACTURER;
        String string = Build.MODEL;
        if (!string.startsWith(str4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + 1 + string.length());
            sb.append(str4);
            sb.append(" ");
            sb.append(string);
            string = sb.toString();
        }
        return builderAppendQueryParameter.appendQueryParameter("device", string).appendQueryParameter("js", this.f7553e.f8152g).appendQueryParameter("appid", packageName).appendQueryParameter("exceptiontype", str).appendQueryParameter("stacktrace", str2).appendQueryParameter("eids", TextUtils.join(",", zznk.c())).appendQueryParameter("exceptionkey", str3).appendQueryParameter("cl", "193400285").appendQueryParameter("rc", "dev").appendQueryParameter("session_id", zzkb.d()).appendQueryParameter("sampling_rate", Integer.toString(i8)).appendQueryParameter("pb_tm", String.valueOf(zzkb.g().c(zznk.O4)));
    }

    public static zzadf e(Context context, zzang zzangVar) {
        synchronized (f7546f) {
            if (f7548h == null) {
                if (((Boolean) zzkb.g().c(zznk.f9484h)).booleanValue()) {
                    zzadb zzadbVar = new zzadb(context, zzangVar);
                    Thread thread = Looper.getMainLooper().getThread();
                    if (thread != null) {
                        synchronized (zzadbVar.f7549a) {
                            zzadbVar.f7551c.put(thread, Boolean.TRUE);
                        }
                        thread.setUncaughtExceptionHandler(new k0(zzadbVar, thread.getUncaughtExceptionHandler()));
                    }
                    Thread.setDefaultUncaughtExceptionHandler(new j0(zzadbVar, Thread.getDefaultUncaughtExceptionHandler()));
                    f7548h = zzadbVar;
                } else {
                    f7548h = new zzadg();
                }
            }
        }
        return f7548h;
    }

    public static zzadf f(Context context) {
        synchronized (f7546f) {
            if (f7547g == null) {
                if (((Boolean) zzkb.g().c(zznk.f9484h)).booleanValue()) {
                    f7547g = new zzadb(context);
                } else {
                    f7547g = new zzadg();
                }
            }
        }
        return f7547g;
    }

    @Override // com.google.android.gms.internal.ads.zzadf
    public final void a(Throwable th, String str) {
        b(th, str, 1.0f);
    }

    @Override // com.google.android.gms.internal.ads.zzadf
    public final void b(Throwable th, String str, float f8) {
        if (zzamu.u(th) == null) {
            return;
        }
        String name = th.getClass().getName();
        StringWriter stringWriter = new StringWriter();
        zzazr.a(th, new PrintWriter(stringWriter));
        String string = stringWriter.toString();
        int i8 = 0;
        boolean z8 = Math.random() < ((double) f8);
        int i9 = f8 > 0.0f ? (int) (1.0f / f8) : 1;
        if (z8) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(c(name, string, str, i9).toString());
            int size = arrayList.size();
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                this.f7552d.submit(new l0(this, new zzanf(), (String) obj));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected final void d(java.lang.Thread r10, java.lang.Throwable r11) {
        /*
            r9 = this;
            r10 = 1
            r0 = 0
            if (r11 == 0) goto L3c
            r1 = r11
            r2 = 0
            r3 = 0
        L7:
            if (r1 == 0) goto L37
            java.lang.StackTraceElement[] r4 = r1.getStackTrace()
            int r5 = r4.length
            r6 = 0
        Lf:
            if (r6 >= r5) goto L32
            r7 = r4[r6]
            java.lang.String r8 = r7.getClassName()
            boolean r8 = com.google.android.gms.internal.ads.zzamu.w(r8)
            if (r8 == 0) goto L1e
            r2 = 1
        L1e:
            java.lang.Class<com.google.android.gms.internal.ads.zzadb> r8 = com.google.android.gms.internal.ads.zzadb.class
            java.lang.String r8 = r8.getName()
            java.lang.String r7 = r7.getClassName()
            boolean r7 = r8.equals(r7)
            if (r7 == 0) goto L2f
            r3 = 1
        L2f:
            int r6 = r6 + 1
            goto Lf
        L32:
            java.lang.Throwable r1 = r1.getCause()
            goto L7
        L37:
            if (r2 == 0) goto L3c
            if (r3 != 0) goto L3c
            goto L3d
        L3c:
            r10 = 0
        L3d:
            if (r10 == 0) goto L46
            r10 = 1065353216(0x3f800000, float:1.0)
            java.lang.String r0 = ""
            r9.b(r11, r0, r10)
        L46:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzadb.d(java.lang.Thread, java.lang.Throwable):void");
    }
}
