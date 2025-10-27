package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Key;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
final class m {

    /* renamed from: a, reason: collision with root package name */
    private final Map<Key, h<?>> f3695a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final Map<Key, h<?>> f3696b = new HashMap();

    m() {
    }

    private Map<Key, h<?>> b(boolean z8) {
        return z8 ? this.f3696b : this.f3695a;
    }

    h<?> a(Key key, boolean z8) {
        return b(z8).get(key);
    }

    void c(Key key, h<?> hVar) {
        b(hVar.p()).put(key, hVar);
    }

    void d(Key key, h<?> hVar) {
        Map<Key, h<?>> mapB = b(hVar.p());
        if (hVar.equals(mapB.get(key))) {
            mapB.remove(key);
        }
    }
}
