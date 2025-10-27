package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzjr;

/* loaded from: classes.dex */
final class ig extends zzjr.a<zzks> {

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ Context f6734b;

    /* renamed from: c, reason: collision with root package name */
    private final /* synthetic */ zzjn f6735c;

    /* renamed from: d, reason: collision with root package name */
    private final /* synthetic */ String f6736d;

    /* renamed from: e, reason: collision with root package name */
    private final /* synthetic */ zzxn f6737e;

    /* renamed from: f, reason: collision with root package name */
    private final /* synthetic */ zzjr f6738f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ig(zzjr zzjrVar, Context context, zzjn zzjnVar, String str, zzxn zzxnVar) {
        super();
        this.f6738f = zzjrVar;
        this.f6734b = context;
        this.f6735c = zzjnVar;
        this.f6736d = str;
        this.f6737e = zzxnVar;
    }

    @Override // com.google.android.gms.internal.ads.zzjr.a
    public final /* synthetic */ zzks a(zzld zzldVar) throws RemoteException {
        return zzldVar.createBannerAdManager(ObjectWrapper.Z(this.f6734b), this.f6735c, this.f6736d, this.f6737e, 12451000);
    }

    @Override // com.google.android.gms.internal.ads.zzjr.a
    public final /* synthetic */ zzks b() throws RemoteException {
        zzks zzksVarC = this.f6738f.f9330c.c(this.f6734b, this.f6735c, this.f6736d, this.f6737e, 1);
        if (zzksVarC != null) {
            return zzksVarC;
        }
        zzjr zzjrVar = this.f6738f;
        zzjr.c(this.f6734b, "banner");
        return new zzmj();
    }
}
