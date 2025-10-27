package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import t.b;

/* loaded from: classes.dex */
abstract class y {

    /* renamed from: a, reason: collision with root package name */
    private final ViewGroup f2321a;

    /* renamed from: b, reason: collision with root package name */
    final ArrayList<e> f2322b = new ArrayList<>();

    /* renamed from: c, reason: collision with root package name */
    final ArrayList<e> f2323c = new ArrayList<>();

    /* renamed from: d, reason: collision with root package name */
    boolean f2324d = false;

    /* renamed from: e, reason: collision with root package name */
    boolean f2325e = false;

    class a implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ d f2326g;

        a(d dVar) {
            this.f2326g = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y.this.f2322b.contains(this.f2326g)) {
                this.f2326g.e().applyState(this.f2326g.f().N);
            }
        }
    }

    class b implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ d f2328g;

        b(d dVar) {
            this.f2328g = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            y.this.f2322b.remove(this.f2328g);
            y.this.f2323c.remove(this.f2328g);
        }
    }

    static /* synthetic */ class c {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2330a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f2331b;

        static {
            int[] iArr = new int[e.b.values().length];
            f2331b = iArr;
            try {
                iArr[e.b.ADDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2331b[e.b.REMOVING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2331b[e.b.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[e.c.values().length];
            f2330a = iArr2;
            try {
                iArr2[e.c.REMOVED.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2330a[e.c.VISIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2330a[e.c.GONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f2330a[e.c.INVISIBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private static class d extends e {

        /* renamed from: h, reason: collision with root package name */
        private final q f2332h;

        d(e.c cVar, e.b bVar, q qVar, t.b bVar2) {
            super(cVar, bVar, qVar.k(), bVar2);
            this.f2332h = qVar;
        }

        @Override // androidx.fragment.app.y.e
        public void c() {
            super.c();
            this.f2332h.m();
        }

        @Override // androidx.fragment.app.y.e
        void l() {
            if (g() == e.b.ADDING) {
                Fragment fragmentK = this.f2332h.k();
                View viewFindFocus = fragmentK.N.findFocus();
                if (viewFindFocus != null) {
                    fragmentK.G1(viewFindFocus);
                    if (FragmentManager.F0(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + fragmentK);
                    }
                }
                View viewY1 = f().y1();
                if (viewY1.getParent() == null) {
                    this.f2332h.b();
                    viewY1.setAlpha(0.0f);
                }
                if (viewY1.getAlpha() == 0.0f && viewY1.getVisibility() == 0) {
                    viewY1.setVisibility(4);
                }
                viewY1.setAlpha(fragmentK.K());
            }
        }
    }

    static class e {

        /* renamed from: a, reason: collision with root package name */
        private c f2333a;

        /* renamed from: b, reason: collision with root package name */
        private b f2334b;

        /* renamed from: c, reason: collision with root package name */
        private final Fragment f2335c;

        /* renamed from: d, reason: collision with root package name */
        private final List<Runnable> f2336d = new ArrayList();

        /* renamed from: e, reason: collision with root package name */
        private final HashSet<t.b> f2337e = new HashSet<>();

        /* renamed from: f, reason: collision with root package name */
        private boolean f2338f = false;

        /* renamed from: g, reason: collision with root package name */
        private boolean f2339g = false;

        class a implements b.a {
            a() {
            }

            @Override // t.b.a
            public void a() {
                e.this.b();
            }
        }

        enum b {
            NONE,
            ADDING,
            REMOVING
        }

        enum c {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;

            static c from(int i8) {
                if (i8 == 0) {
                    return VISIBLE;
                }
                if (i8 == 4) {
                    return INVISIBLE;
                }
                if (i8 == 8) {
                    return GONE;
                }
                throw new IllegalArgumentException("Unknown visibility " + i8);
            }

            static c from(View view) {
                return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? INVISIBLE : from(view.getVisibility());
            }

            void applyState(View view) {
                int i8;
                int i9 = c.f2330a[ordinal()];
                if (i9 == 1) {
                    ViewGroup viewGroup = (ViewGroup) view.getParent();
                    if (viewGroup != null) {
                        if (FragmentManager.F0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                        }
                        viewGroup.removeView(view);
                        return;
                    }
                    return;
                }
                if (i9 == 2) {
                    if (FragmentManager.F0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
                    }
                    i8 = 0;
                } else {
                    if (i9 != 3) {
                        if (i9 != 4) {
                            return;
                        }
                        if (FragmentManager.F0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
                        }
                        view.setVisibility(4);
                        return;
                    }
                    if (FragmentManager.F0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
                    }
                    i8 = 8;
                }
                view.setVisibility(i8);
            }
        }

        e(c cVar, b bVar, Fragment fragment, t.b bVar2) {
            this.f2333a = cVar;
            this.f2334b = bVar;
            this.f2335c = fragment;
            bVar2.c(new a());
        }

        final void a(Runnable runnable) {
            this.f2336d.add(runnable);
        }

        final void b() {
            if (h()) {
                return;
            }
            this.f2338f = true;
            if (this.f2337e.isEmpty()) {
                c();
                return;
            }
            Iterator it = new ArrayList(this.f2337e).iterator();
            while (it.hasNext()) {
                ((t.b) it.next()).a();
            }
        }

        public void c() {
            if (this.f2339g) {
                return;
            }
            if (FragmentManager.F0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f2339g = true;
            Iterator<Runnable> it = this.f2336d.iterator();
            while (it.hasNext()) {
                it.next().run();
            }
        }

        public final void d(t.b bVar) {
            if (this.f2337e.remove(bVar) && this.f2337e.isEmpty()) {
                c();
            }
        }

        public c e() {
            return this.f2333a;
        }

        public final Fragment f() {
            return this.f2335c;
        }

        b g() {
            return this.f2334b;
        }

        final boolean h() {
            return this.f2338f;
        }

        final boolean i() {
            return this.f2339g;
        }

        public final void j(t.b bVar) {
            l();
            this.f2337e.add(bVar);
        }

        final void k(c cVar, b bVar) {
            b bVar2;
            int i8 = c.f2331b[bVar.ordinal()];
            if (i8 != 1) {
                if (i8 != 2) {
                    if (i8 == 3 && this.f2333a != c.REMOVED) {
                        if (FragmentManager.F0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f2335c + " mFinalState = " + this.f2333a + " -> " + cVar + ". ");
                        }
                        this.f2333a = cVar;
                        return;
                    }
                    return;
                }
                if (FragmentManager.F0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f2335c + " mFinalState = " + this.f2333a + " -> REMOVED. mLifecycleImpact  = " + this.f2334b + " to REMOVING.");
                }
                this.f2333a = c.REMOVED;
                bVar2 = b.REMOVING;
            } else {
                if (this.f2333a != c.REMOVED) {
                    return;
                }
                if (FragmentManager.F0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f2335c + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.f2334b + " to ADDING.");
                }
                this.f2333a = c.VISIBLE;
                bVar2 = b.ADDING;
            }
            this.f2334b = bVar2;
        }

        void l() {
        }

        public String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {mFinalState = " + this.f2333a + "} {mLifecycleImpact = " + this.f2334b + "} {mFragment = " + this.f2335c + "}";
        }
    }

    y(ViewGroup viewGroup) {
        this.f2321a = viewGroup;
    }

    private void a(e.c cVar, e.b bVar, q qVar) {
        synchronized (this.f2322b) {
            t.b bVar2 = new t.b();
            e eVarH = h(qVar.k());
            if (eVarH != null) {
                eVarH.k(cVar, bVar);
                return;
            }
            d dVar = new d(cVar, bVar, qVar, bVar2);
            this.f2322b.add(dVar);
            dVar.a(new a(dVar));
            dVar.a(new b(dVar));
        }
    }

    private e h(Fragment fragment) {
        Iterator<e> it = this.f2322b.iterator();
        while (it.hasNext()) {
            e next = it.next();
            if (next.f().equals(fragment) && !next.h()) {
                return next;
            }
        }
        return null;
    }

    private e i(Fragment fragment) {
        Iterator<e> it = this.f2323c.iterator();
        while (it.hasNext()) {
            e next = it.next();
            if (next.f().equals(fragment) && !next.h()) {
                return next;
            }
        }
        return null;
    }

    static y n(ViewGroup viewGroup, FragmentManager fragmentManager) {
        return o(viewGroup, fragmentManager.y0());
    }

    static y o(ViewGroup viewGroup, z zVar) {
        int i8 = R.id.special_effects_controller_view_tag;
        Object tag = viewGroup.getTag(i8);
        if (tag instanceof y) {
            return (y) tag;
        }
        y yVarA = zVar.a(viewGroup);
        viewGroup.setTag(i8, yVarA);
        return yVarA;
    }

    private void q() {
        Iterator<e> it = this.f2322b.iterator();
        while (it.hasNext()) {
            e next = it.next();
            if (next.g() == e.b.ADDING) {
                next.k(e.c.from(next.f().y1().getVisibility()), e.b.NONE);
            }
        }
    }

    void b(e.c cVar, q qVar) {
        if (FragmentManager.F0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + qVar.k());
        }
        a(cVar, e.b.ADDING, qVar);
    }

    void c(q qVar) {
        if (FragmentManager.F0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + qVar.k());
        }
        a(e.c.GONE, e.b.NONE, qVar);
    }

    void d(q qVar) {
        if (FragmentManager.F0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + qVar.k());
        }
        a(e.c.REMOVED, e.b.REMOVING, qVar);
    }

    void e(q qVar) {
        if (FragmentManager.F0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + qVar.k());
        }
        a(e.c.VISIBLE, e.b.NONE, qVar);
    }

    abstract void f(List<e> list, boolean z8);

    void g() {
        if (this.f2325e) {
            return;
        }
        if (!androidx.core.view.v.D(this.f2321a)) {
            j();
            this.f2324d = false;
            return;
        }
        synchronized (this.f2322b) {
            if (!this.f2322b.isEmpty()) {
                ArrayList arrayList = new ArrayList(this.f2323c);
                this.f2323c.clear();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    e eVar = (e) it.next();
                    if (FragmentManager.F0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + eVar);
                    }
                    eVar.b();
                    if (!eVar.i()) {
                        this.f2323c.add(eVar);
                    }
                }
                q();
                ArrayList arrayList2 = new ArrayList(this.f2322b);
                this.f2322b.clear();
                this.f2323c.addAll(arrayList2);
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    ((e) it2.next()).l();
                }
                f(arrayList2, this.f2324d);
                this.f2324d = false;
            }
        }
    }

    void j() {
        String str;
        String str2;
        boolean zD = androidx.core.view.v.D(this.f2321a);
        synchronized (this.f2322b) {
            q();
            Iterator<e> it = this.f2322b.iterator();
            while (it.hasNext()) {
                it.next().l();
            }
            Iterator it2 = new ArrayList(this.f2323c).iterator();
            while (it2.hasNext()) {
                e eVar = (e) it2.next();
                if (FragmentManager.F0(2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("SpecialEffectsController: ");
                    if (zD) {
                        str2 = "";
                    } else {
                        str2 = "Container " + this.f2321a + " is not attached to window. ";
                    }
                    sb.append(str2);
                    sb.append("Cancelling running operation ");
                    sb.append(eVar);
                    Log.v("FragmentManager", sb.toString());
                }
                eVar.b();
            }
            Iterator it3 = new ArrayList(this.f2322b).iterator();
            while (it3.hasNext()) {
                e eVar2 = (e) it3.next();
                if (FragmentManager.F0(2)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("SpecialEffectsController: ");
                    if (zD) {
                        str = "";
                    } else {
                        str = "Container " + this.f2321a + " is not attached to window. ";
                    }
                    sb2.append(str);
                    sb2.append("Cancelling pending operation ");
                    sb2.append(eVar2);
                    Log.v("FragmentManager", sb2.toString());
                }
                eVar2.b();
            }
        }
    }

    void k() {
        if (this.f2325e) {
            this.f2325e = false;
            g();
        }
    }

    e.b l(q qVar) {
        e eVarH = h(qVar.k());
        if (eVarH != null) {
            return eVarH.g();
        }
        e eVarI = i(qVar.k());
        if (eVarI != null) {
            return eVarI.g();
        }
        return null;
    }

    public ViewGroup m() {
        return this.f2321a;
    }

    void p() {
        synchronized (this.f2322b) {
            q();
            this.f2325e = false;
            int size = this.f2322b.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                e eVar = this.f2322b.get(size);
                e.c cVarFrom = e.c.from(eVar.f().N);
                e.c cVarE = eVar.e();
                e.c cVar = e.c.VISIBLE;
                if (cVarE == cVar && cVarFrom != cVar) {
                    this.f2325e = eVar.f().j0();
                    break;
                }
                size--;
            }
        }
    }

    void r(boolean z8) {
        this.f2324d = z8;
    }
}
