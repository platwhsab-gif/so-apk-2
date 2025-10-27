package com.bumptech.glide;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class GlideExperiments {

    /* renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, Object> f3230a;

    static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final Map<Class<?>, Object> f3231a = new HashMap();

        a() {
        }

        GlideExperiments b() {
            return new GlideExperiments(this);
        }
    }

    GlideExperiments(a aVar) {
        this.f3230a = Collections.unmodifiableMap(new HashMap(aVar.f3231a));
    }

    public boolean a(Class<Object> cls) {
        return this.f3230a.containsKey(cls);
    }
}
