package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class zzg implements Parcelable.Creator<ActivityTransitionResult> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ ActivityTransitionResult createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        ArrayList arrayListT = null;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            if (SafeParcelReader.v(iZ) != 1) {
                SafeParcelReader.F(parcel, iZ);
            } else {
                arrayListT = SafeParcelReader.t(parcel, iZ, ActivityTransitionEvent.CREATOR);
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new ActivityTransitionResult(arrayListT);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ ActivityTransitionResult[] newArray(int i8) {
        return new ActivityTransitionResult[i8];
    }
}
