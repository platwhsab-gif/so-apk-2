package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class m9 {
    public static boolean a() {
        try {
            Class.forName("android.app.Application", false, null);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
