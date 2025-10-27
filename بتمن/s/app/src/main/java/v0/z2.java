package v0;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
final class z2 extends a {

    /* renamed from: l, reason: collision with root package name */
    private final int f17839l;

    /* renamed from: m, reason: collision with root package name */
    private final int f17840m;

    /* renamed from: n, reason: collision with root package name */
    private final int[] f17841n;

    /* renamed from: o, reason: collision with root package name */
    private final int[] f17842o;

    /* renamed from: p, reason: collision with root package name */
    private final r3[] f17843p;

    /* renamed from: q, reason: collision with root package name */
    private final Object[] f17844q;

    /* renamed from: r, reason: collision with root package name */
    private final HashMap<Object, Integer> f17845r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(Collection<? extends j2> collection, u1.r0 r0Var) {
        super(false, r0Var);
        int iT = 0;
        int size = collection.size();
        this.f17841n = new int[size];
        this.f17842o = new int[size];
        this.f17843p = new r3[size];
        this.f17844q = new Object[size];
        this.f17845r = new HashMap<>();
        int iM = 0;
        int i8 = 0;
        for (j2 j2Var : collection) {
            this.f17843p[i8] = j2Var.b();
            this.f17842o[i8] = iT;
            this.f17841n[i8] = iM;
            iT += this.f17843p[i8].t();
            iM += this.f17843p[i8].m();
            this.f17844q[i8] = j2Var.a();
            this.f17845r.put(this.f17844q[i8], Integer.valueOf(i8));
            i8++;
        }
        this.f17839l = iT;
        this.f17840m = iM;
    }

    @Override // v0.a
    protected Object C(int i8) {
        return this.f17844q[i8];
    }

    @Override // v0.a
    protected int E(int i8) {
        return this.f17841n[i8];
    }

    @Override // v0.a
    protected int F(int i8) {
        return this.f17842o[i8];
    }

    @Override // v0.a
    protected r3 I(int i8) {
        return this.f17843p[i8];
    }

    List<r3> J() {
        return Arrays.asList(this.f17843p);
    }

    @Override // v0.r3
    public int m() {
        return this.f17840m;
    }

    @Override // v0.r3
    public int t() {
        return this.f17839l;
    }

    @Override // v0.a
    protected int x(Object obj) {
        Integer num = this.f17845r.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // v0.a
    protected int y(int i8) {
        return p2.m0.h(this.f17841n, i8 + 1, false, false);
    }

    @Override // v0.a
    protected int z(int i8) {
        return p2.m0.h(this.f17842o, i8 + 1, false, false);
    }
}
