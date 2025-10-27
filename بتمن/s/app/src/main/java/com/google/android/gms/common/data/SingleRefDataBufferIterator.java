package com.google.android.gms.common.data;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import java.util.NoSuchElementException;

@KeepForSdk
/* loaded from: classes.dex */
public class SingleRefDataBufferIterator<T> extends DataBufferIterator<T> {

    /* renamed from: i, reason: collision with root package name */
    private T f5922i;

    @Override // com.google.android.gms.common.data.DataBufferIterator, java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            int i8 = this.f5899h;
            StringBuilder sb = new StringBuilder(46);
            sb.append("Cannot advance the iterator beyond ");
            sb.append(i8);
            throw new NoSuchElementException(sb.toString());
        }
        int i9 = this.f5899h + 1;
        this.f5899h = i9;
        if (i9 == 0) {
            T t8 = (T) Preconditions.k(this.f5898g.get(0));
            this.f5922i = t8;
            if (!(t8 instanceof DataBufferRef)) {
                String strValueOf = String.valueOf(t8.getClass());
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 44);
                sb2.append("DataBuffer reference of type ");
                sb2.append(strValueOf);
                sb2.append(" is not movable");
                throw new IllegalStateException(sb2.toString());
            }
        } else {
            ((DataBufferRef) Preconditions.k(this.f5922i)).a(this.f5899h);
        }
        return this.f5922i;
    }
}
