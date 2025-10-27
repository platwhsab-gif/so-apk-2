package com.google.android.gms.internal.ads;

import android.text.TextUtils;

@zzadh
/* loaded from: classes.dex */
public final class zznp {
    public static void a(zznn zznnVar, zznm zznmVar) {
        if (zznmVar.a() == null) {
            throw new IllegalArgumentException("Context can't be null. Please set up context in CsiConfiguration.");
        }
        if (TextUtils.isEmpty(zznmVar.b())) {
            throw new IllegalArgumentException("AfmaVersion can't be null or empty. Please set up afmaVersion in CsiConfiguration.");
        }
        zznnVar.b(zznmVar.a(), zznmVar.b(), zznmVar.c(), zznmVar.d());
    }
}
