package e2;

import d2.i;
import d2.j;
import d2.l;
import d2.m;
import e2.f;
import java.util.ArrayDeque;
import java.util.PriorityQueue;
import p2.m0;
import y0.h;

/* loaded from: classes.dex */
abstract class f implements i {

    /* renamed from: a, reason: collision with root package name */
    private final ArrayDeque<b> f11342a = new ArrayDeque<>();

    /* renamed from: b, reason: collision with root package name */
    private final ArrayDeque<m> f11343b;

    /* renamed from: c, reason: collision with root package name */
    private final PriorityQueue<b> f11344c;

    /* renamed from: d, reason: collision with root package name */
    private b f11345d;

    /* renamed from: e, reason: collision with root package name */
    private long f11346e;

    /* renamed from: f, reason: collision with root package name */
    private long f11347f;

    private static final class b extends l implements Comparable<b> {

        /* renamed from: p, reason: collision with root package name */
        private long f11348p;

        private b() {
        }

        @Override // java.lang.Comparable
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            if (q() != bVar.q()) {
                return q() ? 1 : -1;
            }
            long j8 = this.f18990k - bVar.f18990k;
            if (j8 == 0) {
                j8 = this.f11348p - bVar.f11348p;
                if (j8 == 0) {
                    return 0;
                }
            }
            return j8 > 0 ? 1 : -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c extends m {

        /* renamed from: l, reason: collision with root package name */
        private h.a<c> f11349l;

        public c(h.a<c> aVar) {
            this.f11349l = aVar;
        }

        @Override // y0.h
        public final void u() {
            this.f11349l.a(this);
        }
    }

    public f() {
        for (int i8 = 0; i8 < 10; i8++) {
            this.f11342a.add(new b());
        }
        this.f11343b = new ArrayDeque<>();
        for (int i9 = 0; i9 < 2; i9++) {
            this.f11343b.add(new c(new h.a() { // from class: e2.e
                @Override // y0.h.a
                public final void a(h hVar) {
                    this.f11341a.o((f.c) hVar);
                }
            }));
        }
        this.f11344c = new PriorityQueue<>();
    }

    private void n(b bVar) {
        bVar.k();
        this.f11342a.add(bVar);
    }

    @Override // y0.d
    public void a() {
    }

    @Override // d2.i
    public void b(long j8) {
        this.f11346e = j8;
    }

    protected abstract d2.h f();

    @Override // y0.d
    public void flush() {
        this.f11347f = 0L;
        this.f11346e = 0L;
        while (!this.f11344c.isEmpty()) {
            n((b) m0.j(this.f11344c.poll()));
        }
        b bVar = this.f11345d;
        if (bVar != null) {
            n(bVar);
            this.f11345d = null;
        }
    }

    protected abstract void g(l lVar);

    @Override // y0.d
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public l d() throws j {
        p2.a.f(this.f11345d == null);
        if (this.f11342a.isEmpty()) {
            return null;
        }
        b bVarPollFirst = this.f11342a.pollFirst();
        this.f11345d = bVarPollFirst;
        return bVarPollFirst;
    }

    @Override // y0.d
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public m c() throws j {
        m mVar;
        if (this.f11343b.isEmpty()) {
            return null;
        }
        while (!this.f11344c.isEmpty() && ((b) m0.j(this.f11344c.peek())).f18990k <= this.f11346e) {
            b bVar = (b) m0.j(this.f11344c.poll());
            if (bVar.q()) {
                mVar = (m) m0.j(this.f11343b.pollFirst());
                mVar.j(4);
            } else {
                g(bVar);
                if (l()) {
                    d2.h hVarF = f();
                    mVar = (m) m0.j(this.f11343b.pollFirst());
                    mVar.v(bVar.f18990k, hVarF, Long.MAX_VALUE);
                } else {
                    n(bVar);
                }
            }
            n(bVar);
            return mVar;
        }
        return null;
    }

    protected final m j() {
        return this.f11343b.pollFirst();
    }

    protected final long k() {
        return this.f11346e;
    }

    protected abstract boolean l();

    @Override // y0.d
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void e(l lVar) throws j {
        p2.a.a(lVar == this.f11345d);
        b bVar = (b) lVar;
        if (bVar.p()) {
            n(bVar);
        } else {
            long j8 = this.f11347f;
            this.f11347f = 1 + j8;
            bVar.f11348p = j8;
            this.f11344c.add(bVar);
        }
        this.f11345d = null;
    }

    protected void o(m mVar) {
        mVar.k();
        this.f11343b.add(mVar);
    }
}
