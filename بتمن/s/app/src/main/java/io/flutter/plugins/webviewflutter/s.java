package io.flutter.plugins.webviewflutter;

import i5.a;
import io.flutter.plugins.webviewflutter.k;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public final /* synthetic */ class s {
    public static i5.i<Object> b() {
        return k.g.f12795d;
    }

    public static /* synthetic */ void c(k.f fVar, Object obj, a.e eVar) {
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
        fVar.a(Long.valueOf(number.longValue()));
        map.put("result", null);
        eVar.a(map);
    }

    public static void d(i5.c cVar, final k.f fVar) {
        new i5.a(cVar, "dev.flutter.pigeon.DownloadListenerHostApi.create", b()).e(fVar != null ? new a.d() { // from class: io.flutter.plugins.webviewflutter.q
            @Override // i5.a.d
            public final void a(Object obj, a.e eVar) {
                s.c(fVar, obj, eVar);
            }
        } : null);
    }
}
