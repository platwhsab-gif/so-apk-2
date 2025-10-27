package androidx.transition;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    private static j f2750a = new h0.a();

    /* renamed from: b, reason: collision with root package name */
    private static ThreadLocal<WeakReference<m.a<ViewGroup, ArrayList<j>>>> f2751b = new ThreadLocal<>();

    /* renamed from: c, reason: collision with root package name */
    static ArrayList<ViewGroup> f2752c = new ArrayList<>();

    private static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* renamed from: g, reason: collision with root package name */
        j f2753g;

        /* renamed from: h, reason: collision with root package name */
        ViewGroup f2754h;

        /* renamed from: androidx.transition.l$a$a, reason: collision with other inner class name */
        class C0044a extends k {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ m.a f2755a;

            C0044a(m.a aVar) {
                this.f2755a = aVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.transition.j.f
            public void c(j jVar) {
                ((ArrayList) this.f2755a.get(a.this.f2754h)).remove(jVar);
                jVar.Y(this);
            }
        }

        a(j jVar, ViewGroup viewGroup) {
            this.f2753g = jVar;
            this.f2754h = viewGroup;
        }

        private void a() {
            this.f2754h.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f2754h.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            a();
            if (!l.f2752c.remove(this.f2754h)) {
                return true;
            }
            m.a<ViewGroup, ArrayList<j>> aVarB = l.b();
            ArrayList<j> arrayList = aVarB.get(this.f2754h);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                aVarB.put(this.f2754h, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f2753g);
            this.f2753g.c(new C0044a(aVarB));
            this.f2753g.n(this.f2754h, false);
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((j) it.next()).a0(this.f2754h);
                }
            }
            this.f2753g.X(this.f2754h);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            a();
            l.f2752c.remove(this.f2754h);
            ArrayList<j> arrayList = l.b().get(this.f2754h);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<j> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().a0(this.f2754h);
                }
            }
            this.f2753g.p(true);
        }
    }

    public static void a(ViewGroup viewGroup, j jVar) {
        if (f2752c.contains(viewGroup) || !androidx.core.view.v.E(viewGroup)) {
            return;
        }
        f2752c.add(viewGroup);
        if (jVar == null) {
            jVar = f2750a;
        }
        j jVarClone = jVar.clone();
        d(viewGroup, jVarClone);
        i.c(viewGroup, null);
        c(viewGroup, jVarClone);
    }

    static m.a<ViewGroup, ArrayList<j>> b() {
        m.a<ViewGroup, ArrayList<j>> aVar;
        WeakReference<m.a<ViewGroup, ArrayList<j>>> weakReference = f2751b.get();
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            return aVar;
        }
        m.a<ViewGroup, ArrayList<j>> aVar2 = new m.a<>();
        f2751b.set(new WeakReference<>(aVar2));
        return aVar2;
    }

    private static void c(ViewGroup viewGroup, j jVar) {
        if (jVar == null || viewGroup == null) {
            return;
        }
        a aVar = new a(jVar, viewGroup);
        viewGroup.addOnAttachStateChangeListener(aVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
    }

    private static void d(ViewGroup viewGroup, j jVar) {
        ArrayList<j> arrayList = b().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<j> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().W(viewGroup);
            }
        }
        if (jVar != null) {
            jVar.n(viewGroup, true);
        }
        i iVarB = i.b(viewGroup);
        if (iVarB != null) {
            iVarB.a();
        }
    }
}
