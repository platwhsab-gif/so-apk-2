package kotlinx.coroutines.internal;

import b7.f2;

/* loaded from: classes.dex */
final class f0 {

    /* renamed from: a, reason: collision with root package name */
    public final n6.g f14080a;

    /* renamed from: b, reason: collision with root package name */
    private final Object[] f14081b;

    /* renamed from: c, reason: collision with root package name */
    private final f2<Object>[] f14082c;

    /* renamed from: d, reason: collision with root package name */
    private int f14083d;

    public f0(n6.g gVar, int i8) {
        this.f14080a = gVar;
        this.f14081b = new Object[i8];
        this.f14082c = new f2[i8];
    }

    public final void a(f2<?> f2Var, Object obj) {
        Object[] objArr = this.f14081b;
        int i8 = this.f14083d;
        objArr[i8] = obj;
        f2<Object>[] f2VarArr = this.f14082c;
        this.f14083d = i8 + 1;
        f2VarArr[i8] = f2Var;
    }

    public final void b(n6.g gVar) {
        int length = this.f14082c.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i8 = length - 1;
            f2<Object> f2Var = this.f14082c[length];
            kotlin.jvm.internal.i.c(f2Var);
            f2Var.K(gVar, this.f14081b[length]);
            if (i8 < 0) {
                return;
            } else {
                length = i8;
            }
        }
    }
}
