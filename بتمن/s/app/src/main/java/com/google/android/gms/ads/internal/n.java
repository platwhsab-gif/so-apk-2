package com.google.android.gms.ads.internal;

import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.ads.internal.gmsg.zzv;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzaqw;
import com.google.android.gms.internal.ads.zzxz;
import com.google.android.gms.internal.ads.zzyc;
import java.util.Map;

/* loaded from: classes.dex */
final class n implements zzv<zzaqw> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ zzxz f5071a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ zzac f5072b;

    /* renamed from: c, reason: collision with root package name */
    private final /* synthetic */ zzyc f5073c;

    n(zzxz zzxzVar, zzac zzacVar, zzyc zzycVar) {
        this.f5071a = zzxzVar;
        this.f5072b = zzacVar;
        this.f5073c = zzycVar;
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final /* synthetic */ void zza(zzaqw zzaqwVar, Map map) {
        zzaqw zzaqwVar2 = zzaqwVar;
        View view = zzaqwVar2.getView();
        if (view != null) {
            try {
                zzxz zzxzVar = this.f5071a;
                if (zzxzVar != null) {
                    if (zzxzVar.Y()) {
                        zzas.j(zzaqwVar2);
                        return;
                    } else {
                        this.f5071a.R(ObjectWrapper.Z(view));
                        this.f5072b.f5199a.i();
                        return;
                    }
                }
                zzyc zzycVar = this.f5073c;
                if (zzycVar != null) {
                    if (zzycVar.Y()) {
                        zzas.j(zzaqwVar2);
                    } else {
                        this.f5073c.R(ObjectWrapper.Z(view));
                        this.f5072b.f5199a.i();
                    }
                }
            } catch (RemoteException e8) {
                zzane.e("Unable to call handleClick on mapper", e8);
            }
        }
    }
}
