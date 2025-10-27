package v0;

import android.os.Looper;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
public final class y2 {

    /* renamed from: a, reason: collision with root package name */
    private final b f17721a;

    /* renamed from: b, reason: collision with root package name */
    private final a f17722b;

    /* renamed from: c, reason: collision with root package name */
    private final p2.d f17723c;

    /* renamed from: d, reason: collision with root package name */
    private final r3 f17724d;

    /* renamed from: e, reason: collision with root package name */
    private int f17725e;

    /* renamed from: f, reason: collision with root package name */
    private Object f17726f;

    /* renamed from: g, reason: collision with root package name */
    private Looper f17727g;

    /* renamed from: h, reason: collision with root package name */
    private int f17728h;

    /* renamed from: i, reason: collision with root package name */
    private long f17729i = -9223372036854775807L;

    /* renamed from: j, reason: collision with root package name */
    private boolean f17730j = true;

    /* renamed from: k, reason: collision with root package name */
    private boolean f17731k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f17732l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f17733m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f17734n;

    public interface a {
        void a(y2 y2Var);
    }

    public interface b {
        void r(int i8, Object obj) throws r;
    }

    public y2(a aVar, b bVar, r3 r3Var, int i8, p2.d dVar, Looper looper) {
        this.f17722b = aVar;
        this.f17721a = bVar;
        this.f17724d = r3Var;
        this.f17727g = looper;
        this.f17723c = dVar;
        this.f17728h = i8;
    }

    public synchronized boolean a(long j8) throws InterruptedException, TimeoutException {
        boolean z8;
        p2.a.f(this.f17731k);
        p2.a.f(this.f17727g.getThread() != Thread.currentThread());
        long jA = this.f17723c.a() + j8;
        while (true) {
            z8 = this.f17733m;
            if (z8 || j8 <= 0) {
                break;
            }
            this.f17723c.d();
            wait(j8);
            j8 = jA - this.f17723c.a();
        }
        if (!z8) {
            throw new TimeoutException("Message delivery timed out.");
        }
        return this.f17732l;
    }

    public boolean b() {
        return this.f17730j;
    }

    public Looper c() {
        return this.f17727g;
    }

    public int d() {
        return this.f17728h;
    }

    public Object e() {
        return this.f17726f;
    }

    public long f() {
        return this.f17729i;
    }

    public b g() {
        return this.f17721a;
    }

    public r3 h() {
        return this.f17724d;
    }

    public int i() {
        return this.f17725e;
    }

    public synchronized boolean j() {
        return this.f17734n;
    }

    public synchronized void k(boolean z8) {
        this.f17732l = z8 | this.f17732l;
        this.f17733m = true;
        notifyAll();
    }

    public y2 l() {
        p2.a.f(!this.f17731k);
        if (this.f17729i == -9223372036854775807L) {
            p2.a.a(this.f17730j);
        }
        this.f17731k = true;
        this.f17722b.a(this);
        return this;
    }

    public y2 m(Object obj) {
        p2.a.f(!this.f17731k);
        this.f17726f = obj;
        return this;
    }

    public y2 n(int i8) {
        p2.a.f(!this.f17731k);
        this.f17725e = i8;
        return this;
    }
}
