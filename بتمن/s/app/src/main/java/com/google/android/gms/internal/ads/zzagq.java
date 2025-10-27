package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

@zzadh
/* loaded from: classes.dex */
public final class zzagq extends zzaha {

    /* renamed from: g, reason: collision with root package name */
    private final Context f7837g;

    /* renamed from: h, reason: collision with root package name */
    private final Object f7838h;

    /* renamed from: i, reason: collision with root package name */
    private final zzang f7839i;

    /* renamed from: j, reason: collision with root package name */
    private final zzagr f7840j;

    public zzagq(Context context, com.google.android.gms.ads.internal.zzw zzwVar, zzxn zzxnVar, zzang zzangVar) {
        this(context, zzangVar, new zzagr(context, zzwVar, zzjn.C(), zzxnVar, zzangVar));
    }

    @VisibleForTesting
    private zzagq(Context context, zzang zzangVar, zzagr zzagrVar) {
        this.f7838h = new Object();
        this.f7837g = context;
        this.f7839i = zzangVar;
        this.f7840j = zzagrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzagz
    public final void A() {
        a2(null);
    }

    @Override // com.google.android.gms.internal.ads.zzagz
    public final void D6(zzagx zzagxVar) {
        synchronized (this.f7838h) {
            this.f7840j.D6(zzagxVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzagz
    public final void I(boolean z8) {
        synchronized (this.f7838h) {
            this.f7840j.I(z8);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzagz
    public final void J0(zzkx zzkxVar) {
        if (((Boolean) zzkb.g().c(zznk.f9474f1)).booleanValue()) {
            synchronized (this.f7838h) {
                this.f7840j.J0(zzkxVar);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzagz
    public final void K() {
        synchronized (this.f7838h) {
            this.f7840j.X7();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzagz
    public final void V5(IObjectWrapper iObjectWrapper) {
        synchronized (this.f7838h) {
            this.f7840j.pause();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzagz
    public final void a2(IObjectWrapper iObjectWrapper) {
        Context context;
        synchronized (this.f7838h) {
            if (iObjectWrapper == null) {
                context = null;
            } else {
                try {
                    context = (Context) ObjectWrapper.T(iObjectWrapper);
                } catch (Exception e8) {
                    zzane.e("Unable to extract updated context.", e8);
                }
            }
            if (context != null) {
                this.f7840j.S7(context);
                this.f7840j.A();
            } else {
                this.f7840j.A();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzagz
    public final void destroy() {
        o1(null);
    }

    @Override // com.google.android.gms.internal.ads.zzagz
    public final void e6(zzahk zzahkVar) {
        synchronized (this.f7838h) {
            this.f7840j.e6(zzahkVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzagz
    public final void f0(String str) {
        synchronized (this.f7838h) {
            this.f7840j.f0(str);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzagz
    public final String g() {
        String strG;
        synchronized (this.f7838h) {
            strG = this.f7840j.g();
        }
        return strG;
    }

    @Override // com.google.android.gms.internal.ads.zzagz
    public final void o1(IObjectWrapper iObjectWrapper) {
        synchronized (this.f7838h) {
            this.f7840j.destroy();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzagz
    public final void pause() {
        V5(null);
    }

    @Override // com.google.android.gms.internal.ads.zzagz
    public final Bundle q0() {
        Bundle bundleQ0;
        if (!((Boolean) zzkb.g().c(zznk.f9474f1)).booleanValue()) {
            return new Bundle();
        }
        synchronized (this.f7838h) {
            bundleQ0 = this.f7840j.q0();
        }
        return bundleQ0;
    }

    @Override // com.google.android.gms.internal.ads.zzagz
    public final void y0(zzahe zzaheVar) {
        synchronized (this.f7838h) {
            this.f7840j.y0(zzaheVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzagz
    public final boolean z4() {
        boolean zZ4;
        synchronized (this.f7838h) {
            zZ4 = this.f7840j.z4();
        }
        return zZ4;
    }
}
