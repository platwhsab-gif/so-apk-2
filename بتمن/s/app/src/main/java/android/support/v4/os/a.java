package android.support.v4.os;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public interface a extends IInterface {

    /* renamed from: android.support.v4.os.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0013a extends Binder implements a {

        /* renamed from: android.support.v4.os.a$a$a, reason: collision with other inner class name */
        private static class C0014a implements a {

            /* renamed from: h, reason: collision with root package name */
            public static a f591h;

            /* renamed from: g, reason: collision with root package name */
            private IBinder f592g;

            C0014a(IBinder iBinder) {
                this.f592g = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f592g;
            }

            @Override // android.support.v4.os.a
            public void i7(int i8, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.os.IResultReceiver");
                    parcelObtain.writeInt(i8);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.f592g.transact(1, parcelObtain, null, 1) || AbstractBinderC0013a.O() == null) {
                        return;
                    }
                    AbstractBinderC0013a.O().i7(i8, bundle);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public AbstractBinderC0013a() {
            attachInterface(this, "android.support.v4.os.IResultReceiver");
        }

        public static a C(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("android.support.v4.os.IResultReceiver");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof a)) ? new C0014a(iBinder) : (a) iInterfaceQueryLocalInterface;
        }

        public static a O() {
            return C0014a.f591h;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i8, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
            if (i8 == 1) {
                parcel.enforceInterface("android.support.v4.os.IResultReceiver");
                i7(parcel.readInt(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                return true;
            }
            if (i8 != 1598968902) {
                return super.onTransact(i8, parcel, parcel2, i9);
            }
            parcel2.writeString("android.support.v4.os.IResultReceiver");
            return true;
        }
    }

    void i7(int i8, Bundle bundle) throws RemoteException;
}
