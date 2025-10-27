package x0;

import com.google.android.exoplayer2.drm.DrmInitData;
import java.nio.ByteBuffer;
import v0.r1;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private static final int[] f18433a = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f18434a;

        /* renamed from: b, reason: collision with root package name */
        public final int f18435b;

        /* renamed from: c, reason: collision with root package name */
        public final int f18436c;

        /* renamed from: d, reason: collision with root package name */
        public final int f18437d;

        /* renamed from: e, reason: collision with root package name */
        public final int f18438e;

        private b(int i8, int i9, int i10, int i11, int i12) {
            this.f18434a = i8;
            this.f18436c = i9;
            this.f18435b = i10;
            this.f18437d = i11;
            this.f18438e = i12;
        }
    }

    public static void a(int i8, p2.a0 a0Var) {
        a0Var.K(7);
        byte[] bArrD = a0Var.d();
        bArrD[0] = -84;
        bArrD[1] = 64;
        bArrD[2] = -1;
        bArrD[3] = -1;
        bArrD[4] = (byte) ((i8 >> 16) & 255);
        bArrD[5] = (byte) ((i8 >> 8) & 255);
        bArrD[6] = (byte) (i8 & 255);
    }

    public static r1 b(p2.a0 a0Var, String str, String str2, DrmInitData drmInitData) {
        a0Var.P(1);
        return new r1.b().S(str).e0("audio/ac4").H(2).f0(((a0Var.C() & 32) >> 5) == 1 ? 48000 : 44100).M(drmInitData).V(str2).E();
    }

    public static int c(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        int iPosition = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(iPosition);
        return d(new p2.z(bArr)).f18438e;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static x0.c.b d(p2.z r10) {
        /*
            r0 = 16
            int r1 = r10.h(r0)
            int r0 = r10.h(r0)
            r2 = 4
            r3 = 65535(0xffff, float:9.1834E-41)
            if (r0 != r3) goto L18
            r0 = 24
            int r0 = r10.h(r0)
            r3 = 7
            goto L19
        L18:
            r3 = 4
        L19:
            int r0 = r0 + r3
            r3 = 44097(0xac41, float:6.1793E-41)
            if (r1 != r3) goto L21
            int r0 = r0 + 2
        L21:
            r7 = r0
            r0 = 2
            int r1 = r10.h(r0)
            r3 = 3
            if (r1 != r3) goto L2f
            int r4 = f(r10, r0)
            int r1 = r1 + r4
        L2f:
            r4 = r1
            r1 = 10
            int r1 = r10.h(r1)
            boolean r5 = r10.g()
            if (r5 == 0) goto L45
            int r5 = r10.h(r3)
            if (r5 <= 0) goto L45
            r10.r(r0)
        L45:
            boolean r5 = r10.g()
            r6 = 48000(0xbb80, float:6.7262E-41)
            r8 = 44100(0xac44, float:6.1797E-41)
            if (r5 == 0) goto L55
            r9 = 48000(0xbb80, float:6.7262E-41)
            goto L58
        L55:
            r9 = 44100(0xac44, float:6.1797E-41)
        L58:
            int r10 = r10.h(r2)
            r5 = 0
            if (r9 != r8) goto L69
            r8 = 13
            if (r10 != r8) goto L69
            int[] r0 = x0.c.f18433a
            r10 = r0[r10]
            r8 = r10
            goto L99
        L69:
            if (r9 != r6) goto L98
            int[] r6 = x0.c.f18433a
            int r8 = r6.length
            if (r10 >= r8) goto L98
            r5 = r6[r10]
            int r1 = r1 % 5
            r6 = 8
            r8 = 1
            if (r1 == r8) goto L8e
            r8 = 11
            if (r1 == r0) goto L89
            if (r1 == r3) goto L8e
            if (r1 == r2) goto L82
            goto L93
        L82:
            if (r10 == r3) goto L95
            if (r10 == r6) goto L95
            if (r10 != r8) goto L93
            goto L95
        L89:
            if (r10 == r6) goto L95
            if (r10 != r8) goto L93
            goto L95
        L8e:
            if (r10 == r3) goto L95
            if (r10 != r6) goto L93
            goto L95
        L93:
            r8 = r5
            goto L99
        L95:
            int r5 = r5 + 1
            goto L93
        L98:
            r8 = 0
        L99:
            x0.c$b r10 = new x0.c$b
            r5 = 2
            r0 = 0
            r3 = r10
            r6 = r9
            r9 = r0
            r3.<init>(r4, r5, r6, r7, r8)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: x0.c.d(p2.z):x0.c$b");
    }

    public static int e(byte[] bArr, int i8) {
        int i9 = 7;
        if (bArr.length < 7) {
            return -1;
        }
        int i10 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        if (i10 == 65535) {
            i10 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
        } else {
            i9 = 4;
        }
        if (i8 == 44097) {
            i9 += 2;
        }
        return i10 + i9;
    }

    private static int f(p2.z zVar, int i8) {
        int i9 = 0;
        while (true) {
            int iH = i9 + zVar.h(i8);
            if (!zVar.g()) {
                return iH;
            }
            i9 = (iH + 1) << i8;
        }
    }
}
