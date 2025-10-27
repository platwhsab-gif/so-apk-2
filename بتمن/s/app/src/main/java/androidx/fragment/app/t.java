package androidx.fragment.app;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes.dex */
class t {

    /* renamed from: a, reason: collision with root package name */
    private static final int[] f2243a = {0, 3, 0, 1, 5, 4, 7, 6, 9, 8, 10};

    /* renamed from: b, reason: collision with root package name */
    static final v f2244b;

    /* renamed from: c, reason: collision with root package name */
    static final v f2245c;

    class a implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ g f2246g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ Fragment f2247h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ t.b f2248i;

        a(g gVar, Fragment fragment, t.b bVar) {
            this.f2246g = gVar;
            this.f2247h = fragment;
            this.f2248i = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2246g.a(this.f2247h, this.f2248i);
        }
    }

    class b implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ ArrayList f2249g;

        b(ArrayList arrayList) {
            this.f2249g = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            t.A(this.f2249g, 4);
        }
    }

    class c implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ g f2250g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ Fragment f2251h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ t.b f2252i;

        c(g gVar, Fragment fragment, t.b bVar) {
            this.f2250g = gVar;
            this.f2251h = fragment;
            this.f2252i = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2250g.a(this.f2251h, this.f2252i);
        }
    }

    class d implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ Object f2253g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ v f2254h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ View f2255i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ Fragment f2256j;

        /* renamed from: k, reason: collision with root package name */
        final /* synthetic */ ArrayList f2257k;

        /* renamed from: l, reason: collision with root package name */
        final /* synthetic */ ArrayList f2258l;

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ ArrayList f2259m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ Object f2260n;

        d(Object obj, v vVar, View view, Fragment fragment, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, Object obj2) {
            this.f2253g = obj;
            this.f2254h = vVar;
            this.f2255i = view;
            this.f2256j = fragment;
            this.f2257k = arrayList;
            this.f2258l = arrayList2;
            this.f2259m = arrayList3;
            this.f2260n = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj = this.f2253g;
            if (obj != null) {
                this.f2254h.p(obj, this.f2255i);
                this.f2258l.addAll(t.k(this.f2254h, this.f2253g, this.f2256j, this.f2257k, this.f2255i));
            }
            if (this.f2259m != null) {
                if (this.f2260n != null) {
                    ArrayList<View> arrayList = new ArrayList<>();
                    arrayList.add(this.f2255i);
                    this.f2254h.q(this.f2260n, this.f2259m, arrayList);
                }
                this.f2259m.clear();
                this.f2259m.add(this.f2255i);
            }
        }
    }

    class e implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ Fragment f2261g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ Fragment f2262h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f2263i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ m.a f2264j;

        /* renamed from: k, reason: collision with root package name */
        final /* synthetic */ View f2265k;

        /* renamed from: l, reason: collision with root package name */
        final /* synthetic */ v f2266l;

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ Rect f2267m;

        e(Fragment fragment, Fragment fragment2, boolean z8, m.a aVar, View view, v vVar, Rect rect) {
            this.f2261g = fragment;
            this.f2262h = fragment2;
            this.f2263i = z8;
            this.f2264j = aVar;
            this.f2265k = view;
            this.f2266l = vVar;
            this.f2267m = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            t.f(this.f2261g, this.f2262h, this.f2263i, this.f2264j, false);
            View view = this.f2265k;
            if (view != null) {
                this.f2266l.k(view, this.f2267m);
            }
        }
    }

    class f implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ v f2268g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ m.a f2269h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ Object f2270i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ h f2271j;

        /* renamed from: k, reason: collision with root package name */
        final /* synthetic */ ArrayList f2272k;

        /* renamed from: l, reason: collision with root package name */
        final /* synthetic */ View f2273l;

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ Fragment f2274m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ Fragment f2275n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ boolean f2276o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ ArrayList f2277p;

        /* renamed from: q, reason: collision with root package name */
        final /* synthetic */ Object f2278q;

        /* renamed from: r, reason: collision with root package name */
        final /* synthetic */ Rect f2279r;

        f(v vVar, m.a aVar, Object obj, h hVar, ArrayList arrayList, View view, Fragment fragment, Fragment fragment2, boolean z8, ArrayList arrayList2, Object obj2, Rect rect) {
            this.f2268g = vVar;
            this.f2269h = aVar;
            this.f2270i = obj;
            this.f2271j = hVar;
            this.f2272k = arrayList;
            this.f2273l = view;
            this.f2274m = fragment;
            this.f2275n = fragment2;
            this.f2276o = z8;
            this.f2277p = arrayList2;
            this.f2278q = obj2;
            this.f2279r = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            m.a<String, View> aVarH = t.h(this.f2268g, this.f2269h, this.f2270i, this.f2271j);
            if (aVarH != null) {
                this.f2272k.addAll(aVarH.values());
                this.f2272k.add(this.f2273l);
            }
            t.f(this.f2274m, this.f2275n, this.f2276o, aVarH, false);
            Object obj = this.f2270i;
            if (obj != null) {
                this.f2268g.A(obj, this.f2277p, this.f2272k);
                View viewS = t.s(aVarH, this.f2271j, this.f2278q, this.f2276o);
                if (viewS != null) {
                    this.f2268g.k(viewS, this.f2279r);
                }
            }
        }
    }

    interface g {
        void a(Fragment fragment, t.b bVar);

        void b(Fragment fragment, t.b bVar);
    }

    static class h {

        /* renamed from: a, reason: collision with root package name */
        public Fragment f2280a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f2281b;

        /* renamed from: c, reason: collision with root package name */
        public androidx.fragment.app.a f2282c;

        /* renamed from: d, reason: collision with root package name */
        public Fragment f2283d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f2284e;

        /* renamed from: f, reason: collision with root package name */
        public androidx.fragment.app.a f2285f;

        h() {
        }
    }

    static {
        f2244b = Build.VERSION.SDK_INT >= 21 ? new u() : null;
        f2245c = w();
    }

    static void A(ArrayList<View> arrayList, int i8) {
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            arrayList.get(size).setVisibility(i8);
        }
    }

    static void B(Context context, androidx.fragment.app.f fVar, ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i8, int i9, boolean z8, g gVar) {
        ViewGroup viewGroup;
        SparseArray sparseArray = new SparseArray();
        for (int i10 = i8; i10 < i9; i10++) {
            androidx.fragment.app.a aVar = arrayList.get(i10);
            if (arrayList2.get(i10).booleanValue()) {
                e(aVar, sparseArray, z8);
            } else {
                c(aVar, sparseArray, z8);
            }
        }
        if (sparseArray.size() != 0) {
            View view = new View(context);
            int size = sparseArray.size();
            for (int i11 = 0; i11 < size; i11++) {
                int iKeyAt = sparseArray.keyAt(i11);
                m.a<String, String> aVarD = d(iKeyAt, arrayList, arrayList2, i8, i9);
                h hVar = (h) sparseArray.valueAt(i11);
                if (fVar.e() && (viewGroup = (ViewGroup) fVar.d(iKeyAt)) != null) {
                    if (z8) {
                        o(viewGroup, hVar, view, aVarD, gVar);
                    } else {
                        n(viewGroup, hVar, view, aVarD, gVar);
                    }
                }
            }
        }
    }

    private static void a(ArrayList<View> arrayList, m.a<String, View> aVar, Collection<String> collection) {
        for (int size = aVar.size() - 1; size >= 0; size--) {
            View viewM = aVar.m(size);
            if (collection.contains(androidx.core.view.v.y(viewM))) {
                arrayList.add(viewM);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void b(androidx.fragment.app.a r8, androidx.fragment.app.s.a r9, android.util.SparseArray<androidx.fragment.app.t.h> r10, boolean r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.t.b(androidx.fragment.app.a, androidx.fragment.app.s$a, android.util.SparseArray, boolean, boolean):void");
    }

    public static void c(androidx.fragment.app.a aVar, SparseArray<h> sparseArray, boolean z8) {
        int size = aVar.f2218c.size();
        for (int i8 = 0; i8 < size; i8++) {
            b(aVar, aVar.f2218c.get(i8), sparseArray, false, z8);
        }
    }

    private static m.a<String, String> d(int i8, ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i9, int i10) {
        ArrayList<String> arrayList3;
        ArrayList<String> arrayList4;
        m.a<String, String> aVar = new m.a<>();
        for (int i11 = i10 - 1; i11 >= i9; i11--) {
            androidx.fragment.app.a aVar2 = arrayList.get(i11);
            if (aVar2.u(i8)) {
                boolean zBooleanValue = arrayList2.get(i11).booleanValue();
                ArrayList<String> arrayList5 = aVar2.f2231p;
                if (arrayList5 != null) {
                    int size = arrayList5.size();
                    if (zBooleanValue) {
                        arrayList3 = aVar2.f2231p;
                        arrayList4 = aVar2.f2232q;
                    } else {
                        ArrayList<String> arrayList6 = aVar2.f2231p;
                        arrayList3 = aVar2.f2232q;
                        arrayList4 = arrayList6;
                    }
                    for (int i12 = 0; i12 < size; i12++) {
                        String str = arrayList4.get(i12);
                        String str2 = arrayList3.get(i12);
                        String strRemove = aVar.remove(str2);
                        if (strRemove != null) {
                            aVar.put(str, strRemove);
                        } else {
                            aVar.put(str, str2);
                        }
                    }
                }
            }
        }
        return aVar;
    }

    public static void e(androidx.fragment.app.a aVar, SparseArray<h> sparseArray, boolean z8) {
        if (aVar.f2086t.o0().e()) {
            for (int size = aVar.f2218c.size() - 1; size >= 0; size--) {
                b(aVar, aVar.f2218c.get(size), sparseArray, true, z8);
            }
        }
    }

    static void f(Fragment fragment, Fragment fragment2, boolean z8, m.a<String, View> aVar, boolean z9) {
        if (z8) {
            fragment2.u();
        } else {
            fragment.u();
        }
    }

    private static boolean g(v vVar, List<Object> list) {
        int size = list.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (!vVar.e(list.get(i8))) {
                return false;
            }
        }
        return true;
    }

    static m.a<String, View> h(v vVar, m.a<String, String> aVar, Object obj, h hVar) {
        ArrayList<String> arrayList;
        Fragment fragment = hVar.f2280a;
        View viewX = fragment.X();
        if (aVar.isEmpty() || obj == null || viewX == null) {
            aVar.clear();
            return null;
        }
        m.a<String, View> aVar2 = new m.a<>();
        vVar.j(aVar2, viewX);
        androidx.fragment.app.a aVar3 = hVar.f2282c;
        if (hVar.f2281b) {
            fragment.x();
            arrayList = aVar3.f2231p;
        } else {
            fragment.u();
            arrayList = aVar3.f2232q;
        }
        if (arrayList != null) {
            aVar2.o(arrayList);
            aVar2.o(aVar.values());
        }
        x(aVar, aVar2);
        return aVar2;
    }

    private static m.a<String, View> i(v vVar, m.a<String, String> aVar, Object obj, h hVar) {
        ArrayList<String> arrayList;
        if (aVar.isEmpty() || obj == null) {
            aVar.clear();
            return null;
        }
        Fragment fragment = hVar.f2283d;
        m.a<String, View> aVar2 = new m.a<>();
        vVar.j(aVar2, fragment.y1());
        androidx.fragment.app.a aVar3 = hVar.f2285f;
        if (hVar.f2284e) {
            fragment.u();
            arrayList = aVar3.f2232q;
        } else {
            fragment.x();
            arrayList = aVar3.f2231p;
        }
        if (arrayList != null) {
            aVar2.o(arrayList);
        }
        aVar.o(aVar2.keySet());
        return aVar2;
    }

    private static v j(Fragment fragment, Fragment fragment2) {
        ArrayList arrayList = new ArrayList();
        if (fragment != null) {
            Object objW = fragment.w();
            if (objW != null) {
                arrayList.add(objW);
            }
            Object objO = fragment.O();
            if (objO != null) {
                arrayList.add(objO);
            }
            Object objQ = fragment.Q();
            if (objQ != null) {
                arrayList.add(objQ);
            }
        }
        if (fragment2 != null) {
            Object objT = fragment2.t();
            if (objT != null) {
                arrayList.add(objT);
            }
            Object objL = fragment2.L();
            if (objL != null) {
                arrayList.add(objL);
            }
            Object objP = fragment2.P();
            if (objP != null) {
                arrayList.add(objP);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        v vVar = f2244b;
        if (vVar != null && g(vVar, arrayList)) {
            return vVar;
        }
        v vVar2 = f2245c;
        if (vVar2 != null && g(vVar2, arrayList)) {
            return vVar2;
        }
        if (vVar == null && vVar2 == null) {
            return null;
        }
        throw new IllegalArgumentException("Invalid Transition types");
    }

    static ArrayList<View> k(v vVar, Object obj, Fragment fragment, ArrayList<View> arrayList, View view) {
        if (obj == null) {
            return null;
        }
        ArrayList<View> arrayList2 = new ArrayList<>();
        View viewX = fragment.X();
        if (viewX != null) {
            vVar.f(arrayList2, viewX);
        }
        if (arrayList != null) {
            arrayList2.removeAll(arrayList);
        }
        if (arrayList2.isEmpty()) {
            return arrayList2;
        }
        arrayList2.add(view);
        vVar.b(obj, arrayList2);
        return arrayList2;
    }

    private static Object l(v vVar, ViewGroup viewGroup, View view, m.a<String, String> aVar, h hVar, ArrayList<View> arrayList, ArrayList<View> arrayList2, Object obj, Object obj2) {
        Object objT;
        m.a<String, String> aVar2;
        Object obj3;
        Rect rect;
        Fragment fragment = hVar.f2280a;
        Fragment fragment2 = hVar.f2283d;
        if (fragment == null || fragment2 == null) {
            return null;
        }
        boolean z8 = hVar.f2281b;
        if (aVar.isEmpty()) {
            aVar2 = aVar;
            objT = null;
        } else {
            objT = t(vVar, fragment, fragment2, z8);
            aVar2 = aVar;
        }
        m.a<String, View> aVarI = i(vVar, aVar2, objT, hVar);
        if (aVar.isEmpty()) {
            obj3 = null;
        } else {
            arrayList.addAll(aVarI.values());
            obj3 = objT;
        }
        if (obj == null && obj2 == null && obj3 == null) {
            return null;
        }
        f(fragment, fragment2, z8, aVarI, true);
        if (obj3 != null) {
            rect = new Rect();
            vVar.z(obj3, view, arrayList);
            z(vVar, obj3, obj2, aVarI, hVar.f2284e, hVar.f2285f);
            if (obj != null) {
                vVar.u(obj, rect);
            }
        } else {
            rect = null;
        }
        androidx.core.view.s.a(viewGroup, new f(vVar, aVar, obj3, hVar, arrayList2, view, fragment, fragment2, z8, arrayList, obj, rect));
        return obj3;
    }

    private static Object m(v vVar, ViewGroup viewGroup, View view, m.a<String, String> aVar, h hVar, ArrayList<View> arrayList, ArrayList<View> arrayList2, Object obj, Object obj2) {
        Object obj3;
        View view2;
        Rect rect;
        Fragment fragment = hVar.f2280a;
        Fragment fragment2 = hVar.f2283d;
        if (fragment != null) {
            fragment.y1().setVisibility(0);
        }
        if (fragment == null || fragment2 == null) {
            return null;
        }
        boolean z8 = hVar.f2281b;
        Object objT = aVar.isEmpty() ? null : t(vVar, fragment, fragment2, z8);
        m.a<String, View> aVarI = i(vVar, aVar, objT, hVar);
        m.a<String, View> aVarH = h(vVar, aVar, objT, hVar);
        if (aVar.isEmpty()) {
            if (aVarI != null) {
                aVarI.clear();
            }
            if (aVarH != null) {
                aVarH.clear();
            }
            obj3 = null;
        } else {
            a(arrayList, aVarI, aVar.keySet());
            a(arrayList2, aVarH, aVar.values());
            obj3 = objT;
        }
        if (obj == null && obj2 == null && obj3 == null) {
            return null;
        }
        f(fragment, fragment2, z8, aVarI, true);
        if (obj3 != null) {
            arrayList2.add(view);
            vVar.z(obj3, view, arrayList);
            z(vVar, obj3, obj2, aVarI, hVar.f2284e, hVar.f2285f);
            Rect rect2 = new Rect();
            View viewS = s(aVarH, hVar, obj, z8);
            if (viewS != null) {
                vVar.u(obj, rect2);
            }
            rect = rect2;
            view2 = viewS;
        } else {
            view2 = null;
            rect = null;
        }
        androidx.core.view.s.a(viewGroup, new e(fragment, fragment2, z8, aVarH, view2, vVar, rect));
        return obj3;
    }

    private static void n(ViewGroup viewGroup, h hVar, View view, m.a<String, String> aVar, g gVar) {
        Object obj;
        Fragment fragment = hVar.f2280a;
        Fragment fragment2 = hVar.f2283d;
        v vVarJ = j(fragment2, fragment);
        if (vVarJ == null) {
            return;
        }
        boolean z8 = hVar.f2281b;
        boolean z9 = hVar.f2284e;
        Object objQ = q(vVarJ, fragment, z8);
        Object objR = r(vVarJ, fragment2, z9);
        ArrayList arrayList = new ArrayList();
        ArrayList<View> arrayList2 = new ArrayList<>();
        Object objL = l(vVarJ, viewGroup, view, aVar, hVar, arrayList, arrayList2, objQ, objR);
        if (objQ == null && objL == null) {
            obj = objR;
            if (obj == null) {
                return;
            }
        } else {
            obj = objR;
        }
        ArrayList<View> arrayListK = k(vVarJ, obj, fragment2, arrayList, view);
        if (arrayListK == null || arrayListK.isEmpty()) {
            obj = null;
        }
        Object obj2 = obj;
        vVarJ.a(objQ, view);
        Object objU = u(vVarJ, objQ, obj2, objL, fragment, hVar.f2281b);
        if (fragment2 != null && arrayListK != null && (arrayListK.size() > 0 || arrayList.size() > 0)) {
            t.b bVar = new t.b();
            gVar.b(fragment2, bVar);
            vVarJ.w(fragment2, objU, bVar, new c(gVar, fragment2, bVar));
        }
        if (objU != null) {
            ArrayList<View> arrayList3 = new ArrayList<>();
            vVarJ.t(objU, objQ, arrayList3, obj2, arrayListK, objL, arrayList2);
            y(vVarJ, viewGroup, fragment, view, arrayList2, objQ, arrayList3, obj2, arrayListK);
            vVarJ.x(viewGroup, arrayList2, aVar);
            vVarJ.c(viewGroup, objU);
            vVarJ.s(viewGroup, arrayList2, aVar);
        }
    }

    private static void o(ViewGroup viewGroup, h hVar, View view, m.a<String, String> aVar, g gVar) {
        Object obj;
        Fragment fragment = hVar.f2280a;
        Fragment fragment2 = hVar.f2283d;
        v vVarJ = j(fragment2, fragment);
        if (vVarJ == null) {
            return;
        }
        boolean z8 = hVar.f2281b;
        boolean z9 = hVar.f2284e;
        ArrayList<View> arrayList = new ArrayList<>();
        ArrayList<View> arrayList2 = new ArrayList<>();
        Object objQ = q(vVarJ, fragment, z8);
        Object objR = r(vVarJ, fragment2, z9);
        Object objM = m(vVarJ, viewGroup, view, aVar, hVar, arrayList2, arrayList, objQ, objR);
        if (objQ == null && objM == null) {
            obj = objR;
            if (obj == null) {
                return;
            }
        } else {
            obj = objR;
        }
        ArrayList<View> arrayListK = k(vVarJ, obj, fragment2, arrayList2, view);
        ArrayList<View> arrayListK2 = k(vVarJ, objQ, fragment, arrayList, view);
        A(arrayListK2, 4);
        Object objU = u(vVarJ, objQ, obj, objM, fragment, z8);
        if (fragment2 != null && arrayListK != null && (arrayListK.size() > 0 || arrayList2.size() > 0)) {
            t.b bVar = new t.b();
            gVar.b(fragment2, bVar);
            vVarJ.w(fragment2, objU, bVar, new a(gVar, fragment2, bVar));
        }
        if (objU != null) {
            v(vVarJ, obj, fragment2, arrayListK);
            ArrayList<String> arrayListO = vVarJ.o(arrayList);
            vVarJ.t(objU, objQ, arrayListK2, obj, arrayListK, objM, arrayList);
            vVarJ.c(viewGroup, objU);
            vVarJ.y(viewGroup, arrayList2, arrayList, arrayListO, aVar);
            A(arrayListK2, 0);
            vVarJ.A(objM, arrayList2, arrayList);
        }
    }

    private static h p(h hVar, SparseArray<h> sparseArray, int i8) {
        if (hVar != null) {
            return hVar;
        }
        h hVar2 = new h();
        sparseArray.put(i8, hVar2);
        return hVar2;
    }

    private static Object q(v vVar, Fragment fragment, boolean z8) {
        if (fragment == null) {
            return null;
        }
        return vVar.g(z8 ? fragment.L() : fragment.t());
    }

    private static Object r(v vVar, Fragment fragment, boolean z8) {
        if (fragment == null) {
            return null;
        }
        return vVar.g(z8 ? fragment.O() : fragment.w());
    }

    static View s(m.a<String, View> aVar, h hVar, Object obj, boolean z8) {
        ArrayList<String> arrayList;
        androidx.fragment.app.a aVar2 = hVar.f2282c;
        if (obj == null || aVar == null || (arrayList = aVar2.f2231p) == null || arrayList.isEmpty()) {
            return null;
        }
        return aVar.get((z8 ? aVar2.f2231p : aVar2.f2232q).get(0));
    }

    private static Object t(v vVar, Fragment fragment, Fragment fragment2, boolean z8) {
        if (fragment == null || fragment2 == null) {
            return null;
        }
        return vVar.B(vVar.g(z8 ? fragment2.Q() : fragment.P()));
    }

    private static Object u(v vVar, Object obj, Object obj2, Object obj3, Fragment fragment, boolean z8) {
        return (obj == null || obj2 == null || fragment == null) ? true : z8 ? fragment.l() : fragment.k() ? vVar.n(obj2, obj, obj3) : vVar.m(obj2, obj, obj3);
    }

    private static void v(v vVar, Object obj, Fragment fragment, ArrayList<View> arrayList) {
        if (fragment != null && obj != null && fragment.f1972r && fragment.F && fragment.T) {
            fragment.I1(true);
            vVar.r(obj, fragment.X(), arrayList);
            androidx.core.view.s.a(fragment.M, new b(arrayList));
        }
    }

    private static v w() {
        try {
            return (v) androidx.transition.d.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    static void x(m.a<String, String> aVar, m.a<String, View> aVar2) {
        for (int size = aVar.size() - 1; size >= 0; size--) {
            if (!aVar2.containsKey(aVar.m(size))) {
                aVar.k(size);
            }
        }
    }

    private static void y(v vVar, ViewGroup viewGroup, Fragment fragment, View view, ArrayList<View> arrayList, Object obj, ArrayList<View> arrayList2, Object obj2, ArrayList<View> arrayList3) {
        androidx.core.view.s.a(viewGroup, new d(obj, vVar, view, fragment, arrayList, arrayList2, arrayList3, obj2));
    }

    private static void z(v vVar, Object obj, Object obj2, m.a<String, View> aVar, boolean z8, androidx.fragment.app.a aVar2) {
        ArrayList<String> arrayList = aVar2.f2231p;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        View view = aVar.get((z8 ? aVar2.f2232q : aVar2.f2231p).get(0));
        vVar.v(obj, view);
        if (obj2 != null) {
            vVar.v(obj2, view);
        }
    }
}
