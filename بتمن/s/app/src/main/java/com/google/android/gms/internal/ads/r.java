package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
final class r implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ AtomicInteger f7058g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ int f7059h;

    /* renamed from: i, reason: collision with root package name */
    private final /* synthetic */ zzaoj f7060i;

    /* renamed from: j, reason: collision with root package name */
    private final /* synthetic */ List f7061j;

    r(AtomicInteger atomicInteger, int i8, zzaoj zzaojVar, List list) {
        this.f7058g = atomicInteger;
        this.f7059h = i8;
        this.f7060i = zzaojVar;
        this.f7061j = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f7058g.incrementAndGet() >= this.f7059h) {
            try {
                this.f7060i.b(zzabv.q(this.f7061j));
            } catch (InterruptedException | ExecutionException e8) {
                zzane.e("Unable to convert list of futures to a future of list", e8);
            }
        }
    }
}
