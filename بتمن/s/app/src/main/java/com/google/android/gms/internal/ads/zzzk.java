package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: classes.dex */
public abstract class zzzk extends zzek implements zzzj {
    public zzzk() {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
    }

    @Override // com.google.android.gms.internal.ads.zzek
    protected final boolean dispatchTransaction(int i8, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
        zzzt zzztVarB4;
        zzzm zzznVar = null;
        zzzh zzziVar = null;
        zzzf zzzgVar = null;
        switch (i8) {
            case 1:
                IObjectWrapper iObjectWrapperO = IObjectWrapper.Stub.O(parcel.readStrongBinder());
                String string = parcel.readString();
                Bundle bundle = (Bundle) zzel.a(parcel, Bundle.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.ISignalsCallback");
                    zzznVar = iInterfaceQueryLocalInterface instanceof zzzm ? (zzzm) iInterfaceQueryLocalInterface : new zzzn(strongBinder);
                }
                X4(iObjectWrapperO, string, bundle, zzznVar);
                parcel2.writeNoException();
                return true;
            case 2:
                zzztVarB4 = b4();
                parcel2.writeNoException();
                zzel.g(parcel2, zzztVarB4);
                return true;
            case 3:
                zzztVarB4 = o3();
                parcel2.writeNoException();
                zzel.g(parcel2, zzztVarB4);
                return true;
            case 4:
                byte[] bArrCreateByteArray = parcel.createByteArray();
                String string2 = parcel.readString();
                Bundle bundle2 = (Bundle) zzel.a(parcel, Bundle.CREATOR);
                IObjectWrapper iObjectWrapperO2 = IObjectWrapper.Stub.O(parcel.readStrongBinder());
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
                    zzzgVar = iInterfaceQueryLocalInterface2 instanceof zzzf ? (zzzf) iInterfaceQueryLocalInterface2 : new zzzg(strongBinder2);
                }
                T2(bArrCreateByteArray, string2, bundle2, iObjectWrapperO2, zzzgVar, zzxu.m7(parcel.readStrongBinder()), (zzjn) zzel.a(parcel, zzjn.CREATOR));
                parcel2.writeNoException();
                return true;
            case 5:
                zzlo videoController = getVideoController();
                parcel2.writeNoException();
                zzel.b(parcel2, videoController);
                return true;
            case 6:
                byte[] bArrCreateByteArray2 = parcel.createByteArray();
                String string3 = parcel.readString();
                Bundle bundle3 = (Bundle) zzel.a(parcel, Bundle.CREATOR);
                IObjectWrapper iObjectWrapperO3 = IObjectWrapper.Stub.O(parcel.readStrongBinder());
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IInterstitialCallback");
                    zzziVar = iInterfaceQueryLocalInterface3 instanceof zzzh ? (zzzh) iInterfaceQueryLocalInterface3 : new zzzi(strongBinder3);
                }
                J2(bArrCreateByteArray2, string3, bundle3, iObjectWrapperO3, zzziVar, zzxu.m7(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            case 7:
                showInterstitial();
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
