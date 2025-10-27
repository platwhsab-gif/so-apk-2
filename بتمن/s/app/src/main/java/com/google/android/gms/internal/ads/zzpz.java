package com.google.android.gms.internal.ads;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.RemoteException;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

@zzadh
/* loaded from: classes.dex */
public final class zzpz extends NativeAd.Image {

    /* renamed from: a, reason: collision with root package name */
    private final zzpw f9775a;

    /* renamed from: b, reason: collision with root package name */
    private final Drawable f9776b;

    /* renamed from: c, reason: collision with root package name */
    private final Uri f9777c;

    /* renamed from: d, reason: collision with root package name */
    private final double f9778d;

    public zzpz(zzpw zzpwVar) {
        IObjectWrapper iObjectWrapperS2;
        this.f9775a = zzpwVar;
        Uri uriU0 = null;
        try {
            iObjectWrapperS2 = zzpwVar.S2();
        } catch (RemoteException e8) {
            zzane.d("", e8);
        }
        Drawable drawable = iObjectWrapperS2 != null ? (Drawable) ObjectWrapper.T(iObjectWrapperS2) : null;
        this.f9776b = drawable;
        try {
            uriU0 = this.f9775a.U0();
        } catch (RemoteException e9) {
            zzane.d("", e9);
        }
        this.f9777c = uriU0;
        double dC4 = 1.0d;
        try {
            dC4 = this.f9775a.C4();
        } catch (RemoteException e10) {
            zzane.d("", e10);
        }
        this.f9778d = dC4;
    }

    @Override // com.google.android.gms.ads.formats.NativeAd.Image
    public final Drawable a() {
        return this.f9776b;
    }

    @Override // com.google.android.gms.ads.formats.NativeAd.Image
    public final double b() {
        return this.f9778d;
    }

    @Override // com.google.android.gms.ads.formats.NativeAd.Image
    public final Uri c() {
        return this.f9777c;
    }
}
