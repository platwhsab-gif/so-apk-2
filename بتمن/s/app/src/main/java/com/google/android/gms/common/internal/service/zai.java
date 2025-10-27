package com.google.android.gms.common.internal.service;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.internal.base.zac;

/* loaded from: classes.dex */
public final class zai extends com.google.android.gms.internal.base.zaa {
    zai(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService");
    }

    public final void c0(TelemetryData telemetryData) throws RemoteException {
        Parcel parcelC = C();
        zac.c(parcelC, telemetryData);
        Z(1, parcelC);
    }
}
