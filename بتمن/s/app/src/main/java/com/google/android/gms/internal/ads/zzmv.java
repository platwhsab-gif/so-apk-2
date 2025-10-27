package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zzmv implements Parcelable.Creator<zzmu> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzmu createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        boolean zW = false;
        boolean zW2 = false;
        boolean zW3 = false;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            int iV = SafeParcelReader.v(iZ);
            if (iV == 2) {
                zW = SafeParcelReader.w(parcel, iZ);
            } else if (iV == 3) {
                zW2 = SafeParcelReader.w(parcel, iZ);
            } else if (iV != 4) {
                SafeParcelReader.F(parcel, iZ);
            } else {
                zW3 = SafeParcelReader.w(parcel, iZ);
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new zzmu(zW, zW2, zW3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzmu[] newArray(int i8) {
        return new zzmu[i8];
    }
}
