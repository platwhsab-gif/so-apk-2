package w1;

import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public abstract class b implements o {

    /* renamed from: b, reason: collision with root package name */
    private final long f18232b;

    /* renamed from: c, reason: collision with root package name */
    private final long f18233c;

    /* renamed from: d, reason: collision with root package name */
    private long f18234d;

    public b(long j8, long j9) {
        this.f18232b = j8;
        this.f18233c = j9;
        f();
    }

    protected final void c() {
        long j8 = this.f18234d;
        if (j8 < this.f18232b || j8 > this.f18233c) {
            throw new NoSuchElementException();
        }
    }

    protected final long d() {
        return this.f18234d;
    }

    public boolean e() {
        return this.f18234d > this.f18233c;
    }

    public void f() {
        this.f18234d = this.f18232b - 1;
    }

    @Override // w1.o
    public boolean next() {
        this.f18234d++;
        return !e();
    }
}
