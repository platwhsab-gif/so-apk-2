package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class yb {

    /* renamed from: a, reason: collision with root package name */
    private final String f7379a;

    /* renamed from: b, reason: collision with root package name */
    private int f7380b = 0;

    yb(String str) {
        this.f7379a = str;
    }

    final boolean a() {
        return this.f7380b < this.f7379a.length();
    }

    final int b() {
        String str = this.f7379a;
        int i8 = this.f7380b;
        this.f7380b = i8 + 1;
        char cCharAt = str.charAt(i8);
        if (cCharAt < 55296) {
            return cCharAt;
        }
        int i9 = cCharAt & 8191;
        int i10 = 13;
        while (true) {
            String str2 = this.f7379a;
            int i11 = this.f7380b;
            this.f7380b = i11 + 1;
            char cCharAt2 = str2.charAt(i11);
            if (cCharAt2 < 55296) {
                return i9 | (cCharAt2 << i10);
            }
            i9 |= (cCharAt2 & 8191) << i10;
            i10 += 13;
        }
    }
}
