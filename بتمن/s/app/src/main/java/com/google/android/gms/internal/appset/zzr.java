package com.google.android.gms.internal.appset;

import android.content.Context;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* loaded from: classes.dex */
public final class zzr implements AppSetIdClient {

    /* renamed from: a, reason: collision with root package name */
    private final AppSetIdClient f10071a;

    /* renamed from: b, reason: collision with root package name */
    private final AppSetIdClient f10072b;

    public zzr(Context context) {
        this.f10071a = new zzp(context, GoogleApiAvailabilityLight.h());
        this.f10072b = zzl.d(context);
    }

    public static /* synthetic */ Task b(zzr zzrVar, Task task) {
        if (task.n() || task.l()) {
            return task;
        }
        Exception excI = task.i();
        if (!(excI instanceof ApiException)) {
            return task;
        }
        int iB = ((ApiException) excI).b();
        return (iB == 43001 || iB == 43002 || iB == 43003 || iB == 17) ? zzrVar.f10072b.a() : iB == 43000 ? Tasks.c(new Exception("Failed to get app set ID due to an internal error. Please try again later.")) : iB != 15 ? task : Tasks.c(new Exception("The operation to get app set ID timed out. Please try again later."));
    }

    @Override // com.google.android.gms.appset.AppSetIdClient
    public final Task<AppSetIdInfo> a() {
        return this.f10071a.a().g(new Continuation() { // from class: com.google.android.gms.internal.appset.zzq
            @Override // com.google.android.gms.tasks.Continuation
            public final Object a(Task task) {
                return zzr.b(this.f10070a, task);
            }
        });
    }
}
