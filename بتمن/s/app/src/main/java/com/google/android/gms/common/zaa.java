package com.google.android.gms.common;

import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* loaded from: classes.dex */
public final /* synthetic */ class zaa implements SuccessContinuation {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ zaa f6277a = new zaa();

    private /* synthetic */ zaa() {
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task a(Object obj) {
        int i8 = GoogleApiAvailability.f5483d;
        return Tasks.d(null);
    }
}
