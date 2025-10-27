package com.google.android.gms.common.api.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class c implements OnCompleteListener {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f5680a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ zaad f5681b;

    c(zaad zaadVar, TaskCompletionSource taskCompletionSource) {
        this.f5681b = zaadVar;
        this.f5680a = taskCompletionSource;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void a(Task task) {
        this.f5681b.f5747b.remove(this.f5680a);
    }
}
