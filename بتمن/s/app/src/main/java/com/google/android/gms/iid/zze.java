package com.google.android.gms.iid;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public abstract class zze extends Service {

    /* renamed from: h, reason: collision with root package name */
    private Binder f6429h;

    /* renamed from: j, reason: collision with root package name */
    private int f6431j;

    /* renamed from: g, reason: collision with root package name */
    final ExecutorService f6428g = Executors.newSingleThreadExecutor();

    /* renamed from: i, reason: collision with root package name */
    private final Object f6430i = new Object();

    /* renamed from: k, reason: collision with root package name */
    private int f6432k = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(Intent intent) {
        if (intent != null) {
            c0.a.a(intent);
        }
        synchronized (this.f6430i) {
            int i8 = this.f6432k - 1;
            this.f6432k = i8;
            if (i8 == 0) {
                stopSelfResult(this.f6431j);
            }
        }
    }

    public abstract void handleIntent(Intent intent);

    @Override // android.app.Service
    public final synchronized IBinder onBind(Intent intent) {
        if (Log.isLoggable("EnhancedIntentService", 3)) {
            Log.d("EnhancedIntentService", "Service received bind request");
        }
        if (this.f6429h == null) {
            this.f6429h = new zzi(this);
        }
        return this.f6429h;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i8, int i9) {
        synchronized (this.f6430i) {
            this.f6431j = i9;
            this.f6432k++;
        }
        if (intent == null) {
            b(intent);
            return 2;
        }
        this.f6428g.execute(new f(this, intent, intent));
        return 3;
    }
}
