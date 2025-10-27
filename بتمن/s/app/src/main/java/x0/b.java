package x0;

import com.google.android.exoplayer2.drm.DrmInitData;
import java.nio.ByteBuffer;
import p2.m0;
import v0.r1;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private static final int[] f18418a = {1, 2, 3, 6};

    /* renamed from: b, reason: collision with root package name */
    private static final int[] f18419b = {48000, 44100, 32000};

    /* renamed from: c, reason: collision with root package name */
    private static final int[] f18420c = {24000, 22050, 16000};

    /* renamed from: d, reason: collision with root package name */
    private static final int[] f18421d = {2, 1, 2, 3, 3, 4, 4, 5};

    /* renamed from: e, reason: collision with root package name */
    private static final int[] f18422e = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};

    /* renamed from: f, reason: collision with root package name */
    private static final int[] f18423f = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* renamed from: x0.b$b, reason: collision with other inner class name */
    public static final class C0222b {

        /* renamed from: a, reason: collision with root package name */
        public final String f18424a;

        /* renamed from: b, reason: collision with root package name */
        public final int f18425b;

        /* renamed from: c, reason: collision with root package name */
        public final int f18426c;

        /* renamed from: d, reason: collision with root package name */
        public final int f18427d;

        /* renamed from: e, reason: collision with root package name */
        public final int f18428e;

        /* renamed from: f, reason: collision with root package name */
        public final int f18429f;

        private C0222b(String str, int i8, int i9, int i10, int i11, int i12) {
            this.f18424a = str;
            this.f18425b = i8;
            this.f18427d = i9;
            this.f18426c = i10;
            this.f18428e = i11;
            this.f18429f = i12;
        }
    }

    public static int a(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit() - 10;
        for (int i8 = iPosition; i8 <= iLimit; i8++) {
            if ((m0.I(byteBuffer, i8 + 4) & (-2)) == -126718022) {
                return i8 - iPosition;
            }
        }
        return -1;
    }

    private static int b(int i8, int i9) {
        int i10 = i9 / 2;
        if (i8 < 0) {
            return -1;
        }
        int[] iArr = f18419b;
        if (i8 >= iArr.length || i9 < 0) {
            return -1;
        }
        int[] iArr2 = f18423f;
        if (i10 >= iArr2.length) {
            return -1;
        }
        int i11 = iArr[i8];
        if (i11 == 44100) {
            return (iArr2[i10] + (i9 % 2)) * 2;
        }
        int i12 = f18422e[i10];
        return i11 == 32000 ? i12 * 6 : i12 * 4;
    }

    public static r1 c(p2.a0 a0Var, String str, String str2, DrmInitData drmInitData) {
        int i8 = f18419b[(a0Var.C() & 192) >> 6];
        int iC = a0Var.C();
        int i9 = f18421d[(iC & 56) >> 3];
        if ((iC & 4) != 0) {
            i9++;
        }
        return new r1.b().S(str).e0("audio/ac3").H(i9).f0(i8).M(drmInitData).V(str2).E();
    }

    public static int d(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            return f18418a[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return 1536;
    }

    public static C0222b e(p2.z zVar) {
        String str;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int iH;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int iE = zVar.e();
        zVar.r(40);
        boolean z8 = zVar.h(5) > 10;
        zVar.p(iE);
        int i18 = -1;
        if (z8) {
            zVar.r(16);
            int iH2 = zVar.h(2);
            if (iH2 == 0) {
                i18 = 0;
            } else if (iH2 == 1) {
                i18 = 1;
            } else if (iH2 == 2) {
                i18 = 2;
            }
            zVar.r(3);
            int iH3 = (zVar.h(11) + 1) * 2;
            int iH4 = zVar.h(2);
            if (iH4 == 3) {
                i14 = f18420c[zVar.h(2)];
                iH = 3;
                i13 = 6;
            } else {
                iH = zVar.h(2);
                i13 = f18418a[iH];
                i14 = f18419b[iH4];
            }
            int i19 = i13 * 256;
            int iH5 = zVar.h(3);
            boolean zG = zVar.g();
            int i20 = f18421d[iH5] + (zG ? 1 : 0);
            zVar.r(10);
            if (zVar.g()) {
                zVar.r(8);
            }
            if (iH5 == 0) {
                zVar.r(5);
                if (zVar.g()) {
                    zVar.r(8);
                }
            }
            if (i18 == 1 && zVar.g()) {
                zVar.r(16);
            }
            if (zVar.g()) {
                if (iH5 > 2) {
                    zVar.r(2);
                }
                if ((iH5 & 1) == 0 || iH5 <= 2) {
                    i16 = 6;
                } else {
                    i16 = 6;
                    zVar.r(6);
                }
                if ((iH5 & 4) != 0) {
                    zVar.r(i16);
                }
                if (zG && zVar.g()) {
                    zVar.r(5);
                }
                if (i18 == 0) {
                    if (zVar.g()) {
                        i17 = 6;
                        zVar.r(6);
                    } else {
                        i17 = 6;
                    }
                    if (iH5 == 0 && zVar.g()) {
                        zVar.r(i17);
                    }
                    if (zVar.g()) {
                        zVar.r(i17);
                    }
                    int iH6 = zVar.h(2);
                    if (iH6 == 1) {
                        zVar.r(5);
                    } else if (iH6 == 2) {
                        zVar.r(12);
                    } else if (iH6 == 3) {
                        int iH7 = zVar.h(5);
                        if (zVar.g()) {
                            zVar.r(5);
                            if (zVar.g()) {
                                zVar.r(4);
                            }
                            if (zVar.g()) {
                                zVar.r(4);
                            }
                            if (zVar.g()) {
                                zVar.r(4);
                            }
                            if (zVar.g()) {
                                zVar.r(4);
                            }
                            if (zVar.g()) {
                                zVar.r(4);
                            }
                            if (zVar.g()) {
                                zVar.r(4);
                            }
                            if (zVar.g()) {
                                zVar.r(4);
                            }
                            if (zVar.g()) {
                                if (zVar.g()) {
                                    zVar.r(4);
                                }
                                if (zVar.g()) {
                                    zVar.r(4);
                                }
                            }
                        }
                        if (zVar.g()) {
                            zVar.r(5);
                            if (zVar.g()) {
                                zVar.r(7);
                                if (zVar.g()) {
                                    zVar.r(8);
                                }
                            }
                        }
                        zVar.r((iH7 + 2) * 8);
                        zVar.c();
                    }
                    if (iH5 < 2) {
                        if (zVar.g()) {
                            zVar.r(14);
                        }
                        if (iH5 == 0 && zVar.g()) {
                            zVar.r(14);
                        }
                    }
                    if (zVar.g()) {
                        if (iH == 0) {
                            zVar.r(5);
                        } else {
                            for (int i21 = 0; i21 < i13; i21++) {
                                if (zVar.g()) {
                                    zVar.r(5);
                                }
                            }
                        }
                    }
                }
            }
            if (zVar.g()) {
                zVar.r(5);
                if (iH5 == 2) {
                    zVar.r(4);
                }
                if (iH5 >= 6) {
                    zVar.r(2);
                }
                if (zVar.g()) {
                    zVar.r(8);
                }
                if (iH5 == 0 && zVar.g()) {
                    zVar.r(8);
                }
                if (iH4 < 3) {
                    zVar.q();
                }
            }
            if (i18 == 0 && iH != 3) {
                zVar.q();
            }
            if (i18 == 2 && (iH == 3 || zVar.g())) {
                i15 = 6;
                zVar.r(6);
            } else {
                i15 = 6;
            }
            str = (zVar.g() && zVar.h(i15) == 1 && zVar.h(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
            i11 = i18;
            i12 = i19;
            i8 = iH3;
            i9 = i14;
            i10 = i20;
        } else {
            zVar.r(32);
            int iH8 = zVar.h(2);
            String str2 = iH8 == 3 ? null : "audio/ac3";
            int iB = b(iH8, zVar.h(6));
            zVar.r(8);
            int iH9 = zVar.h(3);
            if ((iH9 & 1) != 0 && iH9 != 1) {
                zVar.r(2);
            }
            if ((iH9 & 4) != 0) {
                zVar.r(2);
            }
            if (iH9 == 2) {
                zVar.r(2);
            }
            int[] iArr = f18419b;
            str = str2;
            i8 = iB;
            i9 = iH8 < iArr.length ? iArr[iH8] : -1;
            i10 = f18421d[iH9] + (zVar.g() ? 1 : 0);
            i11 = -1;
            i12 = 1536;
        }
        return new C0222b(str, i11, i10, i9, i8, i12);
    }

    public static int f(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) > 10) {
            return (((bArr[3] & 255) | ((bArr[2] & 7) << 8)) + 1) * 2;
        }
        return b((bArr[4] & 192) >> 6, bArr[4] & 63);
    }

    public static r1 g(p2.a0 a0Var, String str, String str2, DrmInitData drmInitData) {
        a0Var.P(2);
        int i8 = f18419b[(a0Var.C() & 192) >> 6];
        int iC = a0Var.C();
        int i9 = f18421d[(iC & 14) >> 1];
        if ((iC & 1) != 0) {
            i9++;
        }
        if (((a0Var.C() & 30) >> 1) > 0 && (2 & a0Var.C()) != 0) {
            i9 += 2;
        }
        return new r1.b().S(str).e0((a0Var.a() <= 0 || (a0Var.C() & 1) == 0) ? "audio/eac3" : "audio/eac3-joc").H(i9).f0(i8).M(drmInitData).V(str2).E();
    }

    public static int h(ByteBuffer byteBuffer, int i8) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i8) + ((byteBuffer.get((byteBuffer.position() + i8) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7);
    }

    public static int i(byte[] bArr) {
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111 && (bArr[7] & 254) == 186) {
            return 40 << ((bArr[(bArr[7] & 255) == 187 ? '\t' : '\b'] >> 4) & 7);
        }
        return 0;
    }
}
