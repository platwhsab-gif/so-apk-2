package v7;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class t {

    /* renamed from: d, reason: collision with root package name */
    public static final t f17991d = new a();

    /* renamed from: a, reason: collision with root package name */
    private boolean f17992a;

    /* renamed from: b, reason: collision with root package name */
    private long f17993b;

    /* renamed from: c, reason: collision with root package name */
    private long f17994c;

    final class a extends t {
        a() {
        }

        @Override // v7.t
        public t d(long j8) {
            return this;
        }

        @Override // v7.t
        public void f() throws IOException {
        }

        @Override // v7.t
        public t g(long j8, TimeUnit timeUnit) {
            return this;
        }
    }

    public t a() {
        this.f17992a = false;
        return this;
    }

    public t b() {
        this.f17994c = 0L;
        return this;
    }

    public long c() {
        if (this.f17992a) {
            return this.f17993b;
        }
        throw new IllegalStateException("No deadline");
    }

    public t d(long j8) {
        this.f17992a = true;
        this.f17993b = j8;
        return this;
    }

    public boolean e() {
        return this.f17992a;
    }

    public void f() throws IOException {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
        if (this.f17992a && this.f17993b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public t g(long j8, TimeUnit timeUnit) {
        if (j8 >= 0) {
            if (timeUnit == null) {
                throw new IllegalArgumentException("unit == null");
            }
            this.f17994c = timeUnit.toNanos(j8);
            return this;
        }
        throw new IllegalArgumentException("timeout < 0: " + j8);
    }

    public long h() {
        return this.f17994c;
    }
}
