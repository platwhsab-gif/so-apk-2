package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.ClientLibraryUtils;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.signin.SignInOptions;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.locks.Lock;

/* loaded from: classes.dex */
public final class zabe extends GoogleApiClient implements zabz {

    /* renamed from: b, reason: collision with root package name */
    private final Lock f5775b;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.common.internal.zak f5776c;

    /* renamed from: d, reason: collision with root package name */
    private zaca f5777d;

    /* renamed from: e, reason: collision with root package name */
    private final int f5778e;

    /* renamed from: f, reason: collision with root package name */
    private final Context f5779f;

    /* renamed from: g, reason: collision with root package name */
    private final Looper f5780g;

    /* renamed from: h, reason: collision with root package name */
    @VisibleForTesting
    final Queue<BaseImplementation.ApiMethodImpl<?, ?>> f5781h;

    /* renamed from: i, reason: collision with root package name */
    private volatile boolean f5782i;

    /* renamed from: j, reason: collision with root package name */
    private final GoogleApiAvailability f5783j;

    /* renamed from: k, reason: collision with root package name */
    @VisibleForTesting
    zabx f5784k;

    /* renamed from: l, reason: collision with root package name */
    final Map<Api.AnyClientKey<?>, Api.Client> f5785l;

    /* renamed from: m, reason: collision with root package name */
    Set<Scope> f5786m;

    /* renamed from: n, reason: collision with root package name */
    final ClientSettings f5787n;

    /* renamed from: o, reason: collision with root package name */
    final Map<Api<?>, Boolean> f5788o;

    /* renamed from: p, reason: collision with root package name */
    final Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zae, SignInOptions> f5789p;

    /* renamed from: q, reason: collision with root package name */
    private final ListenerHolders f5790q;

    /* renamed from: r, reason: collision with root package name */
    private final ArrayList<zat> f5791r;

    /* renamed from: s, reason: collision with root package name */
    private Integer f5792s;

    /* renamed from: t, reason: collision with root package name */
    Set<zada> f5793t;

    /* renamed from: u, reason: collision with root package name */
    final zadc f5794u;

    public static int k(Iterable<Api.Client> iterable, boolean z8) {
        boolean zT = false;
        boolean zB = false;
        for (Api.Client client : iterable) {
            zT |= client.t();
            zB |= client.b();
        }
        if (zT) {
            return (zB && z8) ? 2 : 1;
        }
        return 3;
    }

    static String m(int i8) {
        return i8 != 1 ? i8 != 2 ? i8 != 3 ? "UNKNOWN" : "SIGN_IN_MODE_NONE" : "SIGN_IN_MODE_OPTIONAL" : "SIGN_IN_MODE_REQUIRED";
    }

    static /* bridge */ /* synthetic */ void n(zabe zabeVar) {
        zabeVar.f5775b.lock();
        try {
            if (zabeVar.f5782i) {
                zabeVar.q();
            }
        } finally {
            zabeVar.f5775b.unlock();
        }
    }

    private final void p(int i8) {
        zaca zabiVar;
        Integer num = this.f5792s;
        if (num == null) {
            this.f5792s = Integer.valueOf(i8);
        } else if (num.intValue() != i8) {
            String strM = m(i8);
            String strM2 = m(this.f5792s.intValue());
            StringBuilder sb = new StringBuilder(strM.length() + 51 + strM2.length());
            sb.append("Cannot use sign-in mode: ");
            sb.append(strM);
            sb.append(". Mode was already set to ");
            sb.append(strM2);
            throw new IllegalStateException(sb.toString());
        }
        if (this.f5777d != null) {
            return;
        }
        boolean zT = false;
        boolean zB = false;
        for (Api.Client client : this.f5785l.values()) {
            zT |= client.t();
            zB |= client.b();
        }
        int iIntValue = this.f5792s.intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2 && zT) {
                zabiVar = a.l(this.f5779f, this, this.f5775b, this.f5780g, this.f5783j, this.f5785l, this.f5787n, this.f5788o, this.f5789p, this.f5791r);
            }
            this.f5777d = zabiVar;
        }
        if (!zT) {
            throw new IllegalStateException("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
        }
        if (zB) {
            throw new IllegalStateException("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
        }
        zabiVar = new zabi(this.f5779f, this, this.f5775b, this.f5780g, this.f5783j, this.f5785l, this.f5787n, this.f5788o, this.f5789p, this.f5791r, this);
        this.f5777d = zabiVar;
    }

    private final void q() {
        this.f5776c.b();
        ((zaca) Preconditions.k(this.f5777d)).a();
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    public final void a(Bundle bundle) {
        while (!this.f5781h.isEmpty()) {
            g(this.f5781h.remove());
        }
        this.f5776c.d(bundle);
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    public final void b(int i8, boolean z8) {
        if (i8 == 1) {
            if (!z8 && !this.f5782i) {
                this.f5782i = true;
                if (this.f5784k == null && !ClientLibraryUtils.a()) {
                    try {
                        this.f5784k = this.f5783j.u(this.f5779f.getApplicationContext(), new q(this));
                    } catch (SecurityException unused) {
                    }
                }
                throw null;
            }
            i8 = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) this.f5794u.f5859a.toArray(new BasePendingResult[0])) {
            basePendingResult.e(zadc.f5858c);
        }
        this.f5776c.e(i8);
        this.f5776c.a();
        if (i8 == 2) {
            q();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    public final void c(ConnectionResult connectionResult) {
        if (!this.f5783j.k(this.f5779f, connectionResult.r())) {
            o();
        }
        if (this.f5782i) {
            return;
        }
        this.f5776c.c(connectionResult);
        this.f5776c.a();
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void d() {
        this.f5775b.lock();
        try {
            int i8 = 2;
            boolean z8 = false;
            if (this.f5778e >= 0) {
                Preconditions.n(this.f5792s != null, "Sign-in mode should have been set explicitly by auto-manage.");
            } else {
                Integer num = this.f5792s;
                if (num == null) {
                    this.f5792s = Integer.valueOf(k(this.f5785l.values(), false));
                } else if (num.intValue() == 2) {
                    throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
                }
            }
            int iIntValue = ((Integer) Preconditions.k(this.f5792s)).intValue();
            this.f5775b.lock();
            if (iIntValue != 3 && iIntValue != 1) {
                if (iIntValue != 2) {
                    i8 = iIntValue;
                }
                StringBuilder sb = new StringBuilder(33);
                sb.append("Illegal sign-in mode: ");
                sb.append(i8);
                Preconditions.b(z8, sb.toString());
                p(i8);
                q();
                this.f5775b.unlock();
            }
            i8 = iIntValue;
            z8 = true;
            StringBuilder sb2 = new StringBuilder(33);
            sb2.append("Illegal sign-in mode: ");
            sb2.append(i8);
            Preconditions.b(z8, sb2.toString());
            p(i8);
            q();
            this.f5775b.unlock();
        } catch (Throwable th) {
            throw th;
        } finally {
            this.f5775b.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void e() {
        this.f5775b.lock();
        try {
            this.f5794u.b();
            zaca zacaVar = this.f5777d;
            if (zacaVar != null) {
                zacaVar.d();
            }
            this.f5790q.a();
            for (BaseImplementation.ApiMethodImpl<?, ?> apiMethodImpl : this.f5781h) {
                apiMethodImpl.o(null);
                apiMethodImpl.c();
            }
            this.f5781h.clear();
            if (this.f5777d != null) {
                o();
                this.f5776c.a();
            }
        } finally {
            this.f5775b.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void f(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mContext=").println(this.f5779f);
        printWriter.append((CharSequence) str).append("mResuming=").print(this.f5782i);
        printWriter.append(" mWorkQueue.size()=").print(this.f5781h.size());
        printWriter.append(" mUnconsumedApiCalls.size()=").println(this.f5794u.f5859a.size());
        zaca zacaVar = this.f5777d;
        if (zacaVar != null) {
            zacaVar.e(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T g(T t8) {
        Api<?> apiQ = t8.q();
        boolean zContainsKey = this.f5785l.containsKey(t8.r());
        String strD = apiQ != null ? apiQ.d() : "the API";
        StringBuilder sb = new StringBuilder(String.valueOf(strD).length() + 65);
        sb.append("GoogleApiClient is not configured to use ");
        sb.append(strD);
        sb.append(" required for this call.");
        Preconditions.b(zContainsKey, sb.toString());
        this.f5775b.lock();
        try {
            zaca zacaVar = this.f5777d;
            if (zacaVar == null) {
                throw new IllegalStateException("GoogleApiClient is not connected yet.");
            }
            if (this.f5782i) {
                this.f5781h.add(t8);
                while (!this.f5781h.isEmpty()) {
                    BaseImplementation.ApiMethodImpl<?, ?> apiMethodImplRemove = this.f5781h.remove();
                    this.f5794u.a(apiMethodImplRemove);
                    apiMethodImplRemove.v(Status.f5557n);
                }
            } else {
                t8 = (T) zacaVar.b(t8);
            }
            return t8;
        } finally {
            this.f5775b.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final Looper h() {
        return this.f5780g;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void i(GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        this.f5776c.f(onConnectionFailedListener);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void j(zada zadaVar) {
        Exception exc;
        String str;
        this.f5775b.lock();
        try {
            Set<zada> set = this.f5793t;
            if (set == null) {
                exc = new Exception();
                str = "Attempted to remove pending transform when no transforms are registered.";
            } else {
                if (set.remove(zadaVar)) {
                    this.f5775b.lock();
                    Set<zada> set2 = this.f5793t;
                    if (set2 != null) {
                        boolean z8 = !set2.isEmpty();
                        this.f5775b.unlock();
                        if (!z8) {
                        }
                    }
                    this.f5775b.unlock();
                    zaca zacaVar = this.f5777d;
                    if (zacaVar != null) {
                        zacaVar.c();
                    }
                }
                exc = new Exception();
                str = "Failed to remove pending transform - this may lead to memory leaks!";
            }
            Log.wtf("GoogleApiClientImpl", str, exc);
        } catch (Throwable th) {
            throw th;
        } finally {
            this.f5775b.unlock();
        }
    }

    final String l() {
        StringWriter stringWriter = new StringWriter();
        f("", null, new PrintWriter(stringWriter), null);
        return stringWriter.toString();
    }

    final boolean o() {
        if (!this.f5782i) {
            return false;
        }
        this.f5782i = false;
        throw null;
    }
}
