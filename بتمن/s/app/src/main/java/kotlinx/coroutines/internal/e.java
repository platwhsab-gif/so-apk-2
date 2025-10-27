package kotlinx.coroutines.internal;

import b7.m0;

/* loaded from: classes.dex */
public final class e implements m0 {

    /* renamed from: g, reason: collision with root package name */
    private final n6.g f14074g;

    public e(n6.g gVar) {
        this.f14074g = gVar;
    }

    @Override // b7.m0
    public n6.g d() {
        return this.f14074g;
    }

    public String toString() {
        return "CoroutineScope(coroutineContext=" + d() + ')';
    }
}
