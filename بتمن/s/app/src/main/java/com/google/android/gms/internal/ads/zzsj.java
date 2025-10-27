package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zzsj implements Parcelable.Creator<zzsi> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzsi createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        String strP = null;
        byte[] bArrG = null;
        String[] strArrQ = null;
        String[] strArrQ2 = null;
        long jC = 0;
        boolean zW = false;
        int iB = 0;
        boolean zW2 = false;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            switch (SafeParcelReader.v(iZ)) {
                case 1:
                    zW = SafeParcelReader.w(parcel, iZ);
                    break;
                case 2:
                    strP = SafeParcelReader.p(parcel, iZ);
                    break;
                case 3:
                    iB = SafeParcelReader.B(parcel, iZ);
                    break;
                case 4:
                    bArrG = SafeParcelReader.g(parcel, iZ);
                    break;
                case 5:
                    strArrQ = SafeParcelReader.q(parcel, iZ);
                    break;
                case 6:
                    strArrQ2 = SafeParcelReader.q(parcel, iZ);
                    break;
                case 7:
                    zW2 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 8:
                    jC = SafeParcelReader.C(parcel, iZ);
                    break;
                default:
                    SafeParcelReader.F(parcel, iZ);
                    break;
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new zzsi(zW, strP, iB, bArrG, strArrQ, strArrQ2, zW2, jC);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzsi[] newArray(int i8) {
        return new zzsi[i8];
    }
}
