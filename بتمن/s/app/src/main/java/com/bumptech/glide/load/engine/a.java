package com.bumptech.glide.load.engine;

import android.os.Process;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.l;
import com.bumptech.glide.util.Preconditions;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* loaded from: classes.dex */
final class a {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f3477a;

    /* renamed from: b, reason: collision with root package name */
    private final Executor f3478b;

    /* renamed from: c, reason: collision with root package name */
    final Map<Key, d> f3479c;

    /* renamed from: d, reason: collision with root package name */
    private final ReferenceQueue<l<?>> f3480d;

    /* renamed from: e, reason: collision with root package name */
    private l.a f3481e;

    /* renamed from: f, reason: collision with root package name */
    private volatile boolean f3482f;

    /* renamed from: g, reason: collision with root package name */
    private volatile c f3483g;

    /* renamed from: com.bumptech.glide.load.engine.a$a, reason: collision with other inner class name */
    class ThreadFactoryC0056a implements ThreadFactory {

        /* renamed from: com.bumptech.glide.load.engine.a$a$a, reason: collision with other inner class name */
        class RunnableC0057a implements Runnable {

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ Runnable f3484g;

            RunnableC0057a(Runnable runnable) {
                this.f3484g = runnable;
            }

            @Override // java.lang.Runnable
            public void run() throws SecurityException, IllegalArgumentException {
                Process.setThreadPriority(10);
                this.f3484g.run();
            }
        }

        ThreadFactoryC0056a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(new RunnableC0057a(runnable), "glide-active-resources");
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.b();
        }
    }

    interface c {
        void a();
    }

    static final class d extends WeakReference<l<?>> {

        /* renamed from: a, reason: collision with root package name */
        final Key f3487a;

        /* renamed from: b, reason: collision with root package name */
        final boolean f3488b;

        /* renamed from: c, reason: collision with root package name */
        Resource<?> f3489c;

        d(Key key, l<?> lVar, ReferenceQueue<? super l<?>> referenceQueue, boolean z8) {
            super(lVar, referenceQueue);
            this.f3487a = (Key) Preconditions.d(key);
            this.f3489c = (lVar.f() && z8) ? (Resource) Preconditions.d(lVar.e()) : null;
            this.f3488b = lVar.f();
        }

        void a() {
            this.f3489c = null;
            clear();
        }
    }

    a(boolean z8) {
        this(z8, Executors.newSingleThreadExecutor(new ThreadFactoryC0056a()));
    }

    a(boolean z8, Executor executor) {
        this.f3479c = new HashMap();
        this.f3480d = new ReferenceQueue<>();
        this.f3477a = z8;
        this.f3478b = executor;
        executor.execute(new b());
    }

    synchronized void a(Key key, l<?> lVar) {
        d dVarPut = this.f3479c.put(key, new d(key, lVar, this.f3480d, this.f3477a));
        if (dVarPut != null) {
            dVarPut.a();
        }
    }

    void b() {
        while (!this.f3482f) {
            try {
                c((d) this.f3480d.remove());
                c cVar = this.f3483g;
                if (cVar != null) {
                    cVar.a();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    void c(d dVar) {
        Resource<?> resource;
        synchronized (this) {
            this.f3479c.remove(dVar.f3487a);
            if (dVar.f3488b && (resource = dVar.f3489c) != null) {
                this.f3481e.d(dVar.f3487a, new l<>(resource, true, false, dVar.f3487a, this.f3481e));
            }
        }
    }

    synchronized void d(Key key) {
        d dVarRemove = this.f3479c.remove(key);
        if (dVarRemove != null) {
            dVarRemove.a();
        }
    }

    synchronized l<?> e(Key key) {
        d dVar = this.f3479c.get(key);
        if (dVar == null) {
            return null;
        }
        l<?> lVar = dVar.get();
        if (lVar == null) {
            c(dVar);
        }
        return lVar;
    }

    void f(l.a aVar) {
        synchronized (aVar) {
            synchronized (this) {
                this.f3481e = aVar;
            }
        }
    }
}
