package com.google.android.gms.internal.common;

import java.util.NoSuchElementException;

/* loaded from: classes.dex */
abstract class g<E> extends zzak<E> {

    /* renamed from: g, reason: collision with root package name */
    private final int f10104g;

    /* renamed from: h, reason: collision with root package name */
    private int f10105h;

    protected g(int i8, int i9) {
        zzs.b(i9, i8, "index");
        this.f10104g = i8;
        this.f10105h = i9;
    }

    protected abstract E a(int i8);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f10105h < this.f10104g;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f10105h > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final E next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i8 = this.f10105h;
        this.f10105h = i8 + 1;
        return a(i8);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f10105h;
    }

    @Override // java.util.ListIterator
    public final E previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i8 = this.f10105h - 1;
        this.f10105h = i8;
        return a(i8);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f10105h - 1;
    }
}
