package com.google.common.collect;

import java.util.Iterator;

/* loaded from: classes.dex */
abstract class r0<F, T> implements Iterator<T> {

    /* renamed from: g, reason: collision with root package name */
    final Iterator<? extends F> f10472g;

    r0(Iterator<? extends F> it) {
        this.f10472g = (Iterator) s2.j.i(it);
    }

    abstract T a(F f8);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f10472g.hasNext();
    }

    @Override // java.util.Iterator
    public final T next() {
        return a(this.f10472g.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f10472g.remove();
    }
}
