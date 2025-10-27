package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class zzv {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicInteger f9858a;

    /* renamed from: b, reason: collision with root package name */
    private final Set<zzr<?>> f9859b;

    /* renamed from: c, reason: collision with root package name */
    private final PriorityBlockingQueue<zzr<?>> f9860c;

    /* renamed from: d, reason: collision with root package name */
    private final PriorityBlockingQueue<zzr<?>> f9861d;

    /* renamed from: e, reason: collision with root package name */
    private final zzb f9862e;

    /* renamed from: f, reason: collision with root package name */
    private final zzm f9863f;

    /* renamed from: g, reason: collision with root package name */
    private final zzaa f9864g;

    /* renamed from: h, reason: collision with root package name */
    private final zzn[] f9865h;

    /* renamed from: i, reason: collision with root package name */
    private zzd f9866i;

    /* renamed from: j, reason: collision with root package name */
    private final List<zzw> f9867j;

    public zzv(zzb zzbVar, zzm zzmVar) {
        this(zzbVar, zzmVar, 4);
    }

    private zzv(zzb zzbVar, zzm zzmVar, int i8) {
        this(zzbVar, zzmVar, 4, new zzi(new Handler(Looper.getMainLooper())));
    }

    private zzv(zzb zzbVar, zzm zzmVar, int i8, zzaa zzaaVar) {
        this.f9858a = new AtomicInteger();
        this.f9859b = new HashSet();
        this.f9860c = new PriorityBlockingQueue<>();
        this.f9861d = new PriorityBlockingQueue<>();
        this.f9867j = new ArrayList();
        this.f9862e = zzbVar;
        this.f9863f = zzmVar;
        this.f9865h = new zzn[4];
        this.f9864g = zzaaVar;
    }

    public final void a() {
        zzd zzdVar = this.f9866i;
        if (zzdVar != null) {
            zzdVar.b();
        }
        for (zzn zznVar : this.f9865h) {
            if (zznVar != null) {
                zznVar.b();
            }
        }
        zzd zzdVar2 = new zzd(this.f9860c, this.f9861d, this.f9862e, this.f9864g);
        this.f9866i = zzdVar2;
        zzdVar2.start();
        for (int i8 = 0; i8 < this.f9865h.length; i8++) {
            zzn zznVar2 = new zzn(this.f9861d, this.f9863f, this.f9862e, this.f9864g);
            this.f9865h[i8] = zznVar2;
            zznVar2.start();
        }
    }

    public final <T> zzr<T> b(zzr<T> zzrVar) {
        zzrVar.m(this);
        synchronized (this.f9859b) {
            this.f9859b.add(zzrVar);
        }
        zzrVar.j(this.f9858a.incrementAndGet());
        zzrVar.s("add-to-queue");
        (!zzrVar.y() ? this.f9861d : this.f9860c).add(zzrVar);
        return zzrVar;
    }

    final <T> void c(zzr<T> zzrVar) {
        synchronized (this.f9859b) {
            this.f9859b.remove(zzrVar);
        }
        synchronized (this.f9867j) {
            Iterator<zzw> it = this.f9867j.iterator();
            while (it.hasNext()) {
                it.next().a(zzrVar);
            }
        }
    }
}
