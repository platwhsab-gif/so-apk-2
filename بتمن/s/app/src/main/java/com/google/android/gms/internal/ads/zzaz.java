package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class zzaz {
    public static int a(int i8) {
        if (i8 >= 0 && i8 <= 2) {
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

    public static int b(int i8) {
        if (i8 >= 0 && i8 <= 2) {
            return i8;
        }
        StringBuilder sb = new StringBuilder(41);
        sb.append(i8);
        sb.append(" is not a valid enum ProtoName");
        throw new IllegalArgumentException(sb.toString());
    }

    public static int c(int i8) {
        if (i8 >= 0 && i8 <= 3) {
            return i8;
        }
        StringBuilder sb = new StringBuilder(48);
        sb.append(i8);
        sb.append(" is not a valid enum EncryptionMethod");
        throw new IllegalArgumentException(sb.toString());
    }
}
