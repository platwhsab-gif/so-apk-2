package kotlin.coroutines.jvm.internal;

import java.lang.reflect.Method;

/* loaded from: classes.dex */
final class i {

    /* renamed from: a, reason: collision with root package name */
    public static final i f14037a = new i();

    /* renamed from: b, reason: collision with root package name */
    private static final a f14038b = new a(null, null, null);

    /* renamed from: c, reason: collision with root package name */
    private static a f14039c;

    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final Method f14040a;

        /* renamed from: b, reason: collision with root package name */
        public final Method f14041b;

        /* renamed from: c, reason: collision with root package name */
        public final Method f14042c;

        public a(Method method, Method method2, Method method3) {
            this.f14040a = method;
            this.f14041b = method2;
            this.f14042c = method3;
        }
    }

    private i() {
    }

    private final a a(kotlin.coroutines.jvm.internal.a aVar) {
        try {
            a aVar2 = new a(Class.class.getDeclaredMethod("getModule", new Class[0]), aVar.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", new Class[0]), aVar.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", new Class[0]));
            f14039c = aVar2;
            return aVar2;
        } catch (Exception unused) {
            a aVar3 = f14038b;
            f14039c = aVar3;
            return aVar3;
        }
    }

    public final String b(kotlin.coroutines.jvm.internal.a continuation) {
        kotlin.jvm.internal.i.e(continuation, "continuation");
        a aVarA = f14039c;
        if (aVarA == null) {
            aVarA = a(continuation);
        }
        if (aVarA == f14038b) {
            return null;
        }
        Method method = aVarA.f14040a;
        Object objInvoke = method != null ? method.invoke(continuation.getClass(), new Object[0]) : null;
        if (objInvoke == null) {
            return null;
        }
        Method method2 = aVarA.f14041b;
        Object objInvoke2 = method2 != null ? method2.invoke(objInvoke, new Object[0]) : null;
        if (objInvoke2 == null) {
            return null;
        }
        Method method3 = aVarA.f14042c;
        Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, new Object[0]) : null;
        if (objInvoke3 instanceof String) {
            return (String) objInvoke3;
        }
        return null;
    }
}
