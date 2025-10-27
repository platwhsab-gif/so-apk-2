package io.flutter.plugins.webviewflutter;

import android.webkit.WebStorage;
import io.flutter.plugins.webviewflutter.k;

/* loaded from: classes.dex */
public class w2 implements k.w {

    /* renamed from: a, reason: collision with root package name */
    private final i2 f12910a;

    /* renamed from: b, reason: collision with root package name */
    private final a f12911b;

    public static class a {
        public WebStorage a() {
            return WebStorage.getInstance();
        }
    }

    public w2(i2 i2Var, a aVar) {
        this.f12910a = i2Var;
        this.f12911b = aVar;
    }

    @Override // io.flutter.plugins.webviewflutter.k.w
    public void a(Long l8) {
        this.f12910a.b(this.f12911b.a(), l8.longValue());
    }

    @Override // io.flutter.plugins.webviewflutter.k.w
    public void b(Long l8) {
        ((WebStorage) this.f12910a.h(l8.longValue())).deleteAllData();
    }
}
