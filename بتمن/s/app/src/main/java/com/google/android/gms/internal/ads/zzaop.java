package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

@zzadh
/* loaded from: classes.dex */
public class zzaop<T> implements zzaol<T> {

    /* renamed from: a, reason: collision with root package name */
    private final Object f8168a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private int f8169b = 0;

    /* renamed from: c, reason: collision with root package name */
    private final BlockingQueue<u4> f8170c = new LinkedBlockingQueue();

    /* renamed from: d, reason: collision with root package name */
    private T f8171d;

    @Override // com.google.android.gms.internal.ads.zzaol
    public final void a(T t8) {
        synchronized (this.f8168a) {
            if (this.f8169b != 0) {
                throw new UnsupportedOperationException();
            }
            this.f8171d = t8;
            this.f8169b = 1;
            Iterator it = this.f8170c.iterator();
            while (it.hasNext()) {
                ((u4) it.next()).f7185a.a(t8);
            }
            this.f8170c.clear();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaol
    public final void b(zzaoo<T> zzaooVar, zzaom zzaomVar) {
        synchronized (this.f8168a) {
            int i8 = this.f8169b;
            if (i8 == 1) {
                zzaooVar.a(this.f8171d);
            } else if (i8 == -1) {
                zzaomVar.run();
            } else if (i8 == 0) {
                this.f8170c.add(new u4(this, zzaooVar, zzaomVar));
            }
        }
    }

    public final int c() {
        return this.f8169b;
    }

    public final void d() {
        synchronized (this.f8168a) {
            if (this.f8169b != 0) {
                throw new UnsupportedOperationException();
            }
            this.f8169b = -1;
            Iterator it = this.f8170c.iterator();
            while (it.hasNext()) {
                ((u4) it.next()).f7186b.run();
            }
            this.f8170c.clear();
        }
    }
}
