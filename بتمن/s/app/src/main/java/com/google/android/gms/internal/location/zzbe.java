package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.location.LocationRequest;
import java.util.List;

/* loaded from: classes.dex */
public final class zzbe implements Parcelable.Creator<zzbd> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbd createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        List<ClientIdentity> listT = zzbd.f10149o;
        LocationRequest locationRequest = null;
        String strP = null;
        String strP2 = null;
        boolean zW = false;
        boolean zW2 = false;
        boolean zW3 = false;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            int iV = SafeParcelReader.v(iZ);
            if (iV != 1) {
                switch (iV) {
                    case 5:
                        listT = SafeParcelReader.t(parcel, iZ, ClientIdentity.CREATOR);
                        break;
                    case 6:
                        strP = SafeParcelReader.p(parcel, iZ);
                        break;
                    case 7:
                        zW = SafeParcelReader.w(parcel, iZ);
                        break;
                    case 8:
                        zW2 = SafeParcelReader.w(parcel, iZ);
                        break;
                    case 9:
                        zW3 = SafeParcelReader.w(parcel, iZ);
                        break;
                    case 10:
                        strP2 = SafeParcelReader.p(parcel, iZ);
                        break;
                    default:
                        SafeParcelReader.F(parcel, iZ);
                        break;
                }
            } else {
                locationRequest = (LocationRequest) SafeParcelReader.o(parcel, iZ, LocationRequest.CREATOR);
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new zzbd(locationRequest, listT, strP, zW, zW2, zW3, strP2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbd[] newArray(int i8) {
        return new zzbd[i8];
    }
}
