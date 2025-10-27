package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zzak implements Parcelable.Creator<zzaj> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzaj createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        long jC = -1;
        long jC2 = -1;
        int iB = 1;
        int iB2 = 1;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            int iV = SafeParcelReader.v(iZ);
            if (iV == 1) {
                iB = SafeParcelReader.B(parcel, iZ);
            } else if (iV == 2) {
                iB2 = SafeParcelReader.B(parcel, iZ);
            } else if (iV == 3) {
                jC = SafeParcelReader.C(parcel, iZ);
            } else if (iV != 4) {
                SafeParcelReader.F(parcel, iZ);
            } else {
                jC2 = SafeParcelReader.C(parcel, iZ);
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new zzaj(iB, iB2, jC, jC2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzaj[] newArray(int i8) {
        return new zzaj[i8];
    }
}
