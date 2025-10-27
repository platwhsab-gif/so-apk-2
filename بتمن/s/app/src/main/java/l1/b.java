package l1;

import a1.e0;
import a1.l;
import a1.m;
import a1.n;
import a1.q;
import a1.r;
import android.net.Uri;
import android.util.Pair;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.io.IOException;
import java.util.Map;
import p2.a0;
import p2.m0;
import v0.m2;
import v0.r1;
import x0.l0;

/* loaded from: classes.dex */
public final class b implements l {

    /* renamed from: h, reason: collision with root package name */
    public static final r f14214h = new r() { // from class: l1.a
        @Override // a1.r
        public final l[] a() {
            return b.g();
        }

        @Override // a1.r
        public /* synthetic */ l[] b(Uri uri, Map map) {
            return q.a(this, uri, map);
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private n f14215a;

    /* renamed from: b, reason: collision with root package name */
    private e0 f14216b;

    /* renamed from: e, reason: collision with root package name */
    private InterfaceC0168b f14219e;

    /* renamed from: c, reason: collision with root package name */
    private int f14217c = 0;

    /* renamed from: d, reason: collision with root package name */
    private long f14218d = -1;

    /* renamed from: f, reason: collision with root package name */
    private int f14220f = -1;

    /* renamed from: g, reason: collision with root package name */
    private long f14221g = -1;

    private static final class a implements InterfaceC0168b {

        /* renamed from: m, reason: collision with root package name */
        private static final int[] f14222m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

        /* renamed from: n, reason: collision with root package name */
        private static final int[] f14223n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, ModuleDescriptor.MODULE_VERSION, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

        /* renamed from: a, reason: collision with root package name */
        private final n f14224a;

        /* renamed from: b, reason: collision with root package name */
        private final e0 f14225b;

        /* renamed from: c, reason: collision with root package name */
        private final l1.c f14226c;

        /* renamed from: d, reason: collision with root package name */
        private final int f14227d;

        /* renamed from: e, reason: collision with root package name */
        private final byte[] f14228e;

        /* renamed from: f, reason: collision with root package name */
        private final a0 f14229f;

        /* renamed from: g, reason: collision with root package name */
        private final int f14230g;

        /* renamed from: h, reason: collision with root package name */
        private final r1 f14231h;

        /* renamed from: i, reason: collision with root package name */
        private int f14232i;

        /* renamed from: j, reason: collision with root package name */
        private long f14233j;

        /* renamed from: k, reason: collision with root package name */
        private int f14234k;

        /* renamed from: l, reason: collision with root package name */
        private long f14235l;

        public a(n nVar, e0 e0Var, l1.c cVar) throws m2 {
            this.f14224a = nVar;
            this.f14225b = e0Var;
            this.f14226c = cVar;
            int iMax = Math.max(1, cVar.f14246c / 10);
            this.f14230g = iMax;
            a0 a0Var = new a0(cVar.f14250g);
            a0Var.u();
            int iU = a0Var.u();
            this.f14227d = iU;
            int i8 = cVar.f14245b;
            int i9 = (((cVar.f14248e - (i8 * 4)) * 8) / (cVar.f14249f * i8)) + 1;
            if (iU == i9) {
                int iL = m0.l(iMax, iU);
                this.f14228e = new byte[cVar.f14248e * iL];
                this.f14229f = new a0(iL * h(iU, i8));
                int i10 = ((cVar.f14246c * cVar.f14248e) * 8) / iU;
                this.f14231h = new r1.b().e0("audio/raw").G(i10).Z(i10).W(h(iMax, i8)).H(cVar.f14245b).f0(cVar.f14246c).Y(2).E();
                return;
            }
            throw m2.a("Expected frames per block: " + i9 + "; got: " + iU, null);
        }

        private void d(byte[] bArr, int i8, a0 a0Var) {
            for (int i9 = 0; i9 < i8; i9++) {
                for (int i10 = 0; i10 < this.f14226c.f14245b; i10++) {
                    e(bArr, i9, i10, a0Var.d());
                }
            }
            int iG = g(this.f14227d * i8);
            a0Var.O(0);
            a0Var.N(iG);
        }

        private void e(byte[] bArr, int i8, int i9, byte[] bArr2) {
            l1.c cVar = this.f14226c;
            int i10 = cVar.f14248e;
            int i11 = cVar.f14245b;
            int i12 = (i8 * i10) + (i9 * 4);
            int i13 = (i11 * 4) + i12;
            int i14 = (i10 / i11) - 4;
            int iQ = (short) (((bArr[i12 + 1] & 255) << 8) | (bArr[i12] & 255));
            int iMin = Math.min(bArr[i12 + 2] & 255, 88);
            int i15 = f14223n[iMin];
            int i16 = ((i8 * this.f14227d * i11) + i9) * 2;
            bArr2[i16] = (byte) (iQ & 255);
            bArr2[i16 + 1] = (byte) (iQ >> 8);
            for (int i17 = 0; i17 < i14 * 2; i17++) {
                int i18 = bArr[((i17 / 8) * i11 * 4) + i13 + ((i17 / 2) % 4)] & 255;
                int i19 = i17 % 2 == 0 ? i18 & 15 : i18 >> 4;
                int i20 = ((((i19 & 7) * 2) + 1) * i15) >> 3;
                if ((i19 & 8) != 0) {
                    i20 = -i20;
                }
                iQ = m0.q(iQ + i20, -32768, 32767);
                i16 += i11 * 2;
                bArr2[i16] = (byte) (iQ & 255);
                bArr2[i16 + 1] = (byte) (iQ >> 8);
                int i21 = iMin + f14222m[i19];
                int[] iArr = f14223n;
                iMin = m0.q(i21, 0, iArr.length - 1);
                i15 = iArr[iMin];
            }
        }

        private int f(int i8) {
            return i8 / (this.f14226c.f14245b * 2);
        }

        private int g(int i8) {
            return h(i8, this.f14226c.f14245b);
        }

        private static int h(int i8, int i9) {
            return i8 * 2 * i9;
        }

        private void i(int i8) {
            long jN0 = this.f14233j + m0.N0(this.f14235l, 1000000L, this.f14226c.f14246c);
            int iG = g(i8);
            this.f14225b.f(jN0, 1, iG, this.f14234k - iG, null);
            this.f14235l += i8;
            this.f14234k -= iG;
        }

        @Override // l1.b.InterfaceC0168b
        public void a(long j8) {
            this.f14232i = 0;
            this.f14233j = j8;
            this.f14234k = 0;
            this.f14235l = 0L;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0036 -> B:4:0x001c). Please report as a decompilation issue!!! */
        @Override // l1.b.InterfaceC0168b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean b(a1.m r7, long r8) throws java.io.IOException {
            /*
                r6 = this;
                int r0 = r6.f14230g
                int r1 = r6.f14234k
                int r1 = r6.f(r1)
                int r0 = r0 - r1
                int r1 = r6.f14227d
                int r0 = p2.m0.l(r0, r1)
                l1.c r1 = r6.f14226c
                int r1 = r1.f14248e
                int r0 = r0 * r1
                r1 = 1
                r2 = 0
                int r4 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
                if (r4 != 0) goto L1e
            L1c:
                r2 = 1
                goto L1f
            L1e:
                r2 = 0
            L1f:
                if (r2 != 0) goto L3f
                int r3 = r6.f14232i
                if (r3 >= r0) goto L3f
                int r3 = r0 - r3
                long r3 = (long) r3
                long r3 = java.lang.Math.min(r3, r8)
                int r4 = (int) r3
                byte[] r3 = r6.f14228e
                int r5 = r6.f14232i
                int r3 = r7.read(r3, r5, r4)
                r4 = -1
                if (r3 != r4) goto L39
                goto L1c
            L39:
                int r4 = r6.f14232i
                int r4 = r4 + r3
                r6.f14232i = r4
                goto L1f
            L3f:
                int r7 = r6.f14232i
                l1.c r8 = r6.f14226c
                int r8 = r8.f14248e
                int r7 = r7 / r8
                if (r7 <= 0) goto L77
                byte[] r8 = r6.f14228e
                p2.a0 r9 = r6.f14229f
                r6.d(r8, r7, r9)
                int r8 = r6.f14232i
                l1.c r9 = r6.f14226c
                int r9 = r9.f14248e
                int r7 = r7 * r9
                int r8 = r8 - r7
                r6.f14232i = r8
                p2.a0 r7 = r6.f14229f
                int r7 = r7.f()
                a1.e0 r8 = r6.f14225b
                p2.a0 r9 = r6.f14229f
                r8.d(r9, r7)
                int r8 = r6.f14234k
                int r8 = r8 + r7
                r6.f14234k = r8
                int r7 = r6.f(r8)
                int r8 = r6.f14230g
                if (r7 < r8) goto L77
                r6.i(r8)
            L77:
                if (r2 == 0) goto L84
                int r7 = r6.f14234k
                int r7 = r6.f(r7)
                if (r7 <= 0) goto L84
                r6.i(r7)
            L84:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: l1.b.a.b(a1.m, long):boolean");
        }

        @Override // l1.b.InterfaceC0168b
        public void c(int i8, long j8) {
            this.f14224a.j(new e(this.f14226c, this.f14227d, i8, j8));
            this.f14225b.b(this.f14231h);
        }
    }

    /* renamed from: l1.b$b, reason: collision with other inner class name */
    private interface InterfaceC0168b {
        void a(long j8);

        boolean b(m mVar, long j8) throws IOException;

        void c(int i8, long j8) throws m2;
    }

    private static final class c implements InterfaceC0168b {

        /* renamed from: a, reason: collision with root package name */
        private final n f14236a;

        /* renamed from: b, reason: collision with root package name */
        private final e0 f14237b;

        /* renamed from: c, reason: collision with root package name */
        private final l1.c f14238c;

        /* renamed from: d, reason: collision with root package name */
        private final r1 f14239d;

        /* renamed from: e, reason: collision with root package name */
        private final int f14240e;

        /* renamed from: f, reason: collision with root package name */
        private long f14241f;

        /* renamed from: g, reason: collision with root package name */
        private int f14242g;

        /* renamed from: h, reason: collision with root package name */
        private long f14243h;

        public c(n nVar, e0 e0Var, l1.c cVar, String str, int i8) throws m2 {
            this.f14236a = nVar;
            this.f14237b = e0Var;
            this.f14238c = cVar;
            int i9 = (cVar.f14245b * cVar.f14249f) / 8;
            if (cVar.f14248e == i9) {
                int i10 = cVar.f14246c;
                int i11 = i10 * i9 * 8;
                int iMax = Math.max(i9, (i10 * i9) / 10);
                this.f14240e = iMax;
                this.f14239d = new r1.b().e0(str).G(i11).Z(i11).W(iMax).H(cVar.f14245b).f0(cVar.f14246c).Y(i8).E();
                return;
            }
            throw m2.a("Expected block size: " + i9 + "; got: " + cVar.f14248e, null);
        }

        @Override // l1.b.InterfaceC0168b
        public void a(long j8) {
            this.f14241f = j8;
            this.f14242g = 0;
            this.f14243h = 0L;
        }

        @Override // l1.b.InterfaceC0168b
        public boolean b(m mVar, long j8) throws IOException {
            long j9;
            int i8;
            int i9;
            long j10 = j8;
            while (j10 > 0 && (i8 = this.f14242g) < (i9 = this.f14240e)) {
                int iC = this.f14237b.c(mVar, (int) Math.min(i9 - i8, j10), true);
                if (iC == -1) {
                    j10 = 0;
                } else {
                    this.f14242g += iC;
                    j10 -= iC;
                }
            }
            int i10 = this.f14238c.f14248e;
            int i11 = this.f14242g / i10;
            if (i11 > 0) {
                long jN0 = this.f14241f + m0.N0(this.f14243h, 1000000L, r6.f14246c);
                int i12 = i11 * i10;
                int i13 = this.f14242g - i12;
                this.f14237b.f(jN0, 1, i12, i13, null);
                this.f14243h += i11;
                this.f14242g = i13;
                j9 = 0;
            } else {
                j9 = 0;
            }
            return j10 <= j9;
        }

        @Override // l1.b.InterfaceC0168b
        public void c(int i8, long j8) {
            this.f14236a.j(new e(this.f14238c, 1, i8, j8));
            this.f14237b.b(this.f14239d);
        }
    }

    private void e() {
        p2.a.h(this.f14216b);
        m0.j(this.f14215a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ l[] g() {
        return new l[]{new b()};
    }

    private void i(m mVar) throws IOException {
        p2.a.f(mVar.getPosition() == 0);
        int i8 = this.f14220f;
        if (i8 != -1) {
            mVar.l(i8);
            this.f14217c = 4;
        } else {
            if (!d.a(mVar)) {
                throw m2.a("Unsupported or unrecognized wav file type.", null);
            }
            mVar.l((int) (mVar.e() - mVar.getPosition()));
            this.f14217c = 1;
        }
    }

    private void j(m mVar) throws IOException {
        InterfaceC0168b cVar;
        l1.c cVarB = d.b(mVar);
        int i8 = cVarB.f14244a;
        if (i8 == 17) {
            cVar = new a(this.f14215a, this.f14216b, cVarB);
        } else if (i8 == 6) {
            cVar = new c(this.f14215a, this.f14216b, cVarB, "audio/g711-alaw", -1);
        } else if (i8 == 7) {
            cVar = new c(this.f14215a, this.f14216b, cVarB, "audio/g711-mlaw", -1);
        } else {
            int iA = l0.a(i8, cVarB.f14249f);
            if (iA == 0) {
                throw m2.d("Unsupported WAV format type: " + cVarB.f14244a);
            }
            cVar = new c(this.f14215a, this.f14216b, cVarB, "audio/raw", iA);
        }
        this.f14219e = cVar;
        this.f14217c = 3;
    }

    private void k(m mVar) throws IOException {
        this.f14218d = d.c(mVar);
        this.f14217c = 2;
    }

    private int l(m mVar) throws IOException {
        p2.a.f(this.f14221g != -1);
        return ((InterfaceC0168b) p2.a.e(this.f14219e)).b(mVar, this.f14221g - mVar.getPosition()) ? -1 : 0;
    }

    private void m(m mVar) throws IOException {
        Pair<Long, Long> pairE = d.e(mVar);
        this.f14220f = ((Long) pairE.first).intValue();
        long jLongValue = ((Long) pairE.second).longValue();
        long j8 = this.f14218d;
        if (j8 != -1 && jLongValue == 4294967295L) {
            jLongValue = j8;
        }
        this.f14221g = this.f14220f + jLongValue;
        long jA = mVar.a();
        if (jA != -1 && this.f14221g > jA) {
            p2.r.i("WavExtractor", "Data exceeds input length: " + this.f14221g + ", " + jA);
            this.f14221g = jA;
        }
        ((InterfaceC0168b) p2.a.e(this.f14219e)).c(this.f14220f, this.f14221g);
        this.f14217c = 4;
    }

    @Override // a1.l
    public void a() {
    }

    @Override // a1.l
    public void c(long j8, long j9) {
        this.f14217c = j8 == 0 ? 0 : 4;
        InterfaceC0168b interfaceC0168b = this.f14219e;
        if (interfaceC0168b != null) {
            interfaceC0168b.a(j9);
        }
    }

    @Override // a1.l
    public void d(n nVar) {
        this.f14215a = nVar;
        this.f14216b = nVar.d(0, 1);
        nVar.o();
    }

    @Override // a1.l
    public int f(m mVar, a1.a0 a0Var) throws IOException {
        e();
        int i8 = this.f14217c;
        if (i8 == 0) {
            i(mVar);
            return 0;
        }
        if (i8 == 1) {
            k(mVar);
            return 0;
        }
        if (i8 == 2) {
            j(mVar);
            return 0;
        }
        if (i8 == 3) {
            m(mVar);
            return 0;
        }
        if (i8 == 4) {
            return l(mVar);
        }
        throw new IllegalStateException();
    }

    @Override // a1.l
    public boolean h(m mVar) throws IOException {
        return d.a(mVar);
    }
}
