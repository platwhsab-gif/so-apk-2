package b7;

/* loaded from: classes.dex */
final class y {

    /* renamed from: a, reason: collision with root package name */
    public final Object f3054a;

    /* renamed from: b, reason: collision with root package name */
    public final i f3055b;

    /* renamed from: c, reason: collision with root package name */
    public final u6.l<Throwable, k6.r> f3056c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f3057d;

    /* renamed from: e, reason: collision with root package name */
    public final Throwable f3058e;

    /* JADX WARN: Multi-variable type inference failed */
    public y(Object obj, i iVar, u6.l<? super Throwable, k6.r> lVar, Object obj2, Throwable th) {
        this.f3054a = obj;
        this.f3055b = iVar;
        this.f3056c = lVar;
        this.f3057d = obj2;
        this.f3058e = th;
    }

    public /* synthetic */ y(Object obj, i iVar, u6.l lVar, Object obj2, Throwable th, int i8, kotlin.jvm.internal.e eVar) {
        this(obj, (i8 & 2) != 0 ? null : iVar, (i8 & 4) != 0 ? null : lVar, (i8 & 8) != 0 ? null : obj2, (i8 & 16) != 0 ? null : th);
    }

    public static /* synthetic */ y b(y yVar, Object obj, i iVar, u6.l lVar, Object obj2, Throwable th, int i8, Object obj3) {
        if ((i8 & 1) != 0) {
            obj = yVar.f3054a;
        }
        if ((i8 & 2) != 0) {
            iVar = yVar.f3055b;
        }
        i iVar2 = iVar;
        if ((i8 & 4) != 0) {
            lVar = yVar.f3056c;
        }
        u6.l lVar2 = lVar;
        if ((i8 & 8) != 0) {
            obj2 = yVar.f3057d;
        }
        Object obj4 = obj2;
        if ((i8 & 16) != 0) {
            th = yVar.f3058e;
        }
        return yVar.a(obj, iVar2, lVar2, obj4, th);
    }

    public final y a(Object obj, i iVar, u6.l<? super Throwable, k6.r> lVar, Object obj2, Throwable th) {
        return new y(obj, iVar, lVar, obj2, th);
    }

    public final boolean c() {
        return this.f3058e != null;
    }

    public final void d(m<?> mVar, Throwable th) {
        i iVar = this.f3055b;
        if (iVar != null) {
            mVar.n(iVar, th);
        }
        u6.l<Throwable, k6.r> lVar = this.f3056c;
        if (lVar == null) {
            return;
        }
        mVar.p(lVar, th);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return kotlin.jvm.internal.i.a(this.f3054a, yVar.f3054a) && kotlin.jvm.internal.i.a(this.f3055b, yVar.f3055b) && kotlin.jvm.internal.i.a(this.f3056c, yVar.f3056c) && kotlin.jvm.internal.i.a(this.f3057d, yVar.f3057d) && kotlin.jvm.internal.i.a(this.f3058e, yVar.f3058e);
    }

    public int hashCode() {
        Object obj = this.f3054a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        i iVar = this.f3055b;
        int iHashCode2 = (iHashCode + (iVar == null ? 0 : iVar.hashCode())) * 31;
        u6.l<Throwable, k6.r> lVar = this.f3056c;
        int iHashCode3 = (iHashCode2 + (lVar == null ? 0 : lVar.hashCode())) * 31;
        Object obj2 = this.f3057d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f3058e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public String toString() {
        return "CompletedContinuation(result=" + this.f3054a + ", cancelHandler=" + this.f3055b + ", onCancellation=" + this.f3056c + ", idempotentResume=" + this.f3057d + ", cancelCause=" + this.f3058e + ')';
    }
}
