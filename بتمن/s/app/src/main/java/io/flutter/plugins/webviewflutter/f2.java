package io.flutter.plugins.webviewflutter;

import i5.a;
import io.flutter.plugins.webviewflutter.k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class f2 {

    class a implements k.n<String> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Map f12754a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ a.e f12755b;

        a(Map map, a.e eVar) {
            this.f12754a = map;
            this.f12755b = eVar;
        }

        @Override // io.flutter.plugins.webviewflutter.k.n
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(String str) {
            this.f12754a.put("result", str);
            this.f12755b.a(this.f12754a);
        }
    }

    public static i5.i<Object> A() {
        return k.d0.f12793d;
    }

    public static /* synthetic */ void B(k.c0 c0Var, Object obj, a.e eVar) {
        ArrayList arrayList;
        Number number;
        HashMap map = new HashMap();
        try {
            arrayList = (ArrayList) obj;
            number = (Number) arrayList.get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", k.b(e8));
        }
        if (number == null) {
            throw new NullPointerException("instanceIdArg unexpectedly null.");
        }
        Boolean bool = (Boolean) arrayList.get(1);
        if (bool == null) {
            throw new NullPointerException("useHybridCompositionArg unexpectedly null.");
        }
        c0Var.b(Long.valueOf(number.longValue()), bool);
        map.put("result", null);
        eVar.a(map);
    }

    public static /* synthetic */ void C(k.c0 c0Var, Object obj, a.e eVar) {
        Number number;
        HashMap map = new HashMap();
        try {
            number = (Number) ((ArrayList) obj).get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", k.b(e8));
        }
        if (number == null) {
            throw new NullPointerException("instanceIdArg unexpectedly null.");
        }
        c0Var.a(Long.valueOf(number.longValue()));
        map.put("result", null);
        eVar.a(map);
    }

    public static /* synthetic */ void D(k.c0 c0Var, Object obj, a.e eVar) {
        Number number;
        HashMap map = new HashMap();
        try {
            number = (Number) ((ArrayList) obj).get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", k.b(e8));
        }
        if (number == null) {
            throw new NullPointerException("instanceIdArg unexpectedly null.");
        }
        c0Var.h(Long.valueOf(number.longValue()));
        map.put("result", null);
        eVar.a(map);
    }

    public static /* synthetic */ void E(k.c0 c0Var, Object obj, a.e eVar) {
        Number number;
        HashMap map = new HashMap();
        try {
            number = (Number) ((ArrayList) obj).get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", k.b(e8));
        }
        if (number == null) {
            throw new NullPointerException("instanceIdArg unexpectedly null.");
        }
        c0Var.p(Long.valueOf(number.longValue()));
        map.put("result", null);
        eVar.a(map);
    }

    public static /* synthetic */ void F(k.c0 c0Var, Object obj, a.e eVar) {
        ArrayList arrayList;
        Number number;
        HashMap map = new HashMap();
        try {
            arrayList = (ArrayList) obj;
            number = (Number) arrayList.get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", k.b(e8));
        }
        if (number == null) {
            throw new NullPointerException("instanceIdArg unexpectedly null.");
        }
        Boolean bool = (Boolean) arrayList.get(1);
        if (bool == null) {
            throw new NullPointerException("includeDiskFilesArg unexpectedly null.");
        }
        c0Var.j(Long.valueOf(number.longValue()), bool);
        map.put("result", null);
        eVar.a(map);
    }

    public static /* synthetic */ void G(k.c0 c0Var, Object obj, a.e eVar) {
        HashMap map = new HashMap();
        try {
            ArrayList arrayList = (ArrayList) obj;
            Number number = (Number) arrayList.get(0);
            if (number == null) {
                throw new NullPointerException("instanceIdArg unexpectedly null.");
            }
            String str = (String) arrayList.get(1);
            if (str == null) {
                throw new NullPointerException("javascriptStringArg unexpectedly null.");
            }
            c0Var.k(Long.valueOf(number.longValue()), str, new a(map, eVar));
        } catch (Error | RuntimeException e8) {
            map.put("error", k.b(e8));
            eVar.a(map);
        }
    }

    public static /* synthetic */ void H(k.c0 c0Var, Object obj, a.e eVar) {
        Number number;
        HashMap map = new HashMap();
        try {
            number = (Number) ((ArrayList) obj).get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", k.b(e8));
        }
        if (number == null) {
            throw new NullPointerException("instanceIdArg unexpectedly null.");
        }
        map.put("result", c0Var.o(Long.valueOf(number.longValue())));
        eVar.a(map);
    }

    public static /* synthetic */ void I(k.c0 c0Var, Object obj, a.e eVar) {
        ArrayList arrayList;
        Number number;
        HashMap map = new HashMap();
        try {
            arrayList = (ArrayList) obj;
            number = (Number) arrayList.get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", k.b(e8));
        }
        if (number == null) {
            throw new NullPointerException("instanceIdArg unexpectedly null.");
        }
        Number number2 = (Number) arrayList.get(1);
        if (number2 == null) {
            throw new NullPointerException("xArg unexpectedly null.");
        }
        Number number3 = (Number) arrayList.get(2);
        if (number3 == null) {
            throw new NullPointerException("yArg unexpectedly null.");
        }
        c0Var.l(Long.valueOf(number.longValue()), Long.valueOf(number2.longValue()), Long.valueOf(number3.longValue()));
        map.put("result", null);
        eVar.a(map);
    }

    public static /* synthetic */ void J(k.c0 c0Var, Object obj, a.e eVar) {
        ArrayList arrayList;
        Number number;
        HashMap map = new HashMap();
        try {
            arrayList = (ArrayList) obj;
            number = (Number) arrayList.get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", k.b(e8));
        }
        if (number == null) {
            throw new NullPointerException("instanceIdArg unexpectedly null.");
        }
        Number number2 = (Number) arrayList.get(1);
        if (number2 == null) {
            throw new NullPointerException("xArg unexpectedly null.");
        }
        Number number3 = (Number) arrayList.get(2);
        if (number3 == null) {
            throw new NullPointerException("yArg unexpectedly null.");
        }
        c0Var.y(Long.valueOf(number.longValue()), Long.valueOf(number2.longValue()), Long.valueOf(number3.longValue()));
        map.put("result", null);
        eVar.a(map);
    }

    public static /* synthetic */ void K(k.c0 c0Var, Object obj, a.e eVar) {
        Number number;
        HashMap map = new HashMap();
        try {
            number = (Number) ((ArrayList) obj).get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", k.b(e8));
        }
        if (number == null) {
            throw new NullPointerException("instanceIdArg unexpectedly null.");
        }
        map.put("result", c0Var.c(Long.valueOf(number.longValue())));
        eVar.a(map);
    }

    public static /* synthetic */ void L(k.c0 c0Var, Object obj, a.e eVar) {
        Number number;
        HashMap map = new HashMap();
        try {
            number = (Number) ((ArrayList) obj).get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", k.b(e8));
        }
        if (number == null) {
            throw new NullPointerException("instanceIdArg unexpectedly null.");
        }
        map.put("result", c0Var.n(Long.valueOf(number.longValue())));
        eVar.a(map);
    }

    public static /* synthetic */ void M(k.c0 c0Var, Object obj, a.e eVar) {
        Boolean bool;
        HashMap map = new HashMap();
        try {
            bool = (Boolean) ((ArrayList) obj).get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", k.b(e8));
        }
        if (bool == null) {
            throw new NullPointerException("enabledArg unexpectedly null.");
        }
        c0Var.f(bool);
        map.put("result", null);
        eVar.a(map);
    }

    public static /* synthetic */ void N(k.c0 c0Var, Object obj, a.e eVar) {
        ArrayList arrayList;
        Number number;
        HashMap map = new HashMap();
        try {
            arrayList = (ArrayList) obj;
            number = (Number) arrayList.get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", k.b(e8));
        }
        if (number == null) {
            throw new NullPointerException("instanceIdArg unexpectedly null.");
        }
        String str = (String) arrayList.get(1);
        if (str == null) {
            throw new NullPointerException("dataArg unexpectedly null.");
        }
        c0Var.d(Long.valueOf(number.longValue()), str, (String) arrayList.get(2), (String) arrayList.get(3));
        map.put("result", null);
        eVar.a(map);
    }

    public static /* synthetic */ void O(k.c0 c0Var, Object obj, a.e eVar) {
        ArrayList arrayList;
        Number number;
        HashMap map = new HashMap();
        try {
            arrayList = (ArrayList) obj;
            number = (Number) arrayList.get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", k.b(e8));
        }
        if (number == null) {
            throw new NullPointerException("instanceIdArg unexpectedly null.");
        }
        Number number2 = (Number) arrayList.get(1);
        if (number2 == null) {
            throw new NullPointerException("webViewClientInstanceIdArg unexpectedly null.");
        }
        c0Var.z(Long.valueOf(number.longValue()), Long.valueOf(number2.longValue()));
        map.put("result", null);
        eVar.a(map);
    }

    public static /* synthetic */ void P(k.c0 c0Var, Object obj, a.e eVar) {
        ArrayList arrayList;
        Number number;
        HashMap map = new HashMap();
        try {
            arrayList = (ArrayList) obj;
            number = (Number) arrayList.get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", k.b(e8));
        }
        if (number == null) {
            throw new NullPointerException("instanceIdArg unexpectedly null.");
        }
        Number number2 = (Number) arrayList.get(1);
        if (number2 == null) {
            throw new NullPointerException("javaScriptChannelInstanceIdArg unexpectedly null.");
        }
        c0Var.e(Long.valueOf(number.longValue()), Long.valueOf(number2.longValue()));
        map.put("result", null);
        eVar.a(map);
    }

    public static /* synthetic */ void Q(k.c0 c0Var, Object obj, a.e eVar) {
        ArrayList arrayList;
        Number number;
        HashMap map = new HashMap();
        try {
            arrayList = (ArrayList) obj;
            number = (Number) arrayList.get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", k.b(e8));
        }
        if (number == null) {
            throw new NullPointerException("instanceIdArg unexpectedly null.");
        }
        Number number2 = (Number) arrayList.get(1);
        if (number2 == null) {
            throw new NullPointerException("javaScriptChannelInstanceIdArg unexpectedly null.");
        }
        c0Var.m(Long.valueOf(number.longValue()), Long.valueOf(number2.longValue()));
        map.put("result", null);
        eVar.a(map);
    }

    public static /* synthetic */ void R(k.c0 c0Var, Object obj, a.e eVar) {
        ArrayList arrayList;
        Number number;
        HashMap map = new HashMap();
        try {
            arrayList = (ArrayList) obj;
            number = (Number) arrayList.get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", k.b(e8));
        }
        if (number == null) {
            throw new NullPointerException("instanceIdArg unexpectedly null.");
        }
        Number number2 = (Number) arrayList.get(1);
        c0Var.u(Long.valueOf(number.longValue()), number2 == null ? null : Long.valueOf(number2.longValue()));
        map.put("result", null);
        eVar.a(map);
    }

    public static /* synthetic */ void S(k.c0 c0Var, Object obj, a.e eVar) {
        ArrayList arrayList;
        Number number;
        HashMap map = new HashMap();
        try {
            arrayList = (ArrayList) obj;
            number = (Number) arrayList.get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", k.b(e8));
        }
        if (number == null) {
            throw new NullPointerException("instanceIdArg unexpectedly null.");
        }
        Number number2 = (Number) arrayList.get(1);
        c0Var.g(Long.valueOf(number.longValue()), number2 == null ? null : Long.valueOf(number2.longValue()));
        map.put("result", null);
        eVar.a(map);
    }

    public static /* synthetic */ void T(k.c0 c0Var, Object obj, a.e eVar) {
        ArrayList arrayList;
        Number number;
        HashMap map = new HashMap();
        try {
            arrayList = (ArrayList) obj;
            number = (Number) arrayList.get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", k.b(e8));
        }
        if (number == null) {
            throw new NullPointerException("instanceIdArg unexpectedly null.");
        }
        Number number2 = (Number) arrayList.get(1);
        if (number2 == null) {
            throw new NullPointerException("colorArg unexpectedly null.");
        }
        c0Var.t(Long.valueOf(number.longValue()), Long.valueOf(number2.longValue()));
        map.put("result", null);
        eVar.a(map);
    }

    public static /* synthetic */ void U(k.c0 c0Var, Object obj, a.e eVar) {
        ArrayList arrayList;
        Number number;
        HashMap map = new HashMap();
        try {
            arrayList = (ArrayList) obj;
            number = (Number) arrayList.get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", k.b(e8));
        }
        if (number == null) {
            throw new NullPointerException("instanceIdArg unexpectedly null.");
        }
        String str = (String) arrayList.get(1);
        String str2 = (String) arrayList.get(2);
        if (str2 == null) {
            throw new NullPointerException("dataArg unexpectedly null.");
        }
        c0Var.r(Long.valueOf(number.longValue()), str, str2, (String) arrayList.get(3), (String) arrayList.get(4), (String) arrayList.get(5));
        map.put("result", null);
        eVar.a(map);
    }

    public static /* synthetic */ void V(k.c0 c0Var, Object obj, a.e eVar) {
        ArrayList arrayList;
        Number number;
        HashMap map = new HashMap();
        try {
            arrayList = (ArrayList) obj;
            number = (Number) arrayList.get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", k.b(e8));
        }
        if (number == null) {
            throw new NullPointerException("instanceIdArg unexpectedly null.");
        }
        String str = (String) arrayList.get(1);
        if (str == null) {
            throw new NullPointerException("urlArg unexpectedly null.");
        }
        Map<String, String> map2 = (Map) arrayList.get(2);
        if (map2 == null) {
            throw new NullPointerException("headersArg unexpectedly null.");
        }
        c0Var.i(Long.valueOf(number.longValue()), str, map2);
        map.put("result", null);
        eVar.a(map);
    }

    public static /* synthetic */ void W(k.c0 c0Var, Object obj, a.e eVar) {
        ArrayList arrayList;
        Number number;
        HashMap map = new HashMap();
        try {
            arrayList = (ArrayList) obj;
            number = (Number) arrayList.get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", k.b(e8));
        }
        if (number == null) {
            throw new NullPointerException("instanceIdArg unexpectedly null.");
        }
        String str = (String) arrayList.get(1);
        if (str == null) {
            throw new NullPointerException("urlArg unexpectedly null.");
        }
        byte[] bArr = (byte[]) arrayList.get(2);
        if (bArr == null) {
            throw new NullPointerException("dataArg unexpectedly null.");
        }
        c0Var.x(Long.valueOf(number.longValue()), str, bArr);
        map.put("result", null);
        eVar.a(map);
    }

    public static /* synthetic */ void X(k.c0 c0Var, Object obj, a.e eVar) {
        Number number;
        HashMap map = new HashMap();
        try {
            number = (Number) ((ArrayList) obj).get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", k.b(e8));
        }
        if (number == null) {
            throw new NullPointerException("instanceIdArg unexpectedly null.");
        }
        map.put("result", c0Var.w(Long.valueOf(number.longValue())));
        eVar.a(map);
    }

    public static /* synthetic */ void Y(k.c0 c0Var, Object obj, a.e eVar) {
        Number number;
        HashMap map = new HashMap();
        try {
            number = (Number) ((ArrayList) obj).get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", k.b(e8));
        }
        if (number == null) {
            throw new NullPointerException("instanceIdArg unexpectedly null.");
        }
        map.put("result", c0Var.v(Long.valueOf(number.longValue())));
        eVar.a(map);
    }

    public static /* synthetic */ void Z(k.c0 c0Var, Object obj, a.e eVar) {
        Number number;
        HashMap map = new HashMap();
        try {
            number = (Number) ((ArrayList) obj).get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", k.b(e8));
        }
        if (number == null) {
            throw new NullPointerException("instanceIdArg unexpectedly null.");
        }
        map.put("result", c0Var.q(Long.valueOf(number.longValue())));
        eVar.a(map);
    }

    public static /* synthetic */ void a0(k.c0 c0Var, Object obj, a.e eVar) {
        Number number;
        HashMap map = new HashMap();
        try {
            number = (Number) ((ArrayList) obj).get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", k.b(e8));
        }
        if (number == null) {
            throw new NullPointerException("instanceIdArg unexpectedly null.");
        }
        c0Var.s(Long.valueOf(number.longValue()));
        map.put("result", null);
        eVar.a(map);
    }

    public static void b0(i5.c cVar, final k.c0 c0Var) {
        i5.a aVar = new i5.a(cVar, "dev.flutter.pigeon.WebViewHostApi.create", A());
        if (c0Var != null) {
            aVar.e(new a.d() { // from class: io.flutter.plugins.webviewflutter.w1
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    f2.B(c0Var, obj, eVar);
                }
            });
        } else {
            aVar.e(null);
        }
        i5.a aVar2 = new i5.a(cVar, "dev.flutter.pigeon.WebViewHostApi.dispose", A());
        if (c0Var != null) {
            aVar2.e(new a.d() { // from class: io.flutter.plugins.webviewflutter.g1
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    f2.C(c0Var, obj, eVar);
                }
            });
        } else {
            aVar2.e(null);
        }
        i5.a aVar3 = new i5.a(cVar, "dev.flutter.pigeon.WebViewHostApi.loadData", A());
        if (c0Var != null) {
            aVar3.e(new a.d() { // from class: io.flutter.plugins.webviewflutter.d2
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    f2.N(c0Var, obj, eVar);
                }
            });
        } else {
            aVar3.e(null);
        }
        i5.a aVar4 = new i5.a(cVar, "dev.flutter.pigeon.WebViewHostApi.loadDataWithBaseUrl", A());
        if (c0Var != null) {
            aVar4.e(new a.d() { // from class: io.flutter.plugins.webviewflutter.e2
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    f2.U(c0Var, obj, eVar);
                }
            });
        } else {
            aVar4.e(null);
        }
        i5.a aVar5 = new i5.a(cVar, "dev.flutter.pigeon.WebViewHostApi.loadUrl", A());
        if (c0Var != null) {
            aVar5.e(new a.d() { // from class: io.flutter.plugins.webviewflutter.s1
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    f2.V(c0Var, obj, eVar);
                }
            });
        } else {
            aVar5.e(null);
        }
        i5.a aVar6 = new i5.a(cVar, "dev.flutter.pigeon.WebViewHostApi.postUrl", A());
        if (c0Var != null) {
            aVar6.e(new a.d() { // from class: io.flutter.plugins.webviewflutter.v1
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    f2.W(c0Var, obj, eVar);
                }
            });
        } else {
            aVar6.e(null);
        }
        i5.a aVar7 = new i5.a(cVar, "dev.flutter.pigeon.WebViewHostApi.getUrl", A());
        if (c0Var != null) {
            aVar7.e(new a.d() { // from class: io.flutter.plugins.webviewflutter.m1
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    f2.X(c0Var, obj, eVar);
                }
            });
        } else {
            aVar7.e(null);
        }
        i5.a aVar8 = new i5.a(cVar, "dev.flutter.pigeon.WebViewHostApi.canGoBack", A());
        if (c0Var != null) {
            aVar8.e(new a.d() { // from class: io.flutter.plugins.webviewflutter.q1
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    f2.Y(c0Var, obj, eVar);
                }
            });
        } else {
            aVar8.e(null);
        }
        i5.a aVar9 = new i5.a(cVar, "dev.flutter.pigeon.WebViewHostApi.canGoForward", A());
        if (c0Var != null) {
            aVar9.e(new a.d() { // from class: io.flutter.plugins.webviewflutter.l1
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    f2.Z(c0Var, obj, eVar);
                }
            });
        } else {
            aVar9.e(null);
        }
        i5.a aVar10 = new i5.a(cVar, "dev.flutter.pigeon.WebViewHostApi.goBack", A());
        if (c0Var != null) {
            aVar10.e(new a.d() { // from class: io.flutter.plugins.webviewflutter.y1
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    f2.a0(c0Var, obj, eVar);
                }
            });
        } else {
            aVar10.e(null);
        }
        i5.a aVar11 = new i5.a(cVar, "dev.flutter.pigeon.WebViewHostApi.goForward", A());
        if (c0Var != null) {
            aVar11.e(new a.d() { // from class: io.flutter.plugins.webviewflutter.o1
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    f2.D(c0Var, obj, eVar);
                }
            });
        } else {
            aVar11.e(null);
        }
        i5.a aVar12 = new i5.a(cVar, "dev.flutter.pigeon.WebViewHostApi.reload", A());
        if (c0Var != null) {
            aVar12.e(new a.d() { // from class: io.flutter.plugins.webviewflutter.j1
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    f2.E(c0Var, obj, eVar);
                }
            });
        } else {
            aVar12.e(null);
        }
        i5.a aVar13 = new i5.a(cVar, "dev.flutter.pigeon.WebViewHostApi.clearCache", A());
        if (c0Var != null) {
            aVar13.e(new a.d() { // from class: io.flutter.plugins.webviewflutter.h1
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    f2.F(c0Var, obj, eVar);
                }
            });
        } else {
            aVar13.e(null);
        }
        i5.a aVar14 = new i5.a(cVar, "dev.flutter.pigeon.WebViewHostApi.evaluateJavascript", A());
        if (c0Var != null) {
            aVar14.e(new a.d() { // from class: io.flutter.plugins.webviewflutter.k1
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    f2.G(c0Var, obj, eVar);
                }
            });
        } else {
            aVar14.e(null);
        }
        i5.a aVar15 = new i5.a(cVar, "dev.flutter.pigeon.WebViewHostApi.getTitle", A());
        if (c0Var != null) {
            aVar15.e(new a.d() { // from class: io.flutter.plugins.webviewflutter.x1
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    f2.H(c0Var, obj, eVar);
                }
            });
        } else {
            aVar15.e(null);
        }
        i5.a aVar16 = new i5.a(cVar, "dev.flutter.pigeon.WebViewHostApi.scrollTo", A());
        if (c0Var != null) {
            aVar16.e(new a.d() { // from class: io.flutter.plugins.webviewflutter.f1
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    f2.I(c0Var, obj, eVar);
                }
            });
        } else {
            aVar16.e(null);
        }
        i5.a aVar17 = new i5.a(cVar, "dev.flutter.pigeon.WebViewHostApi.scrollBy", A());
        if (c0Var != null) {
            aVar17.e(new a.d() { // from class: io.flutter.plugins.webviewflutter.a2
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    f2.J(c0Var, obj, eVar);
                }
            });
        } else {
            aVar17.e(null);
        }
        i5.a aVar18 = new i5.a(cVar, "dev.flutter.pigeon.WebViewHostApi.getScrollX", A());
        if (c0Var != null) {
            aVar18.e(new a.d() { // from class: io.flutter.plugins.webviewflutter.t1
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    f2.K(c0Var, obj, eVar);
                }
            });
        } else {
            aVar18.e(null);
        }
        i5.a aVar19 = new i5.a(cVar, "dev.flutter.pigeon.WebViewHostApi.getScrollY", A());
        if (c0Var != null) {
            aVar19.e(new a.d() { // from class: io.flutter.plugins.webviewflutter.c2
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    f2.L(c0Var, obj, eVar);
                }
            });
        } else {
            aVar19.e(null);
        }
        i5.a aVar20 = new i5.a(cVar, "dev.flutter.pigeon.WebViewHostApi.setWebContentsDebuggingEnabled", A());
        if (c0Var != null) {
            aVar20.e(new a.d() { // from class: io.flutter.plugins.webviewflutter.u1
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    f2.M(c0Var, obj, eVar);
                }
            });
        } else {
            aVar20.e(null);
        }
        i5.a aVar21 = new i5.a(cVar, "dev.flutter.pigeon.WebViewHostApi.setWebViewClient", A());
        if (c0Var != null) {
            aVar21.e(new a.d() { // from class: io.flutter.plugins.webviewflutter.b2
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    f2.O(c0Var, obj, eVar);
                }
            });
        } else {
            aVar21.e(null);
        }
        i5.a aVar22 = new i5.a(cVar, "dev.flutter.pigeon.WebViewHostApi.addJavaScriptChannel", A());
        if (c0Var != null) {
            aVar22.e(new a.d() { // from class: io.flutter.plugins.webviewflutter.n1
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    f2.P(c0Var, obj, eVar);
                }
            });
        } else {
            aVar22.e(null);
        }
        i5.a aVar23 = new i5.a(cVar, "dev.flutter.pigeon.WebViewHostApi.removeJavaScriptChannel", A());
        if (c0Var != null) {
            aVar23.e(new a.d() { // from class: io.flutter.plugins.webviewflutter.i1
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    f2.Q(c0Var, obj, eVar);
                }
            });
        } else {
            aVar23.e(null);
        }
        i5.a aVar24 = new i5.a(cVar, "dev.flutter.pigeon.WebViewHostApi.setDownloadListener", A());
        if (c0Var != null) {
            aVar24.e(new a.d() { // from class: io.flutter.plugins.webviewflutter.p1
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    f2.R(c0Var, obj, eVar);
                }
            });
        } else {
            aVar24.e(null);
        }
        i5.a aVar25 = new i5.a(cVar, "dev.flutter.pigeon.WebViewHostApi.setWebChromeClient", A());
        if (c0Var != null) {
            aVar25.e(new a.d() { // from class: io.flutter.plugins.webviewflutter.z1
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    f2.S(c0Var, obj, eVar);
                }
            });
        } else {
            aVar25.e(null);
        }
        i5.a aVar26 = new i5.a(cVar, "dev.flutter.pigeon.WebViewHostApi.setBackgroundColor", A());
        if (c0Var != null) {
            aVar26.e(new a.d() { // from class: io.flutter.plugins.webviewflutter.r1
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    f2.T(c0Var, obj, eVar);
                }
            });
        } else {
            aVar26.e(null);
        }
    }
}
