package n6;

import kotlin.jvm.internal.i;
import n6.g;
import n6.g.b;
import u6.l;

/* loaded from: classes.dex */
public abstract class b<B extends g.b, E extends B> implements g.c<E> {

    /* renamed from: g, reason: collision with root package name */
    private final l<g.b, E> f15043g;

    /* renamed from: h, reason: collision with root package name */
    private final g.c<?> f15044h;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [n6.g$c<?>] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, u6.l<? super n6.g$b, ? extends E extends B>, u6.l<n6.g$b, E extends B>] */
    public b(g.c<B> baseKey, l<? super g.b, ? extends E> safeCast) {
        i.e(baseKey, "baseKey");
        i.e(safeCast, "safeCast");
        this.f15043g = safeCast;
        this.f15044h = baseKey instanceof b ? (g.c<B>) ((b) baseKey).f15044h : baseKey;
    }

    public final boolean a(g.c<?> key) {
        i.e(key, "key");
        return key == this || this.f15044h == key;
    }

    /* JADX WARN: Incorrect return type in method signature: (Ln6/g$b;)TE; */
    public final g.b b(g.b element) {
        i.e(element, "element");
        return (g.b) this.f15043g.invoke(element);
    }
}
