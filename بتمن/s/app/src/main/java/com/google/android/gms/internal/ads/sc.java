package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
final class sc extends rc<zzbef, zzbef> {
    sc() {
    }

    private static void t(Object obj, zzbef zzbefVar) {
        ((zzbbo) obj).zzdtt = zzbefVar;
    }

    @Override // com.google.android.gms.internal.ads.rc
    final /* synthetic */ void a(zzbef zzbefVar, int i8, long j8) {
        zzbefVar.i(i8 << 3, Long.valueOf(j8));
    }

    @Override // com.google.android.gms.internal.ads.rc
    final /* synthetic */ void b(zzbef zzbefVar, int i8, zzbah zzbahVar) {
        zzbefVar.i((i8 << 3) | 2, zzbahVar);
    }

    @Override // com.google.android.gms.internal.ads.rc
    final /* synthetic */ void c(zzbef zzbefVar, int i8, zzbef zzbefVar2) {
        zzbefVar.i((i8 << 3) | 3, zzbefVar2);
    }

    @Override // com.google.android.gms.internal.ads.rc
    final /* synthetic */ void d(zzbef zzbefVar, hd hdVar) throws IOException {
        zzbefVar.k(hdVar);
    }

    @Override // com.google.android.gms.internal.ads.rc
    final boolean e(zb zbVar) {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.rc
    final /* synthetic */ zzbef g(Object obj) {
        return ((zzbbo) obj).zzdtt;
    }

    @Override // com.google.android.gms.internal.ads.rc
    final /* synthetic */ zzbef h(Object obj) {
        zzbef zzbefVar = ((zzbbo) obj).zzdtt;
        if (zzbefVar != zzbef.f()) {
            return zzbefVar;
        }
        zzbef zzbefVarG = zzbef.g();
        t(obj, zzbefVarG);
        return zzbefVarG;
    }

    @Override // com.google.android.gms.internal.ads.rc
    final /* synthetic */ int i(zzbef zzbefVar) {
        return zzbefVar.h();
    }

    @Override // com.google.android.gms.internal.ads.rc
    final /* synthetic */ zzbef j() {
        return zzbef.g();
    }

    @Override // com.google.android.gms.internal.ads.rc
    final /* synthetic */ void k(zzbef zzbefVar, int i8, long j8) {
        zzbefVar.i((i8 << 3) | 1, Long.valueOf(j8));
    }

    @Override // com.google.android.gms.internal.ads.rc
    final /* synthetic */ void l(zzbef zzbefVar, int i8, int i9) {
        zzbefVar.i((i8 << 3) | 5, Integer.valueOf(i9));
    }

    @Override // com.google.android.gms.internal.ads.rc
    final /* synthetic */ void m(zzbef zzbefVar, hd hdVar) throws IOException {
        zzbefVar.b(hdVar);
    }

    @Override // com.google.android.gms.internal.ads.rc
    final /* synthetic */ void n(Object obj, zzbef zzbefVar) {
        t(obj, zzbefVar);
    }

    @Override // com.google.android.gms.internal.ads.rc
    final /* synthetic */ void o(Object obj, zzbef zzbefVar) {
        t(obj, zzbefVar);
    }

    @Override // com.google.android.gms.internal.ads.rc
    final /* synthetic */ zzbef p(zzbef zzbefVar, zzbef zzbefVar2) {
        zzbef zzbefVar3 = zzbefVar;
        zzbef zzbefVar4 = zzbefVar2;
        return zzbefVar4.equals(zzbef.f()) ? zzbefVar3 : zzbef.a(zzbefVar3, zzbefVar4);
    }

    @Override // com.google.android.gms.internal.ads.rc
    final void q(Object obj) {
        ((zzbbo) obj).zzdtt.d();
    }

    @Override // com.google.android.gms.internal.ads.rc
    final /* synthetic */ zzbef r(zzbef zzbefVar) {
        zzbef zzbefVar2 = zzbefVar;
        zzbefVar2.d();
        return zzbefVar2;
    }

    @Override // com.google.android.gms.internal.ads.rc
    final /* synthetic */ int s(zzbef zzbefVar) {
        return zzbefVar.e();
    }
}
