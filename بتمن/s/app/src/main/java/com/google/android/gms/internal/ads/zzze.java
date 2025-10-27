package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.view.View;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@zzadh
/* loaded from: classes.dex */
public final class zzze extends zzyg {

    /* renamed from: g, reason: collision with root package name */
    private final UnifiedNativeAdMapper f10034g;

    public zzze(UnifiedNativeAdMapper unifiedNativeAdMapper) {
        this.f10034g = unifiedNativeAdMapper;
    }

    @Override // com.google.android.gms.internal.ads.zzyf
    public final boolean G() {
        return this.f10034g.j();
    }

    @Override // com.google.android.gms.internal.ads.zzyf
    public final IObjectWrapper N() {
        View viewH = this.f10034g.H();
        if (viewH == null) {
            return null;
        }
        return ObjectWrapper.Z(viewH);
    }

    @Override // com.google.android.gms.internal.ads.zzyf
    public final void R(IObjectWrapper iObjectWrapper) {
        this.f10034g.o((View) ObjectWrapper.T(iObjectWrapper));
    }

    @Override // com.google.android.gms.internal.ads.zzyf
    public final void V(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, IObjectWrapper iObjectWrapper3) {
        this.f10034g.C((View) ObjectWrapper.T(iObjectWrapper), (HashMap) ObjectWrapper.T(iObjectWrapper2), (HashMap) ObjectWrapper.T(iObjectWrapper3));
    }

    @Override // com.google.android.gms.internal.ads.zzyf
    public final boolean Y() {
        return this.f10034g.i();
    }

    @Override // com.google.android.gms.internal.ads.zzyf
    public final List a() {
        List<NativeAd.Image> listH = this.f10034g.h();
        ArrayList arrayList = new ArrayList();
        if (listH != null) {
            for (NativeAd.Image image : listH) {
                arrayList.add(new zzon(image.a(), image.c(), image.b()));
            }
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.zzyf
    public final void a0(IObjectWrapper iObjectWrapper) {
        this.f10034g.D((View) ObjectWrapper.T(iObjectWrapper));
    }

    @Override // com.google.android.gms.internal.ads.zzyf
    public final String b() {
        return this.f10034g.f();
    }

    @Override // com.google.android.gms.internal.ads.zzyf
    public final IObjectWrapper b0() {
        View viewA = this.f10034g.a();
        if (viewA == null) {
            return null;
        }
        return ObjectWrapper.Z(viewA);
    }

    @Override // com.google.android.gms.internal.ads.zzyf
    public final IObjectWrapper c() {
        Object objF = this.f10034g.F();
        if (objF == null) {
            return null;
        }
        return ObjectWrapper.Z(objF);
    }

    @Override // com.google.android.gms.internal.ads.zzyf
    public final String d() {
        return this.f10034g.d();
    }

    @Override // com.google.android.gms.internal.ads.zzyf
    public final void e() {
        this.f10034g.q();
    }

    @Override // com.google.android.gms.internal.ads.zzyf
    public final String f() {
        return this.f10034g.c();
    }

    @Override // com.google.android.gms.internal.ads.zzyf
    public final Bundle getExtras() {
        return this.f10034g.e();
    }

    @Override // com.google.android.gms.internal.ads.zzyf
    public final zzlo getVideoController() {
        if (this.f10034g.n() != null) {
            return this.f10034g.n().c();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzyf
    public final zzps h() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzyf
    public final String k() {
        return this.f10034g.k();
    }

    @Override // com.google.android.gms.internal.ads.zzyf
    public final zzpw m() {
        NativeAd.Image imageG = this.f10034g.g();
        if (imageG != null) {
            return new zzon(imageG.a(), imageG.c(), imageG.b());
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzyf
    public final double o() {
        if (this.f10034g.l() != null) {
            return this.f10034g.l().doubleValue();
        }
        return -1.0d;
    }

    @Override // com.google.android.gms.internal.ads.zzyf
    public final String t() {
        return this.f10034g.b();
    }

    @Override // com.google.android.gms.internal.ads.zzyf
    public final String u() {
        return this.f10034g.m();
    }
}
