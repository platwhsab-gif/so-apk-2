package com.google.android.gms.iid;

import android.content.Intent;

/* loaded from: classes.dex */
final class f implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ Intent f6404g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ Intent f6405h;

    /* renamed from: i, reason: collision with root package name */
    private final /* synthetic */ zze f6406i;

    f(zze zzeVar, Intent intent, Intent intent2) {
        this.f6406i = zzeVar;
        this.f6404g = intent;
        this.f6405h = intent2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f6406i.handleIntent(this.f6404g);
        this.f6406i.b(this.f6405h);
    }
}
