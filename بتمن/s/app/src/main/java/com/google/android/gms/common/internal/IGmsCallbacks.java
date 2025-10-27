package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;

/* loaded from: classes.dex */
public interface IGmsCallbacks extends IInterface {
    void K4(int i8, IBinder iBinder, zzj zzjVar) throws RemoteException;

    void Y2(int i8, Bundle bundle) throws RemoteException;

    void p4(int i8, IBinder iBinder, Bundle bundle) throws RemoteException;
}
