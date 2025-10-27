package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class zzaem implements Parcelable.Creator<zzael> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzael createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        boolean zW = false;
        ArrayList<String> arrayListR = null;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            int iV = SafeParcelReader.v(iZ);
            if (iV == 2) {
                zW = SafeParcelReader.w(parcel, iZ);
            } else if (iV != 3) {
                SafeParcelReader.F(parcel, iZ);
            } else {
                arrayListR = SafeParcelReader.r(parcel, iZ);
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new zzael(zW, arrayListR);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzael[] newArray(int i8) {
        return new zzael[i8];
    }
}
