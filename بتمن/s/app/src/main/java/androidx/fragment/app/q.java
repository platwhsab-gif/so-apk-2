package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.R;
import androidx.fragment.app.y;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelStoreOwner;
import ir.tapsell.sdk.models.requestModels.userExtraInfo.AppInfo;

/* loaded from: classes.dex */
class q {

    /* renamed from: a, reason: collision with root package name */
    private final l f2205a;

    /* renamed from: b, reason: collision with root package name */
    private final r f2206b;

    /* renamed from: c, reason: collision with root package name */
    private final Fragment f2207c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f2208d = false;

    /* renamed from: e, reason: collision with root package name */
    private int f2209e = -1;

    class a implements View.OnAttachStateChangeListener {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ View f2210g;

        a(View view) {
            this.f2210g = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f2210g.removeOnAttachStateChangeListener(this);
            androidx.core.view.v.Q(this.f2210g);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2212a;

        static {
            int[] iArr = new int[Lifecycle.State.values().length];
            f2212a = iArr;
            try {
                iArr[Lifecycle.State.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2212a[Lifecycle.State.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2212a[Lifecycle.State.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2212a[Lifecycle.State.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    q(l lVar, r rVar, Fragment fragment) {
        this.f2205a = lVar;
        this.f2206b = rVar;
        this.f2207c = fragment;
    }

    q(l lVar, r rVar, Fragment fragment, FragmentState fragmentState) {
        this.f2205a = lVar;
        this.f2206b = rVar;
        this.f2207c = fragment;
        fragment.f1963i = null;
        fragment.f1964j = null;
        fragment.f1978x = 0;
        fragment.f1975u = false;
        fragment.f1972r = false;
        Fragment fragment2 = fragment.f1968n;
        fragment.f1969o = fragment2 != null ? fragment2.f1966l : null;
        fragment.f1968n = null;
        Bundle bundle = fragmentState.f2085s;
        fragment.f1962h = bundle == null ? new Bundle() : bundle;
    }

    q(l lVar, r rVar, ClassLoader classLoader, i iVar, FragmentState fragmentState) {
        this.f2205a = lVar;
        this.f2206b = rVar;
        Fragment fragmentA = iVar.a(classLoader, fragmentState.f2073g);
        this.f2207c = fragmentA;
        Bundle bundle = fragmentState.f2082p;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        fragmentA.F1(fragmentState.f2082p);
        fragmentA.f1966l = fragmentState.f2074h;
        fragmentA.f1974t = fragmentState.f2075i;
        fragmentA.f1976v = true;
        fragmentA.C = fragmentState.f2076j;
        fragmentA.D = fragmentState.f2077k;
        fragmentA.E = fragmentState.f2078l;
        fragmentA.H = fragmentState.f2079m;
        fragmentA.f1973s = fragmentState.f2080n;
        fragmentA.G = fragmentState.f2081o;
        fragmentA.F = fragmentState.f2083q;
        fragmentA.X = Lifecycle.State.values()[fragmentState.f2084r];
        Bundle bundle2 = fragmentState.f2085s;
        fragmentA.f1962h = bundle2 == null ? new Bundle() : bundle2;
        if (FragmentManager.F0(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + fragmentA);
        }
    }

    private boolean l(View view) {
        if (view == this.f2207c.N) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.f2207c.N) {
                return true;
            }
        }
        return false;
    }

    private Bundle q() {
        Bundle bundle = new Bundle();
        this.f2207c.r1(bundle);
        this.f2205a.j(this.f2207c, bundle, false);
        if (bundle.isEmpty()) {
            bundle = null;
        }
        if (this.f2207c.N != null) {
            s();
        }
        if (this.f2207c.f1963i != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray("android:view_state", this.f2207c.f1963i);
        }
        if (this.f2207c.f1964j != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBundle("android:view_registry_state", this.f2207c.f1964j);
        }
        if (!this.f2207c.P) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android:user_visible_hint", this.f2207c.P);
        }
        return bundle;
    }

    void a() {
        if (FragmentManager.F0(3)) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + this.f2207c);
        }
        Fragment fragment = this.f2207c;
        fragment.X0(fragment.f1962h);
        l lVar = this.f2205a;
        Fragment fragment2 = this.f2207c;
        lVar.a(fragment2, fragment2.f1962h, false);
    }

    void b() {
        int iJ = this.f2206b.j(this.f2207c);
        Fragment fragment = this.f2207c;
        fragment.M.addView(fragment.N, iJ);
    }

    void c() {
        if (FragmentManager.F0(3)) {
            Log.d("FragmentManager", "moveto ATTACHED: " + this.f2207c);
        }
        Fragment fragment = this.f2207c;
        Fragment fragment2 = fragment.f1968n;
        q qVarM = null;
        if (fragment2 != null) {
            q qVarM2 = this.f2206b.m(fragment2.f1966l);
            if (qVarM2 == null) {
                throw new IllegalStateException("Fragment " + this.f2207c + " declared target fragment " + this.f2207c.f1968n + " that does not belong to this FragmentManager!");
            }
            Fragment fragment3 = this.f2207c;
            fragment3.f1969o = fragment3.f1968n.f1966l;
            fragment3.f1968n = null;
            qVarM = qVarM2;
        } else {
            String str = fragment.f1969o;
            if (str != null && (qVarM = this.f2206b.m(str)) == null) {
                throw new IllegalStateException("Fragment " + this.f2207c + " declared target fragment " + this.f2207c.f1969o + " that does not belong to this FragmentManager!");
            }
        }
        if (qVarM != null && (FragmentManager.P || qVarM.k().f1961g < 1)) {
            qVarM.m();
        }
        Fragment fragment4 = this.f2207c;
        fragment4.f1980z = fragment4.f1979y.t0();
        Fragment fragment5 = this.f2207c;
        fragment5.B = fragment5.f1979y.w0();
        this.f2205a.g(this.f2207c, false);
        this.f2207c.Y0();
        this.f2205a.b(this.f2207c, false);
    }

    int d() {
        Fragment fragment;
        ViewGroup viewGroup;
        Fragment fragment2 = this.f2207c;
        if (fragment2.f1979y == null) {
            return fragment2.f1961g;
        }
        int iMin = this.f2209e;
        int i8 = b.f2212a[fragment2.X.ordinal()];
        if (i8 != 1) {
            iMin = i8 != 2 ? i8 != 3 ? i8 != 4 ? Math.min(iMin, -1) : Math.min(iMin, 0) : Math.min(iMin, 1) : Math.min(iMin, 5);
        }
        Fragment fragment3 = this.f2207c;
        if (fragment3.f1974t) {
            if (fragment3.f1975u) {
                iMin = Math.max(this.f2209e, 2);
                View view = this.f2207c.N;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f2209e < 4 ? Math.min(iMin, fragment3.f1961g) : Math.min(iMin, 1);
            }
        }
        if (!this.f2207c.f1972r) {
            iMin = Math.min(iMin, 1);
        }
        y.e.b bVarL = null;
        if (FragmentManager.P && (viewGroup = (fragment = this.f2207c).M) != null) {
            bVarL = y.n(viewGroup, fragment.G()).l(this);
        }
        if (bVarL == y.e.b.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (bVarL == y.e.b.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else {
            Fragment fragment4 = this.f2207c;
            if (fragment4.f1973s) {
                iMin = fragment4.g0() ? Math.min(iMin, 1) : Math.min(iMin, -1);
            }
        }
        Fragment fragment5 = this.f2207c;
        if (fragment5.O && fragment5.f1961g < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (FragmentManager.F0(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + this.f2207c);
        }
        return iMin;
    }

    void e() {
        if (FragmentManager.F0(3)) {
            Log.d("FragmentManager", "moveto CREATED: " + this.f2207c);
        }
        Fragment fragment = this.f2207c;
        if (fragment.W) {
            fragment.z1(fragment.f1962h);
            this.f2207c.f1961g = 1;
            return;
        }
        this.f2205a.h(fragment, fragment.f1962h, false);
        Fragment fragment2 = this.f2207c;
        fragment2.b1(fragment2.f1962h);
        l lVar = this.f2205a;
        Fragment fragment3 = this.f2207c;
        lVar.c(fragment3, fragment3.f1962h, false);
    }

    void f() {
        String resourceName;
        if (this.f2207c.f1974t) {
            return;
        }
        if (FragmentManager.F0(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f2207c);
        }
        Fragment fragment = this.f2207c;
        LayoutInflater layoutInflaterH1 = fragment.h1(fragment.f1962h);
        ViewGroup viewGroup = null;
        Fragment fragment2 = this.f2207c;
        ViewGroup viewGroup2 = fragment2.M;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i8 = fragment2.D;
            if (i8 != 0) {
                if (i8 == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + this.f2207c + " for a container view with no id");
                }
                viewGroup = (ViewGroup) fragment2.f1979y.o0().d(this.f2207c.D);
                if (viewGroup == null) {
                    Fragment fragment3 = this.f2207c;
                    if (!fragment3.f1976v) {
                        try {
                            resourceName = fragment3.M().getResourceName(this.f2207c.D);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.f2207c.D) + " (" + resourceName + ") for fragment " + this.f2207c);
                    }
                }
            }
        }
        Fragment fragment4 = this.f2207c;
        fragment4.M = viewGroup;
        fragment4.d1(layoutInflaterH1, viewGroup, fragment4.f1962h);
        View view = this.f2207c.N;
        if (view != null) {
            boolean z8 = false;
            view.setSaveFromParentEnabled(false);
            Fragment fragment5 = this.f2207c;
            fragment5.N.setTag(R.id.fragment_container_view_tag, fragment5);
            if (viewGroup != null) {
                b();
            }
            Fragment fragment6 = this.f2207c;
            if (fragment6.F) {
                fragment6.N.setVisibility(8);
            }
            if (androidx.core.view.v.D(this.f2207c.N)) {
                androidx.core.view.v.Q(this.f2207c.N);
            } else {
                View view2 = this.f2207c.N;
                view2.addOnAttachStateChangeListener(new a(view2));
            }
            this.f2207c.u1();
            l lVar = this.f2205a;
            Fragment fragment7 = this.f2207c;
            lVar.m(fragment7, fragment7.N, fragment7.f1962h, false);
            int visibility = this.f2207c.N.getVisibility();
            float alpha = this.f2207c.N.getAlpha();
            if (FragmentManager.P) {
                this.f2207c.N1(alpha);
                Fragment fragment8 = this.f2207c;
                if (fragment8.M != null && visibility == 0) {
                    View viewFindFocus = fragment8.N.findFocus();
                    if (viewFindFocus != null) {
                        this.f2207c.G1(viewFindFocus);
                        if (FragmentManager.F0(2)) {
                            Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + this.f2207c);
                        }
                    }
                    this.f2207c.N.setAlpha(0.0f);
                }
            } else {
                Fragment fragment9 = this.f2207c;
                if (visibility == 0 && fragment9.M != null) {
                    z8 = true;
                }
                fragment9.S = z8;
            }
        }
        this.f2207c.f1961g = 2;
    }

    void g() {
        Fragment fragmentF;
        if (FragmentManager.F0(3)) {
            Log.d("FragmentManager", "movefrom CREATED: " + this.f2207c);
        }
        Fragment fragment = this.f2207c;
        boolean zIsChangingConfigurations = true;
        boolean z8 = fragment.f1973s && !fragment.g0();
        if (!(z8 || this.f2206b.o().k(this.f2207c))) {
            String str = this.f2207c.f1969o;
            if (str != null && (fragmentF = this.f2206b.f(str)) != null && fragmentF.H) {
                this.f2207c.f1968n = fragmentF;
            }
            this.f2207c.f1961g = 0;
            return;
        }
        j<?> jVar = this.f2207c.f1980z;
        if (jVar instanceof ViewModelStoreOwner) {
            zIsChangingConfigurations = this.f2206b.o().h();
        } else if (jVar.h() instanceof Activity) {
            zIsChangingConfigurations = true ^ ((Activity) jVar.h()).isChangingConfigurations();
        }
        if (z8 || zIsChangingConfigurations) {
            this.f2206b.o().b(this.f2207c);
        }
        this.f2207c.e1();
        this.f2205a.d(this.f2207c, false);
        for (q qVar : this.f2206b.k()) {
            if (qVar != null) {
                Fragment fragmentK = qVar.k();
                if (this.f2207c.f1966l.equals(fragmentK.f1969o)) {
                    fragmentK.f1968n = this.f2207c;
                    fragmentK.f1969o = null;
                }
            }
        }
        Fragment fragment2 = this.f2207c;
        String str2 = fragment2.f1969o;
        if (str2 != null) {
            fragment2.f1968n = this.f2206b.f(str2);
        }
        this.f2206b.q(this);
    }

    void h() {
        View view;
        if (FragmentManager.F0(3)) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + this.f2207c);
        }
        Fragment fragment = this.f2207c;
        ViewGroup viewGroup = fragment.M;
        if (viewGroup != null && (view = fragment.N) != null) {
            viewGroup.removeView(view);
        }
        this.f2207c.f1();
        this.f2205a.n(this.f2207c, false);
        Fragment fragment2 = this.f2207c;
        fragment2.M = null;
        fragment2.N = null;
        fragment2.Z = null;
        fragment2.f1955a0.setValue(null);
        this.f2207c.f1975u = false;
    }

    void i() {
        if (FragmentManager.F0(3)) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + this.f2207c);
        }
        this.f2207c.g1();
        boolean z8 = false;
        this.f2205a.e(this.f2207c, false);
        Fragment fragment = this.f2207c;
        fragment.f1961g = -1;
        fragment.f1980z = null;
        fragment.B = null;
        fragment.f1979y = null;
        if (fragment.f1973s && !fragment.g0()) {
            z8 = true;
        }
        if (z8 || this.f2206b.o().k(this.f2207c)) {
            if (FragmentManager.F0(3)) {
                Log.d("FragmentManager", "initState called for fragment: " + this.f2207c);
            }
            this.f2207c.a0();
        }
    }

    void j() {
        Fragment fragment = this.f2207c;
        if (fragment.f1974t && fragment.f1975u && !fragment.f1977w) {
            if (FragmentManager.F0(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f2207c);
            }
            Fragment fragment2 = this.f2207c;
            fragment2.d1(fragment2.h1(fragment2.f1962h), null, this.f2207c.f1962h);
            View view = this.f2207c.N;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment fragment3 = this.f2207c;
                fragment3.N.setTag(R.id.fragment_container_view_tag, fragment3);
                Fragment fragment4 = this.f2207c;
                if (fragment4.F) {
                    fragment4.N.setVisibility(8);
                }
                this.f2207c.u1();
                l lVar = this.f2205a;
                Fragment fragment5 = this.f2207c;
                lVar.m(fragment5, fragment5.N, fragment5.f1962h, false);
                this.f2207c.f1961g = 2;
            }
        }
    }

    Fragment k() {
        return this.f2207c;
    }

    void m() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (this.f2208d) {
            if (FragmentManager.F0(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + k());
                return;
            }
            return;
        }
        try {
            this.f2208d = true;
            while (true) {
                int iD = d();
                Fragment fragment = this.f2207c;
                int i8 = fragment.f1961g;
                if (iD == i8) {
                    if (FragmentManager.P && fragment.T) {
                        if (fragment.N != null && (viewGroup = fragment.M) != null) {
                            y yVarN = y.n(viewGroup, fragment.G());
                            if (this.f2207c.F) {
                                yVarN.c(this);
                            } else {
                                yVarN.e(this);
                            }
                        }
                        Fragment fragment2 = this.f2207c;
                        FragmentManager fragmentManager = fragment2.f1979y;
                        if (fragmentManager != null) {
                            fragmentManager.D0(fragment2);
                        }
                        Fragment fragment3 = this.f2207c;
                        fragment3.T = false;
                        fragment3.G0(fragment3.F);
                    }
                    return;
                }
                if (iD <= i8) {
                    switch (i8 - 1) {
                        case AppInfo.STATUS_NOT_FOUND /* -1 */:
                            i();
                            break;
                        case 0:
                            g();
                            break;
                        case 1:
                            h();
                            this.f2207c.f1961g = 1;
                            break;
                        case 2:
                            fragment.f1975u = false;
                            fragment.f1961g = 2;
                            break;
                        case 3:
                            if (FragmentManager.F0(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + this.f2207c);
                            }
                            Fragment fragment4 = this.f2207c;
                            if (fragment4.N != null && fragment4.f1963i == null) {
                                s();
                            }
                            Fragment fragment5 = this.f2207c;
                            if (fragment5.N != null && (viewGroup3 = fragment5.M) != null) {
                                y.n(viewGroup3, fragment5.G()).d(this);
                            }
                            this.f2207c.f1961g = 3;
                            break;
                        case 4:
                            v();
                            break;
                        case 5:
                            fragment.f1961g = 5;
                            break;
                        case 6:
                            n();
                            break;
                    }
                } else {
                    switch (i8 + 1) {
                        case 0:
                            c();
                            break;
                        case 1:
                            e();
                            break;
                        case 2:
                            j();
                            f();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            if (fragment.N != null && (viewGroup2 = fragment.M) != null) {
                                y.n(viewGroup2, fragment.G()).b(y.e.c.from(this.f2207c.N.getVisibility()), this);
                            }
                            this.f2207c.f1961g = 4;
                            break;
                        case 5:
                            u();
                            break;
                        case 6:
                            fragment.f1961g = 6;
                            break;
                        case 7:
                            p();
                            break;
                    }
                }
            }
        } finally {
            this.f2208d = false;
        }
    }

    void n() {
        if (FragmentManager.F0(3)) {
            Log.d("FragmentManager", "movefrom RESUMED: " + this.f2207c);
        }
        this.f2207c.m1();
        this.f2205a.f(this.f2207c, false);
    }

    void o(ClassLoader classLoader) {
        Bundle bundle = this.f2207c.f1962h;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        Fragment fragment = this.f2207c;
        fragment.f1963i = fragment.f1962h.getSparseParcelableArray("android:view_state");
        Fragment fragment2 = this.f2207c;
        fragment2.f1964j = fragment2.f1962h.getBundle("android:view_registry_state");
        Fragment fragment3 = this.f2207c;
        fragment3.f1969o = fragment3.f1962h.getString("android:target_state");
        Fragment fragment4 = this.f2207c;
        if (fragment4.f1969o != null) {
            fragment4.f1970p = fragment4.f1962h.getInt("android:target_req_state", 0);
        }
        Fragment fragment5 = this.f2207c;
        Boolean bool = fragment5.f1965k;
        if (bool != null) {
            fragment5.P = bool.booleanValue();
            this.f2207c.f1965k = null;
        } else {
            fragment5.P = fragment5.f1962h.getBoolean("android:user_visible_hint", true);
        }
        Fragment fragment6 = this.f2207c;
        if (fragment6.P) {
            return;
        }
        fragment6.O = true;
    }

    void p() {
        if (FragmentManager.F0(3)) {
            Log.d("FragmentManager", "moveto RESUMED: " + this.f2207c);
        }
        View viewY = this.f2207c.y();
        if (viewY != null && l(viewY)) {
            boolean zRequestFocus = viewY.requestFocus();
            if (FragmentManager.F0(2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("requestFocus: Restoring focused view ");
                sb.append(viewY);
                sb.append(" ");
                sb.append(zRequestFocus ? "succeeded" : "failed");
                sb.append(" on Fragment ");
                sb.append(this.f2207c);
                sb.append(" resulting in focused view ");
                sb.append(this.f2207c.N.findFocus());
                Log.v("FragmentManager", sb.toString());
            }
        }
        this.f2207c.G1(null);
        this.f2207c.q1();
        this.f2205a.i(this.f2207c, false);
        Fragment fragment = this.f2207c;
        fragment.f1962h = null;
        fragment.f1963i = null;
        fragment.f1964j = null;
    }

    FragmentState r() {
        FragmentState fragmentState = new FragmentState(this.f2207c);
        Fragment fragment = this.f2207c;
        if (fragment.f1961g <= -1 || fragmentState.f2085s != null) {
            fragmentState.f2085s = fragment.f1962h;
        } else {
            Bundle bundleQ = q();
            fragmentState.f2085s = bundleQ;
            if (this.f2207c.f1969o != null) {
                if (bundleQ == null) {
                    fragmentState.f2085s = new Bundle();
                }
                fragmentState.f2085s.putString("android:target_state", this.f2207c.f1969o);
                int i8 = this.f2207c.f1970p;
                if (i8 != 0) {
                    fragmentState.f2085s.putInt("android:target_req_state", i8);
                }
            }
        }
        return fragmentState;
    }

    void s() {
        if (this.f2207c.N == null) {
            return;
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.f2207c.N.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.f2207c.f1963i = sparseArray;
        }
        Bundle bundle = new Bundle();
        this.f2207c.Z.e(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        this.f2207c.f1964j = bundle;
    }

    void t(int i8) {
        this.f2209e = i8;
    }

    void u() {
        if (FragmentManager.F0(3)) {
            Log.d("FragmentManager", "moveto STARTED: " + this.f2207c);
        }
        this.f2207c.s1();
        this.f2205a.k(this.f2207c, false);
    }

    void v() {
        if (FragmentManager.F0(3)) {
            Log.d("FragmentManager", "movefrom STARTED: " + this.f2207c);
        }
        this.f2207c.t1();
        this.f2205a.l(this.f2207c, false);
    }
}
