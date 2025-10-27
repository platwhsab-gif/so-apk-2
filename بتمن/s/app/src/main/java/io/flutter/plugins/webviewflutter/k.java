package io.flutter.plugins.webviewflutter;

import android.util.Log;
import i5.a;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class k {

    public interface a0 {
        void b(Long l8, Boolean bool);
    }

    public interface b {
        void a(String str, String str2);

        void b(n<Boolean> nVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b0 extends i5.r {

        /* renamed from: d, reason: collision with root package name */
        public static final b0 f12790d = new b0();

        private b0() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class c extends i5.r {

        /* renamed from: d, reason: collision with root package name */
        public static final c f12791d = new c();

        private c() {
        }
    }

    public interface c0 {
        void a(Long l8);

        void b(Long l8, Boolean bool);

        Long c(Long l8);

        void d(Long l8, String str, String str2, String str3);

        void e(Long l8, Long l9);

        void f(Boolean bool);

        void g(Long l8, Long l9);

        void h(Long l8);

        void i(Long l8, String str, Map<String, String> map);

        void j(Long l8, Boolean bool);

        void k(Long l8, String str, n<String> nVar);

        void l(Long l8, Long l9, Long l10);

        void m(Long l8, Long l9);

        Long n(Long l8);

        String o(Long l8);

        void p(Long l8);

        Boolean q(Long l8);

        void r(Long l8, String str, String str2, String str3, String str4, String str5);

        void s(Long l8);

        void t(Long l8, Long l9);

        void u(Long l8, Long l9);

        Boolean v(Long l8);

        String w(Long l8);

        void x(Long l8, String str, byte[] bArr);

        void y(Long l8, Long l9, Long l10);

        void z(Long l8, Long l9);
    }

    public static class d {

        /* renamed from: a, reason: collision with root package name */
        private final i5.c f12792a;

        public interface a<T> {
            void a(T t8);
        }

        public d(i5.c cVar) {
            this.f12792a = cVar;
        }

        static i5.i<Object> d() {
            return e.f12794d;
        }

        public void c(Long l8, final a<Void> aVar) {
            new i5.a(this.f12792a, "dev.flutter.pigeon.DownloadListenerFlutterApi.dispose", d()).d(new ArrayList(Arrays.asList(l8)), new a.e() { // from class: io.flutter.plugins.webviewflutter.o
                @Override // i5.a.e
                public final void a(Object obj) {
                    aVar.a(null);
                }
            });
        }

        public void g(Long l8, String str, String str2, String str3, String str4, Long l9, final a<Void> aVar) {
            new i5.a(this.f12792a, "dev.flutter.pigeon.DownloadListenerFlutterApi.onDownloadStart", d()).d(new ArrayList(Arrays.asList(l8, str, str2, str3, str4, l9)), new a.e() { // from class: io.flutter.plugins.webviewflutter.p
                @Override // i5.a.e
                public final void a(Object obj) {
                    aVar.a(null);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class d0 extends i5.r {

        /* renamed from: d, reason: collision with root package name */
        public static final d0 f12793d = new d0();

        private d0() {
        }
    }

    private static class e extends i5.r {

        /* renamed from: d, reason: collision with root package name */
        public static final e f12794d = new e();

        private e() {
        }
    }

    public interface f {
        void a(Long l8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class g extends i5.r {

        /* renamed from: d, reason: collision with root package name */
        public static final g f12795d = new g();

        private g() {
        }
    }

    public interface h {
        String a(String str);

        List<String> b(String str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class i extends i5.r {

        /* renamed from: d, reason: collision with root package name */
        public static final i f12796d = new i();

        private i() {
        }
    }

    public static class j {

        /* renamed from: a, reason: collision with root package name */
        private final i5.c f12797a;

        public interface a<T> {
            void a(T t8);
        }

        public j(i5.c cVar) {
            this.f12797a = cVar;
        }

        static i5.i<Object> d() {
            return C0141k.f12798d;
        }

        public void c(Long l8, final a<Void> aVar) {
            new i5.a(this.f12797a, "dev.flutter.pigeon.JavaScriptChannelFlutterApi.dispose", d()).d(new ArrayList(Arrays.asList(l8)), new a.e() { // from class: io.flutter.plugins.webviewflutter.x
                @Override // i5.a.e
                public final void a(Object obj) {
                    aVar.a(null);
                }
            });
        }

        public void g(Long l8, String str, final a<Void> aVar) {
            new i5.a(this.f12797a, "dev.flutter.pigeon.JavaScriptChannelFlutterApi.postMessage", d()).d(new ArrayList(Arrays.asList(l8, str)), new a.e() { // from class: io.flutter.plugins.webviewflutter.w
                @Override // i5.a.e
                public final void a(Object obj) {
                    aVar.a(null);
                }
            });
        }
    }

    /* renamed from: io.flutter.plugins.webviewflutter.k$k, reason: collision with other inner class name */
    private static class C0141k extends i5.r {

        /* renamed from: d, reason: collision with root package name */
        public static final C0141k f12798d = new C0141k();

        private C0141k() {
        }
    }

    public interface l {
        void a(Long l8, String str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class m extends i5.r {

        /* renamed from: d, reason: collision with root package name */
        public static final m f12799d = new m();

        private m() {
        }
    }

    public interface n<T> {
        void a(T t8);
    }

    public static class o {

        /* renamed from: a, reason: collision with root package name */
        private final i5.c f12800a;

        public interface a<T> {
            void a(T t8);
        }

        public o(i5.c cVar) {
            this.f12800a = cVar;
        }

        static i5.i<Object> d() {
            return p.f12801d;
        }

        public void c(Long l8, final a<Void> aVar) {
            new i5.a(this.f12800a, "dev.flutter.pigeon.WebChromeClientFlutterApi.dispose", d()).d(new ArrayList(Arrays.asList(l8)), new a.e() { // from class: io.flutter.plugins.webviewflutter.b0
                @Override // i5.a.e
                public final void a(Object obj) {
                    aVar.a(null);
                }
            });
        }

        public void g(Long l8, Long l9, Long l10, final a<Void> aVar) {
            new i5.a(this.f12800a, "dev.flutter.pigeon.WebChromeClientFlutterApi.onProgressChanged", d()).d(new ArrayList(Arrays.asList(l8, l9, l10)), new a.e() { // from class: io.flutter.plugins.webviewflutter.a0
                @Override // i5.a.e
                public final void a(Object obj) {
                    aVar.a(null);
                }
            });
        }
    }

    private static class p extends i5.r {

        /* renamed from: d, reason: collision with root package name */
        public static final p f12801d = new p();

        private p() {
        }
    }

    public interface q {
        void b(Long l8, Long l9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class r extends i5.r {

        /* renamed from: d, reason: collision with root package name */
        public static final r f12802d = new r();

        private r() {
        }
    }

    public static class s {

        /* renamed from: a, reason: collision with root package name */
        private Long f12803a;

        /* renamed from: b, reason: collision with root package name */
        private String f12804b;

        public static final class a {

            /* renamed from: a, reason: collision with root package name */
            private Long f12805a;

            /* renamed from: b, reason: collision with root package name */
            private String f12806b;

            public s a() {
                s sVar = new s();
                sVar.c(this.f12805a);
                sVar.b(this.f12806b);
                return sVar;
            }

            public a b(String str) {
                this.f12806b = str;
                return this;
            }

            public a c(Long l8) {
                this.f12805a = l8;
                return this;
            }
        }

        private s() {
        }

        static s a(Map<String, Object> map) {
            Long lValueOf;
            s sVar = new s();
            Object obj = map.get("errorCode");
            if (obj == null) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(obj instanceof Integer ? ((Integer) obj).intValue() : ((Long) obj).longValue());
            }
            sVar.c(lValueOf);
            sVar.b((String) map.get("description"));
            return sVar;
        }

        public void b(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"description\" is null.");
            }
            this.f12804b = str;
        }

        public void c(Long l8) {
            if (l8 == null) {
                throw new IllegalStateException("Nonnull field \"errorCode\" is null.");
            }
            this.f12803a = l8;
        }

        Map<String, Object> d() {
            HashMap map = new HashMap();
            map.put("errorCode", this.f12803a);
            map.put("description", this.f12804b);
            return map;
        }
    }

    public static class t {

        /* renamed from: a, reason: collision with root package name */
        private String f12807a;

        /* renamed from: b, reason: collision with root package name */
        private Boolean f12808b;

        /* renamed from: c, reason: collision with root package name */
        private Boolean f12809c;

        /* renamed from: d, reason: collision with root package name */
        private Boolean f12810d;

        /* renamed from: e, reason: collision with root package name */
        private String f12811e;

        /* renamed from: f, reason: collision with root package name */
        private Map<String, String> f12812f;

        public static final class a {

            /* renamed from: a, reason: collision with root package name */
            private String f12813a;

            /* renamed from: b, reason: collision with root package name */
            private Boolean f12814b;

            /* renamed from: c, reason: collision with root package name */
            private Boolean f12815c;

            /* renamed from: d, reason: collision with root package name */
            private Boolean f12816d;

            /* renamed from: e, reason: collision with root package name */
            private String f12817e;

            /* renamed from: f, reason: collision with root package name */
            private Map<String, String> f12818f;

            public t a() {
                t tVar = new t();
                tVar.g(this.f12813a);
                tVar.c(this.f12814b);
                tVar.d(this.f12815c);
                tVar.b(this.f12816d);
                tVar.e(this.f12817e);
                tVar.f(this.f12818f);
                return tVar;
            }

            public a b(Boolean bool) {
                this.f12816d = bool;
                return this;
            }

            public a c(Boolean bool) {
                this.f12814b = bool;
                return this;
            }

            public a d(Boolean bool) {
                this.f12815c = bool;
                return this;
            }

            public a e(String str) {
                this.f12817e = str;
                return this;
            }

            public a f(Map<String, String> map) {
                this.f12818f = map;
                return this;
            }

            public a g(String str) {
                this.f12813a = str;
                return this;
            }
        }

        private t() {
        }

        static t a(Map<String, Object> map) {
            t tVar = new t();
            tVar.g((String) map.get("url"));
            tVar.c((Boolean) map.get("isForMainFrame"));
            tVar.d((Boolean) map.get("isRedirect"));
            tVar.b((Boolean) map.get("hasGesture"));
            tVar.e((String) map.get("method"));
            tVar.f((Map) map.get("requestHeaders"));
            return tVar;
        }

        public void b(Boolean bool) {
            if (bool == null) {
                throw new IllegalStateException("Nonnull field \"hasGesture\" is null.");
            }
            this.f12810d = bool;
        }

        public void c(Boolean bool) {
            if (bool == null) {
                throw new IllegalStateException("Nonnull field \"isForMainFrame\" is null.");
            }
            this.f12808b = bool;
        }

        public void d(Boolean bool) {
            this.f12809c = bool;
        }

        public void e(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"method\" is null.");
            }
            this.f12811e = str;
        }

        public void f(Map<String, String> map) {
            if (map == null) {
                throw new IllegalStateException("Nonnull field \"requestHeaders\" is null.");
            }
            this.f12812f = map;
        }

        public void g(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"url\" is null.");
            }
            this.f12807a = str;
        }

        Map<String, Object> h() {
            HashMap map = new HashMap();
            map.put("url", this.f12807a);
            map.put("isForMainFrame", this.f12808b);
            map.put("isRedirect", this.f12809c);
            map.put("hasGesture", this.f12810d);
            map.put("method", this.f12811e);
            map.put("requestHeaders", this.f12812f);
            return map;
        }
    }

    public interface u {
        void a(Long l8);

        void b(Long l8, Long l9);

        void c(Long l8, Boolean bool);

        void d(Long l8, Boolean bool);

        void e(Long l8, Boolean bool);

        void f(Long l8, Boolean bool);

        void g(Long l8, Boolean bool);

        void h(Long l8, Boolean bool);

        void i(Long l8, Boolean bool);

        void j(Long l8, Boolean bool);

        void k(Long l8, Boolean bool);

        void l(Long l8, String str);

        void m(Long l8, Boolean bool);

        void n(Long l8, Boolean bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class v extends i5.r {

        /* renamed from: d, reason: collision with root package name */
        public static final v f12819d = new v();

        private v() {
        }
    }

    public interface w {
        void a(Long l8);

        void b(Long l8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class x extends i5.r {

        /* renamed from: d, reason: collision with root package name */
        public static final x f12820d = new x();

        private x() {
        }
    }

    public static class y {

        /* renamed from: a, reason: collision with root package name */
        private final i5.c f12821a;

        public interface a<T> {
            void a(T t8);
        }

        public y(i5.c cVar) {
            this.f12821a = cVar;
        }

        static i5.i<Object> i() {
            return z.f12822d;
        }

        public void h(Long l8, final a<Void> aVar) {
            new i5.a(this.f12821a, "dev.flutter.pigeon.WebViewClientFlutterApi.dispose", i()).d(new ArrayList(Arrays.asList(l8)), new a.e() { // from class: io.flutter.plugins.webviewflutter.c1
                @Override // i5.a.e
                public final void a(Object obj) {
                    aVar.a(null);
                }
            });
        }

        public void q(Long l8, Long l9, String str, final a<Void> aVar) {
            new i5.a(this.f12821a, "dev.flutter.pigeon.WebViewClientFlutterApi.onPageFinished", i()).d(new ArrayList(Arrays.asList(l8, l9, str)), new a.e() { // from class: io.flutter.plugins.webviewflutter.x0
                @Override // i5.a.e
                public final void a(Object obj) {
                    aVar.a(null);
                }
            });
        }

        public void r(Long l8, Long l9, String str, final a<Void> aVar) {
            new i5.a(this.f12821a, "dev.flutter.pigeon.WebViewClientFlutterApi.onPageStarted", i()).d(new ArrayList(Arrays.asList(l8, l9, str)), new a.e() { // from class: io.flutter.plugins.webviewflutter.a1
                @Override // i5.a.e
                public final void a(Object obj) {
                    aVar.a(null);
                }
            });
        }

        public void s(Long l8, Long l9, Long l10, String str, String str2, final a<Void> aVar) {
            new i5.a(this.f12821a, "dev.flutter.pigeon.WebViewClientFlutterApi.onReceivedError", i()).d(new ArrayList(Arrays.asList(l8, l9, l10, str, str2)), new a.e() { // from class: io.flutter.plugins.webviewflutter.z0
                @Override // i5.a.e
                public final void a(Object obj) {
                    aVar.a(null);
                }
            });
        }

        public void t(Long l8, Long l9, t tVar, s sVar, final a<Void> aVar) {
            new i5.a(this.f12821a, "dev.flutter.pigeon.WebViewClientFlutterApi.onReceivedRequestError", i()).d(new ArrayList(Arrays.asList(l8, l9, tVar, sVar)), new a.e() { // from class: io.flutter.plugins.webviewflutter.b1
                @Override // i5.a.e
                public final void a(Object obj) {
                    aVar.a(null);
                }
            });
        }

        public void u(Long l8, Long l9, t tVar, final a<Void> aVar) {
            new i5.a(this.f12821a, "dev.flutter.pigeon.WebViewClientFlutterApi.requestLoading", i()).d(new ArrayList(Arrays.asList(l8, l9, tVar)), new a.e() { // from class: io.flutter.plugins.webviewflutter.w0
                @Override // i5.a.e
                public final void a(Object obj) {
                    aVar.a(null);
                }
            });
        }

        public void v(Long l8, Long l9, String str, final a<Void> aVar) {
            new i5.a(this.f12821a, "dev.flutter.pigeon.WebViewClientFlutterApi.urlLoading", i()).d(new ArrayList(Arrays.asList(l8, l9, str)), new a.e() { // from class: io.flutter.plugins.webviewflutter.y0
                @Override // i5.a.e
                public final void a(Object obj) {
                    aVar.a(null);
                }
            });
        }
    }

    private static class z extends i5.r {

        /* renamed from: d, reason: collision with root package name */
        public static final z f12822d = new z();

        private z() {
        }

        @Override // i5.r
        protected Object g(byte b8, ByteBuffer byteBuffer) {
            return b8 != -128 ? b8 != -127 ? super.g(b8, byteBuffer) : t.a((Map) f(byteBuffer)) : s.a((Map) f(byteBuffer));
        }

        @Override // i5.r
        protected void p(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
            Map<String, Object> mapH;
            if (obj instanceof s) {
                byteArrayOutputStream.write(128);
                mapH = ((s) obj).d();
            } else if (!(obj instanceof t)) {
                super.p(byteArrayOutputStream, obj);
                return;
            } else {
                byteArrayOutputStream.write(129);
                mapH = ((t) obj).h();
            }
            p(byteArrayOutputStream, mapH);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map<String, Object> b(Throwable th) {
        HashMap map = new HashMap();
        map.put("message", th.toString());
        map.put("code", th.getClass().getSimpleName());
        map.put("details", "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
        return map;
    }
}
