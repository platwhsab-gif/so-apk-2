package com.google.android.gms.internal.appset;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public abstract class zze extends zzb implements zzf {
    public zze() {
        super("com.google.android.gms.appset.internal.IAppSetIdCallback");
    }

    @Override // com.google.android.gms.internal.appset.zzb
    protected final boolean C(int i8, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
        if (i8 != 1) {
            return false;
        }
        M4((Status) zzc.a(parcel, Status.CREATOR), (com.google.android.gms.appset.zzc) zzc.a(parcel, com.google.android.gms.appset.zzc.CREATOR));
        return true;
    }
}
