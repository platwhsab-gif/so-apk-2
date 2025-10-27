package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class zaab implements Parcelable.Creator<TelemetryData> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ TelemetryData createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        int iB = 0;
        ArrayList arrayListT = null;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            int iV = SafeParcelReader.v(iZ);
            if (iV == 1) {
                iB = SafeParcelReader.B(parcel, iZ);
            } else if (iV != 2) {
                SafeParcelReader.F(parcel, iZ);
            } else {
                arrayListT = SafeParcelReader.t(parcel, iZ, MethodInvocation.CREATOR);
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new TelemetryData(iB, arrayListT);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ TelemetryData[] newArray(int i8) {
        return new TelemetryData[i8];
    }
}
