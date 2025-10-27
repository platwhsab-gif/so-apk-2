package io.flutter.plugins.webviewflutter;

import i5.a;
import io.flutter.plugins.webviewflutter.k;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public final /* synthetic */ class z {
    public static i5.i<Object> b() {
        return k.m.f12799d;
    }

    public static /* synthetic */ void c(k.l lVar, Object obj, a.e eVar) {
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
            throw new NullPointerException("channelNameArg unexpectedly null.");
        }
        lVar.a(Long.valueOf(number.longValue()), str);
        map.put("result", null);
        eVar.a(map);
    }

    public static void d(i5.c cVar, final k.l lVar) {
        new i5.a(cVar, "dev.flutter.pigeon.JavaScriptChannelHostApi.create", b()).e(lVar != null ? new a.d() { // from class: io.flutter.plugins.webviewflutter.y
            @Override // i5.a.d
            public final void a(Object obj, a.e eVar) {
                z.c(lVar, obj, eVar);
            }
        } : null);
    }
}
