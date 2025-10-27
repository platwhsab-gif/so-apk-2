package com.google.common.collect;

import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public abstract class b<T> extends s0<T> {

    /* renamed from: g, reason: collision with root package name */
    private EnumC0077b f10368g = EnumC0077b.NOT_READY;

    /* renamed from: h, reason: collision with root package name */
    private T f10369h;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10370a;

        static {
            int[] iArr = new int[EnumC0077b.values().length];
            f10370a = iArr;
            try {
                iArr[EnumC0077b.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10370a[EnumC0077b.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: com.google.common.collect.b$b, reason: collision with other inner class name */
    private enum EnumC0077b {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    protected b() {
    }

    private boolean c() {
        this.f10368g = EnumC0077b.FAILED;
        this.f10369h = a();
        if (this.f10368g == EnumC0077b.DONE) {
            return false;
        }
        this.f10368g = EnumC0077b.READY;
        return true;
    }

    protected abstract T a();

    protected final T b() {
        this.f10368g = EnumC0077b.DONE;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        s2.j.n(this.f10368g != EnumC0077b.FAILED);
        int i8 = a.f10370a[this.f10368g.ordinal()];
        if (i8 == 1) {
            return false;
        }
        if (i8 != 2) {
            return c();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f10368g = EnumC0077b.NOT_READY;
        T t8 = (T) f0.a(this.f10369h);
        this.f10369h = null;
        return t8;
    }
}
