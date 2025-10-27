package com.google.android.gms.internal.common;

import java.util.List;

/* loaded from: classes.dex */
final class c extends zzag {

    /* renamed from: i, reason: collision with root package name */
    final transient int f10098i;

    /* renamed from: j, reason: collision with root package name */
    final transient int f10099j;

    /* renamed from: k, reason: collision with root package name */
    final /* synthetic */ zzag f10100k;

    c(zzag zzagVar, int i8, int i9) {
        this.f10100k = zzagVar;
        this.f10098i = i8;
        this.f10099j = i9;
    }

    @Override // com.google.android.gms.internal.common.zzac
    final int b() {
        return this.f10100k.c() + this.f10098i + this.f10099j;
    }

    @Override // com.google.android.gms.internal.common.zzac
    final int c() {
        return this.f10100k.c() + this.f10098i;
    }

    @Override // com.google.android.gms.internal.common.zzac
    final boolean g() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i8) {
        zzs.a(i8, this.f10099j, "index");
        return this.f10100k.get(i8 + this.f10098i);
    }

    @Override // com.google.android.gms.internal.common.zzac
    final Object[] i() {
        return this.f10100k.i();
    }

    @Override // com.google.android.gms.internal.common.zzag
    /* renamed from: j */
    public final zzag subList(int i8, int i9) {
        zzs.c(i8, i9, this.f10099j);
        zzag zzagVar = this.f10100k;
        int i10 = this.f10098i;
        return zzagVar.subList(i8 + i10, i9 + i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f10099j;
    }

    @Override // com.google.android.gms.internal.common.zzag, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i8, int i9) {
        return subList(i8, i9);
    }
}
