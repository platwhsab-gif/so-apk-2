package ir.tapsell.sdk.bannerads;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import ir.tapsell.sdk.R;
import ir.tapsell.sdk.models.SdkPlatformEnum;

/* loaded from: classes.dex */
class b {
    static void a(TapsellBannerView tapsellBannerView, TapsellBannerWebView tapsellBannerWebView, Context context, AttributeSet attributeSet, int i8, SdkPlatformEnum sdkPlatformEnum) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.TapsellBannerView, 0, 0);
            try {
                int i9 = typedArrayObtainStyledAttributes.getInt(R.styleable.TapsellBannerView_tapsell_banner_type, -1);
                tapsellBannerView.mBannerType = TapsellBannerType.fromValue(i9);
                tapsellBannerWebView.mBannerType = TapsellBannerType.fromValue(i9);
                tapsellBannerWebView.mZoneId = typedArrayObtainStyledAttributes.getString(R.styleable.TapsellBannerView_tapsell_zone_id);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        if (ir.tapsell.sdk.b.f13164c) {
            tapsellBannerWebView.initialize(context, sdkPlatformEnum);
        }
    }
}
