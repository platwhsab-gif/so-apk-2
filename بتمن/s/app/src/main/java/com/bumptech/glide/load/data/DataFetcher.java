package com.bumptech.glide.load.data;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;

/* loaded from: classes.dex */
public interface DataFetcher<T> {

    public interface DataCallback<T> {
        void c(Exception exc);

        void d(T t8);
    }

    Class<T> a();

    void b();

    void cancel();

    DataSource e();

    void f(Priority priority, DataCallback<? super T> dataCallback);
}
