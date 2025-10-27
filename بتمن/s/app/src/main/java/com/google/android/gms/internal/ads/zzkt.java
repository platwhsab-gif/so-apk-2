package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* loaded from: classes.dex */
public abstract class zzkt extends zzek implements zzks {
    public zzkt() {
        super("com.google.android.gms.ads.internal.client.IAdManager");
    }

    public static zzks m7(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
        return iInterfaceQueryLocalInterface instanceof zzks ? (zzks) iInterfaceQueryLocalInterface : new zzku(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzek
    protected final boolean dispatchTransaction(int i8, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
        IInterface iInterfaceV1;
        boolean zF;
        Parcelable parcelableZ0;
        String strG;
        zzkh zzkjVar = null;
        zzkx zzkzVar = null;
        zzlg zzliVar = null;
        zzke zzkgVar = null;
        zzla zzlcVar = null;
        switch (i8) {
            case 1:
                iInterfaceV1 = V1();
                parcel2.writeNoException();
                zzel.b(parcel2, iInterfaceV1);
                return true;
            case 2:
                destroy();
                parcel2.writeNoException();
                return true;
            case 3:
                zF = F();
                parcel2.writeNoException();
                zzel.d(parcel2, zF);
                return true;
            case 4:
                zF = P6((zzjj) zzel.a(parcel, zzjj.CREATOR));
                parcel2.writeNoException();
                zzel.d(parcel2, zF);
                return true;
            case 5:
                pause();
                parcel2.writeNoException();
                return true;
            case 6:
                A();
                parcel2.writeNoException();
                return true;
            case 7:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdListener");
                    zzkjVar = iInterfaceQueryLocalInterface instanceof zzkh ? (zzkh) iInterfaceQueryLocalInterface : new zzkj(strongBinder);
                }
                k2(zzkjVar);
                parcel2.writeNoException();
                return true;
            case 8:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAppEventListener");
                    zzlcVar = iInterfaceQueryLocalInterface2 instanceof zzla ? (zzla) iInterfaceQueryLocalInterface2 : new zzlc(strongBinder2);
                }
                W6(zzlcVar);
                parcel2.writeNoException();
                return true;
            case 9:
                showInterstitial();
                parcel2.writeNoException();
                return true;
            case 10:
                stopLoading();
                parcel2.writeNoException();
                return true;
            case 11:
                c6();
                parcel2.writeNoException();
                return true;
            case 12:
                parcelableZ0 = Z0();
                parcel2.writeNoException();
                zzel.g(parcel2, parcelableZ0);
                return true;
            case 13:
                v2((zzjn) zzel.a(parcel, zzjn.CREATOR));
                parcel2.writeNoException();
                return true;
            case 14:
                S6(zzaax.m7(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            case 15:
                L1(zzabd.m7(parcel.readStrongBinder()), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 16:
            case 17:
            case 27:
            case 28:
            default:
                return false;
            case 18:
                strG = g();
                parcel2.writeNoException();
                parcel2.writeString(strG);
                return true;
            case 19:
                y2(zzoe.m7(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            case 20:
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdClickListener");
                    zzkgVar = iInterfaceQueryLocalInterface3 instanceof zzke ? (zzke) iInterfaceQueryLocalInterface3 : new zzkg(strongBinder3);
                }
                Z4(zzkgVar);
                parcel2.writeNoException();
                return true;
            case 21:
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.client.ICorrelationIdProvider");
                    zzliVar = iInterfaceQueryLocalInterface4 instanceof zzlg ? (zzlg) iInterfaceQueryLocalInterface4 : new zzli(strongBinder4);
                }
                R5(zzliVar);
                parcel2.writeNoException();
                return true;
            case 22:
                T1(zzel.e(parcel));
                parcel2.writeNoException();
                return true;
            case 23:
                zF = n();
                parcel2.writeNoException();
                zzel.d(parcel2, zF);
                return true;
            case 24:
                y0(zzahf.m7(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            case 25:
                f0(parcel.readString());
                parcel2.writeNoException();
                return true;
            case 26:
                iInterfaceV1 = getVideoController();
                parcel2.writeNoException();
                zzel.b(parcel2, iInterfaceV1);
                return true;
            case 29:
                f7((zzmu) zzel.a(parcel, zzmu.CREATOR));
                parcel2.writeNoException();
                return true;
            case 30:
                M1((zzlu) zzel.a(parcel, zzlu.CREATOR));
                parcel2.writeNoException();
                return true;
            case 31:
                strG = M0();
                parcel2.writeNoException();
                parcel2.writeString(strG);
                return true;
            case 32:
                iInterfaceV1 = U4();
                parcel2.writeNoException();
                zzel.b(parcel2, iInterfaceV1);
                return true;
            case 33:
                iInterfaceV1 = L5();
                parcel2.writeNoException();
                zzel.b(parcel2, iInterfaceV1);
                return true;
            case 34:
                I(zzel.e(parcel));
                parcel2.writeNoException();
                return true;
            case 35:
                strG = l0();
                parcel2.writeNoException();
                parcel2.writeString(strG);
                return true;
            case 36:
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdMetadataListener");
                    zzkzVar = iInterfaceQueryLocalInterface5 instanceof zzkx ? (zzkx) iInterfaceQueryLocalInterface5 : new zzkz(strongBinder5);
                }
                J0(zzkzVar);
                parcel2.writeNoException();
                return true;
            case 37:
                parcelableZ0 = q0();
                parcel2.writeNoException();
                zzel.g(parcel2, parcelableZ0);
                return true;
        }
    }
}
