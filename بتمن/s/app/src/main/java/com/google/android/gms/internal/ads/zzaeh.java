package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class zzaeh implements Parcelable.Creator<zzaef> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzaef createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        long jC = 0;
        long jC2 = 0;
        Bundle bundleF = null;
        zzjj zzjjVar = null;
        zzjn zzjnVar = null;
        String strP = null;
        ApplicationInfo applicationInfo = null;
        PackageInfo packageInfo = null;
        String strP2 = null;
        String strP3 = null;
        String strP4 = null;
        zzang zzangVar = null;
        Bundle bundleF2 = null;
        ArrayList<String> arrayListR = null;
        Bundle bundleF3 = null;
        String strP5 = null;
        String strP6 = null;
        ArrayList<String> arrayListR2 = null;
        String strP7 = null;
        zzpl zzplVar = null;
        ArrayList<String> arrayListR3 = null;
        String strP8 = null;
        String strP9 = null;
        String strP10 = null;
        Bundle bundleF4 = null;
        String strP11 = null;
        zzlu zzluVar = null;
        Bundle bundleF5 = null;
        String strP12 = null;
        String strP13 = null;
        String strP14 = null;
        ArrayList<Integer> arrayListK = null;
        String strP15 = null;
        ArrayList<String> arrayListR4 = null;
        ArrayList<String> arrayListR5 = null;
        int iB = 0;
        int iB2 = 0;
        boolean zW = false;
        int iB3 = 0;
        int iB4 = 0;
        float fY = 0.0f;
        float fY2 = 0.0f;
        boolean zW2 = false;
        int iB5 = 0;
        int iB6 = 0;
        boolean zW3 = false;
        boolean zW4 = false;
        boolean zW5 = false;
        int iB7 = 0;
        boolean zW6 = false;
        boolean zW7 = false;
        int iB8 = 0;
        boolean zW8 = false;
        boolean zW9 = false;
        boolean zW10 = false;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            switch (SafeParcelReader.v(iZ)) {
                case 1:
                    iB = SafeParcelReader.B(parcel, iZ);
                    break;
                case 2:
                    bundleF = SafeParcelReader.f(parcel, iZ);
                    break;
                case 3:
                    zzjjVar = (zzjj) SafeParcelReader.o(parcel, iZ, zzjj.CREATOR);
                    break;
                case 4:
                    zzjnVar = (zzjn) SafeParcelReader.o(parcel, iZ, zzjn.CREATOR);
                    break;
                case 5:
                    strP = SafeParcelReader.p(parcel, iZ);
                    break;
                case 6:
                    applicationInfo = (ApplicationInfo) SafeParcelReader.o(parcel, iZ, ApplicationInfo.CREATOR);
                    break;
                case 7:
                    packageInfo = (PackageInfo) SafeParcelReader.o(parcel, iZ, PackageInfo.CREATOR);
                    break;
                case 8:
                    strP2 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 9:
                    strP3 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 10:
                    strP4 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 11:
                    zzangVar = (zzang) SafeParcelReader.o(parcel, iZ, zzang.CREATOR);
                    break;
                case 12:
                    bundleF2 = SafeParcelReader.f(parcel, iZ);
                    break;
                case 13:
                    iB2 = SafeParcelReader.B(parcel, iZ);
                    break;
                case 14:
                    arrayListR = SafeParcelReader.r(parcel, iZ);
                    break;
                case 15:
                    bundleF3 = SafeParcelReader.f(parcel, iZ);
                    break;
                case 16:
                    zW = SafeParcelReader.w(parcel, iZ);
                    break;
                case 17:
                case 22:
                case 23:
                case 24:
                case 32:
                default:
                    SafeParcelReader.F(parcel, iZ);
                    break;
                case 18:
                    iB3 = SafeParcelReader.B(parcel, iZ);
                    break;
                case 19:
                    iB4 = SafeParcelReader.B(parcel, iZ);
                    break;
                case 20:
                    fY = SafeParcelReader.y(parcel, iZ);
                    break;
                case 21:
                    strP5 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 25:
                    jC = SafeParcelReader.C(parcel, iZ);
                    break;
                case 26:
                    strP6 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 27:
                    arrayListR2 = SafeParcelReader.r(parcel, iZ);
                    break;
                case 28:
                    strP7 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 29:
                    zzplVar = (zzpl) SafeParcelReader.o(parcel, iZ, zzpl.CREATOR);
                    break;
                case 30:
                    arrayListR3 = SafeParcelReader.r(parcel, iZ);
                    break;
                case 31:
                    jC2 = SafeParcelReader.C(parcel, iZ);
                    break;
                case 33:
                    strP8 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 34:
                    fY2 = SafeParcelReader.y(parcel, iZ);
                    break;
                case 35:
                    iB5 = SafeParcelReader.B(parcel, iZ);
                    break;
                case 36:
                    iB6 = SafeParcelReader.B(parcel, iZ);
                    break;
                case 37:
                    zW3 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 38:
                    zW4 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 39:
                    strP9 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 40:
                    zW2 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 41:
                    strP10 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 42:
                    zW5 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 43:
                    iB7 = SafeParcelReader.B(parcel, iZ);
                    break;
                case 44:
                    bundleF4 = SafeParcelReader.f(parcel, iZ);
                    break;
                case 45:
                    strP11 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 46:
                    zzluVar = (zzlu) SafeParcelReader.o(parcel, iZ, zzlu.CREATOR);
                    break;
                case 47:
                    zW6 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 48:
                    bundleF5 = SafeParcelReader.f(parcel, iZ);
                    break;
                case 49:
                    strP12 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 50:
                    strP13 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 51:
                    strP14 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 52:
                    zW7 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 53:
                    arrayListK = SafeParcelReader.k(parcel, iZ);
                    break;
                case 54:
                    strP15 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 55:
                    arrayListR4 = SafeParcelReader.r(parcel, iZ);
                    break;
                case 56:
                    iB8 = SafeParcelReader.B(parcel, iZ);
                    break;
                case 57:
                    zW8 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 58:
                    zW9 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 59:
                    zW10 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 60:
                    arrayListR5 = SafeParcelReader.r(parcel, iZ);
                    break;
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new zzaef(iB, bundleF, zzjjVar, zzjnVar, strP, applicationInfo, packageInfo, strP2, strP3, strP4, zzangVar, bundleF2, iB2, arrayListR, bundleF3, zW, iB3, iB4, fY, strP5, jC, strP6, arrayListR2, strP7, zzplVar, arrayListR3, jC2, strP8, fY2, zW2, iB5, iB6, zW3, zW4, strP9, strP10, zW5, iB7, bundleF4, strP11, zzluVar, zW6, bundleF5, strP12, strP13, strP14, zW7, arrayListK, strP15, arrayListR4, iB8, zW8, zW9, zW10, arrayListR5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzaef[] newArray(int i8) {
        return new zzaef[i8];
    }
}
