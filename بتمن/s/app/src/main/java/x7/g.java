package x7;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;
import okhttp3.z;
import x7.c;

/* loaded from: classes.dex */
final class g extends c.a {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f18774a;

    class a implements c<Object, x7.b<?>> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Type f18775a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Executor f18776b;

        a(Type type, Executor executor) {
            this.f18775a = type;
            this.f18776b = executor;
        }

        @Override // x7.c
        public Type a() {
            return this.f18775a;
        }

        @Override // x7.c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public x7.b<Object> b(x7.b<Object> bVar) {
            Executor executor = this.f18776b;
            return executor == null ? bVar : new b(executor, bVar);
        }
    }

    static final class b<T> implements x7.b<T> {

        /* renamed from: g, reason: collision with root package name */
        final Executor f18778g;

        /* renamed from: h, reason: collision with root package name */
        final x7.b<T> f18779h;

        class a implements d<T> {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ d f18780a;

            /* renamed from: x7.g$b$a$a, reason: collision with other inner class name */
            class RunnableC0231a implements Runnable {

                /* renamed from: g, reason: collision with root package name */
                final /* synthetic */ r f18782g;

                RunnableC0231a(r rVar) {
                    this.f18782g = rVar;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (b.this.f18779h.b()) {
                        a aVar = a.this;
                        aVar.f18780a.b(b.this, new IOException("Canceled"));
                    } else {
                        a aVar2 = a.this;
                        aVar2.f18780a.a(b.this, this.f18782g);
                    }
                }
            }

            /* renamed from: x7.g$b$a$b, reason: collision with other inner class name */
            class RunnableC0232b implements Runnable {

                /* renamed from: g, reason: collision with root package name */
                final /* synthetic */ Throwable f18784g;

                RunnableC0232b(Throwable th) {
                    this.f18784g = th;
                }

                @Override // java.lang.Runnable
                public void run() {
                    a aVar = a.this;
                    aVar.f18780a.b(b.this, this.f18784g);
                }
            }

            a(d dVar) {
                this.f18780a = dVar;
            }

            @Override // x7.d
            public void a(x7.b<T> bVar, r<T> rVar) {
                b.this.f18778g.execute(new RunnableC0231a(rVar));
            }

            @Override // x7.d
            public void b(x7.b<T> bVar, Throwable th) {
                b.this.f18778g.execute(new RunnableC0232b(th));
            }
        }

        b(Executor executor, x7.b<T> bVar) {
            this.f18778g = executor;
            this.f18779h = bVar;
        }

        @Override // x7.b
        public z a() {
            return this.f18779h.a();
        }

        @Override // x7.b
        public boolean b() {
            return this.f18779h.b();
        }

        @Override // x7.b
        public void cancel() {
            this.f18779h.cancel();
        }

        @Override // x7.b
        public r<T> e() throws IOException {
            return this.f18779h.e();
        }

        @Override // x7.b
        public void r(d<T> dVar) {
            w.b(dVar, "callback == null");
            this.f18779h.r(new a(dVar));
        }

        @Override // x7.b
        /* renamed from: y, reason: merged with bridge method [inline-methods] */
        public x7.b<T> clone() {
            return new b(this.f18778g, this.f18779h.clone());
        }
    }

    g(Executor executor) {
        this.f18774a = executor;
    }

    @Override // x7.c.a
    public c<?, ?> a(Type type, Annotation[] annotationArr, s sVar) {
        if (c.a.c(type) != x7.b.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            return new a(w.h(0, (ParameterizedType) type), w.m(annotationArr, u.class) ? null : this.f18774a);
        }
        throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
    }
}
