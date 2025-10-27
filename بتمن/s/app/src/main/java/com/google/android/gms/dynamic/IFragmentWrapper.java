package com.google.android.gms.dynamic;

import android.content.Intent;
import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.common.zzc;

/* loaded from: classes.dex */
public interface IFragmentWrapper extends IInterface {

    public static abstract class Stub extends com.google.android.gms.internal.common.zzb implements IFragmentWrapper {
        public Stub() {
            super("com.google.android.gms.dynamic.IFragmentWrapper");
        }

        @Override // com.google.android.gms.internal.common.zzb
        protected final boolean C(int i8, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
            IInterface iInterfaceA4;
            int iO0;
            boolean zN0;
            switch (i8) {
                case 2:
                    iInterfaceA4 = a4();
                    parcel2.writeNoException();
                    zzc.e(parcel2, iInterfaceA4);
                    return true;
                case 3:
                    Bundle bundleP = P();
                    parcel2.writeNoException();
                    zzc.d(parcel2, bundleP);
                    return true;
                case 4:
                    iO0 = O0();
                    parcel2.writeNoException();
                    parcel2.writeInt(iO0);
                    return true;
                case 5:
                    iInterfaceA4 = Q5();
                    parcel2.writeNoException();
                    zzc.e(parcel2, iInterfaceA4);
                    return true;
                case 6:
                    iInterfaceA4 = I1();
                    parcel2.writeNoException();
                    zzc.e(parcel2, iInterfaceA4);
                    return true;
                case 7:
                    zN0 = N0();
                    parcel2.writeNoException();
                    zzc.b(parcel2, zN0);
                    return true;
                case 8:
                    String strF6 = f6();
                    parcel2.writeNoException();
                    parcel2.writeString(strF6);
                    return true;
                case 9:
                    iInterfaceA4 = t3();
                    parcel2.writeNoException();
                    zzc.e(parcel2, iInterfaceA4);
                    return true;
                case 10:
                    iO0 = v();
                    parcel2.writeNoException();
                    parcel2.writeInt(iO0);
                    return true;
                case 11:
                    zN0 = Y0();
                    parcel2.writeNoException();
                    zzc.b(parcel2, zN0);
                    return true;
                case 12:
                    iInterfaceA4 = D2();
                    parcel2.writeNoException();
                    zzc.e(parcel2, iInterfaceA4);
                    return true;
                case 13:
                    zN0 = Y4();
                    parcel2.writeNoException();
                    zzc.b(parcel2, zN0);
                    return true;
                case 14:
                    zN0 = A5();
                    parcel2.writeNoException();
                    zzc.b(parcel2, zN0);
                    return true;
                case 15:
                    zN0 = m3();
                    parcel2.writeNoException();
                    zzc.b(parcel2, zN0);
                    return true;
                case 16:
                    zN0 = e4();
                    parcel2.writeNoException();
                    zzc.b(parcel2, zN0);
                    return true;
                case 17:
                    zN0 = B1();
                    parcel2.writeNoException();
                    zzc.b(parcel2, zN0);
                    return true;
                case 18:
                    zN0 = p2();
                    parcel2.writeNoException();
                    zzc.b(parcel2, zN0);
                    return true;
                case 19:
                    zN0 = c7();
                    parcel2.writeNoException();
                    zzc.b(parcel2, zN0);
                    return true;
                case 20:
                    M(IObjectWrapper.Stub.O(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 21:
                    c1(zzc.f(parcel));
                    parcel2.writeNoException();
                    return true;
                case 22:
                    P1(zzc.f(parcel));
                    parcel2.writeNoException();
                    return true;
                case 23:
                    G2(zzc.f(parcel));
                    parcel2.writeNoException();
                    return true;
                case 24:
                    z6(zzc.f(parcel));
                    parcel2.writeNoException();
                    return true;
                case 25:
                    b3((Intent) zzc.a(parcel, Intent.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 26:
                    q3((Intent) zzc.a(parcel, Intent.CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 27:
                    B0(IObjectWrapper.Stub.O(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                default:
                    return false;
            }
        }
    }

    boolean A5() throws RemoteException;

    void B0(IObjectWrapper iObjectWrapper) throws RemoteException;

    boolean B1() throws RemoteException;

    IObjectWrapper D2() throws RemoteException;

    void G2(boolean z8) throws RemoteException;

    IObjectWrapper I1() throws RemoteException;

    void M(IObjectWrapper iObjectWrapper) throws RemoteException;

    boolean N0() throws RemoteException;

    int O0() throws RemoteException;

    Bundle P() throws RemoteException;

    void P1(boolean z8) throws RemoteException;

    IFragmentWrapper Q5() throws RemoteException;

    boolean Y0() throws RemoteException;

    boolean Y4() throws RemoteException;

    IObjectWrapper a4() throws RemoteException;

    void b3(Intent intent) throws RemoteException;

    void c1(boolean z8) throws RemoteException;

    boolean c7() throws RemoteException;

    boolean e4() throws RemoteException;

    String f6() throws RemoteException;

    boolean m3() throws RemoteException;

    boolean p2() throws RemoteException;

    void q3(Intent intent, int i8) throws RemoteException;

    IFragmentWrapper t3() throws RemoteException;

    int v() throws RemoteException;

    void z6(boolean z8) throws RemoteException;
}
