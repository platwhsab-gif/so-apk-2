package z2;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* loaded from: classes.dex */
public final class w implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    private final Context f19393a;

    /* renamed from: b, reason: collision with root package name */
    private final Intent f19394b;

    /* renamed from: c, reason: collision with root package name */
    private final ScheduledExecutorService f19395c;

    /* renamed from: d, reason: collision with root package name */
    private final Queue<s> f19396d;

    /* renamed from: e, reason: collision with root package name */
    private u f19397e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f19398f;

    public w(Context context, String str) {
        this(context, str, new ScheduledThreadPoolExecutor(0, new NamedThreadFactory("Firebase-FirebaseInstanceIdServiceConnection")));
    }

    private w(Context context, String str, ScheduledExecutorService scheduledExecutorService) {
        this.f19396d = new ArrayDeque();
        this.f19398f = false;
        Context applicationContext = context.getApplicationContext();
        this.f19393a = applicationContext;
        this.f19394b = new Intent(str).setPackage(applicationContext.getPackageName());
        this.f19395c = scheduledExecutorService;
    }

    private final synchronized void b() {
        if (Log.isLoggable("EnhancedIntentService", 3)) {
            Log.d("EnhancedIntentService", "flush queue called");
        }
        while (!this.f19396d.isEmpty()) {
            if (Log.isLoggable("EnhancedIntentService", 3)) {
                Log.d("EnhancedIntentService", "found intent to be delivered");
            }
            u uVar = this.f19397e;
            if (uVar == null || !uVar.isBinderAlive()) {
                if (Log.isLoggable("EnhancedIntentService", 3)) {
                    boolean z8 = !this.f19398f;
                    StringBuilder sb = new StringBuilder(39);
                    sb.append("binder is dead. start connection? ");
                    sb.append(z8);
                    Log.d("EnhancedIntentService", sb.toString());
                }
                if (!this.f19398f) {
                    this.f19398f = true;
                    try {
                    } catch (SecurityException e8) {
                        Log.e("EnhancedIntentService", "Exception while binding the service", e8);
                    }
                    if (ConnectionTracker.b().a(this.f19393a, this.f19394b, this, 65)) {
                        return;
                    }
                    Log.e("EnhancedIntentService", "binding to the service failed");
                    this.f19398f = false;
                    c();
                }
                return;
            }
            if (Log.isLoggable("EnhancedIntentService", 3)) {
                Log.d("EnhancedIntentService", "binder is alive, sending the intent.");
            }
            this.f19397e.b(this.f19396d.poll());
        }
    }

    private final void c() {
        while (!this.f19396d.isEmpty()) {
            this.f19396d.poll().a();
        }
    }

    public final synchronized void a(Intent intent, BroadcastReceiver.PendingResult pendingResult) {
        if (Log.isLoggable("EnhancedIntentService", 3)) {
            Log.d("EnhancedIntentService", "new intent queued in the bind-strategy delivery");
        }
        this.f19396d.add(new s(intent, pendingResult, this.f19395c));
        b();
    }

    @Override // android.content.ServiceConnection
    public final synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("EnhancedIntentService", 3)) {
            String strValueOf = String.valueOf(componentName);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 20);
            sb.append("onServiceConnected: ");
            sb.append(strValueOf);
            Log.d("EnhancedIntentService", sb.toString());
        }
        this.f19398f = false;
        if (iBinder instanceof u) {
            this.f19397e = (u) iBinder;
            b();
            return;
        }
        String strValueOf2 = String.valueOf(iBinder);
        StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 28);
        sb2.append("Invalid service connection: ");
        sb2.append(strValueOf2);
        Log.e("EnhancedIntentService", sb2.toString());
        c();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("EnhancedIntentService", 3)) {
            String strValueOf = String.valueOf(componentName);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 23);
            sb.append("onServiceDisconnected: ");
            sb.append(strValueOf);
            Log.d("EnhancedIntentService", sb.toString());
        }
        b();
    }
}
