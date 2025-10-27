package com.bumptech.glide.load;

import com.bumptech.glide.load.engine.Resource;
import java.io.IOException;

/* loaded from: classes.dex */
public interface ResourceDecoder<T, Z> {
    boolean a(T t8, Options options) throws IOException;

    Resource<Z> b(T t8, int i8, int i9, Options options) throws IOException;
}
