package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzjr;

/* loaded from: classes.dex */
final class lg extends zzjr.a<zzkn> {

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ Context f6874b;

    /* renamed from: c, reason: collision with root package name */
    private final /* synthetic */ String f6875c;

    /* renamed from: d, reason: collision with root package name */
    private final /* synthetic */ zzxn f6876d;

    /* renamed from: e, reason: collision with root package name */
    private final /* synthetic */ zzjr f6877e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    lg(zzjr zzjrVar, Context context, String str, zzxn zzxnVar) {
        super();
        this.f6877e = zzjrVar;
        this.f6874b = context;
        this.f6875c = str;
        this.f6876d = zzxnVar;
    }

    @Override // com.google.android.gms.internal.ads.zzjr.a
    public final /* synthetic */ zzkn a(zzld zzldVar) throws RemoteException {
        return zzldVar.createAdLoaderBuilder(ObjectWrapper.Z(this.f6874b), this.f6875c, this.f6876d, 12451000);
    }

    @Override // com.google.android.gms.internal.ads.zzjr.a
    public final /* synthetic */ zzkn b() throws RemoteException {
        zzkn zzknVarC = this.f6877e.f9331d.c(this.f6874b, this.f6875c, this.f6876d);
        if (zzknVarC != null) {
            return zzknVarC;
        }
        zzjr zzjrVar = this.f6877e;
        zzjr.c(this.f6874b, "native_ad");
        return new zzmf();
    }
}
