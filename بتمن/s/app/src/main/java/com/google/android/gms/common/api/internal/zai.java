package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public abstract class zai {

    /* renamed from: a, reason: collision with root package name */
    public final int f5867a;

    public zai(int i8) {
        this.f5867a = i8;
    }

    static /* bridge */ /* synthetic */ Status e(RemoteException remoteException) {
        return new Status(19, remoteException.getClass().getSimpleName() + ": " + remoteException.getLocalizedMessage());
    }

    public abstract void a(Status status);

    public abstract void b(Exception exc);

    public abstract void c(zabq<?> zabqVar) throws DeadObjectException;

    public abstract void d(zaad zaadVar, boolean z8);
}
