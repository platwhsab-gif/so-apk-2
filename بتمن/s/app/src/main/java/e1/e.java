package e1;

import a1.e0;
import p2.a0;
import v0.m2;

/* loaded from: classes.dex */
abstract class e {

    /* renamed from: a, reason: collision with root package name */
    protected final e0 f11258a;

    public static final class a extends m2 {
        public a(String str) {
            super(str, null, false, 1);
        }
    }

    protected e(e0 e0Var) {
        this.f11258a = e0Var;
    }

    public final boolean a(a0 a0Var, long j8) throws m2 {
        return b(a0Var) && c(a0Var, j8);
    }

    protected abstract boolean b(a0 a0Var) throws m2;

    protected abstract boolean c(a0 a0Var, long j8) throws m2;
}
