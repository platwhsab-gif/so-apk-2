package com.google.android.gms.location;

import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.List;

/* loaded from: classes.dex */
public final class zzac implements Parcelable.Creator<LocationResult> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ LocationResult createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        List<Location> listT = LocationResult.f10235h;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            if (SafeParcelReader.v(iZ) != 1) {
                SafeParcelReader.F(parcel, iZ);
            } else {
                listT = SafeParcelReader.t(parcel, iZ, Location.CREATOR);
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new LocationResult(listT);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ LocationResult[] newArray(int i8) {
        return new LocationResult[i8];
    }
}
