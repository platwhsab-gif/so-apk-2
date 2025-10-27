package u1;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: h, reason: collision with root package name */
    private static final AtomicLong f16942h = new AtomicLong();

    /* renamed from: a, reason: collision with root package name */
    public final long f16943a;

    /* renamed from: b, reason: collision with root package name */
    public final o2.p f16944b;

    /* renamed from: c, reason: collision with root package name */
    public final Uri f16945c;

    /* renamed from: d, reason: collision with root package name */
    public final Map<String, List<String>> f16946d;

    /* renamed from: e, reason: collision with root package name */
    public final long f16947e;

    /* renamed from: f, reason: collision with root package name */
    public final long f16948f;

    /* renamed from: g, reason: collision with root package name */
    public final long f16949g;

    public q(long j8, o2.p pVar, long j9) {
        this(j8, pVar, pVar.f15246a, Collections.emptyMap(), j9, 0L, 0L);
    }

    public q(long j8, o2.p pVar, Uri uri, Map<String, List<String>> map, long j9, long j10, long j11) {
        this.f16943a = j8;
        this.f16944b = pVar;
        this.f16945c = uri;
        this.f16946d = map;
        this.f16947e = j9;
        this.f16948f = j10;
        this.f16949g = j11;
    }

    public static long a() {
        return f16942h.getAndIncrement();
    }
}
