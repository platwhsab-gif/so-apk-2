package o2;

import android.os.Handler;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import o2.f;

/* loaded from: classes.dex */
public interface f {

    public interface a {

        /* renamed from: o2.f$a$a, reason: collision with other inner class name */
        public static final class C0183a {

            /* renamed from: a, reason: collision with root package name */
            private final CopyOnWriteArrayList<C0184a> f15162a = new CopyOnWriteArrayList<>();

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: o2.f$a$a$a, reason: collision with other inner class name */
            static final class C0184a {

                /* renamed from: a, reason: collision with root package name */
                private final Handler f15163a;

                /* renamed from: b, reason: collision with root package name */
                private final a f15164b;

                /* renamed from: c, reason: collision with root package name */
                private boolean f15165c;

                public C0184a(Handler handler, a aVar) {
                    this.f15163a = handler;
                    this.f15164b = aVar;
                }

                public void d() {
                    this.f15165c = true;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void d(C0184a c0184a, int i8, long j8, long j9) {
                c0184a.f15164b.K(i8, j8, j9);
            }

            public void b(Handler handler, a aVar) {
                p2.a.e(handler);
                p2.a.e(aVar);
                e(aVar);
                this.f15162a.add(new C0184a(handler, aVar));
            }

            public void c(final int i8, final long j8, final long j9) {
                Iterator<C0184a> it = this.f15162a.iterator();
                while (it.hasNext()) {
                    final C0184a next = it.next();
                    if (!next.f15165c) {
                        next.f15163a.post(new Runnable() { // from class: o2.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                f.a.C0183a.d(next, i8, j8, j9);
                            }
                        });
                    }
                }
            }

            public void e(a aVar) {
                Iterator<C0184a> it = this.f15162a.iterator();
                while (it.hasNext()) {
                    C0184a next = it.next();
                    if (next.f15164b == aVar) {
                        next.d();
                        this.f15162a.remove(next);
                    }
                }
            }
        }

        void K(int i8, long j8, long j9);
    }

    void b(Handler handler, a aVar);

    long d();

    void e(a aVar);

    q0 f();

    long g();
}
