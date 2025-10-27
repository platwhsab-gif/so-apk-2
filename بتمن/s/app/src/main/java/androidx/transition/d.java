package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.transition.j;
import java.util.ArrayList;
import java.util.List;
import t.b;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes.dex */
public class d extends androidx.fragment.app.v {

    class a extends j.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Rect f2672a;

        a(Rect rect) {
            this.f2672a = rect;
        }
    }

    class b implements j.f {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f2674a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f2675b;

        b(View view, ArrayList arrayList) {
            this.f2674a = view;
            this.f2675b = arrayList;
        }

        @Override // androidx.transition.j.f
        public void a(j jVar) {
            jVar.Y(this);
            jVar.c(this);
        }

        @Override // androidx.transition.j.f
        public void b(j jVar) {
        }

        @Override // androidx.transition.j.f
        public void c(j jVar) {
            jVar.Y(this);
            this.f2674a.setVisibility(8);
            int size = this.f2675b.size();
            for (int i8 = 0; i8 < size; i8++) {
                ((View) this.f2675b.get(i8)).setVisibility(0);
            }
        }

        @Override // androidx.transition.j.f
        public void d(j jVar) {
        }

        @Override // androidx.transition.j.f
        public void e(j jVar) {
        }
    }

    class c extends k {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f2677a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f2678b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f2679c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ ArrayList f2680d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ Object f2681e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ ArrayList f2682f;

        c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f2677a = obj;
            this.f2678b = arrayList;
            this.f2679c = obj2;
            this.f2680d = arrayList2;
            this.f2681e = obj3;
            this.f2682f = arrayList3;
        }

        @Override // androidx.transition.k, androidx.transition.j.f
        public void a(j jVar) {
            Object obj = this.f2677a;
            if (obj != null) {
                d.this.q(obj, this.f2678b, null);
            }
            Object obj2 = this.f2679c;
            if (obj2 != null) {
                d.this.q(obj2, this.f2680d, null);
            }
            Object obj3 = this.f2681e;
            if (obj3 != null) {
                d.this.q(obj3, this.f2682f, null);
            }
        }

        @Override // androidx.transition.j.f
        public void c(j jVar) {
            jVar.Y(this);
        }
    }

    /* renamed from: androidx.transition.d$d, reason: collision with other inner class name */
    class C0043d implements b.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ j f2684a;

        C0043d(j jVar) {
            this.f2684a = jVar;
        }

        @Override // t.b.a
        public void a() {
            this.f2684a.cancel();
        }
    }

    class e implements j.f {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f2686a;

        e(Runnable runnable) {
            this.f2686a = runnable;
        }

        @Override // androidx.transition.j.f
        public void a(j jVar) {
        }

        @Override // androidx.transition.j.f
        public void b(j jVar) {
        }

        @Override // androidx.transition.j.f
        public void c(j jVar) {
            this.f2686a.run();
        }

        @Override // androidx.transition.j.f
        public void d(j jVar) {
        }

        @Override // androidx.transition.j.f
        public void e(j jVar) {
        }
    }

    class f extends j.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Rect f2688a;

        f(Rect rect) {
            this.f2688a = rect;
        }
    }

    private static boolean C(j jVar) {
        return (androidx.fragment.app.v.l(jVar.G()) && androidx.fragment.app.v.l(jVar.H()) && androidx.fragment.app.v.l(jVar.I())) ? false : true;
    }

    @Override // androidx.fragment.app.v
    public void A(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        m mVar = (m) obj;
        if (mVar != null) {
            mVar.J().clear();
            mVar.J().addAll(arrayList2);
            q(mVar, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.v
    public Object B(Object obj) {
        if (obj == null) {
            return null;
        }
        m mVar = new m();
        mVar.n0((j) obj);
        return mVar;
    }

    @Override // androidx.fragment.app.v
    public void a(Object obj, View view) {
        if (obj != null) {
            ((j) obj).d(view);
        }
    }

    @Override // androidx.fragment.app.v
    public void b(Object obj, ArrayList<View> arrayList) {
        j jVar = (j) obj;
        if (jVar == null) {
            return;
        }
        int i8 = 0;
        if (jVar instanceof m) {
            m mVar = (m) jVar;
            int iQ0 = mVar.q0();
            while (i8 < iQ0) {
                b(mVar.p0(i8), arrayList);
                i8++;
            }
            return;
        }
        if (C(jVar) || !androidx.fragment.app.v.l(jVar.J())) {
            return;
        }
        int size = arrayList.size();
        while (i8 < size) {
            jVar.d(arrayList.get(i8));
            i8++;
        }
    }

    @Override // androidx.fragment.app.v
    public void c(ViewGroup viewGroup, Object obj) {
        l.a(viewGroup, (j) obj);
    }

    @Override // androidx.fragment.app.v
    public boolean e(Object obj) {
        return obj instanceof j;
    }

    @Override // androidx.fragment.app.v
    public Object g(Object obj) {
        if (obj != null) {
            return ((j) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.v
    public Object m(Object obj, Object obj2, Object obj3) {
        j jVarV0 = (j) obj;
        j jVar = (j) obj2;
        j jVar2 = (j) obj3;
        if (jVarV0 != null && jVar != null) {
            jVarV0 = new m().n0(jVarV0).n0(jVar).v0(1);
        } else if (jVarV0 == null) {
            jVarV0 = jVar != null ? jVar : null;
        }
        if (jVar2 == null) {
            return jVarV0;
        }
        m mVar = new m();
        if (jVarV0 != null) {
            mVar.n0(jVarV0);
        }
        mVar.n0(jVar2);
        return mVar;
    }

    @Override // androidx.fragment.app.v
    public Object n(Object obj, Object obj2, Object obj3) {
        m mVar = new m();
        if (obj != null) {
            mVar.n0((j) obj);
        }
        if (obj2 != null) {
            mVar.n0((j) obj2);
        }
        if (obj3 != null) {
            mVar.n0((j) obj3);
        }
        return mVar;
    }

    @Override // androidx.fragment.app.v
    public void p(Object obj, View view) {
        if (obj != null) {
            ((j) obj).Z(view);
        }
    }

    @Override // androidx.fragment.app.v
    public void q(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        j jVar = (j) obj;
        int i8 = 0;
        if (jVar instanceof m) {
            m mVar = (m) jVar;
            int iQ0 = mVar.q0();
            while (i8 < iQ0) {
                q(mVar.p0(i8), arrayList, arrayList2);
                i8++;
            }
            return;
        }
        if (C(jVar)) {
            return;
        }
        List<View> listJ = jVar.J();
        if (listJ.size() == arrayList.size() && listJ.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i8 < size) {
                jVar.d(arrayList2.get(i8));
                i8++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                jVar.Z(arrayList.get(size2));
            }
        }
    }

    @Override // androidx.fragment.app.v
    public void r(Object obj, View view, ArrayList<View> arrayList) {
        ((j) obj).c(new b(view, arrayList));
    }

    @Override // androidx.fragment.app.v
    public void t(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((j) obj).c(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.v
    public void u(Object obj, Rect rect) {
        if (obj != null) {
            ((j) obj).e0(new f(rect));
        }
    }

    @Override // androidx.fragment.app.v
    public void v(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            k(view, rect);
            ((j) obj).e0(new a(rect));
        }
    }

    @Override // androidx.fragment.app.v
    public void w(Fragment fragment, Object obj, t.b bVar, Runnable runnable) {
        j jVar = (j) obj;
        bVar.c(new C0043d(jVar));
        jVar.c(new e(runnable));
    }

    @Override // androidx.fragment.app.v
    public void z(Object obj, View view, ArrayList<View> arrayList) {
        m mVar = (m) obj;
        List<View> listJ = mVar.J();
        listJ.clear();
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            androidx.fragment.app.v.d(listJ, arrayList.get(i8));
        }
        listJ.add(view);
        arrayList.add(view);
        b(mVar, arrayList);
    }
}
