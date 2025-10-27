package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zzae implements Parcelable.Creator<zzad> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzad createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        Status status = null;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            if (SafeParcelReader.v(iZ) != 1) {
                SafeParcelReader.F(parcel, iZ);
            } else {
                status = (Status) SafeParcelReader.o(parcel, iZ, Status.CREATOR);
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new zzad(status);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzad[] newArray(int i8) {
        return new zzad[i8];
    }
}
