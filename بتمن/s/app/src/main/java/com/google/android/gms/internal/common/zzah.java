package com.google.android.gms.internal.common;

/* loaded from: classes.dex */
public final class zzah {
    static Object[] a(Object[] objArr, int i8) {
        for (int i9 = 0; i9 < i8; i9++) {
            if (objArr[i9] == null) {
                StringBuilder sb = new StringBuilder(20);
                sb.append("at index ");
                sb.append(i9);
                throw new NullPointerException(sb.toString());
            }
        }
        return objArr;
    }
}
