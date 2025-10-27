package com.google.android.gms.common.images;

/* loaded from: classes.dex */
public final class Size {

    /* renamed from: a, reason: collision with root package name */
    private final int f5930a;

    /* renamed from: b, reason: collision with root package name */
    private final int f5931b;

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof Size) {
            Size size = (Size) obj;
            if (this.f5930a == size.f5930a && this.f5931b == size.f5931b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i8 = this.f5931b;
        int i9 = this.f5930a;
        return i8 ^ ((i9 >>> 16) | (i9 << 16));
    }

    public String toString() {
        int i8 = this.f5930a;
        int i9 = this.f5931b;
        StringBuilder sb = new StringBuilder(23);
        sb.append(i8);
        sb.append("x");
        sb.append(i9);
        return sb.toString();
    }
}
