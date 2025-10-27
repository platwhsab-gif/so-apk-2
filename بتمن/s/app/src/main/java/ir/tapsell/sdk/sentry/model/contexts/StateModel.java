package ir.tapsell.sdk.sentry.model.contexts;

import e3.c;

/* loaded from: classes.dex */
public class StateModel {

    @c("type")
    private String type;

    @c("value")
    private StateValueModel value;

    public static class Builder {
        private String type;
        private StateValueModel value;

        public StateModel build() {
            return new StateModel(this);
        }

        public Builder setType(String str) {
            this.type = str;
            return this;
        }

        public Builder setValue(StateValueModel stateValueModel) {
            this.value = stateValueModel;
            return this;
        }
    }

    private StateModel(Builder builder) {
        this.type = builder.type;
        this.value = builder.value;
    }
}
