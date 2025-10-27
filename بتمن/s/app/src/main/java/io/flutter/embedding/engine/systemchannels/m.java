package io.flutter.embedding.engine.systemchannels;

import java.util.HashMap;

/* loaded from: classes.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    public final i5.a<Object> f12582a;

    public m(w4.a aVar) {
        this.f12582a = new i5.a<>(aVar, "flutter/system", i5.f.f12311a);
    }

    public void a() {
        u4.b.e("SystemChannel", "Sending memory pressure warning to Flutter.");
        HashMap map = new HashMap(1);
        map.put("type", "memoryPressure");
        this.f12582a.c(map);
    }
}
