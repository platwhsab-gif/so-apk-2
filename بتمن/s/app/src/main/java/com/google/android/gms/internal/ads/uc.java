package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* loaded from: classes.dex */
final class uc implements Iterator<String> {

    /* renamed from: g, reason: collision with root package name */
    private Iterator<String> f7211g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzbeh f7212h;

    uc(zzbeh zzbehVar) {
        this.f7212h = zzbehVar;
        this.f7211g = zzbehVar.f8615g.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f7211g.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ String next() {
        return this.f7211g.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
