package com.google.firebase.iid;

import android.os.Build;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;

/* loaded from: classes.dex */
public class zzl implements Parcelable {
    public static final Parcelable.Creator<zzl> CREATOR = new s();

    /* renamed from: g, reason: collision with root package name */
    private Messenger f10567g;

    /* renamed from: h, reason: collision with root package name */
    private b0 f10568h;

    public static final class a extends ClassLoader {
        @Override // java.lang.ClassLoader
        protected final Class<?> loadClass(String str, boolean z8) throws ClassNotFoundException {
            if (!"com.google.android.gms.iid.MessengerCompat".equals(str)) {
                return super.loadClass(str, z8);
            }
            if (!FirebaseInstanceId.z()) {
                return zzl.class;
            }
            Log.d("FirebaseInstanceId", "Using renamed FirebaseIidMessengerCompat class");
            return zzl.class;
        }
    }

    public zzl(IBinder iBinder) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f10567g = new Messenger(iBinder);
        } else {
            this.f10568h = new c0(iBinder);
        }
    }

    private final IBinder a() {
        Messenger messenger = this.f10567g;
        return messenger != null ? messenger.getBinder() : this.f10568h.asBinder();
    }

    public final void b(Message message) throws RemoteException {
        Messenger messenger = this.f10567g;
        if (messenger != null) {
            messenger.send(message);
        } else {
            this.f10568h.e2(message);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return a().equals(((zzl) obj).a());
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public int hashCode() {
        return a().hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        Messenger messenger = this.f10567g;
        parcel.writeStrongBinder(messenger != null ? messenger.getBinder() : this.f10568h.asBinder());
    }
}
