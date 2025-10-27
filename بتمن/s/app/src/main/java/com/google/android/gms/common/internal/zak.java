package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class zak implements Handler.Callback {

    /* renamed from: g, reason: collision with root package name */
    private final zaj f6084g;

    /* renamed from: h, reason: collision with root package name */
    private final ArrayList<GoogleApiClient.ConnectionCallbacks> f6085h;

    /* renamed from: i, reason: collision with root package name */
    @VisibleForTesting
    final ArrayList<GoogleApiClient.ConnectionCallbacks> f6086i;

    /* renamed from: j, reason: collision with root package name */
    private final ArrayList<GoogleApiClient.OnConnectionFailedListener> f6087j;

    /* renamed from: k, reason: collision with root package name */
    private volatile boolean f6088k;

    /* renamed from: l, reason: collision with root package name */
    private final AtomicInteger f6089l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f6090m;

    /* renamed from: n, reason: collision with root package name */
    private final Handler f6091n;

    /* renamed from: o, reason: collision with root package name */
    private final Object f6092o;

    public final void a() {
        this.f6088k = false;
        this.f6089l.incrementAndGet();
    }

    public final void b() {
        this.f6088k = true;
    }

    @VisibleForTesting
    public final void c(ConnectionResult connectionResult) {
        Preconditions.e(this.f6091n, "onConnectionFailure must only be called on the Handler thread");
        this.f6091n.removeMessages(1);
        synchronized (this.f6092o) {
            ArrayList arrayList = new ArrayList(this.f6087j);
            int i8 = this.f6089l.get();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener = (GoogleApiClient.OnConnectionFailedListener) it.next();
                if (this.f6088k && this.f6089l.get() == i8) {
                    if (this.f6087j.contains(onConnectionFailedListener)) {
                        onConnectionFailedListener.O(connectionResult);
                    }
                }
                return;
            }
        }
    }

    @VisibleForTesting
    public final void d(Bundle bundle) {
        Preconditions.e(this.f6091n, "onConnectionSuccess must only be called on the Handler thread");
        synchronized (this.f6092o) {
            Preconditions.m(!this.f6090m);
            this.f6091n.removeMessages(1);
            this.f6090m = true;
            Preconditions.m(this.f6086i.isEmpty());
            ArrayList arrayList = new ArrayList(this.f6085h);
            int i8 = this.f6089l.get();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                GoogleApiClient.ConnectionCallbacks connectionCallbacks = (GoogleApiClient.ConnectionCallbacks) it.next();
                if (!this.f6088k || !this.f6084g.a() || this.f6089l.get() != i8) {
                    break;
                } else if (!this.f6086i.contains(connectionCallbacks)) {
                    connectionCallbacks.T(bundle);
                }
            }
            this.f6086i.clear();
            this.f6090m = false;
        }
    }

    @VisibleForTesting
    public final void e(int i8) {
        Preconditions.e(this.f6091n, "onUnintentionalDisconnection must only be called on the Handler thread");
        this.f6091n.removeMessages(1);
        synchronized (this.f6092o) {
            this.f6090m = true;
            ArrayList arrayList = new ArrayList(this.f6085h);
            int i9 = this.f6089l.get();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                GoogleApiClient.ConnectionCallbacks connectionCallbacks = (GoogleApiClient.ConnectionCallbacks) it.next();
                if (!this.f6088k || this.f6089l.get() != i9) {
                    break;
                } else if (this.f6085h.contains(connectionCallbacks)) {
                    connectionCallbacks.C(i8);
                }
            }
            this.f6086i.clear();
            this.f6090m = false;
        }
    }

    public final void f(GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        Preconditions.k(onConnectionFailedListener);
        synchronized (this.f6092o) {
            if (!this.f6087j.remove(onConnectionFailedListener)) {
                String strValueOf = String.valueOf(onConnectionFailedListener);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 57);
                sb.append("unregisterConnectionFailedListener(): listener ");
                sb.append(strValueOf);
                sb.append(" not found");
                Log.w("GmsClientEvents", sb.toString());
            }
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i8 = message.what;
        if (i8 != 1) {
            StringBuilder sb = new StringBuilder(45);
            sb.append("Don't know how to handle message: ");
            sb.append(i8);
            Log.wtf("GmsClientEvents", sb.toString(), new Exception());
            return false;
        }
        GoogleApiClient.ConnectionCallbacks connectionCallbacks = (GoogleApiClient.ConnectionCallbacks) message.obj;
        synchronized (this.f6092o) {
            if (this.f6088k && this.f6084g.a() && this.f6085h.contains(connectionCallbacks)) {
                connectionCallbacks.T(null);
            }
        }
        return true;
    }
}
