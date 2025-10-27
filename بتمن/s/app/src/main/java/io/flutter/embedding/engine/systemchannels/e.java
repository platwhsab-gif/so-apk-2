package io.flutter.embedding.engine.systemchannels;

import i5.t;

/* loaded from: classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final i5.a<String> f12508a;

    public e(w4.a aVar) {
        this.f12508a = new i5.a<>(aVar, "flutter/lifecycle", t.f12331b);
    }

    public void a() {
        u4.b.e("LifecycleChannel", "Sending AppLifecycleState.detached message.");
        this.f12508a.c("AppLifecycleState.detached");
    }

    public void b() {
        u4.b.e("LifecycleChannel", "Sending AppLifecycleState.inactive message.");
        this.f12508a.c("AppLifecycleState.inactive");
    }

    public void c() {
        u4.b.e("LifecycleChannel", "Sending AppLifecycleState.paused message.");
        this.f12508a.c("AppLifecycleState.paused");
    }

    public void d() {
        u4.b.e("LifecycleChannel", "Sending AppLifecycleState.resumed message.");
        this.f12508a.c("AppLifecycleState.resumed");
    }
}
