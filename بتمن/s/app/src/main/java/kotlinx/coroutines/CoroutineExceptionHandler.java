package kotlinx.coroutines;

import n6.g;

/* loaded from: classes.dex */
public interface CoroutineExceptionHandler extends g.b {

    /* renamed from: e, reason: collision with root package name */
    public static final a f14056e = a.f14057g;

    public static final class a implements g.c<CoroutineExceptionHandler> {

        /* renamed from: g, reason: collision with root package name */
        static final /* synthetic */ a f14057g = new a();

        private a() {
        }
    }

    void handleException(g gVar, Throwable th);
}
