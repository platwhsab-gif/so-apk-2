package com.google.firebase.iid;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
final /* synthetic */ class q implements Executor {

    /* renamed from: g, reason: collision with root package name */
    static final Executor f10546g = new q();

    private q() {
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }
}
