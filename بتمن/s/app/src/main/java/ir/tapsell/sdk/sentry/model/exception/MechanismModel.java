package ir.tapsell.sdk.sentry.model.exception;

import e3.c;

/* loaded from: classes.dex */
public class MechanismModel {

    @c("data")
    private ExceptionDataModel data;

    @c("description")
    private String description;

    @c("handled")
    private boolean handled;

    @c("help_link")
    private String helpLink;

    @c("meta")
    private MetaModel meta;

    @c("type")
    private String type;

    public static class Builder {
        public ExceptionDataModel data;
        public String description;
        public boolean handled;
        public String help_link;
        public MetaModel meta;
        public String type;

        public MechanismModel build() {
            return new MechanismModel(this);
        }

        public Builder setData(ExceptionDataModel exceptionDataModel) {
            this.data = exceptionDataModel;
            return this;
        }

        public Builder setDescription(String str) {
            this.description = str;
            return this;
        }

        public Builder setHandled(boolean z8) {
            this.handled = z8;
            return this;
        }

        public Builder setHelp_link(String str) {
            this.help_link = str;
            return this;
        }

        public Builder setMeta(MetaModel metaModel) {
            this.meta = metaModel;
            return this;
        }

        public Builder setType(String str) {
            this.type = str;
            return this;
        }
    }

    private MechanismModel(Builder builder) {
        this.type = builder.type;
        this.description = builder.description;
        this.helpLink = builder.help_link;
        this.handled = builder.handled;
        this.meta = builder.meta;
        this.data = builder.data;
    }
}
