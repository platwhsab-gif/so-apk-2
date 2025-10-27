package kotlin.jvm.internal;

/* loaded from: classes.dex */
public class g extends a implements f, y6.e {
    private final int arity;
    private final int flags;

    public g(int i8) {
        this(i8, a.NO_RECEIVER, null, null, null, 0);
    }

    public g(int i8, Object obj) {
        this(i8, obj, null, null, null, 0);
    }

    public g(int i8, Object obj, Class cls, String str, String str2, int i9) {
        super(obj, cls, str, str2, (i9 & 1) == 1);
        this.arity = i8;
        this.flags = i9 >> 1;
    }

    @Override // kotlin.jvm.internal.a
    protected y6.b computeReflected() {
        return l.a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            return getName().equals(gVar.getName()) && getSignature().equals(gVar.getSignature()) && this.flags == gVar.flags && this.arity == gVar.arity && i.a(getBoundReceiver(), gVar.getBoundReceiver()) && i.a(getOwner(), gVar.getOwner());
        }
        if (obj instanceof y6.e) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.f
    public int getArity() {
        return this.arity;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.jvm.internal.a
    public y6.e getReflected() {
        return (y6.e) super.getReflected();
    }

    public int hashCode() {
        return (((getOwner() == null ? 0 : getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    @Override // y6.e
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // y6.e
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // y6.e
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // y6.e
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // kotlin.jvm.internal.a, y6.b
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        y6.b bVarCompute = compute();
        if (bVarCompute != this) {
            return bVarCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
