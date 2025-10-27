package a1;

import a1.b0;
import a1.v;
import p2.m0;

/* loaded from: classes.dex */
public final class u implements b0 {

    /* renamed from: a, reason: collision with root package name */
    private final v f187a;

    /* renamed from: b, reason: collision with root package name */
    private final long f188b;

    public u(v vVar, long j8) {
        this.f187a = vVar;
        this.f188b = j8;
    }

    private c0 a(long j8, long j9) {
        return new c0((j8 * 1000000) / this.f187a.f193e, this.f188b + j9);
    }

    @Override // a1.b0
    public boolean g() {
        return true;
    }

    @Override // a1.b0
    public b0.a i(long j8) {
        p2.a.h(this.f187a.f199k);
        v vVar = this.f187a;
        v.a aVar = vVar.f199k;
        long[] jArr = aVar.f201a;
        long[] jArr2 = aVar.f202b;
        int i8 = m0.i(jArr, vVar.i(j8), true, false);
        c0 c0VarA = a(i8 == -1 ? 0L : jArr[i8], i8 != -1 ? jArr2[i8] : 0L);
        if (c0VarA.f102a == j8 || i8 == jArr.length - 1) {
            return new b0.a(c0VarA);
        }
        int i9 = i8 + 1;
        return new b0.a(c0VarA, a(jArr[i9], jArr2[i9]));
    }

    @Override // a1.b0
    public long j() {
        return this.f187a.f();
    }
}
