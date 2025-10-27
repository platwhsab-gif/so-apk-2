package l6;

import java.util.Collections;
import java.util.Set;

/* loaded from: classes.dex */
class c0 {
    public static final <T> Set<T> a(T t8) {
        Set<T> setSingleton = Collections.singleton(t8);
        kotlin.jvm.internal.i.d(setSingleton, "singleton(element)");
        return setSingleton;
    }
}
