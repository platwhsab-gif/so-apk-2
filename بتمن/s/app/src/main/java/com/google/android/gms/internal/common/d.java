package com.google.android.gms.internal.common;

/* loaded from: classes.dex */
final class d<E> extends zzag<E> {

    /* renamed from: k, reason: collision with root package name */
    static final zzag<Object> f10101k = new d(new Object[0], 0);

    /* renamed from: i, reason: collision with root package name */
    final transient Object[] f10102i;

    /* renamed from: j, reason: collision with root package name */
    private final transient int f10103j;

    d(Object[] objArr, int i8) {
        this.f10102i = objArr;
        this.f10103j = i8;
    }

    @Override // com.google.android.gms.internal.common.zzag, com.google.android.gms.internal.common.zzac
    final int a(Object[] objArr, int i8) {
        System.arraycopy(this.f10102i, 0, objArr, 0, this.f10103j);
        return this.f10103j;
    }

    @Override // com.google.android.gms.internal.common.zzac
    final int b() {
        return this.f10103j;
    }

    @Override // com.google.android.gms.internal.common.zzac
    final int c() {
        return 0;
    }

    @Override // com.google.android.gms.internal.common.zzac
    final boolean g() {
        return false;
    }

    @Override // java.util.List
    public final E get(int i8) {
        zzs.a(i8, this.f10103j, "index");
        E e8 = (E) this.f10102i[i8];
        e8.getClass();
        return e8;
    }

    @Override // com.google.android.gms.internal.common.zzac
    final Object[] i() {
        return this.f10102i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f10103j;
    }
}
