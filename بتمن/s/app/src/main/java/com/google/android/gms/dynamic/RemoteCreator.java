package com.google.android.gms.dynamic;

import android.content.Context;
import android.os.IBinder;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;

@KeepForSdk
/* loaded from: classes.dex */
public abstract class RemoteCreator<T> {

    /* renamed from: a, reason: collision with root package name */
    private final String f6297a;

    /* renamed from: b, reason: collision with root package name */
    private T f6298b;

    @KeepForSdk
    public static class RemoteCreatorException extends Exception {
        @KeepForSdk
        public RemoteCreatorException(String str) {
            super(str);
        }

        @KeepForSdk
        public RemoteCreatorException(String str, Throwable th) {
            super(str, th);
        }
    }

    @KeepForSdk
    protected RemoteCreator(String str) {
        this.f6297a = str;
    }

    @KeepForSdk
    protected abstract T a(IBinder iBinder);

    @KeepForSdk
    protected final T b(Context context) throws RemoteCreatorException {
        if (this.f6298b == null) {
            Preconditions.k(context);
            Context contextD = GooglePlayServicesUtilLight.d(context);
            if (contextD == null) {
                throw new RemoteCreatorException("Could not get remote context.");
            }
            try {
                this.f6298b = a((IBinder) contextD.getClassLoader().loadClass(this.f6297a).newInstance());
            } catch (ClassNotFoundException e8) {
                throw new RemoteCreatorException("Could not load creator class.", e8);
            } catch (IllegalAccessException e9) {
                throw new RemoteCreatorException("Could not access creator.", e9);
            } catch (InstantiationException e10) {
                throw new RemoteCreatorException("Could not instantiate creator.", e10);
            }
        }
        return this.f6298b;
    }
}
