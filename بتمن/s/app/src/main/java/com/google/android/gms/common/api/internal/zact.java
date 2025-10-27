package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.zav;
import com.google.android.gms.signin.SignInOptions;
import com.google.android.gms.signin.zad;
import java.util.Set;

/* loaded from: classes.dex */
public final class zact extends com.google.android.gms.signin.internal.zac implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {

    /* renamed from: n, reason: collision with root package name */
    private static final Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zae, SignInOptions> f5842n = zad.f10304c;

    /* renamed from: g, reason: collision with root package name */
    private final Context f5843g;

    /* renamed from: h, reason: collision with root package name */
    private final Handler f5844h;

    /* renamed from: i, reason: collision with root package name */
    private final Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zae, SignInOptions> f5845i;

    /* renamed from: j, reason: collision with root package name */
    private final Set<Scope> f5846j;

    /* renamed from: k, reason: collision with root package name */
    private final ClientSettings f5847k;

    /* renamed from: l, reason: collision with root package name */
    private com.google.android.gms.signin.zae f5848l;

    /* renamed from: m, reason: collision with root package name */
    private zacs f5849m;

    public zact(Context context, Handler handler, ClientSettings clientSettings) {
        Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zae, SignInOptions> abstractClientBuilder = f5842n;
        this.f5843g = context;
        this.f5844h = handler;
        this.f5847k = (ClientSettings) Preconditions.l(clientSettings, "ClientSettings must not be null");
        this.f5846j = clientSettings.f();
        this.f5845i = abstractClientBuilder;
    }

    static /* bridge */ /* synthetic */ void k0(zact zactVar, com.google.android.gms.signin.internal.zak zakVar) {
        ConnectionResult connectionResultR = zakVar.r();
        if (connectionResultR.C()) {
            zav zavVar = (zav) Preconditions.k(zakVar.t());
            connectionResultR = zavVar.r();
            if (connectionResultR.C()) {
                zactVar.f5849m.c(zavVar.t(), zactVar.f5846j);
            } else {
                String strValueOf = String.valueOf(connectionResultR);
                Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(strValueOf), new Exception());
                zactVar.f5849m.b(connectionResultR);
            }
        } else {
            zactVar.f5849m.b(connectionResultR);
        }
        zactVar.f5848l.e();
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void C(int i8) {
        this.f5848l.e();
    }

    @Override // com.google.android.gms.common.api.internal.OnConnectionFailedListener
    public final void O(ConnectionResult connectionResult) {
        this.f5849m.b(connectionResult);
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void T(Bundle bundle) {
        this.f5848l.m(this);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.google.android.gms.common.api.Api$Client, com.google.android.gms.signin.zae] */
    public final void r0(zacs zacsVar) {
        com.google.android.gms.signin.zae zaeVar = this.f5848l;
        if (zaeVar != null) {
            zaeVar.e();
        }
        this.f5847k.k(Integer.valueOf(System.identityHashCode(this)));
        Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zae, SignInOptions> abstractClientBuilder = this.f5845i;
        Context context = this.f5843g;
        Looper looper = this.f5844h.getLooper();
        ClientSettings clientSettings = this.f5847k;
        this.f5848l = abstractClientBuilder.b(context, looper, clientSettings, clientSettings.g(), this, this);
        this.f5849m = zacsVar;
        Set<Scope> set = this.f5846j;
        if (set == null || set.isEmpty()) {
            this.f5844h.post(new d0(this));
        } else {
            this.f5848l.u();
        }
    }

    public final void t0() {
        com.google.android.gms.signin.zae zaeVar = this.f5848l;
        if (zaeVar != null) {
            zaeVar.e();
        }
    }

    @Override // com.google.android.gms.signin.internal.zac, com.google.android.gms.signin.internal.zae
    public final void z2(com.google.android.gms.signin.internal.zak zakVar) {
        this.f5844h.post(new e0(this, zakVar));
    }
}
