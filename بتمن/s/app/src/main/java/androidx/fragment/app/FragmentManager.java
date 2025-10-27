package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import androidx.fragment.R;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.e;
import androidx.fragment.app.s;
import androidx.fragment.app.t;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public abstract class FragmentManager {
    private static boolean O = false;
    static boolean P = true;
    private androidx.activity.result.b<IntentSenderRequest> A;
    private androidx.activity.result.b<String[]> B;
    private boolean D;
    private boolean E;
    private boolean F;
    private boolean G;
    private boolean H;
    private ArrayList<androidx.fragment.app.a> I;
    private ArrayList<Boolean> J;
    private ArrayList<Fragment> K;
    private ArrayList<p> L;
    private androidx.fragment.app.n M;

    /* renamed from: b, reason: collision with root package name */
    private boolean f2013b;

    /* renamed from: d, reason: collision with root package name */
    ArrayList<androidx.fragment.app.a> f2015d;

    /* renamed from: e, reason: collision with root package name */
    private ArrayList<Fragment> f2016e;

    /* renamed from: g, reason: collision with root package name */
    private OnBackPressedDispatcher f2018g;

    /* renamed from: l, reason: collision with root package name */
    private ArrayList<m> f2023l;

    /* renamed from: r, reason: collision with root package name */
    private androidx.fragment.app.j<?> f2029r;

    /* renamed from: s, reason: collision with root package name */
    private androidx.fragment.app.f f2030s;

    /* renamed from: t, reason: collision with root package name */
    private Fragment f2031t;

    /* renamed from: u, reason: collision with root package name */
    Fragment f2032u;

    /* renamed from: z, reason: collision with root package name */
    private androidx.activity.result.b<Intent> f2037z;

    /* renamed from: a, reason: collision with root package name */
    private final ArrayList<n> f2012a = new ArrayList<>();

    /* renamed from: c, reason: collision with root package name */
    private final r f2014c = new r();

    /* renamed from: f, reason: collision with root package name */
    private final androidx.fragment.app.k f2017f = new androidx.fragment.app.k(this);

    /* renamed from: h, reason: collision with root package name */
    private final androidx.activity.b f2019h = new c(false);

    /* renamed from: i, reason: collision with root package name */
    private final AtomicInteger f2020i = new AtomicInteger();

    /* renamed from: j, reason: collision with root package name */
    private final Map<String, Bundle> f2021j = Collections.synchronizedMap(new HashMap());

    /* renamed from: k, reason: collision with root package name */
    private final Map<String, Object> f2022k = Collections.synchronizedMap(new HashMap());

    /* renamed from: m, reason: collision with root package name */
    private Map<Fragment, HashSet<t.b>> f2024m = Collections.synchronizedMap(new HashMap());

    /* renamed from: n, reason: collision with root package name */
    private final t.g f2025n = new d();

    /* renamed from: o, reason: collision with root package name */
    private final androidx.fragment.app.l f2026o = new androidx.fragment.app.l(this);

    /* renamed from: p, reason: collision with root package name */
    private final CopyOnWriteArrayList<androidx.fragment.app.o> f2027p = new CopyOnWriteArrayList<>();

    /* renamed from: q, reason: collision with root package name */
    int f2028q = -1;

    /* renamed from: v, reason: collision with root package name */
    private androidx.fragment.app.i f2033v = null;

    /* renamed from: w, reason: collision with root package name */
    private androidx.fragment.app.i f2034w = new e();

    /* renamed from: x, reason: collision with root package name */
    private z f2035x = null;

    /* renamed from: y, reason: collision with root package name */
    private z f2036y = new f();
    ArrayDeque<LaunchedFragmentInfo> C = new ArrayDeque<>();
    private Runnable N = new g();

    /* renamed from: androidx.fragment.app.FragmentManager$6, reason: invalid class name */
    class AnonymousClass6 implements LifecycleEventObserver {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f2038g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.p f2039h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ Lifecycle f2040i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ FragmentManager f2041j;

        @Override // androidx.lifecycle.LifecycleEventObserver
        public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            Bundle bundle;
            if (event == Lifecycle.Event.ON_START && (bundle = (Bundle) this.f2041j.f2021j.get(this.f2038g)) != null) {
                this.f2039h.a(this.f2038g, bundle);
                this.f2041j.r(this.f2038g);
            }
            if (event == Lifecycle.Event.ON_DESTROY) {
                this.f2040i.removeObserver(this);
                this.f2041j.f2022k.remove(this.f2038g);
            }
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    static class LaunchedFragmentInfo implements Parcelable {
        public static final Parcelable.Creator<LaunchedFragmentInfo> CREATOR = new a();

        /* renamed from: g, reason: collision with root package name */
        String f2042g;

        /* renamed from: h, reason: collision with root package name */
        int f2043h;

        class a implements Parcelable.Creator<LaunchedFragmentInfo> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public LaunchedFragmentInfo createFromParcel(Parcel parcel) {
                return new LaunchedFragmentInfo(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public LaunchedFragmentInfo[] newArray(int i8) {
                return new LaunchedFragmentInfo[i8];
            }
        }

        LaunchedFragmentInfo(Parcel parcel) {
            this.f2042g = parcel.readString();
            this.f2043h = parcel.readInt();
        }

        LaunchedFragmentInfo(String str, int i8) {
            this.f2042g = str;
            this.f2043h = i8;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            parcel.writeString(this.f2042g);
            parcel.writeInt(this.f2043h);
        }
    }

    class a implements androidx.activity.result.a<ActivityResult> {
        a() {
        }

        @Override // androidx.activity.result.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ActivityResult activityResult) {
            LaunchedFragmentInfo launchedFragmentInfoPollFirst = FragmentManager.this.C.pollFirst();
            if (launchedFragmentInfoPollFirst == null) {
                Log.w("FragmentManager", "No IntentSenders were started for " + this);
                return;
            }
            String str = launchedFragmentInfoPollFirst.f2042g;
            int i8 = launchedFragmentInfoPollFirst.f2043h;
            Fragment fragmentI = FragmentManager.this.f2014c.i(str);
            if (fragmentI != null) {
                fragmentI.r0(i8, activityResult.b(), activityResult.a());
                return;
            }
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
        }
    }

    class b implements androidx.activity.result.a<Map<String, Boolean>> {
        b() {
        }

        @Override // androidx.activity.result.a
        @SuppressLint({"SyntheticAccessor"})
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Map<String, Boolean> map) {
            StringBuilder sb;
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map.values());
            int[] iArr = new int[arrayList.size()];
            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                iArr[i8] = ((Boolean) arrayList.get(i8)).booleanValue() ? 0 : -1;
            }
            LaunchedFragmentInfo launchedFragmentInfoPollFirst = FragmentManager.this.C.pollFirst();
            if (launchedFragmentInfoPollFirst == null) {
                sb = new StringBuilder();
                sb.append("No permissions were requested for ");
                sb.append(this);
            } else {
                String str = launchedFragmentInfoPollFirst.f2042g;
                int i9 = launchedFragmentInfoPollFirst.f2043h;
                Fragment fragmentI = FragmentManager.this.f2014c.i(str);
                if (fragmentI != null) {
                    fragmentI.Q0(i9, strArr, iArr);
                    return;
                } else {
                    sb = new StringBuilder();
                    sb.append("Permission request result delivered for unknown Fragment ");
                    sb.append(str);
                }
            }
            Log.w("FragmentManager", sb.toString());
        }
    }

    class c extends androidx.activity.b {
        c(boolean z8) {
            super(z8);
        }

        @Override // androidx.activity.b
        public void b() {
            FragmentManager.this.B0();
        }
    }

    class d implements t.g {
        d() {
        }

        @Override // androidx.fragment.app.t.g
        public void a(Fragment fragment, t.b bVar) {
            if (bVar.b()) {
                return;
            }
            FragmentManager.this.Z0(fragment, bVar);
        }

        @Override // androidx.fragment.app.t.g
        public void b(Fragment fragment, t.b bVar) {
            FragmentManager.this.f(fragment, bVar);
        }
    }

    class e extends androidx.fragment.app.i {
        e() {
        }

        @Override // androidx.fragment.app.i
        public Fragment a(ClassLoader classLoader, String str) {
            return FragmentManager.this.t0().b(FragmentManager.this.t0().h(), str, null);
        }
    }

    class f implements z {
        f() {
        }

        @Override // androidx.fragment.app.z
        public y a(ViewGroup viewGroup) {
            return new androidx.fragment.app.b(viewGroup);
        }
    }

    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FragmentManager.this.b0(true);
        }
    }

    class h extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f2051a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f2052b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Fragment f2053c;

        h(ViewGroup viewGroup, View view, Fragment fragment) {
            this.f2051a = viewGroup;
            this.f2052b = view;
            this.f2053c = fragment;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f2051a.endViewTransition(this.f2052b);
            animator.removeListener(this);
            Fragment fragment = this.f2053c;
            View view = fragment.N;
            if (view == null || !fragment.F) {
                return;
            }
            view.setVisibility(8);
        }
    }

    class i implements androidx.fragment.app.o {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ Fragment f2055g;

        i(Fragment fragment) {
            this.f2055g = fragment;
        }

        @Override // androidx.fragment.app.o
        public void a(FragmentManager fragmentManager, Fragment fragment) {
            this.f2055g.u0(fragment);
        }
    }

    class j implements androidx.activity.result.a<ActivityResult> {
        j() {
        }

        @Override // androidx.activity.result.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ActivityResult activityResult) {
            LaunchedFragmentInfo launchedFragmentInfoPollFirst = FragmentManager.this.C.pollFirst();
            if (launchedFragmentInfoPollFirst == null) {
                Log.w("FragmentManager", "No Activities were started for result for " + this);
                return;
            }
            String str = launchedFragmentInfoPollFirst.f2042g;
            int i8 = launchedFragmentInfoPollFirst.f2043h;
            Fragment fragmentI = FragmentManager.this.f2014c.i(str);
            if (fragmentI != null) {
                fragmentI.r0(i8, activityResult.b(), activityResult.a());
                return;
            }
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
        }
    }

    static class k extends c.a<IntentSenderRequest, ActivityResult> {
        k() {
        }

        @Override // c.a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Intent a(Context context, IntentSenderRequest intentSenderRequest) {
            Bundle bundleExtra;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent intentA = intentSenderRequest.a();
            if (intentA != null && (bundleExtra = intentA.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                intentA.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (intentA.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    intentSenderRequest = new IntentSenderRequest.b(intentSenderRequest.d()).b(null).c(intentSenderRequest.c(), intentSenderRequest.b()).a();
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", intentSenderRequest);
            if (FragmentManager.F0(2)) {
                Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
            }
            return intent;
        }

        @Override // c.a
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public ActivityResult c(int i8, Intent intent) {
            return new ActivityResult(i8, intent);
        }
    }

    public static abstract class l {
    }

    public interface m {
        void a();
    }

    interface n {
        boolean a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2);
    }

    private class o implements n {

        /* renamed from: a, reason: collision with root package name */
        final String f2058a;

        /* renamed from: b, reason: collision with root package name */
        final int f2059b;

        /* renamed from: c, reason: collision with root package name */
        final int f2060c;

        o(String str, int i8, int i9) {
            this.f2058a = str;
            this.f2059b = i8;
            this.f2060c = i9;
        }

        @Override // androidx.fragment.app.FragmentManager.n
        public boolean a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
            Fragment fragment = FragmentManager.this.f2032u;
            if (fragment == null || this.f2059b >= 0 || this.f2058a != null || !fragment.p().V0()) {
                return FragmentManager.this.X0(arrayList, arrayList2, this.f2058a, this.f2059b, this.f2060c);
            }
            return false;
        }
    }

    static class p implements Fragment.h {

        /* renamed from: a, reason: collision with root package name */
        final boolean f2062a;

        /* renamed from: b, reason: collision with root package name */
        final androidx.fragment.app.a f2063b;

        /* renamed from: c, reason: collision with root package name */
        private int f2064c;

        p(androidx.fragment.app.a aVar, boolean z8) {
            this.f2062a = z8;
            this.f2063b = aVar;
        }

        @Override // androidx.fragment.app.Fragment.h
        public void a() {
            this.f2064c++;
        }

        @Override // androidx.fragment.app.Fragment.h
        public void b() {
            int i8 = this.f2064c - 1;
            this.f2064c = i8;
            if (i8 != 0) {
                return;
            }
            this.f2063b.f2086t.h1();
        }

        void c() {
            androidx.fragment.app.a aVar = this.f2063b;
            aVar.f2086t.u(aVar, this.f2062a, false, false);
        }

        void d() {
            boolean z8 = this.f2064c > 0;
            for (Fragment fragment : this.f2063b.f2086t.s0()) {
                fragment.L1(null);
                if (z8 && fragment.j0()) {
                    fragment.U1();
                }
            }
            androidx.fragment.app.a aVar = this.f2063b;
            aVar.f2086t.u(aVar, this.f2062a, !z8, true);
        }

        public boolean e() {
            return this.f2064c == 0;
        }
    }

    static boolean F0(int i8) {
        return O || Log.isLoggable("FragmentManager", i8);
    }

    private boolean G0(Fragment fragment) {
        return (fragment.J && fragment.K) || fragment.A.o();
    }

    private void M(Fragment fragment) {
        if (fragment == null || !fragment.equals(g0(fragment.f1966l))) {
            return;
        }
        fragment.p1();
    }

    private void M0(m.b<Fragment> bVar) {
        int size = bVar.size();
        for (int i8 = 0; i8 < size; i8++) {
            Fragment fragmentJ = bVar.j(i8);
            if (!fragmentJ.f1972r) {
                View viewY1 = fragmentJ.y1();
                fragmentJ.U = viewY1.getAlpha();
                viewY1.setAlpha(0.0f);
            }
        }
    }

    private void T(int i8) {
        try {
            this.f2013b = true;
            this.f2014c.d(i8);
            O0(i8, false);
            if (P) {
                Iterator<y> it = s().iterator();
                while (it.hasNext()) {
                    it.next().j();
                }
            }
            this.f2013b = false;
            b0(true);
        } catch (Throwable th) {
            this.f2013b = false;
            throw th;
        }
    }

    private void W() {
        if (this.H) {
            this.H = false;
            n1();
        }
    }

    private boolean W0(String str, int i8, int i9) {
        b0(false);
        a0(true);
        Fragment fragment = this.f2032u;
        if (fragment != null && i8 < 0 && str == null && fragment.p().V0()) {
            return true;
        }
        boolean zX0 = X0(this.I, this.J, str, i8, i9);
        if (zX0) {
            this.f2013b = true;
            try {
                b1(this.I, this.J);
            } finally {
                q();
            }
        }
        o1();
        W();
        this.f2014c.b();
        return zX0;
    }

    private void Y() {
        if (P) {
            Iterator<y> it = s().iterator();
            while (it.hasNext()) {
                it.next().j();
            }
        } else {
            if (this.f2024m.isEmpty()) {
                return;
            }
            for (Fragment fragment : this.f2024m.keySet()) {
                n(fragment);
                P0(fragment);
            }
        }
    }

    private int Y0(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i8, int i9, m.b<Fragment> bVar) {
        int i10 = i9;
        for (int i11 = i9 - 1; i11 >= i8; i11--) {
            androidx.fragment.app.a aVar = arrayList.get(i11);
            boolean zBooleanValue = arrayList2.get(i11).booleanValue();
            if (aVar.x() && !aVar.v(arrayList, i11 + 1, i9)) {
                if (this.L == null) {
                    this.L = new ArrayList<>();
                }
                p pVar = new p(aVar, zBooleanValue);
                this.L.add(pVar);
                aVar.z(pVar);
                if (zBooleanValue) {
                    aVar.q();
                } else {
                    aVar.r(false);
                }
                i10--;
                if (i11 != i10) {
                    arrayList.remove(i11);
                    arrayList.add(i10, aVar);
                }
                d(bVar);
            }
        }
        return i10;
    }

    private void a0(boolean z8) {
        if (this.f2013b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f2029r == null) {
            if (!this.G) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f2029r.i().getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z8) {
            p();
        }
        if (this.I == null) {
            this.I = new ArrayList<>();
            this.J = new ArrayList<>();
        }
        this.f2013b = true;
        try {
            f0(null, null);
        } finally {
            this.f2013b = false;
        }
    }

    private void b1(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        f0(arrayList, arrayList2);
        int size = arrayList.size();
        int i8 = 0;
        int i9 = 0;
        while (i8 < size) {
            if (!arrayList.get(i8).f2233r) {
                if (i9 != i8) {
                    e0(arrayList, arrayList2, i9, i8);
                }
                i9 = i8 + 1;
                if (arrayList2.get(i8).booleanValue()) {
                    while (i9 < size && arrayList2.get(i9).booleanValue() && !arrayList.get(i9).f2233r) {
                        i9++;
                    }
                }
                e0(arrayList, arrayList2, i8, i9);
                i8 = i9 - 1;
            }
            i8++;
        }
        if (i9 != size) {
            e0(arrayList, arrayList2, i9, size);
        }
    }

    private void d(m.b<Fragment> bVar) {
        int i8 = this.f2028q;
        if (i8 < 1) {
            return;
        }
        int iMin = Math.min(i8, 5);
        for (Fragment fragment : this.f2014c.n()) {
            if (fragment.f1961g < iMin) {
                Q0(fragment, iMin);
                if (fragment.N != null && !fragment.F && fragment.S) {
                    bVar.add(fragment);
                }
            }
        }
    }

    private static void d0(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i8, int i9) {
        while (i8 < i9) {
            androidx.fragment.app.a aVar = arrayList.get(i8);
            if (arrayList2.get(i8).booleanValue()) {
                aVar.m(-1);
                aVar.r(i8 == i9 + (-1));
            } else {
                aVar.m(1);
                aVar.q();
            }
            i8++;
        }
    }

    private void d1() {
        if (this.f2023l != null) {
            for (int i8 = 0; i8 < this.f2023l.size(); i8++) {
                this.f2023l.get(i8).a();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    private void e0(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i8, int i9) {
        ?? r12;
        boolean z8;
        int i10;
        int i11;
        ArrayList<Boolean> arrayList3;
        int i12;
        int iY0;
        ArrayList<Boolean> arrayList4;
        int i13;
        boolean z9;
        boolean z10 = arrayList.get(i8).f2233r;
        ArrayList<Fragment> arrayList5 = this.K;
        if (arrayList5 == null) {
            this.K = new ArrayList<>();
        } else {
            arrayList5.clear();
        }
        this.K.addAll(this.f2014c.n());
        Fragment fragmentX0 = x0();
        boolean z11 = false;
        for (int i14 = i8; i14 < i9; i14++) {
            androidx.fragment.app.a aVar = arrayList.get(i14);
            fragmentX0 = !arrayList2.get(i14).booleanValue() ? aVar.s(this.K, fragmentX0) : aVar.A(this.K, fragmentX0);
            z11 = z11 || aVar.f2224i;
        }
        this.K.clear();
        if (z10 || this.f2028q < 1) {
            r12 = 1;
        } else if (P) {
            for (int i15 = i8; i15 < i9; i15++) {
                Iterator<s.a> it = arrayList.get(i15).f2218c.iterator();
                while (it.hasNext()) {
                    Fragment fragment = it.next().f2236b;
                    if (fragment != null && fragment.f1979y != null) {
                        this.f2014c.p(w(fragment));
                    }
                }
            }
            r12 = 1;
        } else {
            r12 = 1;
            t.B(this.f2029r.h(), this.f2030s, arrayList, arrayList2, i8, i9, false, this.f2025n);
        }
        d0(arrayList, arrayList2, i8, i9);
        if (P) {
            boolean zBooleanValue = arrayList2.get(i9 - 1).booleanValue();
            for (int i16 = i8; i16 < i9; i16++) {
                androidx.fragment.app.a aVar2 = arrayList.get(i16);
                if (zBooleanValue) {
                    for (int size = aVar2.f2218c.size() - r12; size >= 0; size--) {
                        Fragment fragment2 = aVar2.f2218c.get(size).f2236b;
                        if (fragment2 != null) {
                            w(fragment2).m();
                        }
                    }
                } else {
                    Iterator<s.a> it2 = aVar2.f2218c.iterator();
                    while (it2.hasNext()) {
                        Fragment fragment3 = it2.next().f2236b;
                        if (fragment3 != null) {
                            w(fragment3).m();
                        }
                    }
                }
            }
            O0(this.f2028q, r12);
            for (y yVar : t(arrayList, i8, i9)) {
                yVar.r(zBooleanValue);
                yVar.p();
                yVar.g();
            }
            i13 = i9;
            arrayList4 = arrayList2;
        } else {
            if (z10) {
                m.b bVar = new m.b();
                d(bVar);
                i12 = 1;
                z8 = z10;
                i10 = i9;
                i11 = i8;
                arrayList3 = arrayList2;
                iY0 = Y0(arrayList, arrayList2, i8, i9, bVar);
                M0(bVar);
            } else {
                z8 = z10;
                i10 = i9;
                i11 = i8;
                arrayList3 = arrayList2;
                i12 = 1;
                iY0 = i10;
            }
            if (iY0 == i11 || !z8) {
                arrayList4 = arrayList3;
                i13 = i10;
            } else {
                if (this.f2028q >= i12) {
                    arrayList4 = arrayList3;
                    int i17 = iY0;
                    i13 = i10;
                    z9 = true;
                    t.B(this.f2029r.h(), this.f2030s, arrayList, arrayList2, i8, i17, true, this.f2025n);
                } else {
                    arrayList4 = arrayList3;
                    i13 = i10;
                    z9 = true;
                }
                O0(this.f2028q, z9);
            }
        }
        for (int i18 = i8; i18 < i13; i18++) {
            androidx.fragment.app.a aVar3 = arrayList.get(i18);
            if (arrayList4.get(i18).booleanValue() && aVar3.f2088v >= 0) {
                aVar3.f2088v = -1;
            }
            aVar3.y();
        }
        if (z11) {
            d1();
        }
    }

    private void f0(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
        int iIndexOf;
        int iIndexOf2;
        ArrayList<p> arrayList3 = this.L;
        int size = arrayList3 == null ? 0 : arrayList3.size();
        int i8 = 0;
        while (i8 < size) {
            p pVar = this.L.get(i8);
            if (arrayList == null || pVar.f2062a || (iIndexOf2 = arrayList.indexOf(pVar.f2063b)) == -1 || arrayList2 == null || !arrayList2.get(iIndexOf2).booleanValue()) {
                if (pVar.e() || (arrayList != null && pVar.f2063b.v(arrayList, 0, arrayList.size()))) {
                    this.L.remove(i8);
                    i8--;
                    size--;
                    if (arrayList == null || pVar.f2062a || (iIndexOf = arrayList.indexOf(pVar.f2063b)) == -1 || arrayList2 == null || !arrayList2.get(iIndexOf).booleanValue()) {
                        pVar.d();
                    }
                }
                i8++;
            } else {
                this.L.remove(i8);
                i8--;
                size--;
            }
            pVar.c();
            i8++;
        }
    }

    static int f1(int i8) {
        if (i8 == 4097) {
            return 8194;
        }
        if (i8 != 4099) {
            return i8 != 8194 ? 0 : 4097;
        }
        return 4099;
    }

    private void k0() {
        if (P) {
            Iterator<y> it = s().iterator();
            while (it.hasNext()) {
                it.next().k();
            }
        } else if (this.L != null) {
            while (!this.L.isEmpty()) {
                this.L.remove(0).d();
            }
        }
    }

    private boolean l0(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
        synchronized (this.f2012a) {
            if (this.f2012a.isEmpty()) {
                return false;
            }
            int size = this.f2012a.size();
            boolean zA = false;
            for (int i8 = 0; i8 < size; i8++) {
                zA |= this.f2012a.get(i8).a(arrayList, arrayList2);
            }
            this.f2012a.clear();
            this.f2029r.i().removeCallbacks(this.N);
            return zA;
        }
    }

    private void l1(Fragment fragment) {
        ViewGroup viewGroupP0 = p0(fragment);
        if (viewGroupP0 == null || fragment.s() + fragment.v() + fragment.I() + fragment.J() <= 0) {
            return;
        }
        int i8 = R.id.visible_removing_fragment_view_tag;
        if (viewGroupP0.getTag(i8) == null) {
            viewGroupP0.setTag(i8, fragment);
        }
        ((Fragment) viewGroupP0.getTag(i8)).M1(fragment.H());
    }

    private void n(Fragment fragment) {
        HashSet<t.b> hashSet = this.f2024m.get(fragment);
        if (hashSet != null) {
            Iterator<t.b> it = hashSet.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
            hashSet.clear();
            x(fragment);
            this.f2024m.remove(fragment);
        }
    }

    private androidx.fragment.app.n n0(Fragment fragment) {
        return this.M.d(fragment);
    }

    private void n1() {
        Iterator<q> it = this.f2014c.k().iterator();
        while (it.hasNext()) {
            T0(it.next());
        }
    }

    private void o1() {
        synchronized (this.f2012a) {
            if (this.f2012a.isEmpty()) {
                this.f2019h.f(m0() > 0 && I0(this.f2031t));
            } else {
                this.f2019h.f(true);
            }
        }
    }

    private void p() {
        if (K0()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    private ViewGroup p0(Fragment fragment) {
        ViewGroup viewGroup = fragment.M;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.D > 0 && this.f2030s.e()) {
            View viewD = this.f2030s.d(fragment.D);
            if (viewD instanceof ViewGroup) {
                return (ViewGroup) viewD;
            }
        }
        return null;
    }

    private void q() {
        this.f2013b = false;
        this.J.clear();
        this.I.clear();
    }

    private Set<y> s() {
        HashSet hashSet = new HashSet();
        Iterator<q> it = this.f2014c.k().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = it.next().k().M;
            if (viewGroup != null) {
                hashSet.add(y.o(viewGroup, y0()));
            }
        }
        return hashSet;
    }

    private Set<y> t(ArrayList<androidx.fragment.app.a> arrayList, int i8, int i9) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i8 < i9) {
            Iterator<s.a> it = arrayList.get(i8).f2218c.iterator();
            while (it.hasNext()) {
                Fragment fragment = it.next().f2236b;
                if (fragment != null && (viewGroup = fragment.M) != null) {
                    hashSet.add(y.n(viewGroup, this));
                }
            }
            i8++;
        }
        return hashSet;
    }

    private void v(Fragment fragment) {
        Animator animator;
        if (fragment.N != null) {
            e.d dVarC = androidx.fragment.app.e.c(this.f2029r.h(), fragment, !fragment.F, fragment.H());
            if (dVarC == null || (animator = dVarC.f2173b) == null) {
                if (dVarC != null) {
                    fragment.N.startAnimation(dVarC.f2172a);
                    dVarC.f2172a.start();
                }
                fragment.N.setVisibility((!fragment.F || fragment.f0()) ? 0 : 8);
                if (fragment.f0()) {
                    fragment.I1(false);
                }
            } else {
                animator.setTarget(fragment.N);
                if (!fragment.F) {
                    fragment.N.setVisibility(0);
                } else if (fragment.f0()) {
                    fragment.I1(false);
                } else {
                    ViewGroup viewGroup = fragment.M;
                    View view = fragment.N;
                    viewGroup.startViewTransition(view);
                    dVarC.f2173b.addListener(new h(viewGroup, view, fragment));
                }
                dVarC.f2173b.start();
            }
        }
        D0(fragment);
        fragment.T = false;
        fragment.G0(fragment.F);
    }

    private void x(Fragment fragment) {
        fragment.f1();
        this.f2026o.n(fragment, false);
        fragment.M = null;
        fragment.N = null;
        fragment.Z = null;
        fragment.f1955a0.setValue(null);
        fragment.f1975u = false;
    }

    static Fragment z0(View view) {
        Object tag = view.getTag(R.id.fragment_container_view_tag);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    void A() {
        this.E = false;
        this.F = false;
        this.M.j(false);
        T(0);
    }

    ViewModelStore A0(Fragment fragment) {
        return this.M.g(fragment);
    }

    void B(Configuration configuration) {
        for (Fragment fragment : this.f2014c.n()) {
            if (fragment != null) {
                fragment.Z0(configuration);
            }
        }
    }

    void B0() {
        b0(true);
        if (this.f2019h.c()) {
            V0();
        } else {
            this.f2018g.c();
        }
    }

    boolean C(MenuItem menuItem) {
        if (this.f2028q < 1) {
            return false;
        }
        for (Fragment fragment : this.f2014c.n()) {
            if (fragment != null && fragment.a1(menuItem)) {
                return true;
            }
        }
        return false;
    }

    void C0(Fragment fragment) {
        if (F0(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (fragment.F) {
            return;
        }
        fragment.F = true;
        fragment.T = true ^ fragment.T;
        l1(fragment);
    }

    void D() {
        this.E = false;
        this.F = false;
        this.M.j(false);
        T(1);
    }

    void D0(Fragment fragment) {
        if (fragment.f1972r && G0(fragment)) {
            this.D = true;
        }
    }

    boolean E(Menu menu, MenuInflater menuInflater) {
        if (this.f2028q < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z8 = false;
        for (Fragment fragment : this.f2014c.n()) {
            if (fragment != null && H0(fragment) && fragment.c1(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(fragment);
                z8 = true;
            }
        }
        if (this.f2016e != null) {
            for (int i8 = 0; i8 < this.f2016e.size(); i8++) {
                Fragment fragment2 = this.f2016e.get(i8);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.C0();
                }
            }
        }
        this.f2016e = arrayList;
        return z8;
    }

    public boolean E0() {
        return this.G;
    }

    void F() {
        this.G = true;
        b0(true);
        Y();
        T(-1);
        this.f2029r = null;
        this.f2030s = null;
        this.f2031t = null;
        if (this.f2018g != null) {
            this.f2019h.d();
            this.f2018g = null;
        }
        androidx.activity.result.b<Intent> bVar = this.f2037z;
        if (bVar != null) {
            bVar.c();
            this.A.c();
            this.B.c();
        }
    }

    void G() {
        T(1);
    }

    void H() {
        for (Fragment fragment : this.f2014c.n()) {
            if (fragment != null) {
                fragment.i1();
            }
        }
    }

    boolean H0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.i0();
    }

    void I(boolean z8) {
        for (Fragment fragment : this.f2014c.n()) {
            if (fragment != null) {
                fragment.j1(z8);
            }
        }
    }

    boolean I0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        FragmentManager fragmentManager = fragment.f1979y;
        return fragment.equals(fragmentManager.x0()) && I0(fragmentManager.f2031t);
    }

    void J(Fragment fragment) {
        Iterator<androidx.fragment.app.o> it = this.f2027p.iterator();
        while (it.hasNext()) {
            it.next().a(this, fragment);
        }
    }

    boolean J0(int i8) {
        return this.f2028q >= i8;
    }

    boolean K(MenuItem menuItem) {
        if (this.f2028q < 1) {
            return false;
        }
        for (Fragment fragment : this.f2014c.n()) {
            if (fragment != null && fragment.k1(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public boolean K0() {
        return this.E || this.F;
    }

    void L(Menu menu) {
        if (this.f2028q < 1) {
            return;
        }
        for (Fragment fragment : this.f2014c.n()) {
            if (fragment != null) {
                fragment.l1(menu);
            }
        }
    }

    void L0(Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i8, Bundle bundle) {
        if (this.f2037z == null) {
            this.f2029r.m(fragment, intent, i8, bundle);
            return;
        }
        this.C.addLast(new LaunchedFragmentInfo(fragment.f1966l, i8));
        if (intent != null && bundle != null) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        this.f2037z.a(intent);
    }

    void N() {
        T(5);
    }

    void N0(Fragment fragment) {
        if (!this.f2014c.c(fragment.f1966l)) {
            if (F0(3)) {
                Log.d("FragmentManager", "Ignoring moving " + fragment + " to state " + this.f2028q + "since it is not added to " + this);
                return;
            }
            return;
        }
        P0(fragment);
        View view = fragment.N;
        if (view != null && fragment.S && fragment.M != null) {
            float f8 = fragment.U;
            if (f8 > 0.0f) {
                view.setAlpha(f8);
            }
            fragment.U = 0.0f;
            fragment.S = false;
            e.d dVarC = androidx.fragment.app.e.c(this.f2029r.h(), fragment, true, fragment.H());
            if (dVarC != null) {
                Animation animation = dVarC.f2172a;
                if (animation != null) {
                    fragment.N.startAnimation(animation);
                } else {
                    dVarC.f2173b.setTarget(fragment.N);
                    dVarC.f2173b.start();
                }
            }
        }
        if (fragment.T) {
            v(fragment);
        }
    }

    void O(boolean z8) {
        for (Fragment fragment : this.f2014c.n()) {
            if (fragment != null) {
                fragment.n1(z8);
            }
        }
    }

    void O0(int i8, boolean z8) {
        androidx.fragment.app.j<?> jVar;
        if (this.f2029r == null && i8 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z8 || i8 != this.f2028q) {
            this.f2028q = i8;
            if (P) {
                this.f2014c.r();
            } else {
                Iterator<Fragment> it = this.f2014c.n().iterator();
                while (it.hasNext()) {
                    N0(it.next());
                }
                for (q qVar : this.f2014c.k()) {
                    Fragment fragmentK = qVar.k();
                    if (!fragmentK.S) {
                        N0(fragmentK);
                    }
                    if (fragmentK.f1973s && !fragmentK.g0()) {
                        this.f2014c.q(qVar);
                    }
                }
            }
            n1();
            if (this.D && (jVar = this.f2029r) != null && this.f2028q == 7) {
                jVar.n();
                this.D = false;
            }
        }
    }

    boolean P(Menu menu) {
        boolean z8 = false;
        if (this.f2028q < 1) {
            return false;
        }
        for (Fragment fragment : this.f2014c.n()) {
            if (fragment != null && H0(fragment) && fragment.o1(menu)) {
                z8 = true;
            }
        }
        return z8;
    }

    void P0(Fragment fragment) {
        Q0(fragment, this.f2028q);
    }

    void Q() {
        o1();
        M(this.f2032u);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void Q0(androidx.fragment.app.Fragment r11, int r12) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentManager.Q0(androidx.fragment.app.Fragment, int):void");
    }

    void R() {
        this.E = false;
        this.F = false;
        this.M.j(false);
        T(7);
    }

    void R0() {
        if (this.f2029r == null) {
            return;
        }
        this.E = false;
        this.F = false;
        this.M.j(false);
        for (Fragment fragment : this.f2014c.n()) {
            if (fragment != null) {
                fragment.p0();
            }
        }
    }

    void S() {
        this.E = false;
        this.F = false;
        this.M.j(false);
        T(5);
    }

    void S0(androidx.fragment.app.g gVar) {
        View view;
        for (q qVar : this.f2014c.k()) {
            Fragment fragmentK = qVar.k();
            if (fragmentK.D == gVar.getId() && (view = fragmentK.N) != null && view.getParent() == null) {
                fragmentK.M = gVar;
                qVar.b();
            }
        }
    }

    void T0(q qVar) {
        Fragment fragmentK = qVar.k();
        if (fragmentK.O) {
            if (this.f2013b) {
                this.H = true;
                return;
            }
            fragmentK.O = false;
            if (P) {
                qVar.m();
            } else {
                P0(fragmentK);
            }
        }
    }

    void U() {
        this.F = true;
        this.M.j(true);
        T(4);
    }

    public void U0(int i8, int i9) {
        if (i8 >= 0) {
            Z(new o(null, i8, i9), false);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i8);
    }

    void V() {
        T(2);
    }

    public boolean V0() {
        return W0(null, -1, 0);
    }

    public void X(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2 = str + "    ";
        this.f2014c.e(str, fileDescriptor, printWriter, strArr);
        ArrayList<Fragment> arrayList = this.f2016e;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i8 = 0; i8 < size2; i8++) {
                Fragment fragment = this.f2016e.get(i8);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i8);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
        ArrayList<androidx.fragment.app.a> arrayList2 = this.f2015d;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i9 = 0; i9 < size; i9++) {
                androidx.fragment.app.a aVar = this.f2015d.get(i9);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i9);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.o(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f2020i.get());
        synchronized (this.f2012a) {
            int size3 = this.f2012a.size();
            if (size3 > 0) {
                printWriter.print(str);
                printWriter.println("Pending Actions:");
                for (int i10 = 0; i10 < size3; i10++) {
                    n nVar = this.f2012a.get(i10);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i10);
                    printWriter.print(": ");
                    printWriter.println(nVar);
                }
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f2029r);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f2030s);
        if (this.f2031t != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f2031t);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f2028q);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.E);
        printWriter.print(" mStopped=");
        printWriter.print(this.F);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.G);
        if (this.D) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.D);
        }
    }

    boolean X0(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, String str, int i8, int i9) {
        int i10;
        ArrayList<androidx.fragment.app.a> arrayList3 = this.f2015d;
        if (arrayList3 == null) {
            return false;
        }
        if (str == null && i8 < 0 && (i9 & 1) == 0) {
            int size = arrayList3.size() - 1;
            if (size < 0) {
                return false;
            }
            arrayList.add(this.f2015d.remove(size));
            arrayList2.add(Boolean.TRUE);
        } else {
            if (str != null || i8 >= 0) {
                int size2 = arrayList3.size() - 1;
                while (size2 >= 0) {
                    androidx.fragment.app.a aVar = this.f2015d.get(size2);
                    if ((str != null && str.equals(aVar.t())) || (i8 >= 0 && i8 == aVar.f2088v)) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    return false;
                }
                if ((i9 & 1) != 0) {
                    while (true) {
                        size2--;
                        if (size2 < 0) {
                            break;
                        }
                        androidx.fragment.app.a aVar2 = this.f2015d.get(size2);
                        if (str == null || !str.equals(aVar2.t())) {
                            if (i8 < 0 || i8 != aVar2.f2088v) {
                                break;
                            }
                        }
                    }
                }
                i10 = size2;
            } else {
                i10 = -1;
            }
            if (i10 == this.f2015d.size() - 1) {
                return false;
            }
            for (int size3 = this.f2015d.size() - 1; size3 > i10; size3--) {
                arrayList.add(this.f2015d.remove(size3));
                arrayList2.add(Boolean.TRUE);
            }
        }
        return true;
    }

    void Z(n nVar, boolean z8) {
        if (!z8) {
            if (this.f2029r == null) {
                if (!this.G) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            p();
        }
        synchronized (this.f2012a) {
            if (this.f2029r == null) {
                if (!z8) {
                    throw new IllegalStateException("Activity has been destroyed");
                }
            } else {
                this.f2012a.add(nVar);
                h1();
            }
        }
    }

    void Z0(Fragment fragment, t.b bVar) {
        HashSet<t.b> hashSet = this.f2024m.get(fragment);
        if (hashSet != null && hashSet.remove(bVar) && hashSet.isEmpty()) {
            this.f2024m.remove(fragment);
            if (fragment.f1961g < 5) {
                x(fragment);
                P0(fragment);
            }
        }
    }

    void a1(Fragment fragment) {
        if (F0(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.f1978x);
        }
        boolean z8 = !fragment.g0();
        if (!fragment.G || z8) {
            this.f2014c.s(fragment);
            if (G0(fragment)) {
                this.D = true;
            }
            fragment.f1973s = true;
            l1(fragment);
        }
    }

    boolean b0(boolean z8) {
        a0(z8);
        boolean z9 = false;
        while (l0(this.I, this.J)) {
            this.f2013b = true;
            try {
                b1(this.I, this.J);
                q();
                z9 = true;
            } catch (Throwable th) {
                q();
                throw th;
            }
        }
        o1();
        W();
        this.f2014c.b();
        return z9;
    }

    void c0(n nVar, boolean z8) {
        if (z8 && (this.f2029r == null || this.G)) {
            return;
        }
        a0(z8);
        if (nVar.a(this.I, this.J)) {
            this.f2013b = true;
            try {
                b1(this.I, this.J);
            } finally {
                q();
            }
        }
        o1();
        W();
        this.f2014c.b();
    }

    void c1(Fragment fragment) {
        this.M.i(fragment);
    }

    void e(androidx.fragment.app.a aVar) {
        if (this.f2015d == null) {
            this.f2015d = new ArrayList<>();
        }
        this.f2015d.add(aVar);
    }

    void e1(Parcelable parcelable) {
        q qVar;
        if (parcelable == null) {
            return;
        }
        FragmentManagerState fragmentManagerState = (FragmentManagerState) parcelable;
        if (fragmentManagerState.f2065g == null) {
            return;
        }
        this.f2014c.t();
        Iterator<FragmentState> it = fragmentManagerState.f2065g.iterator();
        while (it.hasNext()) {
            FragmentState next = it.next();
            if (next != null) {
                Fragment fragmentC = this.M.c(next.f2074h);
                if (fragmentC != null) {
                    if (F0(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + fragmentC);
                    }
                    qVar = new q(this.f2026o, this.f2014c, fragmentC, next);
                } else {
                    qVar = new q(this.f2026o, this.f2014c, this.f2029r.h().getClassLoader(), q0(), next);
                }
                Fragment fragmentK = qVar.k();
                fragmentK.f1979y = this;
                if (F0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + fragmentK.f1966l + "): " + fragmentK);
                }
                qVar.o(this.f2029r.h().getClassLoader());
                this.f2014c.p(qVar);
                qVar.t(this.f2028q);
            }
        }
        for (Fragment fragment : this.M.f()) {
            if (!this.f2014c.c(fragment.f1966l)) {
                if (F0(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + fragment + " that was not found in the set of active Fragments " + fragmentManagerState.f2065g);
                }
                this.M.i(fragment);
                fragment.f1979y = this;
                q qVar2 = new q(this.f2026o, this.f2014c, fragment);
                qVar2.t(1);
                qVar2.m();
                fragment.f1973s = true;
                qVar2.m();
            }
        }
        this.f2014c.u(fragmentManagerState.f2066h);
        if (fragmentManagerState.f2067i != null) {
            this.f2015d = new ArrayList<>(fragmentManagerState.f2067i.length);
            int i8 = 0;
            while (true) {
                BackStackState[] backStackStateArr = fragmentManagerState.f2067i;
                if (i8 >= backStackStateArr.length) {
                    break;
                }
                androidx.fragment.app.a aVarA = backStackStateArr[i8].a(this);
                if (F0(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i8 + " (index " + aVarA.f2088v + "): " + aVarA);
                    PrintWriter printWriter = new PrintWriter(new x("FragmentManager"));
                    aVarA.p("  ", printWriter, false);
                    printWriter.close();
                }
                this.f2015d.add(aVarA);
                i8++;
            }
        } else {
            this.f2015d = null;
        }
        this.f2020i.set(fragmentManagerState.f2068j);
        String str = fragmentManagerState.f2069k;
        if (str != null) {
            Fragment fragmentG0 = g0(str);
            this.f2032u = fragmentG0;
            M(fragmentG0);
        }
        ArrayList<String> arrayList = fragmentManagerState.f2070l;
        if (arrayList != null) {
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                Bundle bundle = fragmentManagerState.f2071m.get(i9);
                bundle.setClassLoader(this.f2029r.h().getClassLoader());
                this.f2021j.put(arrayList.get(i9), bundle);
            }
        }
        this.C = new ArrayDeque<>(fragmentManagerState.f2072n);
    }

    void f(Fragment fragment, t.b bVar) {
        if (this.f2024m.get(fragment) == null) {
            this.f2024m.put(fragment, new HashSet<>());
        }
        this.f2024m.get(fragment).add(bVar);
    }

    q g(Fragment fragment) {
        if (F0(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        q qVarW = w(fragment);
        fragment.f1979y = this;
        this.f2014c.p(qVarW);
        if (!fragment.G) {
            this.f2014c.a(fragment);
            fragment.f1973s = false;
            if (fragment.N == null) {
                fragment.T = false;
            }
            if (G0(fragment)) {
                this.D = true;
            }
        }
        return qVarW;
    }

    Fragment g0(String str) {
        return this.f2014c.f(str);
    }

    Parcelable g1() {
        int size;
        k0();
        Y();
        b0(true);
        this.E = true;
        this.M.j(true);
        ArrayList<FragmentState> arrayListV = this.f2014c.v();
        BackStackState[] backStackStateArr = null;
        if (arrayListV.isEmpty()) {
            if (F0(2)) {
                Log.v("FragmentManager", "saveAllState: no fragments!");
            }
            return null;
        }
        ArrayList<String> arrayListW = this.f2014c.w();
        ArrayList<androidx.fragment.app.a> arrayList = this.f2015d;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            backStackStateArr = new BackStackState[size];
            for (int i8 = 0; i8 < size; i8++) {
                backStackStateArr[i8] = new BackStackState(this.f2015d.get(i8));
                if (F0(2)) {
                    Log.v("FragmentManager", "saveAllState: adding back stack #" + i8 + ": " + this.f2015d.get(i8));
                }
            }
        }
        FragmentManagerState fragmentManagerState = new FragmentManagerState();
        fragmentManagerState.f2065g = arrayListV;
        fragmentManagerState.f2066h = arrayListW;
        fragmentManagerState.f2067i = backStackStateArr;
        fragmentManagerState.f2068j = this.f2020i.get();
        Fragment fragment = this.f2032u;
        if (fragment != null) {
            fragmentManagerState.f2069k = fragment.f1966l;
        }
        fragmentManagerState.f2070l.addAll(this.f2021j.keySet());
        fragmentManagerState.f2071m.addAll(this.f2021j.values());
        fragmentManagerState.f2072n = new ArrayList<>(this.C);
        return fragmentManagerState;
    }

    public void h(androidx.fragment.app.o oVar) {
        this.f2027p.add(oVar);
    }

    public Fragment h0(int i8) {
        return this.f2014c.g(i8);
    }

    void h1() {
        synchronized (this.f2012a) {
            ArrayList<p> arrayList = this.L;
            boolean z8 = (arrayList == null || arrayList.isEmpty()) ? false : true;
            boolean z9 = this.f2012a.size() == 1;
            if (z8 || z9) {
                this.f2029r.i().removeCallbacks(this.N);
                this.f2029r.i().post(this.N);
                o1();
            }
        }
    }

    void i(Fragment fragment) {
        this.M.a(fragment);
    }

    public Fragment i0(String str) {
        return this.f2014c.h(str);
    }

    void i1(Fragment fragment, boolean z8) {
        ViewGroup viewGroupP0 = p0(fragment);
        if (viewGroupP0 == null || !(viewGroupP0 instanceof androidx.fragment.app.g)) {
            return;
        }
        ((androidx.fragment.app.g) viewGroupP0).setDrawDisappearingViewsLast(!z8);
    }

    int j() {
        return this.f2020i.getAndIncrement();
    }

    Fragment j0(String str) {
        return this.f2014c.i(str);
    }

    void j1(Fragment fragment, Lifecycle.State state) {
        if (fragment.equals(g0(fragment.f1966l)) && (fragment.f1980z == null || fragment.f1979y == this)) {
            fragment.X = state;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    @android.annotation.SuppressLint({"SyntheticAccessor"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void k(androidx.fragment.app.j<?> r3, androidx.fragment.app.f r4, androidx.fragment.app.Fragment r5) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentManager.k(androidx.fragment.app.j, androidx.fragment.app.f, androidx.fragment.app.Fragment):void");
    }

    void k1(Fragment fragment) {
        if (fragment == null || (fragment.equals(g0(fragment.f1966l)) && (fragment.f1980z == null || fragment.f1979y == this))) {
            Fragment fragment2 = this.f2032u;
            this.f2032u = fragment;
            M(fragment2);
            M(this.f2032u);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    void l(Fragment fragment) {
        if (F0(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.G) {
            fragment.G = false;
            if (fragment.f1972r) {
                return;
            }
            this.f2014c.a(fragment);
            if (F0(2)) {
                Log.v("FragmentManager", "add from attach: " + fragment);
            }
            if (G0(fragment)) {
                this.D = true;
            }
        }
    }

    public s m() {
        return new androidx.fragment.app.a(this);
    }

    public int m0() {
        ArrayList<androidx.fragment.app.a> arrayList = this.f2015d;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    void m1(Fragment fragment) {
        if (F0(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.F) {
            fragment.F = false;
            fragment.T = !fragment.T;
        }
    }

    boolean o() {
        boolean zG0 = false;
        for (Fragment fragment : this.f2014c.l()) {
            if (fragment != null) {
                zG0 = G0(fragment);
            }
            if (zG0) {
                return true;
            }
        }
        return false;
    }

    androidx.fragment.app.f o0() {
        return this.f2030s;
    }

    public androidx.fragment.app.i q0() {
        androidx.fragment.app.i iVar = this.f2033v;
        if (iVar != null) {
            return iVar;
        }
        Fragment fragment = this.f2031t;
        return fragment != null ? fragment.f1979y.q0() : this.f2034w;
    }

    public final void r(String str) {
        this.f2021j.remove(str);
    }

    r r0() {
        return this.f2014c;
    }

    public List<Fragment> s0() {
        return this.f2014c.n();
    }

    androidx.fragment.app.j<?> t0() {
        return this.f2029r;
    }

    public String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.f2031t;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            obj = this.f2031t;
        } else {
            androidx.fragment.app.j<?> jVar = this.f2029r;
            if (jVar == null) {
                sb.append("null");
                sb.append("}}");
                return sb.toString();
            }
            sb.append(jVar.getClass().getSimpleName());
            sb.append("{");
            obj = this.f2029r;
        }
        sb.append(Integer.toHexString(System.identityHashCode(obj)));
        sb.append("}");
        sb.append("}}");
        return sb.toString();
    }

    void u(androidx.fragment.app.a aVar, boolean z8, boolean z9, boolean z10) {
        if (z8) {
            aVar.r(z10);
        } else {
            aVar.q();
        }
        ArrayList arrayList = new ArrayList(1);
        ArrayList arrayList2 = new ArrayList(1);
        arrayList.add(aVar);
        arrayList2.add(Boolean.valueOf(z8));
        if (z9 && this.f2028q >= 1) {
            t.B(this.f2029r.h(), this.f2030s, arrayList, arrayList2, 0, 1, true, this.f2025n);
        }
        if (z10) {
            O0(this.f2028q, true);
        }
        for (Fragment fragment : this.f2014c.l()) {
            if (fragment != null && fragment.N != null && fragment.S && aVar.u(fragment.D)) {
                float f8 = fragment.U;
                if (f8 > 0.0f) {
                    fragment.N.setAlpha(f8);
                }
                if (z10) {
                    fragment.U = 0.0f;
                } else {
                    fragment.U = -1.0f;
                    fragment.S = false;
                }
            }
        }
    }

    LayoutInflater.Factory2 u0() {
        return this.f2017f;
    }

    androidx.fragment.app.l v0() {
        return this.f2026o;
    }

    q w(Fragment fragment) {
        q qVarM = this.f2014c.m(fragment.f1966l);
        if (qVarM != null) {
            return qVarM;
        }
        q qVar = new q(this.f2026o, this.f2014c, fragment);
        qVar.o(this.f2029r.h().getClassLoader());
        qVar.t(this.f2028q);
        return qVar;
    }

    Fragment w0() {
        return this.f2031t;
    }

    public Fragment x0() {
        return this.f2032u;
    }

    void y(Fragment fragment) {
        if (F0(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (fragment.G) {
            return;
        }
        fragment.G = true;
        if (fragment.f1972r) {
            if (F0(2)) {
                Log.v("FragmentManager", "remove from detach: " + fragment);
            }
            this.f2014c.s(fragment);
            if (G0(fragment)) {
                this.D = true;
            }
            l1(fragment);
        }
    }

    z y0() {
        z zVar = this.f2035x;
        if (zVar != null) {
            return zVar;
        }
        Fragment fragment = this.f2031t;
        return fragment != null ? fragment.f1979y.y0() : this.f2036y;
    }

    void z() {
        this.E = false;
        this.F = false;
        this.M.j(false);
        T(4);
    }
}
