package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zzjo implements Parcelable.Creator<zzjn> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzjn createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        String strP = null;
        zzjn[] zzjnVarArr = null;
        int iB = 0;
        int iB2 = 0;
        boolean zW = false;
        int iB3 = 0;
        int iB4 = 0;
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
                    iB = SafeParcelReader.B(parcel, iZ);
                    break;
                case 4:
                    iB2 = SafeParcelReader.B(parcel, iZ);
                    break;
                case 5:
                    zW = SafeParcelReader.w(parcel, iZ);
                    break;
                case 6:
                    iB3 = SafeParcelReader.B(parcel, iZ);
                    break;
                case 7:
                    iB4 = SafeParcelReader.B(parcel, iZ);
                    break;
                case 8:
                    zzjnVarArr = (zzjn[]) SafeParcelReader.s(parcel, iZ, zzjn.CREATOR);
                    break;
                case 9:
                    zW2 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 10:
                    zW3 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 11:
                    zW4 = SafeParcelReader.w(parcel, iZ);
                    break;
                default:
                    SafeParcelReader.F(parcel, iZ);
                    break;
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new zzjn(strP, iB, iB2, zW, iB3, iB4, zzjnVarArr, zW2, zW3, zW4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzjn[] newArray(int i8) {
        return new zzjn[i8];
    }
}
