package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zzanh implements Parcelable.Creator<zzang> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzang createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        String strP = null;
        int iB = 0;
        int iB2 = 0;
        boolean zW = false;
        boolean zW2 = false;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            int iV = SafeParcelReader.v(iZ);
            if (iV == 2) {
                strP = SafeParcelReader.p(parcel, iZ);
            } else if (iV == 3) {
                iB = SafeParcelReader.B(parcel, iZ);
            } else if (iV == 4) {
                iB2 = SafeParcelReader.B(parcel, iZ);
            } else if (iV == 5) {
                zW = SafeParcelReader.w(parcel, iZ);
            } else if (iV != 6) {
                SafeParcelReader.F(parcel, iZ);
            } else {
                zW2 = SafeParcelReader.w(parcel, iZ);
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new zzang(strP, iB, iB2, zW, zW2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzang[] newArray(int i8) {
        return new zzang[i8];
    }
}
