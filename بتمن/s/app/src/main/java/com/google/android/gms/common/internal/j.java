package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
final class j implements ServiceConnection, zzs {

    /* renamed from: a, reason: collision with root package name */
    private final Map<ServiceConnection, ServiceConnection> f6057a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private int f6058b = 2;

    /* renamed from: c, reason: collision with root package name */
    private boolean f6059c;

    /* renamed from: d, reason: collision with root package name */
    private IBinder f6060d;

    /* renamed from: e, reason: collision with root package name */
    private final zzn f6061e;

    /* renamed from: f, reason: collision with root package name */
    private ComponentName f6062f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ l f6063g;

    public j(l lVar, zzn zznVar) {
        this.f6063g = lVar;
        this.f6061e = zznVar;
    }

    public final int a() {
        return this.f6058b;
    }

    public final ComponentName b() {
        return this.f6062f;
    }

    public final IBinder c() {
        return this.f6060d;
    }

    public final void d(ServiceConnection serviceConnection, ServiceConnection serviceConnection2, String str) {
        this.f6057a.put(serviceConnection, serviceConnection2);
    }

    public final void e(String str, Executor executor) {
        this.f6058b = 3;
        l lVar = this.f6063g;
        boolean zD = lVar.f6069j.d(lVar.f6066g, str, this.f6061e.c(lVar.f6066g), this, this.f6061e.a(), executor);
        this.f6059c = zD;
        if (zD) {
            this.f6063g.f6067h.sendMessageDelayed(this.f6063g.f6067h.obtainMessage(1, this.f6061e), this.f6063g.f6071l);
        } else {
            this.f6058b = 2;
            try {
                l lVar2 = this.f6063g;
                lVar2.f6069j.c(lVar2.f6066g, this);
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    public final void f(ServiceConnection serviceConnection, String str) {
        this.f6057a.remove(serviceConnection);
    }

    public final void g(String str) {
        this.f6063g.f6067h.removeMessages(1, this.f6061e);
        l lVar = this.f6063g;
        lVar.f6069j.c(lVar.f6066g, this);
        this.f6059c = false;
        this.f6058b = 2;
    }

    public final boolean h(ServiceConnection serviceConnection) {
        return this.f6057a.containsKey(serviceConnection);
    }

    public final boolean i() {
        return this.f6057a.isEmpty();
    }

    public final boolean j() {
        return this.f6059c;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.f6063g.f6065f) {
            this.f6063g.f6067h.removeMessages(1, this.f6061e);
            this.f6060d = iBinder;
            this.f6062f = componentName;
            Iterator<ServiceConnection> it = this.f6057a.values().iterator();
            while (it.hasNext()) {
                it.next().onServiceConnected(componentName, iBinder);
            }
            this.f6058b = 1;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f6063g.f6065f) {
            this.f6063g.f6067h.removeMessages(1, this.f6061e);
            this.f6060d = null;
            this.f6062f = componentName;
            Iterator<ServiceConnection> it = this.f6057a.values().iterator();
            while (it.hasNext()) {
                it.next().onServiceDisconnected(componentName);
            }
            this.f6058b = 2;
        }
    }
}
