package com.google.android.gms.internal.ads;

import android.content.Context;

@zzadh
/* loaded from: classes.dex */
public final class zzwg {

    /* renamed from: a, reason: collision with root package name */
    private final Object f9885a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private zzwn f9886b;

    public final zzwn a(Context context, zzang zzangVar) {
        zzwn zzwnVar;
        synchronized (this.f9885a) {
            if (this.f9886b == null) {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    context = applicationContext;
                }
                this.f9886b = new zzwn(context, zzangVar, (String) zzkb.g().c(zznk.f9448b));
            }
            zzwnVar = this.f9886b;
        }
        return zzwnVar;
    }
}
