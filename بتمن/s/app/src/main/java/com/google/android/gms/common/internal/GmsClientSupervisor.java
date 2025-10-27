package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.concurrent.Executor;

@KeepForSdk
/* loaded from: classes.dex */
public abstract class GmsClientSupervisor {

    /* renamed from: a, reason: collision with root package name */
    private static int f6007a = 4225;

    /* renamed from: b, reason: collision with root package name */
    private static final Object f6008b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private static l f6009c = null;

    /* renamed from: d, reason: collision with root package name */
    @VisibleForTesting
    static HandlerThread f6010d = null;

    /* renamed from: e, reason: collision with root package name */
    private static boolean f6011e = false;

    @KeepForSdk
    public static int a() {
        return f6007a;
    }

    @KeepForSdk
    public static GmsClientSupervisor b(Context context) {
        synchronized (f6008b) {
            if (f6009c == null) {
                f6009c = new l(context.getApplicationContext(), f6011e ? c().getLooper() : context.getMainLooper());
            }
        }
        return f6009c;
    }

    @KeepForSdk
    public static HandlerThread c() {
        synchronized (f6008b) {
            HandlerThread handlerThread = f6010d;
            if (handlerThread != null) {
                return handlerThread;
            }
            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
            f6010d = handlerThread2;
            handlerThread2.start();
            return f6010d;
        }
    }

    protected abstract void d(zzn zznVar, ServiceConnection serviceConnection, String str);

    public final void e(String str, String str2, int i8, ServiceConnection serviceConnection, String str3, boolean z8) {
        d(new zzn(str, str2, i8, z8), serviceConnection, str3);
    }

    protected abstract boolean f(zzn zznVar, ServiceConnection serviceConnection, String str, Executor executor);
}
