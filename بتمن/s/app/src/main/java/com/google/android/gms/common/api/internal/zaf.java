package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.internal.ListenerHolder;

/* loaded from: classes.dex */
public final class zaf extends i0<Void> {

    /* renamed from: c, reason: collision with root package name */
    public final zaci f5862c;

    @Override // com.google.android.gms.common.api.internal.zai
    public final /* bridge */ /* synthetic */ void d(zaad zaadVar, boolean z8) {
    }

    @Override // com.google.android.gms.common.api.internal.zac
    public final boolean f(zabq<?> zabqVar) {
        return this.f5862c.f5837a.e();
    }

    @Override // com.google.android.gms.common.api.internal.zac
    public final Feature[] g(zabq<?> zabqVar) {
        return this.f5862c.f5837a.c();
    }

    @Override // com.google.android.gms.common.api.internal.i0
    public final void h(zabq<?> zabqVar) throws RemoteException {
        this.f5862c.f5837a.d(zabqVar.s(), this.f5702b);
        ListenerHolder.ListenerKey<?> listenerKeyB = this.f5862c.f5837a.b();
        if (listenerKeyB != null) {
            zabqVar.u().put(listenerKeyB, this.f5862c);
        }
    }
}
