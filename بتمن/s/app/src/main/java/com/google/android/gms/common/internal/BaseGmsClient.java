package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

@KeepForSdk
/* loaded from: classes.dex */
public abstract class BaseGmsClient<T extends IInterface> {
    private boolean A;
    private volatile zzj B;

    @VisibleForTesting
    protected AtomicInteger C;

    /* renamed from: a, reason: collision with root package name */
    private int f5940a;

    /* renamed from: b, reason: collision with root package name */
    private long f5941b;

    /* renamed from: c, reason: collision with root package name */
    private long f5942c;

    /* renamed from: d, reason: collision with root package name */
    private int f5943d;

    /* renamed from: e, reason: collision with root package name */
    private long f5944e;

    /* renamed from: f, reason: collision with root package name */
    private volatile String f5945f;

    /* renamed from: g, reason: collision with root package name */
    @VisibleForTesting
    zzu f5946g;

    /* renamed from: h, reason: collision with root package name */
    private final Context f5947h;

    /* renamed from: i, reason: collision with root package name */
    private final Looper f5948i;

    /* renamed from: j, reason: collision with root package name */
    private final GmsClientSupervisor f5949j;

    /* renamed from: k, reason: collision with root package name */
    private final GoogleApiAvailabilityLight f5950k;

    /* renamed from: l, reason: collision with root package name */
    final Handler f5951l;

    /* renamed from: m, reason: collision with root package name */
    private final Object f5952m;

    /* renamed from: n, reason: collision with root package name */
    private final Object f5953n;

    /* renamed from: o, reason: collision with root package name */
    private IGmsServiceBroker f5954o;

    /* renamed from: p, reason: collision with root package name */
    @VisibleForTesting
    protected ConnectionProgressReportCallbacks f5955p;

    /* renamed from: q, reason: collision with root package name */
    private T f5956q;

    /* renamed from: r, reason: collision with root package name */
    private final ArrayList<zzc<?>> f5957r;

    /* renamed from: s, reason: collision with root package name */
    private zze f5958s;

    /* renamed from: t, reason: collision with root package name */
    private int f5959t;

    /* renamed from: u, reason: collision with root package name */
    private final BaseConnectionCallbacks f5960u;

    /* renamed from: v, reason: collision with root package name */
    private final BaseOnConnectionFailedListener f5961v;

    /* renamed from: w, reason: collision with root package name */
    private final int f5962w;

    /* renamed from: x, reason: collision with root package name */
    private final String f5963x;

    /* renamed from: y, reason: collision with root package name */
    private volatile String f5964y;

    /* renamed from: z, reason: collision with root package name */
    private ConnectionResult f5965z;
    private static final Feature[] E = new Feature[0];

    @KeepForSdk
    public static final String[] D = {"service_esmobile", "service_googleme"};

    @KeepForSdk
    public interface BaseConnectionCallbacks {
        @KeepForSdk
        void C(int i8);

        @KeepForSdk
        void T(Bundle bundle);
    }

    @KeepForSdk
    public interface BaseOnConnectionFailedListener {
        @KeepForSdk
        void O(ConnectionResult connectionResult);
    }

    @KeepForSdk
    public interface ConnectionProgressReportCallbacks {
        @KeepForSdk
        void a(ConnectionResult connectionResult);
    }

    protected class LegacyClientCallbackAdapter implements ConnectionProgressReportCallbacks {
        @KeepForSdk
        public LegacyClientCallbackAdapter() {
        }

        @Override // com.google.android.gms.common.internal.BaseGmsClient.ConnectionProgressReportCallbacks
        public final void a(ConnectionResult connectionResult) {
            if (connectionResult.C()) {
                BaseGmsClient baseGmsClient = BaseGmsClient.this;
                baseGmsClient.d(null, baseGmsClient.H());
            } else if (BaseGmsClient.this.f5961v != null) {
                BaseGmsClient.this.f5961v.O(connectionResult);
            }
        }
    }

    @KeepForSdk
    public interface SignOutCallbacks {
        @KeepForSdk
        void a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @KeepForSdk
    protected BaseGmsClient(Context context, Looper looper, int i8, BaseConnectionCallbacks baseConnectionCallbacks, BaseOnConnectionFailedListener baseOnConnectionFailedListener, String str) {
        GmsClientSupervisor gmsClientSupervisorB = GmsClientSupervisor.b(context);
        GoogleApiAvailabilityLight googleApiAvailabilityLightH = GoogleApiAvailabilityLight.h();
        Preconditions.k(baseConnectionCallbacks);
        Preconditions.k(baseOnConnectionFailedListener);
        this(context, looper, gmsClientSupervisorB, googleApiAvailabilityLightH, i8, baseConnectionCallbacks, baseOnConnectionFailedListener, str);
    }

    @VisibleForTesting
    @KeepForSdk
    protected BaseGmsClient(Context context, Looper looper, GmsClientSupervisor gmsClientSupervisor, GoogleApiAvailabilityLight googleApiAvailabilityLight, int i8, BaseConnectionCallbacks baseConnectionCallbacks, BaseOnConnectionFailedListener baseOnConnectionFailedListener, String str) {
        this.f5945f = null;
        this.f5952m = new Object();
        this.f5953n = new Object();
        this.f5957r = new ArrayList<>();
        this.f5959t = 1;
        this.f5965z = null;
        this.A = false;
        this.B = null;
        this.C = new AtomicInteger(0);
        Preconditions.l(context, "Context must not be null");
        this.f5947h = context;
        Preconditions.l(looper, "Looper must not be null");
        this.f5948i = looper;
        Preconditions.l(gmsClientSupervisor, "Supervisor must not be null");
        this.f5949j = gmsClientSupervisor;
        Preconditions.l(googleApiAvailabilityLight, "API availability must not be null");
        this.f5950k = googleApiAvailabilityLight;
        this.f5951l = new h(this, looper);
        this.f5962w = i8;
        this.f5960u = baseConnectionCallbacks;
        this.f5961v = baseOnConnectionFailedListener;
        this.f5963x = str;
    }

    static /* bridge */ /* synthetic */ void h0(BaseGmsClient baseGmsClient, zzj zzjVar) {
        baseGmsClient.B = zzjVar;
        if (baseGmsClient.X()) {
            ConnectionTelemetryConfiguration connectionTelemetryConfiguration = zzjVar.f6127j;
            RootTelemetryConfigManager.b().c(connectionTelemetryConfiguration == null ? null : connectionTelemetryConfiguration.F());
        }
    }

    static /* bridge */ /* synthetic */ void i0(BaseGmsClient baseGmsClient, int i8) {
        int i9;
        int i10;
        synchronized (baseGmsClient.f5952m) {
            i9 = baseGmsClient.f5959t;
        }
        if (i9 == 3) {
            baseGmsClient.A = true;
            i10 = 5;
        } else {
            i10 = 4;
        }
        Handler handler = baseGmsClient.f5951l;
        handler.sendMessage(handler.obtainMessage(i10, baseGmsClient.C.get(), 16));
    }

    static /* bridge */ /* synthetic */ boolean l0(BaseGmsClient baseGmsClient, int i8, int i9, IInterface iInterface) {
        synchronized (baseGmsClient.f5952m) {
            if (baseGmsClient.f5959t != i8) {
                return false;
            }
            baseGmsClient.n0(i9, iInterface);
            return true;
        }
    }

    static /* bridge */ /* synthetic */ boolean m0(BaseGmsClient baseGmsClient) {
        if (baseGmsClient.A || TextUtils.isEmpty(baseGmsClient.J()) || TextUtils.isEmpty(baseGmsClient.G())) {
            return false;
        }
        try {
            Class.forName(baseGmsClient.J());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n0(int i8, T t8) {
        zzu zzuVar;
        Preconditions.a((i8 == 4) == (t8 != null));
        synchronized (this.f5952m) {
            this.f5959t = i8;
            this.f5956q = t8;
            if (i8 == 1) {
                zze zzeVar = this.f5958s;
                if (zzeVar != null) {
                    GmsClientSupervisor gmsClientSupervisor = this.f5949j;
                    String strC = this.f5946g.c();
                    Preconditions.k(strC);
                    gmsClientSupervisor.e(strC, this.f5946g.b(), this.f5946g.a(), zzeVar, c0(), this.f5946g.d());
                    this.f5958s = null;
                }
            } else if (i8 == 2 || i8 == 3) {
                zze zzeVar2 = this.f5958s;
                if (zzeVar2 != null && (zzuVar = this.f5946g) != null) {
                    String strC2 = zzuVar.c();
                    String strB = zzuVar.b();
                    StringBuilder sb = new StringBuilder(String.valueOf(strC2).length() + 70 + String.valueOf(strB).length());
                    sb.append("Calling connect() while still connected, missing disconnect() for ");
                    sb.append(strC2);
                    sb.append(" on ");
                    sb.append(strB);
                    Log.e("GmsClient", sb.toString());
                    GmsClientSupervisor gmsClientSupervisor2 = this.f5949j;
                    String strC3 = this.f5946g.c();
                    Preconditions.k(strC3);
                    gmsClientSupervisor2.e(strC3, this.f5946g.b(), this.f5946g.a(), zzeVar2, c0(), this.f5946g.d());
                    this.C.incrementAndGet();
                }
                zze zzeVar3 = new zze(this, this.C.get());
                this.f5958s = zzeVar3;
                zzu zzuVar2 = (this.f5959t != 3 || G() == null) ? new zzu(L(), K(), false, GmsClientSupervisor.a(), N()) : new zzu(D().getPackageName(), G(), true, GmsClientSupervisor.a(), false);
                this.f5946g = zzuVar2;
                if (zzuVar2.d() && n() < 17895000) {
                    String strValueOf = String.valueOf(this.f5946g.c());
                    throw new IllegalStateException(strValueOf.length() != 0 ? "Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(strValueOf) : new String("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: "));
                }
                GmsClientSupervisor gmsClientSupervisor3 = this.f5949j;
                String strC4 = this.f5946g.c();
                Preconditions.k(strC4);
                if (!gmsClientSupervisor3.f(new zzn(strC4, this.f5946g.b(), this.f5946g.a(), this.f5946g.d()), zzeVar3, c0(), B())) {
                    String strC5 = this.f5946g.c();
                    String strB2 = this.f5946g.b();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(strC5).length() + 34 + String.valueOf(strB2).length());
                    sb2.append("unable to connect to service: ");
                    sb2.append(strC5);
                    sb2.append(" on ");
                    sb2.append(strB2);
                    Log.w("GmsClient", sb2.toString());
                    j0(16, null, this.C.get());
                }
            } else if (i8 == 4) {
                Preconditions.k(t8);
                P(t8);
            }
        }
    }

    @KeepForSdk
    public Feature[] A() {
        return E;
    }

    @KeepForSdk
    protected Executor B() {
        return null;
    }

    @KeepForSdk
    public Bundle C() {
        return null;
    }

    @KeepForSdk
    public final Context D() {
        return this.f5947h;
    }

    @KeepForSdk
    public int E() {
        return this.f5962w;
    }

    @KeepForSdk
    protected Bundle F() {
        return new Bundle();
    }

    @KeepForSdk
    protected String G() {
        return null;
    }

    @KeepForSdk
    protected Set<Scope> H() {
        return Collections.emptySet();
    }

    @KeepForSdk
    public final T I() throws DeadObjectException {
        T t8;
        synchronized (this.f5952m) {
            if (this.f5959t == 5) {
                throw new DeadObjectException();
            }
            w();
            t8 = this.f5956q;
            Preconditions.l(t8, "Client is connected but service is null");
        }
        return t8;
    }

    @KeepForSdk
    protected abstract String J();

    @KeepForSdk
    protected abstract String K();

    @KeepForSdk
    protected String L() {
        return "com.google.android.gms";
    }

    @KeepForSdk
    public ConnectionTelemetryConfiguration M() {
        zzj zzjVar = this.B;
        if (zzjVar == null) {
            return null;
        }
        return zzjVar.f6127j;
    }

    @KeepForSdk
    protected boolean N() {
        return n() >= 211700000;
    }

    @KeepForSdk
    public boolean O() {
        return this.B != null;
    }

    @KeepForSdk
    protected void P(T t8) {
        this.f5942c = System.currentTimeMillis();
    }

    @KeepForSdk
    protected void Q(ConnectionResult connectionResult) {
        this.f5943d = connectionResult.r();
        this.f5944e = System.currentTimeMillis();
    }

    @KeepForSdk
    protected void R(int i8) {
        this.f5940a = i8;
        this.f5941b = System.currentTimeMillis();
    }

    @KeepForSdk
    protected void S(int i8, IBinder iBinder, Bundle bundle, int i9) {
        Handler handler = this.f5951l;
        handler.sendMessage(handler.obtainMessage(1, i9, -1, new zzf(this, i8, iBinder, bundle)));
    }

    @KeepForSdk
    public boolean T() {
        return false;
    }

    @KeepForSdk
    public void U(String str) {
        this.f5964y = str;
    }

    @KeepForSdk
    public void V(int i8) {
        Handler handler = this.f5951l;
        handler.sendMessage(handler.obtainMessage(6, this.C.get(), i8));
    }

    @VisibleForTesting
    @KeepForSdk
    protected void W(ConnectionProgressReportCallbacks connectionProgressReportCallbacks, int i8, PendingIntent pendingIntent) {
        Preconditions.l(connectionProgressReportCallbacks, "Connection progress callbacks cannot be null.");
        this.f5955p = connectionProgressReportCallbacks;
        Handler handler = this.f5951l;
        handler.sendMessage(handler.obtainMessage(3, this.C.get(), i8, pendingIntent));
    }

    @KeepForSdk
    public boolean X() {
        return false;
    }

    @KeepForSdk
    public boolean a() {
        boolean z8;
        synchronized (this.f5952m) {
            z8 = this.f5959t == 4;
        }
        return z8;
    }

    @KeepForSdk
    public boolean b() {
        return false;
    }

    protected final String c0() {
        String str = this.f5963x;
        return str == null ? this.f5947h.getClass().getName() : str;
    }

    @KeepForSdk
    public void d(IAccountAccessor iAccountAccessor, Set<Scope> set) {
        Bundle bundleF = F();
        GetServiceRequest getServiceRequest = new GetServiceRequest(this.f5962w, this.f5964y);
        getServiceRequest.f5996j = this.f5947h.getPackageName();
        getServiceRequest.f5999m = bundleF;
        if (set != null) {
            getServiceRequest.f5998l = (Scope[]) set.toArray(new Scope[set.size()]);
        }
        if (t()) {
            Account accountZ = z();
            if (accountZ == null) {
                accountZ = new Account("<<default account>>", "com.google");
            }
            getServiceRequest.f6000n = accountZ;
            if (iAccountAccessor != null) {
                getServiceRequest.f5997k = iAccountAccessor.asBinder();
            }
        } else if (T()) {
            getServiceRequest.f6000n = z();
        }
        getServiceRequest.f6001o = E;
        getServiceRequest.f6002p = A();
        if (X()) {
            getServiceRequest.f6005s = true;
        }
        try {
            synchronized (this.f5953n) {
                IGmsServiceBroker iGmsServiceBroker = this.f5954o;
                if (iGmsServiceBroker != null) {
                    iGmsServiceBroker.w2(new zzd(this, this.C.get()), getServiceRequest);
                } else {
                    Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                }
            }
        } catch (DeadObjectException e8) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e8);
            V(3);
        } catch (RemoteException e9) {
            e = e9;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            S(8, null, null, this.C.get());
        } catch (SecurityException e10) {
            throw e10;
        } catch (RuntimeException e11) {
            e = e11;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            S(8, null, null, this.C.get());
        }
    }

    @KeepForSdk
    public void e() {
        this.C.incrementAndGet();
        synchronized (this.f5957r) {
            int size = this.f5957r.size();
            for (int i8 = 0; i8 < size; i8++) {
                this.f5957r.get(i8).d();
            }
            this.f5957r.clear();
        }
        synchronized (this.f5953n) {
            this.f5954o = null;
        }
        n0(1, null);
    }

    @KeepForSdk
    public void f(String str) {
        this.f5945f = str;
        e();
    }

    @KeepForSdk
    public boolean g() {
        boolean z8;
        synchronized (this.f5952m) {
            int i8 = this.f5959t;
            z8 = true;
            if (i8 != 2 && i8 != 3) {
                z8 = false;
            }
        }
        return z8;
    }

    @KeepForSdk
    public String h() {
        zzu zzuVar;
        if (!a() || (zzuVar = this.f5946g) == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
        return zzuVar.b();
    }

    @KeepForSdk
    public void i(ConnectionProgressReportCallbacks connectionProgressReportCallbacks) {
        Preconditions.l(connectionProgressReportCallbacks, "Connection progress callbacks cannot be null.");
        this.f5955p = connectionProgressReportCallbacks;
        n0(2, null);
    }

    @KeepForSdk
    public void j(SignOutCallbacks signOutCallbacks) {
        signOutCallbacks.a();
    }

    protected final void j0(int i8, Bundle bundle, int i9) {
        Handler handler = this.f5951l;
        handler.sendMessage(handler.obtainMessage(7, i9, -1, new zzg(this, i8, null)));
    }

    @KeepForSdk
    public void k(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int i8;
        T t8;
        IGmsServiceBroker iGmsServiceBroker;
        synchronized (this.f5952m) {
            i8 = this.f5959t;
            t8 = this.f5956q;
        }
        synchronized (this.f5953n) {
            iGmsServiceBroker = this.f5954o;
        }
        printWriter.append((CharSequence) str).append("mConnectState=");
        printWriter.print(i8 != 1 ? i8 != 2 ? i8 != 3 ? i8 != 4 ? i8 != 5 ? "UNKNOWN" : "DISCONNECTING" : "CONNECTED" : "LOCAL_CONNECTING" : "REMOTE_CONNECTING" : "DISCONNECTED");
        printWriter.append(" mService=");
        if (t8 == null) {
            printWriter.append("null");
        } else {
            printWriter.append((CharSequence) J()).append("@").append((CharSequence) Integer.toHexString(System.identityHashCode(t8.asBinder())));
        }
        printWriter.append(" mServiceBroker=");
        if (iGmsServiceBroker == null) {
            printWriter.println("null");
        } else {
            printWriter.append("IGmsServiceBroker@").println(Integer.toHexString(System.identityHashCode(iGmsServiceBroker.asBinder())));
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
        if (this.f5942c > 0) {
            PrintWriter printWriterAppend = printWriter.append((CharSequence) str).append("lastConnectedTime=");
            long j8 = this.f5942c;
            String str2 = simpleDateFormat.format(new Date(j8));
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 21);
            sb.append(j8);
            sb.append(" ");
            sb.append(str2);
            printWriterAppend.println(sb.toString());
        }
        if (this.f5941b > 0) {
            printWriter.append((CharSequence) str).append("lastSuspendedCause=");
            int i9 = this.f5940a;
            printWriter.append((CharSequence) (i9 != 1 ? i9 != 2 ? i9 != 3 ? String.valueOf(i9) : "CAUSE_DEAD_OBJECT_EXCEPTION" : "CAUSE_NETWORK_LOST" : "CAUSE_SERVICE_DISCONNECTED"));
            PrintWriter printWriterAppend2 = printWriter.append(" lastSuspendedTime=");
            long j9 = this.f5941b;
            String str3 = simpleDateFormat.format(new Date(j9));
            StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 21);
            sb2.append(j9);
            sb2.append(" ");
            sb2.append(str3);
            printWriterAppend2.println(sb2.toString());
        }
        if (this.f5944e > 0) {
            printWriter.append((CharSequence) str).append("lastFailedStatus=").append((CharSequence) CommonStatusCodes.a(this.f5943d));
            PrintWriter printWriterAppend3 = printWriter.append(" lastFailedTime=");
            long j10 = this.f5944e;
            String str4 = simpleDateFormat.format(new Date(j10));
            StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 21);
            sb3.append(j10);
            sb3.append(" ");
            sb3.append(str4);
            printWriterAppend3.println(sb3.toString());
        }
    }

    @KeepForSdk
    public boolean l() {
        return true;
    }

    @KeepForSdk
    public int n() {
        return GoogleApiAvailabilityLight.f5487a;
    }

    @KeepForSdk
    public final Feature[] o() {
        zzj zzjVar = this.B;
        if (zzjVar == null) {
            return null;
        }
        return zzjVar.f6125h;
    }

    @KeepForSdk
    public String r() {
        return this.f5945f;
    }

    @KeepForSdk
    public Intent s() {
        throw new UnsupportedOperationException("Not a sign in API");
    }

    @KeepForSdk
    public boolean t() {
        return false;
    }

    @KeepForSdk
    public void v() {
        int iJ = this.f5950k.j(this.f5947h, n());
        if (iJ == 0) {
            i(new LegacyClientCallbackAdapter());
        } else {
            n0(1, null);
            W(new LegacyClientCallbackAdapter(), iJ, null);
        }
    }

    @KeepForSdk
    protected final void w() {
        if (!a()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    @KeepForSdk
    protected abstract T x(IBinder iBinder);

    @KeepForSdk
    protected boolean y() {
        return false;
    }

    @KeepForSdk
    public Account z() {
        return null;
    }
}
