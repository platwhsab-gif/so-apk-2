package t4;

import i5.a;
import i5.i;
import java.util.ArrayList;
import java.util.HashMap;
import t4.a;

/* loaded from: classes.dex */
public final /* synthetic */ class d {
    public static i<Object> c() {
        return a.d.f16596d;
    }

    public static /* synthetic */ void d(a.c cVar, Object obj, a.e eVar) {
        a.b bVar;
        HashMap map = new HashMap();
        try {
            bVar = (a.b) ((ArrayList) obj).get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", a.b(e8));
        }
        if (bVar == null) {
            throw new NullPointerException("msgArg unexpectedly null.");
        }
        cVar.e(bVar);
        map.put("result", null);
        eVar.a(map);
    }

    public static /* synthetic */ void e(a.c cVar, Object obj, a.e eVar) {
        HashMap map = new HashMap();
        try {
            map.put("result", cVar.isEnabled());
        } catch (Error | RuntimeException e8) {
            map.put("error", a.b(e8));
        }
        eVar.a(map);
    }

    public static void f(i5.c cVar, final a.c cVar2) {
        i5.a aVar = new i5.a(cVar, "dev.flutter.pigeon.WakelockApi.toggle", c());
        if (cVar2 != null) {
            aVar.e(new a.d() { // from class: t4.c
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    d.d(cVar2, obj, eVar);
                }
            });
        } else {
            aVar.e(null);
        }
        i5.a aVar2 = new i5.a(cVar, "dev.flutter.pigeon.WakelockApi.isEnabled", c());
        if (cVar2 != null) {
            aVar2.e(new a.d() { // from class: t4.b
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    d.e(cVar2, obj, eVar);
                }
            });
        } else {
            aVar2.e(null);
        }
    }
}
