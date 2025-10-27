package com.google.android.gms.internal.common;

/* loaded from: classes.dex */
final class b<E> extends g<E> {

    /* renamed from: i, reason: collision with root package name */
    private final zzag<E> f10097i;

    b(zzag<E> zzagVar, int i8) {
        super(zzagVar.size(), i8);
        this.f10097i = zzagVar;
    }

    @Override // com.google.android.gms.internal.common.g
    protected final E a(int i8) {
        return this.f10097i.get(i8);
    }
}
