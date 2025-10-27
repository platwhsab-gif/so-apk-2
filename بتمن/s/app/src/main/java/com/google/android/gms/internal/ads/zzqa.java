package com.google.android.gms.internal.ads;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: classes.dex */
public interface zzqa extends IInterface {
    void G0(IObjectWrapper iObjectWrapper) throws RemoteException;

    IObjectWrapper H3(String str) throws RemoteException;

    void I6(IObjectWrapper iObjectWrapper, int i8) throws RemoteException;

    void R0(IObjectWrapper iObjectWrapper) throws RemoteException;

    void destroy() throws RemoteException;

    void p3(String str, IObjectWrapper iObjectWrapper) throws RemoteException;
}
