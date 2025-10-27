package io.flutter.embedding.engine.systemchannels;

import i5.k;
import i5.s;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    private final i5.k f12536a;

    /* renamed from: b, reason: collision with root package name */
    private f f12537b;

    /* renamed from: c, reason: collision with root package name */
    private final k.c f12538c;

    class a implements k.c {
        a() {
        }

        private void a(i5.j jVar, k.d dVar) {
            try {
                j.this.f12537b.e(((Integer) jVar.b()).intValue());
                dVar.a(null);
            } catch (IllegalStateException e8) {
                dVar.b("error", j.c(e8), null);
            }
        }

        private void b(i5.j jVar, k.d dVar) {
            Map map = (Map) jVar.b();
            boolean z8 = map.containsKey("hybrid") && ((Boolean) map.get("hybrid")).booleanValue();
            ByteBuffer byteBufferWrap = map.containsKey("params") ? ByteBuffer.wrap((byte[]) map.get("params")) : null;
            try {
                if (z8) {
                    j.this.f12537b.f(new c(((Integer) map.get("id")).intValue(), (String) map.get("viewType"), 0.0d, 0.0d, 0.0d, 0.0d, ((Integer) map.get("direction")).intValue(), byteBufferWrap));
                    dVar.a(null);
                } else {
                    dVar.a(Long.valueOf(j.this.f12537b.d(new c(((Integer) map.get("id")).intValue(), (String) map.get("viewType"), map.containsKey("top") ? ((Double) map.get("top")).doubleValue() : 0.0d, map.containsKey("left") ? ((Double) map.get("left")).doubleValue() : 0.0d, ((Double) map.get("width")).doubleValue(), ((Double) map.get("height")).doubleValue(), ((Integer) map.get("direction")).intValue(), byteBufferWrap))));
                }
            } catch (IllegalStateException e8) {
                dVar.b("error", j.c(e8), null);
            }
        }

        private void c(i5.j jVar, k.d dVar) {
            try {
                j.this.f12537b.h(((Integer) ((Map) jVar.b()).get("id")).intValue());
                dVar.a(null);
            } catch (IllegalStateException e8) {
                dVar.b("error", j.c(e8), null);
            }
        }

        private void d(i5.j jVar, k.d dVar) {
            Map map = (Map) jVar.b();
            try {
                j.this.f12537b.c(((Integer) map.get("id")).intValue(), ((Double) map.get("top")).doubleValue(), ((Double) map.get("left")).doubleValue());
                dVar.a(null);
            } catch (IllegalStateException e8) {
                dVar.b("error", j.c(e8), null);
            }
        }

        private void e(i5.j jVar, k.d dVar) {
            Map map = (Map) jVar.b();
            try {
                if (j.this.f12537b.g(new d(((Integer) map.get("id")).intValue(), ((Double) map.get("width")).doubleValue(), ((Double) map.get("height")).doubleValue())) == null) {
                    dVar.b("error", "Failed to resize the platform view", null);
                } else {
                    HashMap map2 = new HashMap();
                    map2.put("width", Double.valueOf(r1.f12540a));
                    map2.put("height", Double.valueOf(r1.f12541b));
                    dVar.a(map2);
                }
            } catch (IllegalStateException e8) {
                dVar.b("error", j.c(e8), null);
            }
        }

        private void f(i5.j jVar, k.d dVar) {
            Map map = (Map) jVar.b();
            try {
                j.this.f12537b.b(((Integer) map.get("id")).intValue(), ((Integer) map.get("direction")).intValue());
                dVar.a(null);
            } catch (IllegalStateException e8) {
                dVar.b("error", j.c(e8), null);
            }
        }

        private void g(i5.j jVar, k.d dVar) {
            try {
                j.this.f12537b.a(((Boolean) jVar.b()).booleanValue());
                dVar.a(null);
            } catch (IllegalStateException e8) {
                dVar.b("error", j.c(e8), null);
            }
        }

        private void h(i5.j jVar, k.d dVar) {
            k.d dVar2;
            List list = (List) jVar.b();
            try {
                j.this.f12537b.i(new e(((Integer) list.get(0)).intValue(), (Number) list.get(1), (Number) list.get(2), ((Integer) list.get(3)).intValue(), ((Integer) list.get(4)).intValue(), list.get(5), list.get(6), ((Integer) list.get(7)).intValue(), ((Integer) list.get(8)).intValue(), (float) ((Double) list.get(9)).doubleValue(), (float) ((Double) list.get(10)).doubleValue(), ((Integer) list.get(11)).intValue(), ((Integer) list.get(12)).intValue(), ((Integer) list.get(13)).intValue(), ((Integer) list.get(14)).intValue(), ((Number) list.get(15)).longValue()));
                dVar2 = dVar;
                try {
                    dVar2.a(null);
                } catch (IllegalStateException e8) {
                    e = e8;
                    dVar2.b("error", j.c(e), null);
                }
            } catch (IllegalStateException e9) {
                e = e9;
                dVar2 = dVar;
            }
        }

        @Override // i5.k.c
        public void F(i5.j jVar, k.d dVar) {
            if (j.this.f12537b == null) {
            }
            u4.b.e("PlatformViewsChannel", "Received '" + jVar.f12313a + "' message.");
            String str = jVar.f12313a;
            str.hashCode();
            switch (str) {
                case "create":
                    b(jVar, dVar);
                    break;
                case "offset":
                    d(jVar, dVar);
                    break;
                case "resize":
                    e(jVar, dVar);
                    break;
                case "clearFocus":
                    a(jVar, dVar);
                    break;
                case "synchronizeToNativeViewHierarchy":
                    g(jVar, dVar);
                    break;
                case "touch":
                    h(jVar, dVar);
                    break;
                case "setDirection":
                    f(jVar, dVar);
                    break;
                case "dispose":
                    c(jVar, dVar);
                    break;
                default:
                    dVar.c();
                    break;
            }
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f12540a;

        /* renamed from: b, reason: collision with root package name */
        public final int f12541b;

        public b(int i8, int i9) {
            this.f12540a = i8;
            this.f12541b = i9;
        }
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        public final int f12542a;

        /* renamed from: b, reason: collision with root package name */
        public final String f12543b;

        /* renamed from: c, reason: collision with root package name */
        public final double f12544c;

        /* renamed from: d, reason: collision with root package name */
        public final double f12545d;

        /* renamed from: e, reason: collision with root package name */
        public final double f12546e;

        /* renamed from: f, reason: collision with root package name */
        public final double f12547f;

        /* renamed from: g, reason: collision with root package name */
        public final int f12548g;

        /* renamed from: h, reason: collision with root package name */
        public final ByteBuffer f12549h;

        public c(int i8, String str, double d8, double d9, double d10, double d11, int i9, ByteBuffer byteBuffer) {
            this.f12542a = i8;
            this.f12543b = str;
            this.f12546e = d8;
            this.f12547f = d9;
            this.f12544c = d10;
            this.f12545d = d11;
            this.f12548g = i9;
            this.f12549h = byteBuffer;
        }
    }

    public static class d {

        /* renamed from: a, reason: collision with root package name */
        public final int f12550a;

        /* renamed from: b, reason: collision with root package name */
        public final double f12551b;

        /* renamed from: c, reason: collision with root package name */
        public final double f12552c;

        public d(int i8, double d8, double d9) {
            this.f12550a = i8;
            this.f12551b = d8;
            this.f12552c = d9;
        }
    }

    public static class e {

        /* renamed from: a, reason: collision with root package name */
        public final int f12553a;

        /* renamed from: b, reason: collision with root package name */
        public final Number f12554b;

        /* renamed from: c, reason: collision with root package name */
        public final Number f12555c;

        /* renamed from: d, reason: collision with root package name */
        public final int f12556d;

        /* renamed from: e, reason: collision with root package name */
        public final int f12557e;

        /* renamed from: f, reason: collision with root package name */
        public final Object f12558f;

        /* renamed from: g, reason: collision with root package name */
        public final Object f12559g;

        /* renamed from: h, reason: collision with root package name */
        public final int f12560h;

        /* renamed from: i, reason: collision with root package name */
        public final int f12561i;

        /* renamed from: j, reason: collision with root package name */
        public final float f12562j;

        /* renamed from: k, reason: collision with root package name */
        public final float f12563k;

        /* renamed from: l, reason: collision with root package name */
        public final int f12564l;

        /* renamed from: m, reason: collision with root package name */
        public final int f12565m;

        /* renamed from: n, reason: collision with root package name */
        public final int f12566n;

        /* renamed from: o, reason: collision with root package name */
        public final int f12567o;

        /* renamed from: p, reason: collision with root package name */
        public final long f12568p;

        public e(int i8, Number number, Number number2, int i9, int i10, Object obj, Object obj2, int i11, int i12, float f8, float f9, int i13, int i14, int i15, int i16, long j8) {
            this.f12553a = i8;
            this.f12554b = number;
            this.f12555c = number2;
            this.f12556d = i9;
            this.f12557e = i10;
            this.f12558f = obj;
            this.f12559g = obj2;
            this.f12560h = i11;
            this.f12561i = i12;
            this.f12562j = f8;
            this.f12563k = f9;
            this.f12564l = i13;
            this.f12565m = i14;
            this.f12566n = i15;
            this.f12567o = i16;
            this.f12568p = j8;
        }
    }

    public interface f {
        void a(boolean z8);

        void b(int i8, int i9);

        void c(int i8, double d8, double d9);

        long d(c cVar);

        void e(int i8);

        void f(c cVar);

        b g(d dVar);

        void h(int i8);

        void i(e eVar);
    }

    public j(w4.a aVar) {
        a aVar2 = new a();
        this.f12538c = aVar2;
        i5.k kVar = new i5.k(aVar, "flutter/platform_views", s.f12328b);
        this.f12536a = kVar;
        kVar.e(aVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String c(Exception exc) {
        StringWriter stringWriter = new StringWriter();
        exc.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    public void d(int i8) {
        i5.k kVar = this.f12536a;
        if (kVar == null) {
            return;
        }
        kVar.c("viewFocused", Integer.valueOf(i8));
    }

    public void e(f fVar) {
        this.f12537b = fVar;
    }
}
