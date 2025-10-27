package kotlinx.coroutines.internal;

import b7.q0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class k<E> {
    public static <E> Object a(Object obj) {
        return obj;
    }

    public static /* synthetic */ Object b(Object obj, int i8, kotlin.jvm.internal.e eVar) {
        if ((i8 & 1) != 0) {
            obj = null;
        }
        return a(obj);
    }

    public static final Object c(Object obj, E e8) {
        if (q0.a() && !(!(e8 instanceof List))) {
            throw new AssertionError();
        }
        if (obj == null) {
            return a(e8);
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(e8);
            return a(obj);
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(e8);
        return a(arrayList);
    }
}
