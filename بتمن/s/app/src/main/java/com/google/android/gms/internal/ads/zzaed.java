package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.DeadObjectException;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.util.VisibleForTesting;

@zzadh
/* loaded from: classes.dex */
public final class zzaed extends zzadz implements BaseGmsClient.BaseConnectionCallbacks, BaseGmsClient.BaseOnConnectionFailedListener {

    /* renamed from: d, reason: collision with root package name */
    private Context f7571d;

    /* renamed from: e, reason: collision with root package name */
    private zzang f7572e;

    /* renamed from: f, reason: collision with root package name */
    private zzaol<zzaef> f7573f;

    /* renamed from: g, reason: collision with root package name */
    private final zzadx f7574g;

    /* renamed from: h, reason: collision with root package name */
    private final Object f7575h;

    /* renamed from: i, reason: collision with root package name */
    @VisibleForTesting
    private zzaee f7576i;

    public zzaed(Context context, zzang zzangVar, zzaol<zzaef> zzaolVar, zzadx zzadxVar) {
        super(zzaolVar, zzadxVar);
        this.f7575h = new Object();
        this.f7571d = context;
        this.f7572e = zzangVar;
        this.f7573f = zzaolVar;
        this.f7574g = zzadxVar;
        zzaee zzaeeVar = new zzaee(context, ((Boolean) zzkb.g().c(zznk.Z)).booleanValue() ? zzbv.u().b() : context.getMainLooper(), this, this);
        this.f7576i = zzaeeVar;
        zzaeeVar.v();
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void C(int i8) {
        zzane.f("Disconnected from remote ad request service.");
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    public final void O(ConnectionResult connectionResult) {
        zzane.f("Cannot connect to remote service, fallback to local instance.");
        new zzaec(this.f7571d, this.f7573f, this.f7574g).d();
        Bundle bundle = new Bundle();
        bundle.putString("action", "gms_connection_failed_fallback_to_local");
        zzbv.f().N(this.f7571d, this.f7572e.f8152g, "gmob-apps", bundle, true);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void T(Bundle bundle) {
        d();
    }

    @Override // com.google.android.gms.internal.ads.zzadz
    public final void b() {
        synchronized (this.f7575h) {
            if (this.f7576i.a() || this.f7576i.g()) {
                this.f7576i.e();
            }
            Binder.flushPendingCommands();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzadz
    public final zzaen c() {
        zzaen zzaenVarO0;
        synchronized (this.f7575h) {
            try {
                try {
                    zzaenVarO0 = this.f7576i.o0();
                } catch (DeadObjectException | IllegalStateException unused) {
                    return null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzaenVarO0;
    }
}
