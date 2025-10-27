package ir.tapsell.sdk.sentry.model.contexts;

import e3.c;

/* loaded from: classes.dex */
public class OSContextModel {

    @c("build")
    private String build;

    @c("kernel_version")
    private String kernelVersion;

    @c("name")
    private String name;

    @c("raw_description")
    private String rawDescription;

    @c("rooted")
    private boolean rooted;

    @c("version")
    private String version;

    public static class Builder {
        private String build;
        private String kernelVersion;
        private String name;
        private String rawDescription;
        private boolean rooted;
        private String version;

        public OSContextModel build() {
            return new OSContextModel(this);
        }

        public Builder setBuild(String str) {
            this.build = str;
            return this;
        }

        public Builder setKernelVersion(String str) {
            this.kernelVersion = str;
            return this;
        }

        public Builder setName(String str) {
            this.name = str;
            return this;
        }

        public Builder setRawDescription(String str) {
            this.rawDescription = str;
            return this;
        }

        public Builder setRooted(boolean z8) {
            this.rooted = z8;
            return this;
        }

        public Builder setVersion(String str) {
            this.version = str;
            return this;
        }
    }

    private OSContextModel(Builder builder) {
        this.name = builder.name;
        this.version = builder.version;
        this.build = builder.build;
        this.kernelVersion = builder.kernelVersion;
        this.rooted = builder.rooted;
        this.rawDescription = builder.rawDescription;
    }
}
