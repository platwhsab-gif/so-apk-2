package x0;

import com.google.android.exoplayer2.drm.DrmInitData;
import java.nio.ByteBuffer;
import java.util.Arrays;
import v0.r1;

/* loaded from: classes.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    private static final int[] f18430a = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};

    /* renamed from: b, reason: collision with root package name */
    private static final int[] f18431b = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};

    /* renamed from: c, reason: collision with root package name */
    private static final int[] f18432c = {64, 112, 128, 192, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    /* JADX WARN: Removed duplicated region for block: B:15:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int a(byte[] r7) {
        /*
            r0 = 0
            r1 = r7[r0]
            r2 = -2
            r3 = 6
            r4 = 7
            r5 = 1
            r6 = 4
            if (r1 == r2) goto L4a
            r2 = -1
            if (r1 == r2) goto L32
            r2 = 31
            if (r1 == r2) goto L21
            r1 = 5
            r1 = r7[r1]
            r1 = r1 & 3
            int r1 = r1 << 12
            r2 = r7[r3]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << r6
            r1 = r1 | r2
            r7 = r7[r4]
            goto L58
        L21:
            r0 = r7[r3]
            r0 = r0 & 3
            int r0 = r0 << 12
            r1 = r7[r4]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << r6
            r0 = r0 | r1
            r1 = 8
            r7 = r7[r1]
            goto L42
        L32:
            r0 = r7[r4]
            r0 = r0 & 3
            int r0 = r0 << 12
            r1 = r7[r3]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << r6
            r0 = r0 | r1
            r1 = 9
            r7 = r7[r1]
        L42:
            r7 = r7 & 60
            int r7 = r7 >> 2
            r7 = r7 | r0
            int r7 = r7 + r5
            r0 = 1
            goto L5d
        L4a:
            r1 = r7[r6]
            r1 = r1 & 3
            int r1 = r1 << 12
            r2 = r7[r4]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << r6
            r1 = r1 | r2
            r7 = r7[r3]
        L58:
            r7 = r7 & 240(0xf0, float:3.36E-43)
            int r7 = r7 >> r6
            r7 = r7 | r1
            int r7 = r7 + r5
        L5d:
            if (r0 == 0) goto L63
            int r7 = r7 * 16
            int r7 = r7 / 14
        L63:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: x0.b0.a(byte[]):int");
    }

    private static p2.z b(byte[] bArr) {
        if (bArr[0] == 127) {
            return new p2.z(bArr);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        if (c(bArrCopyOf)) {
            for (int i8 = 0; i8 < bArrCopyOf.length - 1; i8 += 2) {
                byte b8 = bArrCopyOf[i8];
                int i9 = i8 + 1;
                bArrCopyOf[i8] = bArrCopyOf[i9];
                bArrCopyOf[i9] = b8;
            }
        }
        p2.z zVar = new p2.z(bArrCopyOf);
        if (bArrCopyOf[0] == 31) {
            p2.z zVar2 = new p2.z(bArrCopyOf);
            while (zVar2.b() >= 16) {
                zVar2.r(2);
                zVar.f(zVar2.h(14), 14);
            }
        }
        zVar.n(bArrCopyOf);
        return zVar;
    }

    private static boolean c(byte[] bArr) {
        return bArr[0] == -2 || bArr[0] == -1;
    }

    public static boolean d(int i8) {
        return i8 == 2147385345 || i8 == -25230976 || i8 == 536864768 || i8 == -14745368;
    }

    public static int e(ByteBuffer byteBuffer) {
        int i8;
        int i9;
        int i10;
        int i11;
        int iPosition = byteBuffer.position();
        byte b8 = byteBuffer.get(iPosition);
        if (b8 != -2) {
            if (b8 == -1) {
                i8 = (byteBuffer.get(iPosition + 4) & 7) << 4;
                i11 = iPosition + 7;
            } else if (b8 != 31) {
                i8 = (byteBuffer.get(iPosition + 4) & 1) << 6;
                i9 = iPosition + 5;
            } else {
                i8 = (byteBuffer.get(iPosition + 5) & 7) << 4;
                i11 = iPosition + 6;
            }
            i10 = byteBuffer.get(i11) & 60;
            return (((i10 >> 2) | i8) + 1) * 32;
        }
        i8 = (byteBuffer.get(iPosition + 5) & 1) << 6;
        i9 = iPosition + 4;
        i10 = byteBuffer.get(i9) & 252;
        return (((i10 >> 2) | i8) + 1) * 32;
    }

    public static int f(byte[] bArr) {
        int i8;
        byte b8;
        int i9;
        byte b9;
        byte b10 = bArr[0];
        if (b10 != -2) {
            if (b10 == -1) {
                i8 = (bArr[4] & 7) << 4;
                b9 = bArr[7];
            } else if (b10 != 31) {
                i8 = (bArr[4] & 1) << 6;
                b8 = bArr[5];
            } else {
                i8 = (bArr[5] & 7) << 4;
                b9 = bArr[6];
            }
            i9 = b9 & 60;
            return (((i9 >> 2) | i8) + 1) * 32;
        }
        i8 = (bArr[5] & 1) << 6;
        b8 = bArr[4];
        i9 = b8 & 252;
        return (((i9 >> 2) | i8) + 1) * 32;
    }

    public static r1 g(byte[] bArr, String str, String str2, DrmInitData drmInitData) {
        p2.z zVarB = b(bArr);
        zVarB.r(60);
        int i8 = f18430a[zVarB.h(6)];
        int i9 = f18431b[zVarB.h(4)];
        int iH = zVarB.h(5);
        int[] iArr = f18432c;
        int i10 = iH >= iArr.length ? -1 : (iArr[iH] * 1000) / 2;
        zVarB.r(10);
        return new r1.b().S(str).e0("audio/vnd.dts").G(i10).H(i8 + (zVarB.h(2) > 0 ? 1 : 0)).f0(i9).M(drmInitData).V(str2).E();
    }
}
