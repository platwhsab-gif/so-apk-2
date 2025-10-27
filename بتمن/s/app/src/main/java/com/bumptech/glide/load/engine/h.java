package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.bumptech.glide.load.engine.g;
import com.bumptech.glide.load.engine.l;
import com.bumptech.glide.request.ResourceCallback;
import com.bumptech.glide.util.Executors;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.pool.FactoryPools;
import com.bumptech.glide.util.pool.StateVerifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
class h<R> implements g.b<R>, FactoryPools.Poolable {
    private static final c F = new c();
    private boolean A;
    l<?> B;
    private g<R> C;
    private volatile boolean D;
    private boolean E;

    /* renamed from: g, reason: collision with root package name */
    final e f3652g;

    /* renamed from: h, reason: collision with root package name */
    private final StateVerifier f3653h;

    /* renamed from: i, reason: collision with root package name */
    private final l.a f3654i;

    /* renamed from: j, reason: collision with root package name */
    private final w.e<h<?>> f3655j;

    /* renamed from: k, reason: collision with root package name */
    private final c f3656k;

    /* renamed from: l, reason: collision with root package name */
    private final i f3657l;

    /* renamed from: m, reason: collision with root package name */
    private final GlideExecutor f3658m;

    /* renamed from: n, reason: collision with root package name */
    private final GlideExecutor f3659n;

    /* renamed from: o, reason: collision with root package name */
    private final GlideExecutor f3660o;

    /* renamed from: p, reason: collision with root package name */
    private final GlideExecutor f3661p;

    /* renamed from: q, reason: collision with root package name */
    private final AtomicInteger f3662q;

    /* renamed from: r, reason: collision with root package name */
    private Key f3663r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f3664s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f3665t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f3666u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f3667v;

    /* renamed from: w, reason: collision with root package name */
    private Resource<?> f3668w;

    /* renamed from: x, reason: collision with root package name */
    DataSource f3669x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f3670y;

    /* renamed from: z, reason: collision with root package name */
    GlideException f3671z;

    private class a implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        private final ResourceCallback f3672g;

        a(ResourceCallback resourceCallback) {
            this.f3672g = resourceCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f3672g.g()) {
                synchronized (h.this) {
                    if (h.this.f3652g.b(this.f3672g)) {
                        h.this.e(this.f3672g);
                    }
                    h.this.i();
                }
            }
        }
    }

    private class b implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        private final ResourceCallback f3674g;

        b(ResourceCallback resourceCallback) {
            this.f3674g = resourceCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f3674g.g()) {
                synchronized (h.this) {
                    if (h.this.f3652g.b(this.f3674g)) {
                        h.this.B.a();
                        h.this.f(this.f3674g);
                        h.this.r(this.f3674g);
                    }
                    h.this.i();
                }
            }
        }
    }

    static class c {
        c() {
        }

        public <R> l<R> a(Resource<R> resource, boolean z8, Key key, l.a aVar) {
            return new l<>(resource, z8, true, key, aVar);
        }
    }

    static final class d {

        /* renamed from: a, reason: collision with root package name */
        final ResourceCallback f3676a;

        /* renamed from: b, reason: collision with root package name */
        final Executor f3677b;

        d(ResourceCallback resourceCallback, Executor executor) {
            this.f3676a = resourceCallback;
            this.f3677b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.f3676a.equals(((d) obj).f3676a);
            }
            return false;
        }

        public int hashCode() {
            return this.f3676a.hashCode();
        }
    }

    static final class e implements Iterable<d> {

        /* renamed from: g, reason: collision with root package name */
        private final List<d> f3678g;

        e() {
            this(new ArrayList(2));
        }

        e(List<d> list) {
            this.f3678g = list;
        }

        private static d d(ResourceCallback resourceCallback) {
            return new d(resourceCallback, Executors.a());
        }

        void a(ResourceCallback resourceCallback, Executor executor) {
            this.f3678g.add(new d(resourceCallback, executor));
        }

        boolean b(ResourceCallback resourceCallback) {
            return this.f3678g.contains(d(resourceCallback));
        }

        e c() {
            return new e(new ArrayList(this.f3678g));
        }

        void clear() {
            this.f3678g.clear();
        }

        void e(ResourceCallback resourceCallback) {
            this.f3678g.remove(d(resourceCallback));
        }

        boolean isEmpty() {
            return this.f3678g.isEmpty();
        }

        @Override // java.lang.Iterable
        public Iterator<d> iterator() {
            return this.f3678g.iterator();
        }

        int size() {
            return this.f3678g.size();
        }
    }

    h(GlideExecutor glideExecutor, GlideExecutor glideExecutor2, GlideExecutor glideExecutor3, GlideExecutor glideExecutor4, i iVar, l.a aVar, w.e<h<?>> eVar) {
        this(glideExecutor, glideExecutor2, glideExecutor3, glideExecutor4, iVar, aVar, eVar, F);
    }

    h(GlideExecutor glideExecutor, GlideExecutor glideExecutor2, GlideExecutor glideExecutor3, GlideExecutor glideExecutor4, i iVar, l.a aVar, w.e<h<?>> eVar, c cVar) {
        this.f3652g = new e();
        this.f3653h = StateVerifier.a();
        this.f3662q = new AtomicInteger();
        this.f3658m = glideExecutor;
        this.f3659n = glideExecutor2;
        this.f3660o = glideExecutor3;
        this.f3661p = glideExecutor4;
        this.f3657l = iVar;
        this.f3654i = aVar;
        this.f3655j = eVar;
        this.f3656k = cVar;
    }

    private GlideExecutor j() {
        return this.f3665t ? this.f3660o : this.f3666u ? this.f3661p : this.f3659n;
    }

    private boolean m() {
        return this.A || this.f3670y || this.D;
    }

    private synchronized void q() {
        if (this.f3663r == null) {
            throw new IllegalArgumentException();
        }
        this.f3652g.clear();
        this.f3663r = null;
        this.B = null;
        this.f3668w = null;
        this.A = false;
        this.D = false;
        this.f3670y = false;
        this.E = false;
        this.C.C(false);
        this.C = null;
        this.f3671z = null;
        this.f3669x = null;
        this.f3655j.a(this);
    }

    @Override // com.bumptech.glide.load.engine.g.b
    public void a(GlideException glideException) {
        synchronized (this) {
            this.f3671z = glideException;
        }
        n();
    }

    synchronized void b(ResourceCallback resourceCallback, Executor executor) {
        Runnable aVar;
        this.f3653h.c();
        this.f3652g.a(resourceCallback, executor);
        boolean z8 = true;
        if (this.f3670y) {
            k(1);
            aVar = new b(resourceCallback);
        } else if (this.A) {
            k(1);
            aVar = new a(resourceCallback);
        } else {
            if (this.D) {
                z8 = false;
            }
            Preconditions.a(z8, "Cannot add callbacks to a cancelled EngineJob");
        }
        executor.execute(aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.load.engine.g.b
    public void c(Resource<R> resource, DataSource dataSource, boolean z8) {
        synchronized (this) {
            this.f3668w = resource;
            this.f3669x = dataSource;
            this.E = z8;
        }
        o();
    }

    @Override // com.bumptech.glide.load.engine.g.b
    public void d(g<?> gVar) {
        j().execute(gVar);
    }

    void e(ResourceCallback resourceCallback) {
        try {
            resourceCallback.a(this.f3671z);
        } catch (Throwable th) {
            throw new com.bumptech.glide.load.engine.b(th);
        }
    }

    void f(ResourceCallback resourceCallback) {
        try {
            resourceCallback.c(this.B, this.f3669x, this.E);
        } catch (Throwable th) {
            throw new com.bumptech.glide.load.engine.b(th);
        }
    }

    void g() {
        if (m()) {
            return;
        }
        this.D = true;
        this.C.j();
        this.f3657l.c(this, this.f3663r);
    }

    @Override // com.bumptech.glide.util.pool.FactoryPools.Poolable
    public StateVerifier h() {
        return this.f3653h;
    }

    void i() {
        l<?> lVar;
        synchronized (this) {
            this.f3653h.c();
            Preconditions.a(m(), "Not yet complete!");
            int iDecrementAndGet = this.f3662q.decrementAndGet();
            Preconditions.a(iDecrementAndGet >= 0, "Can't decrement below 0");
            if (iDecrementAndGet == 0) {
                lVar = this.B;
                q();
            } else {
                lVar = null;
            }
        }
        if (lVar != null) {
            lVar.g();
        }
    }

    synchronized void k(int i8) {
        l<?> lVar;
        Preconditions.a(m(), "Not yet complete!");
        if (this.f3662q.getAndAdd(i8) == 0 && (lVar = this.B) != null) {
            lVar.a();
        }
    }

    synchronized h<R> l(Key key, boolean z8, boolean z9, boolean z10, boolean z11) {
        this.f3663r = key;
        this.f3664s = z8;
        this.f3665t = z9;
        this.f3666u = z10;
        this.f3667v = z11;
        return this;
    }

    void n() {
        synchronized (this) {
            this.f3653h.c();
            if (this.D) {
                q();
                return;
            }
            if (this.f3652g.isEmpty()) {
                throw new IllegalStateException("Received an exception without any callbacks to notify");
            }
            if (this.A) {
                throw new IllegalStateException("Already failed once");
            }
            this.A = true;
            Key key = this.f3663r;
            e eVarC = this.f3652g.c();
            k(eVarC.size() + 1);
            this.f3657l.b(this, key, null);
            Iterator<d> it = eVarC.iterator();
            while (it.hasNext()) {
                d next = it.next();
                next.f3677b.execute(new a(next.f3676a));
            }
            i();
        }
    }

    void o() {
        synchronized (this) {
            this.f3653h.c();
            if (this.D) {
                this.f3668w.b();
                q();
                return;
            }
            if (this.f3652g.isEmpty()) {
                throw new IllegalStateException("Received a resource without any callbacks to notify");
            }
            if (this.f3670y) {
                throw new IllegalStateException("Already have resource");
            }
            this.B = this.f3656k.a(this.f3668w, this.f3664s, this.f3663r, this.f3654i);
            this.f3670y = true;
            e eVarC = this.f3652g.c();
            k(eVarC.size() + 1);
            this.f3657l.b(this, this.f3663r, this.B);
            Iterator<d> it = eVarC.iterator();
            while (it.hasNext()) {
                d next = it.next();
                next.f3677b.execute(new b(next.f3676a));
            }
            i();
        }
    }

    boolean p() {
        return this.f3667v;
    }

    synchronized void r(ResourceCallback resourceCallback) {
        this.f3653h.c();
        this.f3652g.e(resourceCallback);
        if (this.f3652g.isEmpty()) {
            g();
            if ((this.f3670y || this.A) && this.f3662q.get() == 0) {
                q();
            }
        }
    }

    public synchronized void s(g<R> gVar) {
        this.C = gVar;
        (gVar.I() ? this.f3658m : j()).execute(gVar);
    }
}
