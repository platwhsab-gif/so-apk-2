package com.google.android.gms.tasks;

import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
public final /* synthetic */ class zzy implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f10365g;

    @Override // java.lang.Runnable
    public final void run() {
        this.f10365g.d(new TimeoutException());
    }
}
