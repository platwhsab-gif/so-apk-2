package j1;

import a1.m;
import a1.o;
import java.io.IOException;
import p2.a0;
import v0.m2;

/* loaded from: classes.dex */
final class f {

    /* renamed from: a, reason: collision with root package name */
    public int f13442a;

    /* renamed from: b, reason: collision with root package name */
    public int f13443b;

    /* renamed from: c, reason: collision with root package name */
    public long f13444c;

    /* renamed from: d, reason: collision with root package name */
    public long f13445d;

    /* renamed from: e, reason: collision with root package name */
    public long f13446e;

    /* renamed from: f, reason: collision with root package name */
    public long f13447f;

    /* renamed from: g, reason: collision with root package name */
    public int f13448g;

    /* renamed from: h, reason: collision with root package name */
    public int f13449h;

    /* renamed from: i, reason: collision with root package name */
    public int f13450i;

    /* renamed from: j, reason: collision with root package name */
    public final int[] f13451j = new int[255];

    /* renamed from: k, reason: collision with root package name */
    private final a0 f13452k = new a0(255);

    f() {
    }

    public boolean a(m mVar, boolean z8) throws IOException {
        b();
        this.f13452k.K(27);
        if (!o.b(mVar, this.f13452k.d(), 0, 27, z8) || this.f13452k.E() != 1332176723) {
            return false;
        }
        int iC = this.f13452k.C();
        this.f13442a = iC;
        if (iC != 0) {
            if (z8) {
                return false;
            }
            throw m2.d("unsupported bit stream revision");
        }
        this.f13443b = this.f13452k.C();
        this.f13444c = this.f13452k.q();
        this.f13445d = this.f13452k.s();
        this.f13446e = this.f13452k.s();
        this.f13447f = this.f13452k.s();
        int iC2 = this.f13452k.C();
        this.f13448g = iC2;
        this.f13449h = iC2 + 27;
        this.f13452k.K(iC2);
        if (!o.b(mVar, this.f13452k.d(), 0, this.f13448g, z8)) {
            return false;
        }
        for (int i8 = 0; i8 < this.f13448g; i8++) {
            this.f13451j[i8] = this.f13452k.C();
            this.f13450i += this.f13451j[i8];
        }
        return true;
    }

    public void b() {
        this.f13442a = 0;
        this.f13443b = 0;
        this.f13444c = 0L;
        this.f13445d = 0L;
        this.f13446e = 0L;
        this.f13447f = 0L;
        this.f13448g = 0;
        this.f13449h = 0;
        this.f13450i = 0;
    }

    public boolean c(m mVar) throws IOException {
        return d(mVar, -1L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0053, code lost:
    
        if (r12 == (-1)) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005b, code lost:
    
        if (r11.getPosition() >= r12) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0062, code lost:
    
        if (r11.g(1) == (-1)) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0065, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean d(a1.m r11, long r12) throws java.io.IOException {
        /*
            r10 = this;
            long r0 = r11.getPosition()
            long r2 = r11.e()
            r4 = 0
            r5 = 1
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 != 0) goto L10
            r0 = 1
            goto L11
        L10:
            r0 = 0
        L11:
            p2.a.a(r0)
            p2.a0 r0 = r10.f13452k
            r1 = 4
            r0.K(r1)
        L1a:
            r2 = -1
            int r0 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r0 == 0) goto L2b
            long r6 = r11.getPosition()
            r8 = 4
            long r6 = r6 + r8
            int r0 = (r6 > r12 ? 1 : (r6 == r12 ? 0 : -1))
            if (r0 >= 0) goto L51
        L2b:
            p2.a0 r0 = r10.f13452k
            byte[] r0 = r0.d()
            boolean r0 = a1.o.b(r11, r0, r4, r1, r5)
            if (r0 == 0) goto L51
            p2.a0 r0 = r10.f13452k
            r0.O(r4)
            p2.a0 r0 = r10.f13452k
            long r2 = r0.E()
            r6 = 1332176723(0x4f676753, double:6.58182753E-315)
            int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r0 != 0) goto L4d
            r11.k()
            return r5
        L4d:
            r11.l(r5)
            goto L1a
        L51:
            int r0 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r0 == 0) goto L5d
            long r0 = r11.getPosition()
            int r6 = (r0 > r12 ? 1 : (r0 == r12 ? 0 : -1))
            if (r6 >= 0) goto L65
        L5d:
            int r0 = r11.g(r5)
            r1 = -1
            if (r0 == r1) goto L65
            goto L51
        L65:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: j1.f.d(a1.m, long):boolean");
    }
}
