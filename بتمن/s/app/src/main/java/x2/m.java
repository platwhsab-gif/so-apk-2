package x2;

import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import x2.a;

/* loaded from: classes.dex */
public final class m extends i {

    /* renamed from: a, reason: collision with root package name */
    private final List<a<?>> f18711a;

    /* renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, q<?>> f18712b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private final o f18713c;

    public m(Executor executor, Iterable<d> iterable, a<?>... aVarArr) {
        o oVar = new o(executor);
        this.f18713c = oVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(a.c(oVar, o.class, y2.d.class, y2.c.class));
        Iterator<d> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().getComponents());
        }
        Collections.addAll(arrayList, aVarArr);
        List<a<?>> listUnmodifiableList = Collections.unmodifiableList(a.C0224a.b(arrayList));
        this.f18711a = listUnmodifiableList;
        Iterator<a<?>> it2 = listUnmodifiableList.iterator();
        while (it2.hasNext()) {
            d(it2.next());
        }
        c();
    }

    private void c() {
        for (a<?> aVar : this.f18711a) {
            for (e eVar : aVar.f()) {
                if (eVar.c() && !this.f18712b.containsKey(eVar.b())) {
                    throw new h(String.format("Unsatisfied dependency for component %s: %s", aVar, eVar.b()));
                }
            }
        }
    }

    private <T> void d(a<T> aVar) {
        q<?> qVar = new q<>(aVar.g(), new s(aVar, this));
        Iterator<Class<? super T>> it = aVar.e().iterator();
        while (it.hasNext()) {
            this.f18712b.put(it.next(), qVar);
        }
    }

    @Override // x2.i, x2.b
    public final /* bridge */ /* synthetic */ Object a(Class cls) {
        return super.a(cls);
    }

    @Override // x2.b
    public final <T> b3.a<T> b(Class<T> cls) {
        Preconditions.l(cls, "Null interface requested.");
        return this.f18712b.get(cls);
    }

    public final void e(boolean z8) {
        for (a<?> aVar : this.f18711a) {
            if (aVar.i() || (aVar.j() && z8)) {
                a(aVar.e().iterator().next());
            }
        }
        this.f18713c.e();
    }
}
