package ir.tapsell.sdk.sentry.model.exception;

import e3.c;
import java.util.List;

/* loaded from: classes.dex */
public class ExceptionInterface {

    @c("values")
    private List<ExceptionModel> values;

    public static class Builder {
        private List<ExceptionModel> values;

        public ExceptionInterface build() {
            return new ExceptionInterface(this);
        }

        public Builder setValues(List<ExceptionModel> list) {
            this.values = list;
            return this;
        }
    }

    private ExceptionInterface(Builder builder) {
        this.values = builder.values;
    }
}
