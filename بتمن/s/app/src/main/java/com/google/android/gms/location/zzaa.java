package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zzaa implements Parcelable.Creator<LocationAvailability> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ LocationAvailability createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        long jC = 0;
        zzaj[] zzajVarArr = null;
        int iB = 1000;
        int iB2 = 1;
        int iB3 = 1;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            int iV = SafeParcelReader.v(iZ);
            if (iV == 1) {
                iB2 = SafeParcelReader.B(parcel, iZ);
            } else if (iV == 2) {
                iB3 = SafeParcelReader.B(parcel, iZ);
            } else if (iV == 3) {
                jC = SafeParcelReader.C(parcel, iZ);
            } else if (iV == 4) {
                iB = SafeParcelReader.B(parcel, iZ);
            } else if (iV != 5) {
                SafeParcelReader.F(parcel, iZ);
            } else {
                zzajVarArr = (zzaj[]) SafeParcelReader.s(parcel, iZ, zzaj.CREATOR);
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new LocationAvailability(iB, iB2, iB3, jC, zzajVarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ LocationAvailability[] newArray(int i8) {
        return new LocationAvailability[i8];
    }
}
