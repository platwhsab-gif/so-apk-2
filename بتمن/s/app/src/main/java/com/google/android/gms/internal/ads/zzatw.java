package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zzatw implements Parcelable.Creator<zzatv> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzatv createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        int iB = 0;
        byte[] bArrG = null;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            int iV = SafeParcelReader.v(iZ);
            if (iV == 1) {
                iB = SafeParcelReader.B(parcel, iZ);
            } else if (iV != 2) {
                SafeParcelReader.F(parcel, iZ);
            } else {
                bArrG = SafeParcelReader.g(parcel, iZ);
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new zzatv(iB, bArrG);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzatv[] newArray(int i8) {
        return new zzatv[i8];
    }
}
