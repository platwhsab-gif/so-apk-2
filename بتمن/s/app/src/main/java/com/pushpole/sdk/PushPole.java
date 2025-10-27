package com.pushpole.sdk;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import c4.d;
import com.google.firebase.iid.FirebaseInstanceId;
import g4.j;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Date;
import o3.m;
import o3.n;
import org.json.JSONObject;
import t3.h;
import u3.d;
import v2.c;

/* loaded from: classes.dex */
public class PushPole {

    /* renamed from: c, reason: collision with root package name */
    public static g f10764c;

    /* renamed from: d, reason: collision with root package name */
    private static volatile PushPole f10765d;

    /* renamed from: e, reason: collision with root package name */
    private static v2.b f10766e;

    /* renamed from: a, reason: collision with root package name */
    private long f10767a = 0;

    /* renamed from: b, reason: collision with root package name */
    private boolean f10768b;

    static class a implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ Context f10769g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ n3.a f10770h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ h f10771i;

        /* renamed from: com.pushpole.sdk.PushPole$a$a, reason: collision with other inner class name */
        final class C0086a extends b4.b {
            C0086a() {
            }

            @Override // b4.b
            public final void b(Context context) {
                a aVar = a.this;
                aVar.f10770h.a(aVar.f10771i);
            }
        }

        a(Context context, n3.a aVar, h hVar) {
            this.f10769g = context;
            this.f10770h = aVar;
            this.f10771i = hVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            b4.e.e(this.f10769g).g(new C0086a());
        }
    }

    static class b extends b4.b {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ n3.a f10773b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ h f10774c;

        b(n3.a aVar, h hVar) {
            this.f10773b = aVar;
            this.f10774c = hVar;
        }

        @Override // b4.b
        public final void b(Context context) {
            this.f10773b.a(this.f10774c);
        }
    }

    final class c extends b4.b {
        c() {
        }

        @Override // b4.b
        public final void b(Context context) {
            new q3.c(context).a();
        }
    }

    final class d extends b4.b {
        d() {
        }

        @Override // b4.b
        public final void b(Context context) {
            n nVar = new n(context);
            if (!k3.f.b(nVar.f15389a).m()) {
                nVar.a();
            }
        }
    }

    final class e extends b4.b {
        e() {
        }

        @Override // b4.b
        public final void b(Context context) {
            w3.c.a(new m(context).f15388a).e(Constants.a("\u0087DD"), String.valueOf(System.currentTimeMillis()));
            com.pushpole.sdk.internal.log.f.g("OpenApp data inserted in ScheduledData DB", new com.pushpole.sdk.internal.log.c("data", String.valueOf(System.currentTimeMillis())));
        }
    }

    static class f extends b4.b {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ k3.a f10778b;

        f(k3.a aVar) {
            this.f10778b = aVar;
        }

        @Override // b4.b
        public final void b(Context context) {
            j jVar = new j();
            jVar.put(Constants.a("\u0081t\u0080x"), this.f10778b.b());
            jVar.put(Constants.a("tv\u0087|\u0082\u0081"), this.f10778b.a().toString().toLowerCase());
            w3.c.a(context).d(Constants.a("\u0087GD"), jVar);
        }
    }

    public interface g {
        void a(JSONObject jSONObject);

        void b(k3.d dVar, k3.c cVar);

        void c(k3.d dVar);

        void d(k3.d dVar);

        void e(k3.d dVar);
    }

    private PushPole() {
    }

    public static com.google.firebase.messaging.a a(Context context, k3.f fVar) throws k3.e {
        return b(j(context, fVar));
    }

    private static com.google.firebase.messaging.a b(v2.b bVar) throws SecurityException, k3.e {
        try {
            if (bVar == null) {
                throw new k3.e("Cannot initialize Firebase Messaging with null Firebase App");
            }
            FirebaseInstanceId firebaseInstanceId = FirebaseInstanceId.getInstance(bVar);
            Constructor declaredConstructor = com.google.firebase.messaging.a.class.getDeclaredConstructor(FirebaseInstanceId.class);
            declaredConstructor.setAccessible(true);
            return (com.google.firebase.messaging.a) declaredConstructor.newInstance(firebaseInstanceId);
        } catch (IllegalAccessException e8) {
            throw new k3.e("Initializing Firebase Messaging failed", e8);
        } catch (InstantiationException e9) {
            throw new k3.e("Initializing Firebase Messaging failed", e9);
        } catch (NoSuchMethodException e10) {
            try {
                FirebaseInstanceId firebaseInstanceId2 = FirebaseInstanceId.getInstance(bVar);
                Constructor declaredConstructor2 = com.google.firebase.messaging.a.class.getDeclaredConstructor(v2.b.class, FirebaseInstanceId.class, Class.forName("com.google.android.datatransport.TransportFactory"));
                declaredConstructor2.setAccessible(true);
                return (com.google.firebase.messaging.a) declaredConstructor2.newInstance(bVar, firebaseInstanceId2, null);
            } catch (Exception unused) {
                throw new k3.e("Initializing Firebase Messaging failed", e10);
            }
        } catch (InvocationTargetException e11) {
            throw new k3.e("Initializing Firebase Messaging failed", e11);
        }
    }

    private static v2.b c(Context context, String str, String str2) throws k3.e {
        v2.b bVar = f10766e;
        if (bVar != null) {
            return bVar;
        }
        c.a aVarC = new c.a().b("noapikey").d(str).c(str2);
        try {
            try {
                v2.b.c();
                f10766e = v2.b.h(context, aVarC.a(), "PushPole");
            } catch (IllegalStateException unused) {
                f10766e = v2.b.g(context, aVarC.a());
            }
            if (f10766e == null) {
                com.pushpole.sdk.internal.log.f.q("Initializing FCM unsuccessful", new Object[0]);
            } else {
                com.pushpole.sdk.internal.log.f.m("Firebase is ready", new Object[0]);
            }
        } catch (Exception e8) {
            if (f10766e == null) {
                throw new k3.e("Initializing Firebase App failed", e8);
            }
            com.pushpole.sdk.internal.log.f.t("Initializing Firebase failed", e8);
            Log.e("PushPole", "Initializing Firebase failed", e8);
        }
        v2.b bVar2 = f10766e;
        if (bVar2 != null) {
            return bVar2;
        }
        throw new k3.e("Unable to initialize Firebase App");
    }

    public static void createNotificationChannel(Context context, String str, String str2, String str3, int i8, boolean z8, boolean z9, boolean z10, int i9, long[] jArr) {
        if (Build.VERSION.SDK_INT >= 26) {
            if (i8 < 0 || i8 > 5) {
                i8 = 3;
            }
            NotificationChannel notificationChannel = new NotificationChannel(str, str2, i8);
            if (str3 != null) {
                notificationChannel.setDescription(str3);
            }
            notificationChannel.enableLights(z8);
            notificationChannel.setLightColor(i9);
            notificationChannel.setShowBadge(z10);
            notificationChannel.enableVibration(z9);
            if (jArr != null && jArr.length > 0) {
                notificationChannel.setVibrationPattern(jArr);
            }
            ((NotificationManager) context.getSystemService("notification")).createNotificationChannel(notificationChannel);
        }
    }

    public static void d(Context context) {
        try {
            y3.b.e(context).k(Constants.a("vt\u0088\u0086x"), Constants.a("u~z\u0085\u0082\u0088\u0081wr|\u0081|\u0087"));
            i().g(context, false, true);
        } catch (Throwable th) {
            com.pushpole.sdk.internal.log.b bVar = new com.pushpole.sdk.internal.log.b();
            bVar.f10869d = "Background Initialization of PushPole failed " + th.getLocalizedMessage();
            bVar.f10871f = th;
            bVar.f10872g = new Date().getTime();
            com.pushpole.sdk.internal.log.f.a().k(bVar);
        }
    }

    private static void e(Context context, j jVar, String str) {
        new d.a();
        j jVar2 = new j();
        jVar2.put(str, jVar);
        new w3.d(context).a(d.a.c(jVar2));
    }

    private static void f(Context context, boolean z8) {
        j jVar = new j();
        jVar.p(Constants.a("x\u0081tu\u007fxw"), z8);
        e(context, jVar, Constants.a("\u0087FF"));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0103 A[Catch: Exception -> 0x0332, all -> 0x035b, TryCatch #4 {Exception -> 0x0332, blocks: (B:30:0x00fd, B:32:0x0103, B:34:0x011a, B:36:0x012f, B:38:0x013b, B:35:0x0125, B:39:0x0154, B:41:0x017c, B:43:0x0194, B:45:0x019e, B:46:0x01aa, B:48:0x01bd, B:50:0x01ec, B:51:0x020b, B:52:0x0218, B:54:0x0228, B:56:0x0257, B:60:0x026e, B:61:0x02a5, B:62:0x02b2, B:64:0x02be, B:66:0x02ce, B:69:0x02d7, B:73:0x02f2, B:76:0x0307), top: B:95:0x00fd, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x017c A[Catch: Exception -> 0x0332, all -> 0x035b, TryCatch #4 {Exception -> 0x0332, blocks: (B:30:0x00fd, B:32:0x0103, B:34:0x011a, B:36:0x012f, B:38:0x013b, B:35:0x0125, B:39:0x0154, B:41:0x017c, B:43:0x0194, B:45:0x019e, B:46:0x01aa, B:48:0x01bd, B:50:0x01ec, B:51:0x020b, B:52:0x0218, B:54:0x0228, B:56:0x0257, B:60:0x026e, B:61:0x02a5, B:62:0x02b2, B:64:0x02be, B:66:0x02ce, B:69:0x02d7, B:73:0x02f2, B:76:0x0307), top: B:95:0x00fd, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0194 A[Catch: Exception -> 0x0332, all -> 0x035b, TryCatch #4 {Exception -> 0x0332, blocks: (B:30:0x00fd, B:32:0x0103, B:34:0x011a, B:36:0x012f, B:38:0x013b, B:35:0x0125, B:39:0x0154, B:41:0x017c, B:43:0x0194, B:45:0x019e, B:46:0x01aa, B:48:0x01bd, B:50:0x01ec, B:51:0x020b, B:52:0x0218, B:54:0x0228, B:56:0x0257, B:60:0x026e, B:61:0x02a5, B:62:0x02b2, B:64:0x02be, B:66:0x02ce, B:69:0x02d7, B:73:0x02f2, B:76:0x0307), top: B:95:0x00fd, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02be A[Catch: Exception -> 0x0332, all -> 0x035b, TryCatch #4 {Exception -> 0x0332, blocks: (B:30:0x00fd, B:32:0x0103, B:34:0x011a, B:36:0x012f, B:38:0x013b, B:35:0x0125, B:39:0x0154, B:41:0x017c, B:43:0x0194, B:45:0x019e, B:46:0x01aa, B:48:0x01bd, B:50:0x01ec, B:51:0x020b, B:52:0x0218, B:54:0x0228, B:56:0x0257, B:60:0x026e, B:61:0x02a5, B:62:0x02b2, B:64:0x02be, B:66:0x02ce, B:69:0x02d7, B:73:0x02f2, B:76:0x0307), top: B:95:0x00fd, outer: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized void g(android.content.Context r18, boolean r19, boolean r20) throws g4.m {
        /*
            Method dump skipped, instructions count: 862
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pushpole.sdk.PushPole.g(android.content.Context, boolean, boolean):void");
    }

    public static boolean h() {
        return f10765d != null && f10765d.f10768b;
    }

    private static PushPole i() {
        if (f10765d == null) {
            synchronized (PushPole.class) {
                if (f10765d == null) {
                    f10765d = new PushPole();
                }
            }
        }
        return f10765d;
    }

    public static void initialize(Context context, boolean z8) {
        try {
            i().g(context, z8, false);
        } catch (Throwable th) {
            com.pushpole.sdk.internal.log.b bVar = new com.pushpole.sdk.internal.log.b();
            bVar.f10869d = "Initializing PushPole failed - " + th.getLocalizedMessage();
            bVar.f10871f = th;
            bVar.f10872g = new Date().getTime();
            com.pushpole.sdk.internal.log.f.a().k(bVar);
            Log.e("PushPole", "Initializing PushPole failed: " + th.getLocalizedMessage());
        }
    }

    public static boolean isPushPoleInitialized(Context context) {
        return k3.f.b(context).f() > 0;
    }

    private static v2.b j(Context context, k3.f fVar) throws k3.e {
        try {
            return c(context, fVar.i(), fVar.f14017a.getPackageName());
        } catch (g4.m unused) {
            com.pushpole.sdk.internal.log.f.t("Getting Sender Id failed when trying to initialize firebase", new Object[0]);
            return null;
        }
    }

    public static v2.b k(Context context) throws k3.e {
        return j(context, k3.f.b(context));
    }

    public static com.google.firebase.messaging.a l(Context context) throws k3.e {
        return b(k(context));
    }

    public static void removeNotificationChannel(Context context, String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            ((NotificationManager) context.getSystemService("notification")).deleteNotificationChannel(str);
        }
    }

    public static void sendAdvancedNotifToUser(Context context, String str, String str2) throws g4.a {
        j jVarD = j.d(str2);
        j jVar = new j();
        jVar.put(Constants.a("\u0088\u0086x\u0085r\u0080\u0086z"), jVarD);
        jVar.put(Constants.a("\u0085xvx|\u0089x\u0085r\u0083|w"), str);
        e(context, jVar, Constants.a("\u0087GC"));
    }

    public static void sendCustomJsonToUser(Context context, String str, String str2) throws g4.a {
        j jVarD = j.d("{ \"notification\":{ \"show_app\":false }}");
        jVarD.put(Constants.a(Constants.F_CUSTOM_CONTENT), str2);
        j jVar = new j();
        jVar.put(Constants.a("\u0088\u0086x\u0085r\u0080\u0086z"), jVarD);
        jVar.put(Constants.a("\u0085xvx|\u0089x\u0085r\u0083|w"), str);
        e(context, jVar, Constants.a("\u0087GC"));
    }

    public static void sendEvent(Context context, String str) {
        sendEvent(context, new k3.a(str));
    }

    public static void sendEvent(Context context, k3.a aVar) {
        if (h()) {
            b4.e.e(context).g(new f(aVar));
        } else {
            Log.e("PushPole", "Could not send sendEvent because PushPole is not initialized");
        }
    }

    public static void sendSimpleNotifToUser(Context context, String str, String str2, String str3) {
        j jVar = new j();
        jVar.put(Constants.a("\u0087|\u0087\u007fx"), str2);
        jVar.put(Constants.a("v\u0082\u0081\u0087x\u0081\u0087"), str3);
        j jVar2 = new j();
        jVar2.put(Constants.a("\u0088\u0086x\u0085r\u0080\u0086z"), jVar);
        jVar2.put(Constants.a("\u0085xvx|\u0089x\u0085r\u0083|w"), str);
        e(context, jVar2, Constants.a("\u0087GC"));
    }

    public static void setNotificationOff(Context context) {
        y3.b.e(context).l(Constants.a("\u0081\u0082\u0087|yr\u0082yy"), true);
        f(context, false);
    }

    public static void setNotificationOn(Context context) {
        y3.b.e(context).l(Constants.a("\u0081\u0082\u0087|yr\u0082yy"), false);
        f(context, true);
    }

    public static void subscribe(Context context, String str) {
        try {
            if (f10765d != null && f10765d.f10768b) {
                new x3.c(context).d(str);
                return;
            }
            Log.e("PushPole", "PushPole must be initialized before subscribing to a topic. Please call subscribe later.");
        } catch (Exception e8) {
            com.pushpole.sdk.internal.log.b bVar = new com.pushpole.sdk.internal.log.b();
            bVar.f10869d = "Subscribe to topic failed - " + e8.getLocalizedMessage();
            bVar.f10871f = e8;
            bVar.f10872g = new Date().getTime();
            com.pushpole.sdk.internal.log.f.a().k(bVar);
            Log.e("PushPole", "Subscribe to topic failed ");
        }
    }

    public static void unsubscribe(Context context, String str) {
        try {
            if (f10765d != null && f10765d.f10768b) {
                x3.c cVar = new x3.c(context);
                String packageName = cVar.f18737a.getPackageName();
                if (packageName != null && !packageName.isEmpty()) {
                    String str2 = "/topics/" + str + "_" + packageName.toLowerCase();
                    if (str2 == null || !x3.c.f18736b.matcher(str).matches()) {
                        Log.e("PushPole", "bad channel name, channel name must just contains [a-zA-Z0-9-_.~%]{1,900}");
                        return;
                    }
                    try {
                        Log.i("PushPole", "Trying to unsubscribe from topic: ".concat(String.valueOf(str)));
                        cVar.c(str2);
                        return;
                    } catch (IOException | k3.e unused) {
                        j jVar = new j();
                        jVar.put(Constants.a("\u0087t\u0086~rtv\u0087|\u0082\u0081"), "unsubscribe");
                        jVar.put(Constants.a("\u0087\u0082\u0083|v\u0086"), str2);
                        b4.e.e(cVar.f18737a).h(f4.e.class, jVar, new d.a().g(960000L).c(60000L).f3178a);
                        return;
                    }
                }
                com.pushpole.sdk.internal.log.f.s("PushPole: Error in getting PackageName in topic unSubscriber.  unSubscription failed.", new com.pushpole.sdk.internal.log.c("Package name", packageName, "Channel name", str));
                Log.e("PushPole", "Unsubscribe from topic failed");
                return;
            }
            Log.e("PushPole", "PushPole must be initialized before unsubscribing from a topic. Please call unsubscribe later.");
        } catch (Exception e8) {
            com.pushpole.sdk.internal.log.b bVar = new com.pushpole.sdk.internal.log.b();
            bVar.f10869d = "Unsubscribe from topic failed - " + e8.getLocalizedMessage();
            bVar.f10871f = e8;
            bVar.f10872g = new Date().getTime();
            com.pushpole.sdk.internal.log.f.a().k(bVar);
            Log.e("PushPole", "UnSubscribe from topic failed ");
        }
    }
}
