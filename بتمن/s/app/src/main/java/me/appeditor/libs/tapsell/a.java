package me.appeditor.libs.tapsell;

import a5.a;

/* loaded from: classes.dex */
public class a implements a5.a {

    /* renamed from: g, reason: collision with root package name */
    private h7.a f14725g;

    /* renamed from: h, reason: collision with root package name */
    private b f14726h;

    public a(h7.a aVar) {
        this.f14725g = aVar;
    }

    @Override // a5.a
    public void c(a.b bVar) {
        this.f14726h = new b(bVar.b(), null, this.f14725g);
        bVar.e().a("me.appeditor.libs/tapsellView", this.f14726h);
    }

    @Override // a5.a
    public void j(a.b bVar) {
        b bVar2 = this.f14726h;
        if (bVar2 != null) {
            bVar2.c();
        }
    }
}
