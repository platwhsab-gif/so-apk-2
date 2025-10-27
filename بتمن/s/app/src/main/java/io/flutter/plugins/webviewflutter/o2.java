package io.flutter.plugins.webviewflutter;

import android.os.Handler;
import io.flutter.plugins.webviewflutter.k;

/* loaded from: classes.dex */
public class o2 implements k.l {

    /* renamed from: a, reason: collision with root package name */
    private final i2 f12849a;

    /* renamed from: b, reason: collision with root package name */
    private final a f12850b;

    /* renamed from: c, reason: collision with root package name */
    private final n2 f12851c;

    /* renamed from: d, reason: collision with root package name */
    private Handler f12852d;

    public static class a {
        public m2 a(n2 n2Var, String str, Handler handler) {
            return new m2(n2Var, str, handler);
        }
    }

    public o2(i2 i2Var, a aVar, n2 n2Var, Handler handler) {
        this.f12849a = i2Var;
        this.f12850b = aVar;
        this.f12851c = n2Var;
        this.f12852d = handler;
    }

    @Override // io.flutter.plugins.webviewflutter.k.l
    public void a(Long l8, String str) {
        this.f12849a.b(this.f12850b.a(this.f12851c, str, this.f12852d), l8.longValue());
    }

    public void b(Handler handler) {
        this.f12852d = handler;
    }
}
