package d1;

import a1.a;
import a1.m;
import a1.s;
import a1.v;
import java.io.IOException;

/* loaded from: classes.dex */
final class b extends a1.a {

    /* renamed from: d1.b$b, reason: collision with other inner class name */
    private static final class C0098b implements a.f {

        /* renamed from: a, reason: collision with root package name */
        private final v f11108a;

        /* renamed from: b, reason: collision with root package name */
        private final int f11109b;

        /* renamed from: c, reason: collision with root package name */
        private final s.a f11110c;

        private C0098b(v vVar, int i8) {
            this.f11108a = vVar;
            this.f11109b = i8;
            this.f11110c = new s.a();
        }

        private long c(m mVar) throws IOException {
            while (mVar.e() < mVar.a() - 6 && !s.h(mVar, this.f11108a, this.f11109b, this.f11110c)) {
                mVar.f(1);
            }
            if (mVar.e() < mVar.a() - 6) {
                return this.f11110c.f185a;
            }
            mVar.f((int) (mVar.a() - mVar.e()));
            return this.f11108a.f198j;
        }

        @Override // a1.a.f
        public a.e a(m mVar, long j8) throws IOException {
            long position = mVar.getPosition();
            long jC = c(mVar);
            long jE = mVar.e();
            mVar.f(Math.max(6, this.f11108a.f191c));
            long jC2 = c(mVar);
            return (jC > j8 || jC2 <= j8) ? jC2 <= j8 ? a.e.f(jC2, mVar.e()) : a.e.d(jC, position) : a.e.e(jE);
        }

        @Override // a1.a.f
        public /* synthetic */ void b() {
            a1.b.a(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(final v vVar, int i8, long j8, long j9) {
        super(new a.d() { // from class: d1.a
            @Override // a1.a.d
            public final long a(long j10) {
                return vVar.i(j10);
            }
        }, new C0098b(vVar, i8), vVar.f(), 0L, vVar.f198j, j8, j9, vVar.d(), Math.max(6, vVar.f191c));
        vVar.getClass();
    }
}
