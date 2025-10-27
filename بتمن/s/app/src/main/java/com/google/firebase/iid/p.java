package com.google.firebase.iid;

import java.util.concurrent.ThreadFactory;

/* loaded from: classes.dex */
final /* synthetic */ class p implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    static final ThreadFactory f10545a = new p();

    private p() {
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return o.a(runnable);
    }
}
