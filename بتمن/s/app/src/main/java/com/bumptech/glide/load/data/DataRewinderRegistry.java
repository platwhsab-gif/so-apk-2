package com.bumptech.glide.load.data;

import com.bumptech.glide.load.data.DataRewinder;
import com.bumptech.glide.util.Preconditions;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public class DataRewinderRegistry {

    /* renamed from: b, reason: collision with root package name */
    private static final DataRewinder.Factory<?> f3392b = new a();

    /* renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, DataRewinder.Factory<?>> f3393a = new HashMap();

    class a implements DataRewinder.Factory<Object> {
        a() {
        }

        @Override // com.bumptech.glide.load.data.DataRewinder.Factory
        public Class<Object> a() {
            throw new UnsupportedOperationException("Not implemented");
        }

        @Override // com.bumptech.glide.load.data.DataRewinder.Factory
        public DataRewinder<Object> b(Object obj) {
            return new b(obj);
        }
    }

    private static final class b implements DataRewinder<Object> {

        /* renamed from: a, reason: collision with root package name */
        private final Object f3394a;

        b(Object obj) {
            this.f3394a = obj;
        }

        @Override // com.bumptech.glide.load.data.DataRewinder
        public Object a() {
            return this.f3394a;
        }

        @Override // com.bumptech.glide.load.data.DataRewinder
        public void b() {
        }
    }

    public synchronized <T> DataRewinder<T> a(T t8) {
        DataRewinder.Factory<?> factory;
        Preconditions.d(t8);
        factory = this.f3393a.get(t8.getClass());
        if (factory == null) {
            Iterator<DataRewinder.Factory<?>> it = this.f3393a.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                DataRewinder.Factory<?> next = it.next();
                if (next.a().isAssignableFrom(t8.getClass())) {
                    factory = next;
                    break;
                }
            }
        }
        if (factory == null) {
            factory = f3392b;
        }
        return (DataRewinder<T>) factory.b(t8);
    }

    public synchronized void b(DataRewinder.Factory<?> factory) {
        this.f3393a.put(factory.a(), factory);
    }
}
