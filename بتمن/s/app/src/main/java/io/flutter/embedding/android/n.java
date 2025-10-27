package io.flutter.embedding.android;

import android.util.LongSparseArray;
import android.view.MotionEvent;
import java.util.PriorityQueue;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: c, reason: collision with root package name */
    private static n f12434c;

    /* renamed from: a, reason: collision with root package name */
    private final LongSparseArray<MotionEvent> f12435a = new LongSparseArray<>();

    /* renamed from: b, reason: collision with root package name */
    private final PriorityQueue<Long> f12436b = new PriorityQueue<>();

    public static class a {

        /* renamed from: b, reason: collision with root package name */
        private static final AtomicLong f12437b = new AtomicLong(0);

        /* renamed from: a, reason: collision with root package name */
        private final long f12438a;

        private a(long j8) {
            this.f12438a = j8;
        }

        public static a b() {
            return c(f12437b.incrementAndGet());
        }

        public static a c(long j8) {
            return new a(j8);
        }

        public long d() {
            return this.f12438a;
        }
    }

    private n() {
    }

    public static n a() {
        if (f12434c == null) {
            f12434c = new n();
        }
        return f12434c;
    }

    public MotionEvent b(a aVar) {
        while (!this.f12436b.isEmpty() && this.f12436b.peek().longValue() < aVar.f12438a) {
            this.f12435a.remove(this.f12436b.poll().longValue());
        }
        if (!this.f12436b.isEmpty() && this.f12436b.peek().longValue() == aVar.f12438a) {
            this.f12436b.poll();
        }
        MotionEvent motionEvent = this.f12435a.get(aVar.f12438a);
        this.f12435a.remove(aVar.f12438a);
        return motionEvent;
    }

    public a c(MotionEvent motionEvent) {
        a aVarB = a.b();
        this.f12435a.put(aVarB.f12438a, MotionEvent.obtain(motionEvent));
        this.f12436b.add(Long.valueOf(aVarB.f12438a));
        return aVarB;
    }
}
