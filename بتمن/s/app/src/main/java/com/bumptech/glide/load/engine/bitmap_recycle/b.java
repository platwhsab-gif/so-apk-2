package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import com.bumptech.glide.util.Util;

/* loaded from: classes.dex */
class b implements e {

    /* renamed from: a, reason: collision with root package name */
    private final C0058b f3522a = new C0058b();

    /* renamed from: b, reason: collision with root package name */
    private final d<a, Bitmap> f3523b = new d<>();

    static class a implements f {

        /* renamed from: a, reason: collision with root package name */
        private final C0058b f3524a;

        /* renamed from: b, reason: collision with root package name */
        private int f3525b;

        /* renamed from: c, reason: collision with root package name */
        private int f3526c;

        /* renamed from: d, reason: collision with root package name */
        private Bitmap.Config f3527d;

        public a(C0058b c0058b) {
            this.f3524a = c0058b;
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.f
        public void a() {
            this.f3524a.c(this);
        }

        public void b(int i8, int i9, Bitmap.Config config) {
            this.f3525b = i8;
            this.f3526c = i9;
            this.f3527d = config;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f3525b == aVar.f3525b && this.f3526c == aVar.f3526c && this.f3527d == aVar.f3527d;
        }

        public int hashCode() {
            int i8 = ((this.f3525b * 31) + this.f3526c) * 31;
            Bitmap.Config config = this.f3527d;
            return i8 + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return b.g(this.f3525b, this.f3526c, this.f3527d);
        }
    }

    /* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.b$b, reason: collision with other inner class name */
    static class C0058b extends c<a> {
        C0058b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.bumptech.glide.load.engine.bitmap_recycle.c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public a a() {
            return new a(this);
        }

        a e(int i8, int i9, Bitmap.Config config) {
            a aVarB = b();
            aVarB.b(i8, i9, config);
            return aVarB;
        }
    }

    b() {
    }

    static String g(int i8, int i9, Bitmap.Config config) {
        return "[" + i8 + "x" + i9 + "], " + config;
    }

    private static String h(Bitmap bitmap) {
        return g(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.e
    public Bitmap a() {
        return this.f3523b.f();
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.e
    public String b(int i8, int i9, Bitmap.Config config) {
        return g(i8, i9, config);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.e
    public void c(Bitmap bitmap) {
        this.f3523b.d(this.f3522a.e(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig()), bitmap);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.e
    public Bitmap d(int i8, int i9, Bitmap.Config config) {
        return this.f3523b.a(this.f3522a.e(i8, i9, config));
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.e
    public int e(Bitmap bitmap) {
        return Util.h(bitmap);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.e
    public String f(Bitmap bitmap) {
        return h(bitmap);
    }

    public String toString() {
        return "AttributeStrategy:\n  " + this.f3523b;
    }
}
