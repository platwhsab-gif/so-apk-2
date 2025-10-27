package kotlinx.coroutines.internal;

import b7.z1;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public static final q f14114a;

    /* renamed from: b, reason: collision with root package name */
    private static final boolean f14115b;

    /* renamed from: c, reason: collision with root package name */
    public static final z1 f14116c;

    static {
        q qVar = new q();
        f14114a = qVar;
        f14115b = z.e("kotlinx.coroutines.fast.service.loader", true);
        f14116c = qVar.a();
    }

    private q() {
    }

    private final z1 a() {
        Object next;
        try {
            List<MainDispatcherFactory> listC = f14115b ? i.f14095a.c() : z6.i.f(z6.g.a(ServiceLoader.load(MainDispatcherFactory.class, MainDispatcherFactory.class.getClassLoader()).iterator()));
            Iterator<T> it = listC.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int loadPriority = ((MainDispatcherFactory) next).getLoadPriority();
                    do {
                        Object next2 = it.next();
                        int loadPriority2 = ((MainDispatcherFactory) next2).getLoadPriority();
                        if (loadPriority < loadPriority2) {
                            next = next2;
                            loadPriority = loadPriority2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            MainDispatcherFactory mainDispatcherFactory = (MainDispatcherFactory) next;
            return mainDispatcherFactory == null ? r.b(null, null, 3, null) : r.d(mainDispatcherFactory, listC);
        } catch (Throwable th) {
            return r.b(th, null, 2, null);
        }
    }
}
