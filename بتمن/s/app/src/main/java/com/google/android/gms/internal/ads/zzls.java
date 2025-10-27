package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public abstract class zzls extends zzek implements zzlr {
    public zzls() {
        super("com.google.android.gms.ads.internal.client.IVideoLifecycleCallbacks");
    }

    @Override // com.google.android.gms.internal.ads.zzek
    protected final boolean dispatchTransaction(int i8, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
        if (i8 == 1) {
            b5();
        } else if (i8 == 2) {
            n5();
        } else if (i8 == 3) {
            c2();
        } else if (i8 == 4) {
            s0();
        } else {
            if (i8 != 5) {
                return false;
            }
            g1(zzel.e(parcel));
        }
        parcel2.writeNoException();
        return true;
    }
}
