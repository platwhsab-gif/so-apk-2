package a1;

import android.util.Base64;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import com.google.android.exoplayer2.metadata.vorbis.VorbisComment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p2.m0;
import v0.m2;

/* loaded from: classes.dex */
public final class h0 {

    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f141a;

        /* renamed from: b, reason: collision with root package name */
        public final int f142b;

        /* renamed from: c, reason: collision with root package name */
        public final long[] f143c;

        /* renamed from: d, reason: collision with root package name */
        public final int f144d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f145e;

        public a(int i8, int i9, long[] jArr, int i10, boolean z8) {
            this.f141a = i8;
            this.f142b = i9;
            this.f143c = jArr;
            this.f144d = i10;
            this.f145e = z8;
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final String f146a;

        /* renamed from: b, reason: collision with root package name */
        public final String[] f147b;

        /* renamed from: c, reason: collision with root package name */
        public final int f148c;

        public b(String str, String[] strArr, int i8) {
            this.f146a = str;
            this.f147b = strArr;
            this.f148c = i8;
        }
    }

    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public final boolean f149a;

        /* renamed from: b, reason: collision with root package name */
        public final int f150b;

        /* renamed from: c, reason: collision with root package name */
        public final int f151c;

        /* renamed from: d, reason: collision with root package name */
        public final int f152d;

        public c(boolean z8, int i8, int i9, int i10) {
            this.f149a = z8;
            this.f150b = i8;
            this.f151c = i9;
            this.f152d = i10;
        }
    }

    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        public final int f153a;

        /* renamed from: b, reason: collision with root package name */
        public final int f154b;

        /* renamed from: c, reason: collision with root package name */
        public final int f155c;

        /* renamed from: d, reason: collision with root package name */
        public final int f156d;

        /* renamed from: e, reason: collision with root package name */
        public final int f157e;

        /* renamed from: f, reason: collision with root package name */
        public final int f158f;

        /* renamed from: g, reason: collision with root package name */
        public final int f159g;

        /* renamed from: h, reason: collision with root package name */
        public final int f160h;

        /* renamed from: i, reason: collision with root package name */
        public final boolean f161i;

        /* renamed from: j, reason: collision with root package name */
        public final byte[] f162j;

        public d(int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, boolean z8, byte[] bArr) {
            this.f153a = i8;
            this.f154b = i9;
            this.f155c = i10;
            this.f156d = i11;
            this.f157e = i12;
            this.f158f = i13;
            this.f159g = i14;
            this.f160h = i15;
            this.f161i = z8;
            this.f162j = bArr;
        }
    }

    public static int a(int i8) {
        int i9 = 0;
        while (i8 > 0) {
            i9++;
            i8 >>>= 1;
        }
        return i9;
    }

    private static long b(long j8, long j9) {
        double d8 = j9;
        Double.isNaN(d8);
        return (long) Math.floor(Math.pow(j8, 1.0d / d8));
    }

    public static Metadata c(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < list.size(); i8++) {
            String str = list.get(i8);
            String[] strArrR0 = m0.R0(str, "=");
            if (strArrR0.length != 2) {
                p2.r.i("VorbisUtil", "Failed to parse Vorbis comment: " + str);
            } else if (strArrR0[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(PictureFrame.a(new p2.a0(Base64.decode(strArrR0[1], 0))));
                } catch (RuntimeException e8) {
                    p2.r.j("VorbisUtil", "Failed to parse vorbis picture", e8);
                }
            } else {
                arrayList.add(new VorbisComment(strArrR0[0], strArrR0[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    private static a d(g0 g0Var) throws m2 {
        if (g0Var.d(24) != 5653314) {
            throw m2.a("expected code book to start with [0x56, 0x43, 0x42] at " + g0Var.b(), null);
        }
        int iD = g0Var.d(16);
        int iD2 = g0Var.d(24);
        long[] jArr = new long[iD2];
        boolean zC = g0Var.c();
        long jB = 0;
        if (zC) {
            int iD3 = g0Var.d(5) + 1;
            int i8 = 0;
            while (i8 < iD2) {
                int iD4 = g0Var.d(a(iD2 - i8));
                for (int i9 = 0; i9 < iD4 && i8 < iD2; i9++) {
                    jArr[i8] = iD3;
                    i8++;
                }
                iD3++;
            }
        } else {
            boolean zC2 = g0Var.c();
            for (int i10 = 0; i10 < iD2; i10++) {
                if (!zC2) {
                    jArr[i10] = g0Var.d(5) + 1;
                } else if (g0Var.c()) {
                    jArr[i10] = g0Var.d(5) + 1;
                } else {
                    jArr[i10] = 0;
                }
            }
        }
        int iD5 = g0Var.d(4);
        if (iD5 > 2) {
            throw m2.a("lookup type greater than 2 not decodable: " + iD5, null);
        }
        if (iD5 == 1 || iD5 == 2) {
            g0Var.e(32);
            g0Var.e(32);
            int iD6 = g0Var.d(4) + 1;
            g0Var.e(1);
            if (iD5 != 1) {
                jB = iD2 * iD;
            } else if (iD != 0) {
                jB = b(iD2, iD);
            }
            g0Var.e((int) (jB * iD6));
        }
        return new a(iD, iD2, jArr, iD5, zC);
    }

    private static void e(g0 g0Var) throws m2 {
        int iD = g0Var.d(6) + 1;
        for (int i8 = 0; i8 < iD; i8++) {
            int iD2 = g0Var.d(16);
            if (iD2 == 0) {
                g0Var.e(8);
                g0Var.e(16);
                g0Var.e(16);
                g0Var.e(6);
                g0Var.e(8);
                int iD3 = g0Var.d(4) + 1;
                for (int i9 = 0; i9 < iD3; i9++) {
                    g0Var.e(8);
                }
            } else {
                if (iD2 != 1) {
                    throw m2.a("floor type greater than 1 not decodable: " + iD2, null);
                }
                int iD4 = g0Var.d(5);
                int i10 = -1;
                int[] iArr = new int[iD4];
                for (int i11 = 0; i11 < iD4; i11++) {
                    iArr[i11] = g0Var.d(4);
                    if (iArr[i11] > i10) {
                        i10 = iArr[i11];
                    }
                }
                int i12 = i10 + 1;
                int[] iArr2 = new int[i12];
                for (int i13 = 0; i13 < i12; i13++) {
                    iArr2[i13] = g0Var.d(3) + 1;
                    int iD5 = g0Var.d(2);
                    if (iD5 > 0) {
                        g0Var.e(8);
                    }
                    for (int i14 = 0; i14 < (1 << iD5); i14++) {
                        g0Var.e(8);
                    }
                }
                g0Var.e(2);
                int iD6 = g0Var.d(4);
                int i15 = 0;
                int i16 = 0;
                for (int i17 = 0; i17 < iD4; i17++) {
                    i15 += iArr2[iArr[i17]];
                    while (i16 < i15) {
                        g0Var.e(iD6);
                        i16++;
                    }
                }
            }
        }
    }

    private static void f(int i8, g0 g0Var) throws m2 {
        int iD = g0Var.d(6) + 1;
        for (int i9 = 0; i9 < iD; i9++) {
            int iD2 = g0Var.d(16);
            if (iD2 != 0) {
                p2.r.c("VorbisUtil", "mapping type other than 0 not supported: " + iD2);
            } else {
                int iD3 = g0Var.c() ? g0Var.d(4) + 1 : 1;
                if (g0Var.c()) {
                    int iD4 = g0Var.d(8) + 1;
                    for (int i10 = 0; i10 < iD4; i10++) {
                        int i11 = i8 - 1;
                        g0Var.e(a(i11));
                        g0Var.e(a(i11));
                    }
                }
                if (g0Var.d(2) != 0) {
                    throw m2.a("to reserved bits must be zero after mapping coupling steps", null);
                }
                if (iD3 > 1) {
                    for (int i12 = 0; i12 < i8; i12++) {
                        g0Var.e(4);
                    }
                }
                for (int i13 = 0; i13 < iD3; i13++) {
                    g0Var.e(8);
                    g0Var.e(8);
                    g0Var.e(8);
                }
            }
        }
    }

    private static c[] g(g0 g0Var) {
        int iD = g0Var.d(6) + 1;
        c[] cVarArr = new c[iD];
        for (int i8 = 0; i8 < iD; i8++) {
            cVarArr[i8] = new c(g0Var.c(), g0Var.d(16), g0Var.d(16), g0Var.d(8));
        }
        return cVarArr;
    }

    private static void h(g0 g0Var) throws m2 {
        int iD = g0Var.d(6) + 1;
        for (int i8 = 0; i8 < iD; i8++) {
            if (g0Var.d(16) > 2) {
                throw m2.a("residueType greater than 2 is not decodable", null);
            }
            g0Var.e(24);
            g0Var.e(24);
            g0Var.e(24);
            int iD2 = g0Var.d(6) + 1;
            g0Var.e(8);
            int[] iArr = new int[iD2];
            for (int i9 = 0; i9 < iD2; i9++) {
                iArr[i9] = ((g0Var.c() ? g0Var.d(5) : 0) * 8) + g0Var.d(3);
            }
            for (int i10 = 0; i10 < iD2; i10++) {
                for (int i11 = 0; i11 < 8; i11++) {
                    if ((iArr[i10] & (1 << i11)) != 0) {
                        g0Var.e(8);
                    }
                }
            }
        }
    }

    public static b i(p2.a0 a0Var) throws m2 {
        return j(a0Var, true, true);
    }

    public static b j(p2.a0 a0Var, boolean z8, boolean z9) throws m2 {
        if (z8) {
            m(3, a0Var, false);
        }
        String strZ = a0Var.z((int) a0Var.s());
        int length = 11 + strZ.length();
        long jS = a0Var.s();
        String[] strArr = new String[(int) jS];
        int length2 = length + 4;
        for (int i8 = 0; i8 < jS; i8++) {
            strArr[i8] = a0Var.z((int) a0Var.s());
            length2 = length2 + 4 + strArr[i8].length();
        }
        if (z9 && (a0Var.C() & 1) == 0) {
            throw m2.a("framing bit expected to be set", null);
        }
        return new b(strZ, strArr, length2 + 1);
    }

    public static d k(p2.a0 a0Var) throws m2 {
        m(1, a0Var, false);
        int iT = a0Var.t();
        int iC = a0Var.C();
        int iT2 = a0Var.t();
        int iP = a0Var.p();
        if (iP <= 0) {
            iP = -1;
        }
        int iP2 = a0Var.p();
        if (iP2 <= 0) {
            iP2 = -1;
        }
        int iP3 = a0Var.p();
        if (iP3 <= 0) {
            iP3 = -1;
        }
        int iC2 = a0Var.C();
        return new d(iT, iC, iT2, iP, iP2, iP3, (int) Math.pow(2.0d, iC2 & 15), (int) Math.pow(2.0d, (iC2 & 240) >> 4), (a0Var.C() & 1) > 0, Arrays.copyOf(a0Var.d(), a0Var.f()));
    }

    public static c[] l(p2.a0 a0Var, int i8) throws m2 {
        m(5, a0Var, false);
        int iC = a0Var.C() + 1;
        g0 g0Var = new g0(a0Var.d());
        g0Var.e(a0Var.e() * 8);
        for (int i9 = 0; i9 < iC; i9++) {
            d(g0Var);
        }
        int iD = g0Var.d(6) + 1;
        for (int i10 = 0; i10 < iD; i10++) {
            if (g0Var.d(16) != 0) {
                throw m2.a("placeholder of time domain transforms not zeroed out", null);
            }
        }
        e(g0Var);
        h(g0Var);
        f(i8, g0Var);
        c[] cVarArrG = g(g0Var);
        if (g0Var.c()) {
            return cVarArrG;
        }
        throw m2.a("framing bit after modes not set as expected", null);
    }

    public static boolean m(int i8, p2.a0 a0Var, boolean z8) throws m2 {
        if (a0Var.a() < 7) {
            if (z8) {
                return false;
            }
            throw m2.a("too short header: " + a0Var.a(), null);
        }
        if (a0Var.C() != i8) {
            if (z8) {
                return false;
            }
            throw m2.a("expected header type " + Integer.toHexString(i8), null);
        }
        if (a0Var.C() == 118 && a0Var.C() == 111 && a0Var.C() == 114 && a0Var.C() == 98 && a0Var.C() == 105 && a0Var.C() == 115) {
            return true;
        }
        if (z8) {
            return false;
        }
        throw m2.a("expected characters 'vorbis'", null);
    }
}
