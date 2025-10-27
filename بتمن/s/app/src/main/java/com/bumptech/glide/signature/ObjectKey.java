package com.bumptech.glide.signature;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.util.Preconditions;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class ObjectKey implements Key {

    /* renamed from: b, reason: collision with root package name */
    private final Object f4244b;

    public ObjectKey(Object obj) {
        this.f4244b = Preconditions.d(obj);
    }

    @Override // com.bumptech.glide.load.Key
    public void a(MessageDigest messageDigest) {
        messageDigest.update(this.f4244b.toString().getBytes(Key.f3377a));
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof ObjectKey) {
            return this.f4244b.equals(((ObjectKey) obj).f4244b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return this.f4244b.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.f4244b + '}';
    }
}
