package s0;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import l.d;
import l0.b;

/* loaded from: classes.dex */
class a {

    /* renamed from: b, reason: collision with root package name */
    private static final Pattern f16417b = Pattern.compile("^.+:.+/");

    /* renamed from: a, reason: collision with root package name */
    private final Context f16418a;

    a(Context context) {
        this.f16418a = context;
    }

    private void a(d.a aVar, Map<String, String> map) {
        int iE = map.containsKey("startEnter") ? e(map.get("startEnter")) : -1;
        int iE2 = map.containsKey("startExit") ? e(map.get("startExit")) : -1;
        int iE3 = map.containsKey("endEnter") ? e(map.get("endEnter")) : -1;
        int iE4 = map.containsKey("endExit") ? e(map.get("endExit")) : -1;
        if (iE != -1 && iE2 != -1) {
            aVar.i(this.f16418a, iE, iE2);
        }
        if (iE3 == -1 || iE4 == -1) {
            return;
        }
        aVar.d(this.f16418a, iE3, iE4);
    }

    private void d(Intent intent, Map<String, Object> map) {
        if (map.containsKey("headers")) {
            Map map2 = (Map) map.get("headers");
            Bundle bundle = new Bundle();
            for (Map.Entry entry : map2.entrySet()) {
                bundle.putString((String) entry.getKey(), (String) entry.getValue());
            }
            intent.putExtra("com.android.browser.headers", bundle);
        }
    }

    private int e(String str) {
        return f16417b.matcher(str).find() ? this.f16418a.getResources().getIdentifier(str, null, null) : this.f16418a.getResources().getIdentifier(str, "anim", this.f16418a.getPackageName());
    }

    l0.a b(Map<String, Object> map) {
        List list = map.containsKey("extraCustomTabs") ? (List) map.get("extraCustomTabs") : null;
        return (list == null || list.isEmpty()) ? new b.a(this.f16418a) : new b.a((List<String>) list);
    }

    d c(Map<String, Object> map) throws SecurityException {
        d.a aVar = new d.a();
        if (map.containsKey("toolbarColor")) {
            aVar.j(Color.parseColor((String) map.get("toolbarColor")));
        }
        if (map.containsKey("enableUrlBarHiding") && ((Boolean) map.get("enableUrlBarHiding")).booleanValue()) {
            aVar.c();
        }
        if (map.containsKey("enableDefaultShare") && ((Boolean) map.get("enableDefaultShare")).booleanValue()) {
            aVar.a();
        }
        if (map.containsKey("showPageTitle")) {
            aVar.h(((Boolean) map.get("showPageTitle")).booleanValue());
        }
        if (map.containsKey("enableInstantApps")) {
            aVar.e(((Boolean) map.get("enableInstantApps")).booleanValue());
        }
        if (map.containsKey("animations")) {
            a(aVar, (Map) map.get("animations"));
        }
        d dVarB = aVar.b();
        d(dVarB.f14192a, map);
        return dVarB;
    }
}
