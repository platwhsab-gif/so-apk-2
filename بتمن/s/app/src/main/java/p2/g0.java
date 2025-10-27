package p2;

import android.os.Handler;
import android.os.Message;
import java.util.ArrayList;
import java.util.List;
import p2.n;

/* loaded from: classes.dex */
final class g0 implements n {

    /* renamed from: b, reason: collision with root package name */
    private static final List<b> f15826b = new ArrayList(50);

    /* renamed from: a, reason: collision with root package name */
    private final Handler f15827a;

    private static final class b implements n.a {

        /* renamed from: a, reason: collision with root package name */
        private Message f15828a;

        /* renamed from: b, reason: collision with root package name */
        private g0 f15829b;

        private b() {
        }

        private void b() {
            this.f15828a = null;
            this.f15829b = null;
            g0.n(this);
        }

        @Override // p2.n.a
        public void a() {
            ((Message) p2.a.e(this.f15828a)).sendToTarget();
            b();
        }

        public boolean c(Handler handler) {
            boolean zSendMessageAtFrontOfQueue = handler.sendMessageAtFrontOfQueue((Message) p2.a.e(this.f15828a));
            b();
            return zSendMessageAtFrontOfQueue;
        }

        public b d(Message message, g0 g0Var) {
            this.f15828a = message;
            this.f15829b = g0Var;
            return this;
        }
    }

    public g0(Handler handler) {
        this.f15827a = handler;
    }

    private static b m() {
        b bVar;
        List<b> list = f15826b;
        synchronized (list) {
            bVar = list.isEmpty() ? new b() : list.remove(list.size() - 1);
        }
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void n(b bVar) {
        List<b> list = f15826b;
        synchronized (list) {
            if (list.size() < 50) {
                list.add(bVar);
            }
        }
    }

    @Override // p2.n
    public n.a a(int i8, int i9, int i10) {
        return m().d(this.f15827a.obtainMessage(i8, i9, i10), this);
    }

    @Override // p2.n
    public boolean b(n.a aVar) {
        return ((b) aVar).c(this.f15827a);
    }

    @Override // p2.n
    public boolean c(Runnable runnable) {
        return this.f15827a.post(runnable);
    }

    @Override // p2.n
    public n.a d(int i8) {
        return m().d(this.f15827a.obtainMessage(i8), this);
    }

    @Override // p2.n
    public boolean e(int i8) {
        return this.f15827a.hasMessages(i8);
    }

    @Override // p2.n
    public boolean f(int i8) {
        return this.f15827a.sendEmptyMessage(i8);
    }

    @Override // p2.n
    public n.a g(int i8, int i9, int i10, Object obj) {
        return m().d(this.f15827a.obtainMessage(i8, i9, i10, obj), this);
    }

    @Override // p2.n
    public boolean h(int i8, long j8) {
        return this.f15827a.sendEmptyMessageAtTime(i8, j8);
    }

    @Override // p2.n
    public void i(int i8) {
        this.f15827a.removeMessages(i8);
    }

    @Override // p2.n
    public n.a j(int i8, Object obj) {
        return m().d(this.f15827a.obtainMessage(i8, obj), this);
    }

    @Override // p2.n
    public void k(Object obj) {
        this.f15827a.removeCallbacksAndMessages(obj);
    }
}
