package n6;

import java.io.Serializable;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.j;
import n6.g;
import u6.p;

/* loaded from: classes.dex */
public final class c implements g, Serializable {

    /* renamed from: g, reason: collision with root package name */
    private final g f15045g;

    /* renamed from: h, reason: collision with root package name */
    private final g.b f15046h;

    static final class a extends j implements p<String, g.b, String> {

        /* renamed from: g, reason: collision with root package name */
        public static final a f15047g = new a();

        a() {
            super(2);
        }

        @Override // u6.p
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String acc, g.b element) {
            i.e(acc, "acc");
            i.e(element, "element");
            if (acc.length() == 0) {
                return element.toString();
            }
            return acc + ", " + element;
        }
    }

    public c(g left, g.b element) {
        i.e(left, "left");
        i.e(element, "element");
        this.f15045g = left;
        this.f15046h = element;
    }

    private final boolean a(g.b bVar) {
        return i.a(get(bVar.getKey()), bVar);
    }

    private final boolean c(c cVar) {
        while (a(cVar.f15046h)) {
            g gVar = cVar.f15045g;
            if (!(gVar instanceof c)) {
                return a((g.b) gVar);
            }
            cVar = (c) gVar;
        }
        return false;
    }

    private final int d() {
        int i8 = 2;
        c cVar = this;
        while (true) {
            g gVar = cVar.f15045g;
            cVar = gVar instanceof c ? (c) gVar : null;
            if (cVar == null) {
                return i8;
            }
            i8++;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (cVar.d() != d() || !cVar.c(this)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // n6.g
    public <R> R fold(R r8, p<? super R, ? super g.b, ? extends R> operation) {
        i.e(operation, "operation");
        return operation.invoke((Object) this.f15045g.fold(r8, operation), this.f15046h);
    }

    @Override // n6.g
    public <E extends g.b> E get(g.c<E> key) {
        i.e(key, "key");
        c cVar = this;
        while (true) {
            E e8 = (E) cVar.f15046h.get(key);
            if (e8 != null) {
                return e8;
            }
            g gVar = cVar.f15045g;
            if (!(gVar instanceof c)) {
                return (E) gVar.get(key);
            }
            cVar = (c) gVar;
        }
    }

    public int hashCode() {
        return this.f15045g.hashCode() + this.f15046h.hashCode();
    }

    @Override // n6.g
    public g minusKey(g.c<?> key) {
        i.e(key, "key");
        if (this.f15046h.get(key) != null) {
            return this.f15045g;
        }
        g gVarMinusKey = this.f15045g.minusKey(key);
        return gVarMinusKey == this.f15045g ? this : gVarMinusKey == h.f15051g ? this.f15046h : new c(gVarMinusKey, this.f15046h);
    }

    @Override // n6.g
    public g plus(g gVar) {
        return g.a.a(this, gVar);
    }

    public String toString() {
        return '[' + ((String) fold("", a.f15047g)) + ']';
    }
}
