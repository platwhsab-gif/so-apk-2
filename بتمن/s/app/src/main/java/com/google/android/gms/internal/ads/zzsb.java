package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.doubleclick.PublisherAdView;
import com.google.android.gms.ads.formats.OnPublisherAdViewLoadedListener;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* loaded from: classes.dex */
public final class zzsb extends zzrj {

    /* renamed from: g, reason: collision with root package name */
    private final OnPublisherAdViewLoadedListener f9817g;

    @Override // com.google.android.gms.internal.ads.zzri
    public final void r1(zzks zzksVar, IObjectWrapper iObjectWrapper) {
        if (zzksVar == null || iObjectWrapper == null) {
            return;
        }
        PublisherAdView publisherAdView = new PublisherAdView((Context) ObjectWrapper.T(iObjectWrapper));
        try {
            if (zzksVar.L5() instanceof zzjf) {
                zzjf zzjfVar = (zzjf) zzksVar.L5();
                publisherAdView.setAdListener(zzjfVar != null ? zzjfVar.m7() : null);
            }
        } catch (RemoteException e8) {
            zzane.d("", e8);
        }
        try {
            if (zzksVar.U4() instanceof zzjp) {
                zzjp zzjpVar = (zzjp) zzksVar.U4();
                publisherAdView.setAppEventListener(zzjpVar != null ? zzjpVar.n7() : null);
            }
        } catch (RemoteException e9) {
            zzane.d("", e9);
        }
        zzamu.f8138a.post(new wh(this, publisherAdView, zzksVar));
    }
}
