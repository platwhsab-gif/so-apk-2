package m5;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import i5.d;

/* loaded from: classes.dex */
public class b extends BroadcastReceiver implements d.InterfaceC0132d {

    /* renamed from: g, reason: collision with root package name */
    private Context f14683g;

    /* renamed from: h, reason: collision with root package name */
    private m5.a f14684h;

    /* renamed from: i, reason: collision with root package name */
    private d.b f14685i;

    /* renamed from: j, reason: collision with root package name */
    private Handler f14686j = new Handler(Looper.getMainLooper());

    /* renamed from: k, reason: collision with root package name */
    private ConnectivityManager.NetworkCallback f14687k;

    class a extends ConnectivityManager.NetworkCallback {
        a() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            b.this.f();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            b.this.f();
        }
    }

    /* renamed from: m5.b$b, reason: collision with other inner class name */
    class RunnableC0176b implements Runnable {
        RunnableC0176b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f14685i.a(b.this.f14684h.b());
        }
    }

    public b(Context context, m5.a aVar) {
        this.f14683g = context;
        this.f14684h = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        this.f14686j.post(new RunnableC0176b());
    }

    @Override // i5.d.InterfaceC0132d
    public void a(Object obj, d.b bVar) {
        this.f14685i = bVar;
        if (Build.VERSION.SDK_INT < 24) {
            this.f14683g.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        } else {
            this.f14687k = new a();
            this.f14684h.a().registerDefaultNetworkCallback(this.f14687k);
        }
    }

    @Override // i5.d.InterfaceC0132d
    public void b(Object obj) {
        if (Build.VERSION.SDK_INT < 24) {
            this.f14683g.unregisterReceiver(this);
        } else if (this.f14687k != null) {
            this.f14684h.a().unregisterNetworkCallback(this.f14687k);
            this.f14687k = null;
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        d.b bVar = this.f14685i;
        if (bVar != null) {
            bVar.a(this.f14684h.b());
        }
    }
}
