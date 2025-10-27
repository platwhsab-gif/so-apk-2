package com.google.android.gms.common.data;

import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zaf implements Parcelable.Creator<DataHolder> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ DataHolder createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        String[] strArrQ = null;
        CursorWindow[] cursorWindowArr = null;
        Bundle bundleF = null;
        int iB = 0;
        int iB2 = 0;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            int iV = SafeParcelReader.v(iZ);
            if (iV == 1) {
                strArrQ = SafeParcelReader.q(parcel, iZ);
            } else if (iV == 2) {
                cursorWindowArr = (CursorWindow[]) SafeParcelReader.s(parcel, iZ, CursorWindow.CREATOR);
            } else if (iV == 3) {
                iB2 = SafeParcelReader.B(parcel, iZ);
            } else if (iV == 4) {
                bundleF = SafeParcelReader.f(parcel, iZ);
            } else if (iV != 1000) {
                SafeParcelReader.F(parcel, iZ);
            } else {
                iB = SafeParcelReader.B(parcel, iZ);
            }
        }
        SafeParcelReader.u(parcel, iG);
        DataHolder dataHolder = new DataHolder(iB, strArrQ, cursorWindowArr, iB2, bundleF);
        dataHolder.F();
        return dataHolder;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ DataHolder[] newArray(int i8) {
        return new DataHolder[i8];
    }
}
