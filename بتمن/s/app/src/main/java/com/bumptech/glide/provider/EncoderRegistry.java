package com.bumptech.glide.provider;

import com.bumptech.glide.load.Encoder;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class EncoderRegistry {

    /* renamed from: a, reason: collision with root package name */
    private final List<a<?>> f4087a = new ArrayList();

    private static final class a<T> {

        /* renamed from: a, reason: collision with root package name */
        private final Class<T> f4088a;

        /* renamed from: b, reason: collision with root package name */
        final Encoder<T> f4089b;

        a(Class<T> cls, Encoder<T> encoder) {
            this.f4088a = cls;
            this.f4089b = encoder;
        }

        boolean a(Class<?> cls) {
            return this.f4088a.isAssignableFrom(cls);
        }
    }

    public synchronized <T> void a(Class<T> cls, Encoder<T> encoder) {
        this.f4087a.add(new a<>(cls, encoder));
    }

    public synchronized <T> Encoder<T> b(Class<T> cls) {
        for (a<?> aVar : this.f4087a) {
            if (aVar.a(cls)) {
                return (Encoder<T>) aVar.f4089b;
            }
        }
        return null;
    }
}
