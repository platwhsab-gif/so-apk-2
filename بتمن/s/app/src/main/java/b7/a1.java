package b7;

/* loaded from: classes.dex */
public abstract class a1 extends g0 {

    /* renamed from: h, reason: collision with root package name */
    private long f2965h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f2966i;

    /* renamed from: j, reason: collision with root package name */
    private kotlinx.coroutines.internal.a<u0<?>> f2967j;

    private final long V(boolean z8) {
        return z8 ? 4294967296L : 1L;
    }

    public static /* synthetic */ void Z(a1 a1Var, boolean z8, int i8, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if ((i8 & 1) != 0) {
            z8 = false;
        }
        a1Var.Y(z8);
    }

    public final void U(boolean z8) {
        long jV = this.f2965h - V(z8);
        this.f2965h = jV;
        if (jV > 0) {
            return;
        }
        if (q0.a()) {
            if (!(this.f2965h == 0)) {
                throw new AssertionError();
            }
        }
        if (this.f2966i) {
            shutdown();
        }
    }

    public final void W(u0<?> u0Var) {
        kotlinx.coroutines.internal.a<u0<?>> aVar = this.f2967j;
        if (aVar == null) {
            aVar = new kotlinx.coroutines.internal.a<>();
            this.f2967j = aVar;
        }
        aVar.a(u0Var);
    }

    protected long X() {
        kotlinx.coroutines.internal.a<u0<?>> aVar = this.f2967j;
        return (aVar == null || aVar.c()) ? Long.MAX_VALUE : 0L;
    }

    public final void Y(boolean z8) {
        this.f2965h += V(z8);
        if (z8) {
            return;
        }
        this.f2966i = true;
    }

    public final boolean a0() {
        return this.f2965h >= V(true);
    }

    public final boolean b0() {
        kotlinx.coroutines.internal.a<u0<?>> aVar = this.f2967j;
        if (aVar == null) {
            return true;
        }
        return aVar.c();
    }

    public final boolean c0() {
        u0<?> u0VarD;
        kotlinx.coroutines.internal.a<u0<?>> aVar = this.f2967j;
        if (aVar == null || (u0VarD = aVar.d()) == null) {
            return false;
        }
        u0VarD.run();
        return true;
    }

    protected void shutdown() {
    }
}
