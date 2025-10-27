package com.bumptech.glide.load.resource.bytes;

import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.Preconditions;

/* loaded from: classes.dex */
public class BytesResource implements Resource<byte[]> {

    /* renamed from: g, reason: collision with root package name */
    private final byte[] f3981g;

    public BytesResource(byte[] bArr) {
        this.f3981g = (byte[]) Preconditions.d(bArr);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public byte[] get() {
        return this.f3981g;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public void b() {
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public int c() {
        return this.f3981g.length;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public Class<byte[]> d() {
        return byte[].class;
    }
}
