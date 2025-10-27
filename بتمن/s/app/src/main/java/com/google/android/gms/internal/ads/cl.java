package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

/* loaded from: classes.dex */
final class cl implements Callable<zzxe> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ zzxb f6534a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ zzxh f6535b;

    cl(zzxh zzxhVar, zzxb zzxbVar) {
        this.f6535b = zzxhVar;
        this.f6534a = zzxbVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.concurrent.Callable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final zzxe call() throws Exception {
        synchronized (this.f6535b.f9980i) {
            if (this.f6535b.f9981j) {
                return null;
            }
            return this.f6534a.d(this.f6535b.f9977f, this.f6535b.f9978g);
        }
    }
}
