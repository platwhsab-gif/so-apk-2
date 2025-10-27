package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
abstract class rc<T, B> {
    rc() {
    }

    abstract void a(B b8, int i8, long j8);

    abstract void b(B b8, int i8, zzbah zzbahVar);

    abstract void c(B b8, int i8, T t8);

    abstract void d(T t8, hd hdVar) throws IOException;

    abstract boolean e(zb zbVar);

    final boolean f(B b8, zb zbVar) throws IOException {
        int iL = zbVar.L();
        int i8 = iL >>> 3;
        int i9 = iL & 7;
        if (i9 == 0) {
            a(b8, i8, zbVar.h());
            return true;
        }
        if (i9 == 1) {
            k(b8, i8, zbVar.p());
            return true;
        }
        if (i9 == 2) {
            b(b8, i8, zbVar.K());
            return true;
        }
        if (i9 != 3) {
            if (i9 == 4) {
                return false;
            }
            if (i9 != 5) {
                throw zzbbu.f();
            }
            l(b8, i8, zbVar.v());
            return true;
        }
        B bJ = j();
        int i10 = 4 | (i8 << 3);
        while (zbVar.u() != Integer.MAX_VALUE && f(bJ, zbVar)) {
        }
        if (i10 != zbVar.L()) {
            throw zzbbu.e();
        }
        c(b8, i8, r(bJ));
        return true;
    }

    abstract T g(Object obj);

    abstract B h(Object obj);

    abstract int i(T t8);

    abstract B j();

    abstract void k(B b8, int i8, long j8);

    abstract void l(B b8, int i8, int i9);

    abstract void m(T t8, hd hdVar) throws IOException;

    abstract void n(Object obj, T t8);

    abstract void o(Object obj, B b8);

    abstract T p(T t8, T t9);

    abstract void q(Object obj);

    abstract T r(B b8);

    abstract int s(T t8);
}
