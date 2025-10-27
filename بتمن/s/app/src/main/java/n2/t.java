package n2;

import java.util.List;
import u1.w0;
import u1.x;
import v0.r1;
import v0.r3;

/* loaded from: classes.dex */
public interface t extends w {

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final w0 f15006a;

        /* renamed from: b, reason: collision with root package name */
        public final int[] f15007b;

        /* renamed from: c, reason: collision with root package name */
        public final int f15008c;

        public a(w0 w0Var, int... iArr) {
            this(w0Var, iArr, 0);
        }

        public a(w0 w0Var, int[] iArr, int i8) {
            if (iArr.length == 0) {
                p2.r.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
            }
            this.f15006a = w0Var;
            this.f15007b = iArr;
            this.f15008c = i8;
        }
    }

    public interface b {
        t[] a(a[] aVarArr, o2.f fVar, x.b bVar, r3 r3Var);
    }

    void f();

    int g();

    boolean h(long j8, w1.f fVar, List<? extends w1.n> list);

    boolean i(int i8, long j8);

    boolean j(int i8, long j8);

    void k(boolean z8);

    void l();

    int m(long j8, List<? extends w1.n> list);

    void n(long j8, long j9, long j10, List<? extends w1.n> list, w1.o[] oVarArr);

    int o();

    r1 p();

    int q();

    void r(float f8);

    Object s();

    void t();

    void u();
}
