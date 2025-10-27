package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zzah implements Parcelable.Creator<LocationSettingsResult> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ LocationSettingsResult createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        Status status = null;
        LocationSettingsStates locationSettingsStates = null;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            int iV = SafeParcelReader.v(iZ);
            if (iV == 1) {
                status = (Status) SafeParcelReader.o(parcel, iZ, Status.CREATOR);
            } else if (iV != 2) {
                SafeParcelReader.F(parcel, iZ);
            } else {
                locationSettingsStates = (LocationSettingsStates) SafeParcelReader.o(parcel, iZ, LocationSettingsStates.CREATOR);
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new LocationSettingsResult(status, locationSettingsStates);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ LocationSettingsResult[] newArray(int i8) {
        return new LocationSettingsResult[i8];
    }
}
