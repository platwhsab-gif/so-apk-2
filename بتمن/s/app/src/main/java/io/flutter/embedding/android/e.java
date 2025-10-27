package io.flutter.embedding.android;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.lifecycle.Lifecycle;
import java.util.Arrays;
import java.util.List;
import l5.b;
import w4.a;

/* loaded from: classes.dex */
class e implements io.flutter.embedding.android.c<Activity> {

    /* renamed from: a, reason: collision with root package name */
    private c f12358a;

    /* renamed from: b, reason: collision with root package name */
    private io.flutter.embedding.engine.a f12359b;

    /* renamed from: c, reason: collision with root package name */
    j f12360c;

    /* renamed from: d, reason: collision with root package name */
    private l5.b f12361d;

    /* renamed from: e, reason: collision with root package name */
    ViewTreeObserver.OnPreDrawListener f12362e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f12363f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f12364g;

    /* renamed from: i, reason: collision with root package name */
    private boolean f12366i;

    /* renamed from: j, reason: collision with root package name */
    private final h5.b f12367j = new a();

    /* renamed from: h, reason: collision with root package name */
    private boolean f12365h = false;

    class a implements h5.b {
        a() {
        }

        @Override // h5.b
        public void b() {
            e.this.f12358a.b();
            e.this.f12364g = false;
        }

        @Override // h5.b
        public void d() {
            e.this.f12358a.d();
            e.this.f12364g = true;
            e.this.f12365h = true;
        }
    }

    class b implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ j f12369g;

        b(j jVar) {
            this.f12369g = jVar;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (e.this.f12364g && e.this.f12362e != null) {
                this.f12369g.getViewTreeObserver().removeOnPreDrawListener(this);
                e.this.f12362e = null;
            }
            return e.this.f12364g;
        }
    }

    interface c extends b.d {
        q A();

        r B();

        void b();

        void c();

        void d();

        Activity e();

        List<String> g();

        Context getContext();

        Lifecycle getLifecycle();

        String h();

        boolean i();

        String j();

        l5.b k(Activity activity, io.flutter.embedding.engine.a aVar);

        boolean l();

        io.flutter.embedding.engine.a m(Context context);

        void n(i iVar);

        void o(io.flutter.embedding.engine.a aVar);

        String p();

        boolean r();

        boolean s();

        boolean t();

        void u(io.flutter.embedding.engine.a aVar);

        String v();

        void w(h hVar);

        String x();

        io.flutter.embedding.engine.e y();

        o z();
    }

    e(c cVar) {
        this.f12358a = cVar;
    }

    private void g(j jVar) {
        if (this.f12358a.z() != o.surface) {
            throw new IllegalArgumentException("Cannot delay the first Android view draw when the render mode is not set to `RenderMode.surface`.");
        }
        if (this.f12362e != null) {
            jVar.getViewTreeObserver().removeOnPreDrawListener(this.f12362e);
        }
        this.f12362e = new b(jVar);
        jVar.getViewTreeObserver().addOnPreDrawListener(this.f12362e);
    }

    private void h() throws RuntimeException {
        String str;
        if (this.f12358a.h() == null && !this.f12359b.i().n()) {
            String strP = this.f12358a.p();
            if (strP == null && (strP = n(this.f12358a.e().getIntent())) == null) {
                strP = "/";
            }
            String strV = this.f12358a.v();
            if (("Executing Dart entrypoint: " + this.f12358a.j() + ", library uri: " + strV) == null) {
                str = "\"\"";
            } else {
                str = strV + ", and sending initial route: " + strP;
            }
            u4.b.e("FlutterActivityAndFragmentDelegate", str);
            this.f12359b.n().c(strP);
            String strX = this.f12358a.x();
            if (strX == null || strX.isEmpty()) {
                strX = u4.a.e().c().f();
            }
            this.f12359b.i().k(strV == null ? new a.b(strX, this.f12358a.j()) : new a.b(strX, strV, this.f12358a.j()), this.f12358a.g());
        }
    }

    private void i() {
        if (this.f12358a == null) {
            throw new IllegalStateException("Cannot execute method on a destroyed FlutterActivityAndFragmentDelegate.");
        }
    }

    private String n(Intent intent) {
        Uri data;
        String path;
        if (!this.f12358a.l() || (data = intent.getData()) == null || (path = data.getPath()) == null || path.isEmpty()) {
            return null;
        }
        if (data.getQuery() != null && !data.getQuery().isEmpty()) {
            path = path + "?" + data.getQuery();
        }
        if (data.getFragment() == null || data.getFragment().isEmpty()) {
            return path;
        }
        return path + "#" + data.getFragment();
    }

    void A(Bundle bundle) {
        u4.b.e("FlutterActivityAndFragmentDelegate", "onSaveInstanceState. Giving framework and plugins an opportunity to save state.");
        i();
        if (this.f12358a.i()) {
            bundle.putByteArray("framework", this.f12359b.s().h());
        }
        if (this.f12358a.r()) {
            Bundle bundle2 = new Bundle();
            this.f12359b.h().H(bundle2);
            bundle.putBundle("plugins", bundle2);
        }
    }

    void B() throws RuntimeException {
        u4.b.e("FlutterActivityAndFragmentDelegate", "onStart()");
        i();
        h();
        this.f12360c.setVisibility(0);
    }

    void C() {
        u4.b.e("FlutterActivityAndFragmentDelegate", "onStop()");
        i();
        if (this.f12358a.t()) {
            this.f12359b.k().c();
        }
        this.f12360c.setVisibility(8);
    }

    void D(int i8) {
        i();
        io.flutter.embedding.engine.a aVar = this.f12359b;
        if (aVar != null) {
            if (this.f12365h && i8 >= 10) {
                aVar.i().o();
                this.f12359b.u().a();
            }
            this.f12359b.r().n(i8);
        }
    }

    void E() {
        i();
        if (this.f12359b == null) {
            u4.b.f("FlutterActivityAndFragmentDelegate", "onUserLeaveHint() invoked before FlutterFragment was attached to an Activity.");
        } else {
            u4.b.e("FlutterActivityAndFragmentDelegate", "Forwarding onUserLeaveHint() to FlutterEngine.");
            this.f12359b.h().J();
        }
    }

    void F() {
        this.f12358a = null;
        this.f12359b = null;
        this.f12360c = null;
        this.f12361d = null;
    }

    void G() {
        u4.b.e("FlutterActivityAndFragmentDelegate", "Setting up FlutterEngine.");
        String strH = this.f12358a.h();
        if (strH != null) {
            io.flutter.embedding.engine.a aVarA = io.flutter.embedding.engine.b.b().a(strH);
            this.f12359b = aVarA;
            this.f12363f = true;
            if (aVarA != null) {
                return;
            }
            throw new IllegalStateException("The requested cached FlutterEngine did not exist in the FlutterEngineCache: '" + strH + "'");
        }
        c cVar = this.f12358a;
        io.flutter.embedding.engine.a aVarM = cVar.m(cVar.getContext());
        this.f12359b = aVarM;
        if (aVarM != null) {
            this.f12363f = true;
            return;
        }
        u4.b.e("FlutterActivityAndFragmentDelegate", "No preferred FlutterEngine was provided. Creating a new FlutterEngine for this FlutterFragment.");
        this.f12359b = new io.flutter.embedding.engine.a(this.f12358a.getContext(), this.f12358a.y().b(), false, this.f12358a.i());
        this.f12363f = false;
    }

    void H() {
        l5.b bVar = this.f12361d;
        if (bVar != null) {
            bVar.A();
        }
    }

    @Override // io.flutter.embedding.android.c
    public void c() {
        if (!this.f12358a.s()) {
            this.f12358a.c();
            return;
        }
        throw new AssertionError("The internal FlutterEngine created by " + this.f12358a + " has been attached to by another activity. To persist a FlutterEngine beyond the ownership of this activity, explicitly create a FlutterEngine");
    }

    @Override // io.flutter.embedding.android.c
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public Activity d() {
        Activity activityE = this.f12358a.e();
        if (activityE != null) {
            return activityE;
        }
        throw new AssertionError("FlutterActivityAndFragmentDelegate's getAppComponent should only be queried after onAttach, when the host's activity should always be non-null");
    }

    io.flutter.embedding.engine.a k() {
        return this.f12359b;
    }

    boolean l() {
        return this.f12366i;
    }

    boolean m() {
        return this.f12363f;
    }

    void o(int i8, int i9, Intent intent) {
        i();
        if (this.f12359b == null) {
            u4.b.f("FlutterActivityAndFragmentDelegate", "onActivityResult() invoked before FlutterFragment was attached to an Activity.");
            return;
        }
        u4.b.e("FlutterActivityAndFragmentDelegate", "Forwarding onActivityResult() to FlutterEngine:\nrequestCode: " + i8 + "\nresultCode: " + i9 + "\ndata: " + intent);
        this.f12359b.h().w(i8, i9, intent);
    }

    void p(Context context) {
        i();
        if (this.f12359b == null) {
            G();
        }
        if (this.f12358a.r()) {
            u4.b.e("FlutterActivityAndFragmentDelegate", "Attaching FlutterEngine to the Activity that owns this delegate.");
            this.f12359b.h().L(this, this.f12358a.getLifecycle());
        }
        c cVar = this.f12358a;
        this.f12361d = cVar.k(cVar.e(), this.f12359b);
        this.f12358a.o(this.f12359b);
        this.f12366i = true;
    }

    void q() {
        i();
        if (this.f12359b == null) {
            u4.b.f("FlutterActivityAndFragmentDelegate", "Invoked onBackPressed() before FlutterFragment was attached to an Activity.");
        } else {
            u4.b.e("FlutterActivityAndFragmentDelegate", "Forwarding onBackPressed() to FlutterEngine.");
            this.f12359b.n().a();
        }
    }

    View r(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, int i8, boolean z8) {
        j jVar;
        u4.b.e("FlutterActivityAndFragmentDelegate", "Creating FlutterView.");
        i();
        if (this.f12358a.z() == o.surface) {
            h hVar = new h(this.f12358a.getContext(), this.f12358a.B() == r.transparent);
            this.f12358a.w(hVar);
            jVar = new j(this.f12358a.getContext(), hVar);
        } else {
            i iVar = new i(this.f12358a.getContext());
            iVar.setOpaque(this.f12358a.B() == r.opaque);
            this.f12358a.n(iVar);
            jVar = new j(this.f12358a.getContext(), iVar);
        }
        this.f12360c = jVar;
        this.f12360c.i(this.f12367j);
        u4.b.e("FlutterActivityAndFragmentDelegate", "Attaching FlutterEngine to FlutterView.");
        this.f12360c.k(this.f12359b);
        this.f12360c.setId(i8);
        q qVarA = this.f12358a.A();
        if (qVarA == null) {
            if (z8) {
                g(this.f12360c);
            }
            return this.f12360c;
        }
        u4.b.f("FlutterActivityAndFragmentDelegate", "A splash screen was provided to Flutter, but this is deprecated. See flutter.dev/go/android-splash-migration for migration steps.");
        FlutterSplashView flutterSplashView = new FlutterSplashView(this.f12358a.getContext());
        flutterSplashView.setId(u5.e.b(486947586));
        flutterSplashView.g(this.f12360c, qVarA);
        return flutterSplashView;
    }

    void s() {
        u4.b.e("FlutterActivityAndFragmentDelegate", "onDestroyView()");
        i();
        if (this.f12362e != null) {
            this.f12360c.getViewTreeObserver().removeOnPreDrawListener(this.f12362e);
            this.f12362e = null;
        }
        this.f12360c.p();
        this.f12360c.v(this.f12367j);
    }

    void t() {
        u4.b.e("FlutterActivityAndFragmentDelegate", "onDetach()");
        i();
        this.f12358a.u(this.f12359b);
        if (this.f12358a.r()) {
            u4.b.e("FlutterActivityAndFragmentDelegate", "Detaching FlutterEngine from the Activity that owns this Fragment.");
            if (this.f12358a.e().isChangingConfigurations()) {
                this.f12359b.h().N();
            } else {
                this.f12359b.h().M();
            }
        }
        l5.b bVar = this.f12361d;
        if (bVar != null) {
            bVar.o();
            this.f12361d = null;
        }
        if (this.f12358a.t()) {
            this.f12359b.k().a();
        }
        if (this.f12358a.s()) {
            this.f12359b.f();
            if (this.f12358a.h() != null) {
                io.flutter.embedding.engine.b.b().d(this.f12358a.h());
            }
            this.f12359b = null;
        }
        this.f12366i = false;
    }

    void u(Intent intent) {
        i();
        if (this.f12359b == null) {
            u4.b.f("FlutterActivityAndFragmentDelegate", "onNewIntent() invoked before FlutterFragment was attached to an Activity.");
            return;
        }
        u4.b.e("FlutterActivityAndFragmentDelegate", "Forwarding onNewIntent() to FlutterEngine and sending pushRoute message.");
        this.f12359b.h().K(intent);
        String strN = n(intent);
        if (strN == null || strN.isEmpty()) {
            return;
        }
        this.f12359b.n().b(strN);
    }

    void v() {
        u4.b.e("FlutterActivityAndFragmentDelegate", "onPause()");
        i();
        if (this.f12358a.t()) {
            this.f12359b.k().b();
        }
    }

    void w() {
        u4.b.e("FlutterActivityAndFragmentDelegate", "onPostResume()");
        i();
        if (this.f12359b != null) {
            H();
        } else {
            u4.b.f("FlutterActivityAndFragmentDelegate", "onPostResume() invoked before FlutterFragment was attached to an Activity.");
        }
    }

    void x(int i8, String[] strArr, int[] iArr) {
        i();
        if (this.f12359b == null) {
            u4.b.f("FlutterActivityAndFragmentDelegate", "onRequestPermissionResult() invoked before FlutterFragment was attached to an Activity.");
            return;
        }
        u4.b.e("FlutterActivityAndFragmentDelegate", "Forwarding onRequestPermissionsResult() to FlutterEngine:\nrequestCode: " + i8 + "\npermissions: " + Arrays.toString(strArr) + "\ngrantResults: " + Arrays.toString(iArr));
        this.f12359b.h().onRequestPermissionsResult(i8, strArr, iArr);
    }

    void y(Bundle bundle) {
        Bundle bundle2;
        u4.b.e("FlutterActivityAndFragmentDelegate", "onRestoreInstanceState. Giving framework and plugins an opportunity to restore state.");
        i();
        byte[] byteArray = null;
        if (bundle != null) {
            Bundle bundle3 = bundle.getBundle("plugins");
            byteArray = bundle.getByteArray("framework");
            bundle2 = bundle3;
        } else {
            bundle2 = null;
        }
        if (this.f12358a.i()) {
            this.f12359b.s().j(byteArray);
        }
        if (this.f12358a.r()) {
            this.f12359b.h().I(bundle2);
        }
    }

    void z() {
        u4.b.e("FlutterActivityAndFragmentDelegate", "onResume()");
        i();
        if (this.f12358a.t()) {
            this.f12359b.k().d();
        }
    }
}
