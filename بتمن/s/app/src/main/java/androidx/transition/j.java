package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class j implements Cloneable {
    private static final int[] M = {2, 1, 3, 4};
    private static final h0.b N = new a();
    private static ThreadLocal<m.a<Animator, d>> O = new ThreadLocal<>();
    private ArrayList<o> A;
    h0.c I;
    private e J;
    private m.a<String, String> K;

    /* renamed from: z, reason: collision with root package name */
    private ArrayList<o> f2741z;

    /* renamed from: g, reason: collision with root package name */
    private String f2722g = getClass().getName();

    /* renamed from: h, reason: collision with root package name */
    private long f2723h = -1;

    /* renamed from: i, reason: collision with root package name */
    long f2724i = -1;

    /* renamed from: j, reason: collision with root package name */
    private TimeInterpolator f2725j = null;

    /* renamed from: k, reason: collision with root package name */
    ArrayList<Integer> f2726k = new ArrayList<>();

    /* renamed from: l, reason: collision with root package name */
    ArrayList<View> f2727l = new ArrayList<>();

    /* renamed from: m, reason: collision with root package name */
    private ArrayList<String> f2728m = null;

    /* renamed from: n, reason: collision with root package name */
    private ArrayList<Class<?>> f2729n = null;

    /* renamed from: o, reason: collision with root package name */
    private ArrayList<Integer> f2730o = null;

    /* renamed from: p, reason: collision with root package name */
    private ArrayList<View> f2731p = null;

    /* renamed from: q, reason: collision with root package name */
    private ArrayList<Class<?>> f2732q = null;

    /* renamed from: r, reason: collision with root package name */
    private ArrayList<String> f2733r = null;

    /* renamed from: s, reason: collision with root package name */
    private ArrayList<Integer> f2734s = null;

    /* renamed from: t, reason: collision with root package name */
    private ArrayList<View> f2735t = null;

    /* renamed from: u, reason: collision with root package name */
    private ArrayList<Class<?>> f2736u = null;

    /* renamed from: v, reason: collision with root package name */
    private p f2737v = new p();

    /* renamed from: w, reason: collision with root package name */
    private p f2738w = new p();

    /* renamed from: x, reason: collision with root package name */
    m f2739x = null;

    /* renamed from: y, reason: collision with root package name */
    private int[] f2740y = M;
    boolean B = false;
    ArrayList<Animator> C = new ArrayList<>();
    private int D = 0;
    private boolean E = false;
    private boolean F = false;
    private ArrayList<f> G = null;
    private ArrayList<Animator> H = new ArrayList<>();
    private h0.b L = N;

    class a extends h0.b {
        a() {
        }

        @Override // h0.b
        public Path a(float f8, float f9, float f10, float f11) {
            Path path = new Path();
            path.moveTo(f8, f9);
            path.lineTo(f10, f11);
            return path;
        }
    }

    class b extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ m.a f2742a;

        b(m.a aVar) {
            this.f2742a = aVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f2742a.remove(animator);
            j.this.C.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            j.this.C.add(animator);
        }
    }

    class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            j.this.v();
            animator.removeListener(this);
        }
    }

    private static class d {

        /* renamed from: a, reason: collision with root package name */
        View f2745a;

        /* renamed from: b, reason: collision with root package name */
        String f2746b;

        /* renamed from: c, reason: collision with root package name */
        o f2747c;

        /* renamed from: d, reason: collision with root package name */
        j0 f2748d;

        /* renamed from: e, reason: collision with root package name */
        j f2749e;

        d(View view, String str, j jVar, j0 j0Var, o oVar) {
            this.f2745a = view;
            this.f2746b = str;
            this.f2747c = oVar;
            this.f2748d = j0Var;
            this.f2749e = jVar;
        }
    }

    public static abstract class e {
    }

    public interface f {
        void a(j jVar);

        void b(j jVar);

        void c(j jVar);

        void d(j jVar);

        void e(j jVar);
    }

    private static m.a<Animator, d> E() {
        m.a<Animator, d> aVar = O.get();
        if (aVar != null) {
            return aVar;
        }
        m.a<Animator, d> aVar2 = new m.a<>();
        O.set(aVar2);
        return aVar2;
    }

    private static boolean P(o oVar, o oVar2, String str) {
        Object obj = oVar.f2763a.get(str);
        Object obj2 = oVar2.f2763a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return true ^ obj.equals(obj2);
    }

    private void Q(m.a<View, o> aVar, m.a<View, o> aVar2, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i8 = 0; i8 < size; i8++) {
            View viewValueAt = sparseArray.valueAt(i8);
            if (viewValueAt != null && O(viewValueAt) && (view = sparseArray2.get(sparseArray.keyAt(i8))) != null && O(view)) {
                o oVar = aVar.get(viewValueAt);
                o oVar2 = aVar2.get(view);
                if (oVar != null && oVar2 != null) {
                    this.f2741z.add(oVar);
                    this.A.add(oVar2);
                    aVar.remove(viewValueAt);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void R(m.a<View, o> aVar, m.a<View, o> aVar2) {
        o oVarRemove;
        for (int size = aVar.size() - 1; size >= 0; size--) {
            View viewI = aVar.i(size);
            if (viewI != null && O(viewI) && (oVarRemove = aVar2.remove(viewI)) != null && O(oVarRemove.f2764b)) {
                this.f2741z.add(aVar.k(size));
                this.A.add(oVarRemove);
            }
        }
    }

    private void S(m.a<View, o> aVar, m.a<View, o> aVar2, m.d<View> dVar, m.d<View> dVar2) {
        View viewH;
        int iP = dVar.p();
        for (int i8 = 0; i8 < iP; i8++) {
            View viewQ = dVar.q(i8);
            if (viewQ != null && O(viewQ) && (viewH = dVar2.h(dVar.k(i8))) != null && O(viewH)) {
                o oVar = aVar.get(viewQ);
                o oVar2 = aVar2.get(viewH);
                if (oVar != null && oVar2 != null) {
                    this.f2741z.add(oVar);
                    this.A.add(oVar2);
                    aVar.remove(viewQ);
                    aVar2.remove(viewH);
                }
            }
        }
    }

    private void T(m.a<View, o> aVar, m.a<View, o> aVar2, m.a<String, View> aVar3, m.a<String, View> aVar4) {
        View view;
        int size = aVar3.size();
        for (int i8 = 0; i8 < size; i8++) {
            View viewM = aVar3.m(i8);
            if (viewM != null && O(viewM) && (view = aVar4.get(aVar3.i(i8))) != null && O(view)) {
                o oVar = aVar.get(viewM);
                o oVar2 = aVar2.get(view);
                if (oVar != null && oVar2 != null) {
                    this.f2741z.add(oVar);
                    this.A.add(oVar2);
                    aVar.remove(viewM);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void V(p pVar, p pVar2) {
        m.a<View, o> aVar = new m.a<>(pVar.f2766a);
        m.a<View, o> aVar2 = new m.a<>(pVar2.f2766a);
        int i8 = 0;
        while (true) {
            int[] iArr = this.f2740y;
            if (i8 >= iArr.length) {
                f(aVar, aVar2);
                return;
            }
            int i9 = iArr[i8];
            if (i9 == 1) {
                R(aVar, aVar2);
            } else if (i9 == 2) {
                T(aVar, aVar2, pVar.f2769d, pVar2.f2769d);
            } else if (i9 == 3) {
                Q(aVar, aVar2, pVar.f2767b, pVar2.f2767b);
            } else if (i9 == 4) {
                S(aVar, aVar2, pVar.f2768c, pVar2.f2768c);
            }
            i8++;
        }
    }

    private void b0(Animator animator, m.a<Animator, d> aVar) {
        if (animator != null) {
            animator.addListener(new b(aVar));
            h(animator);
        }
    }

    private void f(m.a<View, o> aVar, m.a<View, o> aVar2) {
        for (int i8 = 0; i8 < aVar.size(); i8++) {
            o oVarM = aVar.m(i8);
            if (O(oVarM.f2764b)) {
                this.f2741z.add(oVarM);
                this.A.add(null);
            }
        }
        for (int i9 = 0; i9 < aVar2.size(); i9++) {
            o oVarM2 = aVar2.m(i9);
            if (O(oVarM2.f2764b)) {
                this.A.add(oVarM2);
                this.f2741z.add(null);
            }
        }
    }

    private static void g(p pVar, View view, o oVar) {
        pVar.f2766a.put(view, oVar);
        int id = view.getId();
        if (id >= 0) {
            if (pVar.f2767b.indexOfKey(id) >= 0) {
                pVar.f2767b.put(id, null);
            } else {
                pVar.f2767b.put(id, view);
            }
        }
        String strY = androidx.core.view.v.y(view);
        if (strY != null) {
            if (pVar.f2769d.containsKey(strY)) {
                pVar.f2769d.put(strY, null);
            } else {
                pVar.f2769d.put(strY, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (pVar.f2768c.j(itemIdAtPosition) < 0) {
                    androidx.core.view.v.Z(view, true);
                    pVar.f2768c.m(itemIdAtPosition, view);
                    return;
                }
                View viewH = pVar.f2768c.h(itemIdAtPosition);
                if (viewH != null) {
                    androidx.core.view.v.Z(viewH, false);
                    pVar.f2768c.m(itemIdAtPosition, null);
                }
            }
        }
    }

    private void j(View view, boolean z8) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        ArrayList<Integer> arrayList = this.f2730o;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
            ArrayList<View> arrayList2 = this.f2731p;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList<Class<?>> arrayList3 = this.f2732q;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i8 = 0; i8 < size; i8++) {
                        if (this.f2732q.get(i8).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    o oVar = new o(view);
                    if (z8) {
                        m(oVar);
                    } else {
                        i(oVar);
                    }
                    oVar.f2765c.add(this);
                    k(oVar);
                    g(z8 ? this.f2737v : this.f2738w, view, oVar);
                }
                if (view instanceof ViewGroup) {
                    ArrayList<Integer> arrayList4 = this.f2734s;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                        ArrayList<View> arrayList5 = this.f2735t;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            ArrayList<Class<?>> arrayList6 = this.f2736u;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i9 = 0; i9 < size2; i9++) {
                                    if (this.f2736u.get(i9).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                                j(viewGroup.getChildAt(i10), z8);
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x002e, code lost:
    
        if (r3 < 0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0030, code lost:
    
        if (r8 == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0032, code lost:
    
        r7 = r6.A;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0035, code lost:
    
        r7 = r6.f2741z;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003e, code lost:
    
        return r7.get(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:?, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    androidx.transition.o A(android.view.View r7, boolean r8) {
        /*
            r6 = this;
            androidx.transition.m r0 = r6.f2739x
            if (r0 == 0) goto L9
            androidx.transition.o r7 = r0.A(r7, r8)
            return r7
        L9:
            if (r8 == 0) goto Le
            java.util.ArrayList<androidx.transition.o> r0 = r6.f2741z
            goto L10
        Le:
            java.util.ArrayList<androidx.transition.o> r0 = r6.A
        L10:
            r1 = 0
            if (r0 != 0) goto L14
            return r1
        L14:
            int r2 = r0.size()
            r3 = -1
            r4 = 0
        L1a:
            if (r4 >= r2) goto L2e
            java.lang.Object r5 = r0.get(r4)
            androidx.transition.o r5 = (androidx.transition.o) r5
            if (r5 != 0) goto L25
            return r1
        L25:
            android.view.View r5 = r5.f2764b
            if (r5 != r7) goto L2b
            r3 = r4
            goto L2e
        L2b:
            int r4 = r4 + 1
            goto L1a
        L2e:
            if (r3 < 0) goto L3e
            if (r8 == 0) goto L35
            java.util.ArrayList<androidx.transition.o> r7 = r6.A
            goto L37
        L35:
            java.util.ArrayList<androidx.transition.o> r7 = r6.f2741z
        L37:
            java.lang.Object r7 = r7.get(r3)
            r1 = r7
            androidx.transition.o r1 = (androidx.transition.o) r1
        L3e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.j.A(android.view.View, boolean):androidx.transition.o");
    }

    public String B() {
        return this.f2722g;
    }

    public h0.b C() {
        return this.L;
    }

    public h0.c D() {
        return this.I;
    }

    public long F() {
        return this.f2723h;
    }

    public List<Integer> G() {
        return this.f2726k;
    }

    public List<String> H() {
        return this.f2728m;
    }

    public List<Class<?>> I() {
        return this.f2729n;
    }

    public List<View> J() {
        return this.f2727l;
    }

    public String[] K() {
        return null;
    }

    public o M(View view, boolean z8) {
        m mVar = this.f2739x;
        if (mVar != null) {
            return mVar.M(view, z8);
        }
        return (z8 ? this.f2737v : this.f2738w).f2766a.get(view);
    }

    public boolean N(o oVar, o oVar2) {
        if (oVar == null || oVar2 == null) {
            return false;
        }
        String[] strArrK = K();
        if (strArrK == null) {
            Iterator<String> it = oVar.f2763a.keySet().iterator();
            while (it.hasNext()) {
                if (P(oVar, oVar2, it.next())) {
                }
            }
            return false;
        }
        for (String str : strArrK) {
            if (!P(oVar, oVar2, str)) {
            }
        }
        return false;
        return true;
    }

    boolean O(View view) {
        ArrayList<Class<?>> arrayList;
        ArrayList<String> arrayList2;
        int id = view.getId();
        ArrayList<Integer> arrayList3 = this.f2730o;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.f2731p;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class<?>> arrayList5 = this.f2732q;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i8 = 0; i8 < size; i8++) {
                if (this.f2732q.get(i8).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.f2733r != null && androidx.core.view.v.y(view) != null && this.f2733r.contains(androidx.core.view.v.y(view))) {
            return false;
        }
        if ((this.f2726k.size() == 0 && this.f2727l.size() == 0 && (((arrayList = this.f2729n) == null || arrayList.isEmpty()) && ((arrayList2 = this.f2728m) == null || arrayList2.isEmpty()))) || this.f2726k.contains(Integer.valueOf(id)) || this.f2727l.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList6 = this.f2728m;
        if (arrayList6 != null && arrayList6.contains(androidx.core.view.v.y(view))) {
            return true;
        }
        if (this.f2729n != null) {
            for (int i9 = 0; i9 < this.f2729n.size(); i9++) {
                if (this.f2729n.get(i9).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void W(View view) {
        if (this.F) {
            return;
        }
        for (int size = this.C.size() - 1; size >= 0; size--) {
            androidx.transition.a.b(this.C.get(size));
        }
        ArrayList<f> arrayList = this.G;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.G.clone();
            int size2 = arrayList2.size();
            for (int i8 = 0; i8 < size2; i8++) {
                ((f) arrayList2.get(i8)).b(this);
            }
        }
        this.E = true;
    }

    void X(ViewGroup viewGroup) {
        d dVar;
        this.f2741z = new ArrayList<>();
        this.A = new ArrayList<>();
        V(this.f2737v, this.f2738w);
        m.a<Animator, d> aVarE = E();
        int size = aVarE.size();
        j0 j0VarD = z.d(viewGroup);
        for (int i8 = size - 1; i8 >= 0; i8--) {
            Animator animatorI = aVarE.i(i8);
            if (animatorI != null && (dVar = aVarE.get(animatorI)) != null && dVar.f2745a != null && j0VarD.equals(dVar.f2748d)) {
                o oVar = dVar.f2747c;
                View view = dVar.f2745a;
                o oVarM = M(view, true);
                o oVarA = A(view, true);
                if (oVarM == null && oVarA == null) {
                    oVarA = this.f2738w.f2766a.get(view);
                }
                if (!(oVarM == null && oVarA == null) && dVar.f2749e.N(oVar, oVarA)) {
                    if (animatorI.isRunning() || animatorI.isStarted()) {
                        animatorI.cancel();
                    } else {
                        aVarE.remove(animatorI);
                    }
                }
            }
        }
        u(viewGroup, this.f2737v, this.f2738w, this.f2741z, this.A);
        c0();
    }

    public j Y(f fVar) {
        ArrayList<f> arrayList = this.G;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(fVar);
        if (this.G.size() == 0) {
            this.G = null;
        }
        return this;
    }

    public j Z(View view) {
        this.f2727l.remove(view);
        return this;
    }

    public void a0(View view) {
        if (this.E) {
            if (!this.F) {
                for (int size = this.C.size() - 1; size >= 0; size--) {
                    androidx.transition.a.c(this.C.get(size));
                }
                ArrayList<f> arrayList = this.G;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.G.clone();
                    int size2 = arrayList2.size();
                    for (int i8 = 0; i8 < size2; i8++) {
                        ((f) arrayList2.get(i8)).e(this);
                    }
                }
            }
            this.E = false;
        }
    }

    public j c(f fVar) {
        if (this.G == null) {
            this.G = new ArrayList<>();
        }
        this.G.add(fVar);
        return this;
    }

    protected void c0() {
        j0();
        m.a<Animator, d> aVarE = E();
        Iterator<Animator> it = this.H.iterator();
        while (it.hasNext()) {
            Animator next = it.next();
            if (aVarE.containsKey(next)) {
                j0();
                b0(next, aVarE);
            }
        }
        this.H.clear();
        v();
    }

    protected void cancel() {
        for (int size = this.C.size() - 1; size >= 0; size--) {
            this.C.get(size).cancel();
        }
        ArrayList<f> arrayList = this.G;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) this.G.clone();
        int size2 = arrayList2.size();
        for (int i8 = 0; i8 < size2; i8++) {
            ((f) arrayList2.get(i8)).d(this);
        }
    }

    public j d(View view) {
        this.f2727l.add(view);
        return this;
    }

    public j d0(long j8) {
        this.f2724i = j8;
        return this;
    }

    public void e0(e eVar) {
        this.J = eVar;
    }

    public j f0(TimeInterpolator timeInterpolator) {
        this.f2725j = timeInterpolator;
        return this;
    }

    public void g0(h0.b bVar) {
        if (bVar == null) {
            bVar = N;
        }
        this.L = bVar;
    }

    protected void h(Animator animator) {
        if (animator == null) {
            v();
            return;
        }
        if (w() >= 0) {
            animator.setDuration(w());
        }
        if (F() >= 0) {
            animator.setStartDelay(F() + animator.getStartDelay());
        }
        if (z() != null) {
            animator.setInterpolator(z());
        }
        animator.addListener(new c());
        animator.start();
    }

    public void h0(h0.c cVar) {
    }

    public abstract void i(o oVar);

    public j i0(long j8) {
        this.f2723h = j8;
        return this;
    }

    protected void j0() {
        if (this.D == 0) {
            ArrayList<f> arrayList = this.G;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.G.clone();
                int size = arrayList2.size();
                for (int i8 = 0; i8 < size; i8++) {
                    ((f) arrayList2.get(i8)).a(this);
                }
            }
            this.F = false;
        }
        this.D++;
    }

    void k(o oVar) {
    }

    String k0(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.f2724i != -1) {
            str2 = str2 + "dur(" + this.f2724i + ") ";
        }
        if (this.f2723h != -1) {
            str2 = str2 + "dly(" + this.f2723h + ") ";
        }
        if (this.f2725j != null) {
            str2 = str2 + "interp(" + this.f2725j + ") ";
        }
        if (this.f2726k.size() <= 0 && this.f2727l.size() <= 0) {
            return str2;
        }
        String str3 = str2 + "tgts(";
        if (this.f2726k.size() > 0) {
            for (int i8 = 0; i8 < this.f2726k.size(); i8++) {
                if (i8 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.f2726k.get(i8);
            }
        }
        if (this.f2727l.size() > 0) {
            for (int i9 = 0; i9 < this.f2727l.size(); i9++) {
                if (i9 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.f2727l.get(i9);
            }
        }
        return str3 + ")";
    }

    public abstract void m(o oVar);

    void n(ViewGroup viewGroup, boolean z8) {
        ArrayList<String> arrayList;
        ArrayList<Class<?>> arrayList2;
        m.a<String, String> aVar;
        p(z8);
        if ((this.f2726k.size() > 0 || this.f2727l.size() > 0) && (((arrayList = this.f2728m) == null || arrayList.isEmpty()) && ((arrayList2 = this.f2729n) == null || arrayList2.isEmpty()))) {
            for (int i8 = 0; i8 < this.f2726k.size(); i8++) {
                View viewFindViewById = viewGroup.findViewById(this.f2726k.get(i8).intValue());
                if (viewFindViewById != null) {
                    o oVar = new o(viewFindViewById);
                    if (z8) {
                        m(oVar);
                    } else {
                        i(oVar);
                    }
                    oVar.f2765c.add(this);
                    k(oVar);
                    g(z8 ? this.f2737v : this.f2738w, viewFindViewById, oVar);
                }
            }
            for (int i9 = 0; i9 < this.f2727l.size(); i9++) {
                View view = this.f2727l.get(i9);
                o oVar2 = new o(view);
                if (z8) {
                    m(oVar2);
                } else {
                    i(oVar2);
                }
                oVar2.f2765c.add(this);
                k(oVar2);
                g(z8 ? this.f2737v : this.f2738w, view, oVar2);
            }
        } else {
            j(viewGroup, z8);
        }
        if (z8 || (aVar = this.K) == null) {
            return;
        }
        int size = aVar.size();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            arrayList3.add(this.f2737v.f2769d.remove(this.K.i(i10)));
        }
        for (int i11 = 0; i11 < size; i11++) {
            View view2 = (View) arrayList3.get(i11);
            if (view2 != null) {
                this.f2737v.f2769d.put(this.K.m(i11), view2);
            }
        }
    }

    void p(boolean z8) {
        p pVar;
        if (z8) {
            this.f2737v.f2766a.clear();
            this.f2737v.f2767b.clear();
            pVar = this.f2737v;
        } else {
            this.f2738w.f2766a.clear();
            this.f2738w.f2767b.clear();
            pVar = this.f2738w;
        }
        pVar.f2768c.d();
    }

    @Override // 
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public j clone() {
        try {
            j jVar = (j) super.clone();
            jVar.H = new ArrayList<>();
            jVar.f2737v = new p();
            jVar.f2738w = new p();
            jVar.f2741z = null;
            jVar.A = null;
            return jVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public Animator s(ViewGroup viewGroup, o oVar, o oVar2) {
        return null;
    }

    public String toString() {
        return k0("");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void u(android.view.ViewGroup r20, androidx.transition.p r21, androidx.transition.p r22, java.util.ArrayList<androidx.transition.o> r23, java.util.ArrayList<androidx.transition.o> r24) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.j.u(android.view.ViewGroup, androidx.transition.p, androidx.transition.p, java.util.ArrayList, java.util.ArrayList):void");
    }

    protected void v() {
        int i8 = this.D - 1;
        this.D = i8;
        if (i8 == 0) {
            ArrayList<f> arrayList = this.G;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.G.clone();
                int size = arrayList2.size();
                for (int i9 = 0; i9 < size; i9++) {
                    ((f) arrayList2.get(i9)).c(this);
                }
            }
            for (int i10 = 0; i10 < this.f2737v.f2768c.p(); i10++) {
                View viewQ = this.f2737v.f2768c.q(i10);
                if (viewQ != null) {
                    androidx.core.view.v.Z(viewQ, false);
                }
            }
            for (int i11 = 0; i11 < this.f2738w.f2768c.p(); i11++) {
                View viewQ2 = this.f2738w.f2768c.q(i11);
                if (viewQ2 != null) {
                    androidx.core.view.v.Z(viewQ2, false);
                }
            }
            this.F = true;
        }
    }

    public long w() {
        return this.f2724i;
    }

    public e x() {
        return this.J;
    }

    public TimeInterpolator z() {
        return this.f2725j;
    }
}
