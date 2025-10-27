package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class zap implements Parcelable.Creator<zal> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zal createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        String strP = null;
        ArrayList arrayListT = null;
        int iB = 0;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            int iV = SafeParcelReader.v(iZ);
            if (iV == 1) {
                iB = SafeParcelReader.B(parcel, iZ);
            } else if (iV == 2) {
                strP = SafeParcelReader.p(parcel, iZ);
            } else if (iV != 3) {
                SafeParcelReader.F(parcel, iZ);
            } else {
                arrayListT = SafeParcelReader.t(parcel, iZ, zam.CREATOR);
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new zal(iB, strP, arrayListT);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zal[] newArray(int i8) {
        return new zal[i8];
    }
}
