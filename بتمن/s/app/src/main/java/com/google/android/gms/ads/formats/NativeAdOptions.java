package com.google.android.gms.ads.formats;

import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.internal.ads.zzadh;

@zzadh
/* loaded from: classes.dex */
public final class NativeAdOptions {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f4916a;

    /* renamed from: b, reason: collision with root package name */
    private final int f4917b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f4918c;

    /* renamed from: d, reason: collision with root package name */
    private final int f4919d;

    /* renamed from: e, reason: collision with root package name */
    private final VideoOptions f4920e;

    public @interface AdChoicesPlacement {
    }

    public static final class Builder {

        /* renamed from: d, reason: collision with root package name */
        private VideoOptions f4924d;

        /* renamed from: a, reason: collision with root package name */
        private boolean f4921a = false;

        /* renamed from: b, reason: collision with root package name */
        private int f4922b = -1;

        /* renamed from: c, reason: collision with root package name */
        private boolean f4923c = false;

        /* renamed from: e, reason: collision with root package name */
        private int f4925e = 1;

        public final NativeAdOptions a() {
            return new NativeAdOptions(this);
        }

        public final Builder b(@AdChoicesPlacement int i8) {
            this.f4925e = i8;
            return this;
        }

        public final Builder c(int i8) {
            this.f4922b = i8;
            return this;
        }

        public final Builder d(boolean z8) {
            this.f4923c = z8;
            return this;
        }

        public final Builder e(boolean z8) {
            this.f4921a = z8;
            return this;
        }

        public final Builder f(VideoOptions videoOptions) {
            this.f4924d = videoOptions;
            return this;
        }
    }

    private NativeAdOptions(Builder builder) {
        this.f4916a = builder.f4921a;
        this.f4917b = builder.f4922b;
        this.f4918c = builder.f4923c;
        this.f4919d = builder.f4925e;
        this.f4920e = builder.f4924d;
    }

    public final int a() {
        return this.f4919d;
    }

    public final int b() {
        return this.f4917b;
    }

    public final VideoOptions c() {
        return this.f4920e;
    }

    public final boolean d() {
        return this.f4918c;
    }

    public final boolean e() {
        return this.f4916a;
    }
}
