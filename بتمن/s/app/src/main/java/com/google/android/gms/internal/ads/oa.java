package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbo;
import java.io.IOException;
import java.util.Map;

/* loaded from: classes.dex */
final class oa extends na<Object> {
    oa() {
    }

    @Override // com.google.android.gms.internal.ads.na
    final int a(Map.Entry<?, ?> entry) {
        entry.getKey();
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.ads.na
    final Object b(zzbbb zzbbbVar, zzbcu zzbcuVar, int i8) {
        return zzbbbVar.a(zzbcuVar, i8);
    }

    @Override // com.google.android.gms.internal.ads.na
    final <UT, UB> UB c(zb zbVar, Object obj, zzbbb zzbbbVar, qa<Object> qaVar, UB ub, rc<UT, UB> rcVar) throws IOException {
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.ads.na
    final void d(zzbah zzbahVar, Object obj, zzbbb zzbbbVar, qa<Object> qaVar) throws IOException {
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.ads.na
    final void e(zb zbVar, Object obj, zzbbb zzbbbVar, qa<Object> qaVar) throws IOException {
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.ads.na
    final void f(hd hdVar, Map.Entry<?, ?> entry) throws IOException {
        entry.getKey();
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.ads.na
    final void g(Object obj, qa<Object> qaVar) {
        ((zzbbo.zzc) obj).zzdtz = qaVar;
    }

    @Override // com.google.android.gms.internal.ads.na
    final boolean h(zzbcu zzbcuVar) {
        return zzbcuVar instanceof zzbbo.zzc;
    }

    @Override // com.google.android.gms.internal.ads.na
    final qa<Object> i(Object obj) {
        return ((zzbbo.zzc) obj).zzdtz;
    }

    @Override // com.google.android.gms.internal.ads.na
    final qa<Object> j(Object obj) {
        qa<Object> qaVarI = i(obj);
        if (!qaVarI.c()) {
            return qaVarI;
        }
        qa<Object> qaVar = (qa) qaVarI.clone();
        g(obj, qaVar);
        return qaVar;
    }

    @Override // com.google.android.gms.internal.ads.na
    final void k(Object obj) {
        i(obj).k();
    }
}
