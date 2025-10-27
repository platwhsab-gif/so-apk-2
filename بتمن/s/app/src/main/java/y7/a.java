package y7;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.a0;
import okhttp3.c0;
import x7.f;
import x7.s;

/* loaded from: classes.dex */
public final class a extends f.a {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.gson.f f19167a;

    private a(com.google.gson.f fVar) {
        this.f19167a = fVar;
    }

    public static a f() {
        return g(new com.google.gson.f());
    }

    public static a g(com.google.gson.f fVar) {
        if (fVar != null) {
            return new a(fVar);
        }
        throw new NullPointerException("gson == null");
    }

    @Override // x7.f.a
    public f<?, a0> c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, s sVar) {
        return new b(this.f19167a, this.f19167a.k(i3.a.b(type)));
    }

    @Override // x7.f.a
    public f<c0, ?> d(Type type, Annotation[] annotationArr, s sVar) {
        return new c(this.f19167a, this.f19167a.k(i3.a.b(type)));
    }
}
