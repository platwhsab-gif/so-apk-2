package com.bumptech.glide.load.engine.cache;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.Resource;

/* loaded from: classes.dex */
public interface MemoryCache {

    public interface ResourceRemovedListener {
        void a(Resource<?> resource);
    }

    void a(int i8);

    void b();

    Resource<?> c(Key key, Resource<?> resource);

    Resource<?> d(Key key);

    void e(ResourceRemovedListener resourceRemovedListener);
}
