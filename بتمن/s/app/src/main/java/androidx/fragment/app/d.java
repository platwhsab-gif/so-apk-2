package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.core.app.a;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.savedstate.SavedStateRegistry;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* loaded from: classes.dex */
public class d extends ComponentActivity implements a.c, a.e {

    /* renamed from: t, reason: collision with root package name */
    boolean f2155t;

    /* renamed from: u, reason: collision with root package name */
    boolean f2156u;

    /* renamed from: r, reason: collision with root package name */
    final h f2153r = h.b(new c());

    /* renamed from: s, reason: collision with root package name */
    final LifecycleRegistry f2154s = new LifecycleRegistry(this);

    /* renamed from: v, reason: collision with root package name */
    boolean f2157v = true;

    class a implements SavedStateRegistry.b {
        a() {
        }

        @Override // androidx.savedstate.SavedStateRegistry.b
        public Bundle saveState() {
            Bundle bundle = new Bundle();
            d.this.r();
            d.this.f2154s.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
            Parcelable parcelableX = d.this.f2153r.x();
            if (parcelableX != null) {
                bundle.putParcelable("android:support:fragments", parcelableX);
            }
            return bundle;
        }
    }

    class b implements b.b {
        b() {
        }

        @Override // b.b
        public void a(Context context) {
            d.this.f2153r.a(null);
            Bundle bundleA = d.this.q().a("android:support:fragments");
            if (bundleA != null) {
                d.this.f2153r.w(bundleA.getParcelable("android:support:fragments"));
            }
        }
    }

    class c extends j<d> implements ViewModelStoreOwner, androidx.activity.c, androidx.activity.result.d, o {
        public c() {
            super(d.this);
        }

        @Override // androidx.fragment.app.o
        public void a(FragmentManager fragmentManager, Fragment fragment) {
            d.this.t(fragment);
        }

        @Override // androidx.activity.result.d
        public androidx.activity.result.c c() {
            return d.this.c();
        }

        @Override // androidx.fragment.app.j, androidx.fragment.app.f
        public View d(int i8) {
            return d.this.findViewById(i8);
        }

        @Override // androidx.fragment.app.j, androidx.fragment.app.f
        public boolean e() {
            Window window = d.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // androidx.activity.c
        public OnBackPressedDispatcher f() {
            return d.this.f();
        }

        @Override // androidx.lifecycle.LifecycleOwner
        public Lifecycle getLifecycle() {
            return d.this.f2154s;
        }

        @Override // androidx.lifecycle.ViewModelStoreOwner
        public ViewModelStore getViewModelStore() {
            return d.this.getViewModelStore();
        }

        @Override // androidx.fragment.app.j
        public LayoutInflater k() {
            return d.this.getLayoutInflater().cloneInContext(d.this);
        }

        @Override // androidx.fragment.app.j
        public boolean l(Fragment fragment) {
            return !d.this.isFinishing();
        }

        @Override // androidx.fragment.app.j
        public void n() {
            d.this.w();
        }

        @Override // androidx.fragment.app.j
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public d j() {
            return d.this;
        }
    }

    public d() {
        p();
    }

    private void p() {
        q().d("android:support:fragments", new a());
        j(new b());
    }

    private static boolean s(FragmentManager fragmentManager, Lifecycle.State state) {
        boolean zS = false;
        for (Fragment fragment : fragmentManager.s0()) {
            if (fragment != null) {
                if (fragment.A() != null) {
                    zS |= s(fragment.p(), state);
                }
                w wVar = fragment.Z;
                if (wVar != null && wVar.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                    fragment.Z.g(state);
                    zS = true;
                }
                if (fragment.Y.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                    fragment.Y.setCurrentState(state);
                    zS = true;
                }
            }
        }
        return zS;
    }

    @Override // androidx.core.app.a.e
    @Deprecated
    public final void a(int i8) {
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str2 = str + "  ";
        printWriter.print(str2);
        printWriter.print("mCreated=");
        printWriter.print(this.f2155t);
        printWriter.print(" mResumed=");
        printWriter.print(this.f2156u);
        printWriter.print(" mStopped=");
        printWriter.print(this.f2157v);
        if (getApplication() != null) {
            androidx.loader.app.a.b(this).a(str2, fileDescriptor, printWriter, strArr);
        }
        this.f2153r.t().X(str, fileDescriptor, printWriter, strArr);
    }

    final View n(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f2153r.v(view, str, context, attributeSet);
    }

    public FragmentManager o() {
        return this.f2153r.t();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i8, int i9, Intent intent) {
        this.f2153r.u();
        super.onActivityResult(i8, i9, intent);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f2153r.u();
        this.f2153r.d(configuration);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.f, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f2154s.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        this.f2153r.f();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i8, Menu menu) {
        return i8 == 0 ? super.onCreatePanelMenu(i8, menu) | this.f2153r.g(menu, getMenuInflater()) : super.onCreatePanelMenu(i8, menu);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewN = n(view, str, context, attributeSet);
        return viewN == null ? super.onCreateView(view, str, context, attributeSet) : viewN;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewN = n(null, str, context, attributeSet);
        return viewN == null ? super.onCreateView(str, context, attributeSet) : viewN;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f2153r.h();
        this.f2154s.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        this.f2153r.i();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i8, MenuItem menuItem) {
        if (super.onMenuItemSelected(i8, menuItem)) {
            return true;
        }
        if (i8 == 0) {
            return this.f2153r.k(menuItem);
        }
        if (i8 != 6) {
            return false;
        }
        return this.f2153r.e(menuItem);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z8) {
        this.f2153r.j(z8);
    }

    @Override // android.app.Activity
    protected void onNewIntent(@SuppressLint({"UnknownNullness"}) Intent intent) {
        super.onNewIntent(intent);
        this.f2153r.u();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i8, Menu menu) {
        if (i8 == 0) {
            this.f2153r.l(menu);
        }
        super.onPanelClosed(i8, menu);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.f2156u = false;
        this.f2153r.m();
        this.f2154s.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z8) {
        this.f2153r.n(z8);
    }

    @Override // android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        v();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i8, View view, Menu menu) {
        return i8 == 0 ? u(view, menu) | this.f2153r.o(menu) : super.onPreparePanel(i8, view, menu);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i8, String[] strArr, int[] iArr) {
        this.f2153r.u();
        super.onRequestPermissionsResult(i8, strArr, iArr);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f2156u = true;
        this.f2153r.u();
        this.f2153r.s();
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        this.f2157v = false;
        if (!this.f2155t) {
            this.f2155t = true;
            this.f2153r.c();
        }
        this.f2153r.u();
        this.f2153r.s();
        this.f2154s.handleLifecycleEvent(Lifecycle.Event.ON_START);
        this.f2153r.q();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.f2153r.u();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        this.f2157v = true;
        r();
        this.f2153r.r();
        this.f2154s.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
    }

    void r() {
        while (s(o(), Lifecycle.State.CREATED)) {
        }
    }

    @Deprecated
    public void t(Fragment fragment) {
    }

    @Deprecated
    protected boolean u(View view, Menu menu) {
        return super.onPreparePanel(0, view, menu);
    }

    protected void v() {
        this.f2154s.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
        this.f2153r.p();
    }

    @Deprecated
    public void w() {
        invalidateOptionsMenu();
    }
}
