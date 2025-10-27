package com.google.android.gms.gcm;

import android.annotation.TargetApi;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.util.UidVerifier;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes.dex */
public abstract class GcmTaskService extends Service {

    /* renamed from: g, reason: collision with root package name */
    private final Object f6331g = new Object();

    /* renamed from: h, reason: collision with root package name */
    private int f6332h;

    /* renamed from: i, reason: collision with root package name */
    private ExecutorService f6333i;

    /* renamed from: j, reason: collision with root package name */
    private Messenger f6334j;

    /* renamed from: k, reason: collision with root package name */
    private ComponentName f6335k;

    /* renamed from: l, reason: collision with root package name */
    private GcmNetworkManager f6336l;

    @VisibleForTesting
    @TargetApi(21)
    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Messenger messenger;
            if (!UidVerifier.a(GcmTaskService.this, message.sendingUid, "com.google.android.gms")) {
                Log.e("GcmTaskService", "unable to verify presence of Google Play Services");
                return;
            }
            int i8 = message.what;
            if (i8 == 1) {
                Bundle data = message.getData();
                if (data.isEmpty() || (messenger = message.replyTo) == null) {
                    return;
                }
                String string = data.getString("tag");
                ArrayList parcelableArrayList = data.getParcelableArrayList("triggered_uris");
                if (GcmTaskService.this.k(string)) {
                    return;
                }
                GcmTaskService.this.e(GcmTaskService.this.new b(string, messenger, data.getBundle("extras"), parcelableArrayList));
                return;
            }
            if (i8 == 2) {
                if (Log.isLoggable("GcmTaskService", 3)) {
                    String strValueOf = String.valueOf(message);
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 45);
                    sb.append("ignoring unimplemented stop message for now: ");
                    sb.append(strValueOf);
                    Log.d("GcmTaskService", sb.toString());
                    return;
                }
                return;
            }
            if (i8 == 4) {
                GcmTaskService.this.a();
                return;
            }
            String strValueOf2 = String.valueOf(message);
            StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 31);
            sb2.append("Unrecognized message received: ");
            sb2.append(strValueOf2);
            Log.e("GcmTaskService", sb2.toString());
        }
    }

    class b implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        private final String f6338g;

        /* renamed from: h, reason: collision with root package name */
        private final Bundle f6339h;

        /* renamed from: i, reason: collision with root package name */
        private final List<Uri> f6340i;

        /* renamed from: j, reason: collision with root package name */
        private final zzg f6341j;

        /* renamed from: k, reason: collision with root package name */
        private final Messenger f6342k;

        b(String str, IBinder iBinder, Bundle bundle, List<Uri> list) {
            zzg zzhVar;
            this.f6338g = str;
            if (iBinder == null) {
                zzhVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.gcm.INetworkTaskCallback");
                zzhVar = iInterfaceQueryLocalInterface instanceof zzg ? (zzg) iInterfaceQueryLocalInterface : new zzh(iBinder);
            }
            this.f6341j = zzhVar;
            this.f6339h = bundle;
            this.f6340i = list;
            this.f6342k = null;
        }

        b(String str, Messenger messenger, Bundle bundle, List<Uri> list) {
            this.f6338g = str;
            this.f6342k = messenger;
            this.f6339h = bundle;
            this.f6340i = list;
            this.f6341j = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(int i8) {
            GcmTaskService gcmTaskService;
            int i9;
            synchronized (GcmTaskService.this.f6331g) {
                try {
                    try {
                    } catch (RemoteException unused) {
                        String strValueOf = String.valueOf(this.f6338g);
                        Log.e("GcmTaskService", strValueOf.length() != 0 ? "Error reporting result of operation to scheduler for ".concat(strValueOf) : new String("Error reporting result of operation to scheduler for "));
                        GcmTaskService.this.f6336l.g(this.f6338g, GcmTaskService.this.f6335k.getClassName());
                        if (!c() && !GcmTaskService.this.f6336l.i(GcmTaskService.this.f6335k.getClassName())) {
                            gcmTaskService = GcmTaskService.this;
                            i9 = gcmTaskService.f6332h;
                        }
                    }
                    if (GcmTaskService.this.f6336l.j(this.f6338g, GcmTaskService.this.f6335k.getClassName())) {
                        return;
                    }
                    if (c()) {
                        Messenger messenger = this.f6342k;
                        Message messageObtain = Message.obtain();
                        messageObtain.what = 3;
                        messageObtain.arg1 = i8;
                        Bundle bundle = new Bundle();
                        bundle.putParcelable("component", GcmTaskService.this.f6335k);
                        bundle.putString("tag", this.f6338g);
                        messageObtain.setData(bundle);
                        messenger.send(messageObtain);
                    } else {
                        this.f6341j.I2(i8);
                    }
                    GcmTaskService.this.f6336l.g(this.f6338g, GcmTaskService.this.f6335k.getClassName());
                    if (!c() && !GcmTaskService.this.f6336l.i(GcmTaskService.this.f6335k.getClassName())) {
                        gcmTaskService = GcmTaskService.this;
                        i9 = gcmTaskService.f6332h;
                        gcmTaskService.stopSelf(i9);
                    }
                } finally {
                    GcmTaskService.this.f6336l.g(this.f6338g, GcmTaskService.this.f6335k.getClassName());
                    if (!c() && !GcmTaskService.this.f6336l.i(GcmTaskService.this.f6335k.getClassName())) {
                        GcmTaskService gcmTaskService2 = GcmTaskService.this;
                        gcmTaskService2.stopSelf(gcmTaskService2.f6332h);
                    }
                }
            }
        }

        private final boolean c() {
            return this.f6342k != null;
        }

        @Override // java.lang.Runnable
        public final void run() {
            b(GcmTaskService.this.b(new TaskParams(this.f6338g, this.f6339h, this.f6340i)));
        }
    }

    private final void d(int i8) {
        synchronized (this.f6331g) {
            this.f6332h = i8;
            if (!this.f6336l.i(this.f6335k.getClassName())) {
                stopSelf(this.f6332h);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(b bVar) {
        try {
            this.f6333i.execute(bVar);
        } catch (RejectedExecutionException e8) {
            Log.e("GcmTaskService", "Executor is shutdown. onDestroy was called but main looper had an unprocessed start task message. The task will be retried with backoff delay.", e8);
            bVar.b(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean k(String str) {
        boolean z8;
        synchronized (this.f6331g) {
            z8 = !this.f6336l.f(str, this.f6335k.getClassName());
            if (z8) {
                String packageName = getPackageName();
                StringBuilder sb = new StringBuilder(String.valueOf(packageName).length() + 44 + String.valueOf(str).length());
                sb.append(packageName);
                sb.append(" ");
                sb.append(str);
                sb.append(": Task already running, won't start another");
                Log.w("GcmTaskService", sb.toString());
            }
        }
        return z8;
    }

    public void a() {
    }

    public abstract int b(TaskParams taskParams);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        if (intent != null && PlatformVersion.i() && "com.google.android.gms.gcm.ACTION_TASK_READY".equals(intent.getAction())) {
            return this.f6334j.getBinder();
        }
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f6336l = GcmNetworkManager.b(this);
        this.f6333i = Executors.newFixedThreadPool(2, new com.google.android.gms.gcm.b(this));
        this.f6334j = new Messenger(new a(Looper.getMainLooper()));
        this.f6335k = new ComponentName(this, getClass());
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        List<Runnable> listShutdownNow = this.f6333i.shutdownNow();
        if (listShutdownNow.isEmpty()) {
            return;
        }
        int size = listShutdownNow.size();
        StringBuilder sb = new StringBuilder(79);
        sb.append("Shutting down, but not all tasks are finished executing. Remaining: ");
        sb.append(size);
        Log.e("GcmTaskService", sb.toString());
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i8, int i9) {
        if (intent == null) {
            return 2;
        }
        try {
            intent.setExtrasClassLoader(PendingCallback.class.getClassLoader());
            String action = intent.getAction();
            if ("com.google.android.gms.gcm.ACTION_TASK_READY".equals(action)) {
                String stringExtra = intent.getStringExtra("tag");
                Parcelable parcelableExtra = intent.getParcelableExtra("callback");
                Bundle bundleExtra = intent.getBundleExtra("extras");
                ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("triggered_uris");
                if (!(parcelableExtra instanceof PendingCallback)) {
                    String packageName = getPackageName();
                    StringBuilder sb = new StringBuilder(String.valueOf(packageName).length() + 47 + String.valueOf(stringExtra).length());
                    sb.append(packageName);
                    sb.append(" ");
                    sb.append(stringExtra);
                    sb.append(": Could not process request, invalid callback.");
                    Log.e("GcmTaskService", sb.toString());
                    return 2;
                }
                if (k(stringExtra)) {
                    return 2;
                }
                e(new b(stringExtra, ((PendingCallback) parcelableExtra).f6353g, bundleExtra, parcelableArrayListExtra));
            } else if ("com.google.android.gms.gcm.SERVICE_ACTION_INITIALIZE".equals(action)) {
                a();
            } else {
                StringBuilder sb2 = new StringBuilder(String.valueOf(action).length() + 37);
                sb2.append("Unknown action received ");
                sb2.append(action);
                sb2.append(", terminating");
                Log.e("GcmTaskService", sb2.toString());
            }
            return 2;
        } finally {
            d(i9);
        }
    }
}
