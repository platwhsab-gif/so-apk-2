package io.flutter.plugins.imagepicker;

import a5.a;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import i5.j;
import i5.k;
import i5.o;
import java.io.File;

/* loaded from: classes.dex */
public class ImagePickerPlugin implements k.c, a5.a, b5.a {

    /* renamed from: g, reason: collision with root package name */
    private k f12669g;

    /* renamed from: h, reason: collision with root package name */
    private e f12670h;

    /* renamed from: i, reason: collision with root package name */
    private a.b f12671i;

    /* renamed from: j, reason: collision with root package name */
    private b5.c f12672j;

    /* renamed from: k, reason: collision with root package name */
    private Application f12673k;

    /* renamed from: l, reason: collision with root package name */
    private Activity f12674l;

    /* renamed from: m, reason: collision with root package name */
    private Lifecycle f12675m;

    /* renamed from: n, reason: collision with root package name */
    private LifeCycleObserver f12676n;

    private class LifeCycleObserver implements Application.ActivityLifecycleCallbacks, DefaultLifecycleObserver {

        /* renamed from: g, reason: collision with root package name */
        private final Activity f12677g;

        LifeCycleObserver(Activity activity) {
            this.f12677g = activity;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f12677g != activity || activity.getApplicationContext() == null) {
                return;
            }
            ((Application) activity.getApplicationContext()).unregisterActivityLifecycleCallbacks(this);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            if (this.f12677g == activity) {
                ImagePickerPlugin.this.f12670h.z();
            }
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver, androidx.lifecycle.FullLifecycleObserver
        public void onCreate(LifecycleOwner lifecycleOwner) {
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver, androidx.lifecycle.FullLifecycleObserver
        public void onDestroy(LifecycleOwner lifecycleOwner) {
            onActivityDestroyed(this.f12677g);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver, androidx.lifecycle.FullLifecycleObserver
        public void onPause(LifecycleOwner lifecycleOwner) {
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver, androidx.lifecycle.FullLifecycleObserver
        public void onResume(LifecycleOwner lifecycleOwner) {
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver, androidx.lifecycle.FullLifecycleObserver
        public void onStart(LifecycleOwner lifecycleOwner) {
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver, androidx.lifecycle.FullLifecycleObserver
        public void onStop(LifecycleOwner lifecycleOwner) {
            onActivityStopped(this.f12677g);
        }
    }

    private static class a implements k.d {

        /* renamed from: a, reason: collision with root package name */
        private k.d f12679a;

        /* renamed from: b, reason: collision with root package name */
        private Handler f12680b = new Handler(Looper.getMainLooper());

        /* renamed from: io.flutter.plugins.imagepicker.ImagePickerPlugin$a$a, reason: collision with other inner class name */
        class RunnableC0139a implements Runnable {

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ Object f12681g;

            RunnableC0139a(Object obj) {
                this.f12681g = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f12679a.a(this.f12681g);
            }
        }

        class b implements Runnable {

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ String f12683g;

            /* renamed from: h, reason: collision with root package name */
            final /* synthetic */ String f12684h;

            /* renamed from: i, reason: collision with root package name */
            final /* synthetic */ Object f12685i;

            b(String str, String str2, Object obj) {
                this.f12683g = str;
                this.f12684h = str2;
                this.f12685i = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f12679a.b(this.f12683g, this.f12684h, this.f12685i);
            }
        }

        class c implements Runnable {
            c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f12679a.c();
            }
        }

        a(k.d dVar) {
            this.f12679a = dVar;
        }

        @Override // i5.k.d
        public void a(Object obj) {
            this.f12680b.post(new RunnableC0139a(obj));
        }

        @Override // i5.k.d
        public void b(String str, String str2, Object obj) {
            this.f12680b.post(new b(str, str2, obj));
        }

        @Override // i5.k.d
        public void c() {
            this.f12680b.post(new c());
        }
    }

    private final e g(Activity activity) {
        d dVar = new d(activity);
        File externalFilesDir = activity.getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        return new e(activity, externalFilesDir, new g(externalFilesDir, new b()), dVar);
    }

    private void h(i5.c cVar, Application application, Activity activity, o oVar, b5.c cVar2) {
        this.f12674l = activity;
        this.f12673k = application;
        this.f12670h = g(activity);
        k kVar = new k(cVar, "plugins.flutter.io/image_picker");
        this.f12669g = kVar;
        kVar.e(this);
        LifeCycleObserver lifeCycleObserver = new LifeCycleObserver(activity);
        this.f12676n = lifeCycleObserver;
        if (oVar != null) {
            application.registerActivityLifecycleCallbacks(lifeCycleObserver);
            oVar.a(this.f12670h);
            oVar.f(this.f12670h);
        } else {
            cVar2.a(this.f12670h);
            cVar2.f(this.f12670h);
            Lifecycle lifecycleA = e5.a.a(cVar2);
            this.f12675m = lifecycleA;
            lifecycleA.addObserver(this.f12676n);
        }
    }

    private void i() {
        this.f12672j.i(this.f12670h);
        this.f12672j.g(this.f12670h);
        this.f12672j = null;
        this.f12675m.removeObserver(this.f12676n);
        this.f12675m = null;
        this.f12670h = null;
        this.f12669g.e(null);
        this.f12669g = null;
        this.f12673k.unregisterActivityLifecycleCallbacks(this.f12676n);
        this.f12673k = null;
    }

    @Override // i5.k.c
    public void F(j jVar, k.d dVar) {
        a aVar;
        if (this.f12674l == null) {
            dVar.b("no_activity", "image_picker plugin requires a foreground activity.", null);
            return;
        }
        aVar = new a(dVar);
        if (jVar.a("cameraDevice") != null) {
            this.f12670h.A(((Integer) jVar.a("cameraDevice")).intValue() == 1 ? io.flutter.plugins.imagepicker.a.FRONT : io.flutter.plugins.imagepicker.a.REAR);
        }
        String str = jVar.f12313a;
        str.hashCode();
        switch (str) {
            case "pickImage":
                int iIntValue = ((Integer) jVar.a("source")).intValue();
                if (iIntValue == 0) {
                    this.f12670h.C(jVar, aVar);
                    return;
                } else {
                    if (iIntValue == 1) {
                        this.f12670h.c(jVar, aVar);
                        return;
                    }
                    throw new IllegalArgumentException("Invalid image source: " + iIntValue);
                }
            case "pickVideo":
                int iIntValue2 = ((Integer) jVar.a("source")).intValue();
                if (iIntValue2 == 0) {
                    this.f12670h.D(jVar, aVar);
                    return;
                } else {
                    if (iIntValue2 == 1) {
                        this.f12670h.d(jVar, aVar);
                        return;
                    }
                    throw new IllegalArgumentException("Invalid video source: " + iIntValue2);
                }
            case "retrieve":
                this.f12670h.y(aVar);
                return;
            default:
                throw new IllegalArgumentException("Unknown method " + jVar.f12313a);
        }
    }

    @Override // b5.a
    public void a() {
        b();
    }

    @Override // b5.a
    public void b() {
        i();
    }

    @Override // a5.a
    public void c(a.b bVar) {
        this.f12671i = bVar;
    }

    @Override // b5.a
    public void d(b5.c cVar) {
        this.f12672j = cVar;
        h(this.f12671i.b(), (Application) this.f12671i.a(), this.f12672j.e(), null, this.f12672j);
    }

    @Override // b5.a
    public void f(b5.c cVar) {
        d(cVar);
    }

    @Override // a5.a
    public void j(a.b bVar) {
        this.f12671i = null;
    }
}
