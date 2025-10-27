package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zan implements Parcelable.Creator<MethodInvocation> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ MethodInvocation createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        String strP = null;
        String strP2 = null;
        long jC = 0;
        long jC2 = 0;
        int iB = 0;
        int iB2 = 0;
        int iB3 = 0;
        int iB4 = 0;
        int iB5 = -1;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            switch (SafeParcelReader.v(iZ)) {
                case 1:
                    iB = SafeParcelReader.B(parcel, iZ);
                    break;
                case 2:
                    iB2 = SafeParcelReader.B(parcel, iZ);
                    break;
                case 3:
                    iB3 = SafeParcelReader.B(parcel, iZ);
                    break;
                case 4:
                    jC = SafeParcelReader.C(parcel, iZ);
                    break;
                case 5:
                    jC2 = SafeParcelReader.C(parcel, iZ);
                    break;
                case 6:
                    strP = SafeParcelReader.p(parcel, iZ);
                    break;
                case 7:
                    strP2 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 8:
                    iB4 = SafeParcelReader.B(parcel, iZ);
                    break;
                case 9:
                    iB5 = SafeParcelReader.B(parcel, iZ);
                    break;
                default:
                    SafeParcelReader.F(parcel, iZ);
                    break;
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new MethodInvocation(iB, iB2, iB3, jC, jC2, strP, strP2, iB4, iB5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ MethodInvocation[] newArray(int i8) {
        return new MethodInvocation[i8];
    }
}
