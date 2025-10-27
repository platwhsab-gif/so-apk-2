package z2;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.internal.firebase_messaging.zze;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
final class f implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    int f19353a;

    /* renamed from: b, reason: collision with root package name */
    final Messenger f19354b;

    /* renamed from: c, reason: collision with root package name */
    k f19355c;

    /* renamed from: d, reason: collision with root package name */
    final Queue<m<?>> f19356d;

    /* renamed from: e, reason: collision with root package name */
    final SparseArray<m<?>> f19357e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ d f19358f;

    private f(d dVar) {
        this.f19358f = dVar;
        this.f19353a = 0;
        this.f19354b = new Messenger(new zze(Looper.getMainLooper(), new Handler.Callback(this) { // from class: z2.g

            /* renamed from: g, reason: collision with root package name */
            private final f f19359g;

            {
                this.f19359g = this;
            }

            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f19359g.c(message);
            }
        }));
        this.f19356d = new ArrayDeque();
        this.f19357e = new SparseArray<>();
    }

    private final void f() {
        this.f19358f.f19350b.execute(new Runnable(this) { // from class: z2.i

            /* renamed from: g, reason: collision with root package name */
            private final f f19361g;

            {
                this.f19361g = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                final m<?> mVarPoll;
                final f fVar = this.f19361g;
                while (true) {
                    synchronized (fVar) {
                        if (fVar.f19353a != 2) {
                            return;
                        }
                        if (fVar.f19356d.isEmpty()) {
                            fVar.g();
                            return;
                        } else {
                            mVarPoll = fVar.f19356d.poll();
                            fVar.f19357e.put(mVarPoll.f19366a, mVarPoll);
                            fVar.f19358f.f19350b.schedule(new Runnable(fVar, mVarPoll) { // from class: z2.j

                                /* renamed from: g, reason: collision with root package name */
                                private final f f19362g;

                                /* renamed from: h, reason: collision with root package name */
                                private final m f19363h;

                                {
                                    this.f19362g = fVar;
                                    this.f19363h = mVarPoll;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f19362g.a(this.f19363h.f19366a);
                                }
                            }, 30L, TimeUnit.SECONDS);
                        }
                    }
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        String strValueOf = String.valueOf(mVarPoll);
                        StringBuilder sb = new StringBuilder(strValueOf.length() + 8);
                        sb.append("Sending ");
                        sb.append(strValueOf);
                        Log.d("MessengerIpcClient", sb.toString());
                    }
                    Context context = fVar.f19358f.f19349a;
                    Messenger messenger = fVar.f19354b;
                    Message messageObtain = Message.obtain();
                    messageObtain.what = mVarPoll.f19368c;
                    messageObtain.arg1 = mVarPoll.f19366a;
                    messageObtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", mVarPoll.c());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle("data", mVarPoll.f19369d);
                    messageObtain.setData(bundle);
                    try {
                        fVar.f19355c.a(messageObtain);
                    } catch (RemoteException e8) {
                        fVar.b(2, e8.getMessage());
                    }
                }
            }
        });
    }

    final synchronized void a(int i8) {
        m<?> mVar = this.f19357e.get(i8);
        if (mVar != null) {
            StringBuilder sb = new StringBuilder(31);
            sb.append("Timing out request: ");
            sb.append(i8);
            Log.w("MessengerIpcClient", sb.toString());
            this.f19357e.remove(i8);
            mVar.b(new n(3, "Timed out waiting for response"));
            g();
        }
    }

    final synchronized void b(int i8, String str) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String strValueOf = String.valueOf(str);
            Log.d("MessengerIpcClient", strValueOf.length() != 0 ? "Disconnected: ".concat(strValueOf) : new String("Disconnected: "));
        }
        int i9 = this.f19353a;
        if (i9 == 0) {
            throw new IllegalStateException();
        }
        if (i9 != 1 && i9 != 2) {
            if (i9 == 3) {
                this.f19353a = 4;
                return;
            } else {
                if (i9 == 4) {
                    return;
                }
                int i10 = this.f19353a;
                StringBuilder sb = new StringBuilder(26);
                sb.append("Unknown state: ");
                sb.append(i10);
                throw new IllegalStateException(sb.toString());
            }
        }
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Unbinding service");
        }
        this.f19353a = 4;
        ConnectionTracker.b().c(this.f19358f.f19349a, this);
        n nVar = new n(i8, str);
        Iterator<m<?>> it = this.f19356d.iterator();
        while (it.hasNext()) {
            it.next().b(nVar);
        }
        this.f19356d.clear();
        for (int i11 = 0; i11 < this.f19357e.size(); i11++) {
            this.f19357e.valueAt(i11).b(nVar);
        }
        this.f19357e.clear();
    }

    final boolean c(Message message) {
        int i8 = message.arg1;
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            StringBuilder sb = new StringBuilder(41);
            sb.append("Received response to request: ");
            sb.append(i8);
            Log.d("MessengerIpcClient", sb.toString());
        }
        synchronized (this) {
            m<?> mVar = this.f19357e.get(i8);
            if (mVar == null) {
                StringBuilder sb2 = new StringBuilder(50);
                sb2.append("Received response for unknown request: ");
                sb2.append(i8);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            this.f19357e.remove(i8);
            g();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                mVar.b(new n(4, "Not supported by GmsCore"));
            } else {
                mVar.d(data);
            }
            return true;
        }
    }

    final synchronized void d() {
        if (this.f19353a == 1) {
            b(1, "Timed out while binding");
        }
    }

    final synchronized boolean e(m mVar) {
        int i8 = this.f19353a;
        if (i8 == 0) {
            this.f19356d.add(mVar);
            Preconditions.m(this.f19353a == 0);
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Starting bind to GmsCore");
            }
            this.f19353a = 1;
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            if (ConnectionTracker.b().a(this.f19358f.f19349a, intent, this, 1)) {
                this.f19358f.f19350b.schedule(new Runnable(this) { // from class: z2.h

                    /* renamed from: g, reason: collision with root package name */
                    private final f f19360g;

                    {
                        this.f19360g = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f19360g.d();
                    }
                }, 30L, TimeUnit.SECONDS);
            } else {
                b(0, "Unable to bind to service");
            }
            return true;
        }
        if (i8 == 1) {
            this.f19356d.add(mVar);
            return true;
        }
        if (i8 == 2) {
            this.f19356d.add(mVar);
            f();
            return true;
        }
        if (i8 != 3 && i8 != 4) {
            int i9 = this.f19353a;
            StringBuilder sb = new StringBuilder(26);
            sb.append("Unknown state: ");
            sb.append(i9);
            throw new IllegalStateException(sb.toString());
        }
        return false;
    }

    final synchronized void g() {
        if (this.f19353a == 2 && this.f19356d.isEmpty() && this.f19357e.size() == 0) {
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
            }
            this.f19353a = 3;
            ConnectionTracker.b().c(this.f19358f.f19349a, this);
        }
    }

    @Override // android.content.ServiceConnection
    public final synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        if (iBinder == null) {
            b(0, "Null service connection");
            return;
        }
        try {
            this.f19355c = new k(iBinder);
            this.f19353a = 2;
            f();
        } catch (RemoteException e8) {
            b(0, e8.getMessage());
        }
    }

    @Override // android.content.ServiceConnection
    public final synchronized void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        b(2, "Service disconnected");
    }
}
