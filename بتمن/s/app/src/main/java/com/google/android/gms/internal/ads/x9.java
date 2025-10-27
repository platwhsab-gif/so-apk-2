package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
final class x9 implements Iterator {

    /* renamed from: g, reason: collision with root package name */
    private int f7321g = 0;

    /* renamed from: h, reason: collision with root package name */
    private final int f7322h;

    /* renamed from: i, reason: collision with root package name */
    private final /* synthetic */ zzbah f7323i;

    x9(zzbah zzbahVar) {
        this.f7323i = zzbahVar;
        this.f7322h = zzbahVar.size();
    }

    private final byte a() {
        try {
            zzbah zzbahVar = this.f7323i;
            int i8 = this.f7321g;
            this.f7321g = i8 + 1;
            return zzbahVar.k(i8);
        } catch (IndexOutOfBoundsException e8) {
            throw new NoSuchElementException(e8.getMessage());
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f7321g < this.f7322h;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        return Byte.valueOf(a());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
