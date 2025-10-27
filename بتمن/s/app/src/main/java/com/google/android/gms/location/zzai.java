package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zzai implements Parcelable.Creator<LocationSettingsStates> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ LocationSettingsStates createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        boolean zW = false;
        boolean zW2 = false;
        boolean zW3 = false;
        boolean zW4 = false;
        boolean zW5 = false;
        boolean zW6 = false;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            switch (SafeParcelReader.v(iZ)) {
                case 1:
                    zW = SafeParcelReader.w(parcel, iZ);
                    break;
                case 2:
                    zW2 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 3:
                    zW3 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 4:
                    zW4 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 5:
                    zW5 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 6:
                    zW6 = SafeParcelReader.w(parcel, iZ);
                    break;
                default:
                    SafeParcelReader.F(parcel, iZ);
                    break;
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new LocationSettingsStates(zW, zW2, zW3, zW4, zW5, zW6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ LocationSettingsStates[] newArray(int i8) {
        return new LocationSettingsStates[i8];
    }
}
