package n2;

import android.util.Pair;
import java.util.Arrays;
import p2.m0;
import u1.w0;
import u1.x;
import u1.y0;
import v0.e3;
import v0.f3;
import v0.g3;
import v0.r3;

/* loaded from: classes.dex */
public abstract class v extends c0 {

    /* renamed from: c, reason: collision with root package name */
    private a f15011c;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final int f15012a;

        /* renamed from: b, reason: collision with root package name */
        private final String[] f15013b;

        /* renamed from: c, reason: collision with root package name */
        private final int[] f15014c;

        /* renamed from: d, reason: collision with root package name */
        private final y0[] f15015d;

        /* renamed from: e, reason: collision with root package name */
        private final int[] f15016e;

        /* renamed from: f, reason: collision with root package name */
        private final int[][][] f15017f;

        /* renamed from: g, reason: collision with root package name */
        private final y0 f15018g;

        a(String[] strArr, int[] iArr, y0[] y0VarArr, int[] iArr2, int[][][] iArr3, y0 y0Var) {
            this.f15013b = strArr;
            this.f15014c = iArr;
            this.f15015d = y0VarArr;
            this.f15017f = iArr3;
            this.f15016e = iArr2;
            this.f15018g = y0Var;
            this.f15012a = iArr.length;
        }

        public int a(int i8, int i9, boolean z8) {
            int i10 = this.f15015d[i8].b(i9).f17020g;
            int[] iArr = new int[i10];
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                int iG = g(i8, i9, i12);
                if (iG == 4 || (z8 && iG == 3)) {
                    iArr[i11] = i12;
                    i11++;
                }
            }
            return b(i8, i9, Arrays.copyOf(iArr, i11));
        }

        public int b(int i8, int i9, int[] iArr) {
            int i10 = 0;
            String str = null;
            boolean z8 = false;
            int i11 = 0;
            int iMin = 16;
            while (i10 < iArr.length) {
                String str2 = this.f15015d[i8].b(i9).b(iArr[i10]).f17538r;
                int i12 = i11 + 1;
                if (i11 == 0) {
                    str = str2;
                } else {
                    z8 |= !m0.c(str, str2);
                }
                iMin = Math.min(iMin, e3.d(this.f15017f[i8][i9][i10]));
                i10++;
                i11 = i12;
            }
            return z8 ? Math.min(iMin, this.f15016e[i8]) : iMin;
        }

        public int c(int i8, int i9, int i10) {
            return this.f15017f[i8][i9][i10];
        }

        public int d() {
            return this.f15012a;
        }

        public int e(int i8) {
            return this.f15014c[i8];
        }

        public y0 f(int i8) {
            return this.f15015d[i8];
        }

        public int g(int i8, int i9, int i10) {
            return e3.f(c(i8, i9, i10));
        }

        public y0 h() {
            return this.f15018g;
        }
    }

    private static int i(f3[] f3VarArr, w0 w0Var, int[] iArr, boolean z8) throws v0.r {
        int length = f3VarArr.length;
        int i8 = 0;
        boolean z9 = true;
        for (int i9 = 0; i9 < f3VarArr.length; i9++) {
            f3 f3Var = f3VarArr[i9];
            int iMax = 0;
            for (int i10 = 0; i10 < w0Var.f17020g; i10++) {
                iMax = Math.max(iMax, e3.f(f3Var.a(w0Var.b(i10))));
            }
            boolean z10 = iArr[i9] == 0;
            if (iMax > i8 || (iMax == i8 && z8 && !z9 && z10)) {
                length = i9;
                z9 = z10;
                i8 = iMax;
            }
        }
        return length;
    }

    private static int[] j(f3 f3Var, w0 w0Var) throws v0.r {
        int[] iArr = new int[w0Var.f17020g];
        for (int i8 = 0; i8 < w0Var.f17020g; i8++) {
            iArr[i8] = f3Var.a(w0Var.b(i8));
        }
        return iArr;
    }

    private static int[] k(f3[] f3VarArr) throws v0.r {
        int length = f3VarArr.length;
        int[] iArr = new int[length];
        for (int i8 = 0; i8 < length; i8++) {
            iArr[i8] = f3VarArr[i8].p();
        }
        return iArr;
    }

    @Override // n2.c0
    public final void e(Object obj) {
        this.f15011c = (a) obj;
    }

    @Override // n2.c0
    public final d0 g(f3[] f3VarArr, y0 y0Var, x.b bVar, r3 r3Var) throws v0.r {
        int[] iArr = new int[f3VarArr.length + 1];
        int length = f3VarArr.length + 1;
        w0[][] w0VarArr = new w0[length][];
        int[][][] iArr2 = new int[f3VarArr.length + 1][][];
        for (int i8 = 0; i8 < length; i8++) {
            int i9 = y0Var.f17032g;
            w0VarArr[i8] = new w0[i9];
            iArr2[i8] = new int[i9][];
        }
        int[] iArrK = k(f3VarArr);
        for (int i10 = 0; i10 < y0Var.f17032g; i10++) {
            w0 w0VarB = y0Var.b(i10);
            int i11 = i(f3VarArr, w0VarB, iArr, w0VarB.f17022i == 5);
            int[] iArrJ = i11 == f3VarArr.length ? new int[w0VarB.f17020g] : j(f3VarArr[i11], w0VarB);
            int i12 = iArr[i11];
            w0VarArr[i11][i12] = w0VarB;
            iArr2[i11][i12] = iArrJ;
            iArr[i11] = iArr[i11] + 1;
        }
        y0[] y0VarArr = new y0[f3VarArr.length];
        String[] strArr = new String[f3VarArr.length];
        int[] iArr3 = new int[f3VarArr.length];
        for (int i13 = 0; i13 < f3VarArr.length; i13++) {
            int i14 = iArr[i13];
            y0VarArr[i13] = new y0((w0[]) m0.G0(w0VarArr[i13], i14));
            iArr2[i13] = (int[][]) m0.G0(iArr2[i13], i14);
            strArr[i13] = f3VarArr[i13].e();
            iArr3[i13] = f3VarArr[i13].h();
        }
        a aVar = new a(strArr, iArr3, y0VarArr, iArrK, iArr2, new y0((w0[]) m0.G0(w0VarArr[f3VarArr.length], iArr[f3VarArr.length])));
        Pair<g3[], t[]> pairL = l(aVar, iArr2, iArrK, bVar, r3Var);
        return new d0((g3[]) pairL.first, (t[]) pairL.second, b0.b(aVar, (w[]) pairL.second), aVar);
    }

    protected abstract Pair<g3[], t[]> l(a aVar, int[][][] iArr, int[] iArr2, x.b bVar, r3 r3Var) throws v0.r;
}
