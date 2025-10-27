package x0;

import java.nio.ShortBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
final class i0 {

    /* renamed from: a, reason: collision with root package name */
    private final int f18498a;

    /* renamed from: b, reason: collision with root package name */
    private final int f18499b;

    /* renamed from: c, reason: collision with root package name */
    private final float f18500c;

    /* renamed from: d, reason: collision with root package name */
    private final float f18501d;

    /* renamed from: e, reason: collision with root package name */
    private final float f18502e;

    /* renamed from: f, reason: collision with root package name */
    private final int f18503f;

    /* renamed from: g, reason: collision with root package name */
    private final int f18504g;

    /* renamed from: h, reason: collision with root package name */
    private final int f18505h;

    /* renamed from: i, reason: collision with root package name */
    private final short[] f18506i;

    /* renamed from: j, reason: collision with root package name */
    private short[] f18507j;

    /* renamed from: k, reason: collision with root package name */
    private int f18508k;

    /* renamed from: l, reason: collision with root package name */
    private short[] f18509l;

    /* renamed from: m, reason: collision with root package name */
    private int f18510m;

    /* renamed from: n, reason: collision with root package name */
    private short[] f18511n;

    /* renamed from: o, reason: collision with root package name */
    private int f18512o;

    /* renamed from: p, reason: collision with root package name */
    private int f18513p;

    /* renamed from: q, reason: collision with root package name */
    private int f18514q;

    /* renamed from: r, reason: collision with root package name */
    private int f18515r;

    /* renamed from: s, reason: collision with root package name */
    private int f18516s;

    /* renamed from: t, reason: collision with root package name */
    private int f18517t;

    /* renamed from: u, reason: collision with root package name */
    private int f18518u;

    /* renamed from: v, reason: collision with root package name */
    private int f18519v;

    public i0(int i8, int i9, float f8, float f9, int i10) {
        this.f18498a = i8;
        this.f18499b = i9;
        this.f18500c = f8;
        this.f18501d = f9;
        this.f18502e = i8 / i10;
        this.f18503f = i8 / 400;
        int i11 = i8 / 65;
        this.f18504g = i11;
        int i12 = i11 * 2;
        this.f18505h = i12;
        this.f18506i = new short[i12];
        this.f18507j = new short[i12 * i9];
        this.f18509l = new short[i12 * i9];
        this.f18511n = new short[i12 * i9];
    }

    private void a(float f8, int i8) {
        int i9;
        int i10;
        if (this.f18510m == i8) {
            return;
        }
        int i11 = this.f18498a;
        int i12 = (int) (i11 / f8);
        while (true) {
            if (i12 <= 16384 && i11 <= 16384) {
                break;
            }
            i12 /= 2;
            i11 /= 2;
        }
        o(i8);
        int i13 = 0;
        while (true) {
            int i14 = this.f18512o;
            if (i13 >= i14 - 1) {
                u(i14 - 1);
                return;
            }
            while (true) {
                i9 = this.f18513p;
                int i15 = (i9 + 1) * i12;
                i10 = this.f18514q;
                if (i15 <= i10 * i11) {
                    break;
                }
                this.f18509l = f(this.f18509l, this.f18510m, 1);
                int i16 = 0;
                while (true) {
                    int i17 = this.f18499b;
                    if (i16 < i17) {
                        this.f18509l[(this.f18510m * i17) + i16] = n(this.f18511n, (i17 * i13) + i16, i11, i12);
                        i16++;
                    }
                }
                this.f18514q++;
                this.f18510m++;
            }
            int i18 = i9 + 1;
            this.f18513p = i18;
            if (i18 == i11) {
                this.f18513p = 0;
                p2.a.f(i10 == i12);
                this.f18514q = 0;
            }
            i13++;
        }
    }

    private void b(float f8) {
        int iW;
        int i8 = this.f18508k;
        if (i8 < this.f18505h) {
            return;
        }
        int i9 = 0;
        do {
            if (this.f18515r > 0) {
                iW = c(i9);
            } else {
                int iG = g(this.f18507j, i9);
                double d8 = f8;
                short[] sArr = this.f18507j;
                iW = d8 > 1.0d ? iG + w(sArr, i9, f8, iG) : m(sArr, i9, f8, iG);
            }
            i9 += iW;
        } while (this.f18505h + i9 <= i8);
        v(i9);
    }

    private int c(int i8) {
        int iMin = Math.min(this.f18505h, this.f18515r);
        d(this.f18507j, i8, iMin);
        this.f18515r -= iMin;
        return iMin;
    }

    private void d(short[] sArr, int i8, int i9) {
        short[] sArrF = f(this.f18509l, this.f18510m, i9);
        this.f18509l = sArrF;
        int i10 = this.f18499b;
        System.arraycopy(sArr, i8 * i10, sArrF, this.f18510m * i10, i10 * i9);
        this.f18510m += i9;
    }

    private void e(short[] sArr, int i8, int i9) {
        int i10 = this.f18505h / i9;
        int i11 = this.f18499b;
        int i12 = i9 * i11;
        int i13 = i8 * i11;
        for (int i14 = 0; i14 < i10; i14++) {
            int i15 = 0;
            for (int i16 = 0; i16 < i12; i16++) {
                i15 += sArr[(i14 * i12) + i13 + i16];
            }
            this.f18506i[i14] = (short) (i15 / i12);
        }
    }

    private short[] f(short[] sArr, int i8, int i9) {
        int length = sArr.length;
        int i10 = this.f18499b;
        int i11 = length / i10;
        return i8 + i9 <= i11 ? sArr : Arrays.copyOf(sArr, (((i11 * 3) / 2) + i9) * i10);
    }

    private int g(short[] sArr, int i8) {
        int iH;
        int i9 = this.f18498a;
        int i10 = i9 > 4000 ? i9 / 4000 : 1;
        if (this.f18499b == 1 && i10 == 1) {
            iH = h(sArr, i8, this.f18503f, this.f18504g);
        } else {
            e(sArr, i8, i10);
            int iH2 = h(this.f18506i, 0, this.f18503f / i10, this.f18504g / i10);
            if (i10 != 1) {
                int i11 = iH2 * i10;
                int i12 = i10 * 4;
                int i13 = i11 - i12;
                int i14 = i11 + i12;
                int i15 = this.f18503f;
                if (i13 < i15) {
                    i13 = i15;
                }
                int i16 = this.f18504g;
                if (i14 > i16) {
                    i14 = i16;
                }
                if (this.f18499b == 1) {
                    iH = h(sArr, i8, i13, i14);
                } else {
                    e(sArr, i8, 1);
                    iH = h(this.f18506i, 0, i13, i14);
                }
            } else {
                iH = iH2;
            }
        }
        int i17 = q(this.f18518u, this.f18519v) ? this.f18516s : iH;
        this.f18517t = this.f18518u;
        this.f18516s = iH;
        return i17;
    }

    private int h(short[] sArr, int i8, int i9, int i10) {
        int i11 = i8 * this.f18499b;
        int i12 = 1;
        int i13 = 255;
        int i14 = 0;
        int i15 = 0;
        while (i9 <= i10) {
            int iAbs = 0;
            for (int i16 = 0; i16 < i9; i16++) {
                iAbs += Math.abs(sArr[i11 + i16] - sArr[(i11 + i9) + i16]);
            }
            if (iAbs * i14 < i12 * i9) {
                i14 = i9;
                i12 = iAbs;
            }
            if (iAbs * i13 > i15 * i9) {
                i13 = i9;
                i15 = iAbs;
            }
            i9++;
        }
        this.f18518u = i12 / i14;
        this.f18519v = i15 / i13;
        return i14;
    }

    private int m(short[] sArr, int i8, float f8, int i9) {
        int i10;
        if (f8 < 0.5f) {
            i10 = (int) ((i9 * f8) / (1.0f - f8));
        } else {
            this.f18515r = (int) ((i9 * ((2.0f * f8) - 1.0f)) / (1.0f - f8));
            i10 = i9;
        }
        int i11 = i9 + i10;
        short[] sArrF = f(this.f18509l, this.f18510m, i11);
        this.f18509l = sArrF;
        int i12 = this.f18499b;
        System.arraycopy(sArr, i8 * i12, sArrF, this.f18510m * i12, i12 * i9);
        p(i10, this.f18499b, this.f18509l, this.f18510m + i9, sArr, i8 + i9, sArr, i8);
        this.f18510m += i11;
        return i10;
    }

    private short n(short[] sArr, int i8, int i9, int i10) {
        short s8 = sArr[i8];
        short s9 = sArr[i8 + this.f18499b];
        int i11 = this.f18514q * i9;
        int i12 = this.f18513p;
        int i13 = i12 * i10;
        int i14 = (i12 + 1) * i10;
        int i15 = i14 - i11;
        int i16 = i14 - i13;
        return (short) (((s8 * i15) + ((i16 - i15) * s9)) / i16);
    }

    private void o(int i8) {
        int i9 = this.f18510m - i8;
        short[] sArrF = f(this.f18511n, this.f18512o, i9);
        this.f18511n = sArrF;
        short[] sArr = this.f18509l;
        int i10 = this.f18499b;
        System.arraycopy(sArr, i8 * i10, sArrF, this.f18512o * i10, i10 * i9);
        this.f18510m = i8;
        this.f18512o += i9;
    }

    private static void p(int i8, int i9, short[] sArr, int i10, short[] sArr2, int i11, short[] sArr3, int i12) {
        for (int i13 = 0; i13 < i9; i13++) {
            int i14 = (i10 * i9) + i13;
            int i15 = (i12 * i9) + i13;
            int i16 = (i11 * i9) + i13;
            for (int i17 = 0; i17 < i8; i17++) {
                sArr[i14] = (short) (((sArr2[i16] * (i8 - i17)) + (sArr3[i15] * i17)) / i8);
                i14 += i9;
                i16 += i9;
                i15 += i9;
            }
        }
    }

    private boolean q(int i8, int i9) {
        return i8 != 0 && this.f18516s != 0 && i9 <= i8 * 3 && i8 * 2 > this.f18517t * 3;
    }

    private void r() {
        int i8 = this.f18510m;
        float f8 = this.f18500c;
        float f9 = this.f18501d;
        float f10 = f8 / f9;
        float f11 = this.f18502e * f9;
        double d8 = f10;
        if (d8 > 1.00001d || d8 < 0.99999d) {
            b(f10);
        } else {
            d(this.f18507j, 0, this.f18508k);
            this.f18508k = 0;
        }
        if (f11 != 1.0f) {
            a(f11, i8);
        }
    }

    private void u(int i8) {
        if (i8 == 0) {
            return;
        }
        short[] sArr = this.f18511n;
        int i9 = this.f18499b;
        System.arraycopy(sArr, i8 * i9, sArr, 0, (this.f18512o - i8) * i9);
        this.f18512o -= i8;
    }

    private void v(int i8) {
        int i9 = this.f18508k - i8;
        short[] sArr = this.f18507j;
        int i10 = this.f18499b;
        System.arraycopy(sArr, i8 * i10, sArr, 0, i10 * i9);
        this.f18508k = i9;
    }

    private int w(short[] sArr, int i8, float f8, int i9) {
        int i10;
        if (f8 >= 2.0f) {
            i10 = (int) (i9 / (f8 - 1.0f));
        } else {
            this.f18515r = (int) ((i9 * (2.0f - f8)) / (f8 - 1.0f));
            i10 = i9;
        }
        short[] sArrF = f(this.f18509l, this.f18510m, i10);
        this.f18509l = sArrF;
        p(i10, this.f18499b, sArrF, this.f18510m, sArr, i8, sArr, i8 + i9);
        this.f18510m += i10;
        return i10;
    }

    public void i() {
        this.f18508k = 0;
        this.f18510m = 0;
        this.f18512o = 0;
        this.f18513p = 0;
        this.f18514q = 0;
        this.f18515r = 0;
        this.f18516s = 0;
        this.f18517t = 0;
        this.f18518u = 0;
        this.f18519v = 0;
    }

    public void j(ShortBuffer shortBuffer) {
        int iMin = Math.min(shortBuffer.remaining() / this.f18499b, this.f18510m);
        shortBuffer.put(this.f18509l, 0, this.f18499b * iMin);
        int i8 = this.f18510m - iMin;
        this.f18510m = i8;
        short[] sArr = this.f18509l;
        int i9 = this.f18499b;
        System.arraycopy(sArr, iMin * i9, sArr, 0, i8 * i9);
    }

    public int k() {
        return this.f18510m * this.f18499b * 2;
    }

    public int l() {
        return this.f18508k * this.f18499b * 2;
    }

    public void s() {
        int i8;
        int i9 = this.f18508k;
        float f8 = this.f18500c;
        float f9 = this.f18501d;
        int i10 = this.f18510m + ((int) ((((i9 / (f8 / f9)) + this.f18512o) / (this.f18502e * f9)) + 0.5f));
        this.f18507j = f(this.f18507j, i9, (this.f18505h * 2) + i9);
        int i11 = 0;
        while (true) {
            i8 = this.f18505h;
            int i12 = this.f18499b;
            if (i11 >= i8 * 2 * i12) {
                break;
            }
            this.f18507j[(i12 * i9) + i11] = 0;
            i11++;
        }
        this.f18508k += i8 * 2;
        r();
        if (this.f18510m > i10) {
            this.f18510m = i10;
        }
        this.f18508k = 0;
        this.f18515r = 0;
        this.f18512o = 0;
    }

    public void t(ShortBuffer shortBuffer) {
        int iRemaining = shortBuffer.remaining();
        int i8 = this.f18499b;
        int i9 = iRemaining / i8;
        short[] sArrF = f(this.f18507j, this.f18508k, i9);
        this.f18507j = sArrF;
        shortBuffer.get(sArrF, this.f18508k * this.f18499b, ((i8 * i9) * 2) / 2);
        this.f18508k += i9;
        r();
    }
}
