package com.bumptech.glide.signature;

import com.bumptech.glide.load.Key;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public class MediaStoreSignature implements Key {

    /* renamed from: b, reason: collision with root package name */
    private final String f4241b;

    /* renamed from: c, reason: collision with root package name */
    private final long f4242c;

    /* renamed from: d, reason: collision with root package name */
    private final int f4243d;

    @Override // com.bumptech.glide.load.Key
    public void a(MessageDigest messageDigest) {
        messageDigest.update(ByteBuffer.allocate(12).putLong(this.f4242c).putInt(this.f4243d).array());
        messageDigest.update(this.f4241b.getBytes(Key.f3377a));
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MediaStoreSignature mediaStoreSignature = (MediaStoreSignature) obj;
        return this.f4242c == mediaStoreSignature.f4242c && this.f4243d == mediaStoreSignature.f4243d && this.f4241b.equals(mediaStoreSignature.f4241b);
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        int iHashCode = this.f4241b.hashCode() * 31;
        long j8 = this.f4242c;
        return ((iHashCode + ((int) (j8 ^ (j8 >>> 32)))) * 31) + this.f4243d;
    }
}
