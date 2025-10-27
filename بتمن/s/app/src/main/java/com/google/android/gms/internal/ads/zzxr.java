package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: classes.dex */
public abstract class zzxr extends zzek implements zzxq {
    public zzxr() {
        super("com.google.android.gms.ads.internal.mediation.client.IMediationAdapter");
    }

    @Override // com.google.android.gms.internal.ads.zzek
    protected final boolean dispatchTransaction(int i8, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
        IInterface view;
        boolean zIsInitialized;
        Bundle bundleZzmq;
        zzxt zzxvVar = null;
        switch (i8) {
            case 1:
                IObjectWrapper iObjectWrapperO = IObjectWrapper.Stub.O(parcel.readStrongBinder());
                zzjn zzjnVar = (zzjn) zzel.a(parcel, zzjn.CREATOR);
                zzjj zzjjVar = (zzjj) zzel.a(parcel, zzjj.CREATOR);
                String string = parcel.readString();
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzxvVar = iInterfaceQueryLocalInterface instanceof zzxt ? (zzxt) iInterfaceQueryLocalInterface : new zzxv(strongBinder);
                }
                v4(iObjectWrapperO, zzjnVar, zzjjVar, string, zzxvVar);
                parcel2.writeNoException();
                return true;
            case 2:
                view = getView();
                parcel2.writeNoException();
                zzel.b(parcel2, view);
                return true;
            case 3:
                IObjectWrapper iObjectWrapperO2 = IObjectWrapper.Stub.O(parcel.readStrongBinder());
                zzjj zzjjVar2 = (zzjj) zzel.a(parcel, zzjj.CREATOR);
                String string2 = parcel.readString();
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzxvVar = iInterfaceQueryLocalInterface2 instanceof zzxt ? (zzxt) iInterfaceQueryLocalInterface2 : new zzxv(strongBinder2);
                }
                L2(iObjectWrapperO2, zzjjVar2, string2, zzxvVar);
                parcel2.writeNoException();
                return true;
            case 4:
                showInterstitial();
                parcel2.writeNoException();
                return true;
            case 5:
                destroy();
                parcel2.writeNoException();
                return true;
            case 6:
                IObjectWrapper iObjectWrapperO3 = IObjectWrapper.Stub.O(parcel.readStrongBinder());
                zzjn zzjnVar2 = (zzjn) zzel.a(parcel, zzjn.CREATOR);
                zzjj zzjjVar3 = (zzjj) zzel.a(parcel, zzjj.CREATOR);
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzxvVar = iInterfaceQueryLocalInterface3 instanceof zzxt ? (zzxt) iInterfaceQueryLocalInterface3 : new zzxv(strongBinder3);
                }
                u6(iObjectWrapperO3, zzjnVar2, zzjjVar3, string3, string4, zzxvVar);
                parcel2.writeNoException();
                return true;
            case 7:
                IObjectWrapper iObjectWrapperO4 = IObjectWrapper.Stub.O(parcel.readStrongBinder());
                zzjj zzjjVar4 = (zzjj) zzel.a(parcel, zzjj.CREATOR);
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzxvVar = iInterfaceQueryLocalInterface4 instanceof zzxt ? (zzxt) iInterfaceQueryLocalInterface4 : new zzxv(strongBinder4);
                }
                F5(iObjectWrapperO4, zzjjVar4, string5, string6, zzxvVar);
                parcel2.writeNoException();
                return true;
            case 8:
                pause();
                parcel2.writeNoException();
                return true;
            case 9:
                A();
                parcel2.writeNoException();
                return true;
            case 10:
                O1(IObjectWrapper.Stub.O(parcel.readStrongBinder()), (zzjj) zzel.a(parcel, zzjj.CREATOR), parcel.readString(), zzaid.m7(parcel.readStrongBinder()), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 11:
                t2((zzjj) zzel.a(parcel, zzjj.CREATOR), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 12:
                showVideo();
                parcel2.writeNoException();
                return true;
            case 13:
                zIsInitialized = isInitialized();
                parcel2.writeNoException();
                zzel.d(parcel2, zIsInitialized);
                return true;
            case 14:
                IObjectWrapper iObjectWrapperO5 = IObjectWrapper.Stub.O(parcel.readStrongBinder());
                zzjj zzjjVar5 = (zzjj) zzel.a(parcel, zzjj.CREATOR);
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
                    zzxvVar = iInterfaceQueryLocalInterface5 instanceof zzxt ? (zzxt) iInterfaceQueryLocalInterface5 : new zzxv(strongBinder5);
                }
                U5(iObjectWrapperO5, zzjjVar5, string7, string8, zzxvVar, (zzpl) zzel.a(parcel, zzpl.CREATOR), parcel.createStringArrayList());
                parcel2.writeNoException();
                return true;
            case 15:
                view = H4();
                parcel2.writeNoException();
                zzel.b(parcel2, view);
                return true;
            case 16:
                view = u5();
                parcel2.writeNoException();
                zzel.b(parcel2, view);
                return true;
            case 17:
                bundleZzmq = zzmq();
                parcel2.writeNoException();
                zzel.g(parcel2, bundleZzmq);
                return true;
            case 18:
                bundleZzmq = getInterstitialAdapterInfo();
                parcel2.writeNoException();
                zzel.g(parcel2, bundleZzmq);
                return true;
            case 19:
                bundleZzmq = S3();
                parcel2.writeNoException();
                zzel.g(parcel2, bundleZzmq);
                return true;
            case 20:
                R6((zzjj) zzel.a(parcel, zzjj.CREATOR), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 21:
                v5(IObjectWrapper.Stub.O(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            case 22:
                zIsInitialized = q1();
                parcel2.writeNoException();
                zzel.d(parcel2, zIsInitialized);
                return true;
            case 23:
                J4(IObjectWrapper.Stub.O(parcel.readStrongBinder()), zzaid.m7(parcel.readStrongBinder()), parcel.createStringArrayList());
                parcel2.writeNoException();
                return true;
            case 24:
                view = u2();
                parcel2.writeNoException();
                zzel.b(parcel2, view);
                return true;
            case 25:
                I(zzel.e(parcel));
                parcel2.writeNoException();
                return true;
            case 26:
                view = getVideoController();
                parcel2.writeNoException();
                zzel.b(parcel2, view);
                return true;
            case 27:
                view = n6();
                parcel2.writeNoException();
                zzel.b(parcel2, view);
                return true;
            default:
                return false;
        }
    }
}
