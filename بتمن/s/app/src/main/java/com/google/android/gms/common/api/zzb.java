package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zzb implements Parcelable.Creator<Status> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Status createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        String strP = null;
        PendingIntent pendingIntent = null;
        ConnectionResult connectionResult = null;
        int iB = 0;
        int iB2 = 0;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            int iV = SafeParcelReader.v(iZ);
            if (iV == 1) {
                iB2 = SafeParcelReader.B(parcel, iZ);
            } else if (iV == 2) {
                strP = SafeParcelReader.p(parcel, iZ);
            } else if (iV == 3) {
                pendingIntent = (PendingIntent) SafeParcelReader.o(parcel, iZ, PendingIntent.CREATOR);
            } else if (iV == 4) {
                connectionResult = (ConnectionResult) SafeParcelReader.o(parcel, iZ, ConnectionResult.CREATOR);
            } else if (iV != 1000) {
                SafeParcelReader.F(parcel, iZ);
            } else {
                iB = SafeParcelReader.B(parcel, iZ);
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new Status(iB, iB2, strP, pendingIntent, connectionResult);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Status[] newArray(int i8) {
        return new Status[i8];
    }
}
