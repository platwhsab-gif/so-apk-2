package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zaa implements Parcelable.Creator<GoogleSignInOptionsExtensionParcelable> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ GoogleSignInOptionsExtensionParcelable createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        int iB = 0;
        Bundle bundleF = null;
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
                bundleF = SafeParcelReader.f(parcel, iZ);
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new GoogleSignInOptionsExtensionParcelable(iB, iB2, bundleF);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ GoogleSignInOptionsExtensionParcelable[] newArray(int i8) {
        return new GoogleSignInOptionsExtensionParcelable[i8];
    }
}
