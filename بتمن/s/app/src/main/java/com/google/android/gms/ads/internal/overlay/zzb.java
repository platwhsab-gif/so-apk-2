package com.google.android.gms.ads.internal.overlay;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zzb implements Parcelable.Creator<zzc> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzc createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        String strP = null;
        String strP2 = null;
        String strP3 = null;
        String strP4 = null;
        String strP5 = null;
        String strP6 = null;
        String strP7 = null;
        Intent intent = null;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            switch (SafeParcelReader.v(iZ)) {
                case 2:
                    strP = SafeParcelReader.p(parcel, iZ);
                    break;
                case 3:
                    strP2 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 4:
                    strP3 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 5:
                    strP4 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 6:
                    strP5 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 7:
                    strP6 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 8:
                    strP7 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 9:
                    intent = (Intent) SafeParcelReader.o(parcel, iZ, Intent.CREATOR);
                    break;
                default:
                    SafeParcelReader.F(parcel, iZ);
                    break;
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new zzc(strP, strP2, strP3, strP4, strP5, strP6, strP7, intent);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzc[] newArray(int i8) {
        return new zzc[i8];
    }
}
