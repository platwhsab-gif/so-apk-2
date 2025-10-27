package com.google.android.gms.common.data;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Iterator;
import java.util.NoSuchElementException;

@KeepForSdk
/* loaded from: classes.dex */
public class DataBufferIterator<T> implements Iterator<T> {

    /* renamed from: g, reason: collision with root package name */
    protected final DataBuffer<T> f5898g;

    /* renamed from: h, reason: collision with root package name */
    protected int f5899h = -1;

    public DataBufferIterator(DataBuffer<T> dataBuffer) {
        this.f5898g = (DataBuffer) Preconditions.k(dataBuffer);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5899h < this.f5898g.getCount() + (-1);
    }

    @Override // java.util.Iterator
    public T next() {
        if (hasNext()) {
            DataBuffer<T> dataBuffer = this.f5898g;
            int i8 = this.f5899h + 1;
            this.f5899h = i8;
            return dataBuffer.get(i8);
        }
        int i9 = this.f5899h;
        StringBuilder sb = new StringBuilder(46);
        sb.append("Cannot advance the iterator beyond ");
        sb.append(i9);
        throw new NoSuchElementException(sb.toString());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Cannot remove elements from a DataBufferIterator");
    }
}
