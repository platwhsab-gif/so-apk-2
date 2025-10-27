package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

@zzadh
/* loaded from: classes.dex */
final class o4 {

    /* renamed from: a, reason: collision with root package name */
    private final Object f6959a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private final List<Runnable> f6960b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private boolean f6961c = false;

    public final void a(final Runnable runnable, final Executor executor) {
        synchronized (this.f6959a) {
            if (this.f6961c) {
                executor.execute(runnable);
            } else {
                this.f6960b.add(new Runnable(executor, runnable) { // from class: com.google.android.gms.internal.ads.p4

                    /* renamed from: g, reason: collision with root package name */
                    private final Executor f6988g;

                    /* renamed from: h, reason: collision with root package name */
                    private final Runnable f6989h;

                    {
                        this.f6988g = executor;
                        this.f6989h = runnable;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f6988g.execute(this.f6989h);
                    }
                });
            }
        }
    }

    public final void b() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f6959a) {
            if (this.f6961c) {
                return;
            }
            arrayList.addAll(this.f6960b);
            this.f6960b.clear();
            this.f6961c = true;
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                ((Runnable) obj).run();
            }
        }
    }
}
