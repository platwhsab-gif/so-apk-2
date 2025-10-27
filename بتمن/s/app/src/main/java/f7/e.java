package f7;

import b7.p1;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.internal.w;
import n6.g;
import u6.p;

/* loaded from: classes.dex */
public final class e {

    static final class a extends j implements p<Integer, g.b, Integer> {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ c<?> f11641g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(c<?> cVar) {
            super(2);
            this.f11641g = cVar;
        }

        public final Integer a(int i8, g.b bVar) {
            g.c<?> key = bVar.getKey();
            g.b bVar2 = this.f11641g.f11634h.get(key);
            if (key != p1.f3013c) {
                return Integer.valueOf(bVar != bVar2 ? Integer.MIN_VALUE : i8 + 1);
            }
            p1 p1Var = (p1) bVar2;
            p1 p1VarB = e.b((p1) bVar, p1Var);
            if (p1VarB == p1Var) {
                if (p1Var != null) {
                    i8++;
                }
                return Integer.valueOf(i8);
            }
            throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + p1VarB + ", expected child of " + p1Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
        }

        @Override // u6.p
        public /* bridge */ /* synthetic */ Integer invoke(Integer num, g.b bVar) {
            return a(num.intValue(), bVar);
        }
    }

    public static final void a(c<?> cVar, g gVar) {
        if (((Number) gVar.fold(0, new a(cVar))).intValue() == cVar.f11635i) {
            return;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + cVar.f11634h + ",\n\t\tbut emission happened in " + gVar + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
    }

    public static final p1 b(p1 p1Var, p1 p1Var2) {
        while (p1Var != null) {
            if (p1Var == p1Var2 || !(p1Var instanceof w)) {
                return p1Var;
            }
            p1Var = ((w) p1Var).w0();
        }
        return null;
    }
}
