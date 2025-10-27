package com.bumptech.glide.load.resource;

import android.content.Context;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class UnitTransformation<T> implements Transformation<T> {

    /* renamed from: b, reason: collision with root package name */
    private static final Transformation<?> f3867b = new UnitTransformation();

    private UnitTransformation() {
    }

    public static <T> UnitTransformation<T> c() {
        return (UnitTransformation) f3867b;
    }

    @Override // com.bumptech.glide.load.Key
    public void a(MessageDigest messageDigest) {
    }

    @Override // com.bumptech.glide.load.Transformation
    public Resource<T> b(Context context, Resource<T> resource, int i8, int i9) {
        return resource;
    }
}
