package kotlinx.coroutines.internal;

import b7.r0;

/* loaded from: classes.dex */
public abstract class u {
    public abstract c<?> a();

    public final boolean b(u uVar) {
        c<?> cVarA;
        c<?> cVarA2 = a();
        return (cVarA2 == null || (cVarA = uVar.a()) == null || cVarA2.f() >= cVarA.f()) ? false : true;
    }

    public abstract Object c(Object obj);

    public String toString() {
        return r0.a(this) + '@' + r0.b(this);
    }
}
