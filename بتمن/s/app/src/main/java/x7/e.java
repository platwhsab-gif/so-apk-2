package x7;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import x7.c;

@IgnoreJRERequirement
/* loaded from: classes.dex */
final class e extends c.a {

    /* renamed from: a, reason: collision with root package name */
    static final c.a f18763a = new e();

    @IgnoreJRERequirement
    private static final class a<R> implements c<R, CompletableFuture<R>> {

        /* renamed from: a, reason: collision with root package name */
        private final Type f18764a;

        /* renamed from: x7.e$a$a, reason: collision with other inner class name */
        class C0229a extends CompletableFuture<R> {

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ x7.b f18765g;

            C0229a(x7.b bVar) {
                this.f18765g = bVar;
            }

            @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
            public boolean cancel(boolean z8) {
                if (z8) {
                    this.f18765g.cancel();
                }
                return super.cancel(z8);
            }
        }

        class b implements d<R> {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ CompletableFuture f18767a;

            b(CompletableFuture completableFuture) {
                this.f18767a = completableFuture;
            }

            @Override // x7.d
            public void a(x7.b<R> bVar, r<R> rVar) {
                if (rVar.e()) {
                    this.f18767a.complete(rVar.a());
                } else {
                    this.f18767a.completeExceptionally(new h(rVar));
                }
            }

            @Override // x7.d
            public void b(x7.b<R> bVar, Throwable th) {
                this.f18767a.completeExceptionally(th);
            }
        }

        a(Type type) {
            this.f18764a = type;
        }

        @Override // x7.c
        public Type a() {
            return this.f18764a;
        }

        @Override // x7.c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CompletableFuture<R> b(x7.b<R> bVar) {
            C0229a c0229a = new C0229a(bVar);
            bVar.r(new b(c0229a));
            return c0229a;
        }
    }

    @IgnoreJRERequirement
    private static final class b<R> implements c<R, CompletableFuture<r<R>>> {

        /* renamed from: a, reason: collision with root package name */
        private final Type f18769a;

        class a extends CompletableFuture<r<R>> {

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ x7.b f18770g;

            a(x7.b bVar) {
                this.f18770g = bVar;
            }

            @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
            public boolean cancel(boolean z8) {
                if (z8) {
                    this.f18770g.cancel();
                }
                return super.cancel(z8);
            }
        }

        /* renamed from: x7.e$b$b, reason: collision with other inner class name */
        class C0230b implements d<R> {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ CompletableFuture f18772a;

            C0230b(CompletableFuture completableFuture) {
                this.f18772a = completableFuture;
            }

            @Override // x7.d
            public void a(x7.b<R> bVar, r<R> rVar) {
                this.f18772a.complete(rVar);
            }

            @Override // x7.d
            public void b(x7.b<R> bVar, Throwable th) {
                this.f18772a.completeExceptionally(th);
            }
        }

        b(Type type) {
            this.f18769a = type;
        }

        @Override // x7.c
        public Type a() {
            return this.f18769a;
        }

        @Override // x7.c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CompletableFuture<r<R>> b(x7.b<R> bVar) {
            a aVar = new a(bVar);
            bVar.r(new C0230b(aVar));
            return aVar;
        }
    }

    e() {
    }

    @Override // x7.c.a
    public c<?, ?> a(Type type, Annotation[] annotationArr, s sVar) {
        if (c.a.c(type) != CompletableFuture.class) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
        }
        Type typeB = c.a.b(0, (ParameterizedType) type);
        if (c.a.c(typeB) != r.class) {
            return new a(typeB);
        }
        if (typeB instanceof ParameterizedType) {
            return new b(c.a.b(0, (ParameterizedType) typeB));
        }
        throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
    }
}
