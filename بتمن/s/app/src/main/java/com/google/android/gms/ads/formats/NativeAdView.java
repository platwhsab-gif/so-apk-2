package com.google.android.gms.ads.formats;

import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzqa;

/* loaded from: classes.dex */
public class NativeAdView extends FrameLayout {

    /* renamed from: g, reason: collision with root package name */
    private final FrameLayout f4926g;

    /* renamed from: h, reason: collision with root package name */
    private final zzqa f4927h;

    protected final void a(String str, View view) {
        try {
            this.f4927h.p3(str, ObjectWrapper.Z(view));
        } catch (RemoteException e8) {
            zzane.d("Unable to call setAssetView on delegate", e8);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i8, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i8, layoutParams);
        super.bringChildToFront(this.f4926g);
    }

    protected final View b(String str) {
        try {
            IObjectWrapper iObjectWrapperH3 = this.f4927h.H3(str);
            if (iObjectWrapperH3 != null) {
                return (View) ObjectWrapper.T(iObjectWrapperH3);
            }
            return null;
        } catch (RemoteException e8) {
            zzane.d("Unable to call getAssetView on delegate", e8);
            return null;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void bringChildToFront(View view) {
        super.bringChildToFront(view);
        FrameLayout frameLayout = this.f4926g;
        if (frameLayout != view) {
            super.bringChildToFront(frameLayout);
        }
    }

    public AdChoicesView getAdChoicesView() {
        View viewB = b("1098");
        if (viewB instanceof AdChoicesView) {
            return (AdChoicesView) viewB;
        }
        return null;
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i8) {
        super.onVisibilityChanged(view, i8);
        zzqa zzqaVar = this.f4927h;
        if (zzqaVar != null) {
            try {
                zzqaVar.I6(ObjectWrapper.Z(view), i8);
            } catch (RemoteException e8) {
                zzane.d("Unable to call onVisibilityChanged on delegate", e8);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        super.removeAllViews();
        super.addView(this.f4926g);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.f4926g == view) {
            return;
        }
        super.removeView(view);
    }

    public void setAdChoicesView(AdChoicesView adChoicesView) {
        a("1098", adChoicesView);
    }

    public void setNativeAd(NativeAd nativeAd) {
        try {
            this.f4927h.G0((IObjectWrapper) nativeAd.a());
        } catch (RemoteException e8) {
            zzane.d("Unable to call setNativeAd on delegate", e8);
        }
    }
}
