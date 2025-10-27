package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zzaf implements Parcelable.Creator<zzae> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzae createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        String strP = "";
        String strP2 = "";
        String strP3 = strP2;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            int iV = SafeParcelReader.v(iZ);
            if (iV == 1) {
                strP2 = SafeParcelReader.p(parcel, iZ);
            } else if (iV == 2) {
                strP3 = SafeParcelReader.p(parcel, iZ);
            } else if (iV != 5) {
                SafeParcelReader.F(parcel, iZ);
            } else {
                strP = SafeParcelReader.p(parcel, iZ);
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new zzae(strP, strP2, strP3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzae[] newArray(int i8) {
        return new zzae[i8];
    }
}
