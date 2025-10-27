package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Key;
import java.security.MessageDigest;

/* loaded from: classes.dex */
final class d implements Key {

    /* renamed from: b, reason: collision with root package name */
    private final Key f3579b;

    /* renamed from: c, reason: collision with root package name */
    private final Key f3580c;

    d(Key key, Key key2) {
        this.f3579b = key;
        this.f3580c = key2;
    }

    @Override // com.bumptech.glide.load.Key
    public void a(MessageDigest messageDigest) {
        this.f3579b.a(messageDigest);
        this.f3580c.a(messageDigest);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f3579b.equals(dVar.f3579b) && this.f3580c.equals(dVar.f3580c);
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return (this.f3579b.hashCode() * 31) + this.f3580c.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f3579b + ", signature=" + this.f3580c + '}';
    }
}
