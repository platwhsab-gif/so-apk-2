package com.google.android.gms.location;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class zzb implements Parcelable.Creator<ActivityRecognitionResult> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ ActivityRecognitionResult createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        long jC = 0;
        long jC2 = 0;
        ArrayList arrayListT = null;
        Bundle bundleF = null;
        int iB = 0;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            int iV = SafeParcelReader.v(iZ);
            if (iV == 1) {
                arrayListT = SafeParcelReader.t(parcel, iZ, DetectedActivity.CREATOR);
            } else if (iV == 2) {
                jC = SafeParcelReader.C(parcel, iZ);
            } else if (iV == 3) {
                jC2 = SafeParcelReader.C(parcel, iZ);
            } else if (iV == 4) {
                iB = SafeParcelReader.B(parcel, iZ);
            } else if (iV != 5) {
                SafeParcelReader.F(parcel, iZ);
            } else {
                bundleF = SafeParcelReader.f(parcel, iZ);
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new ActivityRecognitionResult(arrayListT, jC, jC2, iB, bundleF);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ ActivityRecognitionResult[] newArray(int i8) {
        return new ActivityRecognitionResult[i8];
    }
}
