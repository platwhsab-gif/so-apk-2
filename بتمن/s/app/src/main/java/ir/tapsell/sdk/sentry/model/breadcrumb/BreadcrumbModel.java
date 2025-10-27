package ir.tapsell.sdk.sentry.model.breadcrumb;

import e3.c;

/* loaded from: classes.dex */
public class BreadcrumbModel {

    @c("category")
    private String category;

    @c("data")
    private BreadcrumbDataModel data;

    @c("level")
    private String level;

    @c("message")
    private String message;

    @c("timestamp")
    private String timestamp;

    @c("type")
    private String type;

    public static class Builder {
        private String category;
        private BreadcrumbDataModel data;
        private String level;
        private String message;
        private String timestamp;
        private String type;

        public BreadcrumbModel build() {
            return new BreadcrumbModel(this);
        }

        public Builder setCategory(String str) {
            this.category = str;
            return this;
        }

        public Builder setData(BreadcrumbDataModel breadcrumbDataModel) {
            this.data = breadcrumbDataModel;
            return this;
        }

        public Builder setLevel(String str) {
            this.level = str;
            return this;
        }

        public Builder setMessage(String str) {
            this.message = str;
            return this;
        }

        public Builder setTimestamp(String str) {
            this.timestamp = str;
            return this;
        }

        public Builder setType(String str) {
            this.type = str;
            return this;
        }
    }

    private BreadcrumbModel(Builder builder) {
        this.type = builder.type;
        this.category = builder.category;
        this.message = builder.message;
        this.data = builder.data;
        this.timestamp = builder.timestamp;
        this.level = builder.level;
    }
}
