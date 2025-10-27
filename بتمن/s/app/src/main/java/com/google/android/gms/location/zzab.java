package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zzab implements Parcelable.Creator<LocationRequest> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ LocationRequest createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        long jC = 3600000;
        long jC2 = 600000;
        long jC3 = Long.MAX_VALUE;
        long jC4 = 0;
        int iB = 102;
        boolean zW = false;
        int iB2 = Integer.MAX_VALUE;
        float fY = 0.0f;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            switch (SafeParcelReader.v(iZ)) {
                case 1:
                    iB = SafeParcelReader.B(parcel, iZ);
                    break;
                case 2:
                    jC = SafeParcelReader.C(parcel, iZ);
                    break;
                case 3:
                    jC2 = SafeParcelReader.C(parcel, iZ);
                    break;
                case 4:
                    zW = SafeParcelReader.w(parcel, iZ);
                    break;
                case 5:
                    jC3 = SafeParcelReader.C(parcel, iZ);
                    break;
                case 6:
                    iB2 = SafeParcelReader.B(parcel, iZ);
                    break;
                case 7:
                    fY = SafeParcelReader.y(parcel, iZ);
                    break;
                case 8:
                    jC4 = SafeParcelReader.C(parcel, iZ);
                    break;
                default:
                    SafeParcelReader.F(parcel, iZ);
                    break;
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new LocationRequest(iB, jC, jC2, zW, jC3, iB2, fY, jC4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ LocationRequest[] newArray(int i8) {
        return new LocationRequest[i8];
    }
}
