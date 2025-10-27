package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.fragment.app.e;
import androidx.fragment.app.y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import t.b;

/* loaded from: classes.dex */
class b extends y {

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2089a;

        static {
            int[] iArr = new int[y.e.c.values().length];
            f2089a = iArr;
            try {
                iArr[y.e.c.GONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2089a[y.e.c.INVISIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2089a[y.e.c.REMOVED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2089a[y.e.c.VISIBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: androidx.fragment.app.b$b, reason: collision with other inner class name */
    class RunnableC0031b implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ List f2090g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ y.e f2091h;

        RunnableC0031b(List list, y.e eVar) {
            this.f2090g = list;
            this.f2091h = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f2090g.contains(this.f2091h)) {
                this.f2090g.remove(this.f2091h);
                b.this.s(this.f2091h);
            }
        }
    }

    class c extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f2093a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f2094b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f2095c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ y.e f2096d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ k f2097e;

        c(ViewGroup viewGroup, View view, boolean z8, y.e eVar, k kVar) {
            this.f2093a = viewGroup;
            this.f2094b = view;
            this.f2095c = z8;
            this.f2096d = eVar;
            this.f2097e = kVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f2093a.endViewTransition(this.f2094b);
            if (this.f2095c) {
                this.f2096d.e().applyState(this.f2094b);
            }
            this.f2097e.a();
        }
    }

    class d implements b.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Animator f2099a;

        d(Animator animator) {
            this.f2099a = animator;
        }

        @Override // t.b.a
        public void a() {
            this.f2099a.end();
        }
    }

    class e implements Animation.AnimationListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f2101a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f2102b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ k f2103c;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e eVar = e.this;
                eVar.f2101a.endViewTransition(eVar.f2102b);
                e.this.f2103c.a();
            }
        }

        e(ViewGroup viewGroup, View view, k kVar) {
            this.f2101a = viewGroup;
            this.f2102b = view;
            this.f2103c = kVar;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f2101a.post(new a());
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    class f implements b.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f2106a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewGroup f2107b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ k f2108c;

        f(View view, ViewGroup viewGroup, k kVar) {
            this.f2106a = view;
            this.f2107b = viewGroup;
            this.f2108c = kVar;
        }

        @Override // t.b.a
        public void a() {
            this.f2106a.clearAnimation();
            this.f2107b.endViewTransition(this.f2106a);
            this.f2108c.a();
        }
    }

    class g implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ y.e f2110g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ y.e f2111h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f2112i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ m.a f2113j;

        g(y.e eVar, y.e eVar2, boolean z8, m.a aVar) {
            this.f2110g = eVar;
            this.f2111h = eVar2;
            this.f2112i = z8;
            this.f2113j = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            t.f(this.f2110g.f(), this.f2111h.f(), this.f2112i, this.f2113j, false);
        }
    }

    class h implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ v f2115g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ View f2116h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ Rect f2117i;

        h(v vVar, View view, Rect rect) {
            this.f2115g = vVar;
            this.f2116h = view;
            this.f2117i = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2115g.k(this.f2116h, this.f2117i);
        }
    }

    class i implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ ArrayList f2119g;

        i(ArrayList arrayList) {
            this.f2119g = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            t.A(this.f2119g, 4);
        }
    }

    class j implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ m f2121g;

        j(m mVar) {
            this.f2121g = mVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2121g.a();
        }
    }

    private static class k extends l {

        /* renamed from: c, reason: collision with root package name */
        private boolean f2123c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f2124d;

        /* renamed from: e, reason: collision with root package name */
        private e.d f2125e;

        k(y.e eVar, t.b bVar, boolean z8) {
            super(eVar, bVar);
            this.f2124d = false;
            this.f2123c = z8;
        }

        e.d e(Context context) {
            if (this.f2124d) {
                return this.f2125e;
            }
            e.d dVarC = androidx.fragment.app.e.c(context, b().f(), b().e() == y.e.c.VISIBLE, this.f2123c);
            this.f2125e = dVarC;
            this.f2124d = true;
            return dVarC;
        }
    }

    private static class l {

        /* renamed from: a, reason: collision with root package name */
        private final y.e f2126a;

        /* renamed from: b, reason: collision with root package name */
        private final t.b f2127b;

        l(y.e eVar, t.b bVar) {
            this.f2126a = eVar;
            this.f2127b = bVar;
        }

        void a() {
            this.f2126a.d(this.f2127b);
        }

        y.e b() {
            return this.f2126a;
        }

        t.b c() {
            return this.f2127b;
        }

        boolean d() {
            y.e.c cVar;
            y.e.c cVarFrom = y.e.c.from(this.f2126a.f().N);
            y.e.c cVarE = this.f2126a.e();
            return cVarFrom == cVarE || !(cVarFrom == (cVar = y.e.c.VISIBLE) || cVarE == cVar);
        }
    }

    private static class m extends l {

        /* renamed from: c, reason: collision with root package name */
        private final Object f2128c;

        /* renamed from: d, reason: collision with root package name */
        private final boolean f2129d;

        /* renamed from: e, reason: collision with root package name */
        private final Object f2130e;

        m(y.e eVar, t.b bVar, boolean z8, boolean z9) {
            boolean zL;
            Object objQ;
            super(eVar, bVar);
            if (eVar.e() == y.e.c.VISIBLE) {
                Fragment fragmentF = eVar.f();
                this.f2128c = z8 ? fragmentF.L() : fragmentF.t();
                Fragment fragmentF2 = eVar.f();
                zL = z8 ? fragmentF2.l() : fragmentF2.k();
            } else {
                Fragment fragmentF3 = eVar.f();
                this.f2128c = z8 ? fragmentF3.O() : fragmentF3.w();
                zL = true;
            }
            this.f2129d = zL;
            if (z9) {
                Fragment fragmentF4 = eVar.f();
                objQ = z8 ? fragmentF4.Q() : fragmentF4.P();
            } else {
                objQ = null;
            }
            this.f2130e = objQ;
        }

        private v f(Object obj) {
            if (obj == null) {
                return null;
            }
            v vVar = t.f2244b;
            if (vVar != null && vVar.e(obj)) {
                return vVar;
            }
            v vVar2 = t.f2245c;
            if (vVar2 != null && vVar2.e(obj)) {
                return vVar2;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + b().f() + " is not a valid framework Transition or AndroidX Transition");
        }

        v e() {
            v vVarF = f(this.f2128c);
            v vVarF2 = f(this.f2130e);
            if (vVarF == null || vVarF2 == null || vVarF == vVarF2) {
                return vVarF != null ? vVarF : vVarF2;
            }
            throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + b().f() + " returned Transition " + this.f2128c + " which uses a different Transition  type than its shared element transition " + this.f2130e);
        }

        public Object g() {
            return this.f2130e;
        }

        Object h() {
            return this.f2128c;
        }

        public boolean i() {
            return this.f2130e != null;
        }

        boolean j() {
            return this.f2129d;
        }
    }

    b(ViewGroup viewGroup) {
        super(viewGroup);
    }

    private void w(List<k> list, List<y.e> list2, boolean z8, Map<y.e, Boolean> map) {
        StringBuilder sb;
        String str;
        e.d dVarE;
        ViewGroup viewGroupM = m();
        Context context = viewGroupM.getContext();
        ArrayList arrayList = new ArrayList();
        boolean z9 = false;
        for (k kVar : list) {
            if (kVar.d() || (dVarE = kVar.e(context)) == null) {
                kVar.a();
            } else {
                Animator animator = dVarE.f2173b;
                if (animator == null) {
                    arrayList.add(kVar);
                } else {
                    y.e eVarB = kVar.b();
                    Fragment fragmentF = eVarB.f();
                    if (Boolean.TRUE.equals(map.get(eVarB))) {
                        if (FragmentManager.F0(2)) {
                            Log.v("FragmentManager", "Ignoring Animator set on " + fragmentF + " as this Fragment was involved in a Transition.");
                        }
                        kVar.a();
                    } else {
                        boolean z10 = eVarB.e() == y.e.c.GONE;
                        if (z10) {
                            list2.remove(eVarB);
                        }
                        View view = fragmentF.N;
                        viewGroupM.startViewTransition(view);
                        animator.addListener(new c(viewGroupM, view, z10, eVarB, kVar));
                        animator.setTarget(view);
                        animator.start();
                        kVar.c().c(new d(animator));
                        z9 = true;
                    }
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            k kVar2 = (k) it.next();
            y.e eVarB2 = kVar2.b();
            Fragment fragmentF2 = eVarB2.f();
            if (z8) {
                if (FragmentManager.F0(2)) {
                    sb = new StringBuilder();
                    sb.append("Ignoring Animation set on ");
                    sb.append(fragmentF2);
                    str = " as Animations cannot run alongside Transitions.";
                    sb.append(str);
                    Log.v("FragmentManager", sb.toString());
                }
                kVar2.a();
            } else if (z9) {
                if (FragmentManager.F0(2)) {
                    sb = new StringBuilder();
                    sb.append("Ignoring Animation set on ");
                    sb.append(fragmentF2);
                    str = " as Animations cannot run alongside Animators.";
                    sb.append(str);
                    Log.v("FragmentManager", sb.toString());
                }
                kVar2.a();
            } else {
                View view2 = fragmentF2.N;
                Animation animation = (Animation) w.h.d(((e.d) w.h.d(kVar2.e(context))).f2172a);
                if (eVarB2.e() != y.e.c.REMOVED) {
                    view2.startAnimation(animation);
                    kVar2.a();
                } else {
                    viewGroupM.startViewTransition(view2);
                    e.RunnableC0033e runnableC0033e = new e.RunnableC0033e(animation, viewGroupM, view2);
                    runnableC0033e.setAnimationListener(new e(viewGroupM, view2, kVar2));
                    view2.startAnimation(runnableC0033e);
                }
                kVar2.c().c(new f(view2, viewGroupM, kVar2));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Map<y.e, Boolean> x(List<m> list, List<y.e> list2, boolean z8, y.e eVar, y.e eVar2) {
        View view;
        Object obj;
        ArrayList<View> arrayList;
        Object obj2;
        ArrayList<View> arrayList2;
        y.e eVar3;
        y.e eVar4;
        View view2;
        Object objN;
        m.a aVar;
        ArrayList<View> arrayList3;
        y.e eVar5;
        ArrayList<View> arrayList4;
        Rect rect;
        View view3;
        v vVar;
        y.e eVar6;
        View view4;
        boolean z9 = z8;
        y.e eVar7 = eVar;
        y.e eVar8 = eVar2;
        HashMap map = new HashMap();
        v vVar2 = null;
        for (m mVar : list) {
            if (!mVar.d()) {
                v vVarE = mVar.e();
                if (vVar2 == null) {
                    vVar2 = vVarE;
                } else if (vVarE != null && vVar2 != vVarE) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + mVar.b().f() + " returned Transition " + mVar.h() + " which uses a different Transition  type than other Fragments.");
                }
            }
        }
        if (vVar2 == null) {
            for (m mVar2 : list) {
                map.put(mVar2.b(), Boolean.FALSE);
                mVar2.a();
            }
            return map;
        }
        View view5 = new View(m().getContext());
        Rect rect2 = new Rect();
        ArrayList<View> arrayList5 = new ArrayList<>();
        ArrayList<View> arrayList6 = new ArrayList<>();
        m.a aVar2 = new m.a();
        Object obj3 = null;
        View view6 = null;
        boolean z10 = false;
        for (m mVar3 : list) {
            if (!mVar3.i() || eVar7 == null || eVar8 == null) {
                aVar = aVar2;
                arrayList3 = arrayList6;
                eVar5 = eVar7;
                arrayList4 = arrayList5;
                rect = rect2;
                view3 = view5;
                vVar = vVar2;
                eVar6 = eVar8;
                view6 = view6;
            } else {
                Object objB = vVar2.B(vVar2.g(mVar3.g()));
                ArrayList<String> arrayListR = eVar2.f().R();
                ArrayList<String> arrayListR2 = eVar.f().R();
                ArrayList<String> arrayListS = eVar.f().S();
                View view7 = view6;
                int i8 = 0;
                while (i8 < arrayListS.size()) {
                    int iIndexOf = arrayListR.indexOf(arrayListS.get(i8));
                    ArrayList<String> arrayList7 = arrayListS;
                    if (iIndexOf != -1) {
                        arrayListR.set(iIndexOf, arrayListR2.get(i8));
                    }
                    i8++;
                    arrayListS = arrayList7;
                }
                ArrayList<String> arrayListS2 = eVar2.f().S();
                Fragment fragmentF = eVar.f();
                if (z9) {
                    fragmentF.u();
                    eVar2.f().x();
                } else {
                    fragmentF.x();
                    eVar2.f().u();
                }
                int i9 = 0;
                for (int size = arrayListR.size(); i9 < size; size = size) {
                    aVar2.put(arrayListR.get(i9), arrayListS2.get(i9));
                    i9++;
                }
                m.a<String, View> aVar3 = new m.a<>();
                u(aVar3, eVar.f().N);
                aVar3.o(arrayListR);
                aVar2.o(aVar3.keySet());
                m.a<String, View> aVar4 = new m.a<>();
                u(aVar4, eVar2.f().N);
                aVar4.o(arrayListS2);
                aVar4.o(aVar2.values());
                t.x(aVar2, aVar4);
                v(aVar3, aVar2.keySet());
                v(aVar4, aVar2.values());
                if (aVar2.isEmpty()) {
                    arrayList5.clear();
                    arrayList6.clear();
                    aVar = aVar2;
                    arrayList3 = arrayList6;
                    eVar5 = eVar7;
                    arrayList4 = arrayList5;
                    rect = rect2;
                    view3 = view5;
                    vVar = vVar2;
                    view6 = view7;
                    obj3 = null;
                    eVar6 = eVar8;
                } else {
                    t.f(eVar2.f(), eVar.f(), z9, aVar3, true);
                    aVar = aVar2;
                    ArrayList<View> arrayList8 = arrayList6;
                    androidx.core.view.s.a(m(), new g(eVar2, eVar, z8, aVar4));
                    Iterator<View> it = aVar3.values().iterator();
                    while (it.hasNext()) {
                        t(arrayList5, it.next());
                    }
                    if (arrayListR.isEmpty()) {
                        view6 = view7;
                    } else {
                        View view8 = (View) aVar3.get(arrayListR.get(0));
                        vVar2.v(objB, view8);
                        view6 = view8;
                    }
                    Iterator<View> it2 = aVar4.values().iterator();
                    while (it2.hasNext()) {
                        t(arrayList8, it2.next());
                    }
                    arrayList3 = arrayList8;
                    if (!arrayListS2.isEmpty() && (view4 = (View) aVar4.get(arrayListS2.get(0))) != null) {
                        androidx.core.view.s.a(m(), new h(vVar2, view4, rect2));
                        z10 = true;
                    }
                    vVar2.z(objB, view5, arrayList5);
                    arrayList4 = arrayList5;
                    rect = rect2;
                    view3 = view5;
                    vVar = vVar2;
                    vVar2.t(objB, null, null, null, null, objB, arrayList3);
                    Boolean bool = Boolean.TRUE;
                    eVar5 = eVar;
                    map.put(eVar5, bool);
                    eVar6 = eVar2;
                    map.put(eVar6, bool);
                    obj3 = objB;
                }
            }
            eVar7 = eVar5;
            arrayList5 = arrayList4;
            rect2 = rect;
            view5 = view3;
            eVar8 = eVar6;
            aVar2 = aVar;
            z9 = z8;
            arrayList6 = arrayList3;
            vVar2 = vVar;
        }
        View view9 = view6;
        m.a aVar5 = aVar2;
        ArrayList<View> arrayList9 = arrayList6;
        y.e eVar9 = eVar7;
        ArrayList<View> arrayList10 = arrayList5;
        Rect rect3 = rect2;
        View view10 = view5;
        v vVar3 = vVar2;
        y.e eVar10 = eVar8;
        ArrayList arrayList11 = new ArrayList();
        Object obj4 = null;
        Object objN2 = null;
        for (m mVar4 : list) {
            if (mVar4.d()) {
                map.put(mVar4.b(), Boolean.FALSE);
                mVar4.a();
            } else {
                Object objG = vVar3.g(mVar4.h());
                y.e eVarB = mVar4.b();
                boolean z11 = obj3 != null && (eVarB == eVar9 || eVarB == eVar10);
                if (objG == null) {
                    if (!z11) {
                        map.put(eVarB, Boolean.FALSE);
                        mVar4.a();
                    }
                    arrayList2 = arrayList9;
                    arrayList = arrayList10;
                    view = view10;
                    objN = obj4;
                    eVar3 = eVar10;
                    view2 = view9;
                } else {
                    ArrayList<View> arrayList12 = new ArrayList<>();
                    Object obj5 = obj4;
                    t(arrayList12, eVarB.f().N);
                    if (z11) {
                        if (eVarB == eVar9) {
                            arrayList12.removeAll(arrayList10);
                        } else {
                            arrayList12.removeAll(arrayList9);
                        }
                    }
                    if (arrayList12.isEmpty()) {
                        vVar3.a(objG, view10);
                        arrayList2 = arrayList9;
                        arrayList = arrayList10;
                        view = view10;
                        eVar4 = eVarB;
                        obj2 = objN2;
                        eVar3 = eVar10;
                        obj = obj5;
                    } else {
                        vVar3.b(objG, arrayList12);
                        view = view10;
                        obj = obj5;
                        arrayList = arrayList10;
                        obj2 = objN2;
                        arrayList2 = arrayList9;
                        eVar3 = eVar10;
                        vVar3.t(objG, objG, arrayList12, null, null, null, null);
                        if (eVarB.e() == y.e.c.GONE) {
                            eVar4 = eVarB;
                            list2.remove(eVar4);
                            vVar3.r(objG, eVar4.f().N, arrayList12);
                            androidx.core.view.s.a(m(), new i(arrayList12));
                        } else {
                            eVar4 = eVarB;
                        }
                    }
                    if (eVar4.e() == y.e.c.VISIBLE) {
                        arrayList11.addAll(arrayList12);
                        if (z10) {
                            vVar3.u(objG, rect3);
                        }
                        view2 = view9;
                    } else {
                        view2 = view9;
                        vVar3.v(objG, view2);
                    }
                    map.put(eVar4, Boolean.TRUE);
                    if (mVar4.j()) {
                        objN2 = vVar3.n(obj2, objG, null);
                        objN = obj;
                    } else {
                        objN = vVar3.n(obj, objG, null);
                        objN2 = obj2;
                    }
                }
                obj4 = objN;
                eVar10 = eVar3;
                view9 = view2;
                view10 = view;
                arrayList10 = arrayList;
                arrayList9 = arrayList2;
            }
        }
        ArrayList<View> arrayList13 = arrayList9;
        ArrayList<View> arrayList14 = arrayList10;
        y.e eVar11 = eVar10;
        Object objM = vVar3.m(objN2, obj4, obj3);
        for (m mVar5 : list) {
            if (!mVar5.d()) {
                Object objH = mVar5.h();
                y.e eVarB2 = mVar5.b();
                boolean z12 = obj3 != null && (eVarB2 == eVar9 || eVarB2 == eVar11);
                if (objH != null || z12) {
                    if (androidx.core.view.v.E(m())) {
                        vVar3.w(mVar5.b().f(), objM, mVar5.c(), new j(mVar5));
                    } else {
                        if (FragmentManager.F0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Container " + m() + " has not been laid out. Completing operation " + eVarB2);
                        }
                        mVar5.a();
                    }
                }
            }
        }
        if (!androidx.core.view.v.E(m())) {
            return map;
        }
        t.A(arrayList11, 4);
        ArrayList<String> arrayListO = vVar3.o(arrayList13);
        vVar3.c(m(), objM);
        vVar3.y(m(), arrayList14, arrayList13, arrayListO, aVar5);
        t.A(arrayList11, 0);
        vVar3.A(obj3, arrayList14, arrayList13);
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0085  */
    @Override // androidx.fragment.app.y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void f(java.util.List<androidx.fragment.app.y.e> r11, boolean r12) {
        /*
            r10 = this;
            java.util.Iterator r0 = r11.iterator()
            r1 = 0
            r6 = r1
            r7 = r6
        L7:
            boolean r1 = r0.hasNext()
            r2 = 1
            if (r1 == 0) goto L44
            java.lang.Object r1 = r0.next()
            androidx.fragment.app.y$e r1 = (androidx.fragment.app.y.e) r1
            androidx.fragment.app.Fragment r3 = r1.f()
            android.view.View r3 = r3.N
            androidx.fragment.app.y$e$c r3 = androidx.fragment.app.y.e.c.from(r3)
            int[] r4 = androidx.fragment.app.b.a.f2089a
            androidx.fragment.app.y$e$c r5 = r1.e()
            int r5 = r5.ordinal()
            r4 = r4[r5]
            if (r4 == r2) goto L3c
            r2 = 2
            if (r4 == r2) goto L3c
            r2 = 3
            if (r4 == r2) goto L3c
            r2 = 4
            if (r4 == r2) goto L36
            goto L7
        L36:
            androidx.fragment.app.y$e$c r2 = androidx.fragment.app.y.e.c.VISIBLE
            if (r3 == r2) goto L7
            r7 = r1
            goto L7
        L3c:
            androidx.fragment.app.y$e$c r2 = androidx.fragment.app.y.e.c.VISIBLE
            if (r3 != r2) goto L7
            if (r6 != 0) goto L7
            r6 = r1
            goto L7
        L44:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r11)
            java.util.Iterator r11 = r11.iterator()
        L57:
            boolean r4 = r11.hasNext()
            if (r4 == 0) goto L95
            java.lang.Object r4 = r11.next()
            androidx.fragment.app.y$e r4 = (androidx.fragment.app.y.e) r4
            t.b r5 = new t.b
            r5.<init>()
            r4.j(r5)
            androidx.fragment.app.b$k r8 = new androidx.fragment.app.b$k
            r8.<init>(r4, r5, r12)
            r0.add(r8)
            t.b r5 = new t.b
            r5.<init>()
            r4.j(r5)
            androidx.fragment.app.b$m r8 = new androidx.fragment.app.b$m
            r9 = 0
            if (r12 == 0) goto L83
            if (r4 != r6) goto L86
            goto L85
        L83:
            if (r4 != r7) goto L86
        L85:
            r9 = 1
        L86:
            r8.<init>(r4, r5, r12, r9)
            r3.add(r8)
            androidx.fragment.app.b$b r5 = new androidx.fragment.app.b$b
            r5.<init>(r1, r4)
            r4.a(r5)
            goto L57
        L95:
            r2 = r10
            r4 = r1
            r5 = r12
            java.util.Map r11 = r2.x(r3, r4, r5, r6, r7)
            java.lang.Boolean r12 = java.lang.Boolean.TRUE
            boolean r12 = r11.containsValue(r12)
            r10.w(r0, r1, r12, r11)
            java.util.Iterator r11 = r1.iterator()
        La9:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto Lb9
            java.lang.Object r12 = r11.next()
            androidx.fragment.app.y$e r12 = (androidx.fragment.app.y.e) r12
            r10.s(r12)
            goto La9
        Lb9:
            r1.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.b.f(java.util.List, boolean):void");
    }

    void s(y.e eVar) {
        eVar.e().applyState(eVar.f().N);
    }

    void t(ArrayList<View> arrayList, View view) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        if (!arrayList.contains(view) && androidx.core.view.v.y(view) != null) {
            arrayList.add(view);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = viewGroup.getChildAt(i8);
            if (childAt.getVisibility() == 0) {
                t(arrayList, childAt);
            }
        }
    }

    void u(Map<String, View> map, View view) {
        String strY = androidx.core.view.v.y(view);
        if (strY != null) {
            map.put(strY, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = viewGroup.getChildAt(i8);
                if (childAt.getVisibility() == 0) {
                    u(map, childAt);
                }
            }
        }
    }

    void v(m.a<String, View> aVar, Collection<String> collection) {
        Iterator<Map.Entry<String, View>> it = aVar.entrySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(androidx.core.view.v.y(it.next().getValue()))) {
                it.remove();
            }
        }
    }
}
