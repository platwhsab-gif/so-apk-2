package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.signin.SignInOptions;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.Lock;

/* loaded from: classes.dex */
final class a implements zaca {

    /* renamed from: g, reason: collision with root package name */
    private final Context f5653g;

    /* renamed from: h, reason: collision with root package name */
    private final zabe f5654h;

    /* renamed from: i, reason: collision with root package name */
    private final Looper f5655i;

    /* renamed from: j, reason: collision with root package name */
    private final zabi f5656j;

    /* renamed from: k, reason: collision with root package name */
    private final zabi f5657k;

    /* renamed from: l, reason: collision with root package name */
    private final Map<Api.AnyClientKey<?>, zabi> f5658l;

    /* renamed from: n, reason: collision with root package name */
    private final Api.Client f5660n;

    /* renamed from: o, reason: collision with root package name */
    private Bundle f5661o;

    /* renamed from: s, reason: collision with root package name */
    private final Lock f5665s;

    /* renamed from: m, reason: collision with root package name */
    private final Set<SignInConnectionListener> f5659m = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: p, reason: collision with root package name */
    private ConnectionResult f5662p = null;

    /* renamed from: q, reason: collision with root package name */
    private ConnectionResult f5663q = null;

    /* renamed from: r, reason: collision with root package name */
    private boolean f5664r = false;

    /* renamed from: t, reason: collision with root package name */
    private int f5666t = 0;

    private a(Context context, zabe zabeVar, Lock lock, Looper looper, GoogleApiAvailabilityLight googleApiAvailabilityLight, Map<Api.AnyClientKey<?>, Api.Client> map, Map<Api.AnyClientKey<?>, Api.Client> map2, ClientSettings clientSettings, Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zae, SignInOptions> abstractClientBuilder, Api.Client client, ArrayList<zat> arrayList, ArrayList<zat> arrayList2, Map<Api<?>, Boolean> map3, Map<Api<?>, Boolean> map4) {
        this.f5653g = context;
        this.f5654h = zabeVar;
        this.f5665s = lock;
        this.f5655i = looper;
        this.f5660n = client;
        this.f5656j = new zabi(context, zabeVar, lock, looper, googleApiAvailabilityLight, map2, null, map4, null, arrayList2, new q0(this, null));
        this.f5657k = new zabi(context, zabeVar, lock, looper, googleApiAvailabilityLight, map, clientSettings, map3, abstractClientBuilder, arrayList, new r0(this, null));
        m.a aVar = new m.a();
        Iterator<Api.AnyClientKey<?>> it = map2.keySet().iterator();
        while (it.hasNext()) {
            aVar.put(it.next(), this.f5656j);
        }
        Iterator<Api.AnyClientKey<?>> it2 = map.keySet().iterator();
        while (it2.hasNext()) {
            aVar.put(it2.next(), this.f5657k);
        }
        this.f5658l = Collections.unmodifiableMap(aVar);
    }

    private final void f(ConnectionResult connectionResult) {
        int i8 = this.f5666t;
        if (i8 == 1) {
            g();
        } else if (i8 != 2) {
            Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
        } else {
            this.f5654h.c(connectionResult);
            g();
        }
        this.f5666t = 0;
    }

    private final void g() {
        Iterator<SignInConnectionListener> it = this.f5659m.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.f5659m.clear();
    }

    private final boolean h() {
        ConnectionResult connectionResult = this.f5663q;
        return connectionResult != null && connectionResult.r() == 4;
    }

    private final boolean i(BaseImplementation.ApiMethodImpl<? extends Result, ? extends Api.AnyClient> apiMethodImpl) {
        zabi zabiVar = this.f5658l.get(apiMethodImpl.r());
        Preconditions.l(zabiVar, "GoogleApiClient is not configured to use the API required for this call.");
        return zabiVar.equals(this.f5657k);
    }

    private static boolean j(ConnectionResult connectionResult) {
        return connectionResult != null && connectionResult.C();
    }

    public static a l(Context context, zabe zabeVar, Lock lock, Looper looper, GoogleApiAvailabilityLight googleApiAvailabilityLight, Map<Api.AnyClientKey<?>, Api.Client> map, ClientSettings clientSettings, Map<Api<?>, Boolean> map2, Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zae, SignInOptions> abstractClientBuilder, ArrayList<zat> arrayList) {
        m.a aVar = new m.a();
        m.a aVar2 = new m.a();
        Api.Client client = null;
        for (Map.Entry<Api.AnyClientKey<?>, Api.Client> entry : map.entrySet()) {
            Api.Client value = entry.getValue();
            if (true == value.b()) {
                client = value;
            }
            boolean zT = value.t();
            Api.AnyClientKey<?> key = entry.getKey();
            if (zT) {
                aVar.put(key, value);
            } else {
                aVar2.put(key, value);
            }
        }
        Preconditions.n(!aVar.isEmpty(), "CompositeGoogleApiClient should not be used without any APIs that require sign-in.");
        m.a aVar3 = new m.a();
        m.a aVar4 = new m.a();
        for (Api<?> api : map2.keySet()) {
            Api.AnyClientKey<?> anyClientKeyB = api.b();
            if (aVar.containsKey(anyClientKeyB)) {
                aVar3.put(api, map2.get(api));
            } else {
                if (!aVar2.containsKey(anyClientKeyB)) {
                    throw new IllegalStateException("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                }
                aVar4.put(api, map2.get(api));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            zat zatVar = arrayList.get(i8);
            if (aVar3.containsKey(zatVar.f5878g)) {
                arrayList2.add(zatVar);
            } else {
                if (!aVar4.containsKey(zatVar.f5878g)) {
                    throw new IllegalStateException("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                }
                arrayList3.add(zatVar);
            }
        }
        return new a(context, zabeVar, lock, looper, googleApiAvailabilityLight, aVar, aVar2, clientSettings, abstractClientBuilder, client, arrayList2, arrayList3, aVar3, aVar4);
    }

    static /* bridge */ /* synthetic */ void s(a aVar, int i8, boolean z8) {
        aVar.f5654h.b(i8, z8);
        aVar.f5663q = null;
        aVar.f5662p = null;
    }

    static /* bridge */ /* synthetic */ void t(a aVar, Bundle bundle) {
        Bundle bundle2 = aVar.f5661o;
        if (bundle2 == null) {
            aVar.f5661o = bundle;
        } else if (bundle != null) {
            bundle2.putAll(bundle);
        }
    }

    static /* bridge */ /* synthetic */ void u(a aVar) {
        ConnectionResult connectionResult;
        if (!j(aVar.f5662p)) {
            if (aVar.f5662p != null && j(aVar.f5663q)) {
                aVar.f5657k.d();
                aVar.f((ConnectionResult) Preconditions.k(aVar.f5662p));
                return;
            }
            ConnectionResult connectionResult2 = aVar.f5662p;
            if (connectionResult2 == null || (connectionResult = aVar.f5663q) == null) {
                return;
            }
            if (aVar.f5657k.f5807s < aVar.f5656j.f5807s) {
                connectionResult2 = connectionResult;
            }
            aVar.f(connectionResult2);
            return;
        }
        if (j(aVar.f5663q) || aVar.h()) {
            int i8 = aVar.f5666t;
            if (i8 == 1) {
                aVar.g();
            } else if (i8 != 2) {
                Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
            } else {
                ((zabe) Preconditions.k(aVar.f5654h)).a(aVar.f5661o);
                aVar.g();
            }
            aVar.f5666t = 0;
            return;
        }
        ConnectionResult connectionResult3 = aVar.f5663q;
        if (connectionResult3 != null) {
            if (aVar.f5666t == 1) {
                aVar.g();
            } else {
                aVar.f(connectionResult3);
                aVar.f5656j.d();
            }
        }
    }

    private final PendingIntent w() {
        if (this.f5660n == null) {
            return null;
        }
        return com.google.android.gms.internal.base.zal.a(this.f5653g, System.identityHashCode(this.f5654h), this.f5660n.s(), com.google.android.gms.internal.base.zal.f10092a | 134217728);
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final void a() {
        this.f5666t = 2;
        this.f5664r = false;
        this.f5663q = null;
        this.f5662p = null;
        this.f5656j.a();
        this.f5657k.a();
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T b(T t8) {
        if (!i(t8)) {
            return (T) this.f5656j.b(t8);
        }
        if (!h()) {
            return (T) this.f5657k.b(t8);
        }
        t8.v(new Status(4, (String) null, w()));
        return t8;
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final void c() {
        this.f5656j.c();
        this.f5657k.c();
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final void d() {
        this.f5663q = null;
        this.f5662p = null;
        this.f5666t = 0;
        this.f5656j.d();
        this.f5657k.d();
        g();
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.f5657k.e(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.f5656j.e(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
    }
}
