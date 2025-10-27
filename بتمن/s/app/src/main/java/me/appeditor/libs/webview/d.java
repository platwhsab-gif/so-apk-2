package me.appeditor.libs.webview;

import a5.a;
import android.content.Intent;

/* loaded from: classes.dex */
public class d implements a5.a {

    /* renamed from: g, reason: collision with root package name */
    private h7.a f14774g;

    /* renamed from: h, reason: collision with root package name */
    private c f14775h;

    public d(h7.a aVar) {
        this.f14774g = aVar;
    }

    public void a() {
        c cVar = this.f14775h;
        if (cVar != null) {
            cVar.c();
        }
    }

    public void b(int i8, int i9, Intent intent) {
        this.f14775h.d(i8, i9, intent);
    }

    @Override // a5.a
    public void c(a.b bVar) {
        this.f14775h = new c(bVar.b(), null, this.f14774g);
        bVar.e().a("me.appeditor.libs/webview", this.f14775h);
    }

    @Override // a5.a
    public void j(a.b bVar) {
        c cVar = this.f14775h;
        if (cVar != null) {
            cVar.c();
        }
    }
}
