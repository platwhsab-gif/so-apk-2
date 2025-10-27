package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.location.zzbh;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class zzq implements Parcelable.Creator<GeofencingRequest> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ GeofencingRequest createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        ArrayList arrayListT = null;
        int iB = 0;
        String strP = "";
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            int iV = SafeParcelReader.v(iZ);
            if (iV == 1) {
                arrayListT = SafeParcelReader.t(parcel, iZ, zzbh.CREATOR);
            } else if (iV == 2) {
                iB = SafeParcelReader.B(parcel, iZ);
            } else if (iV != 3) {
                SafeParcelReader.F(parcel, iZ);
            } else {
                strP = SafeParcelReader.p(parcel, iZ);
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new GeofencingRequest(arrayListT, iB, strP);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ GeofencingRequest[] newArray(int i8) {
        return new GeofencingRequest[i8];
    }
}
