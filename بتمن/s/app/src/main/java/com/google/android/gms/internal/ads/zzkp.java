package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class zzkp extends zzej implements zzkn {
    zzkp(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
    }

    @Override // com.google.android.gms.internal.ads.zzkn
    public final zzkk C1() throws RemoteException {
        zzkk zzkmVar;
        Parcel parcelO = O(1, C());
        IBinder strongBinder = parcelO.readStrongBinder();
        if (strongBinder == null) {
            zzkmVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoader");
            zzkmVar = iInterfaceQueryLocalInterface instanceof zzkk ? (zzkk) iInterfaceQueryLocalInterface : new zzkm(strongBinder);
        }
        parcelO.recycle();
        return zzkmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzkn
    public final void C3(String str, zzrf zzrfVar, zzrc zzrcVar) throws RemoteException {
        Parcel parcelC = C();
        parcelC.writeString(str);
        zzel.b(parcelC, zzrfVar);
        zzel.b(parcelC, zzrcVar);
        T(5, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzkn
    public final void C5(zzqw zzqwVar) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, zzqwVar);
        T(3, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzkn
    public final void e1(zzkh zzkhVar) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, zzkhVar);
        T(2, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzkn
    public final void e5(zzpl zzplVar) throws RemoteException {
        Parcel parcelC = C();
        zzel.c(parcelC, zzplVar);
        T(6, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzkn
    public final void q6(zzqz zzqzVar) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, zzqzVar);
        T(4, parcelC);
    }

    @Override // com.google.android.gms.internal.ads.zzkn
    public final void s6(zzrl zzrlVar) throws RemoteException {
        Parcel parcelC = C();
        zzel.b(parcelC, zzrlVar);
        T(10, parcelC);
    }
}
