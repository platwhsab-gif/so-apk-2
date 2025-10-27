package w0;

import android.media.metrics.LogSessionId;

/* loaded from: classes.dex */
public final class u1 {

    /* renamed from: b, reason: collision with root package name */
    public static final u1 f18205b;

    /* renamed from: a, reason: collision with root package name */
    private final a f18206a;

    private static final class a {

        /* renamed from: b, reason: collision with root package name */
        public static final a f18207b = new a(LogSessionId.LOG_SESSION_ID_NONE);

        /* renamed from: a, reason: collision with root package name */
        public final LogSessionId f18208a;

        public a(LogSessionId logSessionId) {
            this.f18208a = logSessionId;
        }
    }

    static {
        f18205b = p2.m0.f15859a < 31 ? new u1() : new u1(a.f18207b);
    }

    public u1() {
        this((a) null);
        p2.a.f(p2.m0.f15859a < 31);
    }

    public u1(LogSessionId logSessionId) {
        this(new a(logSessionId));
    }

    private u1(a aVar) {
        this.f18206a = aVar;
    }

    public LogSessionId a() {
        return ((a) p2.a.e(this.f18206a)).f18208a;
    }
}
