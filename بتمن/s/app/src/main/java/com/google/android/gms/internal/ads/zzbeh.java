package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class zzbeh extends AbstractList<String> implements zzbcd, RandomAccess {

    /* renamed from: g, reason: collision with root package name */
    private final zzbcd f8615g;

    public zzbeh(zzbcd zzbcdVar) {
        this.f8615g = zzbcdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbcd
    public final Object C(int i8) {
        return this.f8615g.C(i8);
    }

    @Override // com.google.android.gms.internal.ads.zzbcd
    public final List<?> F() {
        return this.f8615g.F();
    }

    @Override // com.google.android.gms.internal.ads.zzbcd
    public final zzbcd K() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzbcd
    public final void M(zzbah zzbahVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i8) {
        return (String) this.f8615g.get(i8);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<String> iterator() {
        return new uc(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<String> listIterator(int i8) {
        return new tc(this, i8);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8615g.size();
    }
}
