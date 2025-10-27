package com.google.android.gms.common.data;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zaa implements Parcelable.Creator<BitmapTeleporter> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ BitmapTeleporter createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        int iB = 0;
        ParcelFileDescriptor parcelFileDescriptor = null;
        int iB2 = 0;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            int iV = SafeParcelReader.v(iZ);
            if (iV == 1) {
                iB = SafeParcelReader.B(parcel, iZ);
            } else if (iV == 2) {
                parcelFileDescriptor = (ParcelFileDescriptor) SafeParcelReader.o(parcel, iZ, ParcelFileDescriptor.CREATOR);
            } else if (iV != 3) {
                SafeParcelReader.F(parcel, iZ);
            } else {
                iB2 = SafeParcelReader.B(parcel, iZ);
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new BitmapTeleporter(iB, parcelFileDescriptor, iB2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ BitmapTeleporter[] newArray(int i8) {
        return new BitmapTeleporter[i8];
    }
}
