package io.flutter.plugins.webviewflutter;

import android.os.Handler;
import android.os.Looper;
import android.webkit.JavascriptInterface;
import io.flutter.plugins.webviewflutter.k;

/* loaded from: classes.dex */
public class m2 implements p2 {

    /* renamed from: g, reason: collision with root package name */
    private final Handler f12836g;

    /* renamed from: h, reason: collision with root package name */
    final String f12837h;

    /* renamed from: i, reason: collision with root package name */
    private n2 f12838i;

    public m2(n2 n2Var, String str, Handler handler) {
        this.f12838i = n2Var;
        this.f12837h = str;
        this.f12836g = handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void e(Void r02) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(String str) {
        n2 n2Var = this.f12838i;
        if (n2Var != null) {
            n2Var.j(this, str, new k.j.a() { // from class: io.flutter.plugins.webviewflutter.j2
                @Override // io.flutter.plugins.webviewflutter.k.j.a
                public final void a(Object obj) {
                    m2.e((Void) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void g(Void r02) {
    }

    @Override // io.flutter.plugins.webviewflutter.p2
    public void a() {
        n2 n2Var = this.f12838i;
        if (n2Var != null) {
            n2Var.h(this, new k.j.a() { // from class: io.flutter.plugins.webviewflutter.k2
                @Override // io.flutter.plugins.webviewflutter.k.j.a
                public final void a(Object obj) {
                    m2.g((Void) obj);
                }
            });
        }
        this.f12838i = null;
    }

    @JavascriptInterface
    public void postMessage(final String str) {
        Runnable runnable = new Runnable() { // from class: io.flutter.plugins.webviewflutter.l2
            @Override // java.lang.Runnable
            public final void run() {
                this.f12830g.f(str);
            }
        };
        if (this.f12836g.getLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            this.f12836g.post(runnable);
        }
    }
}
