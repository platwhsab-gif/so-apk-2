package com.google.android.gms.common.api.internal;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.internal.GmsClientSupervisor;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfigManager;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.common.internal.TelemetryLogging;
import com.google.android.gms.common.internal.TelemetryLoggingClient;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.internal.base.zaq;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

@ShowFirstParty
@KeepForSdk
/* loaded from: classes.dex */
public class GoogleApiManager implements Handler.Callback {
    private static GoogleApiManager A;

    /* renamed from: x, reason: collision with root package name */
    public static final Status f5598x = new Status(4, "Sign-out occurred while this API call was in progress.");

    /* renamed from: y, reason: collision with root package name */
    private static final Status f5599y = new Status(4, "The user must be signed in to make this API call.");

    /* renamed from: z, reason: collision with root package name */
    private static final Object f5600z = new Object();

    /* renamed from: k, reason: collision with root package name */
    private TelemetryData f5605k;

    /* renamed from: l, reason: collision with root package name */
    private TelemetryLoggingClient f5606l;

    /* renamed from: m, reason: collision with root package name */
    private final Context f5607m;

    /* renamed from: n, reason: collision with root package name */
    private final GoogleApiAvailability f5608n;

    /* renamed from: o, reason: collision with root package name */
    private final com.google.android.gms.common.internal.zal f5609o;

    /* renamed from: v, reason: collision with root package name */
    private final Handler f5616v;

    /* renamed from: w, reason: collision with root package name */
    private volatile boolean f5617w;

    /* renamed from: g, reason: collision with root package name */
    private long f5601g = 5000;

    /* renamed from: h, reason: collision with root package name */
    private long f5602h = 120000;

    /* renamed from: i, reason: collision with root package name */
    private long f5603i = 10000;

    /* renamed from: j, reason: collision with root package name */
    private boolean f5604j = false;

    /* renamed from: p, reason: collision with root package name */
    private final AtomicInteger f5610p = new AtomicInteger(1);

    /* renamed from: q, reason: collision with root package name */
    private final AtomicInteger f5611q = new AtomicInteger(0);

    /* renamed from: r, reason: collision with root package name */
    private final Map<ApiKey<?>, zabq<?>> f5612r = new ConcurrentHashMap(5, 0.75f, 1);

    /* renamed from: s, reason: collision with root package name */
    private zaae f5613s = null;

    /* renamed from: t, reason: collision with root package name */
    private final Set<ApiKey<?>> f5614t = new m.b();

    /* renamed from: u, reason: collision with root package name */
    private final Set<ApiKey<?>> f5615u = new m.b();

    @KeepForSdk
    private GoogleApiManager(Context context, Looper looper, GoogleApiAvailability googleApiAvailability) {
        this.f5617w = true;
        this.f5607m = context;
        zaq zaqVar = new zaq(looper, this);
        this.f5616v = zaqVar;
        this.f5608n = googleApiAvailability;
        this.f5609o = new com.google.android.gms.common.internal.zal(googleApiAvailability);
        if (DeviceProperties.a(context)) {
            this.f5617w = false;
        }
        zaqVar.sendMessage(zaqVar.obtainMessage(6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Status h(ApiKey<?> apiKey, ConnectionResult connectionResult) {
        String strB = apiKey.b();
        String strValueOf = String.valueOf(connectionResult);
        StringBuilder sb = new StringBuilder(String.valueOf(strB).length() + 63 + strValueOf.length());
        sb.append("API: ");
        sb.append(strB);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(strValueOf);
        return new Status(connectionResult, sb.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final zabq<?> i(GoogleApi<?> googleApi) {
        Object objG = googleApi.g();
        zabq<?> zabqVar = this.f5612r.get(objG);
        if (zabqVar == null) {
            zabqVar = new zabq<>(this, googleApi);
            this.f5612r.put(objG, zabqVar);
        }
        if (zabqVar.N()) {
            this.f5615u.add(objG);
        }
        zabqVar.B();
        return zabqVar;
    }

    private final TelemetryLoggingClient j() {
        if (this.f5606l == null) {
            this.f5606l = TelemetryLogging.a(this.f5607m);
        }
        return this.f5606l;
    }

    private final void k() {
        TelemetryData telemetryData = this.f5605k;
        if (telemetryData != null) {
            if (telemetryData.r() > 0 || f()) {
                j().b(telemetryData);
            }
            this.f5605k = null;
        }
    }

    private final <T> void l(TaskCompletionSource<T> taskCompletionSource, int i8, GoogleApi googleApi) {
        b0 b0VarB;
        if (i8 == 0 || (b0VarB = b0.b(this, i8, googleApi.g())) == null) {
            return;
        }
        Task<T> taskA = taskCompletionSource.a();
        final Handler handler = this.f5616v;
        handler.getClass();
        taskA.c(new Executor() { // from class: com.google.android.gms.common.api.internal.zabk
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                handler.post(runnable);
            }
        }, b0VarB);
    }

    public static GoogleApiManager x(Context context) {
        GoogleApiManager googleApiManager;
        synchronized (f5600z) {
            if (A == null) {
                A = new GoogleApiManager(context.getApplicationContext(), GmsClientSupervisor.c().getLooper(), GoogleApiAvailability.p());
            }
            googleApiManager = A;
        }
        return googleApiManager;
    }

    public final <O extends Api.ApiOptions> void D(GoogleApi<O> googleApi, int i8, BaseImplementation.ApiMethodImpl<? extends Result, Api.AnyClient> apiMethodImpl) {
        zae zaeVar = new zae(i8, apiMethodImpl);
        Handler handler = this.f5616v;
        handler.sendMessage(handler.obtainMessage(4, new zach(zaeVar, this.f5611q.get(), googleApi)));
    }

    public final <O extends Api.ApiOptions, ResultT> void E(GoogleApi<O> googleApi, int i8, TaskApiCall<Api.AnyClient, ResultT> taskApiCall, TaskCompletionSource<ResultT> taskCompletionSource, StatusExceptionMapper statusExceptionMapper) {
        l(taskCompletionSource, taskApiCall.d(), googleApi);
        zag zagVar = new zag(i8, taskApiCall, taskCompletionSource, statusExceptionMapper);
        Handler handler = this.f5616v;
        handler.sendMessage(handler.obtainMessage(4, new zach(zagVar, this.f5611q.get(), googleApi)));
    }

    final void F(MethodInvocation methodInvocation, int i8, long j8, int i9) {
        Handler handler = this.f5616v;
        handler.sendMessage(handler.obtainMessage(18, new c0(methodInvocation, i8, j8, i9)));
    }

    public final void G(ConnectionResult connectionResult, int i8) {
        if (g(connectionResult, i8)) {
            return;
        }
        Handler handler = this.f5616v;
        handler.sendMessage(handler.obtainMessage(5, i8, 0, connectionResult));
    }

    public final void a() {
        Handler handler = this.f5616v;
        handler.sendMessage(handler.obtainMessage(3));
    }

    public final void b(GoogleApi<?> googleApi) {
        Handler handler = this.f5616v;
        handler.sendMessage(handler.obtainMessage(7, googleApi));
    }

    public final void c(zaae zaaeVar) {
        synchronized (f5600z) {
            if (this.f5613s != zaaeVar) {
                this.f5613s = zaaeVar;
                this.f5614t.clear();
            }
            this.f5614t.addAll(zaaeVar.t());
        }
    }

    final void d(zaae zaaeVar) {
        synchronized (f5600z) {
            if (this.f5613s == zaaeVar) {
                this.f5613s = null;
                this.f5614t.clear();
            }
        }
    }

    final boolean f() {
        if (this.f5604j) {
            return false;
        }
        RootTelemetryConfiguration rootTelemetryConfigurationA = RootTelemetryConfigManager.b().a();
        if (rootTelemetryConfigurationA != null && !rootTelemetryConfigurationA.u()) {
            return false;
        }
        int iA = this.f5609o.a(this.f5607m, 203400000);
        return iA == -1 || iA == 0;
    }

    final boolean g(ConnectionResult connectionResult, int i8) {
        return this.f5608n.z(this.f5607m, connectionResult, i8);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        TaskCompletionSource<Boolean> taskCompletionSourceB;
        Boolean boolValueOf;
        int i8 = message.what;
        zabq<?> zabqVar = null;
        switch (i8) {
            case 1:
                this.f5603i = true == ((Boolean) message.obj).booleanValue() ? 10000L : 300000L;
                this.f5616v.removeMessages(12);
                for (ApiKey<?> apiKey : this.f5612r.keySet()) {
                    Handler handler = this.f5616v;
                    handler.sendMessageDelayed(handler.obtainMessage(12, apiKey), this.f5603i);
                }
                return true;
            case 2:
                zal zalVar = (zal) message.obj;
                Iterator<ApiKey<?>> it = zalVar.a().iterator();
                while (true) {
                    if (it.hasNext()) {
                        ApiKey<?> next = it.next();
                        zabq<?> zabqVar2 = this.f5612r.get(next);
                        if (zabqVar2 == null) {
                            zalVar.b(next, new ConnectionResult(13), null);
                        } else if (zabqVar2.M()) {
                            zalVar.b(next, ConnectionResult.f5470k, zabqVar2.s().h());
                        } else {
                            ConnectionResult connectionResultQ = zabqVar2.q();
                            if (connectionResultQ != null) {
                                zalVar.b(next, connectionResultQ, null);
                            } else {
                                zabqVar2.H(zalVar);
                                zabqVar2.B();
                            }
                        }
                    }
                }
                return true;
            case 3:
                for (zabq<?> zabqVar3 : this.f5612r.values()) {
                    zabqVar3.A();
                    zabqVar3.B();
                }
                return true;
            case 4:
            case 8:
            case 13:
                zach zachVar = (zach) message.obj;
                zabq<?> zabqVarI = this.f5612r.get(zachVar.f5836c.g());
                if (zabqVarI == null) {
                    zabqVarI = i(zachVar.f5836c);
                }
                if (!zabqVarI.N() || this.f5611q.get() == zachVar.f5835b) {
                    zabqVarI.D(zachVar.f5834a);
                } else {
                    zachVar.f5834a.a(f5598x);
                    zabqVarI.J();
                }
                return true;
            case 5:
                int i9 = message.arg1;
                ConnectionResult connectionResult = (ConnectionResult) message.obj;
                Iterator<zabq<?>> it2 = this.f5612r.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        zabq<?> next2 = it2.next();
                        if (next2.o() == i9) {
                            zabqVar = next2;
                        }
                    }
                }
                if (zabqVar == null) {
                    StringBuilder sb = new StringBuilder(76);
                    sb.append("Could not find API instance ");
                    sb.append(i9);
                    sb.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb.toString(), new Exception());
                } else if (connectionResult.r() == 13) {
                    String strG = this.f5608n.g(connectionResult.r());
                    String strT = connectionResult.t();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(strG).length() + 69 + String.valueOf(strT).length());
                    sb2.append("Error resolution was canceled by the user, original error message: ");
                    sb2.append(strG);
                    sb2.append(": ");
                    sb2.append(strT);
                    zabqVar.d(new Status(17, sb2.toString()));
                } else {
                    zabqVar.d(h(((zabq) zabqVar).f5814i, connectionResult));
                }
                return true;
            case 6:
                if (this.f5607m.getApplicationContext() instanceof Application) {
                    BackgroundDetector.c((Application) this.f5607m.getApplicationContext());
                    BackgroundDetector.b().a(new t(this));
                    if (!BackgroundDetector.b().e(true)) {
                        this.f5603i = 300000L;
                    }
                }
                return true;
            case 7:
                i((GoogleApi) message.obj);
                return true;
            case 9:
                if (this.f5612r.containsKey(message.obj)) {
                    this.f5612r.get(message.obj).I();
                }
                return true;
            case 10:
                Iterator<ApiKey<?>> it3 = this.f5615u.iterator();
                while (it3.hasNext()) {
                    zabq<?> zabqVarRemove = this.f5612r.remove(it3.next());
                    if (zabqVarRemove != null) {
                        zabqVarRemove.J();
                    }
                }
                this.f5615u.clear();
                return true;
            case 11:
                if (this.f5612r.containsKey(message.obj)) {
                    this.f5612r.get(message.obj).K();
                }
                return true;
            case 12:
                if (this.f5612r.containsKey(message.obj)) {
                    this.f5612r.get(message.obj).a();
                }
                return true;
            case 14:
                d dVar = (d) message.obj;
                ApiKey<?> apiKeyA = dVar.a();
                if (this.f5612r.containsKey(apiKeyA)) {
                    boolean zN = this.f5612r.get(apiKeyA).n(false);
                    taskCompletionSourceB = dVar.b();
                    boolValueOf = Boolean.valueOf(zN);
                } else {
                    taskCompletionSourceB = dVar.b();
                    boolValueOf = Boolean.FALSE;
                }
                taskCompletionSourceB.c(boolValueOf);
                return true;
            case 15:
                y yVar = (y) message.obj;
                if (this.f5612r.containsKey(yVar.f5742a)) {
                    zabq.y(this.f5612r.get(yVar.f5742a), yVar);
                }
                return true;
            case 16:
                y yVar2 = (y) message.obj;
                if (this.f5612r.containsKey(yVar2.f5742a)) {
                    zabq.z(this.f5612r.get(yVar2.f5742a), yVar2);
                }
                return true;
            case 17:
                k();
                return true;
            case 18:
                c0 c0Var = (c0) message.obj;
                if (c0Var.f5684c == 0) {
                    j().b(new TelemetryData(c0Var.f5683b, Arrays.asList(c0Var.f5682a)));
                } else {
                    TelemetryData telemetryData = this.f5605k;
                    if (telemetryData != null) {
                        List<MethodInvocation> listT = telemetryData.t();
                        if (telemetryData.r() != c0Var.f5683b || (listT != null && listT.size() >= c0Var.f5685d)) {
                            this.f5616v.removeMessages(17);
                            k();
                        } else {
                            this.f5605k.u(c0Var.f5682a);
                        }
                    }
                    if (this.f5605k == null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(c0Var.f5682a);
                        this.f5605k = new TelemetryData(c0Var.f5683b, arrayList);
                        Handler handler2 = this.f5616v;
                        handler2.sendMessageDelayed(handler2.obtainMessage(17), c0Var.f5684c);
                    }
                }
                return true;
            case 19:
                this.f5604j = false;
                return true;
            default:
                StringBuilder sb3 = new StringBuilder(31);
                sb3.append("Unknown message id: ");
                sb3.append(i8);
                Log.w("GoogleApiManager", sb3.toString());
                return false;
        }
    }

    public final int m() {
        return this.f5610p.getAndIncrement();
    }

    final zabq w(ApiKey<?> apiKey) {
        return this.f5612r.get(apiKey);
    }
}
