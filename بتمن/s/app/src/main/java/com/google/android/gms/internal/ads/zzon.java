package com.google.android.gms.internal.ads;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

@zzadh
/* loaded from: classes.dex */
public final class zzon extends zzpx {

    /* renamed from: g, reason: collision with root package name */
    private final Drawable f9655g;

    /* renamed from: h, reason: collision with root package name */
    private final Uri f9656h;

    /* renamed from: i, reason: collision with root package name */
    private final double f9657i;

    public zzon(Drawable drawable, Uri uri, double d8) {
        this.f9655g = drawable;
        this.f9656h = uri;
        this.f9657i = d8;
    }

    @Override // com.google.android.gms.internal.ads.zzpw
    public final double C4() {
        return this.f9657i;
    }

    @Override // com.google.android.gms.internal.ads.zzpw
    public final IObjectWrapper S2() throws RemoteException {
        return ObjectWrapper.Z(this.f9655g);
    }

    @Override // com.google.android.gms.internal.ads.zzpw
    public final Uri U0() throws RemoteException {
        return this.f9656h;
    }
}
