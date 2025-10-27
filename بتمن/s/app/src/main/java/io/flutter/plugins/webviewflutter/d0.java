package io.flutter.plugins.webviewflutter;

import i5.a;
import io.flutter.plugins.webviewflutter.k;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public final /* synthetic */ class d0 {
    public static i5.i<Object> b() {
        return k.r.f12802d;
    }

    public static /* synthetic */ void c(k.q qVar, Object obj, a.e eVar) {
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
        qVar.b(Long.valueOf(number.longValue()), Long.valueOf(number2.longValue()));
        map.put("result", null);
        eVar.a(map);
    }

    public static void d(i5.c cVar, final k.q qVar) {
        new i5.a(cVar, "dev.flutter.pigeon.WebChromeClientHostApi.create", b()).e(qVar != null ? new a.d() { // from class: io.flutter.plugins.webviewflutter.c0
            @Override // i5.a.d
            public final void a(Object obj, a.e eVar) {
                d0.c(qVar, obj, eVar);
            }
        } : null);
    }
}
