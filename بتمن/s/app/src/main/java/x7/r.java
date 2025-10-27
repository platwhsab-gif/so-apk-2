package x7;

import okhttp3.b0;
import okhttp3.c0;

/* loaded from: classes.dex */
public final class r<T> {

    /* renamed from: a, reason: collision with root package name */
    private final b0 f18925a;

    /* renamed from: b, reason: collision with root package name */
    private final T f18926b;

    /* renamed from: c, reason: collision with root package name */
    private final c0 f18927c;

    private r(b0 b0Var, T t8, c0 c0Var) {
        this.f18925a = b0Var;
        this.f18926b = t8;
        this.f18927c = c0Var;
    }

    public static <T> r<T> c(c0 c0Var, b0 b0Var) {
        w.b(c0Var, "body == null");
        w.b(b0Var, "rawResponse == null");
        if (b0Var.r()) {
            throw new IllegalArgumentException("rawResponse should not be successful response");
        }
        return new r<>(b0Var, null, c0Var);
    }

    public static <T> r<T> g(T t8, b0 b0Var) {
        w.b(b0Var, "rawResponse == null");
        if (b0Var.r()) {
            return new r<>(b0Var, t8, null);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }

    public T a() {
        return this.f18926b;
    }

    public int b() {
        return this.f18925a.e();
    }

    public c0 d() {
        return this.f18927c;
    }

    public boolean e() {
        return this.f18925a.r();
    }

    public String f() {
        return this.f18925a.t();
    }

    public String toString() {
        return this.f18925a.toString();
    }
}
