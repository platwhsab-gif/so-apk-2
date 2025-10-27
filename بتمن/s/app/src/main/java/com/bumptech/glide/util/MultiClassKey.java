package com.bumptech.glide.util;

/* loaded from: classes.dex */
public class MultiClassKey {

    /* renamed from: a, reason: collision with root package name */
    private Class<?> f4271a;

    /* renamed from: b, reason: collision with root package name */
    private Class<?> f4272b;

    /* renamed from: c, reason: collision with root package name */
    private Class<?> f4273c;

    public MultiClassKey() {
    }

    public MultiClassKey(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        a(cls, cls2, cls3);
    }

    public void a(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        this.f4271a = cls;
        this.f4272b = cls2;
        this.f4273c = cls3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MultiClassKey multiClassKey = (MultiClassKey) obj;
        return this.f4271a.equals(multiClassKey.f4271a) && this.f4272b.equals(multiClassKey.f4272b) && Util.d(this.f4273c, multiClassKey.f4273c);
    }

    public int hashCode() {
        int iHashCode = ((this.f4271a.hashCode() * 31) + this.f4272b.hashCode()) * 31;
        Class<?> cls = this.f4273c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f4271a + ", second=" + this.f4272b + '}';
    }
}
