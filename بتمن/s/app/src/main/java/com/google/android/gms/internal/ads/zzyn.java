package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.view.View;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.mediation.NativeContentAdMapper;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@zzadh
/* loaded from: classes.dex */
public final class zzyn extends zzyd {

    /* renamed from: g, reason: collision with root package name */
    private final NativeContentAdMapper f10020g;

    public zzyn(NativeContentAdMapper nativeContentAdMapper) {
        this.f10020g = nativeContentAdMapper;
    }

    @Override // com.google.android.gms.internal.ads.zzyc
    public final boolean G() {
        return this.f10020g.d();
    }

    @Override // com.google.android.gms.internal.ads.zzyc
    public final void M(IObjectWrapper iObjectWrapper) {
        this.f10020g.k((View) ObjectWrapper.T(iObjectWrapper));
    }

    @Override // com.google.android.gms.internal.ads.zzyc
    public final IObjectWrapper N() {
        View viewO = this.f10020g.o();
        if (viewO == null) {
            return null;
        }
        return ObjectWrapper.Z(viewO);
    }

    @Override // com.google.android.gms.internal.ads.zzyc
    public final void R(IObjectWrapper iObjectWrapper) {
        this.f10020g.f((View) ObjectWrapper.T(iObjectWrapper));
    }

    @Override // com.google.android.gms.internal.ads.zzyc
    public final void V(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, IObjectWrapper iObjectWrapper3) {
        this.f10020g.l((View) ObjectWrapper.T(iObjectWrapper), (HashMap) ObjectWrapper.T(iObjectWrapper2), (HashMap) ObjectWrapper.T(iObjectWrapper3));
    }

    @Override // com.google.android.gms.internal.ads.zzyc
    public final zzpw W0() {
        NativeAd.Image imageU = this.f10020g.u();
        if (imageU != null) {
            return new zzon(imageU.a(), imageU.c(), imageU.b());
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzyc
    public final boolean Y() {
        return this.f10020g.c();
    }

    @Override // com.google.android.gms.internal.ads.zzyc
    public final List a() {
        List<NativeAd.Image> listT = this.f10020g.t();
        if (listT == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (NativeAd.Image image : listT) {
            arrayList.add(new zzon(image.a(), image.c(), image.b()));
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.zzyc
    public final void a0(IObjectWrapper iObjectWrapper) {
        this.f10020g.m((View) ObjectWrapper.T(iObjectWrapper));
    }

    @Override // com.google.android.gms.internal.ads.zzyc
    public final String b() {
        return this.f10020g.s();
    }

    @Override // com.google.android.gms.internal.ads.zzyc
    public final IObjectWrapper b0() {
        View viewA = this.f10020g.a();
        if (viewA == null) {
            return null;
        }
        return ObjectWrapper.Z(viewA);
    }

    @Override // com.google.android.gms.internal.ads.zzyc
    public final IObjectWrapper c() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzyc
    public final String d() {
        return this.f10020g.r();
    }

    @Override // com.google.android.gms.internal.ads.zzyc
    public final void e() {
        this.f10020g.h();
    }

    @Override // com.google.android.gms.internal.ads.zzyc
    public final String f() {
        return this.f10020g.q();
    }

    @Override // com.google.android.gms.internal.ads.zzyc
    public final Bundle getExtras() {
        return this.f10020g.b();
    }

    @Override // com.google.android.gms.internal.ads.zzyc
    public final zzlo getVideoController() {
        if (this.f10020g.e() != null) {
            return this.f10020g.e().c();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzyc
    public final zzps h() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzyc
    public final String t() {
        return this.f10020g.p();
    }
}
