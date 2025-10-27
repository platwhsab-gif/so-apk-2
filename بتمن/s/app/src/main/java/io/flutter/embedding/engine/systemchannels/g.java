package io.flutter.embedding.engine.systemchannels;

import i5.k;
import i5.s;
import java.util.HashMap;

/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public final i5.k f12513a;

    /* renamed from: b, reason: collision with root package name */
    private b f12514b;

    /* renamed from: c, reason: collision with root package name */
    private final k.c f12515c;

    class a implements k.c {
        a() {
        }

        @Override // i5.k.c
        public void F(i5.j jVar, k.d dVar) {
            if (g.this.f12514b == null) {
                return;
            }
            String str = jVar.f12313a;
            u4.b.e("MouseCursorChannel", "Received '" + str + "' message.");
            char c8 = 65535;
            try {
                if (str.hashCode() == -1307105544 && str.equals("activateSystemCursor")) {
                    c8 = 0;
                }
                if (c8 != 0) {
                    return;
                }
                try {
                    g.this.f12514b.a((String) ((HashMap) jVar.f12314b).get("kind"));
                    dVar.a(Boolean.TRUE);
                } catch (Exception e8) {
                    dVar.b("error", "Error when setting cursors: " + e8.getMessage(), null);
                }
            } catch (Exception e9) {
                dVar.b("error", "Unhandled error: " + e9.getMessage(), null);
            }
        }
    }

    public interface b {
        void a(String str);
    }

    public g(w4.a aVar) {
        a aVar2 = new a();
        this.f12515c = aVar2;
        i5.k kVar = new i5.k(aVar, "flutter/mousecursor", s.f12328b);
        this.f12513a = kVar;
        kVar.e(aVar2);
    }

    public void b(b bVar) {
        this.f12514b = bVar;
    }
}
