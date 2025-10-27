package x7;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.a0;
import okhttp3.c0;
import x7.f;

/* loaded from: classes.dex */
final class a extends f.a {

    /* renamed from: a, reason: collision with root package name */
    private boolean f18756a = true;

    /* renamed from: x7.a$a, reason: collision with other inner class name */
    static final class C0228a implements x7.f<c0, c0> {

        /* renamed from: a, reason: collision with root package name */
        static final C0228a f18757a = new C0228a();

        C0228a() {
        }

        @Override // x7.f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public c0 a(c0 c0Var) throws IOException {
            try {
                return w.a(c0Var);
            } finally {
                c0Var.close();
            }
        }
    }

    static final class b implements x7.f<a0, a0> {

        /* renamed from: a, reason: collision with root package name */
        static final b f18758a = new b();

        b() {
        }

        @Override // x7.f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public a0 a(a0 a0Var) {
            return a0Var;
        }
    }

    static final class c implements x7.f<c0, c0> {

        /* renamed from: a, reason: collision with root package name */
        static final c f18759a = new c();

        c() {
        }

        @Override // x7.f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public c0 a(c0 c0Var) {
            return c0Var;
        }
    }

    static final class d implements x7.f<Object, String> {

        /* renamed from: a, reason: collision with root package name */
        static final d f18760a = new d();

        d() {
        }

        @Override // x7.f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public String a(Object obj) {
            return obj.toString();
        }
    }

    static final class e implements x7.f<c0, k6.r> {

        /* renamed from: a, reason: collision with root package name */
        static final e f18761a = new e();

        e() {
        }

        @Override // x7.f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public k6.r a(c0 c0Var) {
            c0Var.close();
            return k6.r.f14034a;
        }
    }

    static final class f implements x7.f<c0, Void> {

        /* renamed from: a, reason: collision with root package name */
        static final f f18762a = new f();

        f() {
        }

        @Override // x7.f
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(c0 c0Var) {
            c0Var.close();
            return null;
        }
    }

    a() {
    }

    @Override // x7.f.a
    public x7.f<?, a0> c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, s sVar) {
        if (a0.class.isAssignableFrom(w.i(type))) {
            return b.f18758a;
        }
        return null;
    }

    @Override // x7.f.a
    public x7.f<c0, ?> d(Type type, Annotation[] annotationArr, s sVar) {
        if (type == c0.class) {
            return w.m(annotationArr, z7.w.class) ? c.f18759a : C0228a.f18757a;
        }
        if (type == Void.class) {
            return f.f18762a;
        }
        if (!this.f18756a || type != k6.r.class) {
            return null;
        }
        try {
            return e.f18761a;
        } catch (NoClassDefFoundError unused) {
            this.f18756a = false;
            return null;
        }
    }
}
