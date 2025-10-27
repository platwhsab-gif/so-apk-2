package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zzpm implements Parcelable.Creator<zzpl> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzpl createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        zzmu zzmuVar = null;
        int iB = 0;
        boolean zW = false;
        int iB2 = 0;
        boolean zW2 = false;
        int iB3 = 0;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            switch (SafeParcelReader.v(iZ)) {
                case 1:
                    iB = SafeParcelReader.B(parcel, iZ);
                    break;
                case 2:
                    zW = SafeParcelReader.w(parcel, iZ);
                    break;
                case 3:
                    iB2 = SafeParcelReader.B(parcel, iZ);
                    break;
                case 4:
                    zW2 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 5:
                    iB3 = SafeParcelReader.B(parcel, iZ);
                    break;
                case 6:
                    zzmuVar = (zzmu) SafeParcelReader.o(parcel, iZ, zzmu.CREATOR);
                    break;
                default:
                    SafeParcelReader.F(parcel, iZ);
                    break;
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new zzpl(iB, zW, iB2, zW2, iB3, zzmuVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzpl[] newArray(int i8) {
        return new zzpl[i8];
    }
}
