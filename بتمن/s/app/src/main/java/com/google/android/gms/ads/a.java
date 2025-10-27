package com.google.android.gms.ads;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.ads.doubleclick.AppEventListener;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzjd;
import com.google.android.gms.internal.ads.zzly;

/* loaded from: classes.dex */
class a extends ViewGroup {

    /* renamed from: g, reason: collision with root package name */
    protected final zzly f4913g;

    public a(Context context, int i8) {
        super(context);
        this.f4913g = new zzly(this, i8);
    }

    public void a() {
        this.f4913g.a();
    }

    public void b(AdRequest adRequest) {
        this.f4913g.x(adRequest.a());
    }

    public void c() {
        this.f4913g.k();
    }

    public void d() {
        this.f4913g.l();
    }

    public AdListener getAdListener() {
        return this.f4913g.b();
    }

    public AdSize getAdSize() {
        return this.f4913g.c();
    }

    public String getAdUnitId() {
        return this.f4913g.e();
    }

    public String getMediationAdapterClassName() {
        return this.f4913g.g();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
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
    protected void onMeasure(int i8, int i9) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public void setAdListener(AdListener adListener) {
        this.f4913g.m(adListener);
        if (adListener == 0) {
            this.f4913g.w(null);
            this.f4913g.p(null);
            return;
        }
        if (adListener instanceof zzjd) {
            this.f4913g.w((zzjd) adListener);
        }
        if (adListener instanceof AppEventListener) {
            this.f4913g.p((AppEventListener) adListener);
        }
    }

    public void setAdSize(AdSize adSize) {
        this.f4913g.n(adSize);
    }

    public void setAdUnitId(String str) {
        this.f4913g.o(str);
    }
}
