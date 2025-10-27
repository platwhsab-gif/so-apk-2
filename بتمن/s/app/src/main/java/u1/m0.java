package u1;

import a1.e0;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import o2.b;
import u1.o0;

/* loaded from: classes.dex */
class m0 {

    /* renamed from: a, reason: collision with root package name */
    private final o2.b f16893a;

    /* renamed from: b, reason: collision with root package name */
    private final int f16894b;

    /* renamed from: c, reason: collision with root package name */
    private final p2.a0 f16895c;

    /* renamed from: d, reason: collision with root package name */
    private a f16896d;

    /* renamed from: e, reason: collision with root package name */
    private a f16897e;

    /* renamed from: f, reason: collision with root package name */
    private a f16898f;

    /* renamed from: g, reason: collision with root package name */
    private long f16899g;

    private static final class a implements b.a {

        /* renamed from: a, reason: collision with root package name */
        public long f16900a;

        /* renamed from: b, reason: collision with root package name */
        public long f16901b;

        /* renamed from: c, reason: collision with root package name */
        public o2.a f16902c;

        /* renamed from: d, reason: collision with root package name */
        public a f16903d;

        public a(long j8, int i8) {
            d(j8, i8);
        }

        @Override // o2.b.a
        public o2.a a() {
            return (o2.a) p2.a.e(this.f16902c);
        }

        public a b() {
            this.f16902c = null;
            a aVar = this.f16903d;
            this.f16903d = null;
            return aVar;
        }

        public void c(o2.a aVar, a aVar2) {
            this.f16902c = aVar;
            this.f16903d = aVar2;
        }

        public void d(long j8, int i8) {
            p2.a.f(this.f16902c == null);
            this.f16900a = j8;
            this.f16901b = j8 + i8;
        }

        public int e(long j8) {
            return ((int) (j8 - this.f16900a)) + this.f16902c.f15143b;
        }

        @Override // o2.b.a
        public b.a next() {
            a aVar = this.f16903d;
            if (aVar == null || aVar.f16902c == null) {
                return null;
            }
            return aVar;
        }
    }

    public m0(o2.b bVar) {
        this.f16893a = bVar;
        int iE = bVar.e();
        this.f16894b = iE;
        this.f16895c = new p2.a0(32);
        a aVar = new a(0L, iE);
        this.f16896d = aVar;
        this.f16897e = aVar;
        this.f16898f = aVar;
    }

    private void a(a aVar) {
        if (aVar.f16902c == null) {
            return;
        }
        this.f16893a.a(aVar);
        aVar.b();
    }

    private static a d(a aVar, long j8) {
        while (j8 >= aVar.f16901b) {
            aVar = aVar.f16903d;
        }
        return aVar;
    }

    private void g(int i8) {
        long j8 = this.f16899g + i8;
        this.f16899g = j8;
        a aVar = this.f16898f;
        if (j8 == aVar.f16901b) {
            this.f16898f = aVar.f16903d;
        }
    }

    private int h(int i8) {
        a aVar = this.f16898f;
        if (aVar.f16902c == null) {
            aVar.c(this.f16893a.b(), new a(this.f16898f.f16901b, this.f16894b));
        }
        return Math.min(i8, (int) (this.f16898f.f16901b - this.f16899g));
    }

    private static a i(a aVar, long j8, ByteBuffer byteBuffer, int i8) {
        a aVarD = d(aVar, j8);
        while (i8 > 0) {
            int iMin = Math.min(i8, (int) (aVarD.f16901b - j8));
            byteBuffer.put(aVarD.f16902c.f15142a, aVarD.e(j8), iMin);
            i8 -= iMin;
            j8 += iMin;
            if (j8 == aVarD.f16901b) {
                aVarD = aVarD.f16903d;
            }
        }
        return aVarD;
    }

    private static a j(a aVar, long j8, byte[] bArr, int i8) {
        a aVarD = d(aVar, j8);
        int i9 = i8;
        while (i9 > 0) {
            int iMin = Math.min(i9, (int) (aVarD.f16901b - j8));
            System.arraycopy(aVarD.f16902c.f15142a, aVarD.e(j8), bArr, i8 - i9, iMin);
            i9 -= iMin;
            j8 += iMin;
            if (j8 == aVarD.f16901b) {
                aVarD = aVarD.f16903d;
            }
        }
        return aVarD;
    }

    private static a k(a aVar, y0.g gVar, o0.b bVar, p2.a0 a0Var) {
        int I;
        long j8 = bVar.f16933b;
        a0Var.K(1);
        a aVarJ = j(aVar, j8, a0Var.d(), 1);
        long j9 = j8 + 1;
        byte b8 = a0Var.d()[0];
        boolean z8 = (b8 & 128) != 0;
        int i8 = b8 & 127;
        y0.c cVar = gVar.f18987h;
        byte[] bArr = cVar.f18963a;
        if (bArr == null) {
            cVar.f18963a = new byte[16];
        } else {
            Arrays.fill(bArr, (byte) 0);
        }
        a aVarJ2 = j(aVarJ, j9, cVar.f18963a, i8);
        long j10 = j9 + i8;
        if (z8) {
            a0Var.K(2);
            aVarJ2 = j(aVarJ2, j10, a0Var.d(), 2);
            j10 += 2;
            I = a0Var.I();
        } else {
            I = 1;
        }
        int[] iArr = cVar.f18966d;
        if (iArr == null || iArr.length < I) {
            iArr = new int[I];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = cVar.f18967e;
        if (iArr3 == null || iArr3.length < I) {
            iArr3 = new int[I];
        }
        int[] iArr4 = iArr3;
        if (z8) {
            int i9 = I * 6;
            a0Var.K(i9);
            aVarJ2 = j(aVarJ2, j10, a0Var.d(), i9);
            j10 += i9;
            a0Var.O(0);
            for (int i10 = 0; i10 < I; i10++) {
                iArr2[i10] = a0Var.I();
                iArr4[i10] = a0Var.G();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = bVar.f16932a - ((int) (j10 - bVar.f16933b));
        }
        e0.a aVar2 = (e0.a) p2.m0.j(bVar.f16934c);
        cVar.c(I, iArr2, iArr4, aVar2.f118b, cVar.f18963a, aVar2.f117a, aVar2.f119c, aVar2.f120d);
        long j11 = bVar.f16933b;
        int i11 = (int) (j10 - j11);
        bVar.f16933b = j11 + i11;
        bVar.f16932a -= i11;
        return aVarJ2;
    }

    private static a l(a aVar, y0.g gVar, o0.b bVar, p2.a0 a0Var) {
        long j8;
        ByteBuffer byteBuffer;
        if (gVar.x()) {
            aVar = k(aVar, gVar, bVar, a0Var);
        }
        if (gVar.o()) {
            a0Var.K(4);
            a aVarJ = j(aVar, bVar.f16933b, a0Var.d(), 4);
            int iG = a0Var.G();
            bVar.f16933b += 4;
            bVar.f16932a -= 4;
            gVar.v(iG);
            aVar = i(aVarJ, bVar.f16933b, gVar.f18988i, iG);
            bVar.f16933b += iG;
            int i8 = bVar.f16932a - iG;
            bVar.f16932a = i8;
            gVar.z(i8);
            j8 = bVar.f16933b;
            byteBuffer = gVar.f18991l;
        } else {
            gVar.v(bVar.f16932a);
            j8 = bVar.f16933b;
            byteBuffer = gVar.f18988i;
        }
        return i(aVar, j8, byteBuffer, bVar.f16932a);
    }

    public void b(long j8) {
        a aVar;
        if (j8 == -1) {
            return;
        }
        while (true) {
            aVar = this.f16896d;
            if (j8 < aVar.f16901b) {
                break;
            }
            this.f16893a.c(aVar.f16902c);
            this.f16896d = this.f16896d.b();
        }
        if (this.f16897e.f16900a < aVar.f16900a) {
            this.f16897e = aVar;
        }
    }

    public void c(long j8) {
        p2.a.a(j8 <= this.f16899g);
        this.f16899g = j8;
        if (j8 != 0) {
            a aVar = this.f16896d;
            if (j8 != aVar.f16900a) {
                while (this.f16899g > aVar.f16901b) {
                    aVar = aVar.f16903d;
                }
                a aVar2 = (a) p2.a.e(aVar.f16903d);
                a(aVar2);
                a aVar3 = new a(aVar.f16901b, this.f16894b);
                aVar.f16903d = aVar3;
                if (this.f16899g == aVar.f16901b) {
                    aVar = aVar3;
                }
                this.f16898f = aVar;
                if (this.f16897e == aVar2) {
                    this.f16897e = aVar3;
                    return;
                }
                return;
            }
        }
        a(this.f16896d);
        a aVar4 = new a(this.f16899g, this.f16894b);
        this.f16896d = aVar4;
        this.f16897e = aVar4;
        this.f16898f = aVar4;
    }

    public long e() {
        return this.f16899g;
    }

    public void f(y0.g gVar, o0.b bVar) {
        l(this.f16897e, gVar, bVar, this.f16895c);
    }

    public void m(y0.g gVar, o0.b bVar) {
        this.f16897e = l(this.f16897e, gVar, bVar, this.f16895c);
    }

    public void n() {
        a(this.f16896d);
        this.f16896d.d(0L, this.f16894b);
        a aVar = this.f16896d;
        this.f16897e = aVar;
        this.f16898f = aVar;
        this.f16899g = 0L;
        this.f16893a.d();
    }

    public void o() {
        this.f16897e = this.f16896d;
    }

    public int p(o2.i iVar, int i8, boolean z8) throws IOException {
        int iH = h(i8);
        a aVar = this.f16898f;
        int i9 = iVar.read(aVar.f16902c.f15142a, aVar.e(this.f16899g), iH);
        if (i9 != -1) {
            g(i9);
            return i9;
        }
        if (z8) {
            return -1;
        }
        throw new EOFException();
    }

    public void q(p2.a0 a0Var, int i8) {
        while (i8 > 0) {
            int iH = h(i8);
            a aVar = this.f16898f;
            a0Var.j(aVar.f16902c.f15142a, aVar.e(this.f16899g), iH);
            i8 -= iH;
            g(iH);
        }
    }
}
