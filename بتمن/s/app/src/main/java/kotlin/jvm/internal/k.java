package kotlin.jvm.internal;

/* loaded from: classes.dex */
public final class k implements b {

    /* renamed from: g, reason: collision with root package name */
    private final Class<?> f14052g;

    /* renamed from: h, reason: collision with root package name */
    private final String f14053h;

    public k(Class<?> jClass, String moduleName) {
        i.e(jClass, "jClass");
        i.e(moduleName, "moduleName");
        this.f14052g = jClass;
        this.f14053h = moduleName;
    }

    @Override // kotlin.jvm.internal.b
    public Class<?> b() {
        return this.f14052g;
    }

    public boolean equals(Object obj) {
        return (obj instanceof k) && i.a(b(), ((k) obj).b());
    }

    public int hashCode() {
        return b().hashCode();
    }

    public String toString() {
        return b().toString() + " (Kotlin reflection is not available)";
    }
}
