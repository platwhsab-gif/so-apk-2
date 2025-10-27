package com.google.android.gms.ads.formats;

import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.formats.NativeAd;
import java.util.List;

/* loaded from: classes.dex */
public abstract class UnifiedNativeAd {

    public interface OnUnifiedNativeAdLoadedListener {
        void b(UnifiedNativeAd unifiedNativeAd);
    }

    public interface UnconfirmedClickListener {
        void F0(String str);

        void V0();
    }

    public abstract String a();

    public abstract String b();

    public abstract String c();

    public abstract String d();

    public abstract NativeAd.Image e();

    public abstract List<NativeAd.Image> f();

    public abstract String g();

    public abstract Double h();

    public abstract String i();

    public abstract VideoController j();

    protected abstract Object k();

    public abstract Object l();
}
