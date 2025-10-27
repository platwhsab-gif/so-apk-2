package l6;

import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
class h {
    public static final <T> List<T> a(T t8) {
        List<T> listSingletonList = Collections.singletonList(t8);
        kotlin.jvm.internal.i.d(listSingletonList, "singletonList(element)");
        return listSingletonList;
    }
}
