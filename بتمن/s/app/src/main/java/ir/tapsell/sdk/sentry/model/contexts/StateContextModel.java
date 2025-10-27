package ir.tapsell.sdk.sentry.model.contexts;

import e3.c;

/* loaded from: classes.dex */
public class StateContextModel {

    @c("state")
    private StateModel stateModel;

    public static class Builder {
        private StateModel stateModel;

        public StateContextModel build() {
            return new StateContextModel(this);
        }

        public Builder setStateModel(StateModel stateModel) {
            this.stateModel = stateModel;
            return this;
        }
    }

    private StateContextModel(Builder builder) {
        this.stateModel = builder.stateModel;
    }
}
