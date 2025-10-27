package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zaw implements Parcelable.Creator<zav> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zav createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        IBinder iBinderA = null;
        ConnectionResult connectionResult = null;
        int iB = 0;
        boolean zW = false;
        boolean zW2 = false;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            int iV = SafeParcelReader.v(iZ);
            if (iV == 1) {
                iB = SafeParcelReader.B(parcel, iZ);
            } else if (iV == 2) {
                iBinderA = SafeParcelReader.A(parcel, iZ);
            } else if (iV == 3) {
                connectionResult = (ConnectionResult) SafeParcelReader.o(parcel, iZ, ConnectionResult.CREATOR);
            } else if (iV == 4) {
                zW = SafeParcelReader.w(parcel, iZ);
            } else if (iV != 5) {
                SafeParcelReader.F(parcel, iZ);
            } else {
                zW2 = SafeParcelReader.w(parcel, iZ);
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new zav(iB, iBinderA, connectionResult, zW, zW2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zav[] newArray(int i8) {
        return new zav[i8];
    }
}
