package com.google.android.gms.iid;

/* loaded from: classes.dex */
abstract class d {

    /* renamed from: a, reason: collision with root package name */
    private static d f6403a;

    d() {
    }

    static synchronized d b() {
        if (f6403a == null) {
            f6403a = new a();
        }
        return f6403a;
    }

    abstract e<Boolean> a(String str, boolean z8);
}
