package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.location.zzj;
import java.util.List;

/* loaded from: classes.dex */
public final class zzn implements Parcelable.Creator<zzm> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzm createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        zzj zzjVar = zzm.f10175k;
        List<ClientIdentity> listT = zzm.f10174j;
        String strP = null;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            int iV = SafeParcelReader.v(iZ);
            if (iV == 1) {
                zzjVar = (zzj) SafeParcelReader.o(parcel, iZ, zzj.CREATOR);
            } else if (iV == 2) {
                listT = SafeParcelReader.t(parcel, iZ, ClientIdentity.CREATOR);
            } else if (iV != 3) {
                SafeParcelReader.F(parcel, iZ);
            } else {
                strP = SafeParcelReader.p(parcel, iZ);
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new zzm(zzjVar, listT, strP);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzm[] newArray(int i8) {
        return new zzm[i8];
    }
}
