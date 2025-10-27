package kotlinx.coroutines.scheduling;

import b7.g0;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.internal.z;

/* loaded from: classes.dex */
public final class b extends c {

    /* renamed from: n, reason: collision with root package name */
    public static final b f14149n;

    /* renamed from: o, reason: collision with root package name */
    private static final g0 f14150o;

    static {
        b bVar = new b();
        f14149n = bVar;
        f14150o = new e(bVar, b0.d("kotlinx.coroutines.io.parallelism", x6.f.a(64, z.a()), 0, 0, 12, null), "Dispatchers.IO", 1);
    }

    private b() {
        super(0, 0, null, 7, null);
    }

    public final g0 W() {
        return f14150o;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // b7.g0
    public String toString() {
        return "Dispatchers.Default";
    }
}
