package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.ads.formats.NativeAd;
import java.util.ArrayList;
import java.util.List;

@zzadh
/* loaded from: classes.dex */
public final class zzpv extends NativeAd.AdChoicesInfo {

    /* renamed from: a, reason: collision with root package name */
    private final zzps f9772a;

    /* renamed from: b, reason: collision with root package name */
    private final List<NativeAd.Image> f9773b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private String f9774c;

    public zzpv(zzps zzpsVar) {
        zzpw zzpyVar;
        IBinder iBinder;
        this.f9772a = zzpsVar;
        try {
            this.f9774c = zzpsVar.H1();
        } catch (RemoteException e8) {
            zzane.d("", e8);
            this.f9774c = "";
        }
        try {
            for (zzpw zzpwVar : zzpsVar.F1()) {
                if (!(zzpwVar instanceof IBinder) || (iBinder = (IBinder) zzpwVar) == null) {
                    zzpyVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
                    zzpyVar = iInterfaceQueryLocalInterface instanceof zzpw ? (zzpw) iInterfaceQueryLocalInterface : new zzpy(iBinder);
                }
                if (zzpyVar != null) {
                    this.f9773b.add(new zzpz(zzpyVar));
                }
            }
        } catch (RemoteException e9) {
            zzane.d("", e9);
        }
    }
}
