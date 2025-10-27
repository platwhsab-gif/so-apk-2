package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.util.concurrent.Future;

/* loaded from: classes.dex */
final class yh implements BaseGmsClient.BaseConnectionCallbacks {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ zzaoj f7383a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ zzsg f7384b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ zzsm f7385c;

    yh(zzsm zzsmVar, zzaoj zzaojVar, zzsg zzsgVar) {
        this.f7385c = zzsmVar;
        this.f7383a = zzaojVar;
        this.f7384b = zzsgVar;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void C(int i8) {
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void T(Bundle bundle) {
        synchronized (this.f7385c.f9834d) {
            if (this.f7385c.f9832b) {
                return;
            }
            zzsm.d(this.f7385c, true);
            final zzsf zzsfVar = this.f7385c.f9831a;
            if (zzsfVar == null) {
                return;
            }
            final zzaoj zzaojVar = this.f7383a;
            final zzsg zzsgVar = this.f7384b;
            final zzanz<?> zzanzVarB = zzaki.b(new Runnable(this, zzsfVar, zzaojVar, zzsgVar) { // from class: com.google.android.gms.internal.ads.zh

                /* renamed from: g, reason: collision with root package name */
                private final yh f7407g;

                /* renamed from: h, reason: collision with root package name */
                private final zzsf f7408h;

                /* renamed from: i, reason: collision with root package name */
                private final zzaoj f7409i;

                /* renamed from: j, reason: collision with root package name */
                private final zzsg f7410j;

                {
                    this.f7407g = this;
                    this.f7408h = zzsfVar;
                    this.f7409i = zzaojVar;
                    this.f7410j = zzsgVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    yh yhVar = this.f7407g;
                    zzsf zzsfVar2 = this.f7408h;
                    zzaoj zzaojVar2 = this.f7409i;
                    try {
                        zzaojVar2.b(zzsfVar2.o0().n2(this.f7410j));
                    } catch (RemoteException e8) {
                        zzane.d("Unable to obtain a cache service instance.", e8);
                        zzaojVar2.c(e8);
                        yhVar.f7385c.b();
                    }
                }
            });
            final zzaoj zzaojVar2 = this.f7383a;
            zzaojVar2.h(new Runnable(zzaojVar2, zzanzVarB) { // from class: com.google.android.gms.internal.ads.ai

                /* renamed from: g, reason: collision with root package name */
                private final zzaoj f6466g;

                /* renamed from: h, reason: collision with root package name */
                private final Future f6467h;

                {
                    this.f6466g = zzaojVar2;
                    this.f6467h = zzanzVarB;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    zzaoj zzaojVar3 = this.f6466g;
                    Future future = this.f6467h;
                    if (zzaojVar3.isCancelled()) {
                        future.cancel(true);
                    }
                }
            }, zzaoe.f8158b);
        }
    }
}
