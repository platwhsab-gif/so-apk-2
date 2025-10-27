package v7;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class i extends t {

    /* renamed from: e, reason: collision with root package name */
    private t f17957e;

    public i(t tVar) {
        if (tVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.f17957e = tVar;
    }

    @Override // v7.t
    public t a() {
        return this.f17957e.a();
    }

    @Override // v7.t
    public t b() {
        return this.f17957e.b();
    }

    @Override // v7.t
    public long c() {
        return this.f17957e.c();
    }

    @Override // v7.t
    public t d(long j8) {
        return this.f17957e.d(j8);
    }

    @Override // v7.t
    public boolean e() {
        return this.f17957e.e();
    }

    @Override // v7.t
    public void f() throws IOException {
        this.f17957e.f();
    }

    @Override // v7.t
    public t g(long j8, TimeUnit timeUnit) {
        return this.f17957e.g(j8, timeUnit);
    }

    public final t i() {
        return this.f17957e;
    }

    public final i j(t tVar) {
        if (tVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.f17957e = tVar;
        return this;
    }
}
