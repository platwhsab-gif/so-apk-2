package com.bumptech.glide.provider;

import com.bumptech.glide.load.engine.DecodePath;
import com.bumptech.glide.load.engine.LoadPath;
import com.bumptech.glide.load.resource.transcode.UnitTranscoder;
import com.bumptech.glide.util.MultiClassKey;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import m.a;

/* loaded from: classes.dex */
public class LoadPathCache {

    /* renamed from: c, reason: collision with root package name */
    private static final LoadPath<?, ?, ?> f4091c = new LoadPath<>(Object.class, Object.class, Object.class, Collections.singletonList(new DecodePath(Object.class, Object.class, Object.class, Collections.emptyList(), new UnitTranscoder(), null)), null);

    /* renamed from: a, reason: collision with root package name */
    private final a<MultiClassKey, LoadPath<?, ?, ?>> f4092a = new a<>();

    /* renamed from: b, reason: collision with root package name */
    private final AtomicReference<MultiClassKey> f4093b = new AtomicReference<>();

    private MultiClassKey b(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        MultiClassKey andSet = this.f4093b.getAndSet(null);
        if (andSet == null) {
            andSet = new MultiClassKey();
        }
        andSet.a(cls, cls2, cls3);
        return andSet;
    }

    public <Data, TResource, Transcode> LoadPath<Data, TResource, Transcode> a(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        LoadPath<Data, TResource, Transcode> loadPath;
        MultiClassKey multiClassKeyB = b(cls, cls2, cls3);
        synchronized (this.f4092a) {
            loadPath = (LoadPath) this.f4092a.get(multiClassKeyB);
        }
        this.f4093b.set(multiClassKeyB);
        return loadPath;
    }

    public boolean c(LoadPath<?, ?, ?> loadPath) {
        return f4091c.equals(loadPath);
    }

    public void d(Class<?> cls, Class<?> cls2, Class<?> cls3, LoadPath<?, ?, ?> loadPath) {
        synchronized (this.f4092a) {
            a<MultiClassKey, LoadPath<?, ?, ?>> aVar = this.f4092a;
            MultiClassKey multiClassKey = new MultiClassKey(cls, cls2, cls3);
            if (loadPath == null) {
                loadPath = f4091c;
            }
            aVar.put(multiClassKey, loadPath);
        }
    }
}
