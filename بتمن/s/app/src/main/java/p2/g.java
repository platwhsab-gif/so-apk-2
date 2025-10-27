package p2;

/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private final d f15824a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f15825b;

    public g() {
        this(d.f15806a);
    }

    public g(d dVar) {
        this.f15824a = dVar;
    }

    public synchronized void a() throws InterruptedException {
        while (!this.f15825b) {
            wait();
        }
    }

    public synchronized void b() {
        boolean z8 = false;
        while (!this.f15825b) {
            try {
                wait();
            } catch (InterruptedException unused) {
                z8 = true;
            }
        }
        if (z8) {
            Thread.currentThread().interrupt();
        }
    }

    public synchronized boolean c() {
        boolean z8;
        z8 = this.f15825b;
        this.f15825b = false;
        return z8;
    }

    public synchronized boolean d() {
        return this.f15825b;
    }

    public synchronized boolean e() {
        if (this.f15825b) {
            return false;
        }
        this.f15825b = true;
        notifyAll();
        return true;
    }
}
