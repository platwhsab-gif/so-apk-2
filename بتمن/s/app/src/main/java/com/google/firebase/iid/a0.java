package com.google.firebase.iid;

import android.os.Bundle;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;

/* loaded from: classes.dex */
final class a0 implements Continuation<Bundle, String> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ x f10501a;

    a0(x xVar) {
        this.f10501a = xVar;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final /* synthetic */ String a(Task<Bundle> task) throws Exception {
        Bundle bundleK = task.k(IOException.class);
        x xVar = this.f10501a;
        return x.g(bundleK);
    }
}
