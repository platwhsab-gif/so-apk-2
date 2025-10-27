package kotlin.coroutines.jvm.internal;

import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public abstract class k extends d implements kotlin.jvm.internal.f<Object> {
    private final int arity;

    public k(int i8) {
        this(i8, null);
    }

    public k(int i8, n6.d<Object> dVar) {
        super(dVar);
        this.arity = i8;
    }

    @Override // kotlin.jvm.internal.f
    public int getArity() {
        return this.arity;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        String strD = l.d(this);
        kotlin.jvm.internal.i.d(strD, "renderLambdaToString(this)");
        return strD;
    }
}
