package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class zzair implements Parcelable.Creator<zzaiq> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzaiq createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        String strP = null;
        String strP2 = null;
        ArrayList<String> arrayListR = null;
        ArrayList<String> arrayListR2 = null;
        boolean zW = false;
        boolean zW2 = false;
        boolean zW3 = false;
        boolean zW4 = false;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            switch (SafeParcelReader.v(iZ)) {
                case 2:
                    strP = SafeParcelReader.p(parcel, iZ);
                    break;
                case 3:
                    strP2 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 4:
                    zW = SafeParcelReader.w(parcel, iZ);
                    break;
                case 5:
                    zW2 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 6:
                    arrayListR = SafeParcelReader.r(parcel, iZ);
                    break;
                case 7:
                    zW3 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 8:
                    zW4 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 9:
                    arrayListR2 = SafeParcelReader.r(parcel, iZ);
                    break;
                default:
                    SafeParcelReader.F(parcel, iZ);
                    break;
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new zzaiq(strP, strP2, zW, zW2, arrayListR, zW3, zW4, arrayListR2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzaiq[] newArray(int i8) {
        return new zzaiq[i8];
    }
}
