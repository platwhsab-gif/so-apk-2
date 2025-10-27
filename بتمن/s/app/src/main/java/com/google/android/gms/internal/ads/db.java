package com.google.android.gms.internal.ads;

import java.util.List;

/* loaded from: classes.dex */
final class db extends ab {
    private db() {
        super();
    }

    private static <E> zzbbt<E> f(Object obj, long j8) {
        return (zzbbt) vc.I(obj, j8);
    }

    @Override // com.google.android.gms.internal.ads.ab
    final <L> List<L> a(Object obj, long j8) {
        zzbbt zzbbtVarF = f(obj, j8);
        if (zzbbtVarF.N()) {
            return zzbbtVarF;
        }
        int size = zzbbtVarF.size();
        zzbbt zzbbtVarU = zzbbtVarF.u(size == 0 ? 10 : size << 1);
        vc.g(obj, j8, zzbbtVarU);
        return zzbbtVarU;
    }

    @Override // com.google.android.gms.internal.ads.ab
    final <E> void b(Object obj, Object obj2, long j8) {
        zzbbt zzbbtVarF = f(obj, j8);
        zzbbt zzbbtVarF2 = f(obj2, j8);
        int size = zzbbtVarF.size();
        int size2 = zzbbtVarF2.size();
        if (size > 0 && size2 > 0) {
            if (!zzbbtVarF.N()) {
                zzbbtVarF = zzbbtVarF.u(size2 + size);
            }
            zzbbtVarF.addAll(zzbbtVarF2);
        }
        if (size > 0) {
            zzbbtVarF2 = zzbbtVarF;
        }
        vc.g(obj, j8, zzbbtVarF2);
    }

    @Override // com.google.android.gms.internal.ads.ab
    final void e(Object obj, long j8) {
        f(obj, j8).f();
    }
}
