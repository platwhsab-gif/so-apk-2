package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: classes.dex */
public abstract class zzpx extends zzek implements zzpw {
    public zzpx() {
        super("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
    }

    public static zzpw m7(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
        return iInterfaceQueryLocalInterface instanceof zzpw ? (zzpw) iInterfaceQueryLocalInterface : new zzpy(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzek
    protected final boolean dispatchTransaction(int i8, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
        if (i8 == 1) {
            IObjectWrapper iObjectWrapperS2 = S2();
            parcel2.writeNoException();
            zzel.b(parcel2, iObjectWrapperS2);
        } else if (i8 == 2) {
            Uri uriU0 = U0();
            parcel2.writeNoException();
            zzel.g(parcel2, uriU0);
        } else {
            if (i8 != 3) {
                return false;
            }
            double dC4 = C4();
            parcel2.writeNoException();
            parcel2.writeDouble(dC4);
        }
        return true;
    }
}
