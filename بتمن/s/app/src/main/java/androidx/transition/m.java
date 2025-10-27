package androidx.transition;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.j;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class m extends j {
    int R;
    private ArrayList<j> P = new ArrayList<>();
    private boolean Q = true;
    boolean S = false;
    private int T = 0;

    class a extends k {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ j f2757a;

        a(j jVar) {
            this.f2757a = jVar;
        }

        @Override // androidx.transition.j.f
        public void c(j jVar) {
            this.f2757a.c0();
            jVar.Y(this);
        }
    }

    static class b extends k {

        /* renamed from: a, reason: collision with root package name */
        m f2759a;

        b(m mVar) {
            this.f2759a = mVar;
        }

        @Override // androidx.transition.k, androidx.transition.j.f
        public void a(j jVar) {
            m mVar = this.f2759a;
            if (mVar.S) {
                return;
            }
            mVar.j0();
            this.f2759a.S = true;
        }

        @Override // androidx.transition.j.f
        public void c(j jVar) {
            m mVar = this.f2759a;
            int i8 = mVar.R - 1;
            mVar.R = i8;
            if (i8 == 0) {
                mVar.S = false;
                mVar.v();
            }
            jVar.Y(this);
        }
    }

    private void o0(j jVar) {
        this.P.add(jVar);
        jVar.f2739x = this;
    }

    private void x0() {
        b bVar = new b(this);
        Iterator<j> it = this.P.iterator();
        while (it.hasNext()) {
            it.next().c(bVar);
        }
        this.R = this.P.size();
    }

    @Override // androidx.transition.j
    public void W(View view) {
        super.W(view);
        int size = this.P.size();
        for (int i8 = 0; i8 < size; i8++) {
            this.P.get(i8).W(view);
        }
    }

    @Override // androidx.transition.j
    public void a0(View view) {
        super.a0(view);
        int size = this.P.size();
        for (int i8 = 0; i8 < size; i8++) {
            this.P.get(i8).a0(view);
        }
    }

    @Override // androidx.transition.j
    protected void c0() {
        if (this.P.isEmpty()) {
            j0();
            v();
            return;
        }
        x0();
        if (this.Q) {
            Iterator<j> it = this.P.iterator();
            while (it.hasNext()) {
                it.next().c0();
            }
            return;
        }
        for (int i8 = 1; i8 < this.P.size(); i8++) {
            this.P.get(i8 - 1).c(new a(this.P.get(i8)));
        }
        j jVar = this.P.get(0);
        if (jVar != null) {
            jVar.c0();
        }
    }

    @Override // androidx.transition.j
    protected void cancel() {
        super.cancel();
        int size = this.P.size();
        for (int i8 = 0; i8 < size; i8++) {
            this.P.get(i8).cancel();
        }
    }

    @Override // androidx.transition.j
    public void e0(j.e eVar) {
        super.e0(eVar);
        this.T |= 8;
        int size = this.P.size();
        for (int i8 = 0; i8 < size; i8++) {
            this.P.get(i8).e0(eVar);
        }
    }

    @Override // androidx.transition.j
    public void g0(h0.b bVar) {
        super.g0(bVar);
        this.T |= 4;
        if (this.P != null) {
            for (int i8 = 0; i8 < this.P.size(); i8++) {
                this.P.get(i8).g0(bVar);
            }
        }
    }

    @Override // androidx.transition.j
    public void h0(h0.c cVar) {
        super.h0(cVar);
        this.T |= 2;
        int size = this.P.size();
        for (int i8 = 0; i8 < size; i8++) {
            this.P.get(i8).h0(cVar);
        }
    }

    @Override // androidx.transition.j
    public void i(o oVar) {
        if (O(oVar.f2764b)) {
            Iterator<j> it = this.P.iterator();
            while (it.hasNext()) {
                j next = it.next();
                if (next.O(oVar.f2764b)) {
                    next.i(oVar);
                    oVar.f2765c.add(next);
                }
            }
        }
    }

    @Override // androidx.transition.j
    void k(o oVar) {
        super.k(oVar);
        int size = this.P.size();
        for (int i8 = 0; i8 < size; i8++) {
            this.P.get(i8).k(oVar);
        }
    }

    @Override // androidx.transition.j
    String k0(String str) {
        String strK0 = super.k0(str);
        for (int i8 = 0; i8 < this.P.size(); i8++) {
            StringBuilder sb = new StringBuilder();
            sb.append(strK0);
            sb.append("\n");
            sb.append(this.P.get(i8).k0(str + "  "));
            strK0 = sb.toString();
        }
        return strK0;
    }

    @Override // androidx.transition.j
    /* renamed from: l0, reason: merged with bridge method [inline-methods] */
    public m c(j.f fVar) {
        return (m) super.c(fVar);
    }

    @Override // androidx.transition.j
    public void m(o oVar) {
        if (O(oVar.f2764b)) {
            Iterator<j> it = this.P.iterator();
            while (it.hasNext()) {
                j next = it.next();
                if (next.O(oVar.f2764b)) {
                    next.m(oVar);
                    oVar.f2765c.add(next);
                }
            }
        }
    }

    @Override // androidx.transition.j
    /* renamed from: m0, reason: merged with bridge method [inline-methods] */
    public m d(View view) {
        for (int i8 = 0; i8 < this.P.size(); i8++) {
            this.P.get(i8).d(view);
        }
        return (m) super.d(view);
    }

    public m n0(j jVar) {
        o0(jVar);
        long j8 = this.f2724i;
        if (j8 >= 0) {
            jVar.d0(j8);
        }
        if ((this.T & 1) != 0) {
            jVar.f0(z());
        }
        if ((this.T & 2) != 0) {
            jVar.h0(D());
        }
        if ((this.T & 4) != 0) {
            jVar.g0(C());
        }
        if ((this.T & 8) != 0) {
            jVar.e0(x());
        }
        return this;
    }

    public j p0(int i8) {
        if (i8 < 0 || i8 >= this.P.size()) {
            return null;
        }
        return this.P.get(i8);
    }

    @Override // androidx.transition.j
    /* renamed from: q */
    public j clone() {
        m mVar = (m) super.clone();
        mVar.P = new ArrayList<>();
        int size = this.P.size();
        for (int i8 = 0; i8 < size; i8++) {
            mVar.o0(this.P.get(i8).clone());
        }
        return mVar;
    }

    public int q0() {
        return this.P.size();
    }

    @Override // androidx.transition.j
    /* renamed from: r0, reason: merged with bridge method [inline-methods] */
    public m Y(j.f fVar) {
        return (m) super.Y(fVar);
    }

    @Override // androidx.transition.j
    /* renamed from: s0, reason: merged with bridge method [inline-methods] */
    public m Z(View view) {
        for (int i8 = 0; i8 < this.P.size(); i8++) {
            this.P.get(i8).Z(view);
        }
        return (m) super.Z(view);
    }

    @Override // androidx.transition.j
    /* renamed from: t0, reason: merged with bridge method [inline-methods] */
    public m d0(long j8) {
        ArrayList<j> arrayList;
        super.d0(j8);
        if (this.f2724i >= 0 && (arrayList = this.P) != null) {
            int size = arrayList.size();
            for (int i8 = 0; i8 < size; i8++) {
                this.P.get(i8).d0(j8);
            }
        }
        return this;
    }

    @Override // androidx.transition.j
    protected void u(ViewGroup viewGroup, p pVar, p pVar2, ArrayList<o> arrayList, ArrayList<o> arrayList2) {
        long jF = F();
        int size = this.P.size();
        for (int i8 = 0; i8 < size; i8++) {
            j jVar = this.P.get(i8);
            if (jF > 0 && (this.Q || i8 == 0)) {
                long jF2 = jVar.F();
                if (jF2 > 0) {
                    jVar.i0(jF2 + jF);
                } else {
                    jVar.i0(jF);
                }
            }
            jVar.u(viewGroup, pVar, pVar2, arrayList, arrayList2);
        }
    }

    @Override // androidx.transition.j
    /* renamed from: u0, reason: merged with bridge method [inline-methods] */
    public m f0(TimeInterpolator timeInterpolator) {
        this.T |= 1;
        ArrayList<j> arrayList = this.P;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i8 = 0; i8 < size; i8++) {
                this.P.get(i8).f0(timeInterpolator);
            }
        }
        return (m) super.f0(timeInterpolator);
    }

    public m v0(int i8) {
        if (i8 == 0) {
            this.Q = true;
        } else {
            if (i8 != 1) {
                throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i8);
            }
            this.Q = false;
        }
        return this;
    }

    @Override // androidx.transition.j
    /* renamed from: w0, reason: merged with bridge method [inline-methods] */
    public m i0(long j8) {
        return (m) super.i0(j8);
    }
}
