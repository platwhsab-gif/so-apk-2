package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.view.View;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.mediation.NativeAppInstallAdMapper;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@zzadh
/* loaded from: classes.dex */
public final class zzym extends zzya {

    /* renamed from: g, reason: collision with root package name */
    private final NativeAppInstallAdMapper f10019g;

    public zzym(NativeAppInstallAdMapper nativeAppInstallAdMapper) {
        this.f10019g = nativeAppInstallAdMapper;
    }

    @Override // com.google.android.gms.internal.ads.zzxz
    public final boolean G() {
        return this.f10019g.d();
    }

    @Override // com.google.android.gms.internal.ads.zzxz
    public final void M(IObjectWrapper iObjectWrapper) {
        this.f10019g.k((View) ObjectWrapper.T(iObjectWrapper));
    }

    @Override // com.google.android.gms.internal.ads.zzxz
    public final IObjectWrapper N() {
        View viewO = this.f10019g.o();
        if (viewO == null) {
            return null;
        }
        return ObjectWrapper.Z(viewO);
    }

    @Override // com.google.android.gms.internal.ads.zzxz
    public final void R(IObjectWrapper iObjectWrapper) {
        this.f10019g.f((View) ObjectWrapper.T(iObjectWrapper));
    }

    @Override // com.google.android.gms.internal.ads.zzxz
    public final void V(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, IObjectWrapper iObjectWrapper3) {
        this.f10019g.l((View) ObjectWrapper.T(iObjectWrapper), (HashMap) ObjectWrapper.T(iObjectWrapper2), (HashMap) ObjectWrapper.T(iObjectWrapper3));
    }

    @Override // com.google.android.gms.internal.ads.zzxz
    public final boolean Y() {
        return this.f10019g.c();
    }

    @Override // com.google.android.gms.internal.ads.zzxz
    public final List a() {
        List<NativeAd.Image> listT = this.f10019g.t();
        if (listT == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (NativeAd.Image image : listT) {
            arrayList.add(new zzon(image.a(), image.c(), image.b()));
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.zzxz
    public final void a0(IObjectWrapper iObjectWrapper) {
        this.f10019g.m((View) ObjectWrapper.T(iObjectWrapper));
    }

    @Override // com.google.android.gms.internal.ads.zzxz
    public final String b() {
        return this.f10019g.r();
    }

    @Override // com.google.android.gms.internal.ads.zzxz
    public final IObjectWrapper b0() {
        View viewA = this.f10019g.a();
        if (viewA == null) {
            return null;
        }
        return ObjectWrapper.Z(viewA);
    }

    @Override // com.google.android.gms.internal.ads.zzxz
    public final IObjectWrapper c() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzxz
    public final String d() {
        return this.f10019g.q();
    }

    @Override // com.google.android.gms.internal.ads.zzxz
    public final void e() {
        this.f10019g.h();
    }

    @Override // com.google.android.gms.internal.ads.zzxz
    public final String f() {
        return this.f10019g.p();
    }

    @Override // com.google.android.gms.internal.ads.zzxz
    public final Bundle getExtras() {
        return this.f10019g.b();
    }

    @Override // com.google.android.gms.internal.ads.zzxz
    public final zzlo getVideoController() {
        if (this.f10019g.e() != null) {
            return this.f10019g.e().c();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzxz
    public final zzps h() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzxz
    public final String k() {
        return this.f10019g.u();
    }

    @Override // com.google.android.gms.internal.ads.zzxz
    public final zzpw m() {
        NativeAd.Image imageS = this.f10019g.s();
        if (imageS != null) {
            return new zzon(imageS.a(), imageS.c(), imageS.b());
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzxz
    public final double o() {
        return this.f10019g.v();
    }

    @Override // com.google.android.gms.internal.ads.zzxz
    public final String u() {
        return this.f10019g.w();
    }
}
