package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzjr;

/* loaded from: classes.dex */
final class jg extends zzjr.a<zzks> {

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ Context f6785b;

    /* renamed from: c, reason: collision with root package name */
    private final /* synthetic */ zzjn f6786c;

    /* renamed from: d, reason: collision with root package name */
    private final /* synthetic */ String f6787d;

    /* renamed from: e, reason: collision with root package name */
    private final /* synthetic */ zzjr f6788e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    jg(zzjr zzjrVar, Context context, zzjn zzjnVar, String str) {
        super();
        this.f6788e = zzjrVar;
        this.f6785b = context;
        this.f6786c = zzjnVar;
        this.f6787d = str;
    }

    @Override // com.google.android.gms.internal.ads.zzjr.a
    public final /* synthetic */ zzks a(zzld zzldVar) throws RemoteException {
        return zzldVar.createSearchAdManager(ObjectWrapper.Z(this.f6785b), this.f6786c, this.f6787d, 12451000);
    }

    @Override // com.google.android.gms.internal.ads.zzjr.a
    public final /* synthetic */ zzks b() throws RemoteException {
        zzks zzksVarC = this.f6788e.f9330c.c(this.f6785b, this.f6786c, this.f6787d, null, 3);
        if (zzksVarC != null) {
            return zzksVarC;
        }
        zzjr zzjrVar = this.f6788e;
        zzjr.c(this.f6785b, "search");
        return new zzmj();
    }
}
