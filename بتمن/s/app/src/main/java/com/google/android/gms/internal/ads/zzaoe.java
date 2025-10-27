package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

@zzadh
/* loaded from: classes.dex */
public final class zzaoe {

    /* renamed from: a, reason: collision with root package name */
    public static final Executor f8157a;

    /* renamed from: b, reason: collision with root package name */
    public static final Executor f8158b;

    /* renamed from: c, reason: collision with root package name */
    private static final zzaod f8159c;

    /* renamed from: d, reason: collision with root package name */
    private static final zzaod f8160d;

    static {
        r4 r4Var = new r4();
        f8157a = r4Var;
        s4 s4Var = new s4();
        f8158b = s4Var;
        f8159c = a(r4Var);
        f8160d = a(s4Var);
    }

    public static zzaod a(Executor executor) {
        return new t4(executor, null);
    }
}
