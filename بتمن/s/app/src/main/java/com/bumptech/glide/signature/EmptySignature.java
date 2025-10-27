package com.bumptech.glide.signature;

import com.bumptech.glide.load.Key;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class EmptySignature implements Key {

    /* renamed from: b, reason: collision with root package name */
    private static final EmptySignature f4240b = new EmptySignature();

    private EmptySignature() {
    }

    public static EmptySignature c() {
        return f4240b;
    }

    @Override // com.bumptech.glide.load.Key
    public void a(MessageDigest messageDigest) {
    }

    public String toString() {
        return "EmptySignature";
    }
}
