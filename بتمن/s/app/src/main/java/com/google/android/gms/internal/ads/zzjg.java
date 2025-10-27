package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamic.RemoteCreator;

@zzadh
/* loaded from: classes.dex */
public final class zzjg extends RemoteCreator<zzkq> {
    public zzjg() {
        super("com.google.android.gms.ads.AdLoaderBuilderCreatorImpl");
    }

    @Override // com.google.android.gms.dynamic.RemoteCreator
    protected final /* synthetic */ zzkq a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilderCreator");
        return iInterfaceQueryLocalInterface instanceof zzkq ? (zzkq) iInterfaceQueryLocalInterface : new zzkr(iBinder);
    }

    public final zzkn c(Context context, String str, zzxn zzxnVar) {
        try {
            IBinder iBinderO6 = b(context).O6(ObjectWrapper.Z(context), str, zzxnVar, 12451000);
            if (iBinderO6 == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinderO6.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
            return iInterfaceQueryLocalInterface instanceof zzkn ? (zzkn) iInterfaceQueryLocalInterface : new zzkp(iBinderO6);
        } catch (RemoteException | RemoteCreator.RemoteCreatorException e8) {
            zzane.e("Could not create remote builder for AdLoader.", e8);
            return null;
        }
    }
}
