package t5;

import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class b {

    /* renamed from: t5.b$b, reason: collision with other inner class name */
    public interface InterfaceC0202b {
        void a();

        void b(h hVar);

        h d(i iVar);

        void e(j jVar);

        i f(d dVar);

        void g(i iVar);

        void h(e eVar);

        void i(f fVar);

        void k(g gVar);

        void l(i iVar);

        void m(i iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class c extends i5.r {

        /* renamed from: d, reason: collision with root package name */
        public static final c f16602d = new c();

        private c() {
        }

        @Override // i5.r
        protected Object g(byte b8, ByteBuffer byteBuffer) {
            switch (b8) {
                case -128:
                    return d.a((Map) f(byteBuffer));
                case -127:
                    return e.a((Map) f(byteBuffer));
                case -126:
                    return f.a((Map) f(byteBuffer));
                case -125:
                    return g.a((Map) f(byteBuffer));
                case -124:
                    return h.a((Map) f(byteBuffer));
                case -123:
                    return i.a((Map) f(byteBuffer));
                case -122:
                    return j.a((Map) f(byteBuffer));
                default:
                    return super.g(b8, byteBuffer);
            }
        }

        @Override // i5.r
        protected void p(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
            Map<String, Object> mapD;
            if (obj instanceof d) {
                byteArrayOutputStream.write(128);
                mapD = ((d) obj).l();
            } else if (obj instanceof e) {
                byteArrayOutputStream.write(129);
                mapD = ((e) obj).f();
            } else if (obj instanceof f) {
                byteArrayOutputStream.write(130);
                mapD = ((f) obj).d();
            } else if (obj instanceof g) {
                byteArrayOutputStream.write(131);
                mapD = ((g) obj).f();
            } else if (obj instanceof h) {
                byteArrayOutputStream.write(132);
                mapD = ((h) obj).f();
            } else {
                if (!(obj instanceof i)) {
                    if (!(obj instanceof j)) {
                        super.p(byteArrayOutputStream, obj);
                        return;
                    } else {
                        byteArrayOutputStream.write(134);
                        p(byteArrayOutputStream, ((j) obj).f());
                        return;
                    }
                }
                byteArrayOutputStream.write(133);
                mapD = ((i) obj).d();
            }
            p(byteArrayOutputStream, mapD);
        }
    }

    public static class d {

        /* renamed from: a, reason: collision with root package name */
        private String f16603a;

        /* renamed from: b, reason: collision with root package name */
        private String f16604b;

        /* renamed from: c, reason: collision with root package name */
        private String f16605c;

        /* renamed from: d, reason: collision with root package name */
        private String f16606d;

        /* renamed from: e, reason: collision with root package name */
        private Map<String, String> f16607e;

        private d() {
        }

        static d a(Map<String, Object> map) {
            d dVar = new d();
            dVar.g((String) map.get("asset"));
            dVar.k((String) map.get("uri"));
            dVar.j((String) map.get("packageName"));
            dVar.h((String) map.get("formatHint"));
            dVar.i((Map) map.get("httpHeaders"));
            return dVar;
        }

        public String b() {
            return this.f16603a;
        }

        public String c() {
            return this.f16606d;
        }

        public Map<String, String> d() {
            return this.f16607e;
        }

        public String e() {
            return this.f16605c;
        }

        public String f() {
            return this.f16604b;
        }

        public void g(String str) {
            this.f16603a = str;
        }

        public void h(String str) {
            this.f16606d = str;
        }

        public void i(Map<String, String> map) {
            if (map == null) {
                throw new IllegalStateException("Nonnull field \"httpHeaders\" is null.");
            }
            this.f16607e = map;
        }

        public void j(String str) {
            this.f16605c = str;
        }

        public void k(String str) {
            this.f16604b = str;
        }

        Map<String, Object> l() {
            HashMap map = new HashMap();
            map.put("asset", this.f16603a);
            map.put("uri", this.f16604b);
            map.put("packageName", this.f16605c);
            map.put("formatHint", this.f16606d);
            map.put("httpHeaders", this.f16607e);
            return map;
        }
    }

    public static class e {

        /* renamed from: a, reason: collision with root package name */
        private Long f16608a;

        /* renamed from: b, reason: collision with root package name */
        private Boolean f16609b;

        private e() {
        }

        static e a(Map<String, Object> map) {
            Long lValueOf;
            e eVar = new e();
            Object obj = map.get("textureId");
            if (obj == null) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(obj instanceof Integer ? ((Integer) obj).intValue() : ((Long) obj).longValue());
            }
            eVar.e(lValueOf);
            eVar.d((Boolean) map.get("isLooping"));
            return eVar;
        }

        public Boolean b() {
            return this.f16609b;
        }

        public Long c() {
            return this.f16608a;
        }

        public void d(Boolean bool) {
            if (bool == null) {
                throw new IllegalStateException("Nonnull field \"isLooping\" is null.");
            }
            this.f16609b = bool;
        }

        public void e(Long l8) {
            if (l8 == null) {
                throw new IllegalStateException("Nonnull field \"textureId\" is null.");
            }
            this.f16608a = l8;
        }

        Map<String, Object> f() {
            HashMap map = new HashMap();
            map.put("textureId", this.f16608a);
            map.put("isLooping", this.f16609b);
            return map;
        }
    }

    public static class f {

        /* renamed from: a, reason: collision with root package name */
        private Boolean f16610a;

        private f() {
        }

        static f a(Map<String, Object> map) {
            f fVar = new f();
            fVar.c((Boolean) map.get("mixWithOthers"));
            return fVar;
        }

        public Boolean b() {
            return this.f16610a;
        }

        public void c(Boolean bool) {
            if (bool == null) {
                throw new IllegalStateException("Nonnull field \"mixWithOthers\" is null.");
            }
            this.f16610a = bool;
        }

        Map<String, Object> d() {
            HashMap map = new HashMap();
            map.put("mixWithOthers", this.f16610a);
            return map;
        }
    }

    public static class g {

        /* renamed from: a, reason: collision with root package name */
        private Long f16611a;

        /* renamed from: b, reason: collision with root package name */
        private Double f16612b;

        private g() {
        }

        static g a(Map<String, Object> map) {
            Long lValueOf;
            g gVar = new g();
            Object obj = map.get("textureId");
            if (obj == null) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(obj instanceof Integer ? ((Integer) obj).intValue() : ((Long) obj).longValue());
            }
            gVar.e(lValueOf);
            gVar.d((Double) map.get("speed"));
            return gVar;
        }

        public Double b() {
            return this.f16612b;
        }

        public Long c() {
            return this.f16611a;
        }

        public void d(Double d8) {
            if (d8 == null) {
                throw new IllegalStateException("Nonnull field \"speed\" is null.");
            }
            this.f16612b = d8;
        }

        public void e(Long l8) {
            if (l8 == null) {
                throw new IllegalStateException("Nonnull field \"textureId\" is null.");
            }
            this.f16611a = l8;
        }

        Map<String, Object> f() {
            HashMap map = new HashMap();
            map.put("textureId", this.f16611a);
            map.put("speed", this.f16612b);
            return map;
        }
    }

    public static class h {

        /* renamed from: a, reason: collision with root package name */
        private Long f16613a;

        /* renamed from: b, reason: collision with root package name */
        private Long f16614b;

        public static class a {

            /* renamed from: a, reason: collision with root package name */
            private Long f16615a;

            /* renamed from: b, reason: collision with root package name */
            private Long f16616b;

            public h a() {
                h hVar = new h();
                hVar.e(this.f16615a);
                hVar.d(this.f16616b);
                return hVar;
            }

            public a b(Long l8) {
                this.f16616b = l8;
                return this;
            }

            public a c(Long l8) {
                this.f16615a = l8;
                return this;
            }
        }

        private h() {
        }

        static h a(Map<String, Object> map) {
            Long lValueOf;
            h hVar = new h();
            Object obj = map.get("textureId");
            Long lValueOf2 = null;
            if (obj == null) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(obj instanceof Integer ? ((Integer) obj).intValue() : ((Long) obj).longValue());
            }
            hVar.e(lValueOf);
            Object obj2 = map.get("position");
            if (obj2 != null) {
                lValueOf2 = Long.valueOf(obj2 instanceof Integer ? ((Integer) obj2).intValue() : ((Long) obj2).longValue());
            }
            hVar.d(lValueOf2);
            return hVar;
        }

        public Long b() {
            return this.f16614b;
        }

        public Long c() {
            return this.f16613a;
        }

        public void d(Long l8) {
            if (l8 == null) {
                throw new IllegalStateException("Nonnull field \"position\" is null.");
            }
            this.f16614b = l8;
        }

        public void e(Long l8) {
            if (l8 == null) {
                throw new IllegalStateException("Nonnull field \"textureId\" is null.");
            }
            this.f16613a = l8;
        }

        Map<String, Object> f() {
            HashMap map = new HashMap();
            map.put("textureId", this.f16613a);
            map.put("position", this.f16614b);
            return map;
        }
    }

    public static class i {

        /* renamed from: a, reason: collision with root package name */
        private Long f16617a;

        public static class a {

            /* renamed from: a, reason: collision with root package name */
            private Long f16618a;

            public i a() {
                i iVar = new i();
                iVar.c(this.f16618a);
                return iVar;
            }

            public a b(Long l8) {
                this.f16618a = l8;
                return this;
            }
        }

        private i() {
        }

        static i a(Map<String, Object> map) {
            Long lValueOf;
            i iVar = new i();
            Object obj = map.get("textureId");
            if (obj == null) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(obj instanceof Integer ? ((Integer) obj).intValue() : ((Long) obj).longValue());
            }
            iVar.c(lValueOf);
            return iVar;
        }

        public Long b() {
            return this.f16617a;
        }

        public void c(Long l8) {
            if (l8 == null) {
                throw new IllegalStateException("Nonnull field \"textureId\" is null.");
            }
            this.f16617a = l8;
        }

        Map<String, Object> d() {
            HashMap map = new HashMap();
            map.put("textureId", this.f16617a);
            return map;
        }
    }

    public static class j {

        /* renamed from: a, reason: collision with root package name */
        private Long f16619a;

        /* renamed from: b, reason: collision with root package name */
        private Double f16620b;

        private j() {
        }

        static j a(Map<String, Object> map) {
            Long lValueOf;
            j jVar = new j();
            Object obj = map.get("textureId");
            if (obj == null) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(obj instanceof Integer ? ((Integer) obj).intValue() : ((Long) obj).longValue());
            }
            jVar.d(lValueOf);
            jVar.e((Double) map.get("volume"));
            return jVar;
        }

        public Long b() {
            return this.f16619a;
        }

        public Double c() {
            return this.f16620b;
        }

        public void d(Long l8) {
            if (l8 == null) {
                throw new IllegalStateException("Nonnull field \"textureId\" is null.");
            }
            this.f16619a = l8;
        }

        public void e(Double d8) {
            if (d8 == null) {
                throw new IllegalStateException("Nonnull field \"volume\" is null.");
            }
            this.f16620b = d8;
        }

        Map<String, Object> f() {
            HashMap map = new HashMap();
            map.put("textureId", this.f16619a);
            map.put("volume", this.f16620b);
            return map;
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
