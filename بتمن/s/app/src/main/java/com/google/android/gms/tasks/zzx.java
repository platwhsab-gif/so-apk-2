package com.google.android.gms.tasks;

import com.google.android.gms.internal.tasks.zza;

/* loaded from: classes.dex */
public final /* synthetic */ class zzx implements OnCompleteListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zza f10362a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f10363b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f10364c;

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void a(Task task) {
        zza zzaVar = this.f10362a;
        TaskCompletionSource taskCompletionSource = this.f10363b;
        c cVar = this.f10364c;
        zzaVar.removeCallbacksAndMessages(null);
        if (task.n()) {
            taskCompletionSource.e(task.j());
        } else {
            if (task.l()) {
                cVar.a();
                return;
            }
            Exception excI = task.i();
            excI.getClass();
            taskCompletionSource.d(excI);
        }
    }
}
