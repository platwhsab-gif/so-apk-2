package com.bumptech.glide.load.engine.cache;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.util.LruCache;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import com.bumptech.glide.util.pool.FactoryPools;
import com.bumptech.glide.util.pool.StateVerifier;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import w.e;

/* loaded from: classes.dex */
public class SafeKeyGenerator {

    /* renamed from: a, reason: collision with root package name */
    private final LruCache<Key, String> f3569a = new LruCache<>(1000);

    /* renamed from: b, reason: collision with root package name */
    private final e<b> f3570b = FactoryPools.d(10, new a());

    class a implements FactoryPools.Factory<b> {
        a() {
        }

        @Override // com.bumptech.glide.util.pool.FactoryPools.Factory
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public b a() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e8) {
                throw new RuntimeException(e8);
            }
        }
    }

    private static final class b implements FactoryPools.Poolable {

        /* renamed from: g, reason: collision with root package name */
        final MessageDigest f3572g;

        /* renamed from: h, reason: collision with root package name */
        private final StateVerifier f3573h = StateVerifier.a();

        b(MessageDigest messageDigest) {
            this.f3572g = messageDigest;
        }

        @Override // com.bumptech.glide.util.pool.FactoryPools.Poolable
        public StateVerifier h() {
            return this.f3573h;
        }
    }

    private String a(Key key) {
        b bVar = (b) Preconditions.d(this.f3570b.b());
        try {
            key.a(bVar.f3572g);
            return Util.x(bVar.f3572g.digest());
        } finally {
            this.f3570b.a(bVar);
        }
    }

    public String b(Key key) {
        String strG;
        synchronized (this.f3569a) {
            strG = this.f3569a.g(key);
        }
        if (strG == null) {
            strG = a(key);
        }
        synchronized (this.f3569a) {
            this.f3569a.k(key, strG);
        }
        return strG;
    }
}
