package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class zzaez implements Parcelable.Creator<zzaey> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzaey createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        Bundle bundleF = null;
        zzang zzangVar = null;
        ApplicationInfo applicationInfo = null;
        String strP = null;
        ArrayList<String> arrayListR = null;
        PackageInfo packageInfo = null;
        String strP2 = null;
        String strP3 = null;
        boolean zW = false;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            switch (SafeParcelReader.v(iZ)) {
                case 1:
                    bundleF = SafeParcelReader.f(parcel, iZ);
                    break;
                case 2:
                    zzangVar = (zzang) SafeParcelReader.o(parcel, iZ, zzang.CREATOR);
                    break;
                case 3:
                    applicationInfo = (ApplicationInfo) SafeParcelReader.o(parcel, iZ, ApplicationInfo.CREATOR);
                    break;
                case 4:
                    strP = SafeParcelReader.p(parcel, iZ);
                    break;
                case 5:
                    arrayListR = SafeParcelReader.r(parcel, iZ);
                    break;
                case 6:
                    packageInfo = (PackageInfo) SafeParcelReader.o(parcel, iZ, PackageInfo.CREATOR);
                    break;
                case 7:
                    strP2 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 8:
                    zW = SafeParcelReader.w(parcel, iZ);
                    break;
                case 9:
                    strP3 = SafeParcelReader.p(parcel, iZ);
                    break;
                default:
                    SafeParcelReader.F(parcel, iZ);
                    break;
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new zzaey(bundleF, zzangVar, applicationInfo, strP, arrayListR, packageInfo, strP2, zW, strP3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzaey[] newArray(int i8) {
        return new zzaey[i8];
    }
}
