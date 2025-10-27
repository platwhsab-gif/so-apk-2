package b7;

/* loaded from: classes.dex */
public final class i2<T> extends kotlinx.coroutines.internal.w<T> {

    /* renamed from: j, reason: collision with root package name */
    private n6.g f2990j;

    /* renamed from: k, reason: collision with root package name */
    private Object f2991k;

    @Override // kotlinx.coroutines.internal.w, b7.a
    protected void s0(Object obj) {
        n6.g gVar = this.f2990j;
        if (gVar != null) {
            kotlinx.coroutines.internal.c0.a(gVar, this.f2991k);
            this.f2990j = null;
            this.f2991k = null;
        }
        Object objA = d0.a(obj, this.f14124i);
        n6.d<T> dVar = this.f14124i;
        n6.g context = dVar.getContext();
        Object objC = kotlinx.coroutines.internal.c0.c(context, null);
        i2<?> i2VarE = objC != kotlinx.coroutines.internal.c0.f14065a ? f0.e(dVar, context, objC) : null;
        try {
            this.f14124i.resumeWith(objA);
            k6.r rVar = k6.r.f14034a;
        } finally {
            if (i2VarE == null || i2VarE.x0()) {
                kotlinx.coroutines.internal.c0.a(context, objC);
            }
        }
    }

    public final boolean x0() {
        if (this.f2990j == null) {
            return false;
        }
        this.f2990j = null;
        this.f2991k = null;
        return true;
    }

    public final void y0(n6.g gVar, Object obj) {
        this.f2990j = gVar;
        this.f2991k = obj;
    }
}
