package b7;

/* loaded from: classes.dex */
public final class g2 {

    /* renamed from: a, reason: collision with root package name */
    public static final g2 f2985a = new g2();

    /* renamed from: b, reason: collision with root package name */
    private static final ThreadLocal<a1> f2986b = new ThreadLocal<>();

    private g2() {
    }

    public final a1 a() {
        ThreadLocal<a1> threadLocal = f2986b;
        a1 a1Var = threadLocal.get();
        if (a1Var != null) {
            return a1Var;
        }
        a1 a1VarA = d1.a();
        threadLocal.set(a1VarA);
        return a1VarA;
    }

    public final void b() {
        f2986b.set(null);
    }

    public final void c(a1 a1Var) {
        f2986b.set(a1Var);
    }
}
