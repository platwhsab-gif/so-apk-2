package io.flutter.embedding.android;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import io.flutter.embedding.android.e;
import java.util.List;

/* loaded from: classes.dex */
public class d extends Activity implements e.c, LifecycleOwner {

    /* renamed from: i, reason: collision with root package name */
    public static final int f12355i = u5.e.b(61938);

    /* renamed from: g, reason: collision with root package name */
    protected e f12356g;

    /* renamed from: h, reason: collision with root package name */
    private LifecycleRegistry f12357h = new LifecycleRegistry(this);

    private void C() {
        if (Build.VERSION.SDK_INT >= 21) {
            Window window = getWindow();
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(1073741824);
            window.getDecorView().setSystemUiVisibility(1280);
        }
    }

    private void D() {
        if (F() == f.transparent) {
            getWindow().setBackgroundDrawable(new ColorDrawable(0));
        }
    }

    private View E() {
        return this.f12356g.r(null, null, null, f12355i, z() == o.surface);
    }

    private Drawable I() {
        try {
            Bundle bundleH = H();
            int i8 = bundleH != null ? bundleH.getInt("io.flutter.embedding.android.SplashScreenDrawable") : 0;
            if (i8 != 0) {
                return n.h.d(getResources(), i8, getTheme());
            }
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        } catch (Resources.NotFoundException e8) {
            u4.b.b("FlutterActivity", "Splash screen not found. Ensure the drawable exists and that it's valid.");
            throw e8;
        }
    }

    private boolean J() {
        return (getApplicationInfo().flags & 2) != 0;
    }

    private void K() {
        e eVar = this.f12356g;
        if (eVar != null) {
            eVar.F();
            this.f12356g = null;
        }
    }

    private boolean L(String str) {
        StringBuilder sb;
        String str2;
        e eVar = this.f12356g;
        if (eVar == null) {
            sb = new StringBuilder();
            sb.append("FlutterActivity ");
            sb.append(hashCode());
            sb.append(" ");
            sb.append(str);
            str2 = " called after release.";
        } else {
            if (eVar.l()) {
                return true;
            }
            sb = new StringBuilder();
            sb.append("FlutterActivity ");
            sb.append(hashCode());
            sb.append(" ");
            sb.append(str);
            str2 = " called after detach.";
        }
        sb.append(str2);
        u4.b.f("FlutterActivity", sb.toString());
        return false;
    }

    private void M() {
        try {
            Bundle bundleH = H();
            if (bundleH != null) {
                int i8 = bundleH.getInt("io.flutter.embedding.android.NormalTheme", -1);
                if (i8 != -1) {
                    setTheme(i8);
                }
            } else {
                u4.b.e("FlutterActivity", "Using the launch theme as normal theme.");
            }
        } catch (PackageManager.NameNotFoundException unused) {
            u4.b.b("FlutterActivity", "Could not read meta-data for FlutterActivity. Using the launch theme as normal theme.");
        }
    }

    @Override // io.flutter.embedding.android.e.c
    public q A() {
        Drawable drawableI = I();
        if (drawableI != null) {
            return new b(drawableI);
        }
        return null;
    }

    @Override // io.flutter.embedding.android.e.c
    public r B() {
        return F() == f.opaque ? r.opaque : r.transparent;
    }

    protected f F() {
        return getIntent().hasExtra("background_mode") ? f.valueOf(getIntent().getStringExtra("background_mode")) : f.opaque;
    }

    protected io.flutter.embedding.engine.a G() {
        return this.f12356g.k();
    }

    protected Bundle H() throws PackageManager.NameNotFoundException {
        return getPackageManager().getActivityInfo(getComponentName(), 128).metaData;
    }

    @Override // l5.b.d
    public boolean a() {
        return false;
    }

    @Override // io.flutter.embedding.android.e.c
    public void b() {
    }

    @Override // io.flutter.embedding.android.e.c
    public void c() {
        u4.b.f("FlutterActivity", "FlutterActivity " + this + " connection to the engine " + G() + " evicted by another attaching activity");
        e eVar = this.f12356g;
        if (eVar != null) {
            eVar.s();
            this.f12356g.t();
        }
    }

    @Override // io.flutter.embedding.android.e.c
    public void d() {
        if (Build.VERSION.SDK_INT >= 29) {
            reportFullyDrawn();
        }
    }

    @Override // io.flutter.embedding.android.e.c
    public Activity e() {
        return this;
    }

    @Override // io.flutter.embedding.android.e.c
    public List<String> g() {
        return (List) getIntent().getSerializableExtra("dart_entrypoint_args");
    }

    @Override // io.flutter.embedding.android.e.c
    public Context getContext() {
        return this;
    }

    @Override // io.flutter.embedding.android.e.c, androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.f12357h;
    }

    @Override // io.flutter.embedding.android.e.c
    public String h() {
        return getIntent().getStringExtra("cached_engine_id");
    }

    @Override // io.flutter.embedding.android.e.c
    public boolean i() {
        return getIntent().hasExtra("enable_state_restoration") ? getIntent().getBooleanExtra("enable_state_restoration", false) : h() == null;
    }

    @Override // io.flutter.embedding.android.e.c
    public String j() {
        try {
            Bundle bundleH = H();
            String string = bundleH != null ? bundleH.getString("io.flutter.Entrypoint") : null;
            return string != null ? string : "main";
        } catch (PackageManager.NameNotFoundException unused) {
            return "main";
        }
    }

    @Override // io.flutter.embedding.android.e.c
    public l5.b k(Activity activity, io.flutter.embedding.engine.a aVar) {
        return new l5.b(e(), aVar.o(), this);
    }

    @Override // io.flutter.embedding.android.e.c
    public boolean l() {
        try {
            Bundle bundleH = H();
            if (bundleH != null) {
                return bundleH.getBoolean("flutter_deeplinking_enabled");
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public io.flutter.embedding.engine.a m(Context context) {
        return null;
    }

    @Override // io.flutter.embedding.android.e.c
    public void n(i iVar) {
    }

    public void o(io.flutter.embedding.engine.a aVar) {
        if (this.f12356g.m()) {
            return;
        }
        g5.a.a(aVar);
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i8, int i9, Intent intent) {
        if (L("onActivityResult")) {
            this.f12356g.o(i8, i9, intent);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (L("onBackPressed")) {
            this.f12356g.q();
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        M();
        super.onCreate(bundle);
        e eVar = new e(this);
        this.f12356g = eVar;
        eVar.p(this);
        this.f12356g.y(bundle);
        this.f12357h.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        D();
        setContentView(E());
        C();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (L("onDestroy")) {
            this.f12356g.s();
            this.f12356g.t();
        }
        K();
        this.f12357h.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (L("onNewIntent")) {
            this.f12356g.u(intent);
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        if (L("onPause")) {
            this.f12356g.v();
        }
        this.f12357h.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        if (L("onPostResume")) {
            this.f12356g.w();
        }
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i8, String[] strArr, int[] iArr) {
        if (L("onRequestPermissionsResult")) {
            this.f12356g.x(i8, strArr, iArr);
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f12357h.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
        if (L("onResume")) {
            this.f12356g.z();
        }
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (L("onSaveInstanceState")) {
            this.f12356g.A(bundle);
        }
    }

    @Override // android.app.Activity
    protected void onStart() throws RuntimeException {
        super.onStart();
        this.f12357h.handleLifecycleEvent(Lifecycle.Event.ON_START);
        if (L("onStart")) {
            this.f12356g.B();
        }
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        if (L("onStop")) {
            this.f12356g.C();
        }
        this.f12357h.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i8) {
        super.onTrimMemory(i8);
        if (L("onTrimMemory")) {
            this.f12356g.D(i8);
        }
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() {
        if (L("onUserLeaveHint")) {
            this.f12356g.E();
        }
    }

    @Override // io.flutter.embedding.android.e.c
    public String p() {
        if (getIntent().hasExtra("route")) {
            return getIntent().getStringExtra("route");
        }
        try {
            Bundle bundleH = H();
            if (bundleH != null) {
                return bundleH.getString("io.flutter.InitialRoute");
            }
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    @Override // io.flutter.embedding.android.e.c
    public boolean r() {
        return true;
    }

    @Override // io.flutter.embedding.android.e.c
    public boolean s() {
        boolean booleanExtra = getIntent().getBooleanExtra("destroy_engine_with_activity", false);
        return (h() != null || this.f12356g.m()) ? booleanExtra : getIntent().getBooleanExtra("destroy_engine_with_activity", true);
    }

    @Override // io.flutter.embedding.android.e.c
    public boolean t() {
        return true;
    }

    @Override // io.flutter.embedding.android.e.c
    public void u(io.flutter.embedding.engine.a aVar) {
    }

    @Override // io.flutter.embedding.android.e.c
    public String v() {
        try {
            Bundle bundleH = H();
            if (bundleH != null) {
                return bundleH.getString("io.flutter.EntrypointUri");
            }
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    @Override // io.flutter.embedding.android.e.c
    public void w(h hVar) {
    }

    @Override // io.flutter.embedding.android.e.c
    public String x() {
        String dataString;
        if (J() && "android.intent.action.RUN".equals(getIntent().getAction()) && (dataString = getIntent().getDataString()) != null) {
            return dataString;
        }
        return null;
    }

    @Override // io.flutter.embedding.android.e.c
    public io.flutter.embedding.engine.e y() {
        return io.flutter.embedding.engine.e.a(getIntent());
    }

    @Override // io.flutter.embedding.android.e.c
    public o z() {
        return F() == f.opaque ? o.surface : o.texture;
    }
}
