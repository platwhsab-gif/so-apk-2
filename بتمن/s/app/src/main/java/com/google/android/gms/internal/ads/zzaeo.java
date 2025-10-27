package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public abstract class zzaeo extends zzek implements zzaen {
    public zzaeo() {
        super("com.google.android.gms.ads.internal.request.IAdRequestService");
    }

    @Override // com.google.android.gms.internal.ads.zzek
    protected final boolean dispatchTransaction(int i8, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
        if (i8 != 1) {
            zzaeq zzaesVar = null;
            zzaet zzaeuVar = null;
            zzaet zzaeuVar2 = null;
            if (i8 == 2) {
                zzaef zzaefVar = (zzaef) zzel.a(parcel, zzaef.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdResponseListener");
                    zzaesVar = iInterfaceQueryLocalInterface instanceof zzaeq ? (zzaeq) iInterfaceQueryLocalInterface : new zzaes(strongBinder);
                }
                j4(zzaefVar, zzaesVar);
            } else if (i8 == 4) {
                zzaey zzaeyVar = (zzaey) zzel.a(parcel, zzaey.CREATOR);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    zzaeuVar2 = iInterfaceQueryLocalInterface2 instanceof zzaet ? (zzaet) iInterfaceQueryLocalInterface2 : new zzaeu(strongBinder2);
                }
                g6(zzaeyVar, zzaeuVar2);
            } else {
                if (i8 != 5) {
                    return false;
                }
                zzaey zzaeyVar2 = (zzaey) zzel.a(parcel, zzaey.CREATOR);
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    zzaeuVar = iInterfaceQueryLocalInterface3 instanceof zzaet ? (zzaet) iInterfaceQueryLocalInterface3 : new zzaeu(strongBinder3);
                }
                L6(zzaeyVar2, zzaeuVar);
            }
            parcel2.writeNoException();
        } else {
            zzaej zzaejVarW3 = w3((zzaef) zzel.a(parcel, zzaef.CREATOR));
            parcel2.writeNoException();
            zzel.g(parcel2, zzaejVarW3);
        }
        return true;
    }
}
