package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class zzaek implements Parcelable.Creator<zzaej> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzaej createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        long jC = 0;
        long jC2 = 0;
        long jC3 = 0;
        long jC4 = 0;
        String strP = null;
        String strP2 = null;
        ArrayList<String> arrayListR = null;
        ArrayList<String> arrayListR2 = null;
        ArrayList<String> arrayListR3 = null;
        String strP3 = null;
        String strP4 = null;
        String strP5 = null;
        String strP6 = null;
        zzaev zzaevVar = null;
        String strP7 = null;
        String strP8 = null;
        zzaig zzaigVar = null;
        ArrayList<String> arrayListR4 = null;
        ArrayList<String> arrayListR5 = null;
        zzael zzaelVar = null;
        String strP9 = null;
        ArrayList<String> arrayListR6 = null;
        String strP10 = null;
        zzaiq zzaiqVar = null;
        String strP11 = null;
        Bundle bundleF = null;
        ArrayList<String> arrayListR7 = null;
        String strP12 = null;
        int iB = 0;
        int iB2 = 0;
        boolean zW = false;
        int iB3 = 0;
        boolean zW2 = false;
        boolean zW3 = false;
        boolean zW4 = false;
        boolean zW5 = false;
        boolean zW6 = false;
        boolean zW7 = false;
        boolean zW8 = false;
        boolean zW9 = false;
        boolean zW10 = false;
        boolean zW11 = false;
        boolean zW12 = false;
        boolean zW13 = false;
        boolean zW14 = false;
        boolean zW15 = false;
        int iB4 = 0;
        boolean zW16 = false;
        boolean zW17 = false;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            switch (SafeParcelReader.v(iZ)) {
                case 1:
                    iB = SafeParcelReader.B(parcel, iZ);
                    break;
                case 2:
                    strP = SafeParcelReader.p(parcel, iZ);
                    break;
                case 3:
                    strP2 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 4:
                    arrayListR = SafeParcelReader.r(parcel, iZ);
                    break;
                case 5:
                    iB2 = SafeParcelReader.B(parcel, iZ);
                    break;
                case 6:
                    arrayListR2 = SafeParcelReader.r(parcel, iZ);
                    break;
                case 7:
                    jC = SafeParcelReader.C(parcel, iZ);
                    break;
                case 8:
                    zW = SafeParcelReader.w(parcel, iZ);
                    break;
                case 9:
                    jC2 = SafeParcelReader.C(parcel, iZ);
                    break;
                case 10:
                    arrayListR3 = SafeParcelReader.r(parcel, iZ);
                    break;
                case 11:
                    jC3 = SafeParcelReader.C(parcel, iZ);
                    break;
                case 12:
                    iB3 = SafeParcelReader.B(parcel, iZ);
                    break;
                case 13:
                    strP3 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 14:
                    jC4 = SafeParcelReader.C(parcel, iZ);
                    break;
                case 15:
                    strP4 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 16:
                case 17:
                case 20:
                case 27:
                case 41:
                default:
                    SafeParcelReader.F(parcel, iZ);
                    break;
                case 18:
                    zW2 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 19:
                    strP5 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 21:
                    strP6 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 22:
                    zW3 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 23:
                    zW4 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 24:
                    zW5 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 25:
                    zW6 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 26:
                    zW7 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 28:
                    zzaevVar = (zzaev) SafeParcelReader.o(parcel, iZ, zzaev.CREATOR);
                    break;
                case 29:
                    strP7 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 30:
                    strP8 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 31:
                    zW8 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 32:
                    zW9 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 33:
                    zzaigVar = (zzaig) SafeParcelReader.o(parcel, iZ, zzaig.CREATOR);
                    break;
                case 34:
                    arrayListR4 = SafeParcelReader.r(parcel, iZ);
                    break;
                case 35:
                    arrayListR5 = SafeParcelReader.r(parcel, iZ);
                    break;
                case 36:
                    zW10 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 37:
                    zzaelVar = (zzael) SafeParcelReader.o(parcel, iZ, zzael.CREATOR);
                    break;
                case 38:
                    zW11 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 39:
                    strP9 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 40:
                    arrayListR6 = SafeParcelReader.r(parcel, iZ);
                    break;
                case 42:
                    zW12 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 43:
                    strP10 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 44:
                    zzaiqVar = (zzaiq) SafeParcelReader.o(parcel, iZ, zzaiq.CREATOR);
                    break;
                case 45:
                    strP11 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 46:
                    zW13 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 47:
                    zW14 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 48:
                    bundleF = SafeParcelReader.f(parcel, iZ);
                    break;
                case 49:
                    zW15 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 50:
                    iB4 = SafeParcelReader.B(parcel, iZ);
                    break;
                case 51:
                    zW16 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 52:
                    arrayListR7 = SafeParcelReader.r(parcel, iZ);
                    break;
                case 53:
                    zW17 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 54:
                    strP12 = SafeParcelReader.p(parcel, iZ);
                    break;
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new zzaej(iB, strP, strP2, arrayListR, iB2, arrayListR2, jC, zW, jC2, arrayListR3, jC3, iB3, strP3, jC4, strP4, zW2, strP5, strP6, zW3, zW4, zW5, zW6, zW7, zzaevVar, strP7, strP8, zW8, zW9, zzaigVar, arrayListR4, arrayListR5, zW10, zzaelVar, zW11, strP9, arrayListR6, zW12, strP10, zzaiqVar, strP11, zW13, zW14, bundleF, zW15, iB4, zW16, arrayListR7, zW17, strP12);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzaej[] newArray(int i8) {
        return new zzaej[i8];
    }
}
