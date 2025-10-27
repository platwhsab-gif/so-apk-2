package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.common.util.VisibleForTesting;

@VisibleForTesting
/* loaded from: classes.dex */
public final class zze implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    private final int f6119a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ BaseGmsClient f6120b;

    public zze(BaseGmsClient baseGmsClient, int i8) {
        this.f6120b = baseGmsClient;
        this.f6119a = i8;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        BaseGmsClient baseGmsClient = this.f6120b;
        if (iBinder == null) {
            BaseGmsClient.i0(baseGmsClient, 16);
            return;
        }
        synchronized (baseGmsClient.f5953n) {
            BaseGmsClient baseGmsClient2 = this.f6120b;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            baseGmsClient2.f5954o = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IGmsServiceBroker)) ? new g(iBinder) : (IGmsServiceBroker) iInterfaceQueryLocalInterface;
        }
        this.f6120b.j0(0, null, this.f6119a);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f6120b.f5953n) {
            this.f6120b.f5954o = null;
        }
        Handler handler = this.f6120b.f5951l;
        handler.sendMessage(handler.obtainMessage(6, this.f6119a, 1));
    }
}
