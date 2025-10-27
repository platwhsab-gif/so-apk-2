package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zzahl implements Parcelable.Creator<zzahk> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzahk createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        zzjj zzjjVar = null;
        String strP = null;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            int iV = SafeParcelReader.v(iZ);
            if (iV == 2) {
                zzjjVar = (zzjj) SafeParcelReader.o(parcel, iZ, zzjj.CREATOR);
            } else if (iV != 3) {
                SafeParcelReader.F(parcel, iZ);
            } else {
                strP = SafeParcelReader.p(parcel, iZ);
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new zzahk(zzjjVar, strP);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzahk[] newArray(int i8) {
        return new zzahk[i8];
    }
}
