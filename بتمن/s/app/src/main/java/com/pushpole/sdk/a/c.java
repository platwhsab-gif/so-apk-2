package com.pushpole.sdk.a;

import com.pushpole.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public enum c {
    DISMISS("D", false, new b() { // from class: l3.d.a
        @Override // com.pushpole.sdk.a.b
        public final com.pushpole.sdk.a.a a(g4.j jVar) {
            return new d();
        }
    }),
    APP("A", false, new b() { // from class: l3.a.a
        @Override // com.pushpole.sdk.a.b
        public final com.pushpole.sdk.a.a a(g4.j jVar) {
            return new a();
        }
    }),
    URL("U", false, new b() { // from class: l3.h.a
        @Override // com.pushpole.sdk.a.b
        public final com.pushpole.sdk.a.a a(g4.j jVar) {
            h hVar = new h();
            hVar.f14273a = jVar.h(Constants.a("\u0088\u0085\u007f"), "");
            hVar.f14275c = "android.intent.action.VIEW";
            String strH = jVar.h(Constants.a("\u0080t\u0085~x\u0087r\u0083tv~tzxr\u0081t\u0080x"), null);
            if (strH != null && !strH.isEmpty()) {
                hVar.f14276d = strH;
            }
            return hVar;
        }
    }),
    DIALOG("G", true, new b() { // from class: l3.c.a
        @Override // com.pushpole.sdk.a.b
        public final com.pushpole.sdk.a.a a(g4.j jVar) {
            c cVar = new c();
            cVar.f14267a = new g4.j(jVar);
            return cVar;
        }
    }),
    INTENT("I", true, new b() { // from class: l3.g.a
        @Override // com.pushpole.sdk.a.b
        public final com.pushpole.sdk.a.a a(g4.j jVar) {
            g gVar = new g();
            gVar.f14275c = jVar.h(Constants.a("tv\u0087|\u0082\u0081"), null);
            gVar.f14273a = jVar.h(Constants.a("\u0088\u0085|"), null);
            g4.d dVarQ = jVar.q(Constants.a("vt\u0087xz\u0082\u0085\u008c"));
            if (dVarQ != null) {
                gVar.f14274b = new ArrayList();
                for (int i8 = 0; i8 < dVarQ.size(); i8++) {
                    gVar.f14274b.add(dVarQ.i(i8));
                }
            }
            try {
                g4.d dVarQ2 = jVar.q(Constants.a("\u0085x\u0086\u0082\u007f\u0089x\u0085\u0086"));
                if (dVarQ2 != null) {
                    gVar.f14277e = new ArrayList();
                    for (int i9 = 0; i9 < dVarQ2.size(); i9++) {
                        gVar.f14277e.add(dVarQ2.i(i9));
                    }
                }
            } catch (ClassCastException unused) {
                String strH = jVar.h(Constants.a("\u0085x\u0086\u0082\u007f\u0089x\u0085\u0086"), null);
                if (strH != null) {
                    ArrayList arrayList = new ArrayList();
                    gVar.f14277e = arrayList;
                    arrayList.add(strH);
                }
            }
            return gVar;
        }
    }),
    CAFE_BAZAAR_RATE("C", true, new b() { // from class: l3.b.a
        @Override // com.pushpole.sdk.a.b
        public final com.pushpole.sdk.a.a a(g4.j jVar) {
            b bVar = new b();
            bVar.f14275c = "android.intent.action.EDIT";
            bVar.f14276d = "com.farsitel.bazaar";
            return bVar;
        }
    }),
    SHOW_IN_WEBVIEW("W", true, new b() { // from class: l3.j.a
        @Override // com.pushpole.sdk.a.b
        public final com.pushpole.sdk.a.a a(g4.j jVar) {
            j jVar2 = new j();
            jVar2.f14280a = jVar.h(Constants.a("\u0088\u0085\u007f"), "");
            jVar2.f14281b = jVar.h(Constants.a("\u0082\u0085|zr\u0080\u0086zr|w"), "");
            return jVar2;
        }
    }),
    DOWNLOAD("L", false, new b() { // from class: l3.f.b
        @Override // com.pushpole.sdk.a.b
        public final com.pushpole.sdk.a.a a(g4.j jVar) {
            f fVar = new f();
            fVar.f14270a = jVar.h(Constants.a("w\u007fr\u0088\u0085\u007f"), "");
            return fVar;
        }
    }),
    DOWNLOAD_AND_WEBVIEW("O", false, new b() { // from class: l3.e.a
        @Override // com.pushpole.sdk.a.b
        public final com.pushpole.sdk.a.a a(g4.j jVar) {
            e eVar = new e();
            eVar.f14269b = jVar.h(Constants.a("\u0088\u0085\u007f"), "");
            eVar.f14268a = jVar.h(Constants.a("w\u007fr\u0088\u0085\u007f"), "");
            return eVar;
        }
    }),
    USER_ACTIVITY("T", false, new b() { // from class: l3.i.a
        @Override // com.pushpole.sdk.a.b
        public final com.pushpole.sdk.a.a a(g4.j jVar) {
            i iVar = new i();
            iVar.f14278a = jVar.h(Constants.a("tv\u0087|\u0082\u0081rwt\u0087t"), "");
            iVar.f14279b = jVar.h(Constants.a("\u0083\u0088\u0086{xrtv\u0087|\u0089|\u0087\u008crx\u008b\u0087\u0085t"), "");
            return iVar;
        }
    });


    /* renamed from: n, reason: collision with root package name */
    private static Map<String, c> f10816n = new HashMap();

    /* renamed from: k, reason: collision with root package name */
    public b f10818k;

    /* renamed from: l, reason: collision with root package name */
    String f10819l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10820m;

    static {
        for (c cVar : values()) {
            f10816n.put(cVar.f10819l, cVar);
        }
    }

    c(String str, boolean z8, b bVar) {
        this.f10819l = str;
        this.f10820m = z8;
        this.f10818k = bVar;
    }

    public static c a(String str) {
        if (str == null) {
            return null;
        }
        return f10816n.get(str);
    }
}
