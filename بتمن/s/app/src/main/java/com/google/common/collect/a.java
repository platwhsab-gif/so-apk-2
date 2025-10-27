package com.google.common.collect;

import java.util.NoSuchElementException;

/* loaded from: classes.dex */
abstract class a<E> extends t0<E> {

    /* renamed from: g, reason: collision with root package name */
    private final int f10366g;

    /* renamed from: h, reason: collision with root package name */
    private int f10367h;

    protected a(int i8, int i9) {
        s2.j.k(i9, i8);
        this.f10366g = i8;
        this.f10367h = i9;
    }

    protected abstract E a(int i8);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f10367h < this.f10366g;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f10367h > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final E next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i8 = this.f10367h;
        this.f10367h = i8 + 1;
        return a(i8);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f10367h;
    }

    @Override // java.util.ListIterator
    public final E previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i8 = this.f10367h - 1;
        this.f10367h = i8;
        return a(i8);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f10367h - 1;
    }
}
