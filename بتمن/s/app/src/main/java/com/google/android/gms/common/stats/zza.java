package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class zza implements Parcelable.Creator<WakeLockEvent> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ WakeLockEvent createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        long jC = 0;
        long jC2 = 0;
        long jC3 = 0;
        String strP = null;
        ArrayList<String> arrayListR = null;
        String strP2 = null;
        String strP3 = null;
        String strP4 = null;
        String strP5 = null;
        int iB = 0;
        int iB2 = 0;
        int iB3 = 0;
        int iB4 = 0;
        float fY = 0.0f;
        boolean zW = false;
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
                case 7:
                case 9:
                default:
                    SafeParcelReader.F(parcel, iZ);
                    break;
                case 4:
                    strP = SafeParcelReader.p(parcel, iZ);
                    break;
                case 5:
                    iB3 = SafeParcelReader.B(parcel, iZ);
                    break;
                case 6:
                    arrayListR = SafeParcelReader.r(parcel, iZ);
                    break;
                case 8:
                    jC2 = SafeParcelReader.C(parcel, iZ);
                    break;
                case 10:
                    strP3 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 11:
                    iB2 = SafeParcelReader.B(parcel, iZ);
                    break;
                case 12:
                    strP2 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 13:
                    strP4 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 14:
                    iB4 = SafeParcelReader.B(parcel, iZ);
                    break;
                case 15:
                    fY = SafeParcelReader.y(parcel, iZ);
                    break;
                case 16:
                    jC3 = SafeParcelReader.C(parcel, iZ);
                    break;
                case 17:
                    strP5 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 18:
                    zW = SafeParcelReader.w(parcel, iZ);
                    break;
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new WakeLockEvent(iB, jC, iB2, strP, iB3, arrayListR, strP2, jC2, iB4, strP3, strP4, fY, jC3, strP5, zW);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ WakeLockEvent[] newArray(int i8) {
        return new WakeLockEvent[i8];
    }
}
