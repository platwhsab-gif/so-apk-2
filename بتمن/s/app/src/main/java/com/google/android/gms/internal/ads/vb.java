package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
final class vb<E> extends s9<E> {

    /* renamed from: i, reason: collision with root package name */
    private static final vb<Object> f7231i;

    /* renamed from: h, reason: collision with root package name */
    private final List<E> f7232h;

    static {
        vb<Object> vbVar = new vb<>();
        f7231i = vbVar;
        vbVar.f();
    }

    vb() {
        this(new ArrayList(10));
    }

    private vb(List<E> list) {
        this.f7232h = list;
    }

    public static <E> vb<E> b() {
        return (vb<E>) f7231i;
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractList, java.util.List
    public final void add(int i8, E e8) {
        a();
        this.f7232h.add(i8, e8);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i8) {
        return this.f7232h.get(i8);
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractList, java.util.List
    public final E remove(int i8) {
        a();
        E eRemove = this.f7232h.remove(i8);
        ((AbstractList) this).modCount++;
        return eRemove;
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractList, java.util.List
    public final E set(int i8, E e8) {
        a();
        E e9 = this.f7232h.set(i8, e8);
        ((AbstractList) this).modCount++;
        return e9;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7232h.size();
    }

    @Override // com.google.android.gms.internal.ads.zzbbt
    public final /* synthetic */ zzbbt u(int i8) {
        if (i8 < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i8);
        arrayList.addAll(this.f7232h);
        return new vb(arrayList);
    }
}
