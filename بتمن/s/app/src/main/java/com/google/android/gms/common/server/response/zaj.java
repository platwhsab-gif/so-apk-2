package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.server.converter.zaa;
import com.google.android.gms.common.server.response.FastJsonResponse;

/* loaded from: classes.dex */
public final class zaj implements Parcelable.Creator<FastJsonResponse.Field> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ FastJsonResponse.Field createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        String strP = null;
        String strP2 = null;
        zaa zaaVar = null;
        int iB = 0;
        int iB2 = 0;
        boolean zW = false;
        int iB3 = 0;
        boolean zW2 = false;
        int iB4 = 0;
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
                    zW = SafeParcelReader.w(parcel, iZ);
                    break;
                case 4:
                    iB3 = SafeParcelReader.B(parcel, iZ);
                    break;
                case 5:
                    zW2 = SafeParcelReader.w(parcel, iZ);
                    break;
                case 6:
                    strP = SafeParcelReader.p(parcel, iZ);
                    break;
                case 7:
                    iB4 = SafeParcelReader.B(parcel, iZ);
                    break;
                case 8:
                    strP2 = SafeParcelReader.p(parcel, iZ);
                    break;
                case 9:
                    zaaVar = (zaa) SafeParcelReader.o(parcel, iZ, zaa.CREATOR);
                    break;
                default:
                    SafeParcelReader.F(parcel, iZ);
                    break;
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new FastJsonResponse.Field(iB, iB2, zW, iB3, zW2, strP, iB4, strP2, zaaVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ FastJsonResponse.Field[] newArray(int i8) {
        return new FastJsonResponse.Field[i8];
    }
}
