package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import com.bumptech.glide.manager.ConnectivityMonitor;
import com.bumptech.glide.util.Preconditions;

/* loaded from: classes.dex */
final class c implements ConnectivityMonitor {

    /* renamed from: g, reason: collision with root package name */
    private final Context f4080g;

    /* renamed from: h, reason: collision with root package name */
    final ConnectivityMonitor.ConnectivityListener f4081h;

    /* renamed from: i, reason: collision with root package name */
    boolean f4082i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f4083j;

    /* renamed from: k, reason: collision with root package name */
    private final BroadcastReceiver f4084k = new a();

    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            c cVar = c.this;
            boolean z8 = cVar.f4082i;
            cVar.f4082i = cVar.d(context);
            if (z8 != c.this.f4082i) {
                if (Log.isLoggable("ConnectivityMonitor", 3)) {
                    Log.d("ConnectivityMonitor", "connectivity changed, isConnected: " + c.this.f4082i);
                }
                c cVar2 = c.this;
                cVar2.f4081h.a(cVar2.f4082i);
            }
        }
    }

    c(Context context, ConnectivityMonitor.ConnectivityListener connectivityListener) {
        this.f4080g = context.getApplicationContext();
        this.f4081h = connectivityListener;
    }

    private void f() {
        if (this.f4083j) {
            return;
        }
        this.f4082i = d(this.f4080g);
        try {
            this.f4080g.registerReceiver(this.f4084k, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            this.f4083j = true;
        } catch (SecurityException e8) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to register", e8);
            }
        }
    }

    private void h() {
        if (this.f4083j) {
            this.f4080g.unregisterReceiver(this.f4084k);
            this.f4083j = false;
        }
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void Q() {
        h();
    }

    @SuppressLint({"MissingPermission"})
    boolean d(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) Preconditions.d((ConnectivityManager) context.getSystemService("connectivity"))).getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (RuntimeException e8) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to determine connectivity status when connectivity changed", e8);
            }
            return true;
        }
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void onStart() {
        f();
    }
}
