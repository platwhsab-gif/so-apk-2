package y0;

import java.util.ArrayDeque;
import y0.f;
import y0.g;
import y0.h;

/* loaded from: classes.dex */
public abstract class j<I extends g, O extends h, E extends f> implements d<I, O, E> {

    /* renamed from: a, reason: collision with root package name */
    private final Thread f19003a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f19004b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private final ArrayDeque<I> f19005c = new ArrayDeque<>();

    /* renamed from: d, reason: collision with root package name */
    private final ArrayDeque<O> f19006d = new ArrayDeque<>();

    /* renamed from: e, reason: collision with root package name */
    private final I[] f19007e;

    /* renamed from: f, reason: collision with root package name */
    private final O[] f19008f;

    /* renamed from: g, reason: collision with root package name */
    private int f19009g;

    /* renamed from: h, reason: collision with root package name */
    private int f19010h;

    /* renamed from: i, reason: collision with root package name */
    private I f19011i;

    /* renamed from: j, reason: collision with root package name */
    private E f19012j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f19013k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f19014l;

    /* renamed from: m, reason: collision with root package name */
    private int f19015m;

    class a extends Thread {
        a(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            j.this.u();
        }
    }

    protected j(I[] iArr, O[] oArr) {
        this.f19007e = iArr;
        this.f19009g = iArr.length;
        for (int i8 = 0; i8 < this.f19009g; i8++) {
            ((I[]) this.f19007e)[i8] = h();
        }
        this.f19008f = oArr;
        this.f19010h = oArr.length;
        for (int i9 = 0; i9 < this.f19010h; i9++) {
            ((O[]) this.f19008f)[i9] = i();
        }
        a aVar = new a("ExoPlayer:SimpleDecoder");
        this.f19003a = aVar;
        aVar.start();
    }

    private boolean g() {
        return !this.f19005c.isEmpty() && this.f19010h > 0;
    }

    private boolean l() throws InterruptedException {
        E e8;
        synchronized (this.f19004b) {
            while (!this.f19014l && !g()) {
                this.f19004b.wait();
            }
            if (this.f19014l) {
                return false;
            }
            I iRemoveFirst = this.f19005c.removeFirst();
            O[] oArr = this.f19008f;
            int i8 = this.f19010h - 1;
            this.f19010h = i8;
            O o8 = oArr[i8];
            boolean z8 = this.f19013k;
            this.f19013k = false;
            if (iRemoveFirst.q()) {
                o8.j(4);
            } else {
                if (iRemoveFirst.p()) {
                    o8.j(Integer.MIN_VALUE);
                }
                if (iRemoveFirst.r()) {
                    o8.j(134217728);
                }
                try {
                    e8 = (E) k(iRemoveFirst, o8, z8);
                } catch (OutOfMemoryError | RuntimeException e9) {
                    e8 = (E) j(e9);
                }
                if (e8 != null) {
                    synchronized (this.f19004b) {
                        this.f19012j = e8;
                    }
                    return false;
                }
            }
            synchronized (this.f19004b) {
                if (this.f19013k) {
                    o8.u();
                    r(iRemoveFirst);
                } else if (o8.p()) {
                    this.f19015m++;
                    o8.u();
                    r(iRemoveFirst);
                } else {
                    o8.f18997i = this.f19015m;
                    this.f19015m = 0;
                    this.f19006d.addLast(o8);
                    r(iRemoveFirst);
                }
            }
            return true;
        }
    }

    private void o() {
        if (g()) {
            this.f19004b.notify();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: E extends y0.f */
    private void p() throws E, f {
        E e8 = this.f19012j;
        if (e8 != null) {
            throw e8;
        }
    }

    private void r(I i8) {
        i8.k();
        I[] iArr = this.f19007e;
        int i9 = this.f19009g;
        this.f19009g = i9 + 1;
        iArr[i9] = i8;
    }

    private void t(O o8) {
        o8.k();
        O[] oArr = this.f19008f;
        int i8 = this.f19010h;
        this.f19010h = i8 + 1;
        oArr[i8] = o8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        do {
            try {
            } catch (InterruptedException e8) {
                throw new IllegalStateException(e8);
            }
        } while (l());
    }

    @Override // y0.d
    public void a() {
        synchronized (this.f19004b) {
            this.f19014l = true;
            this.f19004b.notify();
        }
        try {
            this.f19003a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // y0.d
    public final void flush() {
        synchronized (this.f19004b) {
            this.f19013k = true;
            this.f19015m = 0;
            I i8 = this.f19011i;
            if (i8 != null) {
                r(i8);
                this.f19011i = null;
            }
            while (!this.f19005c.isEmpty()) {
                r(this.f19005c.removeFirst());
            }
            while (!this.f19006d.isEmpty()) {
                this.f19006d.removeFirst().u();
            }
        }
    }

    protected abstract I h();

    protected abstract O i();

    protected abstract E j(Throwable th);

    protected abstract E k(I i8, O o8, boolean z8);

    @Override // y0.d
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final I d() throws f {
        I i8;
        synchronized (this.f19004b) {
            p();
            p2.a.f(this.f19011i == null);
            int i9 = this.f19009g;
            if (i9 == 0) {
                i8 = null;
            } else {
                I[] iArr = this.f19007e;
                int i10 = i9 - 1;
                this.f19009g = i10;
                i8 = iArr[i10];
            }
            this.f19011i = i8;
        }
        return i8;
    }

    @Override // y0.d
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final O c() throws f {
        synchronized (this.f19004b) {
            p();
            if (this.f19006d.isEmpty()) {
                return null;
            }
            return this.f19006d.removeFirst();
        }
    }

    @Override // y0.d
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public final void e(I i8) throws f {
        synchronized (this.f19004b) {
            p();
            p2.a.a(i8 == this.f19011i);
            this.f19005c.addLast(i8);
            o();
            this.f19011i = null;
        }
    }

    protected void s(O o8) {
        synchronized (this.f19004b) {
            t(o8);
            o();
        }
    }

    protected final void v(int i8) {
        p2.a.f(this.f19009g == this.f19007e.length);
        for (I i9 : this.f19007e) {
            i9.v(i8);
        }
    }
}
