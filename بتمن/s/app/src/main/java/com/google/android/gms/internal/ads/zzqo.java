package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.List;

/* loaded from: classes.dex */
public interface zzqo extends IInterface {
    zzpw W0() throws RemoteException;

    List a() throws RemoteException;

    String b() throws RemoteException;

    IObjectWrapper c() throws RemoteException;

    String d() throws RemoteException;

    void destroy() throws RemoteException;

    String f() throws RemoteException;

    String g() throws RemoteException;

    Bundle getExtras() throws RemoteException;

    zzlo getVideoController() throws RemoteException;

    zzps h() throws RemoteException;

    void j(Bundle bundle) throws RemoteException;

    boolean p(Bundle bundle) throws RemoteException;

    IObjectWrapper r() throws RemoteException;

    void s(Bundle bundle) throws RemoteException;

    String t() throws RemoteException;
}
