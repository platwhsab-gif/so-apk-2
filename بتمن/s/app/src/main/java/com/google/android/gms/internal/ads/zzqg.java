package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: classes.dex */
public abstract class zzqg extends zzek implements zzqf {
    public zzqg() {
        super("com.google.android.gms.ads.internal.formats.client.INativeAdViewHolderDelegate");
    }

    @Override // com.google.android.gms.internal.ads.zzek
    protected final boolean dispatchTransaction(int i8, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
        if (i8 == 1) {
            G0(IObjectWrapper.Stub.O(parcel.readStrongBinder()));
        } else if (i8 == 2) {
            W5();
        } else {
            if (i8 != 3) {
                return false;
            }
            R0(IObjectWrapper.Stub.O(parcel.readStrongBinder()));
        }
        parcel2.writeNoException();
        return true;
    }
}
