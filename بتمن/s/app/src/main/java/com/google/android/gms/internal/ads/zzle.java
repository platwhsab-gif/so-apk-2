package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: classes.dex */
public abstract class zzle extends zzek implements zzld {
    public zzle() {
        super("com.google.android.gms.ads.internal.client.IClientApi");
    }

    public static zzld asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IClientApi");
        return iInterfaceQueryLocalInterface instanceof zzld ? (zzld) iInterfaceQueryLocalInterface : new zzlf(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzek
    protected final boolean dispatchTransaction(int i8, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
        IInterface iInterfaceCreateBannerAdManager;
        switch (i8) {
            case 1:
                iInterfaceCreateBannerAdManager = createBannerAdManager(IObjectWrapper.Stub.O(parcel.readStrongBinder()), (zzjn) zzel.a(parcel, zzjn.CREATOR), parcel.readString(), zzxo.m7(parcel.readStrongBinder()), parcel.readInt());
                break;
            case 2:
                iInterfaceCreateBannerAdManager = createInterstitialAdManager(IObjectWrapper.Stub.O(parcel.readStrongBinder()), (zzjn) zzel.a(parcel, zzjn.CREATOR), parcel.readString(), zzxo.m7(parcel.readStrongBinder()), parcel.readInt());
                break;
            case 3:
                iInterfaceCreateBannerAdManager = createAdLoaderBuilder(IObjectWrapper.Stub.O(parcel.readStrongBinder()), parcel.readString(), zzxo.m7(parcel.readStrongBinder()), parcel.readInt());
                break;
            case 4:
                iInterfaceCreateBannerAdManager = getMobileAdsSettingsManager(IObjectWrapper.Stub.O(parcel.readStrongBinder()));
                break;
            case 5:
                iInterfaceCreateBannerAdManager = createNativeAdViewDelegate(IObjectWrapper.Stub.O(parcel.readStrongBinder()), IObjectWrapper.Stub.O(parcel.readStrongBinder()));
                break;
            case 6:
                iInterfaceCreateBannerAdManager = createRewardedVideoAd(IObjectWrapper.Stub.O(parcel.readStrongBinder()), zzxo.m7(parcel.readStrongBinder()), parcel.readInt());
                break;
            case 7:
                iInterfaceCreateBannerAdManager = createInAppPurchaseManager(IObjectWrapper.Stub.O(parcel.readStrongBinder()));
                break;
            case 8:
                iInterfaceCreateBannerAdManager = createAdOverlay(IObjectWrapper.Stub.O(parcel.readStrongBinder()));
                break;
            case 9:
                iInterfaceCreateBannerAdManager = getMobileAdsSettingsManagerWithClientJarVersion(IObjectWrapper.Stub.O(parcel.readStrongBinder()), parcel.readInt());
                break;
            case 10:
                iInterfaceCreateBannerAdManager = createSearchAdManager(IObjectWrapper.Stub.O(parcel.readStrongBinder()), (zzjn) zzel.a(parcel, zzjn.CREATOR), parcel.readString(), parcel.readInt());
                break;
            case 11:
                iInterfaceCreateBannerAdManager = createNativeAdViewHolderDelegate(IObjectWrapper.Stub.O(parcel.readStrongBinder()), IObjectWrapper.Stub.O(parcel.readStrongBinder()), IObjectWrapper.Stub.O(parcel.readStrongBinder()));
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        zzel.b(parcel2, iInterfaceCreateBannerAdManager);
        return true;
    }
}
