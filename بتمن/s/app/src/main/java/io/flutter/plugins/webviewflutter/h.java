package io.flutter.plugins.webviewflutter;

import a5.a;
import android.content.res.AssetManager;
import java.io.IOException;

/* loaded from: classes.dex */
abstract class h {

    /* renamed from: a, reason: collision with root package name */
    final AssetManager f12766a;

    static class a extends h {

        /* renamed from: b, reason: collision with root package name */
        final a.InterfaceC0007a f12767b;

        a(AssetManager assetManager, a.InterfaceC0007a interfaceC0007a) {
            super(assetManager);
            this.f12767b = interfaceC0007a;
        }

        @Override // io.flutter.plugins.webviewflutter.h
        public String a(String str) {
            return this.f12767b.a(str);
        }
    }

    public h(AssetManager assetManager) {
        this.f12766a = assetManager;
    }

    abstract String a(String str);

    public String[] b(String str) throws IOException {
        return this.f12766a.list(str);
    }
}
