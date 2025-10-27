package com.google.android.gms.ads.internal.overlay;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.zzaq;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.ads.zzang;

/* loaded from: classes.dex */
public final class zzm implements Parcelable.Creator<AdOverlayInfoParcel> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ AdOverlayInfoParcel createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        zzc zzcVar = null;
        IBinder iBinderA = null;
        IBinder iBinderA2 = null;
        IBinder iBinderA3 = null;
        IBinder iBinderA4 = null;
        String strP = null;
        String strP2 = null;
        IBinder iBinderA5 = null;
        String strP3 = null;
        zzang zzangVar = null;
        String strP4 = null;
        zzaq zzaqVar = null;
        IBinder iBinderA6 = null;
        boolean zW = false;
        int iB = 0;
        int iB2 = 0;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            switch (SafeParcelReader.v(iZ)) {
                case 2:
                    zzcVar = (zzc) SafeParcelReader.o(parcel, iZ, zzc.CREATOR);
                    break;
                case 3:
                    iBinderA = SafeParcelReader.A(parcel, iZ);
                    break;
                case 4:
                    iBinderA2 = SafeParcelReader.A(parcel, iZ);
                    break;
                case 5:
                    iBinderA3 = SafeParcelReader.A(parcel, iZ);
                    break;
                case 6:
                    iBinderA4 = SafeParcelReader.A(parcel, iZ);
                    break;
                case 7:
                    strP = SafeParcelReader.p(parcel, iZ);
                    break;
                case 8:
                    zW = SafeParcelReader.w(parcel, iZ);
                    break;
                case 9:
                    strP2 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 10:
                    iBinderA5 = SafeParcelReader.A(parcel, iZ);
                    break;
                case 11:
                    iB = SafeParcelReader.B(parcel, iZ);
                    break;
                case 12:
                    iB2 = SafeParcelReader.B(parcel, iZ);
                    break;
                case 13:
                    strP3 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 14:
                    zzangVar = (zzang) SafeParcelReader.o(parcel, iZ, zzang.CREATOR);
                    break;
                case 15:
                default:
                    SafeParcelReader.F(parcel, iZ);
                    break;
                case 16:
                    strP4 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 17:
                    zzaqVar = (zzaq) SafeParcelReader.o(parcel, iZ, zzaq.CREATOR);
                    break;
                case 18:
                    iBinderA6 = SafeParcelReader.A(parcel, iZ);
                    break;
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new AdOverlayInfoParcel(zzcVar, iBinderA, iBinderA2, iBinderA3, iBinderA4, strP, zW, strP2, iBinderA5, iB, iB2, strP3, zzangVar, strP4, zzaqVar, iBinderA6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ AdOverlayInfoParcel[] newArray(int i8) {
        return new AdOverlayInfoParcel[i8];
    }
}
