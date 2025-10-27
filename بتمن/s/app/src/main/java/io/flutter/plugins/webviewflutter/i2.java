package io.flutter.plugins.webviewflutter;

import android.os.Handler;
import android.os.Looper;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class i2 {

    /* renamed from: a, reason: collision with root package name */
    private final WeakHashMap<Object, Long> f12775a = new WeakHashMap<>();

    /* renamed from: b, reason: collision with root package name */
    private final HashMap<Long, WeakReference<Object>> f12776b = new HashMap<>();

    /* renamed from: c, reason: collision with root package name */
    private final HashMap<Long, Object> f12777c = new HashMap<>();

    /* renamed from: d, reason: collision with root package name */
    private final ReferenceQueue<Object> f12778d = new ReferenceQueue<>();

    /* renamed from: e, reason: collision with root package name */
    private final HashMap<WeakReference<Object>, Long> f12779e = new HashMap<>();

    /* renamed from: f, reason: collision with root package name */
    private final Handler f12780f;

    /* renamed from: g, reason: collision with root package name */
    private final a f12781g;

    /* renamed from: h, reason: collision with root package name */
    private long f12782h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f12783i;

    public interface a {
        void a(long j8);
    }

    private i2(a aVar) {
        Handler handler = new Handler(Looper.getMainLooper());
        this.f12780f = handler;
        this.f12782h = 65536L;
        this.f12783i = false;
        this.f12781g = aVar;
        handler.postDelayed(new h2(this), 30000L);
    }

    private void c(Object obj, long j8) {
        if (j8 < 0) {
            throw new IllegalArgumentException("Identifier must be >= 0.");
        }
        WeakReference<Object> weakReference = new WeakReference<>(obj, this.f12778d);
        this.f12775a.put(obj, Long.valueOf(j8));
        this.f12776b.put(Long.valueOf(j8), weakReference);
        this.f12779e.put(weakReference, Long.valueOf(j8));
        this.f12777c.put(Long.valueOf(j8), obj);
    }

    private void d() {
        if (this.f12783i) {
            throw new AssertionError("Manager has already been closed.");
        }
    }

    public static i2 i(a aVar) {
        return new i2(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        while (true) {
            WeakReference weakReference = (WeakReference) this.f12778d.poll();
            if (weakReference == null) {
                this.f12780f.postDelayed(new h2(this), 30000L);
                return;
            }
            Long lRemove = this.f12779e.remove(weakReference);
            if (lRemove != null) {
                this.f12776b.remove(lRemove);
                this.f12777c.remove(lRemove);
                this.f12781g.a(lRemove.longValue());
            }
        }
    }

    public void b(Object obj, long j8) {
        d();
        c(obj, j8);
    }

    public void e() {
        this.f12780f.removeCallbacks(new h2(this));
        this.f12783i = true;
    }

    public boolean f(Object obj) {
        d();
        return this.f12775a.containsKey(obj);
    }

    public Long g(Object obj) {
        d();
        Long l8 = this.f12775a.get(obj);
        if (l8 != null) {
            this.f12777c.put(l8, obj);
        }
        return l8;
    }

    public <T> T h(long j8) {
        d();
        WeakReference<Object> weakReference = this.f12776b.get(Long.valueOf(j8));
        return weakReference != null ? (T) weakReference.get() : (T) this.f12777c.get(Long.valueOf(j8));
    }

    public <T> T k(long j8) {
        d();
        return (T) this.f12777c.remove(Long.valueOf(j8));
    }
}
