package com.google.android.gms.common.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.view.View;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamic.RemoteCreator;

/* loaded from: classes.dex */
public final class zaz extends RemoteCreator<zam> {

    /* renamed from: c, reason: collision with root package name */
    private static final zaz f6108c = new zaz();

    private zaz() {
        super("com.google.android.gms.common.ui.SignInButtonCreatorImpl");
    }

    public static View c(Context context, int i8, int i9) throws RemoteCreator.RemoteCreatorException {
        zaz zazVar = f6108c;
        try {
            zax zaxVar = new zax(1, i8, i9, null);
            return (View) ObjectWrapper.T(zazVar.b(context).c0(ObjectWrapper.Z(context), zaxVar));
        } catch (Exception e8) {
            StringBuilder sb = new StringBuilder(64);
            sb.append("Could not get button with size ");
            sb.append(i8);
            sb.append(" and color ");
            sb.append(i9);
            throw new RemoteCreator.RemoteCreatorException(sb.toString(), e8);
        }
    }

    @Override // com.google.android.gms.dynamic.RemoteCreator
    public final /* synthetic */ zam a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ISignInButtonCreator");
        return iInterfaceQueryLocalInterface instanceof zam ? (zam) iInterfaceQueryLocalInterface : new zam(iBinder);
    }
}
