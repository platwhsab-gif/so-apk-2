package g1;

import a1.b0;
import a1.e0;
import a1.f0;
import a1.l;
import a1.m;
import a1.n;
import a1.q;
import a1.r;
import android.net.Uri;
import android.util.Pair;
import android.util.SparseArray;
import com.google.android.exoplayer2.drm.DrmInitData;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import p2.a0;
import p2.m0;
import p2.s;
import p2.w;
import v0.j;
import v0.m2;

/* loaded from: classes.dex */
public class e implements l {

    /* renamed from: c0, reason: collision with root package name */
    public static final r f11720c0 = new r() { // from class: g1.d
        @Override // a1.r
        public final l[] a() {
            return e.B();
        }

        @Override // a1.r
        public /* synthetic */ l[] b(Uri uri, Map map) {
            return q.a(this, uri, map);
        }
    };

    /* renamed from: d0, reason: collision with root package name */
    private static final byte[] f11721d0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* renamed from: e0, reason: collision with root package name */
    private static final byte[] f11722e0 = m0.m0("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");

    /* renamed from: f0, reason: collision with root package name */
    private static final byte[] f11723f0 = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};

    /* renamed from: g0, reason: collision with root package name */
    private static final byte[] f11724g0 = {87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};

    /* renamed from: h0, reason: collision with root package name */
    private static final UUID f11725h0 = new UUID(72057594037932032L, -9223371306706625679L);

    /* renamed from: i0, reason: collision with root package name */
    private static final Map<String, Integer> f11726i0;
    private long A;
    private long B;
    private s C;
    private s D;
    private boolean E;
    private boolean F;
    private int G;
    private long H;
    private long I;
    private int J;
    private int K;
    private int[] L;
    private int M;
    private int N;
    private int O;
    private int P;
    private boolean Q;
    private long R;
    private int S;
    private int T;
    private int U;
    private boolean V;
    private boolean W;
    private boolean X;
    private int Y;
    private byte Z;

    /* renamed from: a, reason: collision with root package name */
    private final g1.c f11727a;

    /* renamed from: a0, reason: collision with root package name */
    private boolean f11728a0;

    /* renamed from: b, reason: collision with root package name */
    private final g f11729b;

    /* renamed from: b0, reason: collision with root package name */
    private n f11730b0;

    /* renamed from: c, reason: collision with root package name */
    private final SparseArray<c> f11731c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f11732d;

    /* renamed from: e, reason: collision with root package name */
    private final a0 f11733e;

    /* renamed from: f, reason: collision with root package name */
    private final a0 f11734f;

    /* renamed from: g, reason: collision with root package name */
    private final a0 f11735g;

    /* renamed from: h, reason: collision with root package name */
    private final a0 f11736h;

    /* renamed from: i, reason: collision with root package name */
    private final a0 f11737i;

    /* renamed from: j, reason: collision with root package name */
    private final a0 f11738j;

    /* renamed from: k, reason: collision with root package name */
    private final a0 f11739k;

    /* renamed from: l, reason: collision with root package name */
    private final a0 f11740l;

    /* renamed from: m, reason: collision with root package name */
    private final a0 f11741m;

    /* renamed from: n, reason: collision with root package name */
    private final a0 f11742n;

    /* renamed from: o, reason: collision with root package name */
    private ByteBuffer f11743o;

    /* renamed from: p, reason: collision with root package name */
    private long f11744p;

    /* renamed from: q, reason: collision with root package name */
    private long f11745q;

    /* renamed from: r, reason: collision with root package name */
    private long f11746r;

    /* renamed from: s, reason: collision with root package name */
    private long f11747s;

    /* renamed from: t, reason: collision with root package name */
    private long f11748t;

    /* renamed from: u, reason: collision with root package name */
    private c f11749u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f11750v;

    /* renamed from: w, reason: collision with root package name */
    private int f11751w;

    /* renamed from: x, reason: collision with root package name */
    private long f11752x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f11753y;

    /* renamed from: z, reason: collision with root package name */
    private long f11754z;

    private final class b implements g1.b {
        private b() {
        }

        @Override // g1.b
        public void a(int i8) throws m2 {
            e.this.p(i8);
        }

        @Override // g1.b
        public int b(int i8) {
            return e.this.v(i8);
        }

        @Override // g1.b
        public void c(int i8, int i9, m mVar) throws IOException {
            e.this.m(i8, i9, mVar);
        }

        @Override // g1.b
        public boolean d(int i8) {
            return e.this.A(i8);
        }

        @Override // g1.b
        public void e(int i8, String str) throws m2 {
            e.this.I(i8, str);
        }

        @Override // g1.b
        public void f(int i8, double d8) throws m2 {
            e.this.s(i8, d8);
        }

        @Override // g1.b
        public void g(int i8, long j8, long j9) throws m2 {
            e.this.H(i8, j8, j9);
        }

        @Override // g1.b
        public void h(int i8, long j8) throws m2 {
            e.this.y(i8, j8);
        }
    }

    protected static final class c {
        public byte[] N;
        public f0 T;
        public boolean U;
        public e0 X;
        public int Y;

        /* renamed from: a, reason: collision with root package name */
        public String f11756a;

        /* renamed from: b, reason: collision with root package name */
        public String f11757b;

        /* renamed from: c, reason: collision with root package name */
        public int f11758c;

        /* renamed from: d, reason: collision with root package name */
        public int f11759d;

        /* renamed from: e, reason: collision with root package name */
        public int f11760e;

        /* renamed from: f, reason: collision with root package name */
        public int f11761f;

        /* renamed from: g, reason: collision with root package name */
        private int f11762g;

        /* renamed from: h, reason: collision with root package name */
        public boolean f11763h;

        /* renamed from: i, reason: collision with root package name */
        public byte[] f11764i;

        /* renamed from: j, reason: collision with root package name */
        public e0.a f11765j;

        /* renamed from: k, reason: collision with root package name */
        public byte[] f11766k;

        /* renamed from: l, reason: collision with root package name */
        public DrmInitData f11767l;

        /* renamed from: m, reason: collision with root package name */
        public int f11768m = -1;

        /* renamed from: n, reason: collision with root package name */
        public int f11769n = -1;

        /* renamed from: o, reason: collision with root package name */
        public int f11770o = -1;

        /* renamed from: p, reason: collision with root package name */
        public int f11771p = -1;

        /* renamed from: q, reason: collision with root package name */
        public int f11772q = 0;

        /* renamed from: r, reason: collision with root package name */
        public int f11773r = -1;

        /* renamed from: s, reason: collision with root package name */
        public float f11774s = 0.0f;

        /* renamed from: t, reason: collision with root package name */
        public float f11775t = 0.0f;

        /* renamed from: u, reason: collision with root package name */
        public float f11776u = 0.0f;

        /* renamed from: v, reason: collision with root package name */
        public byte[] f11777v = null;

        /* renamed from: w, reason: collision with root package name */
        public int f11778w = -1;

        /* renamed from: x, reason: collision with root package name */
        public boolean f11779x = false;

        /* renamed from: y, reason: collision with root package name */
        public int f11780y = -1;

        /* renamed from: z, reason: collision with root package name */
        public int f11781z = -1;
        public int A = -1;
        public int B = 1000;
        public int C = 200;
        public float D = -1.0f;
        public float E = -1.0f;
        public float F = -1.0f;
        public float G = -1.0f;
        public float H = -1.0f;
        public float I = -1.0f;
        public float J = -1.0f;
        public float K = -1.0f;
        public float L = -1.0f;
        public float M = -1.0f;
        public int O = 1;
        public int P = -1;
        public int Q = 8000;
        public long R = 0;
        public long S = 0;
        public boolean V = true;
        private String W = "eng";

        protected c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f() {
            p2.a.e(this.X);
        }

        private byte[] g(String str) throws m2 {
            byte[] bArr = this.f11766k;
            if (bArr != null) {
                return bArr;
            }
            throw m2.a("Missing CodecPrivate for codec " + str, null);
        }

        private byte[] h() {
            if (this.D == -1.0f || this.E == -1.0f || this.F == -1.0f || this.G == -1.0f || this.H == -1.0f || this.I == -1.0f || this.J == -1.0f || this.K == -1.0f || this.L == -1.0f || this.M == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.put((byte) 0);
            byteBufferOrder.putShort((short) ((this.D * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.E * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.F * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.G * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.H * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.I * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.J * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.K * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) (this.L + 0.5f));
            byteBufferOrder.putShort((short) (this.M + 0.5f));
            byteBufferOrder.putShort((short) this.B);
            byteBufferOrder.putShort((short) this.C);
            return bArr;
        }

        private static Pair<String, List<byte[]>> k(a0 a0Var) throws m2 {
            try {
                a0Var.P(16);
                long jS = a0Var.s();
                if (jS == 1482049860) {
                    return new Pair<>("video/divx", null);
                }
                if (jS == 859189832) {
                    return new Pair<>("video/3gpp", null);
                }
                if (jS != 826496599) {
                    p2.r.i("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                    return new Pair<>("video/x-unknown", null);
                }
                byte[] bArrD = a0Var.d();
                for (int iE = a0Var.e() + 20; iE < bArrD.length - 4; iE++) {
                    if (bArrD[iE] == 0 && bArrD[iE + 1] == 0 && bArrD[iE + 2] == 1 && bArrD[iE + 3] == 15) {
                        return new Pair<>("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArrD, iE, bArrD.length)));
                    }
                }
                throw m2.a("Failed to find FourCC VC1 initialization data", null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw m2.a("Error parsing FourCC private data", null);
            }
        }

        private static boolean l(a0 a0Var) throws m2 {
            try {
                int iU = a0Var.u();
                if (iU == 1) {
                    return true;
                }
                if (iU != 65534) {
                    return false;
                }
                a0Var.O(24);
                if (a0Var.v() == e.f11725h0.getMostSignificantBits()) {
                    if (a0Var.v() == e.f11725h0.getLeastSignificantBits()) {
                        return true;
                    }
                }
                return false;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw m2.a("Error parsing MS/ACM codec private", null);
            }
        }

        private static List<byte[]> m(byte[] bArr) throws m2 {
            try {
                if (bArr[0] != 2) {
                    throw m2.a("Error parsing vorbis codec private", null);
                }
                int i8 = 1;
                int i9 = 0;
                while ((bArr[i8] & 255) == 255) {
                    i9 += 255;
                    i8++;
                }
                int i10 = i8 + 1;
                int i11 = i9 + (bArr[i8] & 255);
                int i12 = 0;
                while ((bArr[i10] & 255) == 255) {
                    i12 += 255;
                    i10++;
                }
                int i13 = i10 + 1;
                int i14 = i12 + (bArr[i10] & 255);
                if (bArr[i13] != 1) {
                    throw m2.a("Error parsing vorbis codec private", null);
                }
                byte[] bArr2 = new byte[i11];
                System.arraycopy(bArr, i13, bArr2, 0, i11);
                int i15 = i13 + i11;
                if (bArr[i15] != 3) {
                    throw m2.a("Error parsing vorbis codec private", null);
                }
                int i16 = i15 + i14;
                if (bArr[i16] != 5) {
                    throw m2.a("Error parsing vorbis codec private", null);
                }
                byte[] bArr3 = new byte[bArr.length - i16];
                System.arraycopy(bArr, i16, bArr3, 0, bArr.length - i16);
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(bArr2);
                arrayList.add(bArr3);
                return arrayList;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw m2.a("Error parsing vorbis codec private", null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean o(boolean z8) {
            return "A_OPUS".equals(this.f11757b) ? z8 : this.f11761f > 0;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:201:0x03da  */
        /* JADX WARN: Removed duplicated region for block: B:206:0x03f3  */
        /* JADX WARN: Removed duplicated region for block: B:207:0x03f5  */
        /* JADX WARN: Removed duplicated region for block: B:210:0x0402  */
        /* JADX WARN: Removed duplicated region for block: B:211:0x0414  */
        /* JADX WARN: Removed duplicated region for block: B:276:0x051f  */
        /* JADX WARN: Removed duplicated region for block: B:4:0x0015  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void i(a1.n r20, int r21) throws v0.m2 {
            /*
                Method dump skipped, instructions count: 1588
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: g1.e.c.i(a1.n, int):void");
        }

        public void j() {
            f0 f0Var = this.T;
            if (f0Var != null) {
                f0Var.a(this.X, this.f11765j);
            }
        }

        public void n() {
            f0 f0Var = this.T;
            if (f0Var != null) {
                f0Var.b();
            }
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("htc_video_rotA-000", 0);
        map.put("htc_video_rotA-090", 90);
        map.put("htc_video_rotA-180", 180);
        map.put("htc_video_rotA-270", 270);
        f11726i0 = Collections.unmodifiableMap(map);
    }

    public e() {
        this(0);
    }

    public e(int i8) {
        this(new g1.a(), i8);
    }

    e(g1.c cVar, int i8) {
        this.f11745q = -1L;
        this.f11746r = -9223372036854775807L;
        this.f11747s = -9223372036854775807L;
        this.f11748t = -9223372036854775807L;
        this.f11754z = -1L;
        this.A = -1L;
        this.B = -9223372036854775807L;
        this.f11727a = cVar;
        cVar.d(new b());
        this.f11732d = (i8 & 1) == 0;
        this.f11729b = new g();
        this.f11731c = new SparseArray<>();
        this.f11735g = new a0(4);
        this.f11736h = new a0(ByteBuffer.allocate(4).putInt(-1).array());
        this.f11737i = new a0(4);
        this.f11733e = new a0(w.f15900a);
        this.f11734f = new a0(4);
        this.f11738j = new a0();
        this.f11739k = new a0();
        this.f11740l = new a0(8);
        this.f11741m = new a0();
        this.f11742n = new a0();
        this.L = new int[1];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ l[] B() {
        return new l[]{new e()};
    }

    private boolean C(a1.a0 a0Var, long j8) {
        if (this.f11753y) {
            this.A = j8;
            a0Var.f96a = this.f11754z;
            this.f11753y = false;
            return true;
        }
        if (this.f11750v) {
            long j9 = this.A;
            if (j9 != -1) {
                a0Var.f96a = j9;
                this.A = -1L;
                return true;
            }
        }
        return false;
    }

    private void D(m mVar, int i8) throws IOException {
        if (this.f11735g.f() >= i8) {
            return;
        }
        if (this.f11735g.b() < i8) {
            a0 a0Var = this.f11735g;
            a0Var.c(Math.max(a0Var.b() * 2, i8));
        }
        mVar.readFully(this.f11735g.d(), this.f11735g.f(), i8 - this.f11735g.f());
        this.f11735g.N(i8);
    }

    private void E() {
        this.S = 0;
        this.T = 0;
        this.U = 0;
        this.V = false;
        this.W = false;
        this.X = false;
        this.Y = 0;
        this.Z = (byte) 0;
        this.f11728a0 = false;
        this.f11738j.K(0);
    }

    private long F(long j8) throws m2 {
        long j9 = this.f11746r;
        if (j9 != -9223372036854775807L) {
            return m0.N0(j8, j9, 1000L);
        }
        throw m2.a("Can't scale timecode prior to timecodeScale being set.", null);
    }

    private static void G(String str, long j8, byte[] bArr) {
        byte[] bArrT;
        int i8;
        str.hashCode();
        switch (str) {
            case "S_TEXT/ASS":
                bArrT = t(j8, "%01d:%02d:%02d:%02d", 10000L);
                i8 = 21;
                break;
            case "S_TEXT/WEBVTT":
                bArrT = t(j8, "%02d:%02d:%02d.%03d", 1000L);
                i8 = 25;
                break;
            case "S_TEXT/UTF8":
                bArrT = t(j8, "%02d:%02d:%02d,%03d", 1000L);
                i8 = 19;
                break;
            default:
                throw new IllegalArgumentException();
        }
        System.arraycopy(bArrT, 0, bArr, i8, bArrT.length);
    }

    private int J(m mVar, c cVar, int i8, boolean z8) throws IOException {
        int i9;
        if ("S_TEXT/UTF8".equals(cVar.f11757b)) {
            K(mVar, f11721d0, i8);
        } else if ("S_TEXT/ASS".equals(cVar.f11757b)) {
            K(mVar, f11723f0, i8);
        } else {
            if (!"S_TEXT/WEBVTT".equals(cVar.f11757b)) {
                e0 e0Var = cVar.X;
                if (!this.V) {
                    if (cVar.f11763h) {
                        this.O &= -1073741825;
                        if (!this.W) {
                            mVar.readFully(this.f11735g.d(), 0, 1);
                            this.S++;
                            if ((this.f11735g.d()[0] & 128) == 128) {
                                throw m2.a("Extension bit is set in signal byte", null);
                            }
                            this.Z = this.f11735g.d()[0];
                            this.W = true;
                        }
                        byte b8 = this.Z;
                        if ((b8 & 1) == 1) {
                            boolean z9 = (b8 & 2) == 2;
                            this.O |= 1073741824;
                            if (!this.f11728a0) {
                                mVar.readFully(this.f11740l.d(), 0, 8);
                                this.S += 8;
                                this.f11728a0 = true;
                                this.f11735g.d()[0] = (byte) ((z9 ? 128 : 0) | 8);
                                this.f11735g.O(0);
                                e0Var.a(this.f11735g, 1, 1);
                                this.T++;
                                this.f11740l.O(0);
                                e0Var.a(this.f11740l, 8, 1);
                                this.T += 8;
                            }
                            if (z9) {
                                if (!this.X) {
                                    mVar.readFully(this.f11735g.d(), 0, 1);
                                    this.S++;
                                    this.f11735g.O(0);
                                    this.Y = this.f11735g.C();
                                    this.X = true;
                                }
                                int i10 = this.Y * 4;
                                this.f11735g.K(i10);
                                mVar.readFully(this.f11735g.d(), 0, i10);
                                this.S += i10;
                                short s8 = (short) ((this.Y / 2) + 1);
                                int i11 = (s8 * 6) + 2;
                                ByteBuffer byteBuffer = this.f11743o;
                                if (byteBuffer == null || byteBuffer.capacity() < i11) {
                                    this.f11743o = ByteBuffer.allocate(i11);
                                }
                                this.f11743o.position(0);
                                this.f11743o.putShort(s8);
                                int i12 = 0;
                                int i13 = 0;
                                while (true) {
                                    i9 = this.Y;
                                    if (i12 >= i9) {
                                        break;
                                    }
                                    int iG = this.f11735g.G();
                                    if (i12 % 2 == 0) {
                                        this.f11743o.putShort((short) (iG - i13));
                                    } else {
                                        this.f11743o.putInt(iG - i13);
                                    }
                                    i12++;
                                    i13 = iG;
                                }
                                int i14 = (i8 - this.S) - i13;
                                int i15 = i9 % 2;
                                ByteBuffer byteBuffer2 = this.f11743o;
                                if (i15 == 1) {
                                    byteBuffer2.putInt(i14);
                                } else {
                                    byteBuffer2.putShort((short) i14);
                                    this.f11743o.putInt(0);
                                }
                                this.f11741m.M(this.f11743o.array(), i11);
                                e0Var.a(this.f11741m, i11, 1);
                                this.T += i11;
                            }
                        }
                    } else {
                        byte[] bArr = cVar.f11764i;
                        if (bArr != null) {
                            this.f11738j.M(bArr, bArr.length);
                        }
                    }
                    if (cVar.o(z8)) {
                        this.O |= 268435456;
                        this.f11742n.K(0);
                        int iF = (this.f11738j.f() + i8) - this.S;
                        this.f11735g.K(4);
                        this.f11735g.d()[0] = (byte) ((iF >> 24) & 255);
                        this.f11735g.d()[1] = (byte) ((iF >> 16) & 255);
                        this.f11735g.d()[2] = (byte) ((iF >> 8) & 255);
                        this.f11735g.d()[3] = (byte) (iF & 255);
                        e0Var.a(this.f11735g, 4, 2);
                        this.T += 4;
                    }
                    this.V = true;
                }
                int iF2 = i8 + this.f11738j.f();
                if (!"V_MPEG4/ISO/AVC".equals(cVar.f11757b) && !"V_MPEGH/ISO/HEVC".equals(cVar.f11757b)) {
                    if (cVar.T != null) {
                        p2.a.f(this.f11738j.f() == 0);
                        cVar.T.d(mVar);
                    }
                    while (true) {
                        int i16 = this.S;
                        if (i16 >= iF2) {
                            break;
                        }
                        int iL = L(mVar, e0Var, iF2 - i16);
                        this.S += iL;
                        this.T += iL;
                    }
                } else {
                    byte[] bArrD = this.f11734f.d();
                    bArrD[0] = 0;
                    bArrD[1] = 0;
                    bArrD[2] = 0;
                    int i17 = cVar.Y;
                    int i18 = 4 - i17;
                    while (this.S < iF2) {
                        int i19 = this.U;
                        if (i19 == 0) {
                            M(mVar, bArrD, i18, i17);
                            this.S += i17;
                            this.f11734f.O(0);
                            this.U = this.f11734f.G();
                            this.f11733e.O(0);
                            e0Var.d(this.f11733e, 4);
                            this.T += 4;
                        } else {
                            int iL2 = L(mVar, e0Var, i19);
                            this.S += iL2;
                            this.T += iL2;
                            this.U -= iL2;
                        }
                    }
                }
                if ("A_VORBIS".equals(cVar.f11757b)) {
                    this.f11736h.O(0);
                    e0Var.d(this.f11736h, 4);
                    this.T += 4;
                }
                return r();
            }
            K(mVar, f11724g0, i8);
        }
        return r();
    }

    private void K(m mVar, byte[] bArr, int i8) throws IOException {
        int length = bArr.length + i8;
        if (this.f11739k.b() < length) {
            this.f11739k.L(Arrays.copyOf(bArr, length + i8));
        } else {
            System.arraycopy(bArr, 0, this.f11739k.d(), 0, bArr.length);
        }
        mVar.readFully(this.f11739k.d(), bArr.length, i8);
        this.f11739k.O(0);
        this.f11739k.N(length);
    }

    private int L(m mVar, e0 e0Var, int i8) throws IOException {
        int iA = this.f11738j.a();
        if (iA <= 0) {
            return e0Var.c(mVar, i8, false);
        }
        int iMin = Math.min(i8, iA);
        e0Var.d(this.f11738j, iMin);
        return iMin;
    }

    private void M(m mVar, byte[] bArr, int i8, int i9) throws IOException {
        int iMin = Math.min(i9, this.f11738j.a());
        mVar.readFully(bArr, i8 + iMin, i9 - iMin);
        if (iMin > 0) {
            this.f11738j.j(bArr, i8, iMin);
        }
    }

    private void j(int i8) throws m2 {
        if (this.C == null || this.D == null) {
            throw m2.a("Element " + i8 + " must be in a Cues", null);
        }
    }

    private void k(int i8) throws m2 {
        if (this.f11749u != null) {
            return;
        }
        throw m2.a("Element " + i8 + " must be in a TrackEntry", null);
    }

    private void l() {
        p2.a.h(this.f11730b0);
    }

    private b0 n(s sVar, s sVar2) {
        int i8;
        if (this.f11745q == -1 || this.f11748t == -9223372036854775807L || sVar == null || sVar.c() == 0 || sVar2 == null || sVar2.c() != sVar.c()) {
            return new b0.b(this.f11748t);
        }
        int iC = sVar.c();
        int[] iArrCopyOf = new int[iC];
        long[] jArrCopyOf = new long[iC];
        long[] jArrCopyOf2 = new long[iC];
        long[] jArrCopyOf3 = new long[iC];
        int i9 = 0;
        for (int i10 = 0; i10 < iC; i10++) {
            jArrCopyOf3[i10] = sVar.b(i10);
            jArrCopyOf[i10] = this.f11745q + sVar2.b(i10);
        }
        while (true) {
            i8 = iC - 1;
            if (i9 >= i8) {
                break;
            }
            int i11 = i9 + 1;
            iArrCopyOf[i9] = (int) (jArrCopyOf[i11] - jArrCopyOf[i9]);
            jArrCopyOf2[i9] = jArrCopyOf3[i11] - jArrCopyOf3[i9];
            i9 = i11;
        }
        iArrCopyOf[i8] = (int) ((this.f11745q + this.f11744p) - jArrCopyOf[i8]);
        jArrCopyOf2[i8] = this.f11748t - jArrCopyOf3[i8];
        long j8 = jArrCopyOf2[i8];
        if (j8 <= 0) {
            p2.r.i("MatroskaExtractor", "Discarding last cue point with unexpected duration: " + j8);
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i8);
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i8);
            jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i8);
            jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i8);
        }
        return new a1.d(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
    }

    private void o(c cVar, long j8, int i8, int i9, int i10) {
        String str;
        f0 f0Var = cVar.T;
        if (f0Var != null) {
            f0Var.c(cVar.X, j8, i8, i9, i10, cVar.f11765j);
        } else {
            if ("S_TEXT/UTF8".equals(cVar.f11757b) || "S_TEXT/ASS".equals(cVar.f11757b) || "S_TEXT/WEBVTT".equals(cVar.f11757b)) {
                if (this.K > 1) {
                    str = "Skipping subtitle sample in laced block.";
                } else {
                    long j9 = this.I;
                    if (j9 == -9223372036854775807L) {
                        str = "Skipping subtitle sample with no duration.";
                    } else {
                        G(cVar.f11757b, j9, this.f11739k.d());
                        int iE = this.f11739k.e();
                        while (true) {
                            if (iE >= this.f11739k.f()) {
                                break;
                            }
                            if (this.f11739k.d()[iE] == 0) {
                                this.f11739k.N(iE);
                                break;
                            }
                            iE++;
                        }
                        e0 e0Var = cVar.X;
                        a0 a0Var = this.f11739k;
                        e0Var.d(a0Var, a0Var.f());
                        i9 += this.f11739k.f();
                    }
                }
                p2.r.i("MatroskaExtractor", str);
            }
            if ((268435456 & i8) != 0) {
                if (this.K > 1) {
                    this.f11742n.K(0);
                } else {
                    int iF = this.f11742n.f();
                    cVar.X.a(this.f11742n, iF, 2);
                    i9 += iF;
                }
            }
            cVar.X.f(j8, i8, i9, i10, cVar.f11765j);
        }
        this.F = true;
    }

    private static int[] q(int[] iArr, int i8) {
        return iArr == null ? new int[i8] : iArr.length >= i8 ? iArr : new int[Math.max(iArr.length * 2, i8)];
    }

    private int r() {
        int i8 = this.T;
        E();
        return i8;
    }

    private static byte[] t(long j8, String str, long j9) {
        p2.a.a(j8 != -9223372036854775807L);
        int i8 = (int) (j8 / 3600000000L);
        long j10 = j8 - ((i8 * 3600) * 1000000);
        int i9 = (int) (j10 / 60000000);
        long j11 = j10 - ((i9 * 60) * 1000000);
        int i10 = (int) (j11 / 1000000);
        return m0.m0(String.format(Locale.US, str, Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf((int) ((j11 - (i10 * 1000000)) / j9))));
    }

    private static boolean z(String str) {
        str.hashCode();
        switch (str) {
            case "V_MPEG4/ISO/AP":
            case "V_MPEG4/ISO/SP":
            case "A_MS/ACM":
            case "A_TRUEHD":
            case "A_VORBIS":
            case "A_MPEG/L2":
            case "A_MPEG/L3":
            case "V_MS/VFW/FOURCC":
            case "S_DVBSUB":
            case "V_MPEG4/ISO/ASP":
            case "V_MPEG4/ISO/AVC":
            case "S_VOBSUB":
            case "A_DTS/LOSSLESS":
            case "A_AAC":
            case "A_AC3":
            case "A_DTS":
            case "V_AV1":
            case "V_VP8":
            case "V_VP9":
            case "S_HDMV/PGS":
            case "V_THEORA":
            case "A_DTS/EXPRESS":
            case "A_PCM/FLOAT/IEEE":
            case "A_PCM/INT/BIG":
            case "A_PCM/INT/LIT":
            case "S_TEXT/ASS":
            case "V_MPEGH/ISO/HEVC":
            case "S_TEXT/WEBVTT":
            case "S_TEXT/UTF8":
            case "V_MPEG2":
            case "A_EAC3":
            case "A_FLAC":
            case "A_OPUS":
                return true;
            default:
                return false;
        }
    }

    protected boolean A(int i8) {
        return i8 == 357149030 || i8 == 524531317 || i8 == 475249515 || i8 == 374648427;
    }

    protected void H(int i8, long j8, long j9) throws m2 {
        l();
        if (i8 == 160) {
            this.Q = false;
            this.R = 0L;
            return;
        }
        if (i8 == 174) {
            this.f11749u = new c();
            return;
        }
        if (i8 == 187) {
            this.E = false;
            return;
        }
        if (i8 == 19899) {
            this.f11751w = -1;
            this.f11752x = -1L;
            return;
        }
        if (i8 == 20533) {
            u(i8).f11763h = true;
            return;
        }
        if (i8 == 21968) {
            u(i8).f11779x = true;
            return;
        }
        if (i8 == 408125543) {
            long j10 = this.f11745q;
            if (j10 != -1 && j10 != j8) {
                throw m2.a("Multiple Segment elements not supported", null);
            }
            this.f11745q = j8;
            this.f11744p = j9;
            return;
        }
        if (i8 == 475249515) {
            this.C = new s();
            this.D = new s();
        } else if (i8 == 524531317 && !this.f11750v) {
            if (this.f11732d && this.f11754z != -1) {
                this.f11753y = true;
            } else {
                this.f11730b0.j(new b0.b(this.f11748t));
                this.f11750v = true;
            }
        }
    }

    protected void I(int i8, String str) throws m2 {
        if (i8 == 134) {
            u(i8).f11757b = str;
            return;
        }
        if (i8 != 17026) {
            if (i8 == 21358) {
                u(i8).f11756a = str;
                return;
            } else {
                if (i8 != 2274716) {
                    return;
                }
                u(i8).W = str;
                return;
            }
        }
        if ("webm".equals(str) || "matroska".equals(str)) {
            return;
        }
        throw m2.a("DocType " + str + " not supported", null);
    }

    @Override // a1.l
    public final void a() {
    }

    @Override // a1.l
    public void c(long j8, long j9) {
        this.B = -9223372036854775807L;
        this.G = 0;
        this.f11727a.c();
        this.f11729b.e();
        E();
        for (int i8 = 0; i8 < this.f11731c.size(); i8++) {
            this.f11731c.valueAt(i8).n();
        }
    }

    @Override // a1.l
    public final void d(n nVar) {
        this.f11730b0 = nVar;
    }

    @Override // a1.l
    public final int f(m mVar, a1.a0 a0Var) throws IOException {
        this.F = false;
        boolean zB = true;
        while (zB && !this.F) {
            zB = this.f11727a.b(mVar);
            if (zB && C(a0Var, mVar.getPosition())) {
                return 1;
            }
        }
        if (zB) {
            return 0;
        }
        for (int i8 = 0; i8 < this.f11731c.size(); i8++) {
            c cVarValueAt = this.f11731c.valueAt(i8);
            cVarValueAt.f();
            cVarValueAt.j();
        }
        return -1;
    }

    @Override // a1.l
    public final boolean h(m mVar) throws IOException {
        return new f().b(mVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x023b, code lost:
    
        throw v0.m2.a("EBML lacing sample size out of range.", null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void m(int r21, int r22, a1.m r23) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 755
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g1.e.m(int, int, a1.m):void");
    }

    protected void p(int i8) throws m2 {
        l();
        if (i8 == 160) {
            if (this.G != 2) {
                return;
            }
            c cVar = this.f11731c.get(this.M);
            cVar.f();
            if (this.R > 0 && "A_OPUS".equals(cVar.f11757b)) {
                this.f11742n.L(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.R).array());
            }
            int i9 = 0;
            for (int i10 = 0; i10 < this.K; i10++) {
                i9 += this.L[i10];
            }
            int i11 = 0;
            while (i11 < this.K) {
                long j8 = ((cVar.f11760e * i11) / 1000) + this.H;
                int i12 = this.O;
                if (i11 == 0 && !this.Q) {
                    i12 |= 1;
                }
                int i13 = this.L[i11];
                int i14 = i9 - i13;
                o(cVar, j8, i12, i13, i14);
                i11++;
                i9 = i14;
            }
            this.G = 0;
            return;
        }
        if (i8 == 174) {
            c cVar2 = (c) p2.a.h(this.f11749u);
            String str = cVar2.f11757b;
            if (str == null) {
                throw m2.a("CodecId is missing in TrackEntry element", null);
            }
            if (z(str)) {
                cVar2.i(this.f11730b0, cVar2.f11758c);
                this.f11731c.put(cVar2.f11758c, cVar2);
            }
            this.f11749u = null;
            return;
        }
        if (i8 == 19899) {
            int i15 = this.f11751w;
            if (i15 != -1) {
                long j9 = this.f11752x;
                if (j9 != -1) {
                    if (i15 == 475249515) {
                        this.f11754z = j9;
                        return;
                    }
                    return;
                }
            }
            throw m2.a("Mandatory element SeekID or SeekPosition not found", null);
        }
        if (i8 == 25152) {
            k(i8);
            c cVar3 = this.f11749u;
            if (cVar3.f11763h) {
                if (cVar3.f11765j == null) {
                    throw m2.a("Encrypted Track found but ContentEncKeyID was not found", null);
                }
                cVar3.f11767l = new DrmInitData(new DrmInitData.SchemeData(j.f17320a, "video/webm", this.f11749u.f11765j.f118b));
                return;
            }
            return;
        }
        if (i8 == 28032) {
            k(i8);
            c cVar4 = this.f11749u;
            if (cVar4.f11763h && cVar4.f11764i != null) {
                throw m2.a("Combining encryption and compression is not supported", null);
            }
            return;
        }
        if (i8 == 357149030) {
            if (this.f11746r == -9223372036854775807L) {
                this.f11746r = 1000000L;
            }
            long j10 = this.f11747s;
            if (j10 != -9223372036854775807L) {
                this.f11748t = F(j10);
                return;
            }
            return;
        }
        if (i8 == 374648427) {
            if (this.f11731c.size() == 0) {
                throw m2.a("No valid tracks were found", null);
            }
            this.f11730b0.o();
        } else {
            if (i8 != 475249515) {
                return;
            }
            if (!this.f11750v) {
                this.f11730b0.j(n(this.C, this.D));
                this.f11750v = true;
            }
            this.C = null;
            this.D = null;
        }
    }

    protected void s(int i8, double d8) throws m2 {
        if (i8 == 181) {
            u(i8).Q = (int) d8;
        }
        if (i8 == 17545) {
            this.f11747s = (long) d8;
            return;
        }
        switch (i8) {
            case 21969:
                u(i8).D = (float) d8;
                break;
            case 21970:
                u(i8).E = (float) d8;
                break;
            case 21971:
                u(i8).F = (float) d8;
                break;
            case 21972:
                u(i8).G = (float) d8;
                break;
            case 21973:
                u(i8).H = (float) d8;
                break;
            case 21974:
                u(i8).I = (float) d8;
                break;
            case 21975:
                u(i8).J = (float) d8;
                break;
            case 21976:
                u(i8).K = (float) d8;
                break;
            case 21977:
                u(i8).L = (float) d8;
                break;
            case 21978:
                u(i8).M = (float) d8;
                break;
            default:
                switch (i8) {
                    case 30323:
                        u(i8).f11774s = (float) d8;
                        break;
                    case 30324:
                        u(i8).f11775t = (float) d8;
                        break;
                    case 30325:
                        u(i8).f11776u = (float) d8;
                        break;
                }
        }
    }

    protected c u(int i8) throws m2 {
        k(i8);
        return this.f11749u;
    }

    protected int v(int i8) {
        switch (i8) {
            case 131:
            case 136:
            case 155:
            case 159:
            case 176:
            case 179:
            case 186:
            case 215:
            case 231:
            case 238:
            case 241:
            case 251:
            case 16871:
            case 16980:
            case 17029:
            case 17143:
            case 18401:
            case 18408:
            case 20529:
            case 20530:
            case 21420:
            case 21432:
            case 21680:
            case 21682:
            case 21690:
            case 21930:
            case 21945:
            case 21946:
            case 21947:
            case 21948:
            case 21949:
            case 21998:
            case 22186:
            case 22203:
            case 25188:
            case 30114:
            case 30321:
            case 2352003:
            case 2807729:
                return 2;
            case 134:
            case 17026:
            case 21358:
            case 2274716:
                return 3;
            case 160:
            case 166:
            case 174:
            case 183:
            case 187:
            case 224:
            case 225:
            case 16868:
            case 18407:
            case 19899:
            case 20532:
            case 20533:
            case 21936:
            case 21968:
            case 25152:
            case 28032:
            case 30113:
            case 30320:
            case 290298740:
            case 357149030:
            case 374648427:
            case 408125543:
            case 440786851:
            case 475249515:
            case 524531317:
                return 1;
            case 161:
            case 163:
            case 165:
            case 16877:
            case 16981:
            case 18402:
            case 21419:
            case 25506:
            case 30322:
                return 4;
            case 181:
            case 17545:
            case 21969:
            case 21970:
            case 21971:
            case 21972:
            case 21973:
            case 21974:
            case 21975:
            case 21976:
            case 21977:
            case 21978:
            case 30323:
            case 30324:
            case 30325:
                return 5;
            default:
                return 0;
        }
    }

    protected void w(c cVar, m mVar, int i8) throws IOException {
        if (cVar.f11762g != 1685485123 && cVar.f11762g != 1685480259) {
            mVar.l(i8);
            return;
        }
        byte[] bArr = new byte[i8];
        cVar.N = bArr;
        mVar.readFully(bArr, 0, i8);
    }

    protected void x(c cVar, int i8, m mVar, int i9) throws IOException {
        if (i8 != 4 || !"V_VP9".equals(cVar.f11757b)) {
            mVar.l(i9);
        } else {
            this.f11742n.K(i9);
            mVar.readFully(this.f11742n.d(), 0, i9);
        }
    }

    protected void y(int i8, long j8) throws m2 {
        if (i8 == 20529) {
            if (j8 == 0) {
                return;
            }
            throw m2.a("ContentEncodingOrder " + j8 + " not supported", null);
        }
        if (i8 == 20530) {
            if (j8 == 1) {
                return;
            }
            throw m2.a("ContentEncodingScope " + j8 + " not supported", null);
        }
        switch (i8) {
            case 131:
                u(i8).f11759d = (int) j8;
                return;
            case 136:
                u(i8).V = j8 == 1;
                return;
            case 155:
                this.I = F(j8);
                return;
            case 159:
                u(i8).O = (int) j8;
                return;
            case 176:
                u(i8).f11768m = (int) j8;
                return;
            case 179:
                j(i8);
                this.C.a(F(j8));
                return;
            case 186:
                u(i8).f11769n = (int) j8;
                return;
            case 215:
                u(i8).f11758c = (int) j8;
                return;
            case 231:
                this.B = F(j8);
                return;
            case 238:
                this.P = (int) j8;
                return;
            case 241:
                if (this.E) {
                    return;
                }
                j(i8);
                this.D.a(j8);
                this.E = true;
                return;
            case 251:
                this.Q = true;
                return;
            case 16871:
                u(i8).f11762g = (int) j8;
                return;
            case 16980:
                if (j8 == 3) {
                    return;
                }
                throw m2.a("ContentCompAlgo " + j8 + " not supported", null);
            case 17029:
                if (j8 < 1 || j8 > 2) {
                    throw m2.a("DocTypeReadVersion " + j8 + " not supported", null);
                }
                return;
            case 17143:
                if (j8 == 1) {
                    return;
                }
                throw m2.a("EBMLReadVersion " + j8 + " not supported", null);
            case 18401:
                if (j8 == 5) {
                    return;
                }
                throw m2.a("ContentEncAlgo " + j8 + " not supported", null);
            case 18408:
                if (j8 == 1) {
                    return;
                }
                throw m2.a("AESSettingsCipherMode " + j8 + " not supported", null);
            case 21420:
                this.f11752x = j8 + this.f11745q;
                return;
            case 21432:
                int i9 = (int) j8;
                k(i8);
                if (i9 == 0) {
                    this.f11749u.f11778w = 0;
                    return;
                }
                if (i9 == 1) {
                    this.f11749u.f11778w = 2;
                    return;
                } else if (i9 == 3) {
                    this.f11749u.f11778w = 1;
                    return;
                } else {
                    if (i9 != 15) {
                        return;
                    }
                    this.f11749u.f11778w = 3;
                    return;
                }
            case 21680:
                u(i8).f11770o = (int) j8;
                return;
            case 21682:
                u(i8).f11772q = (int) j8;
                return;
            case 21690:
                u(i8).f11771p = (int) j8;
                return;
            case 21930:
                u(i8).U = j8 == 1;
                return;
            case 21998:
                u(i8).f11761f = (int) j8;
                return;
            case 22186:
                u(i8).R = j8;
                return;
            case 22203:
                u(i8).S = j8;
                return;
            case 25188:
                u(i8).P = (int) j8;
                return;
            case 30114:
                this.R = j8;
                return;
            case 30321:
                k(i8);
                int i10 = (int) j8;
                if (i10 == 0) {
                    this.f11749u.f11773r = 0;
                    return;
                }
                if (i10 == 1) {
                    this.f11749u.f11773r = 1;
                    return;
                } else if (i10 == 2) {
                    this.f11749u.f11773r = 2;
                    return;
                } else {
                    if (i10 != 3) {
                        return;
                    }
                    this.f11749u.f11773r = 3;
                    return;
                }
            case 2352003:
                u(i8).f11760e = (int) j8;
                return;
            case 2807729:
                this.f11746r = j8;
                return;
            default:
                switch (i8) {
                    case 21945:
                        k(i8);
                        int i11 = (int) j8;
                        if (i11 == 1) {
                            this.f11749u.A = 2;
                            return;
                        } else {
                            if (i11 != 2) {
                                return;
                            }
                            this.f11749u.A = 1;
                            return;
                        }
                    case 21946:
                        k(i8);
                        int iC = q2.c.c((int) j8);
                        if (iC != -1) {
                            this.f11749u.f11781z = iC;
                            return;
                        }
                        return;
                    case 21947:
                        k(i8);
                        this.f11749u.f11779x = true;
                        int iB = q2.c.b((int) j8);
                        if (iB != -1) {
                            this.f11749u.f11780y = iB;
                            return;
                        }
                        return;
                    case 21948:
                        u(i8).B = (int) j8;
                        return;
                    case 21949:
                        u(i8).C = (int) j8;
                        return;
                    default:
                        return;
                }
        }
    }
}
