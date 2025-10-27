package o0;

import android.os.SystemClock;

/* loaded from: classes.dex */
public interface b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f15134a = new a();

    static class a implements b {
        a() {
        }

        @Override // o0.b
        public long a() {
            return SystemClock.elapsedRealtime();
        }

        @Override // o0.b
        public long b() {
            return System.currentTimeMillis();
        }
    }

    long a();

    long b();
}
