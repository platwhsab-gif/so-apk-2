package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.stats.ConnectionTracker;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
final class l extends GmsClientSupervisor {

    /* renamed from: f, reason: collision with root package name */
    private final HashMap<zzn, j> f6065f = new HashMap<>();

    /* renamed from: g, reason: collision with root package name */
    private final Context f6066g;

    /* renamed from: h, reason: collision with root package name */
    private volatile Handler f6067h;

    /* renamed from: i, reason: collision with root package name */
    private final k f6068i;

    /* renamed from: j, reason: collision with root package name */
    private final ConnectionTracker f6069j;

    /* renamed from: k, reason: collision with root package name */
    private final long f6070k;

    /* renamed from: l, reason: collision with root package name */
    private final long f6071l;

    l(Context context, Looper looper) {
        k kVar = new k(this, null);
        this.f6068i = kVar;
        this.f6066g = context.getApplicationContext();
        this.f6067h = new com.google.android.gms.internal.common.zzi(looper, kVar);
        this.f6069j = ConnectionTracker.b();
        this.f6070k = 5000L;
        this.f6071l = 300000L;
    }

    @Override // com.google.android.gms.common.internal.GmsClientSupervisor
    protected final void d(zzn zznVar, ServiceConnection serviceConnection, String str) {
        Preconditions.l(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f6065f) {
            j jVar = this.f6065f.get(zznVar);
            if (jVar == null) {
                String string = zznVar.toString();
                StringBuilder sb = new StringBuilder(string.length() + 50);
                sb.append("Nonexistent connection status for service config: ");
                sb.append(string);
                throw new IllegalStateException(sb.toString());
            }
            if (!jVar.h(serviceConnection)) {
                String string2 = zznVar.toString();
                StringBuilder sb2 = new StringBuilder(string2.length() + 76);
                sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                sb2.append(string2);
                throw new IllegalStateException(sb2.toString());
            }
            jVar.f(serviceConnection, str);
            if (jVar.i()) {
                this.f6067h.sendMessageDelayed(this.f6067h.obtainMessage(0, zznVar), this.f6070k);
            }
        }
    }

    @Override // com.google.android.gms.common.internal.GmsClientSupervisor
    protected final boolean f(zzn zznVar, ServiceConnection serviceConnection, String str, Executor executor) {
        boolean zJ;
        Preconditions.l(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f6065f) {
            j jVar = this.f6065f.get(zznVar);
            if (jVar == null) {
                jVar = new j(this, zznVar);
                jVar.d(serviceConnection, serviceConnection, str);
                jVar.e(str, executor);
                this.f6065f.put(zznVar, jVar);
            } else {
                this.f6067h.removeMessages(0, zznVar);
                if (jVar.h(serviceConnection)) {
                    String string = zznVar.toString();
                    StringBuilder sb = new StringBuilder(string.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(string);
                    throw new IllegalStateException(sb.toString());
                }
                jVar.d(serviceConnection, serviceConnection, str);
                int iA = jVar.a();
                if (iA == 1) {
                    serviceConnection.onServiceConnected(jVar.b(), jVar.c());
                } else if (iA == 2) {
                    jVar.e(str, executor);
                }
            }
            zJ = jVar.j();
        }
        return zJ;
    }
}
