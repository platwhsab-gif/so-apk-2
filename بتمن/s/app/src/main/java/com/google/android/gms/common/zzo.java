package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zzo implements Parcelable.Creator<zzn> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzn createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        String strP = null;
        IBinder iBinderA = null;
        boolean zW = false;
        boolean zW2 = false;
        boolean zW3 = false;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            int iV = SafeParcelReader.v(iZ);
            if (iV == 1) {
                strP = SafeParcelReader.p(parcel, iZ);
            } else if (iV == 2) {
                zW = SafeParcelReader.w(parcel, iZ);
            } else if (iV == 3) {
                zW2 = SafeParcelReader.w(parcel, iZ);
            } else if (iV == 4) {
                iBinderA = SafeParcelReader.A(parcel, iZ);
            } else if (iV != 5) {
                SafeParcelReader.F(parcel, iZ);
            } else {
                zW3 = SafeParcelReader.w(parcel, iZ);
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new zzn(strP, zW, zW2, iBinderA, zW3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzn[] newArray(int i8) {
        return new zzn[i8];
    }
}
