package com.google.android.gms.internal.ads;

import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class zzjl implements Parcelable.Creator<zzjj> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzjj createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        Bundle bundleF = null;
        ArrayList<String> arrayListR = null;
        String strP = null;
        zzmq zzmqVar = null;
        Location location = null;
        String strP2 = null;
        Bundle bundleF2 = null;
        Bundle bundleF3 = null;
        ArrayList<String> arrayListR2 = null;
        String strP3 = null;
        String strP4 = null;
        long jC = 0;
        int iB = 0;
        int iB2 = 0;
        boolean zW = false;
        int iB3 = 0;
        boolean zW2 = false;
        boolean zW3 = false;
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
                    bundleF = SafeParcelReader.f(parcel, iZ);
                    break;
                case 4:
                    iB2 = SafeParcelReader.B(parcel, iZ);
                    break;
                case 5:
                    arrayListR = SafeParcelReader.r(parcel, iZ);
                    break;
                case 6:
                    zW = SafeParcelReader.w(parcel, iZ);
                    break;
                case 7:
                    iB3 = SafeParcelReader.B(parcel, iZ);
                    break;
                case 8:
                    zW2 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 9:
                    strP = SafeParcelReader.p(parcel, iZ);
                    break;
                case 10:
                    zzmqVar = (zzmq) SafeParcelReader.o(parcel, iZ, zzmq.CREATOR);
                    break;
                case 11:
                    location = (Location) SafeParcelReader.o(parcel, iZ, Location.CREATOR);
                    break;
                case 12:
                    strP2 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 13:
                    bundleF2 = SafeParcelReader.f(parcel, iZ);
                    break;
                case 14:
                    bundleF3 = SafeParcelReader.f(parcel, iZ);
                    break;
                case 15:
                    arrayListR2 = SafeParcelReader.r(parcel, iZ);
                    break;
                case 16:
                    strP3 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 17:
                    strP4 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 18:
                    zW3 = SafeParcelReader.w(parcel, iZ);
                    break;
                default:
                    SafeParcelReader.F(parcel, iZ);
                    break;
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new zzjj(iB, jC, bundleF, iB2, arrayListR, zW, iB3, zW2, strP, zzmqVar, location, strP2, bundleF2, bundleF3, arrayListR2, strP3, strP4, zW3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzjj[] newArray(int i8) {
        return new zzjj[i8];
    }
}
