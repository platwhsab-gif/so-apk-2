package com.bumptech.glide.load;

import com.bumptech.glide.util.CachedHashCodeArrayMap;
import java.security.MessageDigest;
import m.a;

/* loaded from: classes.dex */
public final class Options implements Key {

    /* renamed from: b, reason: collision with root package name */
    private final a<Option<?>, Object> f3384b = new CachedHashCodeArrayMap();

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> void f(Option<T> option, Object obj, MessageDigest messageDigest) {
        option.g(obj, messageDigest);
    }

    @Override // com.bumptech.glide.load.Key
    public void a(MessageDigest messageDigest) {
        for (int i8 = 0; i8 < this.f3384b.size(); i8++) {
            f(this.f3384b.i(i8), this.f3384b.m(i8), messageDigest);
        }
    }

    public <T> T c(Option<T> option) {
        return this.f3384b.containsKey(option) ? (T) this.f3384b.get(option) : option.c();
    }

    public void d(Options options) {
        this.f3384b.j(options.f3384b);
    }

    public <T> Options e(Option<T> option, T t8) {
        this.f3384b.put(option, t8);
        return this;
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof Options) {
            return this.f3384b.equals(((Options) obj).f3384b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return this.f3384b.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.f3384b + '}';
    }
}
