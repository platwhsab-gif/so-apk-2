package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class zzia {
    public static int a(int i8) {
        if (i8 >= 0 && i8 <= 1) {
            return i8;
        }
        if (i8 >= 1000 && i8 <= 1000) {
            return i8;
        }
        StringBuilder sb = new StringBuilder(43);
        sb.append(i8);
        sb.append(" is not a valid enum EnumBoolean");
        throw new IllegalArgumentException(sb.toString());
    }
}
