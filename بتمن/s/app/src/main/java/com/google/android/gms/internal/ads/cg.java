package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.DeadObjectException;
import com.google.android.gms.common.internal.BaseGmsClient;

/* loaded from: classes.dex */
final class cg implements BaseGmsClient.BaseConnectionCallbacks {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ zzhd f6528a;

    cg(zzhd zzhdVar) {
        this.f6528a = zzhdVar;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void C(int i8) {
        synchronized (this.f6528a.f9120b) {
            this.f6528a.f9123e = null;
            this.f6528a.f9120b.notifyAll();
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void T(Bundle bundle) {
        synchronized (this.f6528a.f9120b) {
            try {
            } catch (DeadObjectException e8) {
                zzane.d("Unable to obtain a cache service instance.", e8);
                this.f6528a.b();
            }
            if (this.f6528a.f9121c != null) {
                zzhd zzhdVar = this.f6528a;
                zzhdVar.f9123e = zzhdVar.f9121c.o0();
                this.f6528a.f9120b.notifyAll();
            } else {
                this.f6528a.f9120b.notifyAll();
            }
        }
    }
}
