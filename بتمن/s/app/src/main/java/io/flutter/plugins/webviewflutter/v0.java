package io.flutter.plugins.webviewflutter;

import i5.a;
import io.flutter.plugins.webviewflutter.k;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public final /* synthetic */ class v0 {
    public static i5.i<Object> c() {
        return k.x.f12820d;
    }

    public static /* synthetic */ void d(k.w wVar, Object obj, a.e eVar) {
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
        wVar.a(Long.valueOf(number.longValue()));
        map.put("result", null);
        eVar.a(map);
    }

    public static /* synthetic */ void e(k.w wVar, Object obj, a.e eVar) {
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
        wVar.b(Long.valueOf(number.longValue()));
        map.put("result", null);
        eVar.a(map);
    }

    public static void f(i5.c cVar, final k.w wVar) {
        i5.a aVar = new i5.a(cVar, "dev.flutter.pigeon.WebStorageHostApi.create", c());
        if (wVar != null) {
            aVar.e(new a.d() { // from class: io.flutter.plugins.webviewflutter.u0
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    v0.d(wVar, obj, eVar);
                }
            });
        } else {
            aVar.e(null);
        }
        i5.a aVar2 = new i5.a(cVar, "dev.flutter.pigeon.WebStorageHostApi.deleteAllData", c());
        if (wVar != null) {
            aVar2.e(new a.d() { // from class: io.flutter.plugins.webviewflutter.t0
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    v0.e(wVar, obj, eVar);
                }
            });
        } else {
            aVar2.e(null);
        }
    }
}
