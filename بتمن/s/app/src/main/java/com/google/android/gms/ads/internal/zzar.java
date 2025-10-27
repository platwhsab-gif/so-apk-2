package com.google.android.gms.ads.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zzar implements Parcelable.Creator<zzaq> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzaq createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        String strP = null;
        boolean zW = false;
        boolean zW2 = false;
        boolean zW3 = false;
        float fY = 0.0f;
        int iB = 0;
        boolean zW4 = false;
        boolean zW5 = false;
        boolean zW6 = false;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            switch (SafeParcelReader.v(iZ)) {
                case 2:
                    zW = SafeParcelReader.w(parcel, iZ);
                    break;
                case 3:
                    zW2 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 4:
                    strP = SafeParcelReader.p(parcel, iZ);
                    break;
                case 5:
                    zW3 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 6:
                    fY = SafeParcelReader.y(parcel, iZ);
                    break;
                case 7:
                    iB = SafeParcelReader.B(parcel, iZ);
                    break;
                case 8:
                    zW4 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 9:
                    zW5 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 10:
                    zW6 = SafeParcelReader.w(parcel, iZ);
                    break;
                default:
                    SafeParcelReader.F(parcel, iZ);
                    break;
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new zzaq(zW, zW2, strP, zW3, fY, iB, zW4, zW5, zW6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzaq[] newArray(int i8) {
        return new zzaq[i8];
    }
}
