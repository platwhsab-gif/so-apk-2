package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zzbi implements Parcelable.Creator<zzbh> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbh createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        double dX = 0.0d;
        double dX2 = 0.0d;
        String strP = null;
        long jC = 0;
        int iB = 0;
        short sD = 0;
        float fY = 0.0f;
        int iB2 = 0;
        int iB3 = -1;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            switch (SafeParcelReader.v(iZ)) {
                case 1:
                    strP = SafeParcelReader.p(parcel, iZ);
                    break;
                case 2:
                    jC = SafeParcelReader.C(parcel, iZ);
                    break;
                case 3:
                    sD = SafeParcelReader.D(parcel, iZ);
                    break;
                case 4:
                    dX = SafeParcelReader.x(parcel, iZ);
                    break;
                case 5:
                    dX2 = SafeParcelReader.x(parcel, iZ);
                    break;
                case 6:
                    fY = SafeParcelReader.y(parcel, iZ);
                    break;
                case 7:
                    iB = SafeParcelReader.B(parcel, iZ);
                    break;
                case 8:
                    iB2 = SafeParcelReader.B(parcel, iZ);
                    break;
                case 9:
                    iB3 = SafeParcelReader.B(parcel, iZ);
                    break;
                default:
                    SafeParcelReader.F(parcel, iZ);
                    break;
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new zzbh(strP, iB, sD, dX, dX2, fY, jC, iB2, iB3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbh[] newArray(int i8) {
        return new zzbh[i8];
    }
}
