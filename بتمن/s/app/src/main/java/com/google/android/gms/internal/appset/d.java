package com.google.android.gms.internal.appset;

import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class d extends zze {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f10053g;

    d(zzp zzpVar, TaskCompletionSource taskCompletionSource) {
        this.f10053g = taskCompletionSource;
    }

    @Override // com.google.android.gms.internal.appset.zzf
    public final void M4(Status status, com.google.android.gms.appset.zzc zzcVar) {
        TaskUtil.a(status, zzcVar != null ? new AppSetIdInfo(zzcVar.t(), zzcVar.r()) : null, this.f10053g);
    }
}
