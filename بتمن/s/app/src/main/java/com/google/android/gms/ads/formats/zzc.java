package com.google.android.gms.ads.formats;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zzc implements Parcelable.Creator<PublisherAdViewOptions> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ PublisherAdViewOptions createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        boolean zW = false;
        IBinder iBinderA = null;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            int iV = SafeParcelReader.v(iZ);
            if (iV == 1) {
                zW = SafeParcelReader.w(parcel, iZ);
            } else if (iV != 2) {
                SafeParcelReader.F(parcel, iZ);
            } else {
                iBinderA = SafeParcelReader.A(parcel, iZ);
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new PublisherAdViewOptions(zW, iBinderA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ PublisherAdViewOptions[] newArray(int i8) {
        return new PublisherAdViewOptions[i8];
    }
}
