package i1;

import a1.x;
import android.util.Pair;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import com.google.android.exoplayer2.metadata.mp4.SmtaMetadataEntry;
import i1.a;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p2.a0;
import p2.m0;
import p2.v;
import v0.m2;
import v0.r1;

/* loaded from: classes.dex */
final class b {

    /* renamed from: a, reason: collision with root package name */
    private static final byte[] f12057a = m0.m0("OpusHead");

    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f12058a;

        /* renamed from: b, reason: collision with root package name */
        public int f12059b;

        /* renamed from: c, reason: collision with root package name */
        public int f12060c;

        /* renamed from: d, reason: collision with root package name */
        public long f12061d;

        /* renamed from: e, reason: collision with root package name */
        private final boolean f12062e;

        /* renamed from: f, reason: collision with root package name */
        private final a0 f12063f;

        /* renamed from: g, reason: collision with root package name */
        private final a0 f12064g;

        /* renamed from: h, reason: collision with root package name */
        private int f12065h;

        /* renamed from: i, reason: collision with root package name */
        private int f12066i;

        public a(a0 a0Var, a0 a0Var2, boolean z8) throws m2 {
            this.f12064g = a0Var;
            this.f12063f = a0Var2;
            this.f12062e = z8;
            a0Var2.O(12);
            this.f12058a = a0Var2.G();
            a0Var.O(12);
            this.f12066i = a0Var.G();
            a1.o.a(a0Var.m() == 1, "first_chunk must be 1");
            this.f12059b = -1;
        }

        public boolean a() {
            int i8 = this.f12059b + 1;
            this.f12059b = i8;
            if (i8 == this.f12058a) {
                return false;
            }
            this.f12061d = this.f12062e ? this.f12063f.H() : this.f12063f.E();
            if (this.f12059b == this.f12065h) {
                this.f12060c = this.f12064g.G();
                this.f12064g.P(4);
                int i9 = this.f12066i - 1;
                this.f12066i = i9;
                this.f12065h = i9 > 0 ? this.f12064g.G() - 1 : -1;
            }
            return true;
        }
    }

    /* renamed from: i1.b$b, reason: collision with other inner class name */
    private static final class C0128b {

        /* renamed from: a, reason: collision with root package name */
        private final String f12067a;

        /* renamed from: b, reason: collision with root package name */
        private final byte[] f12068b;

        /* renamed from: c, reason: collision with root package name */
        private final int f12069c;

        /* renamed from: d, reason: collision with root package name */
        private final int f12070d;

        public C0128b(String str, byte[] bArr, int i8, int i9) {
            this.f12067a = str;
            this.f12068b = bArr;
            this.f12069c = i8;
            this.f12070d = i9;
        }
    }

    private interface c {
        int a();

        int b();

        int c();
    }

    private static final class d {

        /* renamed from: a, reason: collision with root package name */
        public final p[] f12071a;

        /* renamed from: b, reason: collision with root package name */
        public r1 f12072b;

        /* renamed from: c, reason: collision with root package name */
        public int f12073c;

        /* renamed from: d, reason: collision with root package name */
        public int f12074d = 0;

        public d(int i8) {
            this.f12071a = new p[i8];
        }
    }

    static final class e implements c {

        /* renamed from: a, reason: collision with root package name */
        private final int f12075a;

        /* renamed from: b, reason: collision with root package name */
        private final int f12076b;

        /* renamed from: c, reason: collision with root package name */
        private final a0 f12077c;

        public e(a.b bVar, r1 r1Var) {
            a0 a0Var = bVar.f12056b;
            this.f12077c = a0Var;
            a0Var.O(12);
            int iG = a0Var.G();
            if ("audio/raw".equals(r1Var.f17538r)) {
                int iD0 = m0.d0(r1Var.G, r1Var.E);
                if (iG == 0 || iG % iD0 != 0) {
                    p2.r.i("AtomParsers", "Audio sample size mismatch. stsd sample size: " + iD0 + ", stsz sample size: " + iG);
                    iG = iD0;
                }
            }
            this.f12075a = iG == 0 ? -1 : iG;
            this.f12076b = a0Var.G();
        }

        @Override // i1.b.c
        public int a() {
            return this.f12075a;
        }

        @Override // i1.b.c
        public int b() {
            return this.f12076b;
        }

        @Override // i1.b.c
        public int c() {
            int i8 = this.f12075a;
            return i8 == -1 ? this.f12077c.G() : i8;
        }
    }

    static final class f implements c {

        /* renamed from: a, reason: collision with root package name */
        private final a0 f12078a;

        /* renamed from: b, reason: collision with root package name */
        private final int f12079b;

        /* renamed from: c, reason: collision with root package name */
        private final int f12080c;

        /* renamed from: d, reason: collision with root package name */
        private int f12081d;

        /* renamed from: e, reason: collision with root package name */
        private int f12082e;

        public f(a.b bVar) {
            a0 a0Var = bVar.f12056b;
            this.f12078a = a0Var;
            a0Var.O(12);
            this.f12080c = a0Var.G() & 255;
            this.f12079b = a0Var.G();
        }

        @Override // i1.b.c
        public int a() {
            return -1;
        }

        @Override // i1.b.c
        public int b() {
            return this.f12079b;
        }

        @Override // i1.b.c
        public int c() {
            int i8 = this.f12080c;
            if (i8 == 8) {
                return this.f12078a.C();
            }
            if (i8 == 16) {
                return this.f12078a.I();
            }
            int i9 = this.f12081d;
            this.f12081d = i9 + 1;
            if (i9 % 2 != 0) {
                return this.f12082e & 15;
            }
            int iC = this.f12078a.C();
            this.f12082e = iC;
            return (iC & 240) >> 4;
        }
    }

    private static final class g {

        /* renamed from: a, reason: collision with root package name */
        private final int f12083a;

        /* renamed from: b, reason: collision with root package name */
        private final long f12084b;

        /* renamed from: c, reason: collision with root package name */
        private final int f12085c;

        public g(int i8, long j8, int i9) {
            this.f12083a = i8;
            this.f12084b = j8;
            this.f12085c = i9;
        }
    }

    public static List<r> A(a.C0127a c0127a, x xVar, long j8, DrmInitData drmInitData, boolean z8, boolean z9, s2.f<o, o> fVar) throws m2 {
        o oVarApply;
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < c0127a.f12055d.size(); i8++) {
            a.C0127a c0127a2 = c0127a.f12055d.get(i8);
            if (c0127a2.f12052a == 1953653099 && (oVarApply = fVar.apply(z(c0127a2, (a.b) p2.a.e(c0127a.g(1836476516)), j8, drmInitData, z8, z9))) != null) {
                arrayList.add(v(oVarApply, (a.C0127a) p2.a.e(((a.C0127a) p2.a.e(((a.C0127a) p2.a.e(c0127a2.f(1835297121))).f(1835626086))).f(1937007212)), xVar));
            }
        }
        return arrayList;
    }

    public static Pair<Metadata, Metadata> B(a.b bVar) {
        a0 a0Var = bVar.f12056b;
        a0Var.O(8);
        Metadata metadataC = null;
        Metadata metadataU = null;
        while (a0Var.a() >= 8) {
            int iE = a0Var.e();
            int iM = a0Var.m();
            int iM2 = a0Var.m();
            if (iM2 == 1835365473) {
                a0Var.O(iE);
                metadataC = C(a0Var, iE + iM);
            } else if (iM2 == 1936553057) {
                a0Var.O(iE);
                metadataU = u(a0Var, iE + iM);
            }
            a0Var.O(iE + iM);
        }
        return Pair.create(metadataC, metadataU);
    }

    private static Metadata C(a0 a0Var, int i8) {
        a0Var.P(8);
        e(a0Var);
        while (a0Var.e() < i8) {
            int iE = a0Var.e();
            int iM = a0Var.m();
            if (a0Var.m() == 1768715124) {
                a0Var.O(iE);
                return l(a0Var, iE + iM);
            }
            a0Var.O(iE + iM);
        }
        return null;
    }

    private static void D(a0 a0Var, int i8, int i9, int i10, int i11, int i12, DrmInitData drmInitData, d dVar, int i13) throws m2 {
        DrmInitData drmInitData2;
        int i14;
        int i15;
        byte[] bArr;
        float f8;
        List<byte[]> list;
        String str;
        int i16 = i9;
        int i17 = i10;
        DrmInitData drmInitDataC = drmInitData;
        d dVar2 = dVar;
        a0Var.O(i16 + 8 + 8);
        a0Var.P(16);
        int I = a0Var.I();
        int I2 = a0Var.I();
        a0Var.P(50);
        int iE = a0Var.e();
        int iIntValue = i8;
        if (iIntValue == 1701733238) {
            Pair<Integer, p> pairS = s(a0Var, i16, i17);
            if (pairS != null) {
                iIntValue = ((Integer) pairS.first).intValue();
                drmInitDataC = drmInitDataC == null ? null : drmInitDataC.c(((p) pairS.second).f12196b);
                dVar2.f12071a[i13] = (p) pairS.second;
            }
            a0Var.O(iE);
        }
        String str2 = "video/3gpp";
        String str3 = iIntValue == 1831958048 ? "video/mpeg" : iIntValue == 1211250227 ? "video/3gpp" : null;
        float fQ = 1.0f;
        byte[] bArrR = null;
        String str4 = null;
        List<byte[]> listS = null;
        int i18 = -1;
        int iB = -1;
        int i19 = -1;
        int iC = -1;
        ByteBuffer byteBuffer = null;
        C0128b c0128bI = null;
        boolean z8 = false;
        while (true) {
            if (iE - i16 >= i17) {
                drmInitData2 = drmInitDataC;
                break;
            }
            a0Var.O(iE);
            int iE2 = a0Var.e();
            String str5 = str2;
            int iM = a0Var.m();
            if (iM == 0) {
                drmInitData2 = drmInitDataC;
                if (a0Var.e() - i16 == i17) {
                    break;
                }
            } else {
                drmInitData2 = drmInitDataC;
            }
            a1.o.a(iM > 0, "childAtomSize must be positive");
            int iM2 = a0Var.m();
            if (iM2 == 1635148611) {
                a1.o.a(str3 == null, null);
                a0Var.O(iE2 + 8);
                q2.a aVarB = q2.a.b(a0Var);
                listS = aVarB.f15979a;
                dVar2.f12073c = aVarB.f15980b;
                if (!z8) {
                    fQ = aVarB.f15983e;
                }
                str4 = aVarB.f15984f;
                str = "video/avc";
            } else if (iM2 == 1752589123) {
                a1.o.a(str3 == null, null);
                a0Var.O(iE2 + 8);
                q2.f fVarA = q2.f.a(a0Var);
                listS = fVarA.f16009a;
                dVar2.f12073c = fVarA.f16010b;
                if (!z8) {
                    fQ = fVarA.f16013e;
                }
                str4 = fVarA.f16014f;
                str = "video/hevc";
            } else {
                if (iM2 == 1685480259 || iM2 == 1685485123) {
                    i14 = I2;
                    i15 = iIntValue;
                    bArr = bArrR;
                    f8 = fQ;
                    list = listS;
                    q2.d dVarA = q2.d.a(a0Var);
                    if (dVarA != null) {
                        str4 = dVarA.f15994c;
                        str3 = "video/dolby-vision";
                    }
                } else if (iM2 == 1987076931) {
                    a1.o.a(str3 == null, null);
                    str = iIntValue == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                } else if (iM2 == 1635135811) {
                    a1.o.a(str3 == null, null);
                    str = "video/av01";
                } else if (iM2 == 1668050025) {
                    ByteBuffer byteBufferA = byteBuffer == null ? a() : byteBuffer;
                    byteBufferA.position(21);
                    byteBufferA.putShort(a0Var.y());
                    byteBufferA.putShort(a0Var.y());
                    byteBuffer = byteBufferA;
                    i14 = I2;
                    i15 = iIntValue;
                    iE += iM;
                    i16 = i9;
                    i17 = i10;
                    dVar2 = dVar;
                    str2 = str5;
                    drmInitDataC = drmInitData2;
                    iIntValue = i15;
                    I2 = i14;
                } else if (iM2 == 1835295606) {
                    ByteBuffer byteBufferA2 = byteBuffer == null ? a() : byteBuffer;
                    short sY = a0Var.y();
                    short sY2 = a0Var.y();
                    short sY3 = a0Var.y();
                    i15 = iIntValue;
                    short sY4 = a0Var.y();
                    short sY5 = a0Var.y();
                    List<byte[]> list2 = listS;
                    short sY6 = a0Var.y();
                    byte[] bArr2 = bArrR;
                    short sY7 = a0Var.y();
                    float f9 = fQ;
                    short sY8 = a0Var.y();
                    long jE = a0Var.E();
                    long jE2 = a0Var.E();
                    i14 = I2;
                    byteBufferA2.position(1);
                    byteBufferA2.putShort(sY5);
                    byteBufferA2.putShort(sY6);
                    byteBufferA2.putShort(sY);
                    byteBufferA2.putShort(sY2);
                    byteBufferA2.putShort(sY3);
                    byteBufferA2.putShort(sY4);
                    byteBufferA2.putShort(sY7);
                    byteBufferA2.putShort(sY8);
                    byteBufferA2.putShort((short) (jE / 10000));
                    byteBufferA2.putShort((short) (jE2 / 10000));
                    byteBuffer = byteBufferA2;
                    listS = list2;
                    bArrR = bArr2;
                    fQ = f9;
                    iE += iM;
                    i16 = i9;
                    i17 = i10;
                    dVar2 = dVar;
                    str2 = str5;
                    drmInitDataC = drmInitData2;
                    iIntValue = i15;
                    I2 = i14;
                } else {
                    i14 = I2;
                    i15 = iIntValue;
                    bArr = bArrR;
                    f8 = fQ;
                    list = listS;
                    if (iM2 == 1681012275) {
                        a1.o.a(str3 == null, null);
                        str3 = str5;
                    } else if (iM2 == 1702061171) {
                        a1.o.a(str3 == null, null);
                        c0128bI = i(a0Var, iE2);
                        String str6 = c0128bI.f12067a;
                        byte[] bArr3 = c0128bI.f12068b;
                        listS = bArr3 != null ? com.google.common.collect.q.s(bArr3) : list;
                        str3 = str6;
                        bArrR = bArr;
                        fQ = f8;
                        iE += iM;
                        i16 = i9;
                        i17 = i10;
                        dVar2 = dVar;
                        str2 = str5;
                        drmInitDataC = drmInitData2;
                        iIntValue = i15;
                        I2 = i14;
                    } else if (iM2 == 1885434736) {
                        fQ = q(a0Var, iE2);
                        listS = list;
                        bArrR = bArr;
                        z8 = true;
                        iE += iM;
                        i16 = i9;
                        i17 = i10;
                        dVar2 = dVar;
                        str2 = str5;
                        drmInitDataC = drmInitData2;
                        iIntValue = i15;
                        I2 = i14;
                    } else if (iM2 == 1937126244) {
                        bArrR = r(a0Var, iE2, iM);
                        listS = list;
                        fQ = f8;
                        iE += iM;
                        i16 = i9;
                        i17 = i10;
                        dVar2 = dVar;
                        str2 = str5;
                        drmInitDataC = drmInitData2;
                        iIntValue = i15;
                        I2 = i14;
                    } else if (iM2 == 1936995172) {
                        int iC2 = a0Var.C();
                        a0Var.P(3);
                        if (iC2 == 0) {
                            int iC3 = a0Var.C();
                            if (iC3 == 0) {
                                i18 = 0;
                            } else if (iC3 == 1) {
                                i18 = 1;
                            } else if (iC3 == 2) {
                                i18 = 2;
                            } else if (iC3 == 3) {
                                i18 = 3;
                            }
                        }
                    } else if (iM2 == 1668246642) {
                        int iM3 = a0Var.m();
                        if (iM3 == 1852009592 || iM3 == 1852009571) {
                            int I3 = a0Var.I();
                            int I4 = a0Var.I();
                            a0Var.P(2);
                            boolean z9 = iM == 19 && (a0Var.C() & 128) != 0;
                            iB = q2.c.b(I3);
                            i19 = z9 ? 1 : 2;
                            iC = q2.c.c(I4);
                        } else {
                            p2.r.i("AtomParsers", "Unsupported color type: " + i1.a.a(iM3));
                        }
                    }
                }
                listS = list;
                bArrR = bArr;
                fQ = f8;
                iE += iM;
                i16 = i9;
                i17 = i10;
                dVar2 = dVar;
                str2 = str5;
                drmInitDataC = drmInitData2;
                iIntValue = i15;
                I2 = i14;
            }
            str3 = str;
            i14 = I2;
            i15 = iIntValue;
            iE += iM;
            i16 = i9;
            i17 = i10;
            dVar2 = dVar;
            str2 = str5;
            drmInitDataC = drmInitData2;
            iIntValue = i15;
            I2 = i14;
        }
        int i20 = I2;
        byte[] bArr4 = bArrR;
        float f10 = fQ;
        List<byte[]> list3 = listS;
        if (str3 == null) {
            return;
        }
        r1.b bVarM = new r1.b().R(i11).e0(str3).I(str4).j0(I).Q(i20).a0(f10).d0(i12).b0(bArr4).h0(i18).T(list3).M(drmInitData2);
        int i21 = iB;
        int i22 = i19;
        int i23 = iC;
        if (i21 != -1 || i22 != -1 || i23 != -1 || byteBuffer != null) {
            bVarM.J(new q2.c(i21, i22, i23, byteBuffer != null ? byteBuffer.array() : null));
        }
        if (c0128bI != null) {
            bVarM.G(c0128bI.f12069c).Z(c0128bI.f12070d);
        }
        dVar.f12072b = bVarM.E();
    }

    private static ByteBuffer a() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    private static boolean b(long[] jArr, long j8, long j9, long j10) {
        int length = jArr.length - 1;
        return jArr[0] <= j9 && j9 < jArr[m0.q(4, 0, length)] && jArr[m0.q(jArr.length - 4, 0, length)] < j10 && j10 <= j8;
    }

    private static int c(a0 a0Var, int i8, int i9, int i10) throws m2 {
        int iE = a0Var.e();
        a1.o.a(iE >= i9, null);
        while (iE - i9 < i10) {
            a0Var.O(iE);
            int iM = a0Var.m();
            a1.o.a(iM > 0, "childAtomSize must be positive");
            if (a0Var.m() == i8) {
                return iE;
            }
            iE += iM;
        }
        return -1;
    }

    private static int d(int i8) {
        if (i8 == 1936684398) {
            return 1;
        }
        if (i8 == 1986618469) {
            return 2;
        }
        if (i8 == 1952807028 || i8 == 1935832172 || i8 == 1937072756 || i8 == 1668047728) {
            return 3;
        }
        return i8 == 1835365473 ? 5 : -1;
    }

    public static void e(a0 a0Var) {
        int iE = a0Var.e();
        a0Var.P(4);
        if (a0Var.m() != 1751411826) {
            iE += 4;
        }
        a0Var.O(iE);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0166  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void f(p2.a0 r22, int r23, int r24, int r25, int r26, java.lang.String r27, boolean r28, com.google.android.exoplayer2.drm.DrmInitData r29, i1.b.d r30, int r31) throws v0.m2 {
        /*
            Method dump skipped, instructions count: 844
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i1.b.f(p2.a0, int, int, int, int, java.lang.String, boolean, com.google.android.exoplayer2.drm.DrmInitData, i1.b$d, int):void");
    }

    static Pair<Integer, p> g(a0 a0Var, int i8, int i9) throws m2 {
        int i10 = i8 + 8;
        String strZ = null;
        Integer numValueOf = null;
        int i11 = -1;
        int i12 = 0;
        while (i10 - i8 < i9) {
            a0Var.O(i10);
            int iM = a0Var.m();
            int iM2 = a0Var.m();
            if (iM2 == 1718775137) {
                numValueOf = Integer.valueOf(a0Var.m());
            } else if (iM2 == 1935894637) {
                a0Var.P(4);
                strZ = a0Var.z(4);
            } else if (iM2 == 1935894633) {
                i11 = i10;
                i12 = iM;
            }
            i10 += iM;
        }
        if (!"cenc".equals(strZ) && !"cbc1".equals(strZ) && !"cens".equals(strZ) && !"cbcs".equals(strZ)) {
            return null;
        }
        a1.o.a(numValueOf != null, "frma atom is mandatory");
        a1.o.a(i11 != -1, "schi atom is mandatory");
        p pVarT = t(a0Var, i11, i12, strZ);
        a1.o.a(pVarT != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, (p) m0.j(pVarT));
    }

    private static Pair<long[], long[]> h(a.C0127a c0127a) {
        a.b bVarG = c0127a.g(1701606260);
        if (bVarG == null) {
            return null;
        }
        a0 a0Var = bVarG.f12056b;
        a0Var.O(8);
        int iC = i1.a.c(a0Var.m());
        int iG = a0Var.G();
        long[] jArr = new long[iG];
        long[] jArr2 = new long[iG];
        for (int i8 = 0; i8 < iG; i8++) {
            jArr[i8] = iC == 1 ? a0Var.H() : a0Var.E();
            jArr2[i8] = iC == 1 ? a0Var.v() : a0Var.m();
            if (a0Var.y() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            a0Var.P(2);
        }
        return Pair.create(jArr, jArr2);
    }

    private static C0128b i(a0 a0Var, int i8) {
        a0Var.O(i8 + 8 + 4);
        a0Var.P(1);
        j(a0Var);
        a0Var.P(2);
        int iC = a0Var.C();
        if ((iC & 128) != 0) {
            a0Var.P(2);
        }
        if ((iC & 64) != 0) {
            a0Var.P(a0Var.I());
        }
        if ((iC & 32) != 0) {
            a0Var.P(2);
        }
        a0Var.P(1);
        j(a0Var);
        String strH = v.h(a0Var.C());
        if ("audio/mpeg".equals(strH) || "audio/vnd.dts".equals(strH) || "audio/vnd.dts.hd".equals(strH)) {
            return new C0128b(strH, null, -1, -1);
        }
        a0Var.P(4);
        int iG = a0Var.G();
        int iG2 = a0Var.G();
        a0Var.P(1);
        int iJ = j(a0Var);
        byte[] bArr = new byte[iJ];
        a0Var.j(bArr, 0, iJ);
        if (iG2 <= 0) {
            iG2 = -1;
        }
        return new C0128b(strH, bArr, iG2, iG > 0 ? iG : -1);
    }

    private static int j(a0 a0Var) {
        int iC = a0Var.C();
        int i8 = iC & 127;
        while ((iC & 128) == 128) {
            iC = a0Var.C();
            i8 = (i8 << 7) | (iC & 127);
        }
        return i8;
    }

    private static int k(a0 a0Var) {
        a0Var.O(16);
        return a0Var.m();
    }

    private static Metadata l(a0 a0Var, int i8) {
        a0Var.P(8);
        ArrayList arrayList = new ArrayList();
        while (a0Var.e() < i8) {
            Metadata.Entry entryC = h.c(a0Var);
            if (entryC != null) {
                arrayList.add(entryC);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    private static Pair<Long, String> m(a0 a0Var) {
        a0Var.O(8);
        int iC = i1.a.c(a0Var.m());
        a0Var.P(iC == 0 ? 8 : 16);
        long jE = a0Var.E();
        a0Var.P(iC == 0 ? 4 : 8);
        int I = a0Var.I();
        return Pair.create(Long.valueOf(jE), "" + ((char) (((I >> 10) & 31) + 96)) + ((char) (((I >> 5) & 31) + 96)) + ((char) ((I & 31) + 96)));
    }

    public static Metadata n(a.C0127a c0127a) {
        a.b bVarG = c0127a.g(1751411826);
        a.b bVarG2 = c0127a.g(1801812339);
        a.b bVarG3 = c0127a.g(1768715124);
        if (bVarG == null || bVarG2 == null || bVarG3 == null || k(bVarG.f12056b) != 1835299937) {
            return null;
        }
        a0 a0Var = bVarG2.f12056b;
        a0Var.O(12);
        int iM = a0Var.m();
        String[] strArr = new String[iM];
        for (int i8 = 0; i8 < iM; i8++) {
            int iM2 = a0Var.m();
            a0Var.P(4);
            strArr[i8] = a0Var.z(iM2 - 8);
        }
        a0 a0Var2 = bVarG3.f12056b;
        a0Var2.O(8);
        ArrayList arrayList = new ArrayList();
        while (a0Var2.a() > 8) {
            int iE = a0Var2.e();
            int iM3 = a0Var2.m();
            int iM4 = a0Var2.m() - 1;
            if (iM4 < 0 || iM4 >= iM) {
                p2.r.i("AtomParsers", "Skipped metadata with unknown key index: " + iM4);
            } else {
                MdtaMetadataEntry mdtaMetadataEntryF = h.f(a0Var2, iE + iM3, strArr[iM4]);
                if (mdtaMetadataEntryF != null) {
                    arrayList.add(mdtaMetadataEntryF);
                }
            }
            a0Var2.O(iE + iM3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    private static void o(a0 a0Var, int i8, int i9, int i10, d dVar) {
        a0Var.O(i9 + 8 + 8);
        if (i8 == 1835365492) {
            a0Var.w();
            String strW = a0Var.w();
            if (strW != null) {
                dVar.f12072b = new r1.b().R(i10).e0(strW).E();
            }
        }
    }

    private static long p(a0 a0Var) {
        a0Var.O(8);
        a0Var.P(i1.a.c(a0Var.m()) != 0 ? 16 : 8);
        return a0Var.E();
    }

    private static float q(a0 a0Var, int i8) {
        a0Var.O(i8 + 8);
        return a0Var.G() / a0Var.G();
    }

    private static byte[] r(a0 a0Var, int i8, int i9) {
        int i10 = i8 + 8;
        while (i10 - i8 < i9) {
            a0Var.O(i10);
            int iM = a0Var.m();
            if (a0Var.m() == 1886547818) {
                return Arrays.copyOfRange(a0Var.d(), i10, iM + i10);
            }
            i10 += iM;
        }
        return null;
    }

    private static Pair<Integer, p> s(a0 a0Var, int i8, int i9) throws m2 {
        Pair<Integer, p> pairG;
        int iE = a0Var.e();
        while (iE - i8 < i9) {
            a0Var.O(iE);
            int iM = a0Var.m();
            a1.o.a(iM > 0, "childAtomSize must be positive");
            if (a0Var.m() == 1936289382 && (pairG = g(a0Var, iE, iM)) != null) {
                return pairG;
            }
            iE += iM;
        }
        return null;
    }

    private static p t(a0 a0Var, int i8, int i9, String str) {
        int i10;
        int i11;
        int i12 = i8 + 8;
        while (true) {
            byte[] bArr = null;
            if (i12 - i8 >= i9) {
                return null;
            }
            a0Var.O(i12);
            int iM = a0Var.m();
            if (a0Var.m() == 1952804451) {
                int iC = i1.a.c(a0Var.m());
                a0Var.P(1);
                if (iC == 0) {
                    a0Var.P(1);
                    i11 = 0;
                    i10 = 0;
                } else {
                    int iC2 = a0Var.C();
                    i10 = iC2 & 15;
                    i11 = (iC2 & 240) >> 4;
                }
                boolean z8 = a0Var.C() == 1;
                int iC3 = a0Var.C();
                byte[] bArr2 = new byte[16];
                a0Var.j(bArr2, 0, 16);
                if (z8 && iC3 == 0) {
                    int iC4 = a0Var.C();
                    bArr = new byte[iC4];
                    a0Var.j(bArr, 0, iC4);
                }
                return new p(z8, str, iC3, bArr2, i11, i10, bArr);
            }
            i12 += iM;
        }
    }

    private static Metadata u(a0 a0Var, int i8) {
        a0Var.P(12);
        while (a0Var.e() < i8) {
            int iE = a0Var.e();
            int iM = a0Var.m();
            if (a0Var.m() == 1935766900) {
                if (iM < 14) {
                    return null;
                }
                a0Var.P(5);
                int iC = a0Var.C();
                if (iC != 12 && iC != 13) {
                    return null;
                }
                float f8 = iC == 12 ? 240.0f : 120.0f;
                a0Var.P(1);
                return new Metadata(new SmtaMetadataEntry(f8, a0Var.C()));
            }
            a0Var.O(iE + iM);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0431 A[EDGE_INSN: B:212:0x0431->B:170:0x0431 BREAK  A[LOOP:2: B:153:0x03c7->B:169:0x042a], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0131  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static i1.r v(i1.o r38, i1.a.C0127a r39, a1.x r40) throws v0.m2 {
        /*
            Method dump skipped, instructions count: 1321
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i1.b.v(i1.o, i1.a$a, a1.x):i1.r");
    }

    private static d w(a0 a0Var, int i8, int i9, String str, DrmInitData drmInitData, boolean z8) throws m2 {
        int i10;
        a0Var.O(12);
        int iM = a0Var.m();
        d dVar = new d(iM);
        for (int i11 = 0; i11 < iM; i11++) {
            int iE = a0Var.e();
            int iM2 = a0Var.m();
            a1.o.a(iM2 > 0, "childAtomSize must be positive");
            int iM3 = a0Var.m();
            if (iM3 == 1635148593 || iM3 == 1635148595 || iM3 == 1701733238 || iM3 == 1831958048 || iM3 == 1836070006 || iM3 == 1752589105 || iM3 == 1751479857 || iM3 == 1932670515 || iM3 == 1211250227 || iM3 == 1987063864 || iM3 == 1987063865 || iM3 == 1635135537 || iM3 == 1685479798 || iM3 == 1685479729 || iM3 == 1685481573 || iM3 == 1685481521) {
                i10 = iE;
                D(a0Var, iM3, i10, iM2, i8, i9, drmInitData, dVar, i11);
            } else if (iM3 == 1836069985 || iM3 == 1701733217 || iM3 == 1633889587 || iM3 == 1700998451 || iM3 == 1633889588 || iM3 == 1835823201 || iM3 == 1685353315 || iM3 == 1685353317 || iM3 == 1685353320 || iM3 == 1685353324 || iM3 == 1685353336 || iM3 == 1935764850 || iM3 == 1935767394 || iM3 == 1819304813 || iM3 == 1936684916 || iM3 == 1953984371 || iM3 == 778924082 || iM3 == 778924083 || iM3 == 1835557169 || iM3 == 1835560241 || iM3 == 1634492771 || iM3 == 1634492791 || iM3 == 1970037111 || iM3 == 1332770163 || iM3 == 1716281667) {
                i10 = iE;
                f(a0Var, iM3, iE, iM2, i8, str, z8, drmInitData, dVar, i11);
            } else {
                if (iM3 == 1414810956 || iM3 == 1954034535 || iM3 == 2004251764 || iM3 == 1937010800 || iM3 == 1664495672) {
                    x(a0Var, iM3, iE, iM2, i8, str, dVar);
                } else if (iM3 == 1835365492) {
                    o(a0Var, iM3, iE, i8, dVar);
                } else if (iM3 == 1667329389) {
                    dVar.f12072b = new r1.b().R(i8).e0("application/x-camera-motion").E();
                }
                i10 = iE;
            }
            a0Var.O(i10 + iM2);
        }
        return dVar;
    }

    private static void x(a0 a0Var, int i8, int i9, int i10, int i11, String str, d dVar) {
        a0Var.O(i9 + 8 + 8);
        String str2 = "application/ttml+xml";
        com.google.common.collect.q qVarS = null;
        long j8 = Long.MAX_VALUE;
        if (i8 != 1414810956) {
            if (i8 == 1954034535) {
                int i12 = (i10 - 8) - 8;
                byte[] bArr = new byte[i12];
                a0Var.j(bArr, 0, i12);
                qVarS = com.google.common.collect.q.s(bArr);
                str2 = "application/x-quicktime-tx3g";
            } else if (i8 == 2004251764) {
                str2 = "application/x-mp4-vtt";
            } else if (i8 == 1937010800) {
                j8 = 0;
            } else {
                if (i8 != 1664495672) {
                    throw new IllegalStateException();
                }
                dVar.f12074d = 1;
                str2 = "application/x-mp4-cea-608";
            }
        }
        dVar.f12072b = new r1.b().R(i11).e0(str2).V(str).i0(j8).T(qVarS).E();
    }

    private static g y(a0 a0Var) {
        boolean z8;
        a0Var.O(8);
        int iC = i1.a.c(a0Var.m());
        a0Var.P(iC == 0 ? 8 : 16);
        int iM = a0Var.m();
        a0Var.P(4);
        int iE = a0Var.e();
        int i8 = iC == 0 ? 4 : 8;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            if (i10 >= i8) {
                z8 = true;
                break;
            }
            if (a0Var.d()[iE + i10] != -1) {
                z8 = false;
                break;
            }
            i10++;
        }
        long j8 = -9223372036854775807L;
        if (z8) {
            a0Var.P(i8);
        } else {
            long jE = iC == 0 ? a0Var.E() : a0Var.H();
            if (jE != 0) {
                j8 = jE;
            }
        }
        a0Var.P(16);
        int iM2 = a0Var.m();
        int iM3 = a0Var.m();
        a0Var.P(4);
        int iM4 = a0Var.m();
        int iM5 = a0Var.m();
        if (iM2 == 0 && iM3 == 65536 && iM4 == -65536 && iM5 == 0) {
            i9 = 90;
        } else if (iM2 == 0 && iM3 == -65536 && iM4 == 65536 && iM5 == 0) {
            i9 = 270;
        } else if (iM2 == -65536 && iM3 == 0 && iM4 == 0 && iM5 == -65536) {
            i9 = 180;
        }
        return new g(iM, j8, i9);
    }

    private static o z(a.C0127a c0127a, a.b bVar, long j8, DrmInitData drmInitData, boolean z8, boolean z9) throws m2 {
        a.b bVar2;
        long j9;
        long[] jArr;
        long[] jArr2;
        a.C0127a c0127aF;
        Pair<long[], long[]> pairH;
        a.C0127a c0127a2 = (a.C0127a) p2.a.e(c0127a.f(1835297121));
        int iD = d(k(((a.b) p2.a.e(c0127a2.g(1751411826))).f12056b));
        if (iD == -1) {
            return null;
        }
        g gVarY = y(((a.b) p2.a.e(c0127a.g(1953196132))).f12056b);
        if (j8 == -9223372036854775807L) {
            bVar2 = bVar;
            j9 = gVarY.f12084b;
        } else {
            bVar2 = bVar;
            j9 = j8;
        }
        long jP = p(bVar2.f12056b);
        long jN0 = j9 != -9223372036854775807L ? m0.N0(j9, 1000000L, jP) : -9223372036854775807L;
        a.C0127a c0127a3 = (a.C0127a) p2.a.e(((a.C0127a) p2.a.e(c0127a2.f(1835626086))).f(1937007212));
        Pair<Long, String> pairM = m(((a.b) p2.a.e(c0127a2.g(1835296868))).f12056b);
        d dVarW = w(((a.b) p2.a.e(c0127a3.g(1937011556))).f12056b, gVarY.f12083a, gVarY.f12085c, (String) pairM.second, drmInitData, z9);
        if (z8 || (c0127aF = c0127a.f(1701082227)) == null || (pairH = h(c0127aF)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            long[] jArr3 = (long[]) pairH.first;
            jArr2 = (long[]) pairH.second;
            jArr = jArr3;
        }
        if (dVarW.f12072b == null) {
            return null;
        }
        return new o(gVarY.f12083a, iD, ((Long) pairM.first).longValue(), jP, jN0, dVarW.f12072b, dVarW.f12074d, dVarW.f12071a, dVarW.f12073c, jArr, jArr2);
    }
}
