package b7;

/* loaded from: classes.dex */
public abstract class a<T> extends w1 implements n6.d<T>, m0 {

    /* renamed from: h, reason: collision with root package name */
    private final n6.g f2962h;

    public a(n6.g gVar, boolean z8, boolean z9) {
        super(z9);
        if (z8) {
            R((p1) gVar.get(p1.f3013c));
        }
        this.f2962h = gVar.plus(this);
    }

    @Override // b7.w1
    public final void Q(Throwable th) {
        i0.a(this.f2962h, th);
    }

    @Override // b7.w1
    public String X() {
        String strB = f0.b(this.f2962h);
        if (strB == null) {
            return super.X();
        }
        return '\"' + strB + "\":" + super.X();
    }

    @Override // b7.w1, b7.p1
    public boolean b() {
        return super.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // b7.w1
    protected final void c0(Object obj) {
        if (!(obj instanceof z)) {
            u0(obj);
        } else {
            z zVar = (z) obj;
            t0(zVar.f3061a, zVar.a());
        }
    }

    @Override // b7.m0
    public n6.g d() {
        return this.f2962h;
    }

    @Override // n6.d
    public final n6.g getContext() {
        return this.f2962h;
    }

    @Override // n6.d
    public final void resumeWith(Object obj) {
        Object objV = V(d0.d(obj, null, 1, null));
        if (objV == x1.f3048b) {
            return;
        }
        s0(objV);
    }

    protected void s0(Object obj) {
        p(obj);
    }

    protected void t0(Throwable th, boolean z8) {
    }

    protected void u0(T t8) {
    }

    public final <R> void v0(o0 o0Var, R r8, u6.p<? super R, ? super n6.d<? super T>, ? extends Object> pVar) {
        o0Var.invoke(pVar, r8, this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // b7.w1
    public String w() {
        return kotlin.jvm.internal.i.k(r0.a(this), " was cancelled");
    }
}
