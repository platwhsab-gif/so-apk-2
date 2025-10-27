package ir.tapsell.sdk.sentry.model.contexts;

import e3.c;

/* loaded from: classes.dex */
public class GPUContextModel {

    @c("api_type")
    private String apiType;

    @c("id")
    private String id;

    @c("memory_size")
    private int memorySize;

    @c("multi_threaded_rendering")
    private boolean multiThreadedRendering;

    @c("name")
    private String name;

    @c("npot_support")
    private String npotSupport;

    @c("vendor_id")
    private String vendorId;

    @c("vendor_name")
    private String vendorName;

    @c("version")
    private String version;

    public static class Builder {
        private String apiType;
        private String id;
        private int memorySize;
        private boolean multiThreadedRendering;
        private String name;
        private String npotSupport;
        private String vendorId;
        private String vendorName;
        private String version;

        public GPUContextModel build() {
            return new GPUContextModel(this);
        }

        public Builder setApiType(String str) {
            this.apiType = str;
            return this;
        }

        public Builder setId(String str) {
            this.id = str;
            return this;
        }

        public Builder setMemorySize(int i8) {
            this.memorySize = i8;
            return this;
        }

        public Builder setMultiThreadedRendering(boolean z8) {
            this.multiThreadedRendering = z8;
            return this;
        }

        public Builder setName(String str) {
            this.name = str;
            return this;
        }

        public Builder setNpotSupport(String str) {
            this.npotSupport = str;
            return this;
        }

        public Builder setVendorId(String str) {
            this.vendorId = str;
            return this;
        }

        public Builder setVendorName(String str) {
            this.vendorName = str;
            return this;
        }

        public Builder setVersion(String str) {
            this.version = str;
            return this;
        }
    }

    private GPUContextModel(Builder builder) {
        this.name = builder.name;
        this.version = builder.version;
        this.id = builder.id;
        this.vendorId = builder.vendorId;
        this.vendorName = builder.vendorName;
        this.memorySize = builder.memorySize;
        this.apiType = builder.apiType;
        this.multiThreadedRendering = builder.multiThreadedRendering;
        this.npotSupport = builder.npotSupport;
    }
}
