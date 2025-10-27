package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import java.util.concurrent.TimeUnit;

@TargetApi(14)
@zzadh
/* loaded from: classes.dex */
public final class zzapp {

    /* renamed from: b, reason: collision with root package name */
    private long f8211b;

    /* renamed from: a, reason: collision with root package name */
    private final long f8210a = TimeUnit.MILLISECONDS.toNanos(((Long) zzkb.g().c(zznk.H)).longValue());

    /* renamed from: c, reason: collision with root package name */
    private boolean f8212c = true;

    zzapp() {
    }

    public final void a(SurfaceTexture surfaceTexture, zzapf zzapfVar) {
        if (zzapfVar == null) {
            return;
        }
        long timestamp = surfaceTexture.getTimestamp();
        if (this.f8212c || Math.abs(timestamp - this.f8211b) >= this.f8210a) {
            this.f8212c = false;
            this.f8211b = timestamp;
            zzakk.f8052h.post(new l5(this, zzapfVar));
        }
    }

    public final void b() {
        this.f8212c = true;
    }
}
