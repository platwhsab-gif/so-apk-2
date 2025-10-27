package com.google.android.gms.ads.formats;

/* loaded from: classes.dex */
public interface NativeCustomTemplateAd {

    public interface OnCustomClickListener {
        void e(NativeCustomTemplateAd nativeCustomTemplateAd, String str);
    }

    public interface OnCustomTemplateAdLoadedListener {
        void c(NativeCustomTemplateAd nativeCustomTemplateAd);
    }

    String y();
}
