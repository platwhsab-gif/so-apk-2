package com.google.android.gms.ads;

import android.location.Location;
import android.os.Bundle;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.mediation.MediationAdapter;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.ads.zzlw;
import com.google.android.gms.internal.ads.zzlx;
import java.util.Date;

@VisibleForTesting
/* loaded from: classes.dex */
public final class AdRequest {

    /* renamed from: a, reason: collision with root package name */
    private final zzlw f4886a;

    @VisibleForTesting
    public static final class Builder {

        /* renamed from: a, reason: collision with root package name */
        private final zzlx f4887a;

        public Builder() {
            zzlx zzlxVar = new zzlx();
            this.f4887a = zzlxVar;
            zzlxVar.e("B3EEABB8EE11C2BE770B684D95219ECB");
        }

        public final Builder a(String str) {
            this.f4887a.d(str);
            return this;
        }

        public final Builder b(Class<? extends MediationAdapter> cls, Bundle bundle) {
            this.f4887a.b(cls, bundle);
            if (cls.equals(AdMobAdapter.class) && bundle.getBoolean("_emulatorLiveAds")) {
                this.f4887a.f("B3EEABB8EE11C2BE770B684D95219ECB");
            }
            return this;
        }

        public final Builder c(String str) {
            this.f4887a.e(str);
            return this;
        }

        public final AdRequest d() {
            return new AdRequest(this);
        }

        public final Builder e(Date date) {
            this.f4887a.c(date);
            return this;
        }

        public final Builder f(int i8) {
            this.f4887a.x(i8);
            return this;
        }

        public final Builder g(boolean z8) {
            this.f4887a.s(z8);
            return this;
        }

        public final Builder h(Location location) {
            this.f4887a.h(location);
            return this;
        }

        public final Builder i(boolean z8) {
            this.f4887a.q(z8);
            return this;
        }
    }

    private AdRequest(Builder builder) {
        this.f4886a = new zzlw(builder.f4887a);
    }

    public final zzlw a() {
        return this.f4886a;
    }
}
