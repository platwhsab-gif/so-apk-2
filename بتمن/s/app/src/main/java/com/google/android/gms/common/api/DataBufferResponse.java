package com.google.android.gms.common.api;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.data.AbstractDataBuffer;
import com.google.android.gms.common.data.DataBuffer;
import java.util.Iterator;

@KeepForSdk
/* loaded from: classes.dex */
public class DataBufferResponse<T, R extends AbstractDataBuffer<T> & Result> extends Response<R> implements DataBuffer<T> {
    @KeepForSdk
    public DataBufferResponse() {
    }

    @Override // com.google.android.gms.common.api.Releasable
    public final void a() {
        ((AbstractDataBuffer) b()).a();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ((AbstractDataBuffer) b()).close();
    }

    @Override // com.google.android.gms.common.data.DataBuffer
    public final T get(int i8) {
        return (T) ((AbstractDataBuffer) b()).get(i8);
    }

    @Override // com.google.android.gms.common.data.DataBuffer
    public final int getCount() {
        return ((AbstractDataBuffer) b()).getCount();
    }

    @Override // java.lang.Iterable
    public final Iterator<T> iterator() {
        return ((AbstractDataBuffer) b()).iterator();
    }
}
