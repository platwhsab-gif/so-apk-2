package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zzzu implements Parcelable.Creator<zzzt> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzzt createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        int iB = 0;
        int iB2 = 0;
        int iB3 = 0;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            int iV = SafeParcelReader.v(iZ);
            if (iV == 1) {
                iB = SafeParcelReader.B(parcel, iZ);
            } else if (iV == 2) {
                iB2 = SafeParcelReader.B(parcel, iZ);
            } else if (iV != 3) {
                SafeParcelReader.F(parcel, iZ);
            } else {
                iB3 = SafeParcelReader.B(parcel, iZ);
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new zzzt(iB, iB2, iB3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzzt[] newArray(int i8) {
        return new zzzt[i8];
    }
}
