package x0;

import v0.m2;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static final int[] f18401a = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};

    /* renamed from: b, reason: collision with root package name */
    private static final int[] f18402b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f18403a;

        /* renamed from: b, reason: collision with root package name */
        public final int f18404b;

        /* renamed from: c, reason: collision with root package name */
        public final String f18405c;

        private b(int i8, int i9, String str) {
            this.f18403a = i8;
            this.f18404b = i9;
            this.f18405c = str;
        }
    }

    public static byte[] a(int i8, int i9) {
        int i10 = 0;
        int i11 = 0;
        int i12 = -1;
        while (true) {
            int[] iArr = f18401a;
            if (i11 >= iArr.length) {
                break;
            }
            if (i8 == iArr[i11]) {
                i12 = i11;
            }
            i11++;
        }
        int i13 = -1;
        while (true) {
            int[] iArr2 = f18402b;
            if (i10 >= iArr2.length) {
                break;
            }
            if (i9 == iArr2[i10]) {
                i13 = i10;
            }
            i10++;
        }
        if (i8 != -1 && i13 != -1) {
            return b(2, i12, i13);
        }
        throw new IllegalArgumentException("Invalid sample rate or number of channels: " + i8 + ", " + i9);
    }

    public static byte[] b(int i8, int i9, int i10) {
        return new byte[]{(byte) (((i8 << 3) & 248) | ((i9 >> 1) & 7)), (byte) (((i9 << 7) & 128) | ((i10 << 3) & 120))};
    }

    private static int c(p2.z zVar) {
        int iH = zVar.h(5);
        return iH == 31 ? zVar.h(6) + 32 : iH;
    }

    private static int d(p2.z zVar) throws m2 {
        int iH = zVar.h(4);
        if (iH == 15) {
            return zVar.h(24);
        }
        if (iH < 13) {
            return f18401a[iH];
        }
        throw m2.a(null, null);
    }

    public static b e(p2.z zVar, boolean z8) throws m2 {
        int iC = c(zVar);
        int iD = d(zVar);
        int iH = zVar.h(4);
        String str = "mp4a.40." + iC;
        if (iC == 5 || iC == 29) {
            iD = d(zVar);
            iC = c(zVar);
            if (iC == 22) {
                iH = zVar.h(4);
            }
        }
        if (z8) {
            if (iC != 1 && iC != 2 && iC != 3 && iC != 4 && iC != 6 && iC != 7 && iC != 17) {
                switch (iC) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw m2.d("Unsupported audio object type: " + iC);
                }
            }
            g(zVar, iC, iH);
            switch (iC) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int iH2 = zVar.h(2);
                    if (iH2 == 2 || iH2 == 3) {
                        throw m2.d("Unsupported epConfig: " + iH2);
                    }
            }
        }
        int i8 = f18402b[iH];
        if (i8 != -1) {
            return new b(iD, i8, str);
        }
        throw m2.a(null, null);
    }

    public static b f(byte[] bArr) throws m2 {
        return e(new p2.z(bArr), false);
    }

    private static void g(p2.z zVar, int i8, int i9) {
        if (zVar.g()) {
            p2.r.i("AacUtil", "Unexpected frameLengthFlag = 1");
        }
        if (zVar.g()) {
            zVar.r(14);
        }
        boolean zG = zVar.g();
        if (i9 == 0) {
            throw new UnsupportedOperationException();
        }
        if (i8 == 6 || i8 == 20) {
            zVar.r(3);
        }
        if (zG) {
            if (i8 == 22) {
                zVar.r(16);
            }
            if (i8 == 17 || i8 == 19 || i8 == 20 || i8 == 23) {
                zVar.r(3);
            }
            zVar.r(1);
        }
    }
}
