package com.google.android.gms.internal.ads;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes.dex */
final class md implements Runnable {
    private md() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            MessageDigest unused = kd.f6823b = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException unused2) {
        } catch (Throwable th) {
            kd.f6826e.countDown();
            throw th;
        }
        kd.f6826e.countDown();
    }
}
