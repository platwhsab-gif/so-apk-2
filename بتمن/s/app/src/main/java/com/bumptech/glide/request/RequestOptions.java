package com.bumptech.glide.request;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.DiskCacheStrategy;

/* loaded from: classes.dex */
public class RequestOptions extends BaseRequestOptions<RequestOptions> {
    public static RequestOptions o0(Class<?> cls) {
        return new RequestOptions().g(cls);
    }

    public static RequestOptions p0(DiskCacheStrategy diskCacheStrategy) {
        return new RequestOptions().h(diskCacheStrategy);
    }

    public static RequestOptions q0(Key key) {
        return new RequestOptions().g0(key);
    }
}
