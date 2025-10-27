package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: classes.dex */
public interface zzaap extends IInterface {
    boolean E4() throws RemoteException;

    void H(Bundle bundle) throws RemoteException;

    void J5() throws RemoteException;

    void Q() throws RemoteException;

    void U1() throws RemoteException;

    void W1(IObjectWrapper iObjectWrapper) throws RemoteException;

    void d7(Bundle bundle) throws RemoteException;

    void onDestroy() throws RemoteException;

    void onPause() throws RemoteException;

    void onResume() throws RemoteException;

    void onStart() throws RemoteException;

    void t6() throws RemoteException;

    void w(int i8, int i9, Intent intent) throws RemoteException;
}
