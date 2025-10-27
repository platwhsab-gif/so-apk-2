package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class zah implements Parcelable.Creator<zag> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zag createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        ArrayList<String> arrayListR = null;
        String strP = null;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            int iV = SafeParcelReader.v(iZ);
            if (iV == 1) {
                arrayListR = SafeParcelReader.r(parcel, iZ);
            } else if (iV != 2) {
                SafeParcelReader.F(parcel, iZ);
            } else {
                strP = SafeParcelReader.p(parcel, iZ);
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new zag(arrayListR, strP);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zag[] newArray(int i8) {
        return new zag[i8];
    }
}
