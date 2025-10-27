package io.flutter.embedding.engine.systemchannels;

import i5.k;

/* loaded from: classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    public final i5.k f12517a;

    /* renamed from: b, reason: collision with root package name */
    private final k.c f12518b;

    class a implements k.c {
        a() {
        }

        @Override // i5.k.c
        public void F(i5.j jVar, k.d dVar) {
            dVar.a(null);
        }
    }

    public h(w4.a aVar) {
        a aVar2 = new a();
        this.f12518b = aVar2;
        i5.k kVar = new i5.k(aVar, "flutter/navigation", i5.g.f12312a);
        this.f12517a = kVar;
        kVar.e(aVar2);
    }

    public void a() {
        u4.b.e("NavigationChannel", "Sending message to pop route.");
        this.f12517a.c("popRoute", null);
    }

    public void b(String str) {
        u4.b.e("NavigationChannel", "Sending message to push route '" + str + "'");
        this.f12517a.c("pushRoute", str);
    }

    public void c(String str) {
        u4.b.e("NavigationChannel", "Sending message to set initial route to '" + str + "'");
        this.f12517a.c("setInitialRoute", str);
    }
}
