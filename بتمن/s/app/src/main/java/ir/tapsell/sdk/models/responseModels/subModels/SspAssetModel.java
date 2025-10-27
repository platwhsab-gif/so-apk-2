package ir.tapsell.sdk.models.responseModels.subModels;

import e3.c;
import java.io.Serializable;

/* loaded from: classes.dex */
public class SspAssetModel implements Serializable {

    @c("logoUrl")
    private String logoUrl;

    @c("playVideoIconUrl")
    private String playVideoIconUrl;

    public SspAssetModel(String str, String str2) {
        this.logoUrl = str;
        this.playVideoIconUrl = str2;
    }

    public String getLogoUrl() {
        return this.logoUrl;
    }

    public String getPlayVideoIconUrl() {
        return this.playVideoIconUrl;
    }

    public void setLogoUrl(String str) {
        this.logoUrl = str;
    }

    public void setPlayVideoIconUrl(String str) {
        this.playVideoIconUrl = str;
    }
}
