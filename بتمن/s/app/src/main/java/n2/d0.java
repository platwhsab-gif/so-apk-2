package n2;

import p2.m0;
import v0.g3;
import v0.w3;

/* loaded from: classes.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f14919a;

    /* renamed from: b, reason: collision with root package name */
    public final g3[] f14920b;

    /* renamed from: c, reason: collision with root package name */
    public final t[] f14921c;

    /* renamed from: d, reason: collision with root package name */
    public final w3 f14922d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f14923e;

    public d0(g3[] g3VarArr, t[] tVarArr, w3 w3Var, Object obj) {
        this.f14920b = g3VarArr;
        this.f14921c = (t[]) tVarArr.clone();
        this.f14922d = w3Var;
        this.f14923e = obj;
        this.f14919a = g3VarArr.length;
    }

    public boolean a(d0 d0Var) {
        if (d0Var == null || d0Var.f14921c.length != this.f14921c.length) {
            return false;
        }
        for (int i8 = 0; i8 < this.f14921c.length; i8++) {
            if (!b(d0Var, i8)) {
                return false;
            }
        }
        return true;
    }

    public boolean b(d0 d0Var, int i8) {
        return d0Var != null && m0.c(this.f14920b[i8], d0Var.f14920b[i8]) && m0.c(this.f14921c[i8], d0Var.f14921c[i8]);
    }

    public boolean c(int i8) {
        return this.f14920b[i8] != null;
    }
}
