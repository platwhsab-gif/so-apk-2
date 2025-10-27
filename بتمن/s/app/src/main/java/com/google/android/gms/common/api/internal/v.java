package com.google.android.gms.common.api.internal;

/* loaded from: classes.dex */
final class v implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ int f5738g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ zabq f5739h;

    v(zabq zabqVar, int i8) {
        this.f5739h = zabqVar;
        this.f5738g = i8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f5739h.h(this.f5738g);
    }
}
