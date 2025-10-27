package com.evernote.android.job;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.os.PowerManager;
import android.util.LruCache;
import android.util.SparseArray;
import com.evernote.android.job.b;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
class g {

    /* renamed from: e, reason: collision with root package name */
    private static final o0.d f4318e = new o0.d("JobExecutor");

    /* renamed from: f, reason: collision with root package name */
    private static final long f4319f = TimeUnit.MINUTES.toMillis(3);

    /* renamed from: a, reason: collision with root package name */
    private final SparseArray<com.evernote.android.job.b> f4320a = new SparseArray<>();

    /* renamed from: b, reason: collision with root package name */
    private final LruCache<Integer, WeakReference<com.evernote.android.job.b>> f4321b = new LruCache<>(20);

    /* renamed from: c, reason: collision with root package name */
    private final SparseArray<b.c> f4322c = new SparseArray<>();

    /* renamed from: d, reason: collision with root package name */
    private final Set<l> f4323d = new HashSet();

    private final class b implements Callable<b.c> {

        /* renamed from: a, reason: collision with root package name */
        private final com.evernote.android.job.b f4324a;

        /* renamed from: b, reason: collision with root package name */
        private final PowerManager.WakeLock f4325b;

        private b(com.evernote.android.job.b bVar) {
            this.f4324a = bVar;
            this.f4325b = o.a(bVar.c(), "JobExecutor", g.f4319f);
        }

        private void b(com.evernote.android.job.b bVar, b.c cVar) {
            l lVarB = this.f4324a.e().b();
            boolean z8 = false;
            boolean z9 = true;
            if (!lVarB.w() && b.c.RESCHEDULE.equals(cVar) && !bVar.g()) {
                lVarB = lVarB.G(true, true);
                this.f4324a.p(lVarB.m());
            } else if (!lVarB.w()) {
                z9 = false;
            } else if (!b.c.SUCCESS.equals(cVar)) {
                z8 = true;
            }
            if (bVar.g()) {
                return;
            }
            if (z8 || z9) {
                lVarB.M(z8, z9);
            }
        }

        private b.c c() {
            try {
                b.c cVarR = this.f4324a.r();
                g.f4318e.i("Finished %s", this.f4324a);
                b(this.f4324a, cVarR);
                return cVarR;
            } catch (Throwable th) {
                g.f4318e.g(th, "Crashed %s", this.f4324a);
                return this.f4324a.f();
            }
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public b.c call() throws Exception {
            try {
                o.b(this.f4324a.c(), this.f4325b, g.f4319f);
                b.c cVarC = c();
                g.this.i(this.f4324a);
                PowerManager.WakeLock wakeLock = this.f4325b;
                if (wakeLock == null || !wakeLock.isHeld()) {
                    g.f4318e.l("Wake lock was not held after job %s was done. The job took too long to complete. This could have unintended side effects on your app.", this.f4324a);
                }
                o.d(this.f4325b);
                return cVarC;
            } catch (Throwable th) {
                g.this.i(this.f4324a);
                PowerManager.WakeLock wakeLock2 = this.f4325b;
                if (wakeLock2 == null || !wakeLock2.isHeld()) {
                    g.f4318e.l("Wake lock was not held after job %s was done. The job took too long to complete. This could have unintended side effects on your app.", this.f4324a);
                }
                o.d(this.f4325b);
                throw th;
            }
        }
    }

    @SuppressLint({"UseSparseArrays"})
    void c(LruCache<Integer, WeakReference<com.evernote.android.job.b>> lruCache) {
        HashMap map = new HashMap(lruCache.snapshot());
        for (Integer num : map.keySet()) {
            if (map.get(num) == null || ((WeakReference) map.get(num)).get() == null) {
                lruCache.remove(num);
            }
        }
    }

    public synchronized Future<b.c> d(Context context, l lVar, com.evernote.android.job.b bVar, Bundle bundle) {
        this.f4323d.remove(lVar);
        if (bVar == null) {
            f4318e.l("JobCreator returned null for tag %s", lVar.r());
            return null;
        }
        if (bVar.h()) {
            throw new IllegalStateException(String.format(Locale.ENGLISH, "Job for tag %s was already run, a creator should always create a new Job instance", lVar.r()));
        }
        bVar.s(context).t(lVar, bundle);
        f4318e.i("Executing %s, context %s", lVar, context.getClass().getSimpleName());
        this.f4320a.put(lVar.m(), bVar);
        return d.b().submit(new b(bVar));
    }

    public synchronized Set<com.evernote.android.job.b> e() {
        return f(null);
    }

    public synchronized Set<com.evernote.android.job.b> f(String str) {
        HashSet hashSet;
        hashSet = new HashSet();
        for (int i8 = 0; i8 < this.f4320a.size(); i8++) {
            com.evernote.android.job.b bVarValueAt = this.f4320a.valueAt(i8);
            if (str == null || str.equals(bVarValueAt.e().c())) {
                hashSet.add(bVarValueAt);
            }
        }
        Iterator<WeakReference<com.evernote.android.job.b>> it = this.f4321b.snapshot().values().iterator();
        while (it.hasNext()) {
            com.evernote.android.job.b bVar = it.next().get();
            if (bVar != null && (str == null || str.equals(bVar.e().c()))) {
                hashSet.add(bVar);
            }
        }
        return hashSet;
    }

    public synchronized com.evernote.android.job.b g(int i8) {
        com.evernote.android.job.b bVar = this.f4320a.get(i8);
        if (bVar != null) {
            return bVar;
        }
        WeakReference<com.evernote.android.job.b> weakReference = this.f4321b.get(Integer.valueOf(i8));
        return weakReference != null ? weakReference.get() : null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean h(com.evernote.android.job.l r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            if (r2 == 0) goto L10
            java.util.Set<com.evernote.android.job.l> r0 = r1.f4323d     // Catch: java.lang.Throwable -> Ld
            boolean r2 = r0.contains(r2)     // Catch: java.lang.Throwable -> Ld
            if (r2 == 0) goto L10
            r2 = 1
            goto L11
        Ld:
            r2 = move-exception
            monitor-exit(r1)
            throw r2
        L10:
            r2 = 0
        L11:
            monitor-exit(r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.evernote.android.job.g.h(com.evernote.android.job.l):boolean");
    }

    synchronized void i(com.evernote.android.job.b bVar) {
        int iA = bVar.e().a();
        this.f4320a.remove(iA);
        c(this.f4321b);
        this.f4322c.put(iA, bVar.f());
        this.f4321b.put(Integer.valueOf(iA), new WeakReference<>(bVar));
    }

    public synchronized void j(l lVar) {
        this.f4323d.add(lVar);
    }
}
