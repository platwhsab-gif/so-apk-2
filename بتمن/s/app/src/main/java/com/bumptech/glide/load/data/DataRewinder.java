package com.bumptech.glide.load.data;

import java.io.IOException;

/* loaded from: classes.dex */
public interface DataRewinder<T> {

    public interface Factory<T> {
        Class<T> a();

        DataRewinder<T> b(T t8);
    }

    T a() throws IOException;

    void b();
}
