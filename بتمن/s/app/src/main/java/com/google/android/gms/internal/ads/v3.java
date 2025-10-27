package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class v3 extends Thread {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ String f7223g;

    v3(u3 u3Var, String str) {
        this.f7223g = str;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        new zzanf().a(this.f7223g);
    }
}
