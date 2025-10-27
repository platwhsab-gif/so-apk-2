package ir.tapsell.sdk.bannerads;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import ir.tapsell.sdk.NoProguard;
import ir.tapsell.sdk.models.SdkPlatformEnum;
import ir.tapsell.sdk.utils.h;
import java.util.HashMap;

/* loaded from: classes.dex */
public class TapsellBannerView extends FrameLayout implements NoProguard {
    TapsellBannerType mBannerType;
    private String mZoneId;
    private TapsellBannerWebView tapsellBannerWebView;
    private boolean webViewError;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13188a;

        static {
            int[] iArr = new int[TapsellBannerType.values().length];
            f13188a = iArr;
            try {
                iArr[TapsellBannerType.BANNER_320x50.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13188a[TapsellBannerType.BANNER_320x100.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13188a[TapsellBannerType.BANNER_250x250.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13188a[TapsellBannerType.BANNER_300x250.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private static class b extends View.BaseSavedState {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* renamed from: g, reason: collision with root package name */
        int f13189g;

        class a implements Parcelable.Creator<b> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel) {
                return new b(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public b[] newArray(int i8) {
                return new b[i8];
            }
        }

        private b(Parcel parcel) {
            super(parcel);
            this.f13189g = parcel.readInt();
        }

        /* synthetic */ b(Parcel parcel, a aVar) {
            this(parcel);
        }

        b(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            super.writeToParcel(parcel, i8);
            parcel.writeInt(this.f13189g);
        }
    }

    public TapsellBannerView(Context context, int i8, String str) {
        super(context);
        this.mBannerType = TapsellBannerType.fromValue(i8);
        this.mZoneId = str;
        try {
            TapsellBannerWebView tapsellBannerWebView = new TapsellBannerWebView(context, i8, str, SdkPlatformEnum.TAPSELL);
            this.tapsellBannerWebView = tapsellBannerWebView;
            addView(tapsellBannerWebView);
        } catch (Throwable unused) {
            this.webViewError = true;
        }
    }

    public TapsellBannerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        try {
            TapsellBannerWebView tapsellBannerWebView = new TapsellBannerWebView(context, attributeSet);
            this.tapsellBannerWebView = tapsellBannerWebView;
            addView(tapsellBannerWebView);
            ir.tapsell.sdk.bannerads.b.a(this, this.tapsellBannerWebView, context, attributeSet, 0, SdkPlatformEnum.TAPSELL);
        } catch (Throwable unused) {
            this.webViewError = true;
        }
    }

    public TapsellBannerView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        try {
            TapsellBannerWebView tapsellBannerWebView = new TapsellBannerWebView(context, attributeSet, i8);
            this.tapsellBannerWebView = tapsellBannerWebView;
            addView(tapsellBannerWebView);
            ir.tapsell.sdk.bannerads.b.a(this, this.tapsellBannerWebView, context, attributeSet, i8, SdkPlatformEnum.TAPSELL);
        } catch (Throwable unused) {
            this.webViewError = true;
        }
    }

    public TapsellBannerView(Context context, TapsellBannerType tapsellBannerType, String str) {
        super(context);
        this.mBannerType = tapsellBannerType;
        this.mZoneId = str;
        try {
            TapsellBannerWebView tapsellBannerWebView = new TapsellBannerWebView(context, tapsellBannerType, str, SdkPlatformEnum.TAPSELL);
            this.tapsellBannerWebView = tapsellBannerWebView;
            addView(tapsellBannerWebView);
        } catch (Throwable unused) {
            this.webViewError = true;
        }
    }

    public TapsellBannerView(Context context, TapsellBannerType tapsellBannerType, String str, TapsellBannerViewEventListener tapsellBannerViewEventListener) {
        super(context);
        this.mBannerType = tapsellBannerType;
        this.mZoneId = str;
        try {
            TapsellBannerWebView tapsellBannerWebView = new TapsellBannerWebView(context, tapsellBannerType, str, tapsellBannerViewEventListener, SdkPlatformEnum.TAPSELL);
            this.tapsellBannerWebView = tapsellBannerWebView;
            addView(tapsellBannerWebView);
        } catch (Throwable unused) {
            this.webViewError = true;
        }
    }

    public TapsellBannerView(Context context, TapsellBannerType tapsellBannerType, String str, SdkPlatformEnum sdkPlatformEnum) {
        super(context);
        this.mBannerType = tapsellBannerType;
        this.mZoneId = str;
        try {
            TapsellBannerWebView tapsellBannerWebView = new TapsellBannerWebView(context, tapsellBannerType, str, sdkPlatformEnum);
            this.tapsellBannerWebView = tapsellBannerWebView;
            addView(tapsellBannerWebView);
        } catch (Throwable unused) {
            this.webViewError = true;
        }
    }

    public void destroy() {
        TapsellBannerWebView tapsellBannerWebView = this.tapsellBannerWebView;
        if (tapsellBannerWebView != null) {
            removeView(tapsellBannerWebView);
            this.tapsellBannerWebView.removeAllViews();
            this.tapsellBannerWebView.destroy();
        }
    }

    public TapsellBannerType getBannerType() {
        return this.mBannerType;
    }

    public String getZoneId() {
        return this.mZoneId;
    }

    public void hideBannerView() {
        TapsellBannerWebView tapsellBannerWebView = this.tapsellBannerWebView;
        if (tapsellBannerWebView != null) {
            tapsellBannerWebView.hideBannerView();
        }
    }

    public void loadAd(Context context, String str, TapsellBannerType tapsellBannerType) {
        loadAd(context, str, tapsellBannerType, (HashMap<String, String>) null);
    }

    public void loadAd(Context context, String str, TapsellBannerType tapsellBannerType, HashMap<String, String> map) {
        TapsellBannerWebView tapsellBannerWebView = this.tapsellBannerWebView;
        if (tapsellBannerWebView == null || !ir.tapsell.sdk.b.f13164c) {
            return;
        }
        this.mZoneId = str;
        this.mBannerType = tapsellBannerType;
        tapsellBannerWebView.loadAd(context, str, tapsellBannerType, SdkPlatformEnum.TAPSELL, map);
    }

    public void loadAd(Context context, String str, SdkPlatformEnum sdkPlatformEnum, TapsellBannerType tapsellBannerType) {
        TapsellBannerWebView tapsellBannerWebView = this.tapsellBannerWebView;
        if (tapsellBannerWebView == null || !ir.tapsell.sdk.b.f13164c) {
            return;
        }
        this.mZoneId = str;
        this.mBannerType = tapsellBannerType;
        tapsellBannerWebView.loadAd(context, str, tapsellBannerType, sdkPlatformEnum);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i8, int i9) {
        int iA;
        float f8;
        float fA;
        float fA2;
        if (this.webViewError) {
            super.onMeasure(i8, i9);
            return;
        }
        Resources resources = getResources();
        if (w5.a.b() && this.mBannerType == null) {
            this.mBannerType = TapsellBannerType.BANNER_320x50;
        }
        int i10 = a.f13188a[this.mBannerType.ordinal()];
        if (i10 == 1) {
            iA = (int) h.a(resources, 320.0f);
            f8 = 50.0f;
        } else {
            if (i10 != 2) {
                if (i10 == 3) {
                    fA2 = h.a(resources, 250.0f);
                } else if (i10 != 4) {
                    f8 = 0.0f;
                    iA = (int) h.a(resources, 0.0f);
                } else {
                    fA2 = h.a(resources, 300.0f);
                }
                iA = (int) fA2;
                fA = h.a(resources, 250.0f);
                int i11 = (int) fA;
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.width = iA;
                layoutParams.height = i11;
                setLayoutParams(layoutParams);
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(iA, 1073741824), View.MeasureSpec.makeMeasureSpec(i11, 1073741824));
            }
            iA = (int) h.a(resources, 320.0f);
            f8 = 100.0f;
        }
        fA = h.a(resources, f8);
        int i112 = (int) fA;
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        layoutParams2.width = iA;
        layoutParams2.height = i112;
        setLayoutParams(layoutParams2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(iA, 1073741824), View.MeasureSpec.makeMeasureSpec(i112, 1073741824));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        b bVar = (b) parcelable;
        super.onRestoreInstanceState(bVar.getSuperState());
        this.mBannerType = TapsellBannerType.fromValue(bVar.f13189g);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        if (this.webViewError) {
            return super.onSaveInstanceState();
        }
        b bVar = new b(super.onSaveInstanceState());
        bVar.f13189g = this.mBannerType.getValue();
        return bVar;
    }

    @Override // android.view.View
    public boolean performClick() {
        return super.performClick();
    }

    public void setEventListener(TapsellBannerViewEventListener tapsellBannerViewEventListener) {
        if (this.webViewError) {
            tapsellBannerViewEventListener.onError("can't access webView");
            return;
        }
        TapsellBannerWebView tapsellBannerWebView = this.tapsellBannerWebView;
        if (tapsellBannerWebView == null || tapsellBannerViewEventListener == null) {
            return;
        }
        tapsellBannerWebView.setEventListener(tapsellBannerViewEventListener);
    }

    public void showBannerView() {
        TapsellBannerWebView tapsellBannerWebView = this.tapsellBannerWebView;
        if (tapsellBannerWebView == null) {
            return;
        }
        tapsellBannerWebView.showBannerView();
    }
}
