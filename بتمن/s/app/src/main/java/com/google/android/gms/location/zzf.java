package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class zzf implements Parcelable.Creator<ActivityTransitionRequest> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ ActivityTransitionRequest createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        ArrayList arrayListT = null;
        String strP = null;
        ArrayList arrayListT2 = null;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            int iV = SafeParcelReader.v(iZ);
            if (iV == 1) {
                arrayListT = SafeParcelReader.t(parcel, iZ, ActivityTransition.CREATOR);
            } else if (iV == 2) {
                strP = SafeParcelReader.p(parcel, iZ);
            } else if (iV != 3) {
                SafeParcelReader.F(parcel, iZ);
            } else {
                arrayListT2 = SafeParcelReader.t(parcel, iZ, ClientIdentity.CREATOR);
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new ActivityTransitionRequest(arrayListT, strP, arrayListT2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ ActivityTransitionRequest[] newArray(int i8) {
        return new ActivityTransitionRequest[i8];
    }
}
