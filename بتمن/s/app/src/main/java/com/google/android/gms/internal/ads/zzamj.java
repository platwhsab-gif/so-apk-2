package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zzbv;

@zzadh
/* loaded from: classes.dex */
public final class zzamj {

    /* renamed from: a, reason: collision with root package name */
    private long f8117a;

    /* renamed from: b, reason: collision with root package name */
    private long f8118b = Long.MIN_VALUE;

    /* renamed from: c, reason: collision with root package name */
    private Object f8119c = new Object();

    public zzamj(long j8) {
        this.f8117a = j8;
    }

    public final boolean a() {
        synchronized (this.f8119c) {
            long jA = zzbv.m().a();
            if (this.f8118b + this.f8117a > jA) {
                return false;
            }
            this.f8118b = jA;
            return true;
        }
    }
}
