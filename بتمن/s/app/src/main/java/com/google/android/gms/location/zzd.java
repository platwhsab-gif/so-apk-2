package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zzd implements Parcelable.Creator<ActivityTransitionEvent> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ ActivityTransitionEvent createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        int iB = 0;
        long jC = 0;
        int iB2 = 0;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            int iV = SafeParcelReader.v(iZ);
            if (iV == 1) {
                iB = SafeParcelReader.B(parcel, iZ);
            } else if (iV == 2) {
                iB2 = SafeParcelReader.B(parcel, iZ);
            } else if (iV != 3) {
                SafeParcelReader.F(parcel, iZ);
            } else {
                jC = SafeParcelReader.C(parcel, iZ);
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new ActivityTransitionEvent(iB, iB2, jC);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ ActivityTransitionEvent[] newArray(int i8) {
        return new ActivityTransitionEvent[i8];
    }
}
