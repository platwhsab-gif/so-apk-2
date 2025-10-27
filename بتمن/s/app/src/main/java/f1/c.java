package f1;

import a1.m;
import a1.w;

/* loaded from: classes.dex */
final class c extends w {

    /* renamed from: b, reason: collision with root package name */
    private final long f11487b;

    public c(m mVar, long j8) {
        super(mVar);
        p2.a.a(mVar.getPosition() >= j8);
        this.f11487b = j8;
    }

    @Override // a1.w, a1.m
    public long a() {
        return super.a() - this.f11487b;
    }

    @Override // a1.w, a1.m
    public long e() {
        return super.e() - this.f11487b;
    }

    @Override // a1.w, a1.m
    public long getPosition() {
        return super.getPosition() - this.f11487b;
    }
}
