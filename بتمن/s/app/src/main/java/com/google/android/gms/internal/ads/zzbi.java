package com.google.android.gms.internal.ads;

import android.util.Base64;

/* loaded from: classes.dex */
public final class zzbi {
    public static String a(byte[] bArr, boolean z8) {
        return Base64.encodeToString(bArr, z8 ? 11 : 2);
    }

    public static byte[] b(String str, boolean z8) throws IllegalArgumentException {
        byte[] bArrDecode = Base64.decode(str, z8 ? 11 : 2);
        if (bArrDecode.length != 0 || str.length() <= 0) {
            return bArrDecode;
        }
        throw new IllegalArgumentException(str.length() != 0 ? "Unable to decode ".concat(str) : new String("Unable to decode "));
    }
}
