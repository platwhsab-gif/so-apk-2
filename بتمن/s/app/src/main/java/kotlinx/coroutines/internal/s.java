package kotlinx.coroutines.internal;

import b7.z1;

/* loaded from: classes.dex */
final class s extends z1 {

    /* renamed from: h, reason: collision with root package name */
    private final Throwable f14118h;

    /* renamed from: i, reason: collision with root package name */
    private final String f14119i;

    public s(Throwable th, String str) {
        this.f14118h = th;
        this.f14119i = str;
    }

    private final Void X() {
        String strK;
        if (this.f14118h == null) {
            r.c();
            throw new k6.d();
        }
        String str = this.f14119i;
        String str2 = "";
        if (str != null && (strK = kotlin.jvm.internal.i.k(". ", str)) != null) {
            str2 = strK;
        }
        throw new IllegalStateException(kotlin.jvm.internal.i.k("Module with the Main dispatcher had failed to initialize", str2), this.f14118h);
    }

    @Override // b7.g0
    public boolean N(n6.g gVar) {
        X();
        throw new k6.d();
    }

    @Override // b7.z1
    public z1 U() {
        return this;
    }

    @Override // b7.g0
    /* renamed from: W, reason: merged with bridge method [inline-methods] */
    public Void M(n6.g gVar, Runnable runnable) {
        X();
        throw new k6.d();
    }

    @Override // b7.z1, b7.g0
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Dispatchers.Main[missing");
        Throwable th = this.f14118h;
        sb.append(th != null ? kotlin.jvm.internal.i.k(", cause=", th) : "");
        sb.append(']');
        return sb.toString();
    }
}
