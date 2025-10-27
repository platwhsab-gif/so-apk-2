package ir.tapsell.sdk.sentry.model;

import e3.c;

/* loaded from: classes.dex */
public class TagsModel {

    @c("app_id")
    private String appId;

    @c("app_target")
    private int appTarget;

    @c("brand")
    private String brand;

    @c("tapsell_sdk_platform")
    private String sdkPlatform;

    @c("tapsell_sdk_version")
    private String sdkVersion;

    public static class Builder {
        private String appId;
        private int appTarget;
        private String brand;
        private String sdkPlatform;
        private String sdkVersion;

        public TagsModel build() {
            return new TagsModel(this);
        }

        public Builder setAppID(String str) {
            this.appId = str;
            return this;
        }

        public Builder setAppTarget(int i8) {
            this.appTarget = i8;
            return this;
        }

        public Builder setBrand(String str) {
            this.brand = str;
            return this;
        }

        public Builder setSdkPlatform(String str) {
            this.sdkPlatform = str;
            return this;
        }

        public Builder setSdkVersion(String str) {
            this.sdkVersion = str;
            return this;
        }
    }

    private TagsModel(Builder builder) {
        this.appId = builder.appId;
        this.appTarget = builder.appTarget;
        this.brand = builder.brand;
        this.sdkPlatform = builder.sdkPlatform;
        this.sdkVersion = builder.sdkVersion;
    }
}
