package o2;

import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class g implements l {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f15168a;

    /* renamed from: b, reason: collision with root package name */
    private final ArrayList<q0> f15169b = new ArrayList<>(1);

    /* renamed from: c, reason: collision with root package name */
    private int f15170c;

    /* renamed from: d, reason: collision with root package name */
    private p f15171d;

    protected g(boolean z8) {
        this.f15168a = z8;
    }

    @Override // o2.l
    public final void c(q0 q0Var) {
        p2.a.e(q0Var);
        if (this.f15169b.contains(q0Var)) {
            return;
        }
        this.f15169b.add(q0Var);
        this.f15170c++;
    }

    @Override // o2.l
    public /* synthetic */ Map i() {
        return k.a(this);
    }

    protected final void o(int i8) {
        p pVar = (p) p2.m0.j(this.f15171d);
        for (int i9 = 0; i9 < this.f15170c; i9++) {
            this.f15169b.get(i9).i(this, pVar, this.f15168a, i8);
        }
    }

    protected final void p() {
        p pVar = (p) p2.m0.j(this.f15171d);
        for (int i8 = 0; i8 < this.f15170c; i8++) {
            this.f15169b.get(i8).h(this, pVar, this.f15168a);
        }
        this.f15171d = null;
    }

    protected final void q(p pVar) {
        for (int i8 = 0; i8 < this.f15170c; i8++) {
            this.f15169b.get(i8).a(this, pVar, this.f15168a);
        }
    }

    protected final void r(p pVar) {
        this.f15171d = pVar;
        for (int i8 = 0; i8 < this.f15170c; i8++) {
            this.f15169b.get(i8).c(this, pVar, this.f15168a);
        }
    }
}
