package com.google.android.gms.internal.ads;

import android.content.Context;

@zzadh
/* loaded from: classes.dex */
public final class zzuq {

    /* renamed from: a, reason: collision with root package name */
    private Context f9854a;

    public final void a(Context context) {
        if (this.f9854a != null) {
            return;
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        this.f9854a = context;
    }
}
