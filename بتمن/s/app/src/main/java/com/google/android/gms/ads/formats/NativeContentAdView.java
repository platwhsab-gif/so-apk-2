package com.google.android.gms.ads.formats;

import android.view.View;
import com.google.android.gms.internal.ads.zzane;

/* loaded from: classes.dex */
public final class NativeContentAdView extends NativeAdView {
    public final View getAdvertiserView() {
        return super.b("1004");
    }

    public final View getBodyView() {
        return super.b("1002");
    }

    public final View getCallToActionView() {
        return super.b("1003");
    }

    public final View getHeadlineView() {
        return super.b("1001");
    }

    public final View getImageView() {
        return super.b("1005");
    }

    public final View getLogoView() {
        return super.b("1006");
    }

    public final MediaView getMediaView() {
        View viewB = super.b("1009");
        if (viewB instanceof MediaView) {
            return (MediaView) viewB;
        }
        if (viewB == null) {
            return null;
        }
        zzane.f("View is not an instance of MediaView");
        return null;
    }

    public final void setAdvertiserView(View view) {
        super.a("1004", view);
    }

    public final void setBodyView(View view) {
        super.a("1002", view);
    }

    public final void setCallToActionView(View view) {
        super.a("1003", view);
    }

    public final void setHeadlineView(View view) {
        super.a("1001", view);
    }

    public final void setImageView(View view) {
        super.a("1005", view);
    }

    public final void setLogoView(View view) {
        super.a("1006", view);
    }

    public final void setMediaView(MediaView mediaView) {
        super.a("1009", mediaView);
    }
}
