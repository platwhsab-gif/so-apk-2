package com.google.android.gms.internal.ads;

import java.util.concurrent.Future;

/* loaded from: classes.dex */
final class i1 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ Future f6718g;

    i1(zzafn zzafnVar, Future future) {
        this.f6718g = future;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f6718g.isDone()) {
            return;
        }
        this.f6718g.cancel(true);
    }
}
