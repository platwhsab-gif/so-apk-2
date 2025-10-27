package io.flutter.embedding.engine.systemchannels;

import i5.k;
import i5.s;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private final i5.k f12499a;

    /* renamed from: b, reason: collision with root package name */
    private x4.a f12500b;

    /* renamed from: c, reason: collision with root package name */
    private Map<String, List<k.d>> f12501c;

    /* renamed from: d, reason: collision with root package name */
    final k.c f12502d;

    class a implements k.c {
        a() {
        }

        @Override // i5.k.c
        public void F(i5.j jVar, k.d dVar) {
            int iIntValue;
            String str;
            String strB;
            if (b.this.f12500b == null) {
                return;
            }
            String str2 = jVar.f12313a;
            Map map = (Map) jVar.b();
            u4.b.e("DeferredComponentChannel", "Received '" + str2 + "' message.");
            iIntValue = ((Integer) map.get("loadingUnitId")).intValue();
            str = (String) map.get("componentName");
            str2.hashCode();
            switch (str2) {
                case "uninstallDeferredComponent":
                    b.this.f12500b.c(iIntValue, str);
                    strB = null;
                    break;
                case "getDeferredComponentInstallState":
                    strB = b.this.f12500b.b(iIntValue, str);
                    break;
                case "installDeferredComponent":
                    b.this.f12500b.a(iIntValue, str);
                    if (!b.this.f12501c.containsKey(str)) {
                        b.this.f12501c.put(str, new ArrayList());
                    }
                    ((List) b.this.f12501c.get(str)).add(dVar);
                    return;
                default:
                    dVar.c();
                    return;
            }
            dVar.a(strB);
        }
    }

    public b(w4.a aVar) {
        a aVar2 = new a();
        this.f12502d = aVar2;
        i5.k kVar = new i5.k(aVar, "flutter/deferredcomponent", s.f12328b);
        this.f12499a = kVar;
        kVar.e(aVar2);
        this.f12500b = u4.a.e().a();
        this.f12501c = new HashMap();
    }

    public void c(x4.a aVar) {
        this.f12500b = aVar;
    }
}
