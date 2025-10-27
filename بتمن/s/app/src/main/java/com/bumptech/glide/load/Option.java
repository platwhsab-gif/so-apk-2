package com.bumptech.glide.load;

import com.bumptech.glide.util.Preconditions;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class Option<T> {

    /* renamed from: e, reason: collision with root package name */
    private static final CacheKeyUpdater<Object> f3379e = new a();

    /* renamed from: a, reason: collision with root package name */
    private final T f3380a;

    /* renamed from: b, reason: collision with root package name */
    private final CacheKeyUpdater<T> f3381b;

    /* renamed from: c, reason: collision with root package name */
    private final String f3382c;

    /* renamed from: d, reason: collision with root package name */
    private volatile byte[] f3383d;

    public interface CacheKeyUpdater<T> {
        void a(byte[] bArr, T t8, MessageDigest messageDigest);
    }

    class a implements CacheKeyUpdater<Object> {
        a() {
        }

        @Override // com.bumptech.glide.load.Option.CacheKeyUpdater
        public void a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        }
    }

    private Option(String str, T t8, CacheKeyUpdater<T> cacheKeyUpdater) {
        this.f3382c = Preconditions.b(str);
        this.f3380a = t8;
        this.f3381b = (CacheKeyUpdater) Preconditions.d(cacheKeyUpdater);
    }

    public static <T> Option<T> a(String str, T t8, CacheKeyUpdater<T> cacheKeyUpdater) {
        return new Option<>(str, t8, cacheKeyUpdater);
    }

    private static <T> CacheKeyUpdater<T> b() {
        return (CacheKeyUpdater<T>) f3379e;
    }

    private byte[] d() {
        if (this.f3383d == null) {
            this.f3383d = this.f3382c.getBytes(Key.f3377a);
        }
        return this.f3383d;
    }

    public static <T> Option<T> e(String str) {
        return new Option<>(str, null, b());
    }

    public static <T> Option<T> f(String str, T t8) {
        return new Option<>(str, t8, b());
    }

    public T c() {
        return this.f3380a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Option) {
            return this.f3382c.equals(((Option) obj).f3382c);
        }
        return false;
    }

    public void g(T t8, MessageDigest messageDigest) {
        this.f3381b.a(d(), t8, messageDigest);
    }

    public int hashCode() {
        return this.f3382c.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.f3382c + "'}";
    }
}
