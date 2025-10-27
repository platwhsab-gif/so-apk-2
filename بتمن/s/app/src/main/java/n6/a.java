package n6;

import kotlin.jvm.internal.i;
import n6.g;
import u6.p;

/* loaded from: classes.dex */
public abstract class a implements g.b {
    private final g.c<?> key;

    public a(g.c<?> key) {
        i.e(key, "key");
        this.key = key;
    }

    @Override // n6.g
    public <R> R fold(R r8, p<? super R, ? super g.b, ? extends R> pVar) {
        return (R) g.b.a.a(this, r8, pVar);
    }

    @Override // n6.g.b, n6.g
    public <E extends g.b> E get(g.c<E> cVar) {
        return (E) g.b.a.b(this, cVar);
    }

    @Override // n6.g.b
    public g.c<?> getKey() {
        return this.key;
    }

    @Override // n6.g
    public g minusKey(g.c<?> cVar) {
        return g.b.a.c(this, cVar);
    }

    @Override // n6.g
    public g plus(g gVar) {
        return g.b.a.d(this, gVar);
    }
}
