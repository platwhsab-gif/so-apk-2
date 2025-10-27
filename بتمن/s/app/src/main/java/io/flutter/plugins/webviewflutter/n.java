package io.flutter.plugins.webviewflutter;

import i5.a;
import io.flutter.plugins.webviewflutter.k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class n {

    class a implements k.n<Boolean> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Map f12840a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ a.e f12841b;

        a(Map map, a.e eVar) {
            this.f12840a = map;
            this.f12841b = eVar;
        }

        @Override // io.flutter.plugins.webviewflutter.k.n
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Boolean bool) {
            this.f12840a.put("result", bool);
            this.f12841b.a(this.f12840a);
        }
    }

    public static i5.i<Object> c() {
        return k.c.f12791d;
    }

    public static /* synthetic */ void d(k.b bVar, Object obj, a.e eVar) {
        HashMap map = new HashMap();
        try {
            bVar.b(new a(map, eVar));
        } catch (Error | RuntimeException e8) {
            map.put("error", k.b(e8));
            eVar.a(map);
        }
    }

    public static /* synthetic */ void e(k.b bVar, Object obj, a.e eVar) {
        ArrayList arrayList;
        String str;
        HashMap map = new HashMap();
        try {
            arrayList = (ArrayList) obj;
            str = (String) arrayList.get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", k.b(e8));
        }
        if (str == null) {
            throw new NullPointerException("urlArg unexpectedly null.");
        }
        String str2 = (String) arrayList.get(1);
        if (str2 == null) {
            throw new NullPointerException("valueArg unexpectedly null.");
        }
        bVar.a(str, str2);
        map.put("result", null);
        eVar.a(map);
    }

    public static void f(i5.c cVar, final k.b bVar) {
        i5.a aVar = new i5.a(cVar, "dev.flutter.pigeon.CookieManagerHostApi.clearCookies", c());
        if (bVar != null) {
            aVar.e(new a.d() { // from class: io.flutter.plugins.webviewflutter.l
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    n.d(bVar, obj, eVar);
                }
            });
        } else {
            aVar.e(null);
        }
        i5.a aVar2 = new i5.a(cVar, "dev.flutter.pigeon.CookieManagerHostApi.setCookie", c());
        if (bVar != null) {
            aVar2.e(new a.d() { // from class: io.flutter.plugins.webviewflutter.m
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    n.e(bVar, obj, eVar);
                }
            });
        } else {
            aVar2.e(null);
        }
    }
}
