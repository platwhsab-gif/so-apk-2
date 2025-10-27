package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzjr;

/* loaded from: classes.dex */
final class kg extends zzjr.a<zzks> {

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ Context f6831b;

    /* renamed from: c, reason: collision with root package name */
    private final /* synthetic */ zzjn f6832c;

    /* renamed from: d, reason: collision with root package name */
    private final /* synthetic */ String f6833d;

    /* renamed from: e, reason: collision with root package name */
    private final /* synthetic */ zzxn f6834e;

    /* renamed from: f, reason: collision with root package name */
    private final /* synthetic */ zzjr f6835f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    kg(zzjr zzjrVar, Context context, zzjn zzjnVar, String str, zzxn zzxnVar) {
        super();
        this.f6835f = zzjrVar;
        this.f6831b = context;
        this.f6832c = zzjnVar;
        this.f6833d = str;
        this.f6834e = zzxnVar;
    }

    @Override // com.google.android.gms.internal.ads.zzjr.a
    public final /* synthetic */ zzks a(zzld zzldVar) throws RemoteException {
        return zzldVar.createInterstitialAdManager(ObjectWrapper.Z(this.f6831b), this.f6832c, this.f6833d, this.f6834e, 12451000);
    }

    @Override // com.google.android.gms.internal.ads.zzjr.a
    public final /* synthetic */ zzks b() throws RemoteException {
        zzks zzksVarC = this.f6835f.f9330c.c(this.f6831b, this.f6832c, this.f6833d, this.f6834e, 2);
        if (zzksVarC != null) {
            return zzksVarC;
        }
        zzjr zzjrVar = this.f6835f;
        zzjr.c(this.f6831b, "interstitial");
        return new zzmj();
    }
}
