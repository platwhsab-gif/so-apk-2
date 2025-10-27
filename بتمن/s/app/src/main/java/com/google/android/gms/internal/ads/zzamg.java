package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.google.android.gms.common.internal.Preconditions;

@zzadh
/* loaded from: classes.dex */
public final class zzamg {

    /* renamed from: a, reason: collision with root package name */
    private HandlerThread f8109a = null;

    /* renamed from: b, reason: collision with root package name */
    private Handler f8110b = null;

    /* renamed from: c, reason: collision with root package name */
    private int f8111c = 0;

    /* renamed from: d, reason: collision with root package name */
    private final Object f8112d = new Object();

    public final Handler a() {
        return this.f8110b;
    }

    public final Looper b() {
        Looper looper;
        synchronized (this.f8112d) {
            if (this.f8111c != 0) {
                Preconditions.l(this.f8109a, "Invalid state: mHandlerThread should already been initialized.");
            } else if (this.f8109a == null) {
                zzakb.l("Starting the looper thread.");
                HandlerThread handlerThread = new HandlerThread("LooperProvider");
                this.f8109a = handlerThread;
                handlerThread.start();
                this.f8110b = new Handler(this.f8109a.getLooper());
                zzakb.l("Looper thread started.");
            } else {
                zzakb.l("Resuming the looper thread");
                this.f8112d.notifyAll();
            }
            this.f8111c++;
            looper = this.f8109a.getLooper();
        }
        return looper;
    }
}
