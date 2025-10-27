package q5;

import i5.a;
import java.util.ArrayList;
import java.util.HashMap;
import q5.h;

/* loaded from: classes.dex */
public final /* synthetic */ class g {
    public static i5.i<Object> g() {
        return h.b.f16160d;
    }

    public static /* synthetic */ void h(h.a aVar, Object obj, a.e eVar) {
        HashMap map = new HashMap();
        try {
            map.put("result", aVar.e());
        } catch (Error | RuntimeException e8) {
            map.put("error", h.b(e8));
        }
        eVar.a(map);
    }

    public static /* synthetic */ void i(h.a aVar, Object obj, a.e eVar) {
        HashMap map = new HashMap();
        try {
            map.put("result", aVar.g());
        } catch (Error | RuntimeException e8) {
            map.put("error", h.b(e8));
        }
        eVar.a(map);
    }

    public static /* synthetic */ void j(h.a aVar, Object obj, a.e eVar) {
        HashMap map = new HashMap();
        try {
            map.put("result", aVar.f());
        } catch (Error | RuntimeException e8) {
            map.put("error", h.b(e8));
        }
        eVar.a(map);
    }

    public static /* synthetic */ void k(h.a aVar, Object obj, a.e eVar) {
        HashMap map = new HashMap();
        try {
            map.put("result", aVar.d());
        } catch (Error | RuntimeException e8) {
            map.put("error", h.b(e8));
        }
        eVar.a(map);
    }

    public static /* synthetic */ void l(h.a aVar, Object obj, a.e eVar) {
        HashMap map = new HashMap();
        try {
            map.put("result", aVar.a());
        } catch (Error | RuntimeException e8) {
            map.put("error", h.b(e8));
        }
        eVar.a(map);
    }

    public static /* synthetic */ void m(h.a aVar, Object obj, a.e eVar) {
        h.c cVar;
        HashMap map = new HashMap();
        try {
            ArrayList arrayList = (ArrayList) obj;
            cVar = arrayList.get(0) == null ? null : h.c.values()[((Integer) arrayList.get(0)).intValue()];
        } catch (Error | RuntimeException e8) {
            map.put("error", h.b(e8));
        }
        if (cVar == null) {
            throw new NullPointerException("directoryArg unexpectedly null.");
        }
        map.put("result", aVar.b(cVar));
        eVar.a(map);
    }

    public static void n(i5.c cVar, final h.a aVar) {
        i5.a aVar2 = new i5.a(cVar, "dev.flutter.pigeon.PathProviderApi.getTemporaryPath", g(), cVar.c());
        if (aVar != null) {
            aVar2.e(new a.d() { // from class: q5.c
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    g.h(aVar, obj, eVar);
                }
            });
        } else {
            aVar2.e(null);
        }
        i5.a aVar3 = new i5.a(cVar, "dev.flutter.pigeon.PathProviderApi.getApplicationSupportPath", g(), cVar.c());
        if (aVar != null) {
            aVar3.e(new a.d() { // from class: q5.f
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    g.i(aVar, obj, eVar);
                }
            });
        } else {
            aVar3.e(null);
        }
        i5.a aVar4 = new i5.a(cVar, "dev.flutter.pigeon.PathProviderApi.getApplicationDocumentsPath", g(), cVar.c());
        if (aVar != null) {
            aVar4.e(new a.d() { // from class: q5.d
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    g.j(aVar, obj, eVar);
                }
            });
        } else {
            aVar4.e(null);
        }
        i5.a aVar5 = new i5.a(cVar, "dev.flutter.pigeon.PathProviderApi.getExternalStoragePath", g(), cVar.c());
        if (aVar != null) {
            aVar5.e(new a.d() { // from class: q5.a
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    g.k(aVar, obj, eVar);
                }
            });
        } else {
            aVar5.e(null);
        }
        i5.a aVar6 = new i5.a(cVar, "dev.flutter.pigeon.PathProviderApi.getExternalCachePaths", g(), cVar.c());
        if (aVar != null) {
            aVar6.e(new a.d() { // from class: q5.e
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    g.l(aVar, obj, eVar);
                }
            });
        } else {
            aVar6.e(null);
        }
        i5.a aVar7 = new i5.a(cVar, "dev.flutter.pigeon.PathProviderApi.getExternalStoragePaths", g(), cVar.c());
        if (aVar != null) {
            aVar7.e(new a.d() { // from class: q5.b
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    g.m(aVar, obj, eVar);
                }
            });
        } else {
            aVar7.e(null);
        }
    }
}
