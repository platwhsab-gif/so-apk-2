package d2;

import com.google.common.collect.q;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

/* loaded from: classes.dex */
public final class f implements i {

    /* renamed from: a, reason: collision with root package name */
    private final c f11168a = new c();

    /* renamed from: b, reason: collision with root package name */
    private final l f11169b = new l();

    /* renamed from: c, reason: collision with root package name */
    private final Deque<m> f11170c = new ArrayDeque();

    /* renamed from: d, reason: collision with root package name */
    private int f11171d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f11172e;

    class a extends m {
        a() {
        }

        @Override // y0.h
        public void u() {
            f.this.j(this);
        }
    }

    private static final class b implements h {

        /* renamed from: g, reason: collision with root package name */
        private final long f11174g;

        /* renamed from: h, reason: collision with root package name */
        private final q<d2.b> f11175h;

        public b(long j8, q<d2.b> qVar) {
            this.f11174g = j8;
            this.f11175h = qVar;
        }

        @Override // d2.h
        public int a(long j8) {
            return this.f11174g > j8 ? 0 : -1;
        }

        @Override // d2.h
        public long c(int i8) {
            p2.a.a(i8 == 0);
            return this.f11174g;
        }

        @Override // d2.h
        public List<d2.b> f(long j8) {
            return j8 >= this.f11174g ? this.f11175h : q.r();
        }

        @Override // d2.h
        public int h() {
            return 1;
        }
    }

    public f() {
        for (int i8 = 0; i8 < 2; i8++) {
            this.f11170c.addFirst(new a());
        }
        this.f11171d = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(m mVar) {
        p2.a.f(this.f11170c.size() < 2);
        p2.a.a(!this.f11170c.contains(mVar));
        mVar.k();
        this.f11170c.addFirst(mVar);
    }

    @Override // y0.d
    public void a() {
        this.f11172e = true;
    }

    @Override // d2.i
    public void b(long j8) {
    }

    @Override // y0.d
    public void flush() {
        p2.a.f(!this.f11172e);
        this.f11169b.k();
        this.f11171d = 0;
    }

    @Override // y0.d
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public l d() throws j {
        p2.a.f(!this.f11172e);
        if (this.f11171d != 0) {
            return null;
        }
        this.f11171d = 1;
        return this.f11169b;
    }

    @Override // y0.d
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public m c() throws j {
        p2.a.f(!this.f11172e);
        if (this.f11171d != 2 || this.f11170c.isEmpty()) {
            return null;
        }
        m mVarRemoveFirst = this.f11170c.removeFirst();
        if (this.f11169b.q()) {
            mVarRemoveFirst.j(4);
        } else {
            l lVar = this.f11169b;
            mVarRemoveFirst.v(this.f11169b.f18990k, new b(lVar.f18990k, this.f11168a.a(((ByteBuffer) p2.a.e(lVar.f18988i)).array())), 0L);
        }
        this.f11169b.k();
        this.f11171d = 0;
        return mVarRemoveFirst;
    }

    @Override // y0.d
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void e(l lVar) throws j {
        p2.a.f(!this.f11172e);
        p2.a.f(this.f11171d == 1);
        p2.a.a(this.f11169b == lVar);
        this.f11171d = 2;
    }
}
