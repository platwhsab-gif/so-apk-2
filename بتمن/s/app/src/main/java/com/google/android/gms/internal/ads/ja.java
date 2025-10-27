package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbo;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
final class ja implements hd {

    /* renamed from: a, reason: collision with root package name */
    private final zzbav f6780a;

    private ja(zzbav zzbavVar) {
        zzbav zzbavVar2 = (zzbav) zzbbq.e(zzbavVar, "output");
        this.f6780a = zzbavVar2;
        zzbavVar2.f8531a = this;
    }

    public static ja P(zzbav zzbavVar) {
        ja jaVar = zzbavVar.f8531a;
        return jaVar != null ? jaVar : new ja(zzbavVar);
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void A(int i8, boolean z8) throws IOException {
        this.f6780a.e0(i8, z8);
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void B(int i8, int i9) throws IOException {
        this.f6780a.p0(i8, i9);
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void C(int i8, List<Long> list, boolean z8) throws IOException {
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                this.f6780a.i(i8, list.get(i9).longValue());
                i9++;
            }
            return;
        }
        this.f6780a.k0(i8, 2);
        int iU0 = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iU0 += zzbav.u0(list.get(i10).longValue());
        }
        this.f6780a.J(iU0);
        while (i9 < list.size()) {
            this.f6780a.m0(list.get(i9).longValue());
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void D(int i8, List<Integer> list, boolean z8) throws IOException {
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                this.f6780a.p0(i8, list.get(i9).intValue());
                i9++;
            }
            return;
        }
        this.f6780a.k0(i8, 2);
        int iP = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iP += zzbav.P(list.get(i10).intValue());
        }
        this.f6780a.J(iP);
        while (i9 < list.size()) {
            this.f6780a.K(list.get(i9).intValue());
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void E(int i8, int i9) throws IOException {
        this.f6780a.l0(i8, i9);
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void F(int i8, int i9) throws IOException {
        this.f6780a.s0(i8, i9);
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void G(int i8, List<Double> list, boolean z8) throws IOException {
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                this.f6780a.g(i8, list.get(i9).doubleValue());
                i9++;
            }
            return;
        }
        this.f6780a.k0(i8, 2);
        int iE = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iE += zzbav.E(list.get(i10).doubleValue());
        }
        this.f6780a.J(iE);
        while (i9 < list.size()) {
            this.f6780a.z(list.get(i9).doubleValue());
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void H(int i8, List<zzbah> list) throws IOException {
        for (int i9 = 0; i9 < list.size(); i9++) {
            this.f6780a.j(i8, list.get(i9));
        }
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void I(int i8, int i9) throws IOException {
        this.f6780a.l0(i8, i9);
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final int J() {
        return zzbbo.zze.f8576l;
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void K(int i8, List<Float> list, boolean z8) throws IOException {
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                this.f6780a.h(i8, list.get(i9).floatValue());
                i9++;
            }
            return;
        }
        this.f6780a.k0(i8, 2);
        int iF = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iF += zzbav.F(list.get(i10).floatValue());
        }
        this.f6780a.J(iF);
        while (i9 < list.size()) {
            this.f6780a.A(list.get(i9).floatValue());
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final <K, V> void L(int i8, ib<K, V> ibVar, Map<K, V> map) throws IOException {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.f6780a.k0(i8, 2);
            this.f6780a.J(zzbcm.a(ibVar, entry.getKey(), entry.getValue()));
            zzbcm.b(this.f6780a, ibVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void M(int i8, List<String> list) throws IOException {
        int i9 = 0;
        if (!(list instanceof zzbcd)) {
            while (i9 < list.size()) {
                this.f6780a.d0(i8, list.get(i9));
                i9++;
            }
            return;
        }
        zzbcd zzbcdVar = (zzbcd) list;
        while (i9 < list.size()) {
            Object objC = zzbcdVar.C(i9);
            if (objC instanceof String) {
                this.f6780a.d0(i8, (String) objC);
            } else {
                this.f6780a.j(i8, (zzbah) objC);
            }
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void N(int i8, String str) throws IOException {
        this.f6780a.d0(i8, str);
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void O(int i8) throws IOException {
        this.f6780a.k0(i8, 3);
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void a(int i8, long j8) throws IOException {
        this.f6780a.I(i8, j8);
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void b(int i8, List<Boolean> list, boolean z8) throws IOException {
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                this.f6780a.e0(i8, list.get(i9).booleanValue());
                i9++;
            }
            return;
        }
        this.f6780a.k0(i8, 2);
        int iT = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iT += zzbav.t(list.get(i10).booleanValue());
        }
        this.f6780a.J(iT);
        while (i9 < list.size()) {
            this.f6780a.s(list.get(i9).booleanValue());
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void c(int i8, List<?> list, ac acVar) throws IOException {
        for (int i9 = 0; i9 < list.size(); i9++) {
            n(i8, list.get(i9), acVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void d(int i8, long j8) throws IOException {
        this.f6780a.B(i8, j8);
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void e(int i8, List<Integer> list, boolean z8) throws IOException {
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                this.f6780a.l0(i8, list.get(i9).intValue());
                i9++;
            }
            return;
        }
        this.f6780a.k0(i8, 2);
        int iN = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iN += zzbav.N(list.get(i10).intValue());
        }
        this.f6780a.J(iN);
        while (i9 < list.size()) {
            this.f6780a.D(list.get(i9).intValue());
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void f(int i8, List<Integer> list, boolean z8) throws IOException {
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                this.f6780a.l0(i8, list.get(i9).intValue());
                i9++;
            }
            return;
        }
        this.f6780a.k0(i8, 2);
        int iS = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iS += zzbav.S(list.get(i10).intValue());
        }
        this.f6780a.J(iS);
        while (i9 < list.size()) {
            this.f6780a.D(list.get(i9).intValue());
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void g(int i8, List<?> list, ac acVar) throws IOException {
        for (int i9 = 0; i9 < list.size(); i9++) {
            l(i8, list.get(i9), acVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void h(int i8, long j8) throws IOException {
        this.f6780a.I(i8, j8);
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void i(int i8, Object obj) throws IOException {
        if (obj instanceof zzbah) {
            this.f6780a.C(i8, (zzbah) obj);
        } else {
            this.f6780a.k(i8, (zzbcu) obj);
        }
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void j(int i8, List<Long> list, boolean z8) throws IOException {
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                this.f6780a.i(i8, list.get(i9).longValue());
                i9++;
            }
            return;
        }
        this.f6780a.k0(i8, 2);
        int iR0 = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iR0 += zzbav.r0(list.get(i10).longValue());
        }
        this.f6780a.J(iR0);
        while (i9 < list.size()) {
            this.f6780a.m0(list.get(i9).longValue());
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void k(int i8, List<Long> list, boolean z8) throws IOException {
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                this.f6780a.I(i8, list.get(i9).longValue());
                i9++;
            }
            return;
        }
        this.f6780a.k0(i8, 2);
        int iC0 = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iC0 += zzbav.C0(list.get(i10).longValue());
        }
        this.f6780a.J(iC0);
        while (i9 < list.size()) {
            this.f6780a.q0(list.get(i9).longValue());
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void l(int i8, Object obj, ac acVar) throws IOException {
        zzbav zzbavVar = this.f6780a;
        zzbavVar.k0(i8, 3);
        acVar.g((zzbcu) obj, zzbavVar.f8531a);
        zzbavVar.k0(i8, 4);
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void m(int i8, List<Integer> list, boolean z8) throws IOException {
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                this.f6780a.s0(i8, list.get(i9).intValue());
                i9++;
            }
            return;
        }
        this.f6780a.k0(i8, 2);
        int iQ = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iQ += zzbav.Q(list.get(i10).intValue());
        }
        this.f6780a.J(iQ);
        while (i9 < list.size()) {
            this.f6780a.L(list.get(i9).intValue());
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void n(int i8, Object obj, ac acVar) throws IOException {
        this.f6780a.l(i8, (zzbcu) obj, acVar);
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void o(int i8, long j8) throws IOException {
        this.f6780a.i(i8, j8);
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void p(int i8, List<Integer> list, boolean z8) throws IOException {
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                this.f6780a.n0(i8, list.get(i9).intValue());
                i9++;
            }
            return;
        }
        this.f6780a.k0(i8, 2);
        int iO = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iO += zzbav.O(list.get(i10).intValue());
        }
        this.f6780a.J(iO);
        while (i9 < list.size()) {
            this.f6780a.J(list.get(i9).intValue());
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void q(int i8, List<Integer> list, boolean z8) throws IOException {
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                this.f6780a.s0(i8, list.get(i9).intValue());
                i9++;
            }
            return;
        }
        this.f6780a.k0(i8, 2);
        int iR = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iR += zzbav.R(list.get(i10).intValue());
        }
        this.f6780a.J(iR);
        while (i9 < list.size()) {
            this.f6780a.L(list.get(i9).intValue());
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void r(int i8, long j8) throws IOException {
        this.f6780a.i(i8, j8);
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void s(int i8, double d8) throws IOException {
        this.f6780a.g(i8, d8);
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void t(int i8, float f8) throws IOException {
        this.f6780a.h(i8, f8);
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void u(int i8, zzbah zzbahVar) throws IOException {
        this.f6780a.j(i8, zzbahVar);
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void v(int i8, int i9) throws IOException {
        this.f6780a.n0(i8, i9);
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void w(int i8, List<Long> list, boolean z8) throws IOException {
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                this.f6780a.I(i8, list.get(i9).longValue());
                i9++;
            }
            return;
        }
        this.f6780a.k0(i8, 2);
        int iA0 = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iA0 += zzbav.A0(list.get(i10).longValue());
        }
        this.f6780a.J(iA0);
        while (i9 < list.size()) {
            this.f6780a.q0(list.get(i9).longValue());
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void x(int i8, List<Long> list, boolean z8) throws IOException {
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                this.f6780a.B(i8, list.get(i9).longValue());
                i9++;
            }
            return;
        }
        this.f6780a.k0(i8, 2);
        int iX0 = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iX0 += zzbav.x0(list.get(i10).longValue());
        }
        this.f6780a.J(iX0);
        while (i9 < list.size()) {
            this.f6780a.o0(list.get(i9).longValue());
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void y(int i8, int i9) throws IOException {
        this.f6780a.s0(i8, i9);
    }

    @Override // com.google.android.gms.internal.ads.hd
    public final void z(int i8) throws IOException {
        this.f6780a.k0(i8, 4);
    }
}
