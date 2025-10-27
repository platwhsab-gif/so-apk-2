package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.formats.PublisherAdViewOptions;

/* loaded from: classes.dex */
public abstract class zzko extends zzek implements zzkn {
    public zzko() {
        super("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
    }

    @Override // com.google.android.gms.internal.ads.zzek
    protected final boolean dispatchTransaction(int i8, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
        zzkh zzkjVar = null;
        zzlg zzliVar = null;
        switch (i8) {
            case 1:
                zzkk zzkkVarC1 = C1();
                parcel2.writeNoException();
                zzel.b(parcel2, zzkkVarC1);
                return true;
            case 2:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdListener");
                    zzkjVar = iInterfaceQueryLocalInterface instanceof zzkh ? (zzkh) iInterfaceQueryLocalInterface : new zzkj(strongBinder);
                }
                e1(zzkjVar);
                break;
            case 3:
                C5(zzqx.m7(parcel.readStrongBinder()));
                break;
            case 4:
                q6(zzra.m7(parcel.readStrongBinder()));
                break;
            case 5:
                C3(parcel.readString(), zzrg.m7(parcel.readStrongBinder()), zzrd.m7(parcel.readStrongBinder()));
                break;
            case 6:
                e5((zzpl) zzel.a(parcel, zzpl.CREATOR));
                break;
            case 7:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.ICorrelationIdProvider");
                    zzliVar = iInterfaceQueryLocalInterface2 instanceof zzlg ? (zzlg) iInterfaceQueryLocalInterface2 : new zzli(strongBinder2);
                }
                B4(zzliVar);
                break;
            case 8:
                F6(zzrj.m7(parcel.readStrongBinder()), (zzjn) zzel.a(parcel, zzjn.CREATOR));
                break;
            case 9:
                F2((PublisherAdViewOptions) zzel.a(parcel, PublisherAdViewOptions.CREATOR));
                break;
            case 10:
                s6(zzrm.m7(parcel.readStrongBinder()));
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
