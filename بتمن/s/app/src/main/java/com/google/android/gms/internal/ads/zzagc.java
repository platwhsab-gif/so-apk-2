package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.WeakHashMap;
import java.util.concurrent.Future;

@zzadh
/* loaded from: classes.dex */
public final class zzagc {

    /* renamed from: a, reason: collision with root package name */
    private WeakHashMap<Context, o1> f7818a = new WeakHashMap<>();

    public final Future<zzaga> b(Context context) {
        return zzaki.a(new n1(this, context));
    }
}
