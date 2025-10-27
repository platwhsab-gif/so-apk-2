package z6;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import u6.l;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class i extends h {
    public static <T> c<T> c(c<? extends T> cVar, l<? super T, Boolean> predicate) {
        kotlin.jvm.internal.i.e(cVar, "<this>");
        kotlin.jvm.internal.i.e(predicate, "predicate");
        return new b(cVar, true, predicate);
    }

    public static <T, R> c<R> d(c<? extends T> cVar, l<? super T, ? extends R> transform) {
        kotlin.jvm.internal.i.e(cVar, "<this>");
        kotlin.jvm.internal.i.e(transform, "transform");
        return new j(cVar, transform);
    }

    public static final <T, C extends Collection<? super T>> C e(c<? extends T> cVar, C destination) {
        kotlin.jvm.internal.i.e(cVar, "<this>");
        kotlin.jvm.internal.i.e(destination, "destination");
        Iterator<? extends T> it = cVar.iterator();
        while (it.hasNext()) {
            destination.add(it.next());
        }
        return destination;
    }

    public static <T> List<T> f(c<? extends T> cVar) {
        kotlin.jvm.internal.i.e(cVar, "<this>");
        return l6.i.e(g(cVar));
    }

    public static final <T> List<T> g(c<? extends T> cVar) {
        kotlin.jvm.internal.i.e(cVar, "<this>");
        return (List) e(cVar, new ArrayList());
    }
}
