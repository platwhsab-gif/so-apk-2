package androidx.fragment.app;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateViewModelFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.savedstate.SavedStateRegistry;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class Fragment implements ComponentCallbacks, View.OnCreateContextMenuListener, LifecycleOwner, ViewModelStoreOwner, HasDefaultViewModelProviderFactory, androidx.savedstate.b {

    /* renamed from: g0, reason: collision with root package name */
    static final Object f1954g0 = new Object();
    Fragment B;
    int C;
    int D;
    String E;
    boolean F;
    boolean G;
    boolean H;
    boolean I;
    boolean J;
    private boolean L;
    ViewGroup M;
    View N;
    boolean O;
    e Q;
    boolean S;
    boolean T;
    float U;
    LayoutInflater V;
    boolean W;
    LifecycleRegistry Y;
    w Z;

    /* renamed from: b0, reason: collision with root package name */
    ViewModelProvider.Factory f1956b0;

    /* renamed from: c0, reason: collision with root package name */
    androidx.savedstate.a f1957c0;

    /* renamed from: d0, reason: collision with root package name */
    private int f1958d0;

    /* renamed from: h, reason: collision with root package name */
    Bundle f1962h;

    /* renamed from: i, reason: collision with root package name */
    SparseArray<Parcelable> f1963i;

    /* renamed from: j, reason: collision with root package name */
    Bundle f1964j;

    /* renamed from: k, reason: collision with root package name */
    Boolean f1965k;

    /* renamed from: m, reason: collision with root package name */
    Bundle f1967m;

    /* renamed from: n, reason: collision with root package name */
    Fragment f1968n;

    /* renamed from: p, reason: collision with root package name */
    int f1970p;

    /* renamed from: r, reason: collision with root package name */
    boolean f1972r;

    /* renamed from: s, reason: collision with root package name */
    boolean f1973s;

    /* renamed from: t, reason: collision with root package name */
    boolean f1974t;

    /* renamed from: u, reason: collision with root package name */
    boolean f1975u;

    /* renamed from: v, reason: collision with root package name */
    boolean f1976v;

    /* renamed from: w, reason: collision with root package name */
    boolean f1977w;

    /* renamed from: x, reason: collision with root package name */
    int f1978x;

    /* renamed from: y, reason: collision with root package name */
    FragmentManager f1979y;

    /* renamed from: z, reason: collision with root package name */
    j<?> f1980z;

    /* renamed from: g, reason: collision with root package name */
    int f1961g = -1;

    /* renamed from: l, reason: collision with root package name */
    String f1966l = UUID.randomUUID().toString();

    /* renamed from: o, reason: collision with root package name */
    String f1969o = null;

    /* renamed from: q, reason: collision with root package name */
    private Boolean f1971q = null;
    FragmentManager A = new m();
    boolean K = true;
    boolean P = true;
    Runnable R = new a();
    Lifecycle.State X = Lifecycle.State.RESUMED;

    /* renamed from: a0, reason: collision with root package name */
    MutableLiveData<LifecycleOwner> f1955a0 = new MutableLiveData<>();

    /* renamed from: e0, reason: collision with root package name */
    private final AtomicInteger f1959e0 = new AtomicInteger();

    /* renamed from: f0, reason: collision with root package name */
    private final ArrayList<g> f1960f0 = new ArrayList<>();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.U1();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.d(false);
        }
    }

    class c implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ y f1984g;

        c(y yVar) {
            this.f1984g = yVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1984g.g();
        }
    }

    class d extends androidx.fragment.app.f {
        d() {
        }

        @Override // androidx.fragment.app.f
        public View d(int i8) {
            View view = Fragment.this.N;
            if (view != null) {
                return view.findViewById(i8);
            }
            throw new IllegalStateException("Fragment " + Fragment.this + " does not have a view");
        }

        @Override // androidx.fragment.app.f
        public boolean e() {
            return Fragment.this.N != null;
        }
    }

    static class e {

        /* renamed from: a, reason: collision with root package name */
        View f1987a;

        /* renamed from: b, reason: collision with root package name */
        Animator f1988b;

        /* renamed from: c, reason: collision with root package name */
        boolean f1989c;

        /* renamed from: d, reason: collision with root package name */
        int f1990d;

        /* renamed from: e, reason: collision with root package name */
        int f1991e;

        /* renamed from: f, reason: collision with root package name */
        int f1992f;

        /* renamed from: g, reason: collision with root package name */
        int f1993g;

        /* renamed from: h, reason: collision with root package name */
        int f1994h;

        /* renamed from: i, reason: collision with root package name */
        ArrayList<String> f1995i;

        /* renamed from: j, reason: collision with root package name */
        ArrayList<String> f1996j;

        /* renamed from: k, reason: collision with root package name */
        Object f1997k = null;

        /* renamed from: l, reason: collision with root package name */
        Object f1998l;

        /* renamed from: m, reason: collision with root package name */
        Object f1999m;

        /* renamed from: n, reason: collision with root package name */
        Object f2000n;

        /* renamed from: o, reason: collision with root package name */
        Object f2001o;

        /* renamed from: p, reason: collision with root package name */
        Object f2002p;

        /* renamed from: q, reason: collision with root package name */
        Boolean f2003q;

        /* renamed from: r, reason: collision with root package name */
        Boolean f2004r;

        /* renamed from: s, reason: collision with root package name */
        androidx.core.app.p f2005s;

        /* renamed from: t, reason: collision with root package name */
        androidx.core.app.p f2006t;

        /* renamed from: u, reason: collision with root package name */
        float f2007u;

        /* renamed from: v, reason: collision with root package name */
        View f2008v;

        /* renamed from: w, reason: collision with root package name */
        boolean f2009w;

        /* renamed from: x, reason: collision with root package name */
        h f2010x;

        /* renamed from: y, reason: collision with root package name */
        boolean f2011y;

        e() {
            Object obj = Fragment.f1954g0;
            this.f1998l = obj;
            this.f1999m = null;
            this.f2000n = obj;
            this.f2001o = null;
            this.f2002p = obj;
            this.f2007u = 1.0f;
            this.f2008v = null;
        }
    }

    public static class f extends RuntimeException {
        public f(String str, Exception exc) {
            super(str, exc);
        }
    }

    private static abstract class g {
        private g() {
        }

        abstract void a();
    }

    interface h {
        void a();

        void b();
    }

    public Fragment() {
        Z();
    }

    private void A1() {
        if (FragmentManager.F0(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + this);
        }
        if (this.N != null) {
            B1(this.f1962h);
        }
        this.f1962h = null;
    }

    private int D() {
        Lifecycle.State state = this.X;
        return (state == Lifecycle.State.INITIALIZED || this.B == null) ? state.ordinal() : Math.min(state.ordinal(), this.B.D());
    }

    private void Z() {
        this.Y = new LifecycleRegistry(this);
        this.f1957c0 = androidx.savedstate.a.a(this);
        this.f1956b0 = null;
    }

    @Deprecated
    public static Fragment b0(Context context, String str, Bundle bundle) throws IllegalArgumentException {
        try {
            Fragment fragmentNewInstance = i.d(context.getClassLoader(), str).getConstructor(new Class[0]).newInstance(new Object[0]);
            if (bundle != null) {
                bundle.setClassLoader(fragmentNewInstance.getClass().getClassLoader());
                fragmentNewInstance.F1(bundle);
            }
            return fragmentNewInstance;
        } catch (IllegalAccessException e8) {
            throw new f("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e8);
        } catch (InstantiationException e9) {
            throw new f("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e9);
        } catch (NoSuchMethodException e10) {
            throw new f("Unable to instantiate fragment " + str + ": could not find Fragment constructor", e10);
        } catch (InvocationTargetException e11) {
            throw new f("Unable to instantiate fragment " + str + ": calling Fragment constructor caused an exception", e11);
        }
    }

    private e h() {
        if (this.Q == null) {
            this.Q = new e();
        }
        return this.Q;
    }

    public final Object A() {
        j<?> jVar = this.f1980z;
        if (jVar == null) {
            return null;
        }
        return jVar.j();
    }

    public View A0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i8 = this.f1958d0;
        if (i8 != 0) {
            return layoutInflater.inflate(i8, viewGroup, false);
        }
        return null;
    }

    public final int B() {
        return this.C;
    }

    public void B0() {
        this.L = true;
    }

    final void B1(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.f1963i;
        if (sparseArray != null) {
            this.N.restoreHierarchyState(sparseArray);
            this.f1963i = null;
        }
        if (this.N != null) {
            this.Z.d(this.f1964j);
            this.f1964j = null;
        }
        this.L = false;
        W0(bundle);
        if (this.L) {
            if (this.N != null) {
                this.Z.a(Lifecycle.Event.ON_CREATE);
            }
        } else {
            throw new a0("Fragment " + this + " did not call through to super.onViewStateRestored()");
        }
    }

    @Deprecated
    public LayoutInflater C(Bundle bundle) throws IllegalArgumentException {
        j<?> jVar = this.f1980z;
        if (jVar == null) {
            throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        LayoutInflater layoutInflaterK = jVar.k();
        androidx.core.view.g.b(layoutInflaterK, this.A.u0());
        return layoutInflaterK;
    }

    public void C0() {
    }

    void C1(View view) {
        h().f1987a = view;
    }

    public void D0() {
        this.L = true;
    }

    void D1(int i8, int i9, int i10, int i11) {
        if (this.Q == null && i8 == 0 && i9 == 0 && i10 == 0 && i11 == 0) {
            return;
        }
        h().f1990d = i8;
        h().f1991e = i9;
        h().f1992f = i10;
        h().f1993g = i11;
    }

    int E() {
        e eVar = this.Q;
        if (eVar == null) {
            return 0;
        }
        return eVar.f1994h;
    }

    public void E0() {
        this.L = true;
    }

    void E1(Animator animator) {
        h().f1988b = animator;
    }

    public final Fragment F() {
        return this.B;
    }

    public LayoutInflater F0(Bundle bundle) {
        return C(bundle);
    }

    public void F1(Bundle bundle) {
        if (this.f1979y != null && n0()) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.f1967m = bundle;
    }

    public final FragmentManager G() {
        FragmentManager fragmentManager = this.f1979y;
        if (fragmentManager != null) {
            return fragmentManager;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    public void G0(boolean z8) {
    }

    void G1(View view) {
        h().f2008v = view;
    }

    boolean H() {
        e eVar = this.Q;
        if (eVar == null) {
            return false;
        }
        return eVar.f1989c;
    }

    @Deprecated
    public void H0(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.L = true;
    }

    public void H1(boolean z8) {
        if (this.J != z8) {
            this.J = z8;
            if (!c0() || e0()) {
                return;
            }
            this.f1980z.n();
        }
    }

    int I() {
        e eVar = this.Q;
        if (eVar == null) {
            return 0;
        }
        return eVar.f1992f;
    }

    public void I0(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.L = true;
        j<?> jVar = this.f1980z;
        Activity activityG = jVar == null ? null : jVar.g();
        if (activityG != null) {
            this.L = false;
            H0(activityG, attributeSet, bundle);
        }
    }

    void I1(boolean z8) {
        h().f2011y = z8;
    }

    int J() {
        e eVar = this.Q;
        if (eVar == null) {
            return 0;
        }
        return eVar.f1993g;
    }

    public void J0(boolean z8) {
    }

    public void J1(boolean z8) {
        if (this.K != z8) {
            this.K = z8;
            if (this.J && c0() && !e0()) {
                this.f1980z.n();
            }
        }
    }

    float K() {
        e eVar = this.Q;
        if (eVar == null) {
            return 1.0f;
        }
        return eVar.f2007u;
    }

    public boolean K0(MenuItem menuItem) {
        return false;
    }

    void K1(int i8) {
        if (this.Q == null && i8 == 0) {
            return;
        }
        h();
        this.Q.f1994h = i8;
    }

    public Object L() {
        e eVar = this.Q;
        if (eVar == null) {
            return null;
        }
        Object obj = eVar.f2000n;
        return obj == f1954g0 ? w() : obj;
    }

    public void L0(Menu menu) {
    }

    void L1(h hVar) {
        h();
        e eVar = this.Q;
        h hVar2 = eVar.f2010x;
        if (hVar == hVar2) {
            return;
        }
        if (hVar != null && hVar2 != null) {
            throw new IllegalStateException("Trying to set a replacement startPostponedEnterTransition on " + this);
        }
        if (eVar.f2009w) {
            eVar.f2010x = hVar;
        }
        if (hVar != null) {
            hVar.a();
        }
    }

    public final Resources M() {
        return x1().getResources();
    }

    public void M0() {
        this.L = true;
    }

    void M1(boolean z8) {
        if (this.Q == null) {
            return;
        }
        h().f1989c = z8;
    }

    @Deprecated
    public final boolean N() {
        return this.H;
    }

    public void N0(boolean z8) {
    }

    void N1(float f8) {
        h().f2007u = f8;
    }

    public Object O() {
        e eVar = this.Q;
        if (eVar == null) {
            return null;
        }
        Object obj = eVar.f1998l;
        return obj == f1954g0 ? t() : obj;
    }

    public void O0(Menu menu) {
    }

    @Deprecated
    public void O1(boolean z8) {
        this.H = z8;
        FragmentManager fragmentManager = this.f1979y;
        if (fragmentManager == null) {
            this.I = true;
        } else if (z8) {
            fragmentManager.i(this);
        } else {
            fragmentManager.c1(this);
        }
    }

    public Object P() {
        e eVar = this.Q;
        if (eVar == null) {
            return null;
        }
        return eVar.f2001o;
    }

    public void P0(boolean z8) {
    }

    void P1(ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        h();
        e eVar = this.Q;
        eVar.f1995i = arrayList;
        eVar.f1996j = arrayList2;
    }

    public Object Q() {
        e eVar = this.Q;
        if (eVar == null) {
            return null;
        }
        Object obj = eVar.f2002p;
        return obj == f1954g0 ? P() : obj;
    }

    @Deprecated
    public void Q0(int i8, String[] strArr, int[] iArr) {
    }

    @Deprecated
    public void Q1(boolean z8) {
        if (!this.P && z8 && this.f1961g < 5 && this.f1979y != null && c0() && this.W) {
            FragmentManager fragmentManager = this.f1979y;
            fragmentManager.T0(fragmentManager.w(this));
        }
        this.P = z8;
        this.O = this.f1961g < 5 && !z8;
        if (this.f1962h != null) {
            this.f1965k = Boolean.valueOf(z8);
        }
    }

    ArrayList<String> R() {
        ArrayList<String> arrayList;
        e eVar = this.Q;
        return (eVar == null || (arrayList = eVar.f1995i) == null) ? new ArrayList<>() : arrayList;
    }

    public void R0() {
        this.L = true;
    }

    public void R1(@SuppressLint({"UnknownNullness"}) Intent intent) {
        S1(intent, null);
    }

    ArrayList<String> S() {
        ArrayList<String> arrayList;
        e eVar = this.Q;
        return (eVar == null || (arrayList = eVar.f1996j) == null) ? new ArrayList<>() : arrayList;
    }

    public void S0(Bundle bundle) {
    }

    public void S1(@SuppressLint({"UnknownNullness"}) Intent intent, Bundle bundle) {
        j<?> jVar = this.f1980z;
        if (jVar != null) {
            jVar.m(this, intent, -1, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    public final String T() {
        return this.E;
    }

    public void T0() {
        this.L = true;
    }

    @Deprecated
    public void T1(@SuppressLint({"UnknownNullness"}) Intent intent, int i8, Bundle bundle) {
        if (this.f1980z != null) {
            G().L0(this, intent, i8, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    @Deprecated
    public final Fragment U() {
        String str;
        Fragment fragment = this.f1968n;
        if (fragment != null) {
            return fragment;
        }
        FragmentManager fragmentManager = this.f1979y;
        if (fragmentManager == null || (str = this.f1969o) == null) {
            return null;
        }
        return fragmentManager.g0(str);
    }

    public void U0() {
        this.L = true;
    }

    public void U1() {
        if (this.Q == null || !h().f2009w) {
            return;
        }
        if (this.f1980z == null) {
            h().f2009w = false;
        } else if (Looper.myLooper() != this.f1980z.i().getLooper()) {
            this.f1980z.i().postAtFrontOfQueue(new b());
        } else {
            d(true);
        }
    }

    @Deprecated
    public final int V() {
        return this.f1970p;
    }

    public void V0(View view, Bundle bundle) {
    }

    public void V1(View view) {
        view.setOnCreateContextMenuListener(null);
    }

    @Deprecated
    public boolean W() {
        return this.P;
    }

    public void W0(Bundle bundle) {
        this.L = true;
    }

    public View X() {
        return this.N;
    }

    void X0(Bundle bundle) {
        this.A.R0();
        this.f1961g = 3;
        this.L = false;
        q0(bundle);
        if (this.L) {
            A1();
            this.A.z();
        } else {
            throw new a0("Fragment " + this + " did not call through to super.onActivityCreated()");
        }
    }

    public LiveData<LifecycleOwner> Y() {
        return this.f1955a0;
    }

    void Y0() {
        Iterator<g> it = this.f1960f0.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.f1960f0.clear();
        this.A.k(this.f1980z, e(), this);
        this.f1961g = 0;
        this.L = false;
        t0(this.f1980z.h());
        if (this.L) {
            this.f1979y.J(this);
            this.A.A();
        } else {
            throw new a0("Fragment " + this + " did not call through to super.onAttach()");
        }
    }

    void Z0(Configuration configuration) {
        onConfigurationChanged(configuration);
        this.A.B(configuration);
    }

    void a0() {
        Z();
        this.f1966l = UUID.randomUUID().toString();
        this.f1972r = false;
        this.f1973s = false;
        this.f1974t = false;
        this.f1975u = false;
        this.f1976v = false;
        this.f1978x = 0;
        this.f1979y = null;
        this.A = new m();
        this.f1980z = null;
        this.C = 0;
        this.D = 0;
        this.E = null;
        this.F = false;
        this.G = false;
    }

    boolean a1(MenuItem menuItem) {
        if (this.F) {
            return false;
        }
        if (v0(menuItem)) {
            return true;
        }
        return this.A.C(menuItem);
    }

    void b1(Bundle bundle) {
        this.A.R0();
        this.f1961g = 1;
        this.L = false;
        if (Build.VERSION.SDK_INT >= 19) {
            this.Y.addObserver(new LifecycleEventObserver() { // from class: androidx.fragment.app.Fragment.5
                @Override // androidx.lifecycle.LifecycleEventObserver
                public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    View view;
                    if (event != Lifecycle.Event.ON_STOP || (view = Fragment.this.N) == null) {
                        return;
                    }
                    view.cancelPendingInputEvents();
                }
            });
        }
        this.f1957c0.c(bundle);
        w0(bundle);
        this.W = true;
        if (this.L) {
            this.Y.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
            return;
        }
        throw new a0("Fragment " + this + " did not call through to super.onCreate()");
    }

    public final boolean c0() {
        return this.f1980z != null && this.f1972r;
    }

    boolean c1(Menu menu, MenuInflater menuInflater) {
        boolean z8 = false;
        if (this.F) {
            return false;
        }
        if (this.J && this.K) {
            z8 = true;
            z0(menu, menuInflater);
        }
        return z8 | this.A.E(menu, menuInflater);
    }

    void d(boolean z8) {
        ViewGroup viewGroup;
        FragmentManager fragmentManager;
        e eVar = this.Q;
        h hVar = null;
        if (eVar != null) {
            eVar.f2009w = false;
            h hVar2 = eVar.f2010x;
            eVar.f2010x = null;
            hVar = hVar2;
        }
        if (hVar != null) {
            hVar.b();
            return;
        }
        if (!FragmentManager.P || this.N == null || (viewGroup = this.M) == null || (fragmentManager = this.f1979y) == null) {
            return;
        }
        y yVarN = y.n(viewGroup, fragmentManager);
        yVarN.p();
        if (z8) {
            this.f1980z.i().post(new c(yVarN));
        } else {
            yVarN.g();
        }
    }

    public final boolean d0() {
        return this.G;
    }

    void d1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.A.R0();
        this.f1977w = true;
        this.Z = new w(this, getViewModelStore());
        View viewA0 = A0(layoutInflater, viewGroup, bundle);
        this.N = viewA0;
        if (viewA0 == null) {
            if (this.Z.c()) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.Z = null;
        } else {
            this.Z.b();
            ViewTreeLifecycleOwner.set(this.N, this.Z);
            ViewTreeViewModelStoreOwner.set(this.N, this.Z);
            androidx.savedstate.c.a(this.N, this.Z);
            this.f1955a0.setValue(this.Z);
        }
    }

    androidx.fragment.app.f e() {
        return new d();
    }

    public final boolean e0() {
        return this.F;
    }

    void e1() {
        this.A.F();
        this.Y.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        this.f1961g = 0;
        this.L = false;
        this.W = false;
        B0();
        if (this.L) {
            return;
        }
        throw new a0("Fragment " + this + " did not call through to super.onDestroy()");
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    boolean f0() {
        e eVar = this.Q;
        if (eVar == null) {
            return false;
        }
        return eVar.f2011y;
    }

    void f1() {
        this.A.G();
        if (this.N != null && this.Z.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.CREATED)) {
            this.Z.a(Lifecycle.Event.ON_DESTROY);
        }
        this.f1961g = 1;
        this.L = false;
        D0();
        if (this.L) {
            androidx.loader.app.a.b(this).c();
            this.f1977w = false;
        } else {
            throw new a0("Fragment " + this + " did not call through to super.onDestroyView()");
        }
    }

    public void g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.C));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.D));
        printWriter.print(" mTag=");
        printWriter.println(this.E);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.f1961g);
        printWriter.print(" mWho=");
        printWriter.print(this.f1966l);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.f1978x);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.f1972r);
        printWriter.print(" mRemoving=");
        printWriter.print(this.f1973s);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.f1974t);
        printWriter.print(" mInLayout=");
        printWriter.println(this.f1975u);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.F);
        printWriter.print(" mDetached=");
        printWriter.print(this.G);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.K);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.J);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.H);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.P);
        if (this.f1979y != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.f1979y);
        }
        if (this.f1980z != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.f1980z);
        }
        if (this.B != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.B);
        }
        if (this.f1967m != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f1967m);
        }
        if (this.f1962h != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.f1962h);
        }
        if (this.f1963i != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.f1963i);
        }
        if (this.f1964j != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.f1964j);
        }
        Fragment fragmentU = U();
        if (fragmentU != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(fragmentU);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.f1970p);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(H());
        if (s() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(s());
        }
        if (v() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(v());
        }
        if (I() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(I());
        }
        if (J() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(J());
        }
        if (this.M != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.M);
        }
        if (this.N != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.N);
        }
        if (m() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(m());
        }
        if (r() != null) {
            androidx.loader.app.a.b(this).a(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.A + ":");
        this.A.X(str + "  ", fileDescriptor, printWriter, strArr);
    }

    final boolean g0() {
        return this.f1978x > 0;
    }

    void g1() {
        this.f1961g = -1;
        this.L = false;
        E0();
        this.V = null;
        if (this.L) {
            if (this.A.E0()) {
                return;
            }
            this.A.F();
            this.A = new m();
            return;
        }
        throw new a0("Fragment " + this + " did not call through to super.onDetach()");
    }

    @Override // androidx.lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        if (this.f1979y == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (this.f1956b0 == null) {
            Application application = null;
            Context applicationContext = x1().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            if (application == null && FragmentManager.F0(3)) {
                Log.d("FragmentManager", "Could not find Application instance from Context " + x1().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
            }
            this.f1956b0 = new SavedStateViewModelFactory(application, this, o());
        }
        return this.f1956b0;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.Y;
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public ViewModelStore getViewModelStore() {
        if (this.f1979y == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (D() != Lifecycle.State.INITIALIZED.ordinal()) {
            return this.f1979y.A0(this);
        }
        throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
    }

    public final boolean h0() {
        return this.f1975u;
    }

    LayoutInflater h1(Bundle bundle) {
        LayoutInflater layoutInflaterF0 = F0(bundle);
        this.V = layoutInflaterF0;
        return layoutInflaterF0;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    Fragment i(String str) {
        return str.equals(this.f1966l) ? this : this.A.j0(str);
    }

    public final boolean i0() {
        FragmentManager fragmentManager;
        return this.K && ((fragmentManager = this.f1979y) == null || fragmentManager.H0(this.B));
    }

    void i1() {
        onLowMemory();
        this.A.H();
    }

    public final androidx.fragment.app.d j() {
        j<?> jVar = this.f1980z;
        if (jVar == null) {
            return null;
        }
        return (androidx.fragment.app.d) jVar.g();
    }

    boolean j0() {
        e eVar = this.Q;
        if (eVar == null) {
            return false;
        }
        return eVar.f2009w;
    }

    void j1(boolean z8) {
        J0(z8);
        this.A.I(z8);
    }

    public boolean k() {
        Boolean bool;
        e eVar = this.Q;
        if (eVar == null || (bool = eVar.f2004r) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public final boolean k0() {
        return this.f1973s;
    }

    boolean k1(MenuItem menuItem) {
        if (this.F) {
            return false;
        }
        if (this.J && this.K && K0(menuItem)) {
            return true;
        }
        return this.A.K(menuItem);
    }

    public boolean l() {
        Boolean bool;
        e eVar = this.Q;
        if (eVar == null || (bool = eVar.f2003q) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    final boolean l0() {
        Fragment fragmentF = F();
        return fragmentF != null && (fragmentF.k0() || fragmentF.l0());
    }

    void l1(Menu menu) {
        if (this.F) {
            return;
        }
        if (this.J && this.K) {
            L0(menu);
        }
        this.A.L(menu);
    }

    View m() {
        e eVar = this.Q;
        if (eVar == null) {
            return null;
        }
        return eVar.f1987a;
    }

    public final boolean m0() {
        return this.f1961g >= 7;
    }

    void m1() {
        this.A.N();
        if (this.N != null) {
            this.Z.a(Lifecycle.Event.ON_PAUSE);
        }
        this.Y.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
        this.f1961g = 6;
        this.L = false;
        M0();
        if (this.L) {
            return;
        }
        throw new a0("Fragment " + this + " did not call through to super.onPause()");
    }

    Animator n() {
        e eVar = this.Q;
        if (eVar == null) {
            return null;
        }
        return eVar.f1988b;
    }

    public final boolean n0() {
        FragmentManager fragmentManager = this.f1979y;
        if (fragmentManager == null) {
            return false;
        }
        return fragmentManager.K0();
    }

    void n1(boolean z8) {
        N0(z8);
        this.A.O(z8);
    }

    public final Bundle o() {
        return this.f1967m;
    }

    public final boolean o0() {
        View view;
        return (!c0() || e0() || (view = this.N) == null || view.getWindowToken() == null || this.N.getVisibility() != 0) ? false : true;
    }

    boolean o1(Menu menu) {
        boolean z8 = false;
        if (this.F) {
            return false;
        }
        if (this.J && this.K) {
            z8 = true;
            O0(menu);
        }
        return z8 | this.A.P(menu);
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.L = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        w1().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.L = true;
    }

    public final FragmentManager p() {
        if (this.f1980z != null) {
            return this.A;
        }
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    void p0() {
        this.A.R0();
    }

    void p1() {
        boolean zI0 = this.f1979y.I0(this);
        Boolean bool = this.f1971q;
        if (bool == null || bool.booleanValue() != zI0) {
            this.f1971q = Boolean.valueOf(zI0);
            P0(zI0);
            this.A.Q();
        }
    }

    @Override // androidx.savedstate.b
    public final SavedStateRegistry q() {
        return this.f1957c0.b();
    }

    @Deprecated
    public void q0(Bundle bundle) {
        this.L = true;
    }

    void q1() {
        this.A.R0();
        this.A.b0(true);
        this.f1961g = 7;
        this.L = false;
        R0();
        if (!this.L) {
            throw new a0("Fragment " + this + " did not call through to super.onResume()");
        }
        LifecycleRegistry lifecycleRegistry = this.Y;
        Lifecycle.Event event = Lifecycle.Event.ON_RESUME;
        lifecycleRegistry.handleLifecycleEvent(event);
        if (this.N != null) {
            this.Z.a(event);
        }
        this.A.R();
    }

    public Context r() {
        j<?> jVar = this.f1980z;
        if (jVar == null) {
            return null;
        }
        return jVar.h();
    }

    @Deprecated
    public void r0(int i8, int i9, Intent intent) {
        if (FragmentManager.F0(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i8 + " resultCode: " + i9 + " data: " + intent);
        }
    }

    void r1(Bundle bundle) {
        S0(bundle);
        this.f1957c0.d(bundle);
        Parcelable parcelableG1 = this.A.g1();
        if (parcelableG1 != null) {
            bundle.putParcelable("android:support:fragments", parcelableG1);
        }
    }

    int s() {
        e eVar = this.Q;
        if (eVar == null) {
            return 0;
        }
        return eVar.f1990d;
    }

    @Deprecated
    public void s0(Activity activity) {
        this.L = true;
    }

    void s1() {
        this.A.R0();
        this.A.b0(true);
        this.f1961g = 5;
        this.L = false;
        T0();
        if (!this.L) {
            throw new a0("Fragment " + this + " did not call through to super.onStart()");
        }
        LifecycleRegistry lifecycleRegistry = this.Y;
        Lifecycle.Event event = Lifecycle.Event.ON_START;
        lifecycleRegistry.handleLifecycleEvent(event);
        if (this.N != null) {
            this.Z.a(event);
        }
        this.A.S();
    }

    @Deprecated
    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i8) {
        T1(intent, i8, null);
    }

    public Object t() {
        e eVar = this.Q;
        if (eVar == null) {
            return null;
        }
        return eVar.f1997k;
    }

    public void t0(Context context) {
        this.L = true;
        j<?> jVar = this.f1980z;
        Activity activityG = jVar == null ? null : jVar.g();
        if (activityG != null) {
            this.L = false;
            s0(activityG);
        }
    }

    void t1() {
        this.A.U();
        if (this.N != null) {
            this.Z.a(Lifecycle.Event.ON_STOP);
        }
        this.Y.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        this.f1961g = 4;
        this.L = false;
        U0();
        if (this.L) {
            return;
        }
        throw new a0("Fragment " + this + " did not call through to super.onStop()");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("}");
        sb.append(" (");
        sb.append(this.f1966l);
        if (this.C != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.C));
        }
        if (this.E != null) {
            sb.append(" tag=");
            sb.append(this.E);
        }
        sb.append(")");
        return sb.toString();
    }

    androidx.core.app.p u() {
        e eVar = this.Q;
        if (eVar == null) {
            return null;
        }
        return eVar.f2005s;
    }

    @Deprecated
    public void u0(Fragment fragment) {
    }

    void u1() {
        V0(this.N, this.f1962h);
        this.A.V();
    }

    int v() {
        e eVar = this.Q;
        if (eVar == null) {
            return 0;
        }
        return eVar.f1991e;
    }

    public boolean v0(MenuItem menuItem) {
        return false;
    }

    public void v1(View view) {
        view.setOnCreateContextMenuListener(this);
    }

    public Object w() {
        e eVar = this.Q;
        if (eVar == null) {
            return null;
        }
        return eVar.f1999m;
    }

    public void w0(Bundle bundle) {
        this.L = true;
        z1(bundle);
        if (this.A.J0(1)) {
            return;
        }
        this.A.D();
    }

    public final androidx.fragment.app.d w1() {
        androidx.fragment.app.d dVarJ = j();
        if (dVarJ != null) {
            return dVarJ;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    androidx.core.app.p x() {
        e eVar = this.Q;
        if (eVar == null) {
            return null;
        }
        return eVar.f2006t;
    }

    public Animation x0(int i8, boolean z8, int i9) {
        return null;
    }

    public final Context x1() {
        Context contextR = r();
        if (contextR != null) {
            return contextR;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    View y() {
        e eVar = this.Q;
        if (eVar == null) {
            return null;
        }
        return eVar.f2008v;
    }

    public Animator y0(int i8, boolean z8, int i9) {
        return null;
    }

    public final View y1() {
        View viewX = X();
        if (viewX != null) {
            return viewX;
        }
        throw new IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    @Deprecated
    public final FragmentManager z() {
        return this.f1979y;
    }

    public void z0(Menu menu, MenuInflater menuInflater) {
    }

    void z1(Bundle bundle) {
        Parcelable parcelable;
        if (bundle == null || (parcelable = bundle.getParcelable("android:support:fragments")) == null) {
            return;
        }
        this.A.e1(parcelable);
        this.A.D();
    }
}
