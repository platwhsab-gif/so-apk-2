package com.google.android.gms.internal.ads;

import java.util.List;

/* loaded from: classes.dex */
abstract class ab {

    /* renamed from: a, reason: collision with root package name */
    private static final ab f6459a;

    /* renamed from: b, reason: collision with root package name */
    private static final ab f6460b;

    static {
        bb bbVar = null;
        f6459a = new cb();
        f6460b = new db();
    }

    private ab() {
    }

    static ab c() {
        return f6459a;
    }

    static ab d() {
        return f6460b;
    }

    abstract <L> List<L> a(Object obj, long j8);

    abstract <L> void b(Object obj, Object obj2, long j8);

    abstract void e(Object obj, long j8);
}
