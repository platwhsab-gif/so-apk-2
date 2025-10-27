package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zzbg implements Parcelable.Creator<zzbf> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbf createFromParcel(Parcel parcel) {
        int iG = SafeParcelReader.G(parcel);
        zzbd zzbdVar = null;
        IBinder iBinderA = null;
        PendingIntent pendingIntent = null;
        IBinder iBinderA2 = null;
        IBinder iBinderA3 = null;
        int iB = 1;
        while (parcel.dataPosition() < iG) {
            int iZ = SafeParcelReader.z(parcel);
            switch (SafeParcelReader.v(iZ)) {
                case 1:
                    iB = SafeParcelReader.B(parcel, iZ);
                    break;
                case 2:
                    zzbdVar = (zzbd) SafeParcelReader.o(parcel, iZ, zzbd.CREATOR);
                    break;
                case 3:
                    iBinderA = SafeParcelReader.A(parcel, iZ);
                    break;
                case 4:
                    pendingIntent = (PendingIntent) SafeParcelReader.o(parcel, iZ, PendingIntent.CREATOR);
                    break;
                case 5:
                    iBinderA2 = SafeParcelReader.A(parcel, iZ);
                    break;
                case 6:
                    iBinderA3 = SafeParcelReader.A(parcel, iZ);
                    break;
                default:
                    SafeParcelReader.F(parcel, iZ);
                    break;
            }
        }
        SafeParcelReader.u(parcel, iG);
        return new zzbf(iB, zzbdVar, iBinderA, pendingIntent, iBinderA2, iBinderA3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbf[] newArray(int i8) {
        return new zzbf[i8];
    }
}
