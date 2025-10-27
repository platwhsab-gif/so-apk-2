package ir.tapsell.sdk.models.requestModels.userExtraInfo;

import e3.c;
import java.io.Serializable;

/* loaded from: classes.dex */
public class AdInfo implements Serializable {

    @c("advertisingId")
    private String advertisingId;

    @c("app_set_id")
    private String appSetId;

    @c("app_set_scope")
    private String appSetScope;

    @c("limitAdTrackingEnabled")
    private Boolean limitAdTrackingEnabled;

    @c("userAdvertisingId")
    private String userAdvertisingId;

    public AdInfo() {
    }

    public AdInfo(String str, Boolean bool) {
        setAdvertisingId(str);
        setLimitAdTrackingEnabled(bool);
    }

    public AdInfo(String str, Boolean bool, String str2) {
        setAdvertisingId(str);
        setLimitAdTrackingEnabled(bool);
        this.userAdvertisingId = str2;
    }

    public String getAdvertisingId() {
        return this.advertisingId;
    }

    public String getAppSetId() {
        return this.appSetId;
    }

    public String getAppSetScope() {
        return this.appSetScope;
    }

    public Boolean getLimitAdTrackingEnabled() {
        return this.limitAdTrackingEnabled;
    }

    public String getUserAdvertisingId() {
        return this.userAdvertisingId;
    }

    public void setAdvertisingId(String str) {
        this.advertisingId = str;
    }

    public void setAppSetId(String str) {
        this.appSetId = str;
    }

    public void setAppSetScope(String str) {
        this.appSetScope = str;
    }

    public void setLimitAdTrackingEnabled(Boolean bool) {
        this.limitAdTrackingEnabled = bool;
    }

    public void setUserAdvertisingId(String str) {
        this.userAdvertisingId = str;
    }
}
