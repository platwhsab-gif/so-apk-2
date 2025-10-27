package v0;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.common.collect.q;

/* loaded from: classes.dex */
public final class h extends Binder {

    /* renamed from: g, reason: collision with root package name */
    private static final int f17292g;

    static {
        f17292g = p2.m0.f15859a >= 30 ? IBinder.getSuggestedMaxIpcSizeBytes() : 65536;
    }

    public static com.google.common.collect.q<Bundle> a(IBinder iBinder) {
        int i8;
        q.a aVarL = com.google.common.collect.q.l();
        int i9 = 1;
        int i10 = 0;
        while (i9 != 0) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInt(i10);
                try {
                    iBinder.transact(1, parcelObtain, parcelObtain2, 0);
                    while (true) {
                        i8 = parcelObtain2.readInt();
                        if (i8 == 1) {
                            aVarL.a((Bundle) p2.a.e(parcelObtain2.readBundle()));
                            i10++;
                        }
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    i9 = i8;
                } catch (RemoteException e8) {
                    throw new RuntimeException(e8);
                }
            } catch (Throwable th) {
                parcelObtain2.recycle();
                parcelObtain.recycle();
                throw th;
            }
        }
        return aVarL.h();
    }
}
