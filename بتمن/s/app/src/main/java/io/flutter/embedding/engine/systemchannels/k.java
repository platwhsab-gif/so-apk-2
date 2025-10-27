package io.flutter.embedding.engine.systemchannels;

import i5.k;
import i5.s;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f12569a;

    /* renamed from: b, reason: collision with root package name */
    private byte[] f12570b;

    /* renamed from: c, reason: collision with root package name */
    private i5.k f12571c;

    /* renamed from: d, reason: collision with root package name */
    private k.d f12572d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f12573e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f12574f;

    /* renamed from: g, reason: collision with root package name */
    private final k.c f12575g;

    class a implements k.d {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ byte[] f12576a;

        a(byte[] bArr) {
            this.f12576a = bArr;
        }

        @Override // i5.k.d
        public void a(Object obj) {
            k.this.f12570b = this.f12576a;
        }

        @Override // i5.k.d
        public void b(String str, String str2, Object obj) {
            u4.b.b("RestorationChannel", "Error " + str + " while sending restoration data to framework: " + str2);
        }

        @Override // i5.k.d
        public void c() {
        }
    }

    class b implements k.c {
        b() {
        }

        @Override // i5.k.c
        public void F(i5.j jVar, k.d dVar) {
            Map mapI;
            String str = jVar.f12313a;
            Object obj = jVar.f12314b;
            str.hashCode();
            if (str.equals("get")) {
                k.this.f12574f = true;
                if (!k.this.f12573e) {
                    k kVar = k.this;
                    if (kVar.f12569a) {
                        kVar.f12572d = dVar;
                        return;
                    }
                }
                k kVar2 = k.this;
                mapI = kVar2.i(kVar2.f12570b);
            } else if (!str.equals("put")) {
                dVar.c();
                return;
            } else {
                k.this.f12570b = (byte[]) obj;
                mapI = null;
            }
            dVar.a(mapI);
        }
    }

    k(i5.k kVar, boolean z8) {
        this.f12573e = false;
        this.f12574f = false;
        b bVar = new b();
        this.f12575g = bVar;
        this.f12571c = kVar;
        this.f12569a = z8;
        kVar.e(bVar);
    }

    public k(w4.a aVar, boolean z8) {
        this(new i5.k(aVar, "flutter/restoration", s.f12328b), z8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, Object> i(byte[] bArr) {
        HashMap map = new HashMap();
        map.put("enabled", Boolean.TRUE);
        map.put("data", bArr);
        return map;
    }

    public void g() {
        this.f12570b = null;
    }

    public byte[] h() {
        return this.f12570b;
    }

    public void j(byte[] bArr) {
        this.f12573e = true;
        k.d dVar = this.f12572d;
        if (dVar != null) {
            dVar.a(i(bArr));
            this.f12572d = null;
        } else if (this.f12574f) {
            this.f12571c.d("push", i(bArr), new a(bArr));
            return;
        }
        this.f12570b = bArr;
    }
}
