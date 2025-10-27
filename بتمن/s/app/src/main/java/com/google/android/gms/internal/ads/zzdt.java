package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class zzdt implements Callable {

    /* renamed from: a, reason: collision with root package name */
    private final zzcz f8936a;

    /* renamed from: b, reason: collision with root package name */
    private final zzba f8937b;

    public zzdt(zzcz zzczVar, zzba zzbaVar) {
        this.f8936a = zzczVar;
        this.f8937b = zzbaVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.concurrent.Callable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Void call() throws Exception {
        if (this.f8936a.t() != null) {
            this.f8936a.t().get();
        }
        zzba zzbaVarS = this.f8936a.s();
        if (zzbaVarS == null) {
            return null;
        }
        try {
            synchronized (this.f8937b) {
                zzbfi.b(this.f8937b, zzbfi.g(zzbaVarS));
            }
            return null;
        } catch (zzbfh unused) {
            return null;
        }
    }
}
