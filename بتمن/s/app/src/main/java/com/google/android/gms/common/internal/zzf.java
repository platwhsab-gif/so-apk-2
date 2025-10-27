package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;

/* loaded from: classes.dex */
public final class zzf extends f {

    /* renamed from: g, reason: collision with root package name */
    public final IBinder f6121g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ BaseGmsClient f6122h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzf(BaseGmsClient baseGmsClient, int i8, IBinder iBinder, Bundle bundle) {
        super(baseGmsClient, i8, bundle);
        this.f6122h = baseGmsClient;
        this.f6121g = iBinder;
    }

    @Override // com.google.android.gms.common.internal.f
    protected final void f(ConnectionResult connectionResult) {
        if (this.f6122h.f5961v != null) {
            this.f6122h.f5961v.O(connectionResult);
        }
        this.f6122h.Q(connectionResult);
    }

    @Override // com.google.android.gms.common.internal.f
    protected final boolean g() {
        String string;
        String interfaceDescriptor;
        try {
            IBinder iBinder = this.f6121g;
            Preconditions.k(iBinder);
            interfaceDescriptor = iBinder.getInterfaceDescriptor();
        } catch (RemoteException unused) {
            string = "service probably died";
        }
        if (!this.f6122h.J().equals(interfaceDescriptor)) {
            String strJ = this.f6122h.J();
            StringBuilder sb = new StringBuilder(String.valueOf(strJ).length() + 34 + String.valueOf(interfaceDescriptor).length());
            sb.append("service descriptor mismatch: ");
            sb.append(strJ);
            sb.append(" vs. ");
            sb.append(interfaceDescriptor);
            string = sb.toString();
            Log.w("GmsClient", string);
            return false;
        }
        IInterface iInterfaceX = this.f6122h.x(this.f6121g);
        if (iInterfaceX == null || !(BaseGmsClient.l0(this.f6122h, 2, 4, iInterfaceX) || BaseGmsClient.l0(this.f6122h, 3, 4, iInterfaceX))) {
            return false;
        }
        this.f6122h.f5965z = null;
        Bundle bundleC = this.f6122h.C();
        BaseGmsClient baseGmsClient = this.f6122h;
        if (baseGmsClient.f5960u == null) {
            return true;
        }
        baseGmsClient.f5960u.T(bundleC);
        return true;
    }
}
