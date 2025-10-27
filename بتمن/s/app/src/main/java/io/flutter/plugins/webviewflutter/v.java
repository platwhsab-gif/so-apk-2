package io.flutter.plugins.webviewflutter;

import i5.a;
import io.flutter.plugins.webviewflutter.k;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public final /* synthetic */ class v {
    public static i5.i<Object> c() {
        return k.i.f12796d;
    }

    public static /* synthetic */ void d(k.h hVar, Object obj, a.e eVar) {
        String str;
        HashMap map = new HashMap();
        try {
            str = (String) ((ArrayList) obj).get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", k.b(e8));
        }
        if (str == null) {
            throw new NullPointerException("pathArg unexpectedly null.");
        }
        map.put("result", hVar.b(str));
        eVar.a(map);
    }

    public static /* synthetic */ void e(k.h hVar, Object obj, a.e eVar) {
        String str;
        HashMap map = new HashMap();
        try {
            str = (String) ((ArrayList) obj).get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", k.b(e8));
        }
        if (str == null) {
            throw new NullPointerException("nameArg unexpectedly null.");
        }
        map.put("result", hVar.a(str));
        eVar.a(map);
    }

    public static void f(i5.c cVar, final k.h hVar) {
        i5.a aVar = new i5.a(cVar, "dev.flutter.pigeon.FlutterAssetManagerHostApi.list", c());
        if (hVar != null) {
            aVar.e(new a.d() { // from class: io.flutter.plugins.webviewflutter.u
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    v.d(hVar, obj, eVar);
                }
            });
        } else {
            aVar.e(null);
        }
        i5.a aVar2 = new i5.a(cVar, "dev.flutter.pigeon.FlutterAssetManagerHostApi.getAssetFilePathByName", c());
        if (hVar != null) {
            aVar2.e(new a.d() { // from class: io.flutter.plugins.webviewflutter.t
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    v.e(hVar, obj, eVar);
                }
            });
        } else {
            aVar2.e(null);
        }
    }
}
