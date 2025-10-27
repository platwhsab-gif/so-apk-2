package o2;

import java.util.Arrays;
import o2.b;

/* loaded from: classes.dex */
public final class q implements b {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f15271a;

    /* renamed from: b, reason: collision with root package name */
    private final int f15272b;

    /* renamed from: c, reason: collision with root package name */
    private final byte[] f15273c;

    /* renamed from: d, reason: collision with root package name */
    private int f15274d;

    /* renamed from: e, reason: collision with root package name */
    private int f15275e;

    /* renamed from: f, reason: collision with root package name */
    private int f15276f;

    /* renamed from: g, reason: collision with root package name */
    private a[] f15277g;

    public q(boolean z8, int i8) {
        this(z8, i8, 0);
    }

    public q(boolean z8, int i8, int i9) {
        p2.a.a(i8 > 0);
        p2.a.a(i9 >= 0);
        this.f15271a = z8;
        this.f15272b = i8;
        this.f15276f = i9;
        this.f15277g = new a[i9 + 100];
        if (i9 <= 0) {
            this.f15273c = null;
            return;
        }
        this.f15273c = new byte[i9 * i8];
        for (int i10 = 0; i10 < i9; i10++) {
            this.f15277g[i10] = new a(this.f15273c, i10 * i8);
        }
    }

    @Override // o2.b
    public synchronized void a(b.a aVar) {
        while (aVar != null) {
            a[] aVarArr = this.f15277g;
            int i8 = this.f15276f;
            this.f15276f = i8 + 1;
            aVarArr[i8] = aVar.a();
            this.f15275e--;
            aVar = aVar.next();
        }
        notifyAll();
    }

    @Override // o2.b
    public synchronized a b() {
        a aVar;
        this.f15275e++;
        int i8 = this.f15276f;
        if (i8 > 0) {
            a[] aVarArr = this.f15277g;
            int i9 = i8 - 1;
            this.f15276f = i9;
            aVar = (a) p2.a.e(aVarArr[i9]);
            this.f15277g[this.f15276f] = null;
        } else {
            aVar = new a(new byte[this.f15272b], 0);
            int i10 = this.f15275e;
            a[] aVarArr2 = this.f15277g;
            if (i10 > aVarArr2.length) {
                this.f15277g = (a[]) Arrays.copyOf(aVarArr2, aVarArr2.length * 2);
            }
        }
        return aVar;
    }

    @Override // o2.b
    public synchronized void c(a aVar) {
        a[] aVarArr = this.f15277g;
        int i8 = this.f15276f;
        this.f15276f = i8 + 1;
        aVarArr[i8] = aVar;
        this.f15275e--;
        notifyAll();
    }

    @Override // o2.b
    public synchronized void d() {
        int i8 = 0;
        int iMax = Math.max(0, p2.m0.l(this.f15274d, this.f15272b) - this.f15275e);
        int i9 = this.f15276f;
        if (iMax >= i9) {
            return;
        }
        if (this.f15273c != null) {
            int i10 = i9 - 1;
            while (i8 <= i10) {
                a aVar = (a) p2.a.e(this.f15277g[i8]);
                if (aVar.f15142a == this.f15273c) {
                    i8++;
                } else {
                    a aVar2 = (a) p2.a.e(this.f15277g[i10]);
                    if (aVar2.f15142a != this.f15273c) {
                        i10--;
                    } else {
                        a[] aVarArr = this.f15277g;
                        aVarArr[i8] = aVar2;
                        aVarArr[i10] = aVar;
                        i10--;
                        i8++;
                    }
                }
            }
            iMax = Math.max(iMax, i8);
            if (iMax >= this.f15276f) {
                return;
            }
        }
        Arrays.fill(this.f15277g, iMax, this.f15276f, (Object) null);
        this.f15276f = iMax;
    }

    @Override // o2.b
    public int e() {
        return this.f15272b;
    }

    public synchronized int f() {
        return this.f15275e * this.f15272b;
    }

    public synchronized void g() {
        if (this.f15271a) {
            h(0);
        }
    }

    public synchronized void h(int i8) {
        boolean z8 = i8 < this.f15274d;
        this.f15274d = i8;
        if (z8) {
            d();
        }
    }
}
