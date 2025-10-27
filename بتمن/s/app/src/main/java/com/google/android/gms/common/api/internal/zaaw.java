package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.zav;
import com.google.android.gms.signin.SignInOptions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.locks.Lock;

/* loaded from: classes.dex */
public final class zaaw implements zabf {

    /* renamed from: a, reason: collision with root package name */
    private final zabi f5753a;

    /* renamed from: b, reason: collision with root package name */
    private final Lock f5754b;

    /* renamed from: c, reason: collision with root package name */
    private final Context f5755c;

    /* renamed from: d, reason: collision with root package name */
    private final GoogleApiAvailabilityLight f5756d;

    /* renamed from: e, reason: collision with root package name */
    private ConnectionResult f5757e;

    /* renamed from: f, reason: collision with root package name */
    private int f5758f;

    /* renamed from: h, reason: collision with root package name */
    private int f5760h;

    /* renamed from: k, reason: collision with root package name */
    private com.google.android.gms.signin.zae f5763k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f5764l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f5765m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f5766n;

    /* renamed from: o, reason: collision with root package name */
    private IAccountAccessor f5767o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f5768p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f5769q;

    /* renamed from: r, reason: collision with root package name */
    private final ClientSettings f5770r;

    /* renamed from: s, reason: collision with root package name */
    private final Map<Api<?>, Boolean> f5771s;

    /* renamed from: t, reason: collision with root package name */
    private final Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zae, SignInOptions> f5772t;

    /* renamed from: g, reason: collision with root package name */
    private int f5759g = 0;

    /* renamed from: i, reason: collision with root package name */
    private final Bundle f5761i = new Bundle();

    /* renamed from: j, reason: collision with root package name */
    private final Set<Api.AnyClientKey> f5762j = new HashSet();

    /* renamed from: u, reason: collision with root package name */
    private final ArrayList<Future<?>> f5773u = new ArrayList<>();

    public zaaw(zabi zabiVar, ClientSettings clientSettings, Map<Api<?>, Boolean> map, GoogleApiAvailabilityLight googleApiAvailabilityLight, Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zae, SignInOptions> abstractClientBuilder, Lock lock, Context context) {
        this.f5753a = zabiVar;
        this.f5770r = clientSettings;
        this.f5771s = map;
        this.f5756d = googleApiAvailabilityLight;
        this.f5772t = abstractClientBuilder;
        this.f5754b = lock;
        this.f5755c = context;
    }

    static /* bridge */ /* synthetic */ void A(zaaw zaawVar, com.google.android.gms.signin.internal.zak zakVar) {
        if (zaawVar.n(0)) {
            ConnectionResult connectionResultR = zakVar.r();
            if (!connectionResultR.C()) {
                if (!zaawVar.p(connectionResultR)) {
                    zaawVar.k(connectionResultR);
                    return;
                } else {
                    zaawVar.h();
                    zaawVar.m();
                    return;
                }
            }
            zav zavVar = (zav) Preconditions.k(zakVar.t());
            ConnectionResult connectionResultR2 = zavVar.r();
            if (!connectionResultR2.C()) {
                String strValueOf = String.valueOf(connectionResultR2);
                Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(strValueOf), new Exception());
                zaawVar.k(connectionResultR2);
                return;
            }
            zaawVar.f5766n = true;
            zaawVar.f5767o = (IAccountAccessor) Preconditions.k(zavVar.t());
            zaawVar.f5768p = zavVar.u();
            zaawVar.f5769q = zavVar.y();
            zaawVar.m();
        }
    }

    private final void I() {
        ArrayList<Future<?>> arrayList = this.f5773u;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            arrayList.get(i8).cancel(true);
        }
        this.f5773u.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        this.f5765m = false;
        this.f5753a.f5808t.f5786m = Collections.emptySet();
        for (Api.AnyClientKey<?> anyClientKey : this.f5762j) {
            if (!this.f5753a.f5801m.containsKey(anyClientKey)) {
                this.f5753a.f5801m.put(anyClientKey, new ConnectionResult(17, null));
            }
        }
    }

    private final void i(boolean z8) {
        com.google.android.gms.signin.zae zaeVar = this.f5763k;
        if (zaeVar != null) {
            if (zaeVar.a() && z8) {
                zaeVar.q();
            }
            zaeVar.e();
            this.f5767o = null;
        }
    }

    private final void j() {
        this.f5753a.h();
        zabj.a().execute(new g(this));
        com.google.android.gms.signin.zae zaeVar = this.f5763k;
        if (zaeVar != null) {
            if (this.f5768p) {
                zaeVar.p((IAccountAccessor) Preconditions.k(this.f5767o), this.f5769q);
            }
            i(false);
        }
        Iterator<Api.AnyClientKey<?>> it = this.f5753a.f5801m.keySet().iterator();
        while (it.hasNext()) {
            ((Api.Client) Preconditions.k(this.f5753a.f5800l.get(it.next()))).e();
        }
        this.f5753a.f5809u.a(this.f5761i.isEmpty() ? null : this.f5761i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k(ConnectionResult connectionResult) {
        I();
        i(!connectionResult.y());
        this.f5753a.j(connectionResult);
        this.f5753a.f5809u.c(connectionResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(ConnectionResult connectionResult, Api<?> api, boolean z8) {
        int iA = api.c().a();
        if ((!z8 || connectionResult.y() || this.f5756d.c(connectionResult.r()) != null) && (this.f5757e == null || iA < this.f5758f)) {
            this.f5757e = connectionResult;
            this.f5758f = iA;
        }
        this.f5753a.f5801m.put(api.b(), connectionResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m() {
        if (this.f5760h != 0) {
            return;
        }
        if (!this.f5765m || this.f5766n) {
            ArrayList arrayList = new ArrayList();
            this.f5759g = 1;
            this.f5760h = this.f5753a.f5800l.size();
            for (Api.AnyClientKey<?> anyClientKey : this.f5753a.f5800l.keySet()) {
                if (!this.f5753a.f5801m.containsKey(anyClientKey)) {
                    arrayList.add(this.f5753a.f5800l.get(anyClientKey));
                } else if (o()) {
                    j();
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            this.f5773u.add(zabj.a().submit(new l(this, arrayList)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean n(int i8) {
        if (this.f5759g == i8) {
            return true;
        }
        Log.w("GACConnecting", this.f5753a.f5808t.l());
        Log.w("GACConnecting", "Unexpected callback in ".concat(toString()));
        int i9 = this.f5760h;
        StringBuilder sb = new StringBuilder(33);
        sb.append("mRemainingConnections=");
        sb.append(i9);
        Log.w("GACConnecting", sb.toString());
        String strQ = q(this.f5759g);
        String strQ2 = q(i8);
        StringBuilder sb2 = new StringBuilder(strQ.length() + 70 + strQ2.length());
        sb2.append("GoogleApiClient connecting is in step ");
        sb2.append(strQ);
        sb2.append(" but received callback for step ");
        sb2.append(strQ2);
        Log.e("GACConnecting", sb2.toString(), new Exception());
        k(new ConnectionResult(8, null));
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean o() {
        ConnectionResult connectionResult;
        int i8 = this.f5760h - 1;
        this.f5760h = i8;
        if (i8 > 0) {
            return false;
        }
        if (i8 < 0) {
            Log.w("GACConnecting", this.f5753a.f5808t.l());
            Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
            connectionResult = new ConnectionResult(8, null);
        } else {
            connectionResult = this.f5757e;
            if (connectionResult == null) {
                return true;
            }
            this.f5753a.f5807s = this.f5758f;
        }
        k(connectionResult);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean p(ConnectionResult connectionResult) {
        return this.f5764l && !connectionResult.y();
    }

    private static final String q(int i8) {
        return i8 != 0 ? "STEP_GETTING_REMOTE_SERVICE" : "STEP_SERVICE_BINDINGS_AND_SIGN_IN";
    }

    static /* bridge */ /* synthetic */ Set x(zaaw zaawVar) {
        ClientSettings clientSettings = zaawVar.f5770r;
        if (clientSettings == null) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet(clientSettings.f());
        Map<Api<?>, com.google.android.gms.common.internal.zab> mapJ = zaawVar.f5770r.j();
        for (Api<?> api : mapJ.keySet()) {
            if (!zaawVar.f5753a.f5801m.containsKey(api.b())) {
                hashSet.addAll(mapJ.get(api).f6081a);
            }
        }
        return hashSet;
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final void a(Bundle bundle) {
        if (n(1)) {
            if (bundle != null) {
                this.f5761i.putAll(bundle);
            }
            if (o()) {
                j();
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final void b() {
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final void c(ConnectionResult connectionResult, Api<?> api, boolean z8) {
        if (n(1)) {
            l(connectionResult, api, z8);
            if (o()) {
                j();
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final void d(int i8) {
        k(new ConnectionResult(8, null));
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [com.google.android.gms.common.api.Api$Client, com.google.android.gms.signin.zae] */
    @Override // com.google.android.gms.common.api.internal.zabf
    public final void e() {
        this.f5753a.f5801m.clear();
        this.f5765m = false;
        zaas zaasVar = null;
        this.f5757e = null;
        this.f5759g = 0;
        this.f5764l = true;
        this.f5766n = false;
        this.f5768p = false;
        HashMap map = new HashMap();
        boolean z8 = false;
        for (Api<?> api : this.f5771s.keySet()) {
            Api.Client client = (Api.Client) Preconditions.k(this.f5753a.f5800l.get(api.b()));
            z8 |= api.c().a() == 1;
            boolean zBooleanValue = this.f5771s.get(api).booleanValue();
            if (client.t()) {
                this.f5765m = true;
                if (zBooleanValue) {
                    this.f5762j.add(api.b());
                } else {
                    this.f5764l = false;
                }
            }
            map.put(client, new h(this, api, zBooleanValue));
        }
        if (z8) {
            this.f5765m = false;
        }
        if (this.f5765m) {
            Preconditions.k(this.f5770r);
            Preconditions.k(this.f5772t);
            this.f5770r.k(Integer.valueOf(System.identityHashCode(this.f5753a.f5808t)));
            o oVar = new o(this, zaasVar);
            Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zae, SignInOptions> abstractClientBuilder = this.f5772t;
            Context context = this.f5755c;
            Looper looperH = this.f5753a.f5808t.h();
            ClientSettings clientSettings = this.f5770r;
            this.f5763k = abstractClientBuilder.b(context, looperH, clientSettings, clientSettings.g(), oVar, oVar);
        }
        this.f5760h = this.f5753a.f5800l.size();
        this.f5773u.add(zabj.a().submit(new k(this, map)));
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final boolean f() {
        I();
        i(true);
        this.f5753a.j(null);
        return true;
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T g(T t8) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }
}
