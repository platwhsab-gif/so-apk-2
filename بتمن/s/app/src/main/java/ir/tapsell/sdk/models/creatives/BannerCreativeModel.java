package ir.tapsell.sdk.models.creatives;

import e3.c;

/* loaded from: classes.dex */
public abstract class BannerCreativeModel extends BaseCreativeModel {

    @c("bannerUrl")
    private String bannerUrl;

    public String getBannerUrl() {
        return this.bannerUrl;
    }

    public void setBannerUrl(String str) {
        this.bannerUrl = str;
    }
}
