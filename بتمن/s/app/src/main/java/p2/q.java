package p2;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import p2.l;

/* loaded from: classes.dex */
public final class q<T> {

    /* renamed from: a, reason: collision with root package name */
    private final d f15878a;

    /* renamed from: b, reason: collision with root package name */
    private final n f15879b;

    /* renamed from: c, reason: collision with root package name */
    private final b<T> f15880c;

    /* renamed from: d, reason: collision with root package name */
    private final CopyOnWriteArraySet<c<T>> f15881d;

    /* renamed from: e, reason: collision with root package name */
    private final ArrayDeque<Runnable> f15882e;

    /* renamed from: f, reason: collision with root package name */
    private final ArrayDeque<Runnable> f15883f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f15884g;

    public interface a<T> {
        void invoke(T t8);
    }

    public interface b<T> {
        void a(T t8, l lVar);
    }

    private static final class c<T> {

        /* renamed from: a, reason: collision with root package name */
        public final T f15885a;

        /* renamed from: b, reason: collision with root package name */
        private l.b f15886b = new l.b();

        /* renamed from: c, reason: collision with root package name */
        private boolean f15887c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f15888d;

        public c(T t8) {
            this.f15885a = t8;
        }

        public void a(int i8, a<T> aVar) {
            if (this.f15888d) {
                return;
            }
            if (i8 != -1) {
                this.f15886b.a(i8);
            }
            this.f15887c = true;
            aVar.invoke(this.f15885a);
        }

        public void b(b<T> bVar) {
            if (this.f15888d || !this.f15887c) {
                return;
            }
            l lVarE = this.f15886b.e();
            this.f15886b = new l.b();
            this.f15887c = false;
            bVar.a(this.f15885a, lVarE);
        }

        public void c(b<T> bVar) {
            this.f15888d = true;
            if (this.f15887c) {
                bVar.a(this.f15885a, this.f15886b.e());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            return this.f15885a.equals(((c) obj).f15885a);
        }

        public int hashCode() {
            return this.f15885a.hashCode();
        }
    }

    public q(Looper looper, d dVar, b<T> bVar) {
        this(new CopyOnWriteArraySet(), looper, dVar, bVar);
    }

    private q(CopyOnWriteArraySet<c<T>> copyOnWriteArraySet, Looper looper, d dVar, b<T> bVar) {
        this.f15878a = dVar;
        this.f15881d = copyOnWriteArraySet;
        this.f15880c = bVar;
        this.f15882e = new ArrayDeque<>();
        this.f15883f = new ArrayDeque<>();
        this.f15879b = dVar.c(looper, new Handler.Callback() { // from class: p2.o
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f15874g.g(message);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g(Message message) {
        Iterator<c<T>> it = this.f15881d.iterator();
        while (it.hasNext()) {
            it.next().b(this.f15880c);
            if (this.f15879b.e(0)) {
                return true;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h(CopyOnWriteArraySet copyOnWriteArraySet, int i8, a aVar) {
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((c) it.next()).a(i8, aVar);
        }
    }

    public void c(T t8) {
        if (this.f15884g) {
            return;
        }
        p2.a.e(t8);
        this.f15881d.add(new c<>(t8));
    }

    public q<T> d(Looper looper, d dVar, b<T> bVar) {
        return new q<>(this.f15881d, looper, dVar, bVar);
    }

    public q<T> e(Looper looper, b<T> bVar) {
        return d(looper, this.f15878a, bVar);
    }

    public void f() {
        if (this.f15883f.isEmpty()) {
            return;
        }
        if (!this.f15879b.e(0)) {
            n nVar = this.f15879b;
            nVar.b(nVar.d(0));
        }
        boolean z8 = !this.f15882e.isEmpty();
        this.f15882e.addAll(this.f15883f);
        this.f15883f.clear();
        if (z8) {
            return;
        }
        while (!this.f15882e.isEmpty()) {
            this.f15882e.peekFirst().run();
            this.f15882e.removeFirst();
        }
    }

    public void i(final int i8, final a<T> aVar) {
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.f15881d);
        this.f15883f.add(new Runnable() { // from class: p2.p
            @Override // java.lang.Runnable
            public final void run() {
                q.h(copyOnWriteArraySet, i8, aVar);
            }
        });
    }

    public void j() {
        Iterator<c<T>> it = this.f15881d.iterator();
        while (it.hasNext()) {
            it.next().c(this.f15880c);
        }
        this.f15881d.clear();
        this.f15884g = true;
    }

    public void k(int i8, a<T> aVar) {
        i(i8, aVar);
        f();
    }
}
