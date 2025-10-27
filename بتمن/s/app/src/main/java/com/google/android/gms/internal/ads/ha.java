package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
final class ha implements zb {

    /* renamed from: a, reason: collision with root package name */
    private final zzbaq f6695a;

    /* renamed from: b, reason: collision with root package name */
    private int f6696b;

    /* renamed from: c, reason: collision with root package name */
    private int f6697c;

    /* renamed from: d, reason: collision with root package name */
    private int f6698d = 0;

    private ha(zzbaq zzbaqVar) {
        zzbaq zzbaqVar2 = (zzbaq) zzbbq.e(zzbaqVar, "input");
        this.f6695a = zzbaqVar2;
        zzbaqVar2.f8527d = this;
    }

    public static ha O(zzbaq zzbaqVar) {
        ha haVar = zzbaqVar.f8527d;
        return haVar != null ? haVar : new ha(zzbaqVar);
    }

    private final void P(List<String> list, boolean z8) throws IOException {
        int iE;
        int iE2;
        if ((this.f6696b & 7) != 2) {
            throw zzbbu.f();
        }
        if (!(list instanceof zzbcd) || z8) {
            do {
                list.add(z8 ? G() : B());
                if (this.f6695a.u()) {
                    return;
                } else {
                    iE = this.f6695a.e();
                }
            } while (iE == this.f6696b);
            this.f6698d = iE;
            return;
        }
        zzbcd zzbcdVar = (zzbcd) list;
        do {
            zzbcdVar.M(K());
            if (this.f6695a.u()) {
                return;
            } else {
                iE2 = this.f6695a.e();
            }
        } while (iE2 == this.f6696b);
        this.f6698d = iE2;
    }

    private final void Q(int i8) throws IOException {
        if ((this.f6696b & 7) != i8) {
            throw zzbbu.f();
        }
    }

    private static void R(int i8) throws IOException {
        if ((i8 & 7) != 0) {
            throw zzbbu.g();
        }
    }

    private static void S(int i8) throws IOException {
        if ((i8 & 3) != 0) {
            throw zzbbu.g();
        }
    }

    private final void T(int i8) throws IOException {
        if (this.f6695a.v() != i8) {
            throw zzbbu.a();
        }
    }

    private final <T> T U(ac<T> acVar, zzbbb zzbbbVar) throws IOException {
        int iN = this.f6695a.n();
        zzbaq zzbaqVar = this.f6695a;
        if (zzbaqVar.f8524a >= zzbaqVar.f8525b) {
            throw new zzbbu("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int iY = zzbaqVar.y(iN);
        T tH = acVar.h();
        this.f6695a.f8524a++;
        acVar.e(tH, this, zzbbbVar);
        acVar.i(tH);
        this.f6695a.w(0);
        r5.f8524a--;
        this.f6695a.z(iY);
        return tH;
    }

    private final <T> T V(ac<T> acVar, zzbbb zzbbbVar) throws IOException {
        int i8 = this.f6697c;
        this.f6697c = ((this.f6696b >>> 3) << 3) | 4;
        try {
            T tH = acVar.h();
            acVar.e(tH, this, zzbbbVar);
            acVar.i(tH);
            if (this.f6696b == this.f6697c) {
                return tH;
            }
            throw zzbbu.g();
        } finally {
            this.f6697c = i8;
        }
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final boolean A() throws IOException {
        Q(0);
        return this.f6695a.k();
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final String B() throws IOException {
        Q(2);
        return this.f6695a.c();
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final long C() throws IOException {
        Q(0);
        return this.f6695a.s();
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final void D(List<Long> list) throws IOException {
        int iE;
        int iE2;
        if (!(list instanceof eb)) {
            int i8 = this.f6696b & 7;
            if (i8 == 0) {
                do {
                    list.add(Long.valueOf(this.f6695a.g()));
                    if (this.f6695a.u()) {
                        return;
                    } else {
                        iE = this.f6695a.e();
                    }
                } while (iE == this.f6696b);
                this.f6698d = iE;
                return;
            }
            if (i8 != 2) {
                throw zzbbu.f();
            }
            int iV = this.f6695a.v() + this.f6695a.n();
            do {
                list.add(Long.valueOf(this.f6695a.g()));
            } while (this.f6695a.v() < iV);
            T(iV);
            return;
        }
        eb ebVar = (eb) list;
        int i9 = this.f6696b & 7;
        if (i9 == 0) {
            do {
                ebVar.g(this.f6695a.g());
                if (this.f6695a.u()) {
                    return;
                } else {
                    iE2 = this.f6695a.e();
                }
            } while (iE2 == this.f6696b);
            this.f6698d = iE2;
            return;
        }
        if (i9 != 2) {
            throw zzbbu.f();
        }
        int iV2 = this.f6695a.v() + this.f6695a.n();
        do {
            ebVar.g(this.f6695a.g());
        } while (this.f6695a.v() < iV2);
        T(iV2);
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final void E(List<Long> list) throws IOException {
        int iE;
        int iE2;
        if (!(list instanceof eb)) {
            int i8 = this.f6696b & 7;
            if (i8 == 0) {
                do {
                    list.add(Long.valueOf(this.f6695a.s()));
                    if (this.f6695a.u()) {
                        return;
                    } else {
                        iE = this.f6695a.e();
                    }
                } while (iE == this.f6696b);
                this.f6698d = iE;
                return;
            }
            if (i8 != 2) {
                throw zzbbu.f();
            }
            int iV = this.f6695a.v() + this.f6695a.n();
            do {
                list.add(Long.valueOf(this.f6695a.s()));
            } while (this.f6695a.v() < iV);
            T(iV);
            return;
        }
        eb ebVar = (eb) list;
        int i9 = this.f6696b & 7;
        if (i9 == 0) {
            do {
                ebVar.g(this.f6695a.s());
                if (this.f6695a.u()) {
                    return;
                } else {
                    iE2 = this.f6695a.e();
                }
            } while (iE2 == this.f6696b);
            this.f6698d = iE2;
            return;
        }
        if (i9 != 2) {
            throw zzbbu.f();
        }
        int iV2 = this.f6695a.v() + this.f6695a.n();
        do {
            ebVar.g(this.f6695a.s());
        } while (this.f6695a.v() < iV2);
        T(iV2);
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final void F(List<String> list) throws IOException {
        P(list, false);
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final String G() throws IOException {
        Q(2);
        return this.f6695a.l();
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final void H(List<Integer> list) throws IOException {
        int iE;
        int iE2;
        if (!(list instanceof wa)) {
            int i8 = this.f6696b & 7;
            if (i8 == 2) {
                int iN = this.f6695a.n();
                S(iN);
                int iV = this.f6695a.v() + iN;
                do {
                    list.add(Integer.valueOf(this.f6695a.j()));
                } while (this.f6695a.v() < iV);
                return;
            }
            if (i8 != 5) {
                throw zzbbu.f();
            }
            do {
                list.add(Integer.valueOf(this.f6695a.j()));
                if (this.f6695a.u()) {
                    return;
                } else {
                    iE = this.f6695a.e();
                }
            } while (iE == this.f6696b);
            this.f6698d = iE;
            return;
        }
        wa waVar = (wa) list;
        int i9 = this.f6696b & 7;
        if (i9 == 2) {
            int iN2 = this.f6695a.n();
            S(iN2);
            int iV2 = this.f6695a.v() + iN2;
            do {
                waVar.e(this.f6695a.j());
            } while (this.f6695a.v() < iV2);
            return;
        }
        if (i9 != 5) {
            throw zzbbu.f();
        }
        do {
            waVar.e(this.f6695a.j());
            if (this.f6695a.u()) {
                return;
            } else {
                iE2 = this.f6695a.e();
            }
        } while (iE2 == this.f6696b);
        this.f6698d = iE2;
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final void I(List<Integer> list) throws IOException {
        int iE;
        int iE2;
        if (!(list instanceof wa)) {
            int i8 = this.f6696b & 7;
            if (i8 == 2) {
                int iN = this.f6695a.n();
                S(iN);
                int iV = this.f6695a.v() + iN;
                do {
                    list.add(Integer.valueOf(this.f6695a.p()));
                } while (this.f6695a.v() < iV);
                return;
            }
            if (i8 != 5) {
                throw zzbbu.f();
            }
            do {
                list.add(Integer.valueOf(this.f6695a.p()));
                if (this.f6695a.u()) {
                    return;
                } else {
                    iE = this.f6695a.e();
                }
            } while (iE == this.f6696b);
            this.f6698d = iE;
            return;
        }
        wa waVar = (wa) list;
        int i9 = this.f6696b & 7;
        if (i9 == 2) {
            int iN2 = this.f6695a.n();
            S(iN2);
            int iV2 = this.f6695a.v() + iN2;
            do {
                waVar.e(this.f6695a.p());
            } while (this.f6695a.v() < iV2);
            return;
        }
        if (i9 != 5) {
            throw zzbbu.f();
        }
        do {
            waVar.e(this.f6695a.p());
            if (this.f6695a.u()) {
                return;
            } else {
                iE2 = this.f6695a.e();
            }
        } while (iE2 == this.f6696b);
        this.f6698d = iE2;
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final <T> T J(ac<T> acVar, zzbbb zzbbbVar) throws IOException {
        Q(2);
        return (T) U(acVar, zzbbbVar);
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final zzbah K() throws IOException {
        Q(2);
        return this.f6695a.m();
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final int L() {
        return this.f6696b;
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final void M(List<Long> list) throws IOException {
        int iE;
        int iE2;
        if (!(list instanceof eb)) {
            int i8 = this.f6696b & 7;
            if (i8 == 1) {
                do {
                    list.add(Long.valueOf(this.f6695a.i()));
                    if (this.f6695a.u()) {
                        return;
                    } else {
                        iE = this.f6695a.e();
                    }
                } while (iE == this.f6696b);
                this.f6698d = iE;
                return;
            }
            if (i8 != 2) {
                throw zzbbu.f();
            }
            int iN = this.f6695a.n();
            R(iN);
            int iV = this.f6695a.v() + iN;
            do {
                list.add(Long.valueOf(this.f6695a.i()));
            } while (this.f6695a.v() < iV);
            return;
        }
        eb ebVar = (eb) list;
        int i9 = this.f6696b & 7;
        if (i9 == 1) {
            do {
                ebVar.g(this.f6695a.i());
                if (this.f6695a.u()) {
                    return;
                } else {
                    iE2 = this.f6695a.e();
                }
            } while (iE2 == this.f6696b);
            this.f6698d = iE2;
            return;
        }
        if (i9 != 2) {
            throw zzbbu.f();
        }
        int iN2 = this.f6695a.n();
        R(iN2);
        int iV2 = this.f6695a.v() + iN2;
        do {
            ebVar.g(this.f6695a.i());
        } while (this.f6695a.v() < iV2);
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final void N(List<Long> list) throws IOException {
        int iE;
        int iE2;
        if (!(list instanceof eb)) {
            int i8 = this.f6696b & 7;
            if (i8 == 1) {
                do {
                    list.add(Long.valueOf(this.f6695a.q()));
                    if (this.f6695a.u()) {
                        return;
                    } else {
                        iE = this.f6695a.e();
                    }
                } while (iE == this.f6696b);
                this.f6698d = iE;
                return;
            }
            if (i8 != 2) {
                throw zzbbu.f();
            }
            int iN = this.f6695a.n();
            R(iN);
            int iV = this.f6695a.v() + iN;
            do {
                list.add(Long.valueOf(this.f6695a.q()));
            } while (this.f6695a.v() < iV);
            return;
        }
        eb ebVar = (eb) list;
        int i9 = this.f6696b & 7;
        if (i9 == 1) {
            do {
                ebVar.g(this.f6695a.q());
                if (this.f6695a.u()) {
                    return;
                } else {
                    iE2 = this.f6695a.e();
                }
            } while (iE2 == this.f6696b);
            this.f6698d = iE2;
            return;
        }
        if (i9 != 2) {
            throw zzbbu.f();
        }
        int iN2 = this.f6695a.n();
        R(iN2);
        int iV2 = this.f6695a.v() + iN2;
        do {
            ebVar.g(this.f6695a.q());
        } while (this.f6695a.v() < iV2);
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final long a() throws IOException {
        Q(0);
        return this.f6695a.f();
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final <T> T b(ac<T> acVar, zzbbb zzbbbVar) throws IOException {
        Q(3);
        return (T) V(acVar, zzbbbVar);
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final void c(List<zzbah> list) throws IOException {
        int iE;
        if ((this.f6696b & 7) != 2) {
            throw zzbbu.f();
        }
        do {
            list.add(K());
            if (this.f6695a.u()) {
                return;
            } else {
                iE = this.f6695a.e();
            }
        } while (iE == this.f6696b);
        this.f6698d = iE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zb
    public final <T> void d(List<T> list, ac<T> acVar, zzbbb zzbbbVar) throws IOException {
        int iE;
        int i8 = this.f6696b;
        if ((i8 & 7) != 2) {
            throw zzbbu.f();
        }
        do {
            list.add(U(acVar, zzbbbVar));
            if (this.f6695a.u() || this.f6698d != 0) {
                return;
            } else {
                iE = this.f6695a.e();
            }
        } while (iE == i8);
        this.f6698d = iE;
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final int e() throws IOException {
        Q(0);
        return this.f6695a.n();
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final <K, V> void f(Map<K, V> map, ib<K, V> ibVar, zzbbb zzbbbVar) throws IOException {
        Q(2);
        this.f6695a.y(this.f6695a.n());
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final void g(List<Double> list) throws IOException {
        int iE;
        int iE2;
        if (!(list instanceof ka)) {
            int i8 = this.f6696b & 7;
            if (i8 == 1) {
                do {
                    list.add(Double.valueOf(this.f6695a.a()));
                    if (this.f6695a.u()) {
                        return;
                    } else {
                        iE = this.f6695a.e();
                    }
                } while (iE == this.f6696b);
                this.f6698d = iE;
                return;
            }
            if (i8 != 2) {
                throw zzbbu.f();
            }
            int iN = this.f6695a.n();
            R(iN);
            int iV = this.f6695a.v() + iN;
            do {
                list.add(Double.valueOf(this.f6695a.a()));
            } while (this.f6695a.v() < iV);
            return;
        }
        ka kaVar = (ka) list;
        int i9 = this.f6696b & 7;
        if (i9 == 1) {
            do {
                kaVar.e(this.f6695a.a());
                if (this.f6695a.u()) {
                    return;
                } else {
                    iE2 = this.f6695a.e();
                }
            } while (iE2 == this.f6696b);
            this.f6698d = iE2;
            return;
        }
        if (i9 != 2) {
            throw zzbbu.f();
        }
        int iN2 = this.f6695a.n();
        R(iN2);
        int iV2 = this.f6695a.v() + iN2;
        do {
            kaVar.e(this.f6695a.a());
        } while (this.f6695a.v() < iV2);
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final long h() throws IOException {
        Q(0);
        return this.f6695a.g();
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final void i(List<String> list) throws IOException {
        P(list, true);
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final int j() throws IOException {
        Q(0);
        return this.f6695a.o();
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final void k(List<Boolean> list) throws IOException {
        int iE;
        int iE2;
        if (!(list instanceof w9)) {
            int i8 = this.f6696b & 7;
            if (i8 == 0) {
                do {
                    list.add(Boolean.valueOf(this.f6695a.k()));
                    if (this.f6695a.u()) {
                        return;
                    } else {
                        iE = this.f6695a.e();
                    }
                } while (iE == this.f6696b);
                this.f6698d = iE;
                return;
            }
            if (i8 != 2) {
                throw zzbbu.f();
            }
            int iV = this.f6695a.v() + this.f6695a.n();
            do {
                list.add(Boolean.valueOf(this.f6695a.k()));
            } while (this.f6695a.v() < iV);
            T(iV);
            return;
        }
        w9 w9Var = (w9) list;
        int i9 = this.f6696b & 7;
        if (i9 == 0) {
            do {
                w9Var.b(this.f6695a.k());
                if (this.f6695a.u()) {
                    return;
                } else {
                    iE2 = this.f6695a.e();
                }
            } while (iE2 == this.f6696b);
            this.f6698d = iE2;
            return;
        }
        if (i9 != 2) {
            throw zzbbu.f();
        }
        int iV2 = this.f6695a.v() + this.f6695a.n();
        do {
            w9Var.b(this.f6695a.k());
        } while (this.f6695a.v() < iV2);
        T(iV2);
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final void l(List<Integer> list) throws IOException {
        int iE;
        int iE2;
        if (!(list instanceof wa)) {
            int i8 = this.f6696b & 7;
            if (i8 == 0) {
                do {
                    list.add(Integer.valueOf(this.f6695a.o()));
                    if (this.f6695a.u()) {
                        return;
                    } else {
                        iE = this.f6695a.e();
                    }
                } while (iE == this.f6696b);
                this.f6698d = iE;
                return;
            }
            if (i8 != 2) {
                throw zzbbu.f();
            }
            int iV = this.f6695a.v() + this.f6695a.n();
            do {
                list.add(Integer.valueOf(this.f6695a.o()));
            } while (this.f6695a.v() < iV);
            T(iV);
            return;
        }
        wa waVar = (wa) list;
        int i9 = this.f6696b & 7;
        if (i9 == 0) {
            do {
                waVar.e(this.f6695a.o());
                if (this.f6695a.u()) {
                    return;
                } else {
                    iE2 = this.f6695a.e();
                }
            } while (iE2 == this.f6696b);
            this.f6698d = iE2;
            return;
        }
        if (i9 != 2) {
            throw zzbbu.f();
        }
        int iV2 = this.f6695a.v() + this.f6695a.n();
        do {
            waVar.e(this.f6695a.o());
        } while (this.f6695a.v() < iV2);
        T(iV2);
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final int m() throws IOException {
        Q(0);
        return this.f6695a.h();
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final int n() throws IOException {
        Q(5);
        return this.f6695a.p();
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final void o(List<Long> list) throws IOException {
        int iE;
        int iE2;
        if (!(list instanceof eb)) {
            int i8 = this.f6696b & 7;
            if (i8 == 0) {
                do {
                    list.add(Long.valueOf(this.f6695a.f()));
                    if (this.f6695a.u()) {
                        return;
                    } else {
                        iE = this.f6695a.e();
                    }
                } while (iE == this.f6696b);
                this.f6698d = iE;
                return;
            }
            if (i8 != 2) {
                throw zzbbu.f();
            }
            int iV = this.f6695a.v() + this.f6695a.n();
            do {
                list.add(Long.valueOf(this.f6695a.f()));
            } while (this.f6695a.v() < iV);
            T(iV);
            return;
        }
        eb ebVar = (eb) list;
        int i9 = this.f6696b & 7;
        if (i9 == 0) {
            do {
                ebVar.g(this.f6695a.f());
                if (this.f6695a.u()) {
                    return;
                } else {
                    iE2 = this.f6695a.e();
                }
            } while (iE2 == this.f6696b);
            this.f6698d = iE2;
            return;
        }
        if (i9 != 2) {
            throw zzbbu.f();
        }
        int iV2 = this.f6695a.v() + this.f6695a.n();
        do {
            ebVar.g(this.f6695a.f());
        } while (this.f6695a.v() < iV2);
        T(iV2);
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final long p() throws IOException {
        Q(1);
        return this.f6695a.i();
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final void q(List<Integer> list) throws IOException {
        int iE;
        int iE2;
        if (!(list instanceof wa)) {
            int i8 = this.f6696b & 7;
            if (i8 == 0) {
                do {
                    list.add(Integer.valueOf(this.f6695a.n()));
                    if (this.f6695a.u()) {
                        return;
                    } else {
                        iE = this.f6695a.e();
                    }
                } while (iE == this.f6696b);
                this.f6698d = iE;
                return;
            }
            if (i8 != 2) {
                throw zzbbu.f();
            }
            int iV = this.f6695a.v() + this.f6695a.n();
            do {
                list.add(Integer.valueOf(this.f6695a.n()));
            } while (this.f6695a.v() < iV);
            T(iV);
            return;
        }
        wa waVar = (wa) list;
        int i9 = this.f6696b & 7;
        if (i9 == 0) {
            do {
                waVar.e(this.f6695a.n());
                if (this.f6695a.u()) {
                    return;
                } else {
                    iE2 = this.f6695a.e();
                }
            } while (iE2 == this.f6696b);
            this.f6698d = iE2;
            return;
        }
        if (i9 != 2) {
            throw zzbbu.f();
        }
        int iV2 = this.f6695a.v() + this.f6695a.n();
        do {
            waVar.e(this.f6695a.n());
        } while (this.f6695a.v() < iV2);
        T(iV2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zb
    public final <T> void r(List<T> list, ac<T> acVar, zzbbb zzbbbVar) throws IOException {
        int iE;
        int i8 = this.f6696b;
        if ((i8 & 7) != 3) {
            throw zzbbu.f();
        }
        do {
            list.add(V(acVar, zzbbbVar));
            if (this.f6695a.u() || this.f6698d != 0) {
                return;
            } else {
                iE = this.f6695a.e();
            }
        } while (iE == i8);
        this.f6698d = iE;
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final double readDouble() throws IOException {
        Q(1);
        return this.f6695a.a();
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final float readFloat() throws IOException {
        Q(5);
        return this.f6695a.b();
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final long s() throws IOException {
        Q(1);
        return this.f6695a.q();
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final void t(List<Float> list) throws IOException {
        int iE;
        int iE2;
        if (!(list instanceof ua)) {
            int i8 = this.f6696b & 7;
            if (i8 == 2) {
                int iN = this.f6695a.n();
                S(iN);
                int iV = this.f6695a.v() + iN;
                do {
                    list.add(Float.valueOf(this.f6695a.b()));
                } while (this.f6695a.v() < iV);
                return;
            }
            if (i8 != 5) {
                throw zzbbu.f();
            }
            do {
                list.add(Float.valueOf(this.f6695a.b()));
                if (this.f6695a.u()) {
                    return;
                } else {
                    iE = this.f6695a.e();
                }
            } while (iE == this.f6696b);
            this.f6698d = iE;
            return;
        }
        ua uaVar = (ua) list;
        int i9 = this.f6696b & 7;
        if (i9 == 2) {
            int iN2 = this.f6695a.n();
            S(iN2);
            int iV2 = this.f6695a.v() + iN2;
            do {
                uaVar.e(this.f6695a.b());
            } while (this.f6695a.v() < iV2);
            return;
        }
        if (i9 != 5) {
            throw zzbbu.f();
        }
        do {
            uaVar.e(this.f6695a.b());
            if (this.f6695a.u()) {
                return;
            } else {
                iE2 = this.f6695a.e();
            }
        } while (iE2 == this.f6696b);
        this.f6698d = iE2;
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final int u() throws IOException {
        int i8 = this.f6698d;
        if (i8 != 0) {
            this.f6696b = i8;
            this.f6698d = 0;
        } else {
            this.f6696b = this.f6695a.e();
        }
        int i9 = this.f6696b;
        if (i9 == 0 || i9 == this.f6697c) {
            return Integer.MAX_VALUE;
        }
        return i9 >>> 3;
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final int v() throws IOException {
        Q(5);
        return this.f6695a.j();
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final void w(List<Integer> list) throws IOException {
        int iE;
        int iE2;
        if (!(list instanceof wa)) {
            int i8 = this.f6696b & 7;
            if (i8 == 0) {
                do {
                    list.add(Integer.valueOf(this.f6695a.h()));
                    if (this.f6695a.u()) {
                        return;
                    } else {
                        iE = this.f6695a.e();
                    }
                } while (iE == this.f6696b);
                this.f6698d = iE;
                return;
            }
            if (i8 != 2) {
                throw zzbbu.f();
            }
            int iV = this.f6695a.v() + this.f6695a.n();
            do {
                list.add(Integer.valueOf(this.f6695a.h()));
            } while (this.f6695a.v() < iV);
            T(iV);
            return;
        }
        wa waVar = (wa) list;
        int i9 = this.f6696b & 7;
        if (i9 == 0) {
            do {
                waVar.e(this.f6695a.h());
                if (this.f6695a.u()) {
                    return;
                } else {
                    iE2 = this.f6695a.e();
                }
            } while (iE2 == this.f6696b);
            this.f6698d = iE2;
            return;
        }
        if (i9 != 2) {
            throw zzbbu.f();
        }
        int iV2 = this.f6695a.v() + this.f6695a.n();
        do {
            waVar.e(this.f6695a.h());
        } while (this.f6695a.v() < iV2);
        T(iV2);
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final boolean x() throws IOException {
        int i8;
        if (this.f6695a.u() || (i8 = this.f6696b) == this.f6697c) {
            return false;
        }
        return this.f6695a.x(i8);
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final void y(List<Integer> list) throws IOException {
        int iE;
        int iE2;
        if (!(list instanceof wa)) {
            int i8 = this.f6696b & 7;
            if (i8 == 0) {
                do {
                    list.add(Integer.valueOf(this.f6695a.r()));
                    if (this.f6695a.u()) {
                        return;
                    } else {
                        iE = this.f6695a.e();
                    }
                } while (iE == this.f6696b);
                this.f6698d = iE;
                return;
            }
            if (i8 != 2) {
                throw zzbbu.f();
            }
            int iV = this.f6695a.v() + this.f6695a.n();
            do {
                list.add(Integer.valueOf(this.f6695a.r()));
            } while (this.f6695a.v() < iV);
            T(iV);
            return;
        }
        wa waVar = (wa) list;
        int i9 = this.f6696b & 7;
        if (i9 == 0) {
            do {
                waVar.e(this.f6695a.r());
                if (this.f6695a.u()) {
                    return;
                } else {
                    iE2 = this.f6695a.e();
                }
            } while (iE2 == this.f6696b);
            this.f6698d = iE2;
            return;
        }
        if (i9 != 2) {
            throw zzbbu.f();
        }
        int iV2 = this.f6695a.v() + this.f6695a.n();
        do {
            waVar.e(this.f6695a.r());
        } while (this.f6695a.v() < iV2);
        T(iV2);
    }

    @Override // com.google.android.gms.internal.ads.zb
    public final int z() throws IOException {
        Q(0);
        return this.f6695a.r();
    }
}
