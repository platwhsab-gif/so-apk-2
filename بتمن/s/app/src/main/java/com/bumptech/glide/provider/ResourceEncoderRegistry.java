package com.bumptech.glide.provider;

import com.bumptech.glide.load.ResourceEncoder;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class ResourceEncoderRegistry {

    /* renamed from: a, reason: collision with root package name */
    private final List<a<?>> f4101a = new ArrayList();

    private static final class a<T> {

        /* renamed from: a, reason: collision with root package name */
        private final Class<T> f4102a;

        /* renamed from: b, reason: collision with root package name */
        final ResourceEncoder<T> f4103b;

        a(Class<T> cls, ResourceEncoder<T> resourceEncoder) {
            this.f4102a = cls;
            this.f4103b = resourceEncoder;
        }

        boolean a(Class<?> cls) {
            return this.f4102a.isAssignableFrom(cls);
        }
    }

    public synchronized <Z> void a(Class<Z> cls, ResourceEncoder<Z> resourceEncoder) {
        this.f4101a.add(new a<>(cls, resourceEncoder));
    }

    public synchronized <Z> ResourceEncoder<Z> b(Class<Z> cls) {
        int size = this.f4101a.size();
        for (int i8 = 0; i8 < size; i8++) {
            a<?> aVar = this.f4101a.get(i8);
            if (aVar.a(cls)) {
                return (ResourceEncoder<Z>) aVar.f4103b;
            }
        }
        return null;
    }
}
