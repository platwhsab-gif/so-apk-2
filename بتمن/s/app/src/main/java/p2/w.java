package p2;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f15900a = {0, 0, 0, 1};

    /* renamed from: b, reason: collision with root package name */
    public static final float[] f15901b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* renamed from: c, reason: collision with root package name */
    private static final Object f15902c = new Object();

    /* renamed from: d, reason: collision with root package name */
    private static int[] f15903d = new int[10];

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f15904a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f15905b;

        /* renamed from: c, reason: collision with root package name */
        public final int f15906c;

        /* renamed from: d, reason: collision with root package name */
        public final int f15907d;

        /* renamed from: e, reason: collision with root package name */
        public final int[] f15908e;

        /* renamed from: f, reason: collision with root package name */
        public final int f15909f;

        /* renamed from: g, reason: collision with root package name */
        public final int f15910g;

        /* renamed from: h, reason: collision with root package name */
        public final int f15911h;

        /* renamed from: i, reason: collision with root package name */
        public final int f15912i;

        /* renamed from: j, reason: collision with root package name */
        public final float f15913j;

        public a(int i8, boolean z8, int i9, int i10, int[] iArr, int i11, int i12, int i13, int i14, float f8) {
            this.f15904a = i8;
            this.f15905b = z8;
            this.f15906c = i9;
            this.f15907d = i10;
            this.f15908e = iArr;
            this.f15909f = i11;
            this.f15910g = i12;
            this.f15911h = i13;
            this.f15912i = i14;
            this.f15913j = f8;
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f15914a;

        /* renamed from: b, reason: collision with root package name */
        public final int f15915b;

        /* renamed from: c, reason: collision with root package name */
        public final boolean f15916c;

        public b(int i8, int i9, boolean z8) {
            this.f15914a = i8;
            this.f15915b = i9;
            this.f15916c = z8;
        }
    }

    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public final int f15917a;

        /* renamed from: b, reason: collision with root package name */
        public final int f15918b;

        /* renamed from: c, reason: collision with root package name */
        public final int f15919c;

        /* renamed from: d, reason: collision with root package name */
        public final int f15920d;

        /* renamed from: e, reason: collision with root package name */
        public final int f15921e;

        /* renamed from: f, reason: collision with root package name */
        public final int f15922f;

        /* renamed from: g, reason: collision with root package name */
        public final int f15923g;

        /* renamed from: h, reason: collision with root package name */
        public final float f15924h;

        /* renamed from: i, reason: collision with root package name */
        public final boolean f15925i;

        /* renamed from: j, reason: collision with root package name */
        public final boolean f15926j;

        /* renamed from: k, reason: collision with root package name */
        public final int f15927k;

        /* renamed from: l, reason: collision with root package name */
        public final int f15928l;

        /* renamed from: m, reason: collision with root package name */
        public final int f15929m;

        /* renamed from: n, reason: collision with root package name */
        public final boolean f15930n;

        public c(int i8, int i9, int i10, int i11, int i12, int i13, int i14, float f8, boolean z8, boolean z9, int i15, int i16, int i17, boolean z10) {
            this.f15917a = i8;
            this.f15918b = i9;
            this.f15919c = i10;
            this.f15920d = i11;
            this.f15921e = i12;
            this.f15922f = i13;
            this.f15923g = i14;
            this.f15924h = f8;
            this.f15925i = z8;
            this.f15926j = z9;
            this.f15927k = i15;
            this.f15928l = i16;
            this.f15929m = i17;
            this.f15930n = z10;
        }
    }

    public static void a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static void b(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int i8 = 0;
        int i9 = 0;
        while (true) {
            int i10 = i8 + 1;
            if (i10 >= iPosition) {
                byteBuffer.clear();
                return;
            }
            int i11 = byteBuffer.get(i8) & 255;
            if (i9 == 3) {
                if (i11 == 1 && (byteBuffer.get(i10) & 31) == 7) {
                    ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                    byteBufferDuplicate.position(i8 - 3);
                    byteBufferDuplicate.limit(iPosition);
                    byteBuffer.position(0);
                    byteBuffer.put(byteBufferDuplicate);
                    return;
                }
            } else if (i11 == 0) {
                i9++;
            }
            if (i11 != 0) {
                i9 = 0;
            }
            i8 = i10;
        }
    }

    public static int c(byte[] bArr, int i8, int i9, boolean[] zArr) {
        int i10 = i9 - i8;
        p2.a.f(i10 >= 0);
        if (i10 == 0) {
            return i9;
        }
        if (zArr[0]) {
            a(zArr);
            return i8 - 3;
        }
        if (i10 > 1 && zArr[1] && bArr[i8] == 1) {
            a(zArr);
            return i8 - 2;
        }
        if (i10 > 2 && zArr[2] && bArr[i8] == 0 && bArr[i8 + 1] == 1) {
            a(zArr);
            return i8 - 1;
        }
        int i11 = i9 - 1;
        int i12 = i8 + 2;
        while (i12 < i11) {
            if ((bArr[i12] & 254) == 0) {
                int i13 = i12 - 2;
                if (bArr[i13] == 0 && bArr[i12 - 1] == 0 && bArr[i12] == 1) {
                    a(zArr);
                    return i13;
                }
                i12 -= 2;
            }
            i12 += 3;
        }
        zArr[0] = i10 <= 2 ? !(i10 != 2 ? !(zArr[1] && bArr[i11] == 1) : !(zArr[2] && bArr[i9 + (-2)] == 0 && bArr[i11] == 1)) : bArr[i9 + (-3)] == 0 && bArr[i9 + (-2)] == 0 && bArr[i11] == 1;
        zArr[1] = i10 <= 1 ? zArr[2] && bArr[i11] == 0 : bArr[i9 + (-2)] == 0 && bArr[i11] == 0;
        zArr[2] = bArr[i11] == 0;
        return i9;
    }

    private static int d(byte[] bArr, int i8, int i9) {
        while (i8 < i9 - 2) {
            if (bArr[i8] == 0 && bArr[i8 + 1] == 0 && bArr[i8 + 2] == 3) {
                return i8;
            }
            i8++;
        }
        return i9;
    }

    public static int e(byte[] bArr, int i8) {
        return (bArr[i8 + 3] & 126) >> 1;
    }

    public static int f(byte[] bArr, int i8) {
        return bArr[i8 + 3] & 31;
    }

    public static boolean g(String str, byte b8) {
        if ("video/avc".equals(str) && (b8 & 31) == 6) {
            return true;
        }
        return "video/hevc".equals(str) && ((b8 & 126) >> 1) == 39;
    }

    public static a h(byte[] bArr, int i8, int i9) {
        return i(bArr, i8 + 2, i9);
    }

    public static a i(byte[] bArr, int i8, int i9) {
        b0 b0Var = new b0(bArr, i8, i9);
        b0Var.l(4);
        int iE = b0Var.e(3);
        b0Var.k();
        int iE2 = b0Var.e(2);
        boolean zD = b0Var.d();
        int iE3 = b0Var.e(5);
        int i10 = 0;
        for (int i11 = 0; i11 < 32; i11++) {
            if (b0Var.d()) {
                i10 |= 1 << i11;
            }
        }
        int[] iArr = new int[6];
        for (int i12 = 0; i12 < 6; i12++) {
            iArr[i12] = b0Var.e(8);
        }
        int iE4 = b0Var.e(8);
        int i13 = 0;
        for (int i14 = 0; i14 < iE; i14++) {
            if (b0Var.d()) {
                i13 += 89;
            }
            if (b0Var.d()) {
                i13 += 8;
            }
        }
        b0Var.l(i13);
        if (iE > 0) {
            b0Var.l((8 - iE) * 2);
        }
        int iH = b0Var.h();
        int iH2 = b0Var.h();
        if (iH2 == 3) {
            b0Var.k();
        }
        int iH3 = b0Var.h();
        int iH4 = b0Var.h();
        if (b0Var.d()) {
            int iH5 = b0Var.h();
            int iH6 = b0Var.h();
            int iH7 = b0Var.h();
            int iH8 = b0Var.h();
            iH3 -= ((iH2 == 1 || iH2 == 2) ? 2 : 1) * (iH5 + iH6);
            iH4 -= (iH2 == 1 ? 2 : 1) * (iH7 + iH8);
        }
        b0Var.h();
        b0Var.h();
        int iH9 = b0Var.h();
        int i15 = b0Var.d() ? 0 : iE;
        while (true) {
            b0Var.h();
            b0Var.h();
            b0Var.h();
            if (i15 > iE) {
                break;
            }
            i15++;
        }
        b0Var.h();
        b0Var.h();
        b0Var.h();
        if (b0Var.d() && b0Var.d()) {
            n(b0Var);
        }
        b0Var.l(2);
        if (b0Var.d()) {
            b0Var.l(8);
            b0Var.h();
            b0Var.h();
            b0Var.k();
        }
        p(b0Var);
        if (b0Var.d()) {
            for (int i16 = 0; i16 < b0Var.h(); i16++) {
                b0Var.l(iH9 + 4 + 1);
            }
        }
        b0Var.l(2);
        float f8 = 1.0f;
        if (b0Var.d()) {
            if (b0Var.d()) {
                int iE5 = b0Var.e(8);
                if (iE5 == 255) {
                    int iE6 = b0Var.e(16);
                    int iE7 = b0Var.e(16);
                    if (iE6 != 0 && iE7 != 0) {
                        f8 = iE6 / iE7;
                    }
                } else {
                    float[] fArr = f15901b;
                    if (iE5 < fArr.length) {
                        f8 = fArr[iE5];
                    } else {
                        r.i("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iE5);
                    }
                }
            }
            if (b0Var.d()) {
                b0Var.k();
            }
            if (b0Var.d()) {
                b0Var.l(4);
                if (b0Var.d()) {
                    b0Var.l(24);
                }
            }
            if (b0Var.d()) {
                b0Var.h();
                b0Var.h();
            }
            b0Var.k();
            if (b0Var.d()) {
                iH4 *= 2;
            }
        }
        return new a(iE2, zD, iE3, i10, iArr, iE4, iH, iH3, iH4, f8);
    }

    public static b j(byte[] bArr, int i8, int i9) {
        return k(bArr, i8 + 1, i9);
    }

    public static b k(byte[] bArr, int i8, int i9) {
        b0 b0Var = new b0(bArr, i8, i9);
        int iH = b0Var.h();
        int iH2 = b0Var.h();
        b0Var.k();
        return new b(iH, iH2, b0Var.d());
    }

    public static c l(byte[] bArr, int i8, int i9) {
        return m(bArr, i8 + 1, i9);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x016a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static p2.w.c m(byte[] r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p2.w.m(byte[], int, int):p2.w$c");
    }

    private static void n(b0 b0Var) {
        for (int i8 = 0; i8 < 4; i8++) {
            int i9 = 0;
            while (i9 < 6) {
                int i10 = 1;
                if (b0Var.d()) {
                    int iMin = Math.min(64, 1 << ((i8 << 1) + 4));
                    if (i8 > 1) {
                        b0Var.g();
                    }
                    for (int i11 = 0; i11 < iMin; i11++) {
                        b0Var.g();
                    }
                } else {
                    b0Var.h();
                }
                if (i8 == 3) {
                    i10 = 3;
                }
                i9 += i10;
            }
        }
    }

    private static void o(b0 b0Var, int i8) {
        int iG = 8;
        int i9 = 8;
        for (int i10 = 0; i10 < i8; i10++) {
            if (iG != 0) {
                iG = ((b0Var.g() + i9) + 256) % 256;
            }
            if (iG != 0) {
                i9 = iG;
            }
        }
    }

    private static void p(b0 b0Var) {
        int iH = b0Var.h();
        boolean zD = false;
        int i8 = 0;
        for (int i9 = 0; i9 < iH; i9++) {
            if (i9 != 0) {
                zD = b0Var.d();
            }
            if (zD) {
                b0Var.k();
                b0Var.h();
                for (int i10 = 0; i10 <= i8; i10++) {
                    if (!b0Var.d()) {
                        b0Var.k();
                    }
                }
            } else {
                int iH2 = b0Var.h();
                int iH3 = b0Var.h();
                int i11 = iH2 + iH3;
                for (int i12 = 0; i12 < iH2; i12++) {
                    b0Var.h();
                    b0Var.k();
                }
                for (int i13 = 0; i13 < iH3; i13++) {
                    b0Var.h();
                    b0Var.k();
                }
                i8 = i11;
            }
        }
    }

    public static int q(byte[] bArr, int i8) {
        int i9;
        synchronized (f15902c) {
            int iD = 0;
            int i10 = 0;
            while (iD < i8) {
                try {
                    iD = d(bArr, iD, i8);
                    if (iD < i8) {
                        int[] iArr = f15903d;
                        if (iArr.length <= i10) {
                            f15903d = Arrays.copyOf(iArr, iArr.length * 2);
                        }
                        f15903d[i10] = iD;
                        iD += 3;
                        i10++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i9 = i8 - i10;
            int i11 = 0;
            int i12 = 0;
            for (int i13 = 0; i13 < i10; i13++) {
                int i14 = f15903d[i13] - i12;
                System.arraycopy(bArr, i12, bArr, i11, i14);
                int i15 = i11 + i14;
                int i16 = i15 + 1;
                bArr[i15] = 0;
                i11 = i16 + 1;
                bArr[i16] = 0;
                i12 += i14 + 3;
            }
            System.arraycopy(bArr, i12, bArr, i11, i9 - i11);
        }
        return i9;
    }
}
