package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zzt implements Parcelable.Creator<zzs> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzs createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        boolean zW = false;
        String strP = null;
        IBinder iBinderA = null;
        boolean zW2 = false;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            int iV = SafeParcelReader.v(iZ);
            if (iV == 1) {
                strP = SafeParcelReader.p(parcel, iZ);
            } else if (iV == 2) {
                iBinderA = SafeParcelReader.A(parcel, iZ);
            } else if (iV == 3) {
                zW = SafeParcelReader.w(parcel, iZ);
            } else if (iV != 4) {
                SafeParcelReader.F(parcel, iZ);
            } else {
                zW2 = SafeParcelReader.w(parcel, iZ);
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new zzs(strP, iBinderA, zW, zW2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzs[] newArray(int i8) {
        return new zzs[i8];
    }
}
