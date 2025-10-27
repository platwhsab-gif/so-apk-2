package io.flutter.plugins.webviewflutter;

import android.webkit.DownloadListener;
import io.flutter.plugins.webviewflutter.e;
import io.flutter.plugins.webviewflutter.k;

/* loaded from: classes.dex */
public class e implements k.f {

    /* renamed from: a, reason: collision with root package name */
    private final i2 f12744a;

    /* renamed from: b, reason: collision with root package name */
    private final a f12745b;

    /* renamed from: c, reason: collision with root package name */
    private final d f12746c;

    public static class a {
        public b a(d dVar) {
            return new b(dVar);
        }
    }

    public static class b implements DownloadListener, p2 {

        /* renamed from: g, reason: collision with root package name */
        private d f12747g;

        public b(d dVar) {
            this.f12747g = dVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void d(Void r02) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void e(Void r02) {
        }

        @Override // io.flutter.plugins.webviewflutter.p2
        public void a() {
            d dVar = this.f12747g;
            if (dVar != null) {
                dVar.h(this, new k.d.a() { // from class: io.flutter.plugins.webviewflutter.f
                    @Override // io.flutter.plugins.webviewflutter.k.d.a
                    public final void a(Object obj) {
                        e.b.e((Void) obj);
                    }
                });
            }
            this.f12747g = null;
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j8) {
            d dVar = this.f12747g;
            if (dVar != null) {
                dVar.j(this, str, str2, str3, str4, j8, new k.d.a() { // from class: io.flutter.plugins.webviewflutter.g
                    @Override // io.flutter.plugins.webviewflutter.k.d.a
                    public final void a(Object obj) {
                        e.b.d((Void) obj);
                    }
                });
            }
        }
    }

    public e(i2 i2Var, a aVar, d dVar) {
        this.f12744a = i2Var;
        this.f12745b = aVar;
        this.f12746c = dVar;
    }

    @Override // io.flutter.plugins.webviewflutter.k.f
    public void a(Long l8) {
        this.f12744a.b(this.f12745b.a(this.f12746c), l8.longValue());
    }
}
