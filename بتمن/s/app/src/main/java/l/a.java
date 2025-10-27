package l;

import android.os.Bundle;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Integer f14179a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f14180b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f14181c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f14182d;

    /* renamed from: l.a$a, reason: collision with other inner class name */
    public static final class C0167a {

        /* renamed from: a, reason: collision with root package name */
        private Integer f14183a;

        /* renamed from: b, reason: collision with root package name */
        private Integer f14184b;

        /* renamed from: c, reason: collision with root package name */
        private Integer f14185c;

        /* renamed from: d, reason: collision with root package name */
        private Integer f14186d;

        public a a() {
            return new a(this.f14183a, this.f14184b, this.f14185c, this.f14186d);
        }

        public C0167a b(int i8) {
            this.f14183a = Integer.valueOf(i8 | (-16777216));
            return this;
        }
    }

    a(Integer num, Integer num2, Integer num3, Integer num4) {
        this.f14179a = num;
        this.f14180b = num2;
        this.f14181c = num3;
        this.f14182d = num4;
    }

    Bundle a() {
        Bundle bundle = new Bundle();
        Integer num = this.f14179a;
        if (num != null) {
            bundle.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", num.intValue());
        }
        Integer num2 = this.f14180b;
        if (num2 != null) {
            bundle.putInt("android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR", num2.intValue());
        }
        Integer num3 = this.f14181c;
        if (num3 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR", num3.intValue());
        }
        Integer num4 = this.f14182d;
        if (num4 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR", num4.intValue());
        }
        return bundle;
    }
}
