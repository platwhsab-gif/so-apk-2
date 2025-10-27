package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.engine.cache.DiskCache;
import java.io.File;

/* loaded from: classes.dex */
class e<DataType> implements DiskCache.Writer {

    /* renamed from: a, reason: collision with root package name */
    private final Encoder<DataType> f3581a;

    /* renamed from: b, reason: collision with root package name */
    private final DataType f3582b;

    /* renamed from: c, reason: collision with root package name */
    private final Options f3583c;

    e(Encoder<DataType> encoder, DataType datatype, Options options) {
        this.f3581a = encoder;
        this.f3582b = datatype;
        this.f3583c = options;
    }

    @Override // com.bumptech.glide.load.engine.cache.DiskCache.Writer
    public boolean a(File file) {
        return this.f3581a.a(this.f3582b, file, this.f3583c);
    }
}
