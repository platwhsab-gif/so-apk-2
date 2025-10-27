package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.signin.SignInOptions;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

/* loaded from: classes.dex */
public final class zabi implements zaca, zau {

    /* renamed from: g, reason: collision with root package name */
    private final Lock f5795g;

    /* renamed from: h, reason: collision with root package name */
    private final Condition f5796h;

    /* renamed from: i, reason: collision with root package name */
    private final Context f5797i;

    /* renamed from: j, reason: collision with root package name */
    private final GoogleApiAvailabilityLight f5798j;

    /* renamed from: k, reason: collision with root package name */
    private final s f5799k;

    /* renamed from: l, reason: collision with root package name */
    final Map<Api.AnyClientKey<?>, Api.Client> f5800l;

    /* renamed from: n, reason: collision with root package name */
    final ClientSettings f5802n;

    /* renamed from: o, reason: collision with root package name */
    final Map<Api<?>, Boolean> f5803o;

    /* renamed from: p, reason: collision with root package name */
    final Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zae, SignInOptions> f5804p;

    /* renamed from: q, reason: collision with root package name */
    private volatile zabf f5805q;

    /* renamed from: s, reason: collision with root package name */
    int f5807s;

    /* renamed from: t, reason: collision with root package name */
    final zabe f5808t;

    /* renamed from: u, reason: collision with root package name */
    final zabz f5809u;

    /* renamed from: m, reason: collision with root package name */
    final Map<Api.AnyClientKey<?>, ConnectionResult> f5801m = new HashMap();

    /* renamed from: r, reason: collision with root package name */
    private ConnectionResult f5806r = null;

    public zabi(Context context, zabe zabeVar, Lock lock, Looper looper, GoogleApiAvailabilityLight googleApiAvailabilityLight, Map<Api.AnyClientKey<?>, Api.Client> map, ClientSettings clientSettings, Map<Api<?>, Boolean> map2, Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zae, SignInOptions> abstractClientBuilder, ArrayList<zat> arrayList, zabz zabzVar) {
        this.f5797i = context;
        this.f5795g = lock;
        this.f5798j = googleApiAvailabilityLight;
        this.f5800l = map;
        this.f5802n = clientSettings;
        this.f5803o = map2;
        this.f5804p = abstractClientBuilder;
        this.f5808t = zabeVar;
        this.f5809u = zabzVar;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            arrayList.get(i8).a(this);
        }
        this.f5799k = new s(this, looper);
        this.f5796h = lock.newCondition();
        this.f5805q = new zaax(this);
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void C(int i8) {
        this.f5795g.lock();
        try {
            this.f5805q.d(i8);
        } finally {
            this.f5795g.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void T(Bundle bundle) {
        this.f5795g.lock();
        try {
            this.f5805q.a(bundle);
        } finally {
            this.f5795g.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zau
    public final void Z(ConnectionResult connectionResult, Api<?> api, boolean z8) {
        this.f5795g.lock();
        try {
            this.f5805q.c(connectionResult, api, z8);
        } finally {
            this.f5795g.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final void a() {
        this.f5805q.b();
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T b(T t8) {
        t8.l();
        return (T) this.f5805q.g(t8);
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final void c() {
        if (this.f5805q instanceof zaaj) {
            ((zaaj) this.f5805q).i();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final void d() {
        if (this.f5805q.f()) {
            this.f5801m.clear();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String strConcat = String.valueOf(str).concat("  ");
        printWriter.append((CharSequence) str).append("mState=").println(this.f5805q);
        for (Api<?> api : this.f5803o.keySet()) {
            printWriter.append((CharSequence) str).append((CharSequence) api.d()).println(":");
            ((Api.Client) Preconditions.k(this.f5800l.get(api.b()))).k(strConcat, fileDescriptor, printWriter, strArr);
        }
    }

    final void h() {
        this.f5795g.lock();
        try {
            this.f5808t.o();
            this.f5805q = new zaaj(this);
            this.f5805q.e();
            this.f5796h.signalAll();
        } finally {
            this.f5795g.unlock();
        }
    }

    final void i() {
        this.f5795g.lock();
        try {
            this.f5805q = new zaaw(this, this.f5802n, this.f5803o, this.f5798j, this.f5804p, this.f5795g, this.f5797i);
            this.f5805q.e();
            this.f5796h.signalAll();
        } finally {
            this.f5795g.unlock();
        }
    }

    final void j(ConnectionResult connectionResult) {
        this.f5795g.lock();
        try {
            this.f5806r = connectionResult;
            this.f5805q = new zaax(this);
            this.f5805q.e();
            this.f5796h.signalAll();
        } finally {
            this.f5795g.unlock();
        }
    }

    final void k(r rVar) {
        this.f5799k.sendMessage(this.f5799k.obtainMessage(1, rVar));
    }

    final void l(RuntimeException runtimeException) {
        this.f5799k.sendMessage(this.f5799k.obtainMessage(2, runtimeException));
    }
}
