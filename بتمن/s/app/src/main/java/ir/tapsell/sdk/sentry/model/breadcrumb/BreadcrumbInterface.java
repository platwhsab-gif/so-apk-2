package ir.tapsell.sdk.sentry.model.breadcrumb;

import e3.c;
import java.util.List;

/* loaded from: classes.dex */
public class BreadcrumbInterface {

    @c("values")
    private List<BreadcrumbModel> values;

    public static class Builder {
        private List<BreadcrumbModel> values;

        private Builder() {
        }

        public BreadcrumbInterface build() {
            return new BreadcrumbInterface(this);
        }

        public Builder setValues(List<BreadcrumbModel> list) {
            this.values = list;
            return this;
        }
    }

    private BreadcrumbInterface(Builder builder) {
        this.values = builder.values;
    }
}
