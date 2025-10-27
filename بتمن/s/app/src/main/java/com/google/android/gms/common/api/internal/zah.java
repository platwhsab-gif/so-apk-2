package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
public final class zah extends i0<Boolean> {

    /* renamed from: c, reason: collision with root package name */
    public final ListenerHolder.ListenerKey<?> f5866c;

    public zah(ListenerHolder.ListenerKey<?> listenerKey, TaskCompletionSource<Boolean> taskCompletionSource) {
        super(4, taskCompletionSource);
        this.f5866c = listenerKey;
    }

    @Override // com.google.android.gms.common.api.internal.zai
    public final /* bridge */ /* synthetic */ void d(zaad zaadVar, boolean z8) {
    }

    @Override // com.google.android.gms.common.api.internal.zac
    public final boolean f(zabq<?> zabqVar) {
        zaci zaciVar = zabqVar.u().get(this.f5866c);
        return zaciVar != null && zaciVar.f5837a.e();
    }

    @Override // com.google.android.gms.common.api.internal.zac
    public final Feature[] g(zabq<?> zabqVar) {
        zaci zaciVar = zabqVar.u().get(this.f5866c);
        if (zaciVar == null) {
            return null;
        }
        return zaciVar.f5837a.c();
    }

    @Override // com.google.android.gms.common.api.internal.i0
    public final void h(zabq<?> zabqVar) throws RemoteException {
        zaci zaciVarRemove = zabqVar.u().remove(this.f5866c);
        if (zaciVarRemove == null) {
            this.f5702b.e(Boolean.FALSE);
        } else {
            zaciVarRemove.f5838b.a(zabqVar.s(), this.f5702b);
            zaciVarRemove.f5837a.a();
        }
    }
}
