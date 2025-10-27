package com.google.android.gms.ads.doubleclick;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.Correlator;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzks;
import com.google.android.gms.internal.ads.zzly;

/* loaded from: classes.dex */
public final class PublisherAdView extends ViewGroup {

    /* renamed from: g, reason: collision with root package name */
    private final zzly f4915g;

    public PublisherAdView(Context context) {
        super(context);
        this.f4915g = new zzly(this);
    }

    public final boolean a(zzks zzksVar) {
        return this.f4915g.z(zzksVar);
    }

    public final AdListener getAdListener() {
        return this.f4915g.b();
    }

    public final AdSize getAdSize() {
        return this.f4915g.c();
    }

    public final AdSize[] getAdSizes() {
        return this.f4915g.d();
    }

    public final String getAdUnitId() {
        return this.f4915g.e();
    }

    public final AppEventListener getAppEventListener() {
        return this.f4915g.f();
    }

    public final String getMediationAdapterClassName() {
        return this.f4915g.g();
    }

    public final OnCustomRenderedAdLoadedListener getOnCustomRenderedAdLoadedListener() {
        return this.f4915g.h();
    }

    public final VideoController getVideoController() {
        return this.f4915g.i();
    }

    public final VideoOptions getVideoOptions() {
        return this.f4915g.j();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        View childAt = getChildAt(0);
        if (childAt == null || childAt.getVisibility() == 8) {
            return;
        }
        int measuredWidth = childAt.getMeasuredWidth();
        int measuredHeight = childAt.getMeasuredHeight();
        int i12 = ((i10 - i8) - measuredWidth) / 2;
        int i13 = ((i11 - i9) - measuredHeight) / 2;
        childAt.layout(i12, i13, measuredWidth + i12, measuredHeight + i13);
    }

    @Override // android.view.View
    protected final void onMeasure(int i8, int i9) {
        int iB;
        int measuredWidth = 0;
        View childAt = getChildAt(0);
        if (childAt == null || childAt.getVisibility() == 8) {
            AdSize adSize = null;
            try {
                adSize = getAdSize();
            } catch (NullPointerException e8) {
                zzane.d("Unable to retrieve ad size.", e8);
            }
            if (adSize != null) {
                Context context = getContext();
                int iD = adSize.d(context);
                iB = adSize.b(context);
                measuredWidth = iD;
            } else {
                iB = 0;
            }
        } else {
            measureChild(childAt, i8, i9);
            measuredWidth = childAt.getMeasuredWidth();
            iB = childAt.getMeasuredHeight();
        }
        setMeasuredDimension(View.resolveSize(Math.max(measuredWidth, getSuggestedMinimumWidth()), i8), View.resolveSize(Math.max(iB, getSuggestedMinimumHeight()), i9));
    }

    public final void setAdListener(AdListener adListener) {
        this.f4915g.m(adListener);
    }

    public final void setAdSizes(AdSize... adSizeArr) {
        if (adSizeArr == null || adSizeArr.length <= 0) {
            throw new IllegalArgumentException("The supported ad sizes must contain at least one valid ad size.");
        }
        this.f4915g.y(adSizeArr);
    }

    public final void setAdUnitId(String str) {
        this.f4915g.o(str);
    }

    public final void setAppEventListener(AppEventListener appEventListener) {
        this.f4915g.p(appEventListener);
    }

    public final void setCorrelator(Correlator correlator) {
        this.f4915g.q(correlator);
    }

    public final void setManualImpressionsEnabled(boolean z8) {
        this.f4915g.r(z8);
    }

    public final void setOnCustomRenderedAdLoadedListener(OnCustomRenderedAdLoadedListener onCustomRenderedAdLoadedListener) {
        this.f4915g.s(onCustomRenderedAdLoadedListener);
    }

    public final void setVideoOptions(VideoOptions videoOptions) {
        this.f4915g.t(videoOptions);
    }
}
