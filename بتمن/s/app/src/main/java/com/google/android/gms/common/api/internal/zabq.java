package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Api.ApiOptions;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.ArrayUtils;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/* loaded from: classes.dex */
public final class zabq<O extends Api.ApiOptions> implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener, zau {

    /* renamed from: h, reason: collision with root package name */
    private final Api.Client f5813h;

    /* renamed from: i, reason: collision with root package name */
    private final ApiKey<O> f5814i;

    /* renamed from: j, reason: collision with root package name */
    private final zaad f5815j;

    /* renamed from: m, reason: collision with root package name */
    private final int f5818m;

    /* renamed from: n, reason: collision with root package name */
    private final zact f5819n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f5820o;

    /* renamed from: s, reason: collision with root package name */
    final /* synthetic */ GoogleApiManager f5824s;

    /* renamed from: g, reason: collision with root package name */
    private final Queue<zai> f5812g = new LinkedList();

    /* renamed from: k, reason: collision with root package name */
    private final Set<zal> f5816k = new HashSet();

    /* renamed from: l, reason: collision with root package name */
    private final Map<ListenerHolder.ListenerKey<?>, zaci> f5817l = new HashMap();

    /* renamed from: p, reason: collision with root package name */
    private final List<y> f5821p = new ArrayList();

    /* renamed from: q, reason: collision with root package name */
    private ConnectionResult f5822q = null;

    /* renamed from: r, reason: collision with root package name */
    private int f5823r = 0;

    public zabq(GoogleApiManager googleApiManager, GoogleApi<O> googleApi) {
        this.f5824s = googleApiManager;
        Api.Client clientK = googleApi.k(googleApiManager.f5616v.getLooper(), this);
        this.f5813h = clientK;
        this.f5814i = googleApi.g();
        this.f5815j = new zaad();
        this.f5818m = googleApi.j();
        if (clientK.t()) {
            this.f5819n = googleApi.l(googleApiManager.f5607m, googleApiManager.f5616v);
        } else {
            this.f5819n = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Feature b(Feature[] featureArr) {
        if (featureArr != null && featureArr.length != 0) {
            Feature[] featureArrO = this.f5813h.o();
            if (featureArrO == null) {
                featureArrO = new Feature[0];
            }
            m.a aVar = new m.a(featureArrO.length);
            for (Feature feature : featureArrO) {
                aVar.put(feature.r(), Long.valueOf(feature.t()));
            }
            for (Feature feature2 : featureArr) {
                Long l8 = (Long) aVar.get(feature2.r());
                if (l8 == null || l8.longValue() < feature2.t()) {
                    return feature2;
                }
            }
        }
        return null;
    }

    private final void c(ConnectionResult connectionResult) {
        Iterator<zal> it = this.f5816k.iterator();
        while (it.hasNext()) {
            it.next().b(this.f5814i, connectionResult, Objects.a(connectionResult, ConnectionResult.f5470k) ? this.f5813h.h() : null);
        }
        this.f5816k.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(Status status) {
        Preconditions.d(this.f5824s.f5616v);
        e(status, null, false);
    }

    private final void e(Status status, Exception exc, boolean z8) {
        Preconditions.d(this.f5824s.f5616v);
        if ((status == null) == (exc == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator<zai> it = this.f5812g.iterator();
        while (it.hasNext()) {
            zai next = it.next();
            if (!z8 || next.f5867a == 2) {
                if (status != null) {
                    next.a(status);
                } else {
                    next.b(exc);
                }
                it.remove();
            }
        }
    }

    private final void f() {
        ArrayList arrayList = new ArrayList(this.f5812g);
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            zai zaiVar = (zai) arrayList.get(i8);
            if (!this.f5813h.a()) {
                return;
            }
            if (l(zaiVar)) {
                this.f5812g.remove(zaiVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        A();
        c(ConnectionResult.f5470k);
        k();
        Iterator<zaci> it = this.f5817l.values().iterator();
        while (it.hasNext()) {
            zaci next = it.next();
            if (b(next.f5837a.c()) == null) {
                try {
                    next.f5837a.d(this.f5813h, new TaskCompletionSource<>());
                } catch (DeadObjectException unused) {
                    C(3);
                    this.f5813h.f("DeadObjectException thrown while calling register listener method.");
                } catch (RemoteException unused2) {
                }
            }
            it.remove();
        }
        f();
        i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h(int i8) {
        A();
        this.f5820o = true;
        this.f5815j.e(i8, this.f5813h.r());
        GoogleApiManager googleApiManager = this.f5824s;
        googleApiManager.f5616v.sendMessageDelayed(Message.obtain(googleApiManager.f5616v, 9, this.f5814i), this.f5824s.f5601g);
        GoogleApiManager googleApiManager2 = this.f5824s;
        googleApiManager2.f5616v.sendMessageDelayed(Message.obtain(googleApiManager2.f5616v, 11, this.f5814i), this.f5824s.f5602h);
        this.f5824s.f5609o.c();
        Iterator<zaci> it = this.f5817l.values().iterator();
        while (it.hasNext()) {
            it.next().f5839c.run();
        }
    }

    private final void i() {
        this.f5824s.f5616v.removeMessages(12, this.f5814i);
        GoogleApiManager googleApiManager = this.f5824s;
        googleApiManager.f5616v.sendMessageDelayed(googleApiManager.f5616v.obtainMessage(12, this.f5814i), this.f5824s.f5603i);
    }

    private final void j(zai zaiVar) {
        zaiVar.d(this.f5815j, N());
        try {
            zaiVar.c(this);
        } catch (DeadObjectException unused) {
            C(1);
            this.f5813h.f("DeadObjectException thrown while running ApiCallRunner.");
        }
    }

    private final void k() {
        if (this.f5820o) {
            this.f5824s.f5616v.removeMessages(11, this.f5814i);
            this.f5824s.f5616v.removeMessages(9, this.f5814i);
            this.f5820o = false;
        }
    }

    private final boolean l(zai zaiVar) {
        if (!(zaiVar instanceof zac)) {
            j(zaiVar);
            return true;
        }
        zac zacVar = (zac) zaiVar;
        Feature featureB = b(zacVar.g(this));
        if (featureB == null) {
            j(zaiVar);
            return true;
        }
        String name = this.f5813h.getClass().getName();
        String strR = featureB.r();
        long jT = featureB.t();
        StringBuilder sb = new StringBuilder(name.length() + 77 + String.valueOf(strR).length());
        sb.append(name);
        sb.append(" could not execute call because it requires feature (");
        sb.append(strR);
        sb.append(", ");
        sb.append(jT);
        sb.append(").");
        Log.w("GoogleApiManager", sb.toString());
        if (!this.f5824s.f5617w || !zacVar.f(this)) {
            zacVar.b(new UnsupportedApiCallException(featureB));
            return true;
        }
        y yVar = new y(this.f5814i, featureB, null);
        int iIndexOf = this.f5821p.indexOf(yVar);
        if (iIndexOf >= 0) {
            y yVar2 = this.f5821p.get(iIndexOf);
            this.f5824s.f5616v.removeMessages(15, yVar2);
            GoogleApiManager googleApiManager = this.f5824s;
            googleApiManager.f5616v.sendMessageDelayed(Message.obtain(googleApiManager.f5616v, 15, yVar2), this.f5824s.f5601g);
            return false;
        }
        this.f5821p.add(yVar);
        GoogleApiManager googleApiManager2 = this.f5824s;
        googleApiManager2.f5616v.sendMessageDelayed(Message.obtain(googleApiManager2.f5616v, 15, yVar), this.f5824s.f5601g);
        GoogleApiManager googleApiManager3 = this.f5824s;
        googleApiManager3.f5616v.sendMessageDelayed(Message.obtain(googleApiManager3.f5616v, 16, yVar), this.f5824s.f5602h);
        ConnectionResult connectionResult = new ConnectionResult(2, null);
        if (m(connectionResult)) {
            return false;
        }
        this.f5824s.g(connectionResult, this.f5818m);
        return false;
    }

    private final boolean m(ConnectionResult connectionResult) {
        synchronized (GoogleApiManager.f5600z) {
            GoogleApiManager googleApiManager = this.f5824s;
            if (googleApiManager.f5613s == null || !googleApiManager.f5614t.contains(this.f5814i)) {
                return false;
            }
            this.f5824s.f5613s.s(connectionResult, this.f5818m);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean n(boolean z8) {
        Preconditions.d(this.f5824s.f5616v);
        if (!this.f5813h.a() || this.f5817l.size() != 0) {
            return false;
        }
        if (!this.f5815j.g()) {
            this.f5813h.f("Timing out service connection.");
            return true;
        }
        if (z8) {
            i();
        }
        return false;
    }

    static /* bridge */ /* synthetic */ void y(zabq zabqVar, y yVar) {
        if (zabqVar.f5821p.contains(yVar) && !zabqVar.f5820o) {
            if (zabqVar.f5813h.a()) {
                zabqVar.f();
            } else {
                zabqVar.B();
            }
        }
    }

    static /* bridge */ /* synthetic */ void z(zabq zabqVar, y yVar) {
        Feature[] featureArrG;
        if (zabqVar.f5821p.remove(yVar)) {
            zabqVar.f5824s.f5616v.removeMessages(15, yVar);
            zabqVar.f5824s.f5616v.removeMessages(16, yVar);
            Feature feature = yVar.f5743b;
            ArrayList arrayList = new ArrayList(zabqVar.f5812g.size());
            for (zai zaiVar : zabqVar.f5812g) {
                if ((zaiVar instanceof zac) && (featureArrG = ((zac) zaiVar).g(zabqVar)) != null && ArrayUtils.b(featureArrG, feature)) {
                    arrayList.add(zaiVar);
                }
            }
            int size = arrayList.size();
            for (int i8 = 0; i8 < size; i8++) {
                zai zaiVar2 = (zai) arrayList.get(i8);
                zabqVar.f5812g.remove(zaiVar2);
                zaiVar2.b(new UnsupportedApiCallException(feature));
            }
        }
    }

    public final void A() {
        Preconditions.d(this.f5824s.f5616v);
        this.f5822q = null;
    }

    public final void B() {
        ConnectionResult connectionResult;
        Preconditions.d(this.f5824s.f5616v);
        if (this.f5813h.a() || this.f5813h.g()) {
            return;
        }
        try {
            GoogleApiManager googleApiManager = this.f5824s;
            int iB = googleApiManager.f5609o.b(googleApiManager.f5607m, this.f5813h);
            if (iB != 0) {
                ConnectionResult connectionResult2 = new ConnectionResult(iB, null);
                String name = this.f5813h.getClass().getName();
                String string = connectionResult2.toString();
                StringBuilder sb = new StringBuilder(name.length() + 35 + string.length());
                sb.append("The service for ");
                sb.append(name);
                sb.append(" is not available: ");
                sb.append(string);
                Log.w("GoogleApiManager", sb.toString());
                F(connectionResult2, null);
                return;
            }
            GoogleApiManager googleApiManager2 = this.f5824s;
            Api.Client client = this.f5813h;
            a0 a0Var = new a0(googleApiManager2, client, this.f5814i);
            if (client.t()) {
                ((zact) Preconditions.k(this.f5819n)).r0(a0Var);
            }
            try {
                this.f5813h.i(a0Var);
            } catch (SecurityException e8) {
                e = e8;
                connectionResult = new ConnectionResult(10);
                F(connectionResult, e);
            }
        } catch (IllegalStateException e9) {
            e = e9;
            connectionResult = new ConnectionResult(10);
        }
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void C(int i8) {
        if (Looper.myLooper() == this.f5824s.f5616v.getLooper()) {
            h(i8);
        } else {
            this.f5824s.f5616v.post(new v(this, i8));
        }
    }

    public final void D(zai zaiVar) {
        Preconditions.d(this.f5824s.f5616v);
        if (this.f5813h.a()) {
            if (l(zaiVar)) {
                i();
                return;
            } else {
                this.f5812g.add(zaiVar);
                return;
            }
        }
        this.f5812g.add(zaiVar);
        ConnectionResult connectionResult = this.f5822q;
        if (connectionResult == null || !connectionResult.y()) {
            B();
        } else {
            F(this.f5822q, null);
        }
    }

    final void E() {
        this.f5823r++;
    }

    public final void F(ConnectionResult connectionResult, Exception exc) {
        Preconditions.d(this.f5824s.f5616v);
        zact zactVar = this.f5819n;
        if (zactVar != null) {
            zactVar.t0();
        }
        A();
        this.f5824s.f5609o.c();
        c(connectionResult);
        if ((this.f5813h instanceof com.google.android.gms.common.internal.service.zap) && connectionResult.r() != 24) {
            this.f5824s.f5604j = true;
            GoogleApiManager googleApiManager = this.f5824s;
            googleApiManager.f5616v.sendMessageDelayed(googleApiManager.f5616v.obtainMessage(19), 300000L);
        }
        if (connectionResult.r() == 4) {
            d(GoogleApiManager.f5599y);
            return;
        }
        if (this.f5812g.isEmpty()) {
            this.f5822q = connectionResult;
            return;
        }
        if (exc != null) {
            Preconditions.d(this.f5824s.f5616v);
            e(null, exc, false);
            return;
        }
        if (!this.f5824s.f5617w) {
            d(GoogleApiManager.h(this.f5814i, connectionResult));
            return;
        }
        e(GoogleApiManager.h(this.f5814i, connectionResult), null, true);
        if (this.f5812g.isEmpty() || m(connectionResult) || this.f5824s.g(connectionResult, this.f5818m)) {
            return;
        }
        if (connectionResult.r() == 18) {
            this.f5820o = true;
        }
        if (!this.f5820o) {
            d(GoogleApiManager.h(this.f5814i, connectionResult));
        } else {
            GoogleApiManager googleApiManager2 = this.f5824s;
            googleApiManager2.f5616v.sendMessageDelayed(Message.obtain(googleApiManager2.f5616v, 9, this.f5814i), this.f5824s.f5601g);
        }
    }

    public final void G(ConnectionResult connectionResult) {
        Preconditions.d(this.f5824s.f5616v);
        Api.Client client = this.f5813h;
        String name = client.getClass().getName();
        String strValueOf = String.valueOf(connectionResult);
        StringBuilder sb = new StringBuilder(name.length() + 25 + strValueOf.length());
        sb.append("onSignInFailed for ");
        sb.append(name);
        sb.append(" with ");
        sb.append(strValueOf);
        client.f(sb.toString());
        F(connectionResult, null);
    }

    public final void H(zal zalVar) {
        Preconditions.d(this.f5824s.f5616v);
        this.f5816k.add(zalVar);
    }

    public final void I() {
        Preconditions.d(this.f5824s.f5616v);
        if (this.f5820o) {
            B();
        }
    }

    public final void J() {
        Preconditions.d(this.f5824s.f5616v);
        d(GoogleApiManager.f5598x);
        this.f5815j.f();
        for (ListenerHolder.ListenerKey listenerKey : (ListenerHolder.ListenerKey[]) this.f5817l.keySet().toArray(new ListenerHolder.ListenerKey[0])) {
            D(new zah(listenerKey, new TaskCompletionSource()));
        }
        c(new ConnectionResult(4));
        if (this.f5813h.a()) {
            this.f5813h.j(new x(this));
        }
    }

    public final void K() {
        Preconditions.d(this.f5824s.f5616v);
        if (this.f5820o) {
            k();
            GoogleApiManager googleApiManager = this.f5824s;
            d(googleApiManager.f5608n.i(googleApiManager.f5607m) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.") : new Status(22, "API failed to connect while resuming due to an unknown error."));
            this.f5813h.f("Timing out connection while resuming.");
        }
    }

    final boolean M() {
        return this.f5813h.a();
    }

    public final boolean N() {
        return this.f5813h.t();
    }

    @Override // com.google.android.gms.common.api.internal.OnConnectionFailedListener
    public final void O(ConnectionResult connectionResult) {
        F(connectionResult, null);
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void T(Bundle bundle) {
        if (Looper.myLooper() == this.f5824s.f5616v.getLooper()) {
            g();
        } else {
            this.f5824s.f5616v.post(new u(this));
        }
    }

    @Override // com.google.android.gms.common.api.internal.zau
    public final void Z(ConnectionResult connectionResult, Api<?> api, boolean z8) {
        throw null;
    }

    public final boolean a() {
        return n(true);
    }

    public final int o() {
        return this.f5818m;
    }

    final int p() {
        return this.f5823r;
    }

    public final ConnectionResult q() {
        Preconditions.d(this.f5824s.f5616v);
        return this.f5822q;
    }

    public final Api.Client s() {
        return this.f5813h;
    }

    public final Map<ListenerHolder.ListenerKey<?>, zaci> u() {
        return this.f5817l;
    }
}
