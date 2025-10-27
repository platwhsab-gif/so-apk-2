package com.google.firebase.iid;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.Keep;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.iid.FirebaseInstanceId;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
public class FirebaseInstanceId {

    /* renamed from: i, reason: collision with root package name */
    private static final long f10482i = TimeUnit.HOURS.toSeconds(8);

    /* renamed from: j, reason: collision with root package name */
    private static j f10483j;

    /* renamed from: k, reason: collision with root package name */
    @VisibleForTesting
    private static ScheduledThreadPoolExecutor f10484k;

    /* renamed from: a, reason: collision with root package name */
    private final Executor f10485a;

    /* renamed from: b, reason: collision with root package name */
    private final v2.b f10486b;

    /* renamed from: c, reason: collision with root package name */
    private final z2.p f10487c;

    /* renamed from: d, reason: collision with root package name */
    private z2.b f10488d;

    /* renamed from: e, reason: collision with root package name */
    private final d f10489e;

    /* renamed from: f, reason: collision with root package name */
    private final n f10490f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f10491g;

    /* renamed from: h, reason: collision with root package name */
    private final a f10492h;

    /* JADX INFO: Access modifiers changed from: private */
    class a {

        /* renamed from: a, reason: collision with root package name */
        private final boolean f10493a;

        /* renamed from: b, reason: collision with root package name */
        private final y2.d f10494b;

        /* renamed from: c, reason: collision with root package name */
        private y2.b<v2.a> f10495c;

        /* renamed from: d, reason: collision with root package name */
        private Boolean f10496d;

        a(y2.d dVar) {
            this.f10494b = dVar;
            boolean zC = c();
            this.f10493a = zC;
            Boolean boolB = b();
            this.f10496d = boolB;
            if (boolB == null && zC) {
                y2.b<v2.a> bVar = new y2.b(this) { // from class: com.google.firebase.iid.w

                    /* renamed from: a, reason: collision with root package name */
                    private final FirebaseInstanceId.a f10559a;

                    {
                        this.f10559a = this;
                    }

                    @Override // y2.b
                    public final void a(y2.a aVar) {
                        FirebaseInstanceId.a aVar2 = this.f10559a;
                        synchronized (aVar2) {
                            if (aVar2.a()) {
                                FirebaseInstanceId.this.u();
                            }
                        }
                    }
                };
                this.f10495c = bVar;
                dVar.a(v2.a.class, bVar);
            }
        }

        private final Boolean b() {
            ApplicationInfo applicationInfo;
            Bundle bundle;
            Context contextB = FirebaseInstanceId.this.f10486b.b();
            SharedPreferences sharedPreferences = contextB.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("auto_init")) {
                return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
            }
            try {
                PackageManager packageManager = contextB.getPackageManager();
                if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(contextB.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                    return null;
                }
                return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        private final boolean c() {
            try {
                int i8 = com.google.firebase.messaging.a.f10576d;
                return true;
            } catch (ClassNotFoundException unused) {
                Context contextB = FirebaseInstanceId.this.f10486b.b();
                Intent intent = new Intent("com.google.firebase.MESSAGING_EVENT");
                intent.setPackage(contextB.getPackageName());
                ResolveInfo resolveInfoResolveService = contextB.getPackageManager().resolveService(intent, 0);
                return (resolveInfoResolveService == null || resolveInfoResolveService.serviceInfo == null) ? false : true;
            }
        }

        final synchronized boolean a() {
            Boolean bool = this.f10496d;
            if (bool != null) {
                return bool.booleanValue();
            }
            return this.f10493a && FirebaseInstanceId.this.f10486b.i();
        }
    }

    FirebaseInstanceId(v2.b bVar, y2.d dVar) {
        this(bVar, new z2.p(bVar.b()), o.d(), o.d(), dVar);
    }

    private FirebaseInstanceId(v2.b bVar, z2.p pVar, Executor executor, Executor executor2, y2.d dVar) {
        this.f10491g = false;
        if (z2.p.b(bVar) == null) {
            throw new IllegalStateException("FirebaseInstanceId failed to initialize, FirebaseApp is missing project ID");
        }
        synchronized (FirebaseInstanceId.class) {
            if (f10483j == null) {
                f10483j = new j(bVar.b());
            }
        }
        this.f10486b = bVar;
        this.f10487c = pVar;
        if (this.f10488d == null) {
            z2.b bVar2 = (z2.b) bVar.a(z2.b.class);
            this.f10488d = (bVar2 == null || !bVar2.e()) ? new x(bVar, pVar, executor) : bVar2;
        }
        this.f10488d = this.f10488d;
        this.f10485a = executor2;
        this.f10490f = new n(f10483j);
        a aVar = new a(dVar);
        this.f10492h = aVar;
        this.f10489e = new d(executor);
        if (aVar.a()) {
            u();
        }
    }

    public static FirebaseInstanceId a() {
        return getInstance(v2.b.c());
    }

    private final synchronized void d() {
        if (!this.f10491g) {
            k(0L);
        }
    }

    private final Task<z2.a> f(final String str, String str2) {
        final String strT = t(str2);
        return Tasks.d(null).h(this.f10485a, new Continuation(this, str, strT) { // from class: com.google.firebase.iid.t

            /* renamed from: a, reason: collision with root package name */
            private final FirebaseInstanceId f10547a;

            /* renamed from: b, reason: collision with root package name */
            private final String f10548b;

            /* renamed from: c, reason: collision with root package name */
            private final String f10549c;

            {
                this.f10547a = this;
                this.f10548b = str;
                this.f10549c = strT;
            }

            @Override // com.google.android.gms.tasks.Continuation
            public final Object a(Task task) {
                return this.f10547a.g(this.f10548b, this.f10549c, task);
            }
        });
    }

    @Keep
    public static FirebaseInstanceId getInstance(v2.b bVar) {
        return (FirebaseInstanceId) bVar.a(FirebaseInstanceId.class);
    }

    private final <T> T i(Task<T> task) throws IOException {
        try {
            return (T) Tasks.b(task, 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | TimeoutException unused) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        } catch (ExecutionException e8) {
            Throwable cause = e8.getCause();
            if (cause instanceof IOException) {
                if ("INSTANCE_ID_RESET".equals(cause.getMessage())) {
                    A();
                }
                throw ((IOException) cause);
            }
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new IOException(e8);
        }
    }

    static void l(Runnable runnable, long j8) {
        synchronized (FirebaseInstanceId.class) {
            if (f10484k == null) {
                f10484k = new ScheduledThreadPoolExecutor(1, new NamedThreadFactory("FirebaseInstanceId"));
            }
            f10484k.schedule(runnable, j8, TimeUnit.SECONDS);
        }
    }

    @VisibleForTesting
    private static k p(String str, String str2) {
        return f10483j.f("", str, str2);
    }

    private static String t(String str) {
        return (str.isEmpty() || str.equalsIgnoreCase("fcm") || str.equalsIgnoreCase("gcm")) ? "*" : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u() {
        k kVarX = x();
        if (D() || n(kVarX) || this.f10490f.c()) {
            d();
        }
    }

    private static String w() {
        return z2.p.a(f10483j.i("").a());
    }

    static boolean z() {
        if (Log.isLoggable("FirebaseInstanceId", 3)) {
            return true;
        }
        return Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseInstanceId", 3);
    }

    final synchronized void A() {
        f10483j.e();
        if (this.f10492h.a()) {
            d();
        }
    }

    final boolean B() {
        return this.f10488d.e();
    }

    final void C() {
        f10483j.j("");
        d();
    }

    final boolean D() {
        return this.f10488d.d();
    }

    public Task<z2.a> b() {
        return f(z2.p.b(this.f10486b), "*");
    }

    public String c(String str, String str2) throws IOException {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return ((z2.a) i(f(str, str2))).a();
        }
        throw new IOException("MAIN_THREAD");
    }

    public final synchronized Task<Void> e(String str) {
        Task<Void> taskA;
        taskA = this.f10490f.a(str);
        d();
        return taskA;
    }

    final /* synthetic */ Task g(final String str, final String str2, Task task) throws Exception {
        final String strW = w();
        k kVarP = p(str, str2);
        if (!this.f10488d.d() && !n(kVarP)) {
            return Tasks.d(new d0(strW, kVarP.f10533a));
        }
        final String strB = k.b(kVarP);
        return this.f10489e.b(str, str2, new f(this, strW, strB, str, str2) { // from class: com.google.firebase.iid.u

            /* renamed from: a, reason: collision with root package name */
            private final FirebaseInstanceId f10550a;

            /* renamed from: b, reason: collision with root package name */
            private final String f10551b;

            /* renamed from: c, reason: collision with root package name */
            private final String f10552c;

            /* renamed from: d, reason: collision with root package name */
            private final String f10553d;

            /* renamed from: e, reason: collision with root package name */
            private final String f10554e;

            {
                this.f10550a = this;
                this.f10551b = strW;
                this.f10552c = strB;
                this.f10553d = str;
                this.f10554e = str2;
            }

            @Override // com.google.firebase.iid.f
            public final Task N0() {
                return this.f10550a.h(this.f10551b, this.f10552c, this.f10553d, this.f10554e);
            }
        });
    }

    final /* synthetic */ Task h(final String str, String str2, final String str3, final String str4) {
        return this.f10488d.c(str, str2, str3, str4).o(this.f10485a, new SuccessContinuation(this, str3, str4, str) { // from class: com.google.firebase.iid.v

            /* renamed from: a, reason: collision with root package name */
            private final FirebaseInstanceId f10555a;

            /* renamed from: b, reason: collision with root package name */
            private final String f10556b;

            /* renamed from: c, reason: collision with root package name */
            private final String f10557c;

            /* renamed from: d, reason: collision with root package name */
            private final String f10558d;

            {
                this.f10555a = this;
                this.f10556b = str3;
                this.f10557c = str4;
                this.f10558d = str;
            }

            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task a(Object obj) {
                return this.f10555a.o(this.f10556b, this.f10557c, this.f10558d, (String) obj);
            }
        });
    }

    final synchronized void k(long j8) {
        l(new l(this, this.f10487c, this.f10490f, Math.min(Math.max(30L, j8 << 1), f10482i)), j8);
        this.f10491g = true;
    }

    final synchronized void m(boolean z8) {
        this.f10491g = z8;
    }

    final boolean n(k kVar) {
        return kVar == null || kVar.d(this.f10487c.d());
    }

    final /* synthetic */ Task o(String str, String str2, String str3, String str4) throws Exception {
        f10483j.c("", str, str2, str4, this.f10487c.d());
        return Tasks.d(new d0(str3, str4));
    }

    final void r(String str) throws IOException {
        k kVarX = x();
        if (n(kVarX)) {
            throw new IOException("token not available");
        }
        i(this.f10488d.b(w(), kVarX.f10533a, str));
    }

    final void s(String str) throws IOException {
        k kVarX = x();
        if (n(kVarX)) {
            throw new IOException("token not available");
        }
        i(this.f10488d.a(w(), kVarX.f10533a, str));
    }

    final v2.b v() {
        return this.f10486b;
    }

    final k x() {
        return p(z2.p.b(this.f10486b), "*");
    }

    final String y() throws IOException {
        return c(z2.p.b(this.f10486b), "*");
    }
}
