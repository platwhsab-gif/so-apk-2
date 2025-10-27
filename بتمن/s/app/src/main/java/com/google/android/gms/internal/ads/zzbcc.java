package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class zzbcc extends s9<String> implements zzbcd, RandomAccess {

    /* renamed from: i, reason: collision with root package name */
    private static final zzbcc f8594i;

    /* renamed from: j, reason: collision with root package name */
    private static final zzbcd f8595j;

    /* renamed from: h, reason: collision with root package name */
    private final List<Object> f8596h;

    static {
        zzbcc zzbccVar = new zzbcc();
        f8594i = zzbccVar;
        zzbccVar.f();
        f8595j = zzbccVar;
    }

    public zzbcc() {
        this(10);
    }

    public zzbcc(int i8) {
        this((ArrayList<Object>) new ArrayList(i8));
    }

    private zzbcc(ArrayList<Object> arrayList) {
        this.f8596h = arrayList;
    }

    private static String b(Object obj) {
        return obj instanceof String ? (String) obj : obj instanceof zzbah ? ((zzbah) obj).e() : zzbbq.i((byte[]) obj);
    }

    @Override // com.google.android.gms.internal.ads.zzbcd
    public final Object C(int i8) {
        return this.f8596h.get(i8);
    }

    @Override // com.google.android.gms.internal.ads.zzbcd
    public final List<?> F() {
        return Collections.unmodifiableList(this.f8596h);
    }

    @Override // com.google.android.gms.internal.ads.zzbcd
    public final zzbcd K() {
        return N() ? new zzbeh(this) : this;
    }

    @Override // com.google.android.gms.internal.ads.zzbcd
    public final void M(zzbah zzbahVar) {
        a();
        this.f8596h.add(zzbahVar);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.s9, com.google.android.gms.internal.ads.zzbbt
    public final /* bridge */ /* synthetic */ boolean N() {
        return super.N();
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i8, Object obj) {
        a();
        this.f8596h.add(i8, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractList, java.util.List
    public final boolean addAll(int i8, Collection<? extends String> collection) {
        a();
        if (collection instanceof zzbcd) {
            collection = ((zzbcd) collection).F();
        }
        boolean zAddAll = this.f8596h.addAll(i8, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        a();
        this.f8596h.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractList, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i8) {
        Object obj = this.f8596h.get(i8);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof zzbah) {
            zzbah zzbahVar = (zzbah) obj;
            String strE = zzbahVar.e();
            if (zzbahVar.g()) {
                this.f8596h.set(i8, strE);
            }
            return strE;
        }
        byte[] bArr = (byte[]) obj;
        String strI = zzbbq.i(bArr);
        if (zzbbq.h(bArr)) {
            this.f8596h.set(i8, strI);
        }
        return strI;
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractList, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i8) {
        a();
        Object objRemove = this.f8596h.remove(i8);
        ((AbstractList) this).modCount++;
        return b(objRemove);
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean remove(Object obj) {
        return super.remove(obj);
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean removeAll(Collection collection) {
        return super.removeAll(collection);
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean retainAll(Collection collection) {
        return super.retainAll(collection);
    }

    @Override // com.google.android.gms.internal.ads.s9, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i8, Object obj) {
        a();
        return b(this.f8596h.set(i8, (String) obj));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8596h.size();
    }

    @Override // com.google.android.gms.internal.ads.zzbbt
    public final /* synthetic */ zzbbt u(int i8) {
        if (i8 < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i8);
        arrayList.addAll(this.f8596h);
        return new zzbcc((ArrayList<Object>) arrayList);
    }
}
