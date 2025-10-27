package com.google.android.gms.internal.ads;

import java.util.ListIterator;

/* loaded from: classes.dex */
final class tc implements ListIterator<String> {

    /* renamed from: g, reason: collision with root package name */
    private ListIterator<String> f7162g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ int f7163h;

    /* renamed from: i, reason: collision with root package name */
    private final /* synthetic */ zzbeh f7164i;

    tc(zzbeh zzbehVar, int i8) {
        this.f7164i = zzbehVar;
        this.f7163h = i8;
        this.f7162g = zzbehVar.f8615g.listIterator(i8);
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void add(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f7162g.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f7162g.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* synthetic */ Object next() {
        return this.f7162g.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f7162g.nextIndex();
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ String previous() {
        return this.f7162g.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f7162g.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void set(String str) {
        throw new UnsupportedOperationException();
    }
}
