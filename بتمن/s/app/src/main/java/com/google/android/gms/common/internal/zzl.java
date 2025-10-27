package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zzl implements Parcelable.Creator<ConnectionTelemetryConfiguration> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ ConnectionTelemetryConfiguration createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        RootTelemetryConfiguration rootTelemetryConfiguration = null;
        int[] iArrJ = null;
        int[] iArrJ2 = null;
        boolean zW = false;
        boolean zW2 = false;
        int iB = 0;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            switch (SafeParcelReader.v(iZ)) {
                case 1:
                    rootTelemetryConfiguration = (RootTelemetryConfiguration) SafeParcelReader.o(parcel, iZ, RootTelemetryConfiguration.CREATOR);
                    break;
                case 2:
                    zW = SafeParcelReader.w(parcel, iZ);
                    break;
                case 3:
                    zW2 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 4:
                    iArrJ = SafeParcelReader.j(parcel, iZ);
                    break;
                case 5:
                    iB = SafeParcelReader.B(parcel, iZ);
                    break;
                case 6:
                    iArrJ2 = SafeParcelReader.j(parcel, iZ);
                    break;
                default:
                    SafeParcelReader.F(parcel, iZ);
                    break;
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new ConnectionTelemetryConfiguration(rootTelemetryConfiguration, zW, zW2, iArrJ, iB, iArrJ2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ ConnectionTelemetryConfiguration[] newArray(int i8) {
        return new ConnectionTelemetryConfiguration[i8];
    }
}
