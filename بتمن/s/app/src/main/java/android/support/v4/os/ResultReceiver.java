package android.support.v4.os;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.support.v4.os.a;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public class ResultReceiver implements Parcelable {
    public static final Parcelable.Creator<ResultReceiver> CREATOR = new a();

    /* renamed from: g, reason: collision with root package name */
    final boolean f584g = false;

    /* renamed from: h, reason: collision with root package name */
    final Handler f585h = null;

    /* renamed from: i, reason: collision with root package name */
    android.support.v4.os.a f586i;

    class a implements Parcelable.Creator<ResultReceiver> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResultReceiver createFromParcel(Parcel parcel) {
            return new ResultReceiver(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResultReceiver[] newArray(int i8) {
            return new ResultReceiver[i8];
        }
    }

    class b extends a.AbstractBinderC0013a {
        b() {
        }

        @Override // android.support.v4.os.a
        public void i7(int i8, Bundle bundle) {
            ResultReceiver resultReceiver = ResultReceiver.this;
            Handler handler = resultReceiver.f585h;
            if (handler != null) {
                handler.post(resultReceiver.new c(i8, bundle));
            } else {
                resultReceiver.a(i8, bundle);
            }
        }
    }

    class c implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final int f588g;

        /* renamed from: h, reason: collision with root package name */
        final Bundle f589h;

        c(int i8, Bundle bundle) {
            this.f588g = i8;
            this.f589h = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            ResultReceiver.this.a(this.f588g, this.f589h);
        }
    }

    ResultReceiver(Parcel parcel) {
        this.f586i = a.AbstractBinderC0013a.C(parcel.readStrongBinder());
    }

    protected void a(int i8, Bundle bundle) {
    }

    public void b(int i8, Bundle bundle) {
        if (this.f584g) {
            Handler handler = this.f585h;
            if (handler != null) {
                handler.post(new c(i8, bundle));
                return;
            } else {
                a(i8, bundle);
                return;
            }
        }
        android.support.v4.os.a aVar = this.f586i;
        if (aVar != null) {
            try {
                aVar.i7(i8, bundle);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        synchronized (this) {
            if (this.f586i == null) {
                this.f586i = new b();
            }
            parcel.writeStrongBinder(this.f586i.asBinder());
        }
    }
}
