package v2;

import android.annotation.TargetApi;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.internal.BackgroundDetector;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.util.ProcessUtils;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import x2.a;
import x2.m;

/* loaded from: classes.dex */
public class b {

    /* renamed from: n, reason: collision with root package name */
    private static final List<String> f17865n = Arrays.asList("com.google.firebase.auth.FirebaseAuth", "com.google.firebase.iid.FirebaseInstanceId");

    /* renamed from: o, reason: collision with root package name */
    private static final List<String> f17866o = Collections.singletonList("com.google.firebase.crash.FirebaseCrash");

    /* renamed from: p, reason: collision with root package name */
    private static final List<String> f17867p = Arrays.asList("com.google.android.gms.measurement.AppMeasurement");

    /* renamed from: q, reason: collision with root package name */
    private static final List<String> f17868q = Arrays.asList(new String[0]);

    /* renamed from: r, reason: collision with root package name */
    private static final Set<String> f17869r = Collections.emptySet();

    /* renamed from: s, reason: collision with root package name */
    private static final Object f17870s = new Object();

    /* renamed from: t, reason: collision with root package name */
    private static final Executor f17871t = new d(0);

    /* renamed from: u, reason: collision with root package name */
    static final Map<String, b> f17872u = new m.a();

    /* renamed from: a, reason: collision with root package name */
    private final Context f17873a;

    /* renamed from: b, reason: collision with root package name */
    private final String f17874b;

    /* renamed from: c, reason: collision with root package name */
    private final v2.c f17875c;

    /* renamed from: d, reason: collision with root package name */
    private final m f17876d;

    /* renamed from: e, reason: collision with root package name */
    private final SharedPreferences f17877e;

    /* renamed from: f, reason: collision with root package name */
    private final y2.c f17878f;

    /* renamed from: g, reason: collision with root package name */
    private final AtomicBoolean f17879g = new AtomicBoolean(false);

    /* renamed from: h, reason: collision with root package name */
    private final AtomicBoolean f17880h = new AtomicBoolean();

    /* renamed from: j, reason: collision with root package name */
    private final List<Object> f17882j = new CopyOnWriteArrayList();

    /* renamed from: k, reason: collision with root package name */
    private final List<a> f17883k = new CopyOnWriteArrayList();

    /* renamed from: l, reason: collision with root package name */
    private final List<Object> f17884l = new CopyOnWriteArrayList();

    /* renamed from: m, reason: collision with root package name */
    private InterfaceC0215b f17885m = new c3.a();

    /* renamed from: i, reason: collision with root package name */
    private final AtomicBoolean f17881i = new AtomicBoolean(q());

    @KeepForSdk
    public interface a {
        @KeepForSdk
        void a(boolean z8);
    }

    @KeepForSdk
    @Deprecated
    /* renamed from: v2.b$b, reason: collision with other inner class name */
    public interface InterfaceC0215b {
    }

    @TargetApi(14)
    static class c implements BackgroundDetector.BackgroundStateChangeListener {

        /* renamed from: a, reason: collision with root package name */
        private static AtomicReference<c> f17886a = new AtomicReference<>();

        private c() {
        }

        static /* synthetic */ void b(Context context) {
            if (PlatformVersion.b() && (context.getApplicationContext() instanceof Application)) {
                Application application = (Application) context.getApplicationContext();
                if (f17886a.get() == null) {
                    c cVar = new c();
                    if (f17886a.compareAndSet(null, cVar)) {
                        BackgroundDetector.c(application);
                        BackgroundDetector.b().a(cVar);
                    }
                }
            }
        }

        @Override // com.google.android.gms.common.api.internal.BackgroundDetector.BackgroundStateChangeListener
        public final void a(boolean z8) {
            synchronized (b.f17870s) {
                Iterator it = new ArrayList(b.f17872u.values()).iterator();
                while (it.hasNext()) {
                    b bVar = (b) it.next();
                    if (bVar.f17879g.get()) {
                        bVar.o(z8);
                    }
                }
            }
        }
    }

    static class d implements Executor {

        /* renamed from: g, reason: collision with root package name */
        private static final Handler f17887g = new Handler(Looper.getMainLooper());

        private d() {
        }

        /* synthetic */ d(byte b8) {
            this();
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            f17887g.post(runnable);
        }
    }

    @TargetApi(24)
    static class e extends BroadcastReceiver {

        /* renamed from: b, reason: collision with root package name */
        private static AtomicReference<e> f17888b = new AtomicReference<>();

        /* renamed from: a, reason: collision with root package name */
        private final Context f17889a;

        private e(Context context) {
            this.f17889a = context;
        }

        static /* synthetic */ void a(Context context) {
            if (f17888b.get() == null) {
                e eVar = new e(context);
                if (f17888b.compareAndSet(null, eVar)) {
                    context.registerReceiver(eVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
            }
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            synchronized (b.f17870s) {
                Iterator<b> it = b.f17872u.values().iterator();
                while (it.hasNext()) {
                    it.next().s();
                }
            }
            this.f17889a.unregisterReceiver(this);
        }
    }

    private b(Context context, String str, v2.c cVar) {
        this.f17873a = (Context) Preconditions.k(context);
        this.f17874b = Preconditions.g(str);
        this.f17875c = (v2.c) Preconditions.k(cVar);
        this.f17877e = context.getSharedPreferences("com.google.firebase.common.prefs", 0);
        m mVar = new m(f17871t, a.C0224a.d(context).a(), x2.a.c(context, Context.class, new Class[0]), x2.a.c(this, b.class, new Class[0]), x2.a.c(cVar, v2.c.class, new Class[0]));
        this.f17876d = mVar;
        this.f17878f = (y2.c) mVar.a(y2.c.class);
    }

    public static b c() {
        b bVar;
        synchronized (f17870s) {
            bVar = f17872u.get("[DEFAULT]");
            if (bVar == null) {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + ProcessUtils.a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
        }
        return bVar;
    }

    public static b f(Context context) {
        synchronized (f17870s) {
            if (f17872u.containsKey("[DEFAULT]")) {
                return c();
            }
            v2.c cVarA = v2.c.a(context);
            if (cVarA == null) {
                Log.d("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                return null;
            }
            return g(context, cVarA);
        }
    }

    public static b g(Context context, v2.c cVar) {
        return h(context, cVar, "[DEFAULT]");
    }

    public static b h(Context context, v2.c cVar, String str) throws SecurityException, IllegalArgumentException {
        b bVar;
        c.b(context);
        String strTrim = str.trim();
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f17870s) {
            Map<String, b> map = f17872u;
            Preconditions.n(!map.containsKey(strTrim), "FirebaseApp name " + strTrim + " already exists!");
            Preconditions.l(context, "Application context cannot be null.");
            bVar = new b(context, strTrim, cVar);
            map.put(strTrim, bVar);
        }
        bVar.s();
        return bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> void l(Class<T> cls, T t8, Iterable<String> iterable, boolean z8) throws SecurityException, IllegalArgumentException {
        for (String str : iterable) {
            if (z8) {
                try {
                } catch (ClassNotFoundException unused) {
                    if (f17869r.contains(str)) {
                        throw new IllegalStateException(str + " is missing, but is required. Check if it has been removed by Proguard.");
                    }
                    Log.d("FirebaseApp", str + " is not linked. Skipping initialization.");
                } catch (IllegalAccessException e8) {
                    Log.wtf("FirebaseApp", "Failed to initialize " + str, e8);
                } catch (NoSuchMethodException unused2) {
                    throw new IllegalStateException(str + "#getInstance has been removed by Proguard. Add keep rule to prevent it.");
                } catch (InvocationTargetException e9) {
                    Log.wtf("FirebaseApp", "Firebase API initialization failure.", e9);
                }
                if (f17868q.contains(str)) {
                }
            }
            Method method = Class.forName(str).getMethod("getInstance", cls);
            int modifiers = method.getModifiers();
            if (Modifier.isPublic(modifiers) && Modifier.isStatic(modifiers)) {
                method.invoke(null, t8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(boolean z8) {
        Log.d("FirebaseApp", "Notifying background state change listeners.");
        Iterator<a> it = this.f17883k.iterator();
        while (it.hasNext()) {
            it.next().a(z8);
        }
    }

    private boolean q() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        if (this.f17877e.contains("firebase_data_collection_default_enabled")) {
            return this.f17877e.getBoolean("firebase_data_collection_default_enabled", true);
        }
        try {
            PackageManager packageManager = this.f17873a.getPackageManager();
            if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(this.f17873a.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("firebase_data_collection_default_enabled")) {
                return applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return true;
    }

    private void r() {
        Preconditions.n(!this.f17880h.get(), "FirebaseApp was deleted");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() throws SecurityException, IllegalArgumentException {
        boolean zJ = androidx.core.content.a.j(this.f17873a);
        if (zJ) {
            e.a(this.f17873a);
        } else {
            this.f17876d.e(j());
        }
        l(b.class, this, f17865n, zJ);
        if (j()) {
            l(b.class, this, f17866o, zJ);
            l(Context.class, this.f17873a, f17867p, zJ);
        }
    }

    @KeepForSdk
    public <T> T a(Class<T> cls) {
        r();
        return (T) this.f17876d.a(cls);
    }

    public Context b() {
        r();
        return this.f17873a;
    }

    public String d() {
        r();
        return this.f17874b;
    }

    public v2.c e() {
        r();
        return this.f17875c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof b) {
            return this.f17874b.equals(((b) obj).d());
        }
        return false;
    }

    public int hashCode() {
        return this.f17874b.hashCode();
    }

    @KeepForSdk
    public boolean i() {
        r();
        return this.f17881i.get();
    }

    @KeepForSdk
    public boolean j() {
        return "[DEFAULT]".equals(d());
    }

    public String toString() {
        return Objects.c(this).a("name", this.f17874b).a("options", this.f17875c).toString();
    }
}
