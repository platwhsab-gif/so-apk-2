package kotlinx.coroutines.scheduling;

import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.internal.z;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public static final long f14168a = b0.e("kotlinx.coroutines.scheduler.resolution.ns", 100000, 0, 0, 12, null);

    /* renamed from: b, reason: collision with root package name */
    public static final int f14169b = b0.d("kotlinx.coroutines.scheduler.blocking.parallelism", 16, 0, 0, 12, null);

    /* renamed from: c, reason: collision with root package name */
    public static final int f14170c;

    /* renamed from: d, reason: collision with root package name */
    public static final int f14171d;

    /* renamed from: e, reason: collision with root package name */
    public static final long f14172e;

    /* renamed from: f, reason: collision with root package name */
    public static h f14173f;

    static {
        int iD = b0.d("kotlinx.coroutines.scheduler.core.pool.size", x6.f.a(z.a(), 2), 1, 0, 8, null);
        f14170c = iD;
        f14171d = b0.d("kotlinx.coroutines.scheduler.max.pool.size", x6.f.e(z.a() * 128, iD, 2097150), 0, 2097150, 4, null);
        f14172e = TimeUnit.SECONDS.toNanos(b0.e("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 0L, 0L, 12, null));
        f14173f = f.f14162a;
    }
}
