package n6;

import java.io.Serializable;
import kotlin.jvm.internal.i;
import n6.g;
import u6.p;

/* loaded from: classes.dex */
public final class h implements g, Serializable {

    /* renamed from: g, reason: collision with root package name */
    public static final h f15051g = new h();

    private h() {
    }

    @Override // n6.g
    public <R> R fold(R r8, p<? super R, ? super g.b, ? extends R> operation) {
        i.e(operation, "operation");
        return r8;
    }

    @Override // n6.g
    public <E extends g.b> E get(g.c<E> key) {
        i.e(key, "key");
        return null;
    }

    public int hashCode() {
        return 0;
    }

    @Override // n6.g
    public g minusKey(g.c<?> key) {
        i.e(key, "key");
        return this;
    }

    @Override // n6.g
    public g plus(g context) {
        i.e(context, "context");
        return context;
    }

    public String toString() {
        return "EmptyCoroutineContext";
    }
}
