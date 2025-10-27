package com.google.android.gms.internal.location;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zzp implements Parcelable.Creator<zzo> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzo createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        zzm zzmVar = null;
        IBinder iBinderA = null;
        IBinder iBinderA2 = null;
        int iB = 1;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            int iV = SafeParcelReader.v(iZ);
            if (iV == 1) {
                iB = SafeParcelReader.B(parcel, iZ);
            } else if (iV == 2) {
                zzmVar = (zzm) SafeParcelReader.o(parcel, iZ, zzm.CREATOR);
            } else if (iV == 3) {
                iBinderA = SafeParcelReader.A(parcel, iZ);
            } else if (iV != 4) {
                SafeParcelReader.F(parcel, iZ);
            } else {
                iBinderA2 = SafeParcelReader.A(parcel, iZ);
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new zzo(iB, zzmVar, iBinderA, iBinderA2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzo[] newArray(int i8) {
        return new zzo[i8];
    }
}
