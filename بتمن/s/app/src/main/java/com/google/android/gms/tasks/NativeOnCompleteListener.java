package com.google.android.gms.tasks;

import com.google.android.gms.common.annotation.KeepForSdk;

@KeepForSdk
/* loaded from: classes.dex */
public class NativeOnCompleteListener implements OnCompleteListener<Object> {

    /* renamed from: a, reason: collision with root package name */
    private final long f10312a;

    @Override // com.google.android.gms.tasks.OnCompleteListener
    @KeepForSdk
    public void a(Task<Object> task) {
        Object objJ;
        String message;
        Exception excI;
        if (task.n()) {
            objJ = task.j();
            message = null;
        } else if (task.l() || (excI = task.i()) == null) {
            objJ = null;
            message = null;
        } else {
            message = excI.getMessage();
            objJ = null;
        }
        nativeOnComplete(this.f10312a, objJ, task.n(), task.l(), message);
    }

    @KeepForSdk
    public native void nativeOnComplete(long j8, Object obj, boolean z8, boolean z9, String str);
}
