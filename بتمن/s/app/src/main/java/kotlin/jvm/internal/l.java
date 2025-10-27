package kotlin.jvm.internal;

/* loaded from: classes.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    private static final m f14054a;

    /* renamed from: b, reason: collision with root package name */
    private static final y6.c[] f14055b;

    static {
        m mVar = null;
        try {
            mVar = (m) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (mVar == null) {
            mVar = new m();
        }
        f14054a = mVar;
        f14055b = new y6.c[0];
    }

    public static y6.e a(g gVar) {
        return f14054a.a(gVar);
    }

    public static y6.c b(Class cls) {
        return f14054a.b(cls);
    }

    public static y6.d c(Class cls) {
        return f14054a.c(cls, "");
    }

    public static String d(f fVar) {
        return f14054a.d(fVar);
    }

    public static String e(j jVar) {
        return f14054a.e(jVar);
    }
}
