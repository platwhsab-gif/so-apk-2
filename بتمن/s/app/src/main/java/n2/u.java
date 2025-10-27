package n2;

import java.util.List;
import u1.w0;

/* loaded from: classes.dex */
public final class u extends c {

    /* renamed from: h, reason: collision with root package name */
    private final int f15009h;

    /* renamed from: i, reason: collision with root package name */
    private final Object f15010i;

    public u(w0 w0Var, int i8, int i9) {
        this(w0Var, i8, i9, 0, null);
    }

    public u(w0 w0Var, int i8, int i9, int i10, Object obj) {
        super(w0Var, new int[]{i8}, i9);
        this.f15009h = i10;
        this.f15010i = obj;
    }

    @Override // n2.t
    public int g() {
        return 0;
    }

    @Override // n2.t
    public void n(long j8, long j9, long j10, List<? extends w1.n> list, w1.o[] oVarArr) {
    }

    @Override // n2.t
    public int q() {
        return this.f15009h;
    }

    @Override // n2.t
    public Object s() {
        return this.f15010i;
    }
}
