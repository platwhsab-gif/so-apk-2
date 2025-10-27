package kotlin.coroutines.jvm.internal;

import n6.g;

/* loaded from: classes.dex */
public abstract class d extends a {
    private final n6.g _context;
    private transient n6.d<Object> intercepted;

    public d(n6.d<Object> dVar) {
        this(dVar, dVar != null ? dVar.getContext() : null);
    }

    public d(n6.d<Object> dVar, n6.g gVar) {
        super(dVar);
        this._context = gVar;
    }

    @Override // n6.d
    public n6.g getContext() {
        n6.g gVar = this._context;
        kotlin.jvm.internal.i.c(gVar);
        return gVar;
    }

    public final n6.d<Object> intercepted() {
        n6.d<Object> dVarU = this.intercepted;
        if (dVarU == null) {
            n6.e eVar = (n6.e) getContext().get(n6.e.f15048f);
            if (eVar == null || (dVarU = eVar.u(this)) == null) {
                dVarU = this;
            }
            this.intercepted = dVarU;
        }
        return dVarU;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    protected void releaseIntercepted() {
        n6.d<?> dVar = this.intercepted;
        if (dVar != null && dVar != this) {
            g.b bVar = getContext().get(n6.e.f15048f);
            kotlin.jvm.internal.i.c(bVar);
            ((n6.e) bVar).t(dVar);
        }
        this.intercepted = c.f14036g;
    }
}
