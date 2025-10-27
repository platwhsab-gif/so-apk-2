package io.flutter.plugins.webviewflutter;

import i5.a;
import io.flutter.plugins.webviewflutter.k;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public final /* synthetic */ class e1 {
    public static i5.i<Object> b() {
        return k.b0.f12790d;
    }

    public static /* synthetic */ void c(k.a0 a0Var, Object obj, a.e eVar) {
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
            throw new NullPointerException("shouldOverrideUrlLoadingArg unexpectedly null.");
        }
        a0Var.b(Long.valueOf(number.longValue()), bool);
        map.put("result", null);
        eVar.a(map);
    }

    public static void d(i5.c cVar, final k.a0 a0Var) {
        new i5.a(cVar, "dev.flutter.pigeon.WebViewClientHostApi.create", b()).e(a0Var != null ? new a.d() { // from class: io.flutter.plugins.webviewflutter.d1
            @Override // i5.a.d
            public final void a(Object obj, a.e eVar) {
                e1.c(a0Var, obj, eVar);
            }
        } : null);
    }
}
