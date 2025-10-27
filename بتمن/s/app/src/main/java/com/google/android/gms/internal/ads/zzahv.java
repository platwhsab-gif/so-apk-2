package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

@zzadh
/* loaded from: classes.dex */
public final class zzahv extends zzaid {

    /* renamed from: g, reason: collision with root package name */
    private volatile zzaht f7872g;

    /* renamed from: h, reason: collision with root package name */
    private volatile zzahw f7873h;

    /* renamed from: i, reason: collision with root package name */
    private volatile zzahu f7874i;

    /* renamed from: j, reason: collision with root package name */
    private volatile zzaia f7875j;

    public zzahv(zzahu zzahuVar) {
        this.f7874i = zzahuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzaic
    public final void A3(IObjectWrapper iObjectWrapper) {
        if (this.f7872g != null) {
            this.f7872g.b();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaic
    public final void B0(IObjectWrapper iObjectWrapper) {
        if (this.f7873h != null) {
            this.f7873h.a(ObjectWrapper.T(iObjectWrapper).getClass().getName());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaic
    public final void C6(IObjectWrapper iObjectWrapper) {
        if (this.f7874i != null) {
            this.f7874i.z();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaic
    public final void I4(IObjectWrapper iObjectWrapper) {
        if (this.f7874i != null) {
            this.f7874i.X();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaic
    public final void J(Bundle bundle) {
        if (this.f7875j != null) {
            this.f7875j.J(bundle);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaic
    public final void P3(IObjectWrapper iObjectWrapper) {
        if (this.f7874i != null) {
            this.f7874i.B();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaic
    public final void T6(IObjectWrapper iObjectWrapper, zzaig zzaigVar) {
        if (this.f7874i != null) {
            this.f7874i.G3(zzaigVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaic
    public final void a6(IObjectWrapper iObjectWrapper) {
        if (this.f7874i != null) {
            this.f7874i.U();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaic
    public final void f2(IObjectWrapper iObjectWrapper, int i8) {
        if (this.f7873h != null) {
            this.f7873h.e(ObjectWrapper.T(iObjectWrapper).getClass().getName(), i8);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaic
    public final void m1(IObjectWrapper iObjectWrapper, int i8) {
        if (this.f7872g != null) {
            this.f7872g.c(i8);
        }
    }

    public final void n7(zzaht zzahtVar) {
        this.f7872g = zzahtVar;
    }

    public final void o7(zzahw zzahwVar) {
        this.f7873h = zzahwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzaic
    public final void p1(IObjectWrapper iObjectWrapper) {
        if (this.f7874i != null) {
            this.f7874i.E();
        }
    }

    public final void p7(zzaia zzaiaVar) {
        this.f7875j = zzaiaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzaic
    public final void s2(IObjectWrapper iObjectWrapper) {
        if (this.f7874i != null) {
            this.f7874i.S5();
        }
    }
}
