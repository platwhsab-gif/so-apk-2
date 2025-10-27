package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zzhj implements Parcelable.Creator<zzhi> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzhi createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        ParcelFileDescriptor parcelFileDescriptor = null;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            if (SafeParcelReader.v(iZ) != 2) {
                SafeParcelReader.F(parcel, iZ);
            } else {
                parcelFileDescriptor = (ParcelFileDescriptor) SafeParcelReader.o(parcel, iZ, ParcelFileDescriptor.CREATOR);
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new zzhi(parcelFileDescriptor);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzhi[] newArray(int i8) {
        return new zzhi[i8];
    }
}
