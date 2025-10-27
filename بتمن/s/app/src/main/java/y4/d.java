package y4;

import android.app.ActivityManager;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import io.flutter.embedding.engine.FlutterJNI;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* loaded from: classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private boolean f19143a;

    /* renamed from: b, reason: collision with root package name */
    private c f19144b;

    /* renamed from: c, reason: collision with root package name */
    private long f19145c;

    /* renamed from: d, reason: collision with root package name */
    private y4.b f19146d;

    /* renamed from: e, reason: collision with root package name */
    private FlutterJNI f19147e;

    /* renamed from: f, reason: collision with root package name */
    private ExecutorService f19148f;

    /* renamed from: g, reason: collision with root package name */
    Future<b> f19149g;

    class a implements Callable<b> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f19150a;

        a(Context context) {
            this.f19150a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c() {
            d.this.f19147e.prefetchDefaultFontManager();
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public b call() throws RuntimeException {
            u5.d.a("FlutterLoader initTask");
            try {
                d.this.j(this.f19150a);
                d.this.f19147e.loadLibrary();
                d.this.f19147e.updateRefreshRate();
                d.this.f19148f.execute(new Runnable() { // from class: y4.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f19142g.c();
                    }
                });
                return new b(u5.a.d(this.f19150a), u5.a.a(this.f19150a), u5.a.c(this.f19150a), null);
            } finally {
                u5.d.b();
            }
        }
    }

    private static class b {

        /* renamed from: a, reason: collision with root package name */
        final String f19152a;

        /* renamed from: b, reason: collision with root package name */
        final String f19153b;

        /* renamed from: c, reason: collision with root package name */
        final String f19154c;

        private b(String str, String str2, String str3) {
            this.f19152a = str;
            this.f19153b = str2;
            this.f19154c = str3;
        }

        /* synthetic */ b(String str, String str2, String str3, a aVar) {
            this(str, str2, str3);
        }
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        private String f19155a;

        public String a() {
            return this.f19155a;
        }
    }

    public d() {
        this(u4.a.e().d().a());
    }

    public d(FlutterJNI flutterJNI) {
        this(flutterJNI, u4.a.e().b());
    }

    public d(FlutterJNI flutterJNI, ExecutorService executorService) {
        this.f19143a = false;
        this.f19147e = flutterJNI;
        this.f19148f = executorService;
    }

    private String g(String str) {
        return this.f19146d.f19138d + File.separator + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public e j(Context context) {
        return null;
    }

    private static boolean l(Bundle bundle) {
        if (bundle == null) {
            return true;
        }
        return bundle.getBoolean("io.flutter.embedding.android.LeakVM", true);
    }

    public boolean d() {
        return this.f19146d.f19141g;
    }

    public void e(Context context, String[] strArr) {
        if (this.f19143a) {
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("ensureInitializationComplete must be called on the main thread");
        }
        if (this.f19144b == null) {
            throw new IllegalStateException("ensureInitializationComplete must be called after startInitialization");
        }
        u5.d.a("FlutterLoader#ensureInitializationComplete");
        try {
            try {
                b bVar = this.f19149g.get();
                ArrayList arrayList = new ArrayList();
                arrayList.add("--icu-symbol-prefix=_binary_icudtl_dat");
                StringBuilder sb = new StringBuilder();
                sb.append("--icu-native-lib-path=");
                sb.append(this.f19146d.f19140f);
                String str = File.separator;
                sb.append(str);
                sb.append("libflutter.so");
                arrayList.add(sb.toString());
                if (strArr != null) {
                    Collections.addAll(arrayList, strArr);
                }
                arrayList.add("--aot-shared-library-name=" + this.f19146d.f19135a);
                arrayList.add("--aot-shared-library-name=" + this.f19146d.f19140f + str + this.f19146d.f19135a);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("--cache-dir-path=");
                sb2.append(bVar.f19153b);
                arrayList.add(sb2.toString());
                if (this.f19146d.f19139e != null) {
                    arrayList.add("--domain-network-policy=" + this.f19146d.f19139e);
                }
                if (this.f19144b.a() != null) {
                    arrayList.add("--log-tag=" + this.f19144b.a());
                }
                Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                int i8 = bundle != null ? bundle.getInt("io.flutter.embedding.android.OldGenHeapSize") : 0;
                if (i8 == 0) {
                    ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    activityManager.getMemoryInfo(memoryInfo);
                    double d8 = memoryInfo.totalMem;
                    Double.isNaN(d8);
                    i8 = (int) ((d8 / 1000000.0d) / 2.0d);
                }
                arrayList.add("--old-gen-heap-size=" + i8);
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                arrayList.add("--resource-cache-max-bytes-threshold=" + (displayMetrics.widthPixels * displayMetrics.heightPixels * 12 * 4));
                arrayList.add("--prefetched-default-font-manager");
                arrayList.add("--enable-skparagraph=" + (bundle == null || bundle.getBoolean("io.flutter.embedding.android.EnableSkParagraph", true)));
                arrayList.add("--leak-vm=" + (l(bundle) ? "true" : "false"));
                this.f19147e.init(context, (String[]) arrayList.toArray(new String[0]), null, bVar.f19152a, bVar.f19153b, SystemClock.uptimeMillis() - this.f19145c);
                this.f19143a = true;
            } catch (Exception e8) {
                u4.b.c("FlutterLoader", "Flutter initialization failed.", e8);
                throw new RuntimeException(e8);
            }
        } finally {
            u5.d.b();
        }
    }

    public String f() {
        return this.f19146d.f19138d;
    }

    public String h(String str) {
        return g(str);
    }

    public String i(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append("packages");
        String str3 = File.separator;
        sb.append(str3);
        sb.append(str2);
        sb.append(str3);
        sb.append(str);
        return h(sb.toString());
    }

    public boolean k() {
        return this.f19143a;
    }

    public void m(Context context) {
        n(context, new c());
    }

    public void n(Context context, c cVar) throws RuntimeException {
        if (this.f19144b != null) {
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("startInitialization must be called on the main thread");
        }
        u5.d.a("FlutterLoader#startInitialization");
        try {
            Context applicationContext = context.getApplicationContext();
            this.f19144b = cVar;
            this.f19145c = SystemClock.uptimeMillis();
            this.f19146d = y4.a.e(applicationContext);
            (Build.VERSION.SDK_INT >= 17 ? io.flutter.view.e.e((DisplayManager) applicationContext.getSystemService("display"), this.f19147e) : io.flutter.view.e.d(((WindowManager) applicationContext.getSystemService("window")).getDefaultDisplay().getRefreshRate(), this.f19147e)).f();
            this.f19149g = this.f19148f.submit(new a(applicationContext));
        } finally {
            u5.d.b();
        }
    }
}
