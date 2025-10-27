package com.google.android.gms.ads;

import android.content.Context;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.ads.zzamu;
import com.google.android.gms.internal.ads.zzjn;
import com.google.android.gms.internal.ads.zzkb;

@VisibleForTesting
/* loaded from: classes.dex */
public final class AdSize {

    /* renamed from: d, reason: collision with root package name */
    public static final AdSize f4888d = new AdSize(320, 50, "320x50_mb");

    /* renamed from: e, reason: collision with root package name */
    public static final AdSize f4889e = new AdSize(468, 60, "468x60_as");

    /* renamed from: f, reason: collision with root package name */
    public static final AdSize f4890f = new AdSize(320, 100, "320x100_as");

    /* renamed from: g, reason: collision with root package name */
    public static final AdSize f4891g = new AdSize(728, 90, "728x90_as");

    /* renamed from: h, reason: collision with root package name */
    public static final AdSize f4892h = new AdSize(300, 250, "300x250_as");

    /* renamed from: i, reason: collision with root package name */
    public static final AdSize f4893i = new AdSize(160, 600, "160x600_as");

    /* renamed from: j, reason: collision with root package name */
    public static final AdSize f4894j = new AdSize(-1, -2, "smart_banner");

    /* renamed from: k, reason: collision with root package name */
    public static final AdSize f4895k = new AdSize(-3, -4, "fluid");

    /* renamed from: l, reason: collision with root package name */
    public static final AdSize f4896l = new AdSize(50, 50, "50x50_mb");

    /* renamed from: m, reason: collision with root package name */
    public static final AdSize f4897m = new AdSize(-3, 0, "search_v2");

    /* renamed from: a, reason: collision with root package name */
    private final int f4898a;

    /* renamed from: b, reason: collision with root package name */
    private final int f4899b;

    /* renamed from: c, reason: collision with root package name */
    private final String f4900c;

    public AdSize(int i8, int i9) {
        String strValueOf = i8 == -1 ? "FULL" : String.valueOf(i8);
        String strValueOf2 = i9 == -2 ? "AUTO" : String.valueOf(i9);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 4 + String.valueOf(strValueOf2).length());
        sb.append(strValueOf);
        sb.append("x");
        sb.append(strValueOf2);
        sb.append("_as");
        this(i8, i9, sb.toString());
    }

    AdSize(int i8, int i9, String str) {
        if (i8 < 0 && i8 != -1 && i8 != -3) {
            StringBuilder sb = new StringBuilder(37);
            sb.append("Invalid width for AdSize: ");
            sb.append(i8);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i9 >= 0 || i9 == -2 || i9 == -4) {
            this.f4898a = i8;
            this.f4899b = i9;
            this.f4900c = str;
        } else {
            StringBuilder sb2 = new StringBuilder(38);
            sb2.append("Invalid height for AdSize: ");
            sb2.append(i9);
            throw new IllegalArgumentException(sb2.toString());
        }
    }

    public final int a() {
        return this.f4899b;
    }

    public final int b(Context context) {
        int i8 = this.f4899b;
        if (i8 == -4 || i8 == -3) {
            return -1;
        }
        if (i8 == -2) {
            return zzjn.t(context.getResources().getDisplayMetrics());
        }
        zzkb.b();
        return zzamu.a(context, this.f4899b);
    }

    public final int c() {
        return this.f4898a;
    }

    public final int d(Context context) {
        int i8 = this.f4898a;
        if (i8 == -4 || i8 == -3) {
            return -1;
        }
        if (i8 == -1) {
            return zzjn.r(context.getResources().getDisplayMetrics());
        }
        zzkb.b();
        return zzamu.a(context, this.f4898a);
    }

    public final boolean e() {
        return this.f4898a == -3 && this.f4899b == -4;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AdSize)) {
            return false;
        }
        AdSize adSize = (AdSize) obj;
        return this.f4898a == adSize.f4898a && this.f4899b == adSize.f4899b && this.f4900c.equals(adSize.f4900c);
    }

    public final int hashCode() {
        return this.f4900c.hashCode();
    }

    public final String toString() {
        return this.f4900c;
    }
}
