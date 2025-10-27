package t5;

import i5.a;
import java.util.ArrayList;
import java.util.HashMap;
import t5.b;

/* loaded from: classes.dex */
public final /* synthetic */ class n {
    public static i5.i<Object> l() {
        return b.c.f16602d;
    }

    public static /* synthetic */ void m(b.InterfaceC0202b interfaceC0202b, Object obj, a.e eVar) {
        HashMap map = new HashMap();
        try {
            interfaceC0202b.a();
            map.put("result", null);
        } catch (Error | RuntimeException e8) {
            map.put("error", b.b(e8));
        }
        eVar.a(map);
    }

    public static /* synthetic */ void n(b.InterfaceC0202b interfaceC0202b, Object obj, a.e eVar) {
        b.d dVar;
        HashMap map = new HashMap();
        try {
            dVar = (b.d) ((ArrayList) obj).get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", b.b(e8));
        }
        if (dVar == null) {
            throw new NullPointerException("msgArg unexpectedly null.");
        }
        map.put("result", interfaceC0202b.f(dVar));
        eVar.a(map);
    }

    public static /* synthetic */ void o(b.InterfaceC0202b interfaceC0202b, Object obj, a.e eVar) {
        b.f fVar;
        HashMap map = new HashMap();
        try {
            fVar = (b.f) ((ArrayList) obj).get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", b.b(e8));
        }
        if (fVar == null) {
            throw new NullPointerException("msgArg unexpectedly null.");
        }
        interfaceC0202b.i(fVar);
        map.put("result", null);
        eVar.a(map);
    }

    public static /* synthetic */ void p(b.InterfaceC0202b interfaceC0202b, Object obj, a.e eVar) {
        b.i iVar;
        HashMap map = new HashMap();
        try {
            iVar = (b.i) ((ArrayList) obj).get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", b.b(e8));
        }
        if (iVar == null) {
            throw new NullPointerException("msgArg unexpectedly null.");
        }
        interfaceC0202b.g(iVar);
        map.put("result", null);
        eVar.a(map);
    }

    public static /* synthetic */ void q(b.InterfaceC0202b interfaceC0202b, Object obj, a.e eVar) {
        b.e eVar2;
        HashMap map = new HashMap();
        try {
            eVar2 = (b.e) ((ArrayList) obj).get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", b.b(e8));
        }
        if (eVar2 == null) {
            throw new NullPointerException("msgArg unexpectedly null.");
        }
        interfaceC0202b.h(eVar2);
        map.put("result", null);
        eVar.a(map);
    }

    public static /* synthetic */ void r(b.InterfaceC0202b interfaceC0202b, Object obj, a.e eVar) {
        b.j jVar;
        HashMap map = new HashMap();
        try {
            jVar = (b.j) ((ArrayList) obj).get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", b.b(e8));
        }
        if (jVar == null) {
            throw new NullPointerException("msgArg unexpectedly null.");
        }
        interfaceC0202b.e(jVar);
        map.put("result", null);
        eVar.a(map);
    }

    public static /* synthetic */ void s(b.InterfaceC0202b interfaceC0202b, Object obj, a.e eVar) {
        b.g gVar;
        HashMap map = new HashMap();
        try {
            gVar = (b.g) ((ArrayList) obj).get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", b.b(e8));
        }
        if (gVar == null) {
            throw new NullPointerException("msgArg unexpectedly null.");
        }
        interfaceC0202b.k(gVar);
        map.put("result", null);
        eVar.a(map);
    }

    public static /* synthetic */ void t(b.InterfaceC0202b interfaceC0202b, Object obj, a.e eVar) {
        b.i iVar;
        HashMap map = new HashMap();
        try {
            iVar = (b.i) ((ArrayList) obj).get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", b.b(e8));
        }
        if (iVar == null) {
            throw new NullPointerException("msgArg unexpectedly null.");
        }
        interfaceC0202b.l(iVar);
        map.put("result", null);
        eVar.a(map);
    }

    public static /* synthetic */ void u(b.InterfaceC0202b interfaceC0202b, Object obj, a.e eVar) {
        b.i iVar;
        HashMap map = new HashMap();
        try {
            iVar = (b.i) ((ArrayList) obj).get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", b.b(e8));
        }
        if (iVar == null) {
            throw new NullPointerException("msgArg unexpectedly null.");
        }
        map.put("result", interfaceC0202b.d(iVar));
        eVar.a(map);
    }

    public static /* synthetic */ void v(b.InterfaceC0202b interfaceC0202b, Object obj, a.e eVar) {
        b.h hVar;
        HashMap map = new HashMap();
        try {
            hVar = (b.h) ((ArrayList) obj).get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", b.b(e8));
        }
        if (hVar == null) {
            throw new NullPointerException("msgArg unexpectedly null.");
        }
        interfaceC0202b.b(hVar);
        map.put("result", null);
        eVar.a(map);
    }

    public static /* synthetic */ void w(b.InterfaceC0202b interfaceC0202b, Object obj, a.e eVar) {
        b.i iVar;
        HashMap map = new HashMap();
        try {
            iVar = (b.i) ((ArrayList) obj).get(0);
        } catch (Error | RuntimeException e8) {
            map.put("error", b.b(e8));
        }
        if (iVar == null) {
            throw new NullPointerException("msgArg unexpectedly null.");
        }
        interfaceC0202b.m(iVar);
        map.put("result", null);
        eVar.a(map);
    }

    public static void x(i5.c cVar, final b.InterfaceC0202b interfaceC0202b) {
        i5.a aVar = new i5.a(cVar, "dev.flutter.pigeon.AndroidVideoPlayerApi.initialize", l());
        if (interfaceC0202b != null) {
            aVar.e(new a.d() { // from class: t5.k
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    n.m(interfaceC0202b, obj, eVar);
                }
            });
        } else {
            aVar.e(null);
        }
        i5.a aVar2 = new i5.a(cVar, "dev.flutter.pigeon.AndroidVideoPlayerApi.create", l());
        if (interfaceC0202b != null) {
            aVar2.e(new a.d() { // from class: t5.g
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    n.n(interfaceC0202b, obj, eVar);
                }
            });
        } else {
            aVar2.e(null);
        }
        i5.a aVar3 = new i5.a(cVar, "dev.flutter.pigeon.AndroidVideoPlayerApi.dispose", l());
        if (interfaceC0202b != null) {
            aVar3.e(new a.d() { // from class: t5.d
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    n.p(interfaceC0202b, obj, eVar);
                }
            });
        } else {
            aVar3.e(null);
        }
        i5.a aVar4 = new i5.a(cVar, "dev.flutter.pigeon.AndroidVideoPlayerApi.setLooping", l());
        if (interfaceC0202b != null) {
            aVar4.e(new a.d() { // from class: t5.m
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    n.q(interfaceC0202b, obj, eVar);
                }
            });
        } else {
            aVar4.e(null);
        }
        i5.a aVar5 = new i5.a(cVar, "dev.flutter.pigeon.AndroidVideoPlayerApi.setVolume", l());
        if (interfaceC0202b != null) {
            aVar5.e(new a.d() { // from class: t5.c
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    n.r(interfaceC0202b, obj, eVar);
                }
            });
        } else {
            aVar5.e(null);
        }
        i5.a aVar6 = new i5.a(cVar, "dev.flutter.pigeon.AndroidVideoPlayerApi.setPlaybackSpeed", l());
        if (interfaceC0202b != null) {
            aVar6.e(new a.d() { // from class: t5.i
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    n.s(interfaceC0202b, obj, eVar);
                }
            });
        } else {
            aVar6.e(null);
        }
        i5.a aVar7 = new i5.a(cVar, "dev.flutter.pigeon.AndroidVideoPlayerApi.play", l());
        if (interfaceC0202b != null) {
            aVar7.e(new a.d() { // from class: t5.j
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    n.t(interfaceC0202b, obj, eVar);
                }
            });
        } else {
            aVar7.e(null);
        }
        i5.a aVar8 = new i5.a(cVar, "dev.flutter.pigeon.AndroidVideoPlayerApi.position", l());
        if (interfaceC0202b != null) {
            aVar8.e(new a.d() { // from class: t5.f
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    n.u(interfaceC0202b, obj, eVar);
                }
            });
        } else {
            aVar8.e(null);
        }
        i5.a aVar9 = new i5.a(cVar, "dev.flutter.pigeon.AndroidVideoPlayerApi.seekTo", l());
        if (interfaceC0202b != null) {
            aVar9.e(new a.d() { // from class: t5.e
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    n.v(interfaceC0202b, obj, eVar);
                }
            });
        } else {
            aVar9.e(null);
        }
        i5.a aVar10 = new i5.a(cVar, "dev.flutter.pigeon.AndroidVideoPlayerApi.pause", l());
        if (interfaceC0202b != null) {
            aVar10.e(new a.d() { // from class: t5.h
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    n.w(interfaceC0202b, obj, eVar);
                }
            });
        } else {
            aVar10.e(null);
        }
        i5.a aVar11 = new i5.a(cVar, "dev.flutter.pigeon.AndroidVideoPlayerApi.setMixWithOthers", l());
        if (interfaceC0202b != null) {
            aVar11.e(new a.d() { // from class: t5.l
                @Override // i5.a.d
                public final void a(Object obj, a.e eVar) {
                    n.o(interfaceC0202b, obj, eVar);
                }
            });
        } else {
            aVar11.e(null);
        }
    }
}
