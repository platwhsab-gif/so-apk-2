package com.bumptech.glide.provider;

import com.bumptech.glide.util.MultiClassKey;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import m.a;

/* loaded from: classes.dex */
public class ModelToResourceClassCache {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicReference<MultiClassKey> f4094a = new AtomicReference<>();

    /* renamed from: b, reason: collision with root package name */
    private final a<MultiClassKey, List<Class<?>>> f4095b = new a<>();

    public List<Class<?>> a(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        List<Class<?>> list;
        MultiClassKey andSet = this.f4094a.getAndSet(null);
        if (andSet == null) {
            andSet = new MultiClassKey(cls, cls2, cls3);
        } else {
            andSet.a(cls, cls2, cls3);
        }
        synchronized (this.f4095b) {
            list = this.f4095b.get(andSet);
        }
        this.f4094a.set(andSet);
        return list;
    }

    public void b(Class<?> cls, Class<?> cls2, Class<?> cls3, List<Class<?>> list) {
        synchronized (this.f4095b) {
            this.f4095b.put(new MultiClassKey(cls, cls2, cls3), list);
        }
    }
}
