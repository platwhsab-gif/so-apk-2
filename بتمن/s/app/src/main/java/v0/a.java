package v0;

import android.util.Pair;
import v0.r3;

/* loaded from: classes.dex */
public abstract class a extends r3 {

    /* renamed from: i, reason: collision with root package name */
    private final int f17108i;

    /* renamed from: j, reason: collision with root package name */
    private final u1.r0 f17109j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f17110k;

    public a(boolean z8, u1.r0 r0Var) {
        this.f17110k = z8;
        this.f17109j = r0Var;
        this.f17108i = r0Var.a();
    }

    public static Object A(Object obj) {
        return ((Pair) obj).second;
    }

    public static Object B(Object obj) {
        return ((Pair) obj).first;
    }

    public static Object D(Object obj, Object obj2) {
        return Pair.create(obj, obj2);
    }

    private int G(int i8, boolean z8) {
        if (z8) {
            return this.f17109j.e(i8);
        }
        if (i8 < this.f17108i - 1) {
            return i8 + 1;
        }
        return -1;
    }

    private int H(int i8, boolean z8) {
        if (z8) {
            return this.f17109j.d(i8);
        }
        if (i8 > 0) {
            return i8 - 1;
        }
        return -1;
    }

    protected abstract Object C(int i8);

    protected abstract int E(int i8);

    protected abstract int F(int i8);

    protected abstract r3 I(int i8);

    @Override // v0.r3
    public int e(boolean z8) {
        if (this.f17108i == 0) {
            return -1;
        }
        if (this.f17110k) {
            z8 = false;
        }
        int iC = z8 ? this.f17109j.c() : 0;
        while (I(iC).u()) {
            iC = G(iC, z8);
            if (iC == -1) {
                return -1;
            }
        }
        return F(iC) + I(iC).e(z8);
    }

    @Override // v0.r3
    public final int f(Object obj) {
        int iF;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Object objB = B(obj);
        Object objA = A(obj);
        int iX = x(objB);
        if (iX == -1 || (iF = I(iX).f(objA)) == -1) {
            return -1;
        }
        return E(iX) + iF;
    }

    @Override // v0.r3
    public int g(boolean z8) {
        int i8 = this.f17108i;
        if (i8 == 0) {
            return -1;
        }
        if (this.f17110k) {
            z8 = false;
        }
        int iG = z8 ? this.f17109j.g() : i8 - 1;
        while (I(iG).u()) {
            iG = H(iG, z8);
            if (iG == -1) {
                return -1;
            }
        }
        return F(iG) + I(iG).g(z8);
    }

    @Override // v0.r3
    public int i(int i8, int i9, boolean z8) {
        if (this.f17110k) {
            if (i9 == 1) {
                i9 = 2;
            }
            z8 = false;
        }
        int iZ = z(i8);
        int iF = F(iZ);
        int i10 = I(iZ).i(i8 - iF, i9 != 2 ? i9 : 0, z8);
        if (i10 != -1) {
            return iF + i10;
        }
        int iG = G(iZ, z8);
        while (iG != -1 && I(iG).u()) {
            iG = G(iG, z8);
        }
        if (iG != -1) {
            return F(iG) + I(iG).e(z8);
        }
        if (i9 == 2) {
            return e(z8);
        }
        return -1;
    }

    @Override // v0.r3
    public final r3.b k(int i8, r3.b bVar, boolean z8) {
        int iY = y(i8);
        int iF = F(iY);
        I(iY).k(i8 - E(iY), bVar, z8);
        bVar.f17598i += iF;
        if (z8) {
            bVar.f17597h = D(C(iY), p2.a.e(bVar.f17597h));
        }
        return bVar;
    }

    @Override // v0.r3
    public final r3.b l(Object obj, r3.b bVar) {
        Object objB = B(obj);
        Object objA = A(obj);
        int iX = x(objB);
        int iF = F(iX);
        I(iX).l(objA, bVar);
        bVar.f17598i += iF;
        bVar.f17597h = obj;
        return bVar;
    }

    @Override // v0.r3
    public int p(int i8, int i9, boolean z8) {
        if (this.f17110k) {
            if (i9 == 1) {
                i9 = 2;
            }
            z8 = false;
        }
        int iZ = z(i8);
        int iF = F(iZ);
        int iP = I(iZ).p(i8 - iF, i9 != 2 ? i9 : 0, z8);
        if (iP != -1) {
            return iF + iP;
        }
        int iH = H(iZ, z8);
        while (iH != -1 && I(iH).u()) {
            iH = H(iH, z8);
        }
        if (iH != -1) {
            return F(iH) + I(iH).g(z8);
        }
        if (i9 == 2) {
            return g(z8);
        }
        return -1;
    }

    @Override // v0.r3
    public final Object q(int i8) {
        int iY = y(i8);
        return D(C(iY), I(iY).q(i8 - E(iY)));
    }

    @Override // v0.r3
    public final r3.d s(int i8, r3.d dVar, long j8) {
        int iZ = z(i8);
        int iF = F(iZ);
        int iE = E(iZ);
        I(iZ).s(i8 - iF, dVar, j8);
        Object objC = C(iZ);
        if (!r3.d.f17607x.equals(dVar.f17610g)) {
            objC = D(objC, dVar.f17610g);
        }
        dVar.f17610g = objC;
        dVar.f17624u += iE;
        dVar.f17625v += iE;
        return dVar;
    }

    protected abstract int x(Object obj);

    protected abstract int y(int i8);

    protected abstract int z(int i8);
}
