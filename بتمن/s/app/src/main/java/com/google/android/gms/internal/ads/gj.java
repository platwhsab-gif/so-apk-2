package com.google.android.gms.internal.ads;

import java.util.Arrays;

@zzadh
/* loaded from: classes.dex */
final class gj {

    /* renamed from: a, reason: collision with root package name */
    private final Object[] f6663a;

    gj(zzjj zzjjVar, String str, int i8) {
        this.f6663a = com.google.android.gms.ads.internal.zzp.b((String) zzkb.g().c(zznk.A1), zzjjVar, str, i8, null);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gj) {
            return Arrays.equals(this.f6663a, ((gj) obj).f6663a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f6663a);
    }

    public final String toString() {
        String string = Arrays.toString(this.f6663a);
        StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 24);
        sb.append("[InterstitialAdPoolKey ");
        sb.append(string);
        sb.append("]");
        return sb.toString();
    }
}
