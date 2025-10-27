package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.List;

/* loaded from: classes.dex */
public interface zzxz extends IInterface {
    boolean G() throws RemoteException;

    void M(IObjectWrapper iObjectWrapper) throws RemoteException;

    IObjectWrapper N() throws RemoteException;

    void R(IObjectWrapper iObjectWrapper) throws RemoteException;

    void V(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, IObjectWrapper iObjectWrapper3) throws RemoteException;

    boolean Y() throws RemoteException;

    List a() throws RemoteException;

    void a0(IObjectWrapper iObjectWrapper) throws RemoteException;

    String b() throws RemoteException;

    IObjectWrapper b0() throws RemoteException;

    IObjectWrapper c() throws RemoteException;

    String d() throws RemoteException;

    void e() throws RemoteException;

    String f() throws RemoteException;

    Bundle getExtras() throws RemoteException;

    zzlo getVideoController() throws RemoteException;

    zzps h() throws RemoteException;

    String k() throws RemoteException;

    zzpw m() throws RemoteException;

    double o() throws RemoteException;

    String u() throws RemoteException;
}
