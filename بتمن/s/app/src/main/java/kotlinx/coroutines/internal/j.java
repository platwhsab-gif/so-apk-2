package kotlinx.coroutines.internal;

import k6.l;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    private static final boolean f14096a;

    static {
        Object objA;
        try {
            l.a aVar = k6.l.f14028g;
            objA = k6.l.a(Class.forName("android.os.Build"));
        } catch (Throwable th) {
            l.a aVar2 = k6.l.f14028g;
            objA = k6.l.a(k6.m.a(th));
        }
        f14096a = k6.l.d(objA);
    }

    public static final boolean a() {
        return f14096a;
    }
}
