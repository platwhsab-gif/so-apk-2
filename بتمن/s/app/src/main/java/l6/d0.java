package l6;

import java.util.Set;

/* loaded from: classes.dex */
class d0 extends c0 {
    public static <T> Set<T> b() {
        return u.f14402g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> Set<T> c(Set<? extends T> set) {
        kotlin.jvm.internal.i.e(set, "<this>");
        int size = set.size();
        return size != 0 ? size != 1 ? set : c0.a(set.iterator().next()) : b();
    }
}
