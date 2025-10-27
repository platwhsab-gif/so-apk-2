package e7;

import k6.r;
import u6.p;

/* loaded from: classes.dex */
final class f<T> extends a<T> {

    /* renamed from: a, reason: collision with root package name */
    private final p<c<? super T>, n6.d<? super r>, Object> f11397a;

    /* JADX WARN: Multi-variable type inference failed */
    public f(p<? super c<? super T>, ? super n6.d<? super r>, ? extends Object> pVar) {
        this.f11397a = pVar;
    }

    @Override // e7.a
    public Object b(c<? super T> cVar, n6.d<? super r> dVar) {
        Object objInvoke = this.f11397a.invoke(cVar, dVar);
        return objInvoke == o6.d.d() ? objInvoke : r.f14034a;
    }
}
