package ir.tapsell.sdk.sentry.model.sdk;

import e3.c;

/* loaded from: classes.dex */
public class PackageModel {

    @c("name")
    private String name;

    @c("version")
    private String version;

    public static class Builder {
        private String name;
        private String version;

        public PackageModel build() {
            return new PackageModel(this);
        }

        public Builder setName(String str) {
            this.name = str;
            return this;
        }

        public Builder setVersion(String str) {
            this.version = str;
            return this;
        }
    }

    private PackageModel(Builder builder) {
        this.name = builder.name;
        this.version = builder.version;
    }
}
