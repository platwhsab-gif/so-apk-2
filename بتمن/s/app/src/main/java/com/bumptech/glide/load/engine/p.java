package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.util.LruCache;
import com.bumptech.glide.util.Util;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* loaded from: classes.dex */
final class p implements Key {

    /* renamed from: j, reason: collision with root package name */
    private static final LruCache<Class<?>, byte[]> f3712j = new LruCache<>(50);

    /* renamed from: b, reason: collision with root package name */
    private final ArrayPool f3713b;

    /* renamed from: c, reason: collision with root package name */
    private final Key f3714c;

    /* renamed from: d, reason: collision with root package name */
    private final Key f3715d;

    /* renamed from: e, reason: collision with root package name */
    private final int f3716e;

    /* renamed from: f, reason: collision with root package name */
    private final int f3717f;

    /* renamed from: g, reason: collision with root package name */
    private final Class<?> f3718g;

    /* renamed from: h, reason: collision with root package name */
    private final Options f3719h;

    /* renamed from: i, reason: collision with root package name */
    private final Transformation<?> f3720i;

    p(ArrayPool arrayPool, Key key, Key key2, int i8, int i9, Transformation<?> transformation, Class<?> cls, Options options) {
        this.f3713b = arrayPool;
        this.f3714c = key;
        this.f3715d = key2;
        this.f3716e = i8;
        this.f3717f = i9;
        this.f3720i = transformation;
        this.f3718g = cls;
        this.f3719h = options;
    }

    private byte[] c() {
        LruCache<Class<?>, byte[]> lruCache = f3712j;
        byte[] bArrG = lruCache.g(this.f3718g);
        if (bArrG != null) {
            return bArrG;
        }
        byte[] bytes = this.f3718g.getName().getBytes(Key.f3377a);
        lruCache.k(this.f3718g, bytes);
        return bytes;
    }

    @Override // com.bumptech.glide.load.Key
    public void a(MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f3713b.c(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f3716e).putInt(this.f3717f).array();
        this.f3715d.a(messageDigest);
        this.f3714c.a(messageDigest);
        messageDigest.update(bArr);
        Transformation<?> transformation = this.f3720i;
        if (transformation != null) {
            transformation.a(messageDigest);
        }
        this.f3719h.a(messageDigest);
        messageDigest.update(c());
        this.f3713b.d(bArr);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f3717f == pVar.f3717f && this.f3716e == pVar.f3716e && Util.d(this.f3720i, pVar.f3720i) && this.f3718g.equals(pVar.f3718g) && this.f3714c.equals(pVar.f3714c) && this.f3715d.equals(pVar.f3715d) && this.f3719h.equals(pVar.f3719h);
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        int iHashCode = (((((this.f3714c.hashCode() * 31) + this.f3715d.hashCode()) * 31) + this.f3716e) * 31) + this.f3717f;
        Transformation<?> transformation = this.f3720i;
        if (transformation != null) {
            iHashCode = (iHashCode * 31) + transformation.hashCode();
        }
        return (((iHashCode * 31) + this.f3718g.hashCode()) * 31) + this.f3719h.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f3714c + ", signature=" + this.f3715d + ", width=" + this.f3716e + ", height=" + this.f3717f + ", decodedResourceClass=" + this.f3718g + ", transformation='" + this.f3720i + "', options=" + this.f3719h + '}';
    }
}
