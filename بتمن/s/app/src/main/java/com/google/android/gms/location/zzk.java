package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zzk implements Parcelable.Creator<zzj> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzj createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        long jC = 50;
        long jC2 = Long.MAX_VALUE;
        boolean zW = true;
        float fY = 0.0f;
        int iB = Integer.MAX_VALUE;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            int iV = SafeParcelReader.v(iZ);
            if (iV == 1) {
                zW = SafeParcelReader.w(parcel, iZ);
            } else if (iV == 2) {
                jC = SafeParcelReader.C(parcel, iZ);
            } else if (iV == 3) {
                fY = SafeParcelReader.y(parcel, iZ);
            } else if (iV == 4) {
                jC2 = SafeParcelReader.C(parcel, iZ);
            } else if (iV != 5) {
                SafeParcelReader.F(parcel, iZ);
            } else {
                iB = SafeParcelReader.B(parcel, iZ);
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new zzj(zW, jC, fY, jC2, iB);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzj[] newArray(int i8) {
        return new zzj[i8];
    }
}
