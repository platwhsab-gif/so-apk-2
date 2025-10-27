package com.bumptech.glide.signature;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.util.Util;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class AndroidResourceSignature implements Key {

    /* renamed from: b, reason: collision with root package name */
    private final int f4237b;

    /* renamed from: c, reason: collision with root package name */
    private final Key f4238c;

    @Override // com.bumptech.glide.load.Key
    public void a(MessageDigest messageDigest) {
        this.f4238c.a(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f4237b).array());
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (!(obj instanceof AndroidResourceSignature)) {
            return false;
        }
        AndroidResourceSignature androidResourceSignature = (AndroidResourceSignature) obj;
        return this.f4237b == androidResourceSignature.f4237b && this.f4238c.equals(androidResourceSignature.f4238c);
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return Util.p(this.f4238c, this.f4237b);
    }
}
