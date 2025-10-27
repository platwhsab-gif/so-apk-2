package x2;

import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
class o implements y2.c, y2.d {

    /* renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, ConcurrentHashMap<y2.b<Object>, Executor>> f18717a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private Queue<y2.a<?>> f18718b = new ArrayDeque();

    /* renamed from: c, reason: collision with root package name */
    private final Executor f18719c;

    o(Executor executor) {
        this.f18719c = executor;
    }

    private synchronized Set<Map.Entry<y2.b<Object>, Executor>> d(y2.a<?> aVar) {
        ConcurrentHashMap<y2.b<Object>, Executor> concurrentHashMap = this.f18717a.get(aVar.a());
        if (concurrentHashMap == null) {
            return Collections.emptySet();
        }
        return concurrentHashMap.entrySet();
    }

    @Override // y2.d
    public <T> void a(Class<T> cls, y2.b<? super T> bVar) {
        c(cls, this.f18719c, bVar);
    }

    public void b(y2.a<?> aVar) {
        Preconditions.k(aVar);
        synchronized (this) {
            Queue<y2.a<?>> queue = this.f18718b;
            if (queue != null) {
                queue.add(aVar);
                return;
            }
            for (Map.Entry<y2.b<Object>, Executor> entry : d(aVar)) {
                entry.getValue().execute(p.a(entry, aVar));
            }
        }
    }

    public synchronized <T> void c(Class<T> cls, Executor executor, y2.b<? super T> bVar) {
        Preconditions.k(cls);
        Preconditions.k(bVar);
        Preconditions.k(executor);
        if (!this.f18717a.containsKey(cls)) {
            this.f18717a.put(cls, new ConcurrentHashMap<>());
        }
        this.f18717a.get(cls).put(bVar, executor);
    }

    final void e() {
        Queue<y2.a<?>> queue;
        synchronized (this) {
            queue = this.f18718b;
            if (queue != null) {
                this.f18718b = null;
            } else {
                queue = null;
            }
        }
        if (queue != null) {
            Iterator<y2.a<?>> it = queue.iterator();
            while (it.hasNext()) {
                b(it.next());
            }
        }
    }
}
