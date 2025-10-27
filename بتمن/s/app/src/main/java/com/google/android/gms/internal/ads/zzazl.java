package com.google.android.gms.internal.ads;

import java.security.SecureRandom;

/* loaded from: classes.dex */
public final class zzazl {

    /* renamed from: a, reason: collision with root package name */
    private static final ThreadLocal<SecureRandom> f8469a = new j9();

    /* JADX INFO: Access modifiers changed from: private */
    public static SecureRandom a() {
        SecureRandom secureRandom = new SecureRandom();
        secureRandom.nextLong();
        return secureRandom;
    }

    public static byte[] c(int i8) {
        byte[] bArr = new byte[i8];
        f8469a.get().nextBytes(bArr);
        return bArr;
    }
}
