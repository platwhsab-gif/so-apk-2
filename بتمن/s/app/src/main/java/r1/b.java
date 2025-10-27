package r1;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.BinaryFrame;
import com.google.android.exoplayer2.metadata.id3.ChapterFrame;
import com.google.android.exoplayer2.metadata.id3.ChapterTocFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.GeobFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.metadata.id3.UrlLinkFrame;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import n1.d;
import n1.f;
import p2.a0;
import p2.m0;
import p2.r;
import p2.z;

/* loaded from: classes.dex */
public final class b extends f {

    /* renamed from: b, reason: collision with root package name */
    public static final a f16324b = new a() { // from class: r1.a
        @Override // r1.b.a
        public final boolean a(int i8, int i9, int i10, int i11, int i12) {
            return b.z(i8, i9, i10, i11, i12);
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final a f16325a;

    public interface a {
        boolean a(int i8, int i9, int i10, int i11, int i12);
    }

    /* renamed from: r1.b$b, reason: collision with other inner class name */
    private static final class C0192b {

        /* renamed from: a, reason: collision with root package name */
        private final int f16326a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f16327b;

        /* renamed from: c, reason: collision with root package name */
        private final int f16328c;

        public C0192b(int i8, boolean z8, int i9) {
            this.f16326a = i8;
            this.f16327b = z8;
            this.f16328c = i9;
        }
    }

    public b() {
        this(null);
    }

    public b(a aVar) {
        this.f16325a = aVar;
    }

    private static int A(a0 a0Var, int i8) {
        byte[] bArrD = a0Var.d();
        int iE = a0Var.e();
        int i9 = iE;
        while (true) {
            int i10 = i9 + 1;
            if (i10 >= iE + i8) {
                return i8;
            }
            if ((bArrD[i9] & 255) == 255 && bArrD[i10] == 0) {
                System.arraycopy(bArrD, i9 + 2, bArrD, i10, (i8 - (i9 - iE)) - 2);
                i8--;
            }
            i9 = i10;
        }
    }

    private static boolean B(a0 a0Var, int i8, int i9, boolean z8) {
        int iF;
        long jF;
        int I;
        int i10;
        int iE = a0Var.e();
        while (true) {
            try {
                boolean z9 = true;
                if (a0Var.a() < i9) {
                    return true;
                }
                if (i8 >= 3) {
                    iF = a0Var.m();
                    jF = a0Var.E();
                    I = a0Var.I();
                } else {
                    iF = a0Var.F();
                    jF = a0Var.F();
                    I = 0;
                }
                if (iF == 0 && jF == 0 && I == 0) {
                    return true;
                }
                if (i8 == 4 && !z8) {
                    if ((8421504 & jF) != 0) {
                        return false;
                    }
                    jF = (((jF >> 24) & 255) << 21) | (jF & 255) | (((jF >> 8) & 255) << 7) | (((jF >> 16) & 255) << 14);
                }
                if (i8 == 4) {
                    i10 = (I & 64) != 0 ? 1 : 0;
                    if ((I & 1) == 0) {
                        z9 = false;
                    }
                } else {
                    if (i8 == 3) {
                        i10 = (I & 32) != 0 ? 1 : 0;
                        if ((I & 128) == 0) {
                        }
                    } else {
                        i10 = 0;
                    }
                    z9 = false;
                }
                if (z9) {
                    i10 += 4;
                }
                if (jF < i10) {
                    return false;
                }
                if (a0Var.a() < jF) {
                    return false;
                }
                a0Var.P((int) jF);
            } finally {
                a0Var.O(iE);
            }
        }
    }

    private static byte[] d(byte[] bArr, int i8, int i9) {
        return i9 <= i8 ? m0.f15864f : Arrays.copyOfRange(bArr, i8, i9);
    }

    private static ApicFrame f(a0 a0Var, int i8, int i9) throws UnsupportedEncodingException {
        int iY;
        String str;
        int iC = a0Var.C();
        String strV = v(iC);
        int i10 = i8 - 1;
        byte[] bArr = new byte[i10];
        a0Var.j(bArr, 0, i10);
        if (i9 == 2) {
            str = "image/" + s2.b.e(new String(bArr, 0, 3, "ISO-8859-1"));
            if ("image/jpg".equals(str)) {
                str = "image/jpeg";
            }
            iY = 2;
        } else {
            iY = y(bArr, 0);
            String strE = s2.b.e(new String(bArr, 0, iY, "ISO-8859-1"));
            if (strE.indexOf(47) == -1) {
                str = "image/" + strE;
            } else {
                str = strE;
            }
        }
        int i11 = bArr[iY + 1] & 255;
        int i12 = iY + 2;
        int iX = x(bArr, i12, iC);
        return new ApicFrame(str, new String(bArr, i12, iX - i12, strV), i11, d(bArr, iX + u(iC), i10));
    }

    private static BinaryFrame g(a0 a0Var, int i8, String str) {
        byte[] bArr = new byte[i8];
        a0Var.j(bArr, 0, i8);
        return new BinaryFrame(str, bArr);
    }

    private static ChapterFrame h(a0 a0Var, int i8, int i9, boolean z8, int i10, a aVar) throws UnsupportedEncodingException {
        int iE = a0Var.e();
        int iY = y(a0Var.d(), iE);
        String str = new String(a0Var.d(), iE, iY - iE, "ISO-8859-1");
        a0Var.O(iY + 1);
        int iM = a0Var.m();
        int iM2 = a0Var.m();
        long jE = a0Var.E();
        long j8 = jE == 4294967295L ? -1L : jE;
        long jE2 = a0Var.E();
        long j9 = jE2 == 4294967295L ? -1L : jE2;
        ArrayList arrayList = new ArrayList();
        int i11 = iE + i8;
        while (a0Var.e() < i11) {
            Id3Frame id3FrameK = k(i9, a0Var, z8, i10, aVar);
            if (id3FrameK != null) {
                arrayList.add(id3FrameK);
            }
        }
        return new ChapterFrame(str, iM, iM2, j8, j9, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    private static ChapterTocFrame i(a0 a0Var, int i8, int i9, boolean z8, int i10, a aVar) throws UnsupportedEncodingException {
        int iE = a0Var.e();
        int iY = y(a0Var.d(), iE);
        String str = new String(a0Var.d(), iE, iY - iE, "ISO-8859-1");
        a0Var.O(iY + 1);
        int iC = a0Var.C();
        boolean z9 = (iC & 2) != 0;
        boolean z10 = (iC & 1) != 0;
        int iC2 = a0Var.C();
        String[] strArr = new String[iC2];
        for (int i11 = 0; i11 < iC2; i11++) {
            int iE2 = a0Var.e();
            int iY2 = y(a0Var.d(), iE2);
            strArr[i11] = new String(a0Var.d(), iE2, iY2 - iE2, "ISO-8859-1");
            a0Var.O(iY2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i12 = iE + i8;
        while (a0Var.e() < i12) {
            Id3Frame id3FrameK = k(i9, a0Var, z8, i10, aVar);
            if (id3FrameK != null) {
                arrayList.add(id3FrameK);
            }
        }
        return new ChapterTocFrame(str, z9, z10, strArr, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    private static CommentFrame j(a0 a0Var, int i8) throws UnsupportedEncodingException {
        if (i8 < 4) {
            return null;
        }
        int iC = a0Var.C();
        String strV = v(iC);
        byte[] bArr = new byte[3];
        a0Var.j(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i9 = i8 - 4;
        byte[] bArr2 = new byte[i9];
        a0Var.j(bArr2, 0, i9);
        int iX = x(bArr2, 0, iC);
        String str2 = new String(bArr2, 0, iX, strV);
        int iU = iX + u(iC);
        return new CommentFrame(str, str2, p(bArr2, iU, x(bArr2, iU, iC), strV));
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01ea A[Catch: all -> 0x012e, UnsupportedEncodingException -> 0x0218, TryCatch #0 {UnsupportedEncodingException -> 0x0218, blocks: (B:91:0x011c, B:159:0x01f4, B:93:0x0124, B:102:0x013d, B:104:0x0145, B:112:0x015f, B:121:0x0177, B:132:0x0192, B:139:0x01a4, B:145:0x01b3, B:150:0x01cb, B:156:0x01e5, B:157:0x01ea), top: B:169:0x0112, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.google.android.exoplayer2.metadata.id3.Id3Frame k(int r19, p2.a0 r20, boolean r21, int r22, r1.b.a r23) {
        /*
            Method dump skipped, instructions count: 558
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r1.b.k(int, p2.a0, boolean, int, r1.b$a):com.google.android.exoplayer2.metadata.id3.Id3Frame");
    }

    private static GeobFrame l(a0 a0Var, int i8) throws UnsupportedEncodingException {
        int iC = a0Var.C();
        String strV = v(iC);
        int i9 = i8 - 1;
        byte[] bArr = new byte[i9];
        a0Var.j(bArr, 0, i9);
        int iY = y(bArr, 0);
        String str = new String(bArr, 0, iY, "ISO-8859-1");
        int i10 = iY + 1;
        int iX = x(bArr, i10, iC);
        String strP = p(bArr, i10, iX, strV);
        int iU = iX + u(iC);
        int iX2 = x(bArr, iU, iC);
        return new GeobFrame(str, strP, p(bArr, iU, iX2, strV), d(bArr, iX2 + u(iC), i9));
    }

    private static C0192b m(a0 a0Var) {
        StringBuilder sb;
        String string;
        if (a0Var.a() < 10) {
            string = "Data too short to be an ID3 tag";
        } else {
            int iF = a0Var.F();
            boolean z8 = false;
            if (iF == 4801587) {
                int iC = a0Var.C();
                a0Var.P(1);
                int iC2 = a0Var.C();
                int iB = a0Var.B();
                if (iC == 2) {
                    if ((iC2 & 64) != 0) {
                        string = "Skipped ID3 tag with majorVersion=2 and undefined compression scheme";
                    }
                } else if (iC == 3) {
                    if ((iC2 & 64) != 0) {
                        int iM = a0Var.m();
                        a0Var.P(iM);
                        iB -= iM + 4;
                    }
                } else if (iC == 4) {
                    if ((iC2 & 64) != 0) {
                        int iB2 = a0Var.B();
                        a0Var.P(iB2 - 4);
                        iB -= iB2;
                    }
                    if ((iC2 & 16) != 0) {
                        iB -= 10;
                    }
                } else {
                    sb = new StringBuilder();
                    sb.append("Skipped ID3 tag with unsupported majorVersion=");
                    sb.append(iC);
                }
                if (iC < 4 && (iC2 & 128) != 0) {
                    z8 = true;
                }
                return new C0192b(iC, z8, iB);
            }
            sb = new StringBuilder();
            sb.append("Unexpected first three bytes of ID3 tag header: 0x");
            sb.append(String.format("%06X", Integer.valueOf(iF)));
            string = sb.toString();
        }
        r.i("Id3Decoder", string);
        return null;
    }

    private static MlltFrame n(a0 a0Var, int i8) {
        int I = a0Var.I();
        int iF = a0Var.F();
        int iF2 = a0Var.F();
        int iC = a0Var.C();
        int iC2 = a0Var.C();
        z zVar = new z();
        zVar.m(a0Var);
        int i9 = ((i8 - 10) * 8) / (iC + iC2);
        int[] iArr = new int[i9];
        int[] iArr2 = new int[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            int iH = zVar.h(iC);
            int iH2 = zVar.h(iC2);
            iArr[i10] = iH;
            iArr2[i10] = iH2;
        }
        return new MlltFrame(I, iF, iF2, iArr, iArr2);
    }

    private static PrivFrame o(a0 a0Var, int i8) throws UnsupportedEncodingException {
        byte[] bArr = new byte[i8];
        a0Var.j(bArr, 0, i8);
        int iY = y(bArr, 0);
        return new PrivFrame(new String(bArr, 0, iY, "ISO-8859-1"), d(bArr, iY + 1, i8));
    }

    private static String p(byte[] bArr, int i8, int i9, String str) throws UnsupportedEncodingException {
        return (i9 <= i8 || i9 > bArr.length) ? "" : new String(bArr, i8, i9 - i8, str);
    }

    private static TextInformationFrame q(a0 a0Var, int i8, String str) throws UnsupportedEncodingException {
        if (i8 < 1) {
            return null;
        }
        int iC = a0Var.C();
        String strV = v(iC);
        int i9 = i8 - 1;
        byte[] bArr = new byte[i9];
        a0Var.j(bArr, 0, i9);
        return new TextInformationFrame(str, null, new String(bArr, 0, x(bArr, 0, iC), strV));
    }

    private static TextInformationFrame r(a0 a0Var, int i8) throws UnsupportedEncodingException {
        if (i8 < 1) {
            return null;
        }
        int iC = a0Var.C();
        String strV = v(iC);
        int i9 = i8 - 1;
        byte[] bArr = new byte[i9];
        a0Var.j(bArr, 0, i9);
        int iX = x(bArr, 0, iC);
        String str = new String(bArr, 0, iX, strV);
        int iU = iX + u(iC);
        return new TextInformationFrame("TXXX", str, p(bArr, iU, x(bArr, iU, iC), strV));
    }

    private static UrlLinkFrame s(a0 a0Var, int i8, String str) throws UnsupportedEncodingException {
        byte[] bArr = new byte[i8];
        a0Var.j(bArr, 0, i8);
        return new UrlLinkFrame(str, null, new String(bArr, 0, y(bArr, 0), "ISO-8859-1"));
    }

    private static UrlLinkFrame t(a0 a0Var, int i8) throws UnsupportedEncodingException {
        if (i8 < 1) {
            return null;
        }
        int iC = a0Var.C();
        String strV = v(iC);
        int i9 = i8 - 1;
        byte[] bArr = new byte[i9];
        a0Var.j(bArr, 0, i9);
        int iX = x(bArr, 0, iC);
        String str = new String(bArr, 0, iX, strV);
        int iU = iX + u(iC);
        return new UrlLinkFrame("WXXX", str, p(bArr, iU, y(bArr, iU), "ISO-8859-1"));
    }

    private static int u(int i8) {
        return (i8 == 0 || i8 == 3) ? 1 : 2;
    }

    private static String v(int i8) {
        return i8 != 1 ? i8 != 2 ? i8 != 3 ? "ISO-8859-1" : "UTF-8" : "UTF-16BE" : "UTF-16";
    }

    private static String w(int i8, int i9, int i10, int i11, int i12) {
        return i8 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf(i11)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12));
    }

    private static int x(byte[] bArr, int i8, int i9) {
        int iY = y(bArr, i8);
        if (i9 == 0 || i9 == 3) {
            return iY;
        }
        while (iY < bArr.length - 1) {
            if ((iY - i8) % 2 == 0 && bArr[iY + 1] == 0) {
                return iY;
            }
            iY = y(bArr, iY + 1);
        }
        return bArr.length;
    }

    private static int y(byte[] bArr, int i8) {
        while (i8 < bArr.length) {
            if (bArr[i8] == 0) {
                return i8;
            }
            i8++;
        }
        return bArr.length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean z(int i8, int i9, int i10, int i11, int i12) {
        return false;
    }

    @Override // n1.f
    protected Metadata b(d dVar, ByteBuffer byteBuffer) {
        return e(byteBuffer.array(), byteBuffer.limit());
    }

    public Metadata e(byte[] bArr, int i8) {
        ArrayList arrayList = new ArrayList();
        a0 a0Var = new a0(bArr, i8);
        C0192b c0192bM = m(a0Var);
        if (c0192bM == null) {
            return null;
        }
        int iE = a0Var.e();
        int i9 = c0192bM.f16326a == 2 ? 6 : 10;
        int iA = c0192bM.f16328c;
        if (c0192bM.f16327b) {
            iA = A(a0Var, c0192bM.f16328c);
        }
        a0Var.N(iE + iA);
        boolean z8 = false;
        if (!B(a0Var, c0192bM.f16326a, i9, false)) {
            if (c0192bM.f16326a != 4 || !B(a0Var, 4, i9, true)) {
                r.i("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + c0192bM.f16326a);
                return null;
            }
            z8 = true;
        }
        while (a0Var.a() >= i9) {
            Id3Frame id3FrameK = k(c0192bM.f16326a, a0Var, z8, i9, this.f16325a);
            if (id3FrameK != null) {
                arrayList.add(id3FrameK);
            }
        }
        return new Metadata(arrayList);
    }
}
