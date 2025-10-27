package com.google.android.gms.common;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.internal.common.zzag;

@ShowFirstParty
@KeepForSdk
/* loaded from: classes.dex */
public class GmsSignatureVerifier {

    /* renamed from: a, reason: collision with root package name */
    private static final o f5481a;

    /* renamed from: b, reason: collision with root package name */
    private static final o f5482b;

    static {
        n nVar = new n();
        nVar.d("com.google.android.gms");
        nVar.a(204200000L);
        h hVar = j.f6143d;
        nVar.c(zzag.o(hVar.Z(), j.f6141b.Z()));
        h hVar2 = j.f6142c;
        nVar.b(zzag.o(hVar2.Z(), j.f6140a.Z()));
        f5481a = nVar.e();
        n nVar2 = new n();
        nVar2.d("com.android.vending");
        nVar2.a(82240000L);
        nVar2.c(zzag.n(hVar.Z()));
        nVar2.b(zzag.n(hVar2.Z()));
        f5482b = nVar2.e();
    }
}
