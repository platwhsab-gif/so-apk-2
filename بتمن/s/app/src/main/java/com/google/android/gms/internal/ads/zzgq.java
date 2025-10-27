package com.google.android.gms.internal.ads;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

@zzadh
/* loaded from: classes.dex */
public abstract class zzgq {

    /* renamed from: b, reason: collision with root package name */
    private static MessageDigest f9093b;

    /* renamed from: a, reason: collision with root package name */
    protected Object f9094a = new Object();

    protected final MessageDigest a() {
        synchronized (this.f9094a) {
            MessageDigest messageDigest = f9093b;
            if (messageDigest != null) {
                return messageDigest;
            }
            for (int i8 = 0; i8 < 2; i8++) {
                try {
                    f9093b = MessageDigest.getInstance("MD5");
                } catch (NoSuchAlgorithmException unused) {
                }
            }
            return f9093b;
        }
    }

    abstract byte[] b(String str);
}
