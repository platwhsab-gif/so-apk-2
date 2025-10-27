package com.google.android.gms.ads.search;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzly;

@zzadh
/* loaded from: classes.dex */
public final class SearchAdView extends ViewGroup {

    /* renamed from: g, reason: collision with root package name */
    private final zzly f5406g;

    public final AdListener getAdListener() {
        return this.f5406g.b();
    }

    public final AdSize getAdSize() {
        return this.f5406g.c();
    }

    public final String getAdUnitId() {
        return this.f5406g.e();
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
        this.f5406g.m(adListener);
    }

    public final void setAdSize(AdSize adSize) {
        this.f5406g.n(adSize);
    }

    public final void setAdUnitId(String str) {
        this.f5406g.o(str);
    }
}
