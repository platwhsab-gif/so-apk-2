package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class zzag implements Parcelable.Creator<LocationSettingsRequest> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ LocationSettingsRequest createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        boolean zW = false;
        ArrayList arrayListT = null;
        zzae zzaeVar = null;
        boolean zW2 = false;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            int iV = SafeParcelReader.v(iZ);
            if (iV == 1) {
                arrayListT = SafeParcelReader.t(parcel, iZ, LocationRequest.CREATOR);
            } else if (iV == 2) {
                zW = SafeParcelReader.w(parcel, iZ);
            } else if (iV == 3) {
                zW2 = SafeParcelReader.w(parcel, iZ);
            } else if (iV != 5) {
                SafeParcelReader.F(parcel, iZ);
            } else {
                zzaeVar = (zzae) SafeParcelReader.o(parcel, iZ, zzae.CREATOR);
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new LocationSettingsRequest(arrayListT, zW, zW2, zzaeVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ LocationSettingsRequest[] newArray(int i8) {
        return new LocationSettingsRequest[i8];
    }
}
