package com.google.android.gms.ads.identifier;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.BlockingServiceConnection;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.annotation.KeepForSdkWithMembers;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.ads_identifier.zze;
import com.google.android.gms.internal.ads_identifier.zzf;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

@KeepForSdk
/* loaded from: classes.dex */
public class AdvertisingIdClient {

    /* renamed from: a, reason: collision with root package name */
    private BlockingServiceConnection f4936a;

    /* renamed from: b, reason: collision with root package name */
    private zze f4937b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f4938c;

    /* renamed from: d, reason: collision with root package name */
    private final Object f4939d;

    /* renamed from: e, reason: collision with root package name */
    private a f4940e;

    /* renamed from: f, reason: collision with root package name */
    private final Context f4941f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f4942g;

    /* renamed from: h, reason: collision with root package name */
    private final long f4943h;

    @KeepForSdkWithMembers
    public static final class Info {

        /* renamed from: a, reason: collision with root package name */
        private final String f4944a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f4945b;

        public Info(String str, boolean z8) {
            this.f4944a = str;
            this.f4945b = z8;
        }

        public final String a() {
            return this.f4944a;
        }

        public final boolean b() {
            return this.f4945b;
        }

        public final String toString() {
            String str = this.f4944a;
            boolean z8 = this.f4945b;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 7);
            sb.append("{");
            sb.append(str);
            sb.append("}");
            sb.append(z8);
            return sb.toString();
        }
    }

    @VisibleForTesting
    static class a extends Thread {

        /* renamed from: g, reason: collision with root package name */
        private WeakReference<AdvertisingIdClient> f4946g;

        /* renamed from: h, reason: collision with root package name */
        private long f4947h;

        /* renamed from: i, reason: collision with root package name */
        CountDownLatch f4948i = new CountDownLatch(1);

        /* renamed from: j, reason: collision with root package name */
        boolean f4949j = false;

        public a(AdvertisingIdClient advertisingIdClient, long j8) {
            this.f4946g = new WeakReference<>(advertisingIdClient);
            this.f4947h = j8;
            start();
        }

        private final void a() {
            AdvertisingIdClient advertisingIdClient = this.f4946g.get();
            if (advertisingIdClient != null) {
                advertisingIdClient.a();
                this.f4949j = true;
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                if (this.f4948i.await(this.f4947h, TimeUnit.MILLISECONDS)) {
                    return;
                }
                a();
            } catch (InterruptedException unused) {
                a();
            }
        }
    }

    @KeepForSdk
    public AdvertisingIdClient(Context context) {
        this(context, 30000L, false, false);
    }

    @VisibleForTesting
    private AdvertisingIdClient(Context context, long j8, boolean z8, boolean z9) {
        Context applicationContext;
        this.f4939d = new Object();
        Preconditions.k(context);
        if (z8 && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        this.f4941f = context;
        this.f4938c = false;
        this.f4943h = j8;
        this.f4942g = z9;
    }

    @KeepForSdk
    public static Info b(Context context) throws GooglePlayServicesRepairableException, IllegalStateException, GooglePlayServicesNotAvailableException, IOException {
        zzb zzbVar = new zzb(context);
        boolean zA = zzbVar.a("gads:ad_id_app_context:enabled", false);
        float fB = zzbVar.b("gads:ad_id_app_context:ping_ratio", 0.0f);
        String strC = zzbVar.c("gads:ad_id_use_shared_preference:experiment_id", "");
        AdvertisingIdClient advertisingIdClient = new AdvertisingIdClient(context, -1L, zA, zzbVar.a("gads:ad_id_use_persistent_service:enabled", false));
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            advertisingIdClient.i(false);
            Info infoC = advertisingIdClient.c();
            advertisingIdClient.j(infoC, zA, fB, SystemClock.elapsedRealtime() - jElapsedRealtime, strC, null);
            return infoC;
        } finally {
        }
    }

    @KeepForSdk
    public static boolean d(Context context) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException, IOException {
        zzb zzbVar = new zzb(context);
        AdvertisingIdClient advertisingIdClient = new AdvertisingIdClient(context, -1L, zzbVar.a("gads:ad_id_app_context:enabled", false), zzbVar.a("com.google.android.gms.ads.identifier.service.PERSISTENT_START", false));
        try {
            advertisingIdClient.i(false);
            return advertisingIdClient.k();
        } finally {
            advertisingIdClient.a();
        }
    }

    private static BlockingServiceConnection f(Context context, boolean z8) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException, IOException {
        try {
            context.getPackageManager().getPackageInfo("com.android.vending", 0);
            int iJ = GoogleApiAvailabilityLight.h().j(context, 12451000);
            if (iJ != 0 && iJ != 2) {
                throw new IOException("Google Play services not available");
            }
            String str = z8 ? "com.google.android.gms.ads.identifier.service.PERSISTENT_START" : "com.google.android.gms.ads.identifier.service.START";
            BlockingServiceConnection blockingServiceConnection = new BlockingServiceConnection();
            Intent intent = new Intent(str);
            intent.setPackage("com.google.android.gms");
            try {
                if (ConnectionTracker.b().a(context, intent, blockingServiceConnection, 1)) {
                    return blockingServiceConnection;
                }
                throw new IOException("Connection failure");
            } catch (Throwable th) {
                throw new IOException(th);
            }
        } catch (PackageManager.NameNotFoundException unused) {
            throw new GooglePlayServicesNotAvailableException(9);
        }
    }

    @VisibleForTesting
    private static zze g(Context context, BlockingServiceConnection blockingServiceConnection) throws IOException {
        try {
            return zzf.C(blockingServiceConnection.a(10000L, TimeUnit.MILLISECONDS));
        } catch (InterruptedException unused) {
            throw new IOException("Interrupted exception");
        } catch (Throwable th) {
            throw new IOException(th);
        }
    }

    private final void h() {
        synchronized (this.f4939d) {
            a aVar = this.f4940e;
            if (aVar != null) {
                aVar.f4948i.countDown();
                try {
                    this.f4940e.join();
                } catch (InterruptedException unused) {
                }
            }
            if (this.f4943h > 0) {
                this.f4940e = new a(this, this.f4943h);
            }
        }
    }

    @VisibleForTesting
    private final void i(boolean z8) throws GooglePlayServicesRepairableException, IllegalStateException, GooglePlayServicesNotAvailableException, IOException {
        Preconditions.j("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.f4938c) {
                a();
            }
            BlockingServiceConnection blockingServiceConnectionF = f(this.f4941f, this.f4942g);
            this.f4936a = blockingServiceConnectionF;
            this.f4937b = g(this.f4941f, blockingServiceConnectionF);
            this.f4938c = true;
            if (z8) {
                h();
            }
        }
    }

    @VisibleForTesting
    private final boolean j(Info info, boolean z8, float f8, long j8, String str, Throwable th) {
        if (Math.random() > f8) {
            return false;
        }
        HashMap map = new HashMap();
        map.put("app_context", z8 ? "1" : "0");
        if (info != null) {
            map.put("limit_ad_tracking", info.b() ? "1" : "0");
        }
        if (info != null && info.a() != null) {
            map.put("ad_id_size", Integer.toString(info.a().length()));
        }
        if (th != null) {
            map.put("error", th.getClass().getName());
        }
        if (str != null && !str.isEmpty()) {
            map.put("experiment_id", str);
        }
        map.put("tag", "AdvertisingIdClient");
        map.put("time_spent", Long.toString(j8));
        new com.google.android.gms.ads.identifier.a(this, map).start();
        return true;
    }

    private final boolean k() throws IOException {
        boolean zV;
        Preconditions.j("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.f4938c) {
                Preconditions.k(this.f4936a);
                Preconditions.k(this.f4937b);
                zV = this.f4937b.v();
            } else {
                synchronized (this.f4939d) {
                    a aVar = this.f4940e;
                    if (aVar == null || !aVar.f4949j) {
                        throw new IOException("AdvertisingIdClient is not connected.");
                    }
                }
                try {
                    i(false);
                    if (!this.f4938c) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.");
                    }
                    Preconditions.k(this.f4936a);
                    Preconditions.k(this.f4937b);
                    try {
                        zV = this.f4937b.v();
                    } catch (RemoteException e8) {
                        Log.i("AdvertisingIdClient", "GMS remote exception ", e8);
                        throw new IOException("Remote exception");
                    }
                } catch (Exception e9) {
                    throw new IOException("AdvertisingIdClient cannot reconnect.", e9);
                }
            }
        }
        h();
        return zV;
    }

    public final void a() {
        Preconditions.j("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.f4941f == null || this.f4936a == null) {
                return;
            }
            try {
                if (this.f4938c) {
                    ConnectionTracker.b().c(this.f4941f, this.f4936a);
                }
            } catch (Throwable th) {
                Log.i("AdvertisingIdClient", "AdvertisingIdClient unbindService failed.", th);
            }
            this.f4938c = false;
            this.f4937b = null;
            this.f4936a = null;
        }
    }

    @KeepForSdk
    public Info c() throws IOException {
        Info info;
        Preconditions.j("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.f4938c) {
                Preconditions.k(this.f4936a);
                Preconditions.k(this.f4937b);
                info = new Info(this.f4937b.i0(), this.f4937b.r3(true));
            } else {
                synchronized (this.f4939d) {
                    a aVar = this.f4940e;
                    if (aVar == null || !aVar.f4949j) {
                        throw new IOException("AdvertisingIdClient is not connected.");
                    }
                }
                try {
                    i(false);
                    if (!this.f4938c) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.");
                    }
                    Preconditions.k(this.f4936a);
                    Preconditions.k(this.f4937b);
                    try {
                        info = new Info(this.f4937b.i0(), this.f4937b.r3(true));
                    } catch (RemoteException e8) {
                        Log.i("AdvertisingIdClient", "GMS remote exception ", e8);
                        throw new IOException("Remote exception");
                    }
                } catch (Exception e9) {
                    throw new IOException("AdvertisingIdClient cannot reconnect.", e9);
                }
            }
        }
        h();
        return info;
    }

    @KeepForSdk
    public void e() throws GooglePlayServicesRepairableException, IllegalStateException, GooglePlayServicesNotAvailableException, IOException {
        i(true);
    }

    protected void finalize() throws Throwable {
        a();
        super.finalize();
    }
}
