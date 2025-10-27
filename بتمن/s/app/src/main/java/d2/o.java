package d2;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.Collections;
import java.util.List;
import p2.m0;
import p2.r;
import p2.v;
import v0.e3;
import v0.r1;
import v0.s1;

/* loaded from: classes.dex */
public final class o extends v0.f implements Handler.Callback {
    private int A;
    private r1 B;
    private i C;
    private l D;
    private m E;
    private m F;
    private int G;
    private long H;

    /* renamed from: t, reason: collision with root package name */
    private final Handler f11182t;

    /* renamed from: u, reason: collision with root package name */
    private final n f11183u;

    /* renamed from: v, reason: collision with root package name */
    private final k f11184v;

    /* renamed from: w, reason: collision with root package name */
    private final s1 f11185w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f11186x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f11187y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f11188z;

    public o(n nVar, Looper looper) {
        this(nVar, looper, k.f11178a);
    }

    public o(n nVar, Looper looper, k kVar) {
        super(3);
        this.f11183u = (n) p2.a.e(nVar);
        this.f11182t = looper == null ? null : m0.v(looper, this);
        this.f11184v = kVar;
        this.f11185w = new s1();
        this.H = -9223372036854775807L;
    }

    private void S() {
        b0(Collections.emptyList());
    }

    private long T() {
        if (this.G == -1) {
            return Long.MAX_VALUE;
        }
        p2.a.e(this.E);
        if (this.G >= this.E.h()) {
            return Long.MAX_VALUE;
        }
        return this.E.c(this.G);
    }

    private void U(j jVar) {
        r.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.B, jVar);
        S();
        Z();
    }

    private void V() {
        this.f11188z = true;
        this.C = this.f11184v.b((r1) p2.a.e(this.B));
    }

    private void W(List<b> list) {
        this.f11183u.q(list);
        this.f11183u.m(new e(list));
    }

    private void X() {
        this.D = null;
        this.G = -1;
        m mVar = this.E;
        if (mVar != null) {
            mVar.u();
            this.E = null;
        }
        m mVar2 = this.F;
        if (mVar2 != null) {
            mVar2.u();
            this.F = null;
        }
    }

    private void Y() {
        X();
        ((i) p2.a.e(this.C)).a();
        this.C = null;
        this.A = 0;
    }

    private void Z() {
        Y();
        V();
    }

    private void b0(List<b> list) {
        Handler handler = this.f11182t;
        if (handler != null) {
            handler.obtainMessage(0, list).sendToTarget();
        } else {
            W(list);
        }
    }

    @Override // v0.d3
    public boolean F() {
        return true;
    }

    @Override // v0.f
    protected void I() {
        this.B = null;
        this.H = -9223372036854775807L;
        S();
        Y();
    }

    @Override // v0.f
    protected void K(long j8, boolean z8) {
        S();
        this.f11186x = false;
        this.f11187y = false;
        this.H = -9223372036854775807L;
        if (this.A != 0) {
            Z();
        } else {
            X();
            ((i) p2.a.e(this.C)).flush();
        }
    }

    @Override // v0.f
    protected void O(r1[] r1VarArr, long j8, long j9) {
        this.B = r1VarArr[0];
        if (this.C != null) {
            this.A = 1;
        } else {
            V();
        }
    }

    @Override // v0.f3
    public int a(r1 r1Var) {
        if (this.f11184v.a(r1Var)) {
            return e3.a(r1Var.K == 0 ? 4 : 2);
        }
        return e3.a(v.r(r1Var.f17538r) ? 1 : 0);
    }

    public void a0(long j8) {
        p2.a.f(x());
        this.H = j8;
    }

    @Override // v0.d3
    public boolean d() {
        return this.f11187y;
    }

    @Override // v0.d3, v0.f3
    public String e() {
        return "TextRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 0) {
            throw new IllegalStateException();
        }
        W((List) message.obj);
        return true;
    }

    @Override // v0.d3
    public void q(long j8, long j9) throws y0.f {
        boolean z8;
        if (x()) {
            long j10 = this.H;
            if (j10 != -9223372036854775807L && j8 >= j10) {
                X();
                this.f11187y = true;
            }
        }
        if (this.f11187y) {
            return;
        }
        if (this.F == null) {
            ((i) p2.a.e(this.C)).b(j8);
            try {
                this.F = ((i) p2.a.e(this.C)).c();
            } catch (j e8) {
                U(e8);
                return;
            }
        }
        if (getState() != 2) {
            return;
        }
        if (this.E != null) {
            long jT = T();
            z8 = false;
            while (jT <= j8) {
                this.G++;
                jT = T();
                z8 = true;
            }
        } else {
            z8 = false;
        }
        m mVar = this.F;
        if (mVar != null) {
            if (mVar.q()) {
                if (!z8 && T() == Long.MAX_VALUE) {
                    if (this.A == 2) {
                        Z();
                    } else {
                        X();
                        this.f11187y = true;
                    }
                }
            } else if (mVar.f18996h <= j8) {
                m mVar2 = this.E;
                if (mVar2 != null) {
                    mVar2.u();
                }
                this.G = mVar.a(j8);
                this.E = mVar;
                this.F = null;
                z8 = true;
            }
        }
        if (z8) {
            p2.a.e(this.E);
            b0(this.E.f(j8));
        }
        if (this.A == 2) {
            return;
        }
        while (!this.f11186x) {
            try {
                l lVarD = this.D;
                if (lVarD == null) {
                    lVarD = ((i) p2.a.e(this.C)).d();
                    if (lVarD == null) {
                        return;
                    } else {
                        this.D = lVarD;
                    }
                }
                if (this.A == 1) {
                    lVarD.t(4);
                    ((i) p2.a.e(this.C)).e(lVarD);
                    this.D = null;
                    this.A = 2;
                    return;
                }
                int iP = P(this.f11185w, lVarD, 0);
                if (iP == -4) {
                    if (lVarD.q()) {
                        this.f11186x = true;
                        this.f11188z = false;
                    } else {
                        r1 r1Var = this.f11185w.f17629b;
                        if (r1Var == null) {
                            return;
                        }
                        lVarD.f11179o = r1Var.f17542v;
                        lVarD.w();
                        this.f11188z &= !lVarD.s();
                    }
                    if (!this.f11188z) {
                        ((i) p2.a.e(this.C)).e(lVarD);
                        this.D = null;
                    }
                } else if (iP == -3) {
                    return;
                }
            } catch (j e9) {
                U(e9);
                return;
            }
        }
    }
}
