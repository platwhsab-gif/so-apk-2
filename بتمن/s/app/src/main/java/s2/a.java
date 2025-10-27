package s2;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
abstract class a<T> implements Iterator<T> {

    /* renamed from: g, reason: collision with root package name */
    private b f16422g = b.NOT_READY;

    /* renamed from: h, reason: collision with root package name */
    private T f16423h;

    /* renamed from: s2.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0196a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16424a;

        static {
            int[] iArr = new int[b.values().length];
            f16424a = iArr;
            try {
                iArr[b.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16424a[b.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private enum b {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    protected a() {
    }

    private boolean c() {
        this.f16422g = b.FAILED;
        this.f16423h = a();
        if (this.f16422g == b.DONE) {
            return false;
        }
        this.f16422g = b.READY;
        return true;
    }

    protected abstract T a();

    protected final T b() {
        this.f16422g = b.DONE;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        j.n(this.f16422g != b.FAILED);
        int i8 = C0196a.f16424a[this.f16422g.ordinal()];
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
        this.f16422g = b.NOT_READY;
        T t8 = (T) h.a(this.f16423h);
        this.f16423h = null;
        return t8;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
