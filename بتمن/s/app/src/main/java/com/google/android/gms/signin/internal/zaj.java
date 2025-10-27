package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.zat;

/* loaded from: classes.dex */
public final class zaj implements Parcelable.Creator<zai> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zai createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        int iB = 0;
        zat zatVar = null;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            int iV = SafeParcelReader.v(iZ);
            if (iV == 1) {
                iB = SafeParcelReader.B(parcel, iZ);
            } else if (iV != 2) {
                SafeParcelReader.F(parcel, iZ);
            } else {
                zatVar = (zat) SafeParcelReader.o(parcel, iZ, zat.CREATOR);
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new zai(iB, zatVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zai[] newArray(int i8) {
        return new zai[i8];
    }
}
