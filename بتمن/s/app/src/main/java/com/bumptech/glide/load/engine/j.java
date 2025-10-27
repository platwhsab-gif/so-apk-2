package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.util.Preconditions;
import java.security.MessageDigest;
import java.util.Map;

/* loaded from: classes.dex */
class j implements Key {

    /* renamed from: b, reason: collision with root package name */
    private final Object f3679b;

    /* renamed from: c, reason: collision with root package name */
    private final int f3680c;

    /* renamed from: d, reason: collision with root package name */
    private final int f3681d;

    /* renamed from: e, reason: collision with root package name */
    private final Class<?> f3682e;

    /* renamed from: f, reason: collision with root package name */
    private final Class<?> f3683f;

    /* renamed from: g, reason: collision with root package name */
    private final Key f3684g;

    /* renamed from: h, reason: collision with root package name */
    private final Map<Class<?>, Transformation<?>> f3685h;

    /* renamed from: i, reason: collision with root package name */
    private final Options f3686i;

    /* renamed from: j, reason: collision with root package name */
    private int f3687j;

    j(Object obj, Key key, int i8, int i9, Map<Class<?>, Transformation<?>> map, Class<?> cls, Class<?> cls2, Options options) {
        this.f3679b = Preconditions.d(obj);
        this.f3684g = (Key) Preconditions.e(key, "Signature must not be null");
        this.f3680c = i8;
        this.f3681d = i9;
        this.f3685h = (Map) Preconditions.d(map);
        this.f3682e = (Class) Preconditions.e(cls, "Resource class must not be null");
        this.f3683f = (Class) Preconditions.e(cls2, "Transcode class must not be null");
        this.f3686i = (Options) Preconditions.d(options);
    }

    @Override // com.bumptech.glide.load.Key
    public void a(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f3679b.equals(jVar.f3679b) && this.f3684g.equals(jVar.f3684g) && this.f3681d == jVar.f3681d && this.f3680c == jVar.f3680c && this.f3685h.equals(jVar.f3685h) && this.f3682e.equals(jVar.f3682e) && this.f3683f.equals(jVar.f3683f) && this.f3686i.equals(jVar.f3686i);
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        if (this.f3687j == 0) {
            int iHashCode = this.f3679b.hashCode();
            this.f3687j = iHashCode;
            int iHashCode2 = (iHashCode * 31) + this.f3684g.hashCode();
            this.f3687j = iHashCode2;
            int i8 = (iHashCode2 * 31) + this.f3680c;
            this.f3687j = i8;
            int i9 = (i8 * 31) + this.f3681d;
            this.f3687j = i9;
            int iHashCode3 = (i9 * 31) + this.f3685h.hashCode();
            this.f3687j = iHashCode3;
            int iHashCode4 = (iHashCode3 * 31) + this.f3682e.hashCode();
            this.f3687j = iHashCode4;
            int iHashCode5 = (iHashCode4 * 31) + this.f3683f.hashCode();
            this.f3687j = iHashCode5;
            this.f3687j = (iHashCode5 * 31) + this.f3686i.hashCode();
        }
        return this.f3687j;
    }

    public String toString() {
        return "EngineKey{model=" + this.f3679b + ", width=" + this.f3680c + ", height=" + this.f3681d + ", resourceClass=" + this.f3682e + ", transcodeClass=" + this.f3683f + ", signature=" + this.f3684g + ", hashCode=" + this.f3687j + ", transformations=" + this.f3685h + ", options=" + this.f3686i + '}';
    }
}
