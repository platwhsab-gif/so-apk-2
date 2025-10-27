package z6;

import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class g extends f {

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class a<T> implements c<T> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterator f19419a;

        public a(Iterator it) {
            this.f19419a = it;
        }

        @Override // z6.c
        public Iterator<T> iterator() {
            return this.f19419a;
        }
    }

    public static <T> c<T> a(Iterator<? extends T> it) {
        kotlin.jvm.internal.i.e(it, "<this>");
        return b(new a(it));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> c<T> b(c<? extends T> cVar) {
        kotlin.jvm.internal.i.e(cVar, "<this>");
        return cVar instanceof z6.a ? cVar : new z6.a(cVar);
    }
}
