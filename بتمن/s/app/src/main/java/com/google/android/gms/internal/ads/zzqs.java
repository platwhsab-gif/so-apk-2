package com.google.android.gms.internal.ads;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.List;

/* loaded from: classes.dex */
public interface zzqs extends IInterface {
    boolean X2(IObjectWrapper iObjectWrapper) throws RemoteException;

    void d5(String str) throws RemoteException;

    void destroy() throws RemoteException;

    void e() throws RemoteException;

    IObjectWrapper g5() throws RemoteException;

    zzpw g7(String str) throws RemoteException;

    zzlo getVideoController() throws RemoteException;

    IObjectWrapper r() throws RemoteException;

    List<String> u4() throws RemoteException;

    String w6(String str) throws RemoteException;

    String y() throws RemoteException;
}
