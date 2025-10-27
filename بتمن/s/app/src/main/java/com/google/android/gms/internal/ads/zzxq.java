package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.List;

/* loaded from: classes.dex */
public interface zzxq extends IInterface {
    void A() throws RemoteException;

    void F5(IObjectWrapper iObjectWrapper, zzjj zzjjVar, String str, String str2, zzxt zzxtVar) throws RemoteException;

    zzxz H4() throws RemoteException;

    void I(boolean z8) throws RemoteException;

    void J4(IObjectWrapper iObjectWrapper, zzaic zzaicVar, List<String> list) throws RemoteException;

    void L2(IObjectWrapper iObjectWrapper, zzjj zzjjVar, String str, zzxt zzxtVar) throws RemoteException;

    void O1(IObjectWrapper iObjectWrapper, zzjj zzjjVar, String str, zzaic zzaicVar, String str2) throws RemoteException;

    void R6(zzjj zzjjVar, String str, String str2) throws RemoteException;

    Bundle S3() throws RemoteException;

    void U5(IObjectWrapper iObjectWrapper, zzjj zzjjVar, String str, String str2, zzxt zzxtVar, zzpl zzplVar, List<String> list) throws RemoteException;

    void destroy() throws RemoteException;

    Bundle getInterstitialAdapterInfo() throws RemoteException;

    zzlo getVideoController() throws RemoteException;

    IObjectWrapper getView() throws RemoteException;

    boolean isInitialized() throws RemoteException;

    zzyf n6() throws RemoteException;

    void pause() throws RemoteException;

    boolean q1() throws RemoteException;

    void showInterstitial() throws RemoteException;

    void showVideo() throws RemoteException;

    void t2(zzjj zzjjVar, String str) throws RemoteException;

    zzqs u2() throws RemoteException;

    zzyc u5() throws RemoteException;

    void u6(IObjectWrapper iObjectWrapper, zzjn zzjnVar, zzjj zzjjVar, String str, String str2, zzxt zzxtVar) throws RemoteException;

    void v4(IObjectWrapper iObjectWrapper, zzjn zzjnVar, zzjj zzjjVar, String str, zzxt zzxtVar) throws RemoteException;

    void v5(IObjectWrapper iObjectWrapper) throws RemoteException;

    Bundle zzmq() throws RemoteException;
}
