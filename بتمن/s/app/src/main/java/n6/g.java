package n6;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.j;
import n6.e;
import u6.p;

/* loaded from: classes.dex */
public interface g {

    public static final class a {

        /* renamed from: n6.g$a$a, reason: collision with other inner class name */
        static final class C0182a extends j implements p<g, b, g> {

            /* renamed from: g, reason: collision with root package name */
            public static final C0182a f15050g = new C0182a();

            C0182a() {
                super(2);
            }

            @Override // u6.p
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final g invoke(g acc, b element) {
                n6.c cVar;
                i.e(acc, "acc");
                i.e(element, "element");
                g gVarMinusKey = acc.minusKey(element.getKey());
                h hVar = h.f15051g;
                if (gVarMinusKey == hVar) {
                    return element;
                }
                e.b bVar = e.f15048f;
                e eVar = (e) gVarMinusKey.get(bVar);
                if (eVar == null) {
                    cVar = new n6.c(gVarMinusKey, element);
                } else {
                    g gVarMinusKey2 = gVarMinusKey.minusKey(bVar);
                    if (gVarMinusKey2 == hVar) {
                        return new n6.c(element, eVar);
                    }
                    cVar = new n6.c(new n6.c(gVarMinusKey2, element), eVar);
                }
                return cVar;
            }
        }

        public static g a(g gVar, g context) {
            i.e(context, "context");
            return context == h.f15051g ? gVar : (g) context.fold(gVar, C0182a.f15050g);
        }
    }

    public interface b extends g {

        public static final class a {
            public static <R> R a(b bVar, R r8, p<? super R, ? super b, ? extends R> operation) {
                i.e(operation, "operation");
                return operation.invoke(r8, bVar);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static <E extends b> E b(b bVar, c<E> key) {
                i.e(key, "key");
                if (i.a(bVar.getKey(), key)) {
                    return bVar;
                }
                return null;
            }

            public static g c(b bVar, c<?> key) {
                i.e(key, "key");
                return i.a(bVar.getKey(), key) ? h.f15051g : bVar;
            }

            public static g d(b bVar, g context) {
                i.e(context, "context");
                return a.a(bVar, context);
            }
        }

        @Override // n6.g
        <E extends b> E get(c<E> cVar);

        c<?> getKey();
    }

    public interface c<E extends b> {
    }

    <R> R fold(R r8, p<? super R, ? super b, ? extends R> pVar);

    <E extends b> E get(c<E> cVar);

    g minusKey(c<?> cVar);

    g plus(g gVar);
}
