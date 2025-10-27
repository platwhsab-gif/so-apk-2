package kotlin.coroutines.jvm.internal;

/* loaded from: classes.dex */
public final class c implements n6.d<Object> {

    /* renamed from: g, reason: collision with root package name */
    public static final c f14036g = new c();

    private c() {
    }

    @Override // n6.d
    public n6.g getContext() {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    @Override // n6.d
    public void resumeWith(Object obj) {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    public String toString() {
        return "This continuation is already complete";
    }
}
