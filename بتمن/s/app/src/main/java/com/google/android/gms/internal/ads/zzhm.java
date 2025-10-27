package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zzhm implements Parcelable.Creator<zzhl> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzhl createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        long jC = 0;
        long jC2 = 0;
        String strP = null;
        String strP2 = null;
        String strP3 = null;
        String strP4 = null;
        Bundle bundleF = null;
        boolean zW = false;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            switch (SafeParcelReader.v(iZ)) {
                case 2:
                    strP = SafeParcelReader.p(parcel, iZ);
                    break;
                case 3:
                    jC = SafeParcelReader.C(parcel, iZ);
                    break;
                case 4:
                    strP2 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 5:
                    strP3 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 6:
                    strP4 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 7:
                    bundleF = SafeParcelReader.f(parcel, iZ);
                    break;
                case 8:
                    zW = SafeParcelReader.w(parcel, iZ);
                    break;
                case 9:
                    jC2 = SafeParcelReader.C(parcel, iZ);
                    break;
                default:
                    SafeParcelReader.F(parcel, iZ);
                    break;
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new zzhl(strP, jC, strP2, strP3, strP4, bundleF, zW, jC2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzhl[] newArray(int i8) {
        return new zzhl[i8];
    }
}
