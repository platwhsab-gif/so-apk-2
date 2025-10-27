package com.google.android.gms.internal.ads;

import java.util.Date;
import java.util.HashSet;

@zzadh
/* loaded from: classes.dex */
public final class zzzc {
    public static int a(t0.a aVar) {
        int i8 = hl.f6715b[aVar.ordinal()];
        if (i8 == 2) {
            return 1;
        }
        if (i8 != 3) {
            return i8 != 4 ? 0 : 3;
        }
        return 2;
    }

    public static com.google.ads.mediation.a b(zzjj zzjjVar, boolean z8) {
        HashSet hashSet = zzjjVar.f9283k != null ? new HashSet(zzjjVar.f9283k) : null;
        Date date = new Date(zzjjVar.f9280h);
        int i8 = zzjjVar.f9282j;
        return new com.google.ads.mediation.a(date, i8 != 1 ? i8 != 2 ? t0.b.UNKNOWN : t0.b.FEMALE : t0.b.MALE, hashSet, z8, zzjjVar.f9289q);
    }
}
