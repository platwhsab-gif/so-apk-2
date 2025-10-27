package ir.tapsell.sdk.sentry.model.contexts;

import e3.c;

/* loaded from: classes.dex */
public class RuntimeContextModel {

    @c("name")
    private String name;

    @c("raw_description")
    private String rawDescription;

    @c("version")
    private String version;

    private static class Builder {
        private String name;
        private String rawDescription;
        private String version;

        public RuntimeContextModel build() {
            return new RuntimeContextModel(this);
        }

        public Builder setName(String str) {
            this.name = str;
            return this;
        }

        public Builder setRawDescription(String str) {
            this.rawDescription = str;
            return this;
        }

        public Builder setVersion(String str) {
            this.version = str;
            return this;
        }
    }

    private RuntimeContextModel(Builder builder) {
        this.name = builder.name;
        this.version = builder.version;
        this.rawDescription = builder.rawDescription;
    }
}
