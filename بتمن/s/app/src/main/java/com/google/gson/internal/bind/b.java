package com.google.gson.internal.bind;

import com.google.gson.i;
import com.google.gson.l;
import com.google.gson.n;
import com.google.gson.o;
import com.google.gson.q;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class b extends j3.c {

    /* renamed from: u, reason: collision with root package name */
    private static final Writer f10743u = new a();

    /* renamed from: v, reason: collision with root package name */
    private static final q f10744v = new q("closed");

    /* renamed from: r, reason: collision with root package name */
    private final List<l> f10745r;

    /* renamed from: s, reason: collision with root package name */
    private String f10746s;

    /* renamed from: t, reason: collision with root package name */
    private l f10747t;

    class a extends Writer {
        a() {
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i8, int i9) {
            throw new AssertionError();
        }
    }

    public b() {
        super(f10743u);
        this.f10745r = new ArrayList();
        this.f10747t = n.f10751a;
    }

    private l g0() {
        return this.f10745r.get(r0.size() - 1);
    }

    private void h0(l lVar) {
        if (this.f10746s != null) {
            if (!lVar.g() || r()) {
                ((o) g0()).k(this.f10746s, lVar);
            }
            this.f10746s = null;
            return;
        }
        if (this.f10745r.isEmpty()) {
            this.f10747t = lVar;
            return;
        }
        l lVarG0 = g0();
        if (!(lVarG0 instanceof i)) {
            throw new IllegalStateException();
        }
        ((i) lVarG0).k(lVar);
    }

    @Override // j3.c
    public j3.c F() throws IOException {
        h0(n.f10751a);
        return this;
    }

    @Override // j3.c
    public j3.c Z(long j8) throws IOException {
        h0(new q(Long.valueOf(j8)));
        return this;
    }

    @Override // j3.c
    public j3.c a0(Boolean bool) throws IOException {
        if (bool == null) {
            return F();
        }
        h0(new q(bool));
        return this;
    }

    @Override // j3.c
    public j3.c b0(Number number) throws IOException {
        if (number == null) {
            return F();
        }
        if (!u()) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        h0(new q(number));
        return this;
    }

    @Override // j3.c
    public j3.c c0(String str) throws IOException {
        if (str == null) {
            return F();
        }
        h0(new q(str));
        return this;
    }

    @Override // j3.c, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f10745r.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        this.f10745r.add(f10744v);
    }

    @Override // j3.c
    public j3.c d0(boolean z8) throws IOException {
        h0(new q(Boolean.valueOf(z8)));
        return this;
    }

    @Override // j3.c
    public j3.c e() throws IOException {
        i iVar = new i();
        h0(iVar);
        this.f10745r.add(iVar);
        return this;
    }

    @Override // j3.c
    public j3.c f() throws IOException {
        o oVar = new o();
        h0(oVar);
        this.f10745r.add(oVar);
        return this;
    }

    public l f0() {
        if (this.f10745r.isEmpty()) {
            return this.f10747t;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.f10745r);
    }

    @Override // j3.c, java.io.Flushable
    public void flush() throws IOException {
    }

    @Override // j3.c
    public j3.c l() throws IOException {
        if (this.f10745r.isEmpty() || this.f10746s != null) {
            throw new IllegalStateException();
        }
        if (!(g0() instanceof i)) {
            throw new IllegalStateException();
        }
        this.f10745r.remove(r0.size() - 1);
        return this;
    }

    @Override // j3.c
    public j3.c o() throws IOException {
        if (this.f10745r.isEmpty() || this.f10746s != null) {
            throw new IllegalStateException();
        }
        if (!(g0() instanceof o)) {
            throw new IllegalStateException();
        }
        this.f10745r.remove(r0.size() - 1);
        return this;
    }

    @Override // j3.c
    public j3.c y(String str) throws IOException {
        if (this.f10745r.isEmpty() || this.f10746s != null) {
            throw new IllegalStateException();
        }
        if (!(g0() instanceof o)) {
            throw new IllegalStateException();
        }
        this.f10746s = str;
        return this;
    }
}
