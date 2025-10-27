package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.server.response.FastJsonResponse;

/* loaded from: classes.dex */
public final class zak implements Parcelable.Creator<zam> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zam createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        String strP = null;
        FastJsonResponse.Field field = null;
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
                field = (FastJsonResponse.Field) SafeParcelReader.o(parcel, iZ, FastJsonResponse.Field.CREATOR);
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new zam(iB, strP, field);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zam[] newArray(int i8) {
        return new zam[i8];
    }
}
