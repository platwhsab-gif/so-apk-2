package okhttp3;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import okhttp3.y;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: c, reason: collision with root package name */
    private Runnable f15648c;

    /* renamed from: d, reason: collision with root package name */
    private ExecutorService f15649d;

    /* renamed from: a, reason: collision with root package name */
    private int f15646a = 64;

    /* renamed from: b, reason: collision with root package name */
    private int f15647b = 5;

    /* renamed from: e, reason: collision with root package name */
    private final Deque<y.b> f15650e = new ArrayDeque();

    /* renamed from: f, reason: collision with root package name */
    private final Deque<y.b> f15651f = new ArrayDeque();

    /* renamed from: g, reason: collision with root package name */
    private final Deque<y> f15652g = new ArrayDeque();

    private <T> void e(Deque<T> deque, T t8) {
        Runnable runnable;
        synchronized (this) {
            if (!deque.remove(t8)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            runnable = this.f15648c;
        }
        if (h() || runnable == null) {
            return;
        }
        runnable.run();
    }

    private boolean h() {
        int i8;
        boolean z8;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<y.b> it = this.f15650e.iterator();
            while (it.hasNext()) {
                y.b next = it.next();
                if (this.f15651f.size() >= this.f15646a) {
                    break;
                }
                if (j(next) < this.f15647b) {
                    it.remove();
                    arrayList.add(next);
                    this.f15651f.add(next);
                }
            }
            z8 = i() > 0;
        }
        int size = arrayList.size();
        for (i8 = 0; i8 < size; i8++) {
            ((y.b) arrayList.get(i8)).l(d());
        }
        return z8;
    }

    private int j(y.b bVar) {
        int i8 = 0;
        for (y.b bVar2 : this.f15651f) {
            if (!bVar2.m().f15761l && bVar2.n().equals(bVar.n())) {
                i8++;
            }
        }
        return i8;
    }

    public synchronized void a() {
        Iterator<y.b> it = this.f15650e.iterator();
        while (it.hasNext()) {
            it.next().m().cancel();
        }
        Iterator<y.b> it2 = this.f15651f.iterator();
        while (it2.hasNext()) {
            it2.next().m().cancel();
        }
        Iterator<y> it3 = this.f15652g.iterator();
        while (it3.hasNext()) {
            it3.next().cancel();
        }
    }

    void b(y.b bVar) {
        synchronized (this) {
            this.f15650e.add(bVar);
        }
        h();
    }

    synchronized void c(y yVar) {
        this.f15652g.add(yVar);
    }

    public synchronized ExecutorService d() {
        if (this.f15649d == null) {
            this.f15649d = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), l7.c.F("OkHttp Dispatcher", false));
        }
        return this.f15649d;
    }

    void f(y.b bVar) {
        e(this.f15651f, bVar);
    }

    void g(y yVar) {
        e(this.f15652g, yVar);
    }

    public synchronized int i() {
        return this.f15651f.size() + this.f15652g.size();
    }
}
