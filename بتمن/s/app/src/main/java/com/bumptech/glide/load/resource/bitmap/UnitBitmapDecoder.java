package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.Util;

/* loaded from: classes.dex */
public final class UnitBitmapDecoder implements ResourceDecoder<Bitmap, Bitmap> {

    private static final class a implements Resource<Bitmap> {

        /* renamed from: g, reason: collision with root package name */
        private final Bitmap f3968g;

        a(Bitmap bitmap) {
            this.f3968g = bitmap;
        }

        @Override // com.bumptech.glide.load.engine.Resource
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Bitmap get() {
            return this.f3968g;
        }

        @Override // com.bumptech.glide.load.engine.Resource
        public void b() {
        }

        @Override // com.bumptech.glide.load.engine.Resource
        public int c() {
            return Util.h(this.f3968g);
        }

        @Override // com.bumptech.glide.load.engine.Resource
        public Class<Bitmap> d() {
            return Bitmap.class;
        }
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Resource<Bitmap> b(Bitmap bitmap, int i8, int i9, Options options) {
        return new a(bitmap);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Bitmap bitmap, Options options) {
        return true;
    }
}
