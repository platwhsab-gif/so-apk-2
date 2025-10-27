package n6;

import kotlin.jvm.internal.i;
import n6.g;

/* loaded from: classes.dex */
public interface e extends g.b {

    /* renamed from: f, reason: collision with root package name */
    public static final b f15048f = b.f15049g;

    public static final class a {
        public static <E extends g.b> E a(e eVar, g.c<E> key) {
            i.e(key, "key");
            if (!(key instanceof n6.b)) {
                if (e.f15048f == key) {
                    return eVar;
                }
                return null;
            }
            n6.b bVar = (n6.b) key;
            if (!bVar.a(eVar.getKey())) {
                return null;
            }
            E e8 = (E) bVar.b(eVar);
            if (e8 instanceof g.b) {
                return e8;
            }
            return null;
        }

        public static g b(e eVar, g.c<?> key) {
            i.e(key, "key");
            if (!(key instanceof n6.b)) {
                return e.f15048f == key ? h.f15051g : eVar;
            }
            n6.b bVar = (n6.b) key;
            return (!bVar.a(eVar.getKey()) || bVar.b(eVar) == null) ? eVar : h.f15051g;
        }
    }

    public static final class b implements g.c<e> {

        /* renamed from: g, reason: collision with root package name */
        static final /* synthetic */ b f15049g = new b();

        private b() {
        }
    }

    void t(d<?> dVar);

    <T> d<T> u(d<? super T> dVar);
}
