package com.google.android.gms.ads.formats;

import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzqf;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class NativeAdViewHolder {

    /* renamed from: c, reason: collision with root package name */
    public static WeakHashMap<View, NativeAdViewHolder> f4928c = new WeakHashMap<>();

    /* renamed from: a, reason: collision with root package name */
    private zzqf f4929a;

    /* renamed from: b, reason: collision with root package name */
    private WeakReference<View> f4930b;

    private final void c(IObjectWrapper iObjectWrapper) {
        WeakReference<View> weakReference = this.f4930b;
        View view = weakReference != null ? weakReference.get() : null;
        if (view == null) {
            zzane.i("NativeAdViewHolder.setNativeAd containerView doesn't exist, returning");
            return;
        }
        if (!f4928c.containsKey(view)) {
            f4928c.put(view, this);
        }
        zzqf zzqfVar = this.f4929a;
        if (zzqfVar != null) {
            try {
                zzqfVar.G0(iObjectWrapper);
            } catch (RemoteException e8) {
                zzane.d("Unable to call setNativeAd on delegate", e8);
            }
        }
    }

    public final void a(NativeAd nativeAd) {
        c((IObjectWrapper) nativeAd.a());
    }

    public final void b(UnifiedNativeAd unifiedNativeAd) {
        c((IObjectWrapper) unifiedNativeAd.k());
    }
}
