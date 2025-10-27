package b7;

/* loaded from: classes.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f2963a;

    /* renamed from: b, reason: collision with root package name */
    public final u6.l<Throwable, k6.r> f2964b;

    /* JADX WARN: Multi-variable type inference failed */
    public a0(Object obj, u6.l<? super Throwable, k6.r> lVar) {
        this.f2963a = obj;
        this.f2964b = lVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return kotlin.jvm.internal.i.a(this.f2963a, a0Var.f2963a) && kotlin.jvm.internal.i.a(this.f2964b, a0Var.f2964b);
    }

    public int hashCode() {
        Object obj = this.f2963a;
        return ((obj == null ? 0 : obj.hashCode()) * 31) + this.f2964b.hashCode();
    }

    public String toString() {
        return "CompletedWithCancellation(result=" + this.f2963a + ", onCancellation=" + this.f2964b + ')';
    }
}
