package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* loaded from: classes.dex */
final class yf implements Comparator<zzgy> {
    yf(zzgr zzgrVar) {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(zzgy zzgyVar, zzgy zzgyVar2) {
        zzgy zzgyVar3 = zzgyVar;
        zzgy zzgyVar4 = zzgyVar2;
        int i8 = zzgyVar3.f9102c - zzgyVar4.f9102c;
        return i8 != 0 ? i8 : (int) (zzgyVar3.f9100a - zzgyVar4.f9100a);
    }
}
