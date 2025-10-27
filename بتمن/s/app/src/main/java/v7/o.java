package v7;

/* loaded from: classes.dex */
final class o {

    /* renamed from: a, reason: collision with root package name */
    final byte[] f17980a;

    /* renamed from: b, reason: collision with root package name */
    int f17981b;

    /* renamed from: c, reason: collision with root package name */
    int f17982c;

    /* renamed from: d, reason: collision with root package name */
    boolean f17983d;

    /* renamed from: e, reason: collision with root package name */
    boolean f17984e;

    /* renamed from: f, reason: collision with root package name */
    o f17985f;

    /* renamed from: g, reason: collision with root package name */
    o f17986g;

    o() {
        this.f17980a = new byte[8192];
        this.f17984e = true;
        this.f17983d = false;
    }

    o(byte[] bArr, int i8, int i9, boolean z8, boolean z9) {
        this.f17980a = bArr;
        this.f17981b = i8;
        this.f17982c = i9;
        this.f17983d = z8;
        this.f17984e = z9;
    }

    public final void a() {
        o oVar = this.f17986g;
        if (oVar == this) {
            throw new IllegalStateException();
        }
        if (oVar.f17984e) {
            int i8 = this.f17982c - this.f17981b;
            if (i8 > (8192 - oVar.f17982c) + (oVar.f17983d ? 0 : oVar.f17981b)) {
                return;
            }
            f(oVar, i8);
            b();
            p.a(this);
        }
    }

    public final o b() {
        o oVar = this.f17985f;
        o oVar2 = oVar != this ? oVar : null;
        o oVar3 = this.f17986g;
        oVar3.f17985f = oVar;
        this.f17985f.f17986g = oVar3;
        this.f17985f = null;
        this.f17986g = null;
        return oVar2;
    }

    public final o c(o oVar) {
        oVar.f17986g = this;
        oVar.f17985f = this.f17985f;
        this.f17985f.f17986g = oVar;
        this.f17985f = oVar;
        return oVar;
    }

    final o d() {
        this.f17983d = true;
        return new o(this.f17980a, this.f17981b, this.f17982c, true, false);
    }

    public final o e(int i8) {
        o oVarB;
        if (i8 <= 0 || i8 > this.f17982c - this.f17981b) {
            throw new IllegalArgumentException();
        }
        if (i8 >= 1024) {
            oVarB = d();
        } else {
            oVarB = p.b();
            System.arraycopy(this.f17980a, this.f17981b, oVarB.f17980a, 0, i8);
        }
        oVarB.f17982c = oVarB.f17981b + i8;
        this.f17981b += i8;
        this.f17986g.c(oVarB);
        return oVarB;
    }

    public final void f(o oVar, int i8) {
        if (!oVar.f17984e) {
            throw new IllegalArgumentException();
        }
        int i9 = oVar.f17982c;
        if (i9 + i8 > 8192) {
            if (oVar.f17983d) {
                throw new IllegalArgumentException();
            }
            int i10 = oVar.f17981b;
            if ((i9 + i8) - i10 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = oVar.f17980a;
            System.arraycopy(bArr, i10, bArr, 0, i9 - i10);
            oVar.f17982c -= oVar.f17981b;
            oVar.f17981b = 0;
        }
        System.arraycopy(this.f17980a, this.f17981b, oVar.f17980a, oVar.f17982c, i8);
        oVar.f17982c += i8;
        this.f17981b += i8;
    }
}
