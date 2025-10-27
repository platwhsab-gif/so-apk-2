package com.bumptech.glide.load.engine.prefill;

import android.graphics.Bitmap;

/* loaded from: classes.dex */
public final class PreFillType {

    /* renamed from: e, reason: collision with root package name */
    static final Bitmap.Config f3721e = Bitmap.Config.RGB_565;

    /* renamed from: a, reason: collision with root package name */
    private final int f3722a;

    /* renamed from: b, reason: collision with root package name */
    private final int f3723b;

    /* renamed from: c, reason: collision with root package name */
    private final Bitmap.Config f3724c;

    /* renamed from: d, reason: collision with root package name */
    private final int f3725d;

    public static class Builder {
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PreFillType)) {
            return false;
        }
        PreFillType preFillType = (PreFillType) obj;
        return this.f3723b == preFillType.f3723b && this.f3722a == preFillType.f3722a && this.f3725d == preFillType.f3725d && this.f3724c == preFillType.f3724c;
    }

    public int hashCode() {
        return (((((this.f3722a * 31) + this.f3723b) * 31) + this.f3724c.hashCode()) * 31) + this.f3725d;
    }

    public String toString() {
        return "PreFillSize{width=" + this.f3722a + ", height=" + this.f3723b + ", config=" + this.f3724c + ", weight=" + this.f3725d + '}';
    }
}
