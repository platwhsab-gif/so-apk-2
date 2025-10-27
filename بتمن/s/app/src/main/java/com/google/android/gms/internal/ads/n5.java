package com.google.android.gms.internal.ads;

import android.os.Looper;

/* loaded from: classes.dex */
final class n5 implements Runnable {
    n5(m5 m5Var) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        Looper.myLooper().quit();
    }
}
