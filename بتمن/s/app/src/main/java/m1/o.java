package m1;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Bundle;
import android.os.SystemClock;
import com.google.android.exoplayer2.drm.j;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import m1.l;
import m1.v;
import p2.h0;
import p2.j0;
import p2.m0;
import v0.r1;
import v0.s1;
import w0.u1;
import y0.g;

/* loaded from: classes.dex */
public abstract class o extends v0.f {
    private static final byte[] L0 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    private final h A;
    private long A0;
    private final h0<r1> B;
    private long B0;
    private final ArrayList<Long> C;
    private boolean C0;
    private final MediaCodec.BufferInfo D;
    private boolean D0;
    private final long[] E;
    private boolean E0;
    private final long[] F;
    private boolean F0;
    private final long[] G;
    private v0.r G0;
    private r1 H;
    protected y0.e H0;
    private r1 I;
    private long I0;
    private com.google.android.exoplayer2.drm.j J;
    private long J0;
    private com.google.android.exoplayer2.drm.j K;
    private int K0;
    private MediaCrypto L;
    private boolean M;
    private long N;
    private float O;
    private float P;
    private l Q;
    private r1 R;
    private MediaFormat S;
    private boolean T;
    private float U;
    private ArrayDeque<n> V;
    private b W;
    private n X;
    private int Y;
    private boolean Z;

    /* renamed from: a0, reason: collision with root package name */
    private boolean f14561a0;

    /* renamed from: b0, reason: collision with root package name */
    private boolean f14562b0;

    /* renamed from: c0, reason: collision with root package name */
    private boolean f14563c0;

    /* renamed from: d0, reason: collision with root package name */
    private boolean f14564d0;

    /* renamed from: e0, reason: collision with root package name */
    private boolean f14565e0;

    /* renamed from: f0, reason: collision with root package name */
    private boolean f14566f0;

    /* renamed from: g0, reason: collision with root package name */
    private boolean f14567g0;

    /* renamed from: h0, reason: collision with root package name */
    private boolean f14568h0;

    /* renamed from: i0, reason: collision with root package name */
    private boolean f14569i0;

    /* renamed from: j0, reason: collision with root package name */
    private i f14570j0;

    /* renamed from: k0, reason: collision with root package name */
    private long f14571k0;

    /* renamed from: l0, reason: collision with root package name */
    private int f14572l0;

    /* renamed from: m0, reason: collision with root package name */
    private int f14573m0;

    /* renamed from: n0, reason: collision with root package name */
    private ByteBuffer f14574n0;

    /* renamed from: o0, reason: collision with root package name */
    private boolean f14575o0;

    /* renamed from: p0, reason: collision with root package name */
    private boolean f14576p0;

    /* renamed from: q0, reason: collision with root package name */
    private boolean f14577q0;

    /* renamed from: r0, reason: collision with root package name */
    private boolean f14578r0;

    /* renamed from: s0, reason: collision with root package name */
    private boolean f14579s0;

    /* renamed from: t, reason: collision with root package name */
    private final l.b f14580t;

    /* renamed from: t0, reason: collision with root package name */
    private boolean f14581t0;

    /* renamed from: u, reason: collision with root package name */
    private final q f14582u;

    /* renamed from: u0, reason: collision with root package name */
    private int f14583u0;

    /* renamed from: v, reason: collision with root package name */
    private final boolean f14584v;

    /* renamed from: v0, reason: collision with root package name */
    private int f14585v0;

    /* renamed from: w, reason: collision with root package name */
    private final float f14586w;

    /* renamed from: w0, reason: collision with root package name */
    private int f14587w0;

    /* renamed from: x, reason: collision with root package name */
    private final y0.g f14588x;

    /* renamed from: x0, reason: collision with root package name */
    private boolean f14589x0;

    /* renamed from: y, reason: collision with root package name */
    private final y0.g f14590y;

    /* renamed from: y0, reason: collision with root package name */
    private boolean f14591y0;

    /* renamed from: z, reason: collision with root package name */
    private final y0.g f14592z;

    /* renamed from: z0, reason: collision with root package name */
    private boolean f14593z0;

    private static final class a {
        public static void a(l.a aVar, u1 u1Var) {
            LogSessionId logSessionIdA = u1Var.a();
            if (logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            aVar.f14543b.setString("log-session-id", logSessionIdA.getStringId());
        }
    }

    public static class b extends Exception {

        /* renamed from: g, reason: collision with root package name */
        public final String f14594g;

        /* renamed from: h, reason: collision with root package name */
        public final boolean f14595h;

        /* renamed from: i, reason: collision with root package name */
        public final n f14596i;

        /* renamed from: j, reason: collision with root package name */
        public final String f14597j;

        /* renamed from: k, reason: collision with root package name */
        public final b f14598k;

        private b(String str, Throwable th, String str2, boolean z8, n nVar, String str3, b bVar) {
            super(str, th);
            this.f14594g = str2;
            this.f14595h = z8;
            this.f14596i = nVar;
            this.f14597j = str3;
            this.f14598k = bVar;
        }

        public b(r1 r1Var, Throwable th, boolean z8, int i8) {
            this("Decoder init failed: [" + i8 + "], " + r1Var, th, r1Var.f17538r, z8, null, b(i8), null);
        }

        public b(r1 r1Var, Throwable th, boolean z8, n nVar) {
            this("Decoder init failed: " + nVar.f14550a + ", " + r1Var, th, r1Var.f17538r, z8, nVar, m0.f15859a >= 21 ? d(th) : null, null);
        }

        private static String b(int i8) {
            return "com.google.android.exoplayer2.mediacodec.MediaCodecRenderer_" + (i8 < 0 ? "neg_" : "") + Math.abs(i8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public b c(b bVar) {
            return new b(getMessage(), getCause(), this.f14594g, this.f14595h, this.f14596i, this.f14597j, bVar);
        }

        private static String d(Throwable th) {
            if (th instanceof MediaCodec.CodecException) {
                return ((MediaCodec.CodecException) th).getDiagnosticInfo();
            }
            return null;
        }
    }

    public o(int i8, l.b bVar, q qVar, boolean z8, float f8) {
        super(i8);
        this.f14580t = bVar;
        this.f14582u = (q) p2.a.e(qVar);
        this.f14584v = z8;
        this.f14586w = f8;
        this.f14588x = y0.g.y();
        this.f14590y = new y0.g(0);
        this.f14592z = new y0.g(2);
        h hVar = new h();
        this.A = hVar;
        this.B = new h0<>();
        this.C = new ArrayList<>();
        this.D = new MediaCodec.BufferInfo();
        this.O = 1.0f;
        this.P = 1.0f;
        this.N = -9223372036854775807L;
        this.E = new long[10];
        this.F = new long[10];
        this.G = new long[10];
        this.I0 = -9223372036854775807L;
        this.J0 = -9223372036854775807L;
        hVar.v(0);
        hVar.f18988i.order(ByteOrder.nativeOrder());
        this.U = -1.0f;
        this.Y = 0;
        this.f14583u0 = 0;
        this.f14572l0 = -1;
        this.f14573m0 = -1;
        this.f14571k0 = -9223372036854775807L;
        this.A0 = -9223372036854775807L;
        this.B0 = -9223372036854775807L;
        this.f14585v0 = 0;
        this.f14587w0 = 0;
    }

    private boolean B0() {
        return this.f14573m0 >= 0;
    }

    private void C0(r1 r1Var) {
        f0();
        String str = r1Var.f17538r;
        if ("audio/mp4a-latm".equals(str) || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
            this.A.G(32);
        } else {
            this.A.G(1);
        }
        this.f14577q0 = true;
    }

    private void D0(n nVar, MediaCrypto mediaCrypto) throws Exception {
        String str = nVar.f14550a;
        int i8 = m0.f15859a;
        float fT0 = i8 < 23 ? -1.0f : t0(this.P, this.H, G());
        float f8 = fT0 > this.f14586w ? fT0 : -1.0f;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        l.a aVarX0 = x0(nVar, this.H, mediaCrypto, f8);
        if (i8 >= 31) {
            a.a(aVarX0, E());
        }
        try {
            j0.a("createCodec:" + str);
            this.Q = this.f14580t.a(aVarX0);
            j0.c();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            this.X = nVar;
            this.U = f8;
            this.R = this.H;
            this.Y = V(str);
            this.Z = W(str, this.R);
            this.f14561a0 = b0(str);
            this.f14562b0 = d0(str);
            this.f14563c0 = Y(str);
            this.f14564d0 = Z(str);
            this.f14565e0 = X(str);
            this.f14566f0 = c0(str, this.R);
            this.f14569i0 = a0(nVar) || s0();
            if (this.Q.b()) {
                this.f14581t0 = true;
                this.f14583u0 = 1;
                this.f14567g0 = this.Y != 0;
            }
            if ("c2.android.mp3.decoder".equals(nVar.f14550a)) {
                this.f14570j0 = new i();
            }
            if (getState() == 2) {
                this.f14571k0 = SystemClock.elapsedRealtime() + 1000;
            }
            this.H0.f18975a++;
            L0(str, aVarX0, jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
        } catch (Throwable th) {
            j0.c();
            throw th;
        }
    }

    private boolean E0(long j8) {
        int size = this.C.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (this.C.get(i8).longValue() == j8) {
                this.C.remove(i8);
                return true;
            }
        }
        return false;
    }

    private static boolean F0(IllegalStateException illegalStateException) {
        if (m0.f15859a >= 21 && G0(illegalStateException)) {
            return true;
        }
        StackTraceElement[] stackTrace = illegalStateException.getStackTrace();
        return stackTrace.length > 0 && stackTrace[0].getClassName().equals("android.media.MediaCodec");
    }

    private static boolean G0(IllegalStateException illegalStateException) {
        return illegalStateException instanceof MediaCodec.CodecException;
    }

    private static boolean H0(IllegalStateException illegalStateException) {
        if (illegalStateException instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) illegalStateException).isRecoverable();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0049 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void J0(android.media.MediaCrypto r8, boolean r9) throws m1.o.b {
        /*
            r7 = this;
            java.util.ArrayDeque<m1.n> r0 = r7.V
            r1 = 0
            if (r0 != 0) goto L39
            java.util.List r0 = r7.p0(r9)     // Catch: m1.v.c -> L2d
            java.util.ArrayDeque r2 = new java.util.ArrayDeque     // Catch: m1.v.c -> L2d
            r2.<init>()     // Catch: m1.v.c -> L2d
            r7.V = r2     // Catch: m1.v.c -> L2d
            boolean r3 = r7.f14584v     // Catch: m1.v.c -> L2d
            if (r3 == 0) goto L18
            r2.addAll(r0)     // Catch: m1.v.c -> L2d
            goto L2a
        L18:
            boolean r2 = r0.isEmpty()     // Catch: m1.v.c -> L2d
            if (r2 != 0) goto L2a
            java.util.ArrayDeque<m1.n> r2 = r7.V     // Catch: m1.v.c -> L2d
            r3 = 0
            java.lang.Object r0 = r0.get(r3)     // Catch: m1.v.c -> L2d
            m1.n r0 = (m1.n) r0     // Catch: m1.v.c -> L2d
            r2.add(r0)     // Catch: m1.v.c -> L2d
        L2a:
            r7.W = r1     // Catch: m1.v.c -> L2d
            goto L39
        L2d:
            r8 = move-exception
            m1.o$b r0 = new m1.o$b
            v0.r1 r1 = r7.H
            r2 = -49998(0xffffffffffff3cb2, float:NaN)
            r0.<init>(r1, r8, r9, r2)
            throw r0
        L39:
            java.util.ArrayDeque<m1.n> r0 = r7.V
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lb4
            java.util.ArrayDeque<m1.n> r0 = r7.V
            java.lang.Object r0 = r0.peekFirst()
            m1.n r0 = (m1.n) r0
        L49:
            m1.l r2 = r7.Q
            if (r2 != 0) goto Lb1
            java.util.ArrayDeque<m1.n> r2 = r7.V
            java.lang.Object r2 = r2.peekFirst()
            m1.n r2 = (m1.n) r2
            boolean r3 = r7.i1(r2)
            if (r3 != 0) goto L5c
            return
        L5c:
            r7.D0(r2, r8)     // Catch: java.lang.Exception -> L60
            goto L49
        L60:
            r3 = move-exception
            java.lang.String r4 = "MediaCodecRenderer"
            if (r2 != r0) goto L73
            java.lang.String r3 = "Preferred decoder instantiation failed. Sleeping for 50ms then retrying."
            p2.r.i(r4, r3)     // Catch: java.lang.Exception -> L74
            r5 = 50
            java.lang.Thread.sleep(r5)     // Catch: java.lang.Exception -> L74
            r7.D0(r2, r8)     // Catch: java.lang.Exception -> L74
            goto L49
        L73:
            throw r3     // Catch: java.lang.Exception -> L74
        L74:
            r3 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "Failed to initialize decoder: "
            r5.append(r6)
            r5.append(r2)
            java.lang.String r5 = r5.toString()
            p2.r.j(r4, r5, r3)
            java.util.ArrayDeque<m1.n> r4 = r7.V
            r4.removeFirst()
            m1.o$b r4 = new m1.o$b
            v0.r1 r5 = r7.H
            r4.<init>(r5, r3, r9, r2)
            r7.K0(r4)
            m1.o$b r2 = r7.W
            if (r2 != 0) goto L9f
            r7.W = r4
            goto La5
        L9f:
            m1.o$b r2 = m1.o.b.a(r2, r4)
            r7.W = r2
        La5:
            java.util.ArrayDeque<m1.n> r2 = r7.V
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto Lae
            goto L49
        Lae:
            m1.o$b r8 = r7.W
            throw r8
        Lb1:
            r7.V = r1
            return
        Lb4:
            m1.o$b r8 = new m1.o$b
            v0.r1 r0 = r7.H
            r2 = -49999(0xffffffffffff3cb1, float:NaN)
            r8.<init>(r0, r1, r9, r2)
            goto Lc0
        Lbf:
            throw r8
        Lc0:
            goto Lbf
        */
        throw new UnsupportedOperationException("Method not decompiled: m1.o.J0(android.media.MediaCrypto, boolean):void");
    }

    private void S() throws v0.r {
        p2.a.f(!this.C0);
        s1 s1VarC = C();
        this.f14592z.k();
        do {
            this.f14592z.k();
            int iP = P(s1VarC, this.f14592z, 0);
            if (iP == -5) {
                N0(s1VarC);
                return;
            }
            if (iP != -4) {
                if (iP != -3) {
                    throw new IllegalStateException();
                }
                return;
            } else {
                if (this.f14592z.q()) {
                    this.C0 = true;
                    return;
                }
                if (this.E0) {
                    r1 r1Var = (r1) p2.a.e(this.H);
                    this.I = r1Var;
                    O0(r1Var, null);
                    this.E0 = false;
                }
                this.f14592z.w();
            }
        } while (this.A.A(this.f14592z));
        this.f14578r0 = true;
    }

    @TargetApi(23)
    private void S0() throws v0.r {
        int i8 = this.f14587w0;
        if (i8 == 1) {
            m0();
            return;
        }
        if (i8 == 2) {
            m0();
            o1();
        } else if (i8 == 3) {
            W0();
        } else {
            this.D0 = true;
            Y0();
        }
    }

    private boolean T(long j8, long j9) throws v0.r {
        p2.a.f(!this.D0);
        if (this.A.F()) {
            h hVar = this.A;
            if (!T0(j8, j9, null, hVar.f18988i, this.f14573m0, 0, hVar.E(), this.A.C(), this.A.p(), this.A.q(), this.I)) {
                return false;
            }
            P0(this.A.D());
            this.A.k();
        }
        if (this.C0) {
            this.D0 = true;
            return false;
        }
        if (this.f14578r0) {
            p2.a.f(this.A.A(this.f14592z));
            this.f14578r0 = false;
        }
        if (this.f14579s0) {
            if (this.A.F()) {
                return true;
            }
            f0();
            this.f14579s0 = false;
            I0();
            if (!this.f14577q0) {
                return false;
            }
        }
        S();
        if (this.A.F()) {
            this.A.w();
        }
        return this.A.F() || this.C0 || this.f14579s0;
    }

    private void U0() {
        this.f14593z0 = true;
        MediaFormat mediaFormatD = this.Q.d();
        if (this.Y != 0 && mediaFormatD.getInteger("width") == 32 && mediaFormatD.getInteger("height") == 32) {
            this.f14568h0 = true;
            return;
        }
        if (this.f14566f0) {
            mediaFormatD.setInteger("channel-count", 1);
        }
        this.S = mediaFormatD;
        this.T = true;
    }

    private int V(String str) {
        int i8 = m0.f15859a;
        if (i8 <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
            String str2 = m0.f15862d;
            if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                return 2;
            }
        }
        if (i8 >= 24) {
            return 0;
        }
        if (!"OMX.Nvidia.h264.decode".equals(str) && !"OMX.Nvidia.h264.decode.secure".equals(str)) {
            return 0;
        }
        String str3 = m0.f15860b;
        return ("flounder".equals(str3) || "flounder_lte".equals(str3) || "grouper".equals(str3) || "tilapia".equals(str3)) ? 1 : 0;
    }

    private boolean V0(int i8) throws v0.r {
        s1 s1VarC = C();
        this.f14588x.k();
        int iP = P(s1VarC, this.f14588x, i8 | 4);
        if (iP == -5) {
            N0(s1VarC);
            return true;
        }
        if (iP != -4 || !this.f14588x.q()) {
            return false;
        }
        this.C0 = true;
        S0();
        return false;
    }

    private static boolean W(String str, r1 r1Var) {
        return m0.f15859a < 21 && r1Var.f17540t.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
    }

    private void W0() throws v0.r {
        X0();
        I0();
    }

    private static boolean X(String str) {
        if (m0.f15859a < 21 && "OMX.SEC.mp3.dec".equals(str) && "samsung".equals(m0.f15861c)) {
            String str2 = m0.f15860b;
            if (str2.startsWith("baffin") || str2.startsWith("grand") || str2.startsWith("fortuna") || str2.startsWith("gprimelte") || str2.startsWith("j2y18lte") || str2.startsWith("ms01")) {
                return true;
            }
        }
        return false;
    }

    private static boolean Y(String str) {
        int i8 = m0.f15859a;
        if (i8 > 23 || !"OMX.google.vorbis.decoder".equals(str)) {
            if (i8 <= 19) {
                String str2 = m0.f15860b;
                if (("hb2000".equals(str2) || "stvm8".equals(str2)) && ("OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str))) {
                }
            }
            return false;
        }
        return true;
    }

    private static boolean Z(String str) {
        return m0.f15859a == 21 && "OMX.google.aac.decoder".equals(str);
    }

    private static boolean a0(n nVar) {
        String str = nVar.f14550a;
        int i8 = m0.f15859a;
        return (i8 <= 25 && "OMX.rk.video_decoder.avc".equals(str)) || (i8 <= 17 && "OMX.allwinner.video.decoder.avc".equals(str)) || ((i8 <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str))) || ("Amazon".equals(m0.f15861c) && "AFTS".equals(m0.f15862d) && nVar.f14556g));
    }

    private static boolean b0(String str) {
        int i8 = m0.f15859a;
        return i8 < 18 || (i8 == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) || (i8 == 19 && m0.f15862d.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str)));
    }

    private void b1() {
        this.f14572l0 = -1;
        this.f14590y.f18988i = null;
    }

    private static boolean c0(String str, r1 r1Var) {
        return m0.f15859a <= 18 && r1Var.E == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str);
    }

    private void c1() {
        this.f14573m0 = -1;
        this.f14574n0 = null;
    }

    private static boolean d0(String str) {
        return m0.f15859a == 29 && "c2.android.aac.decoder".equals(str);
    }

    private void d1(com.google.android.exoplayer2.drm.j jVar) {
        z0.d.a(this.J, jVar);
        this.J = jVar;
    }

    private void f0() {
        this.f14579s0 = false;
        this.A.k();
        this.f14592z.k();
        this.f14578r0 = false;
        this.f14577q0 = false;
    }

    private boolean g0() {
        if (this.f14589x0) {
            this.f14585v0 = 1;
            if (this.f14561a0 || this.f14563c0) {
                this.f14587w0 = 3;
                return false;
            }
            this.f14587w0 = 1;
        }
        return true;
    }

    private void g1(com.google.android.exoplayer2.drm.j jVar) {
        z0.d.a(this.K, jVar);
        this.K = jVar;
    }

    private void h0() throws v0.r {
        if (!this.f14589x0) {
            W0();
        } else {
            this.f14585v0 = 1;
            this.f14587w0 = 3;
        }
    }

    private boolean h1(long j8) {
        return this.N == -9223372036854775807L || SystemClock.elapsedRealtime() - j8 < this.N;
    }

    @TargetApi(23)
    private boolean i0() throws v0.r {
        if (this.f14589x0) {
            this.f14585v0 = 1;
            if (this.f14561a0 || this.f14563c0) {
                this.f14587w0 = 3;
                return false;
            }
            this.f14587w0 = 2;
        } else {
            o1();
        }
        return true;
    }

    private boolean j0(long j8, long j9) throws v0.r {
        boolean z8;
        boolean zT0;
        l lVar;
        ByteBuffer byteBuffer;
        int i8;
        MediaCodec.BufferInfo bufferInfo;
        int iH;
        if (!B0()) {
            if (this.f14564d0 && this.f14591y0) {
                try {
                    iH = this.Q.h(this.D);
                } catch (IllegalStateException unused) {
                    S0();
                    if (this.D0) {
                        X0();
                    }
                    return false;
                }
            } else {
                iH = this.Q.h(this.D);
            }
            if (iH < 0) {
                if (iH == -2) {
                    U0();
                    return true;
                }
                if (this.f14569i0 && (this.C0 || this.f14585v0 == 2)) {
                    S0();
                }
                return false;
            }
            if (this.f14568h0) {
                this.f14568h0 = false;
                this.Q.i(iH, false);
                return true;
            }
            MediaCodec.BufferInfo bufferInfo2 = this.D;
            if (bufferInfo2.size == 0 && (bufferInfo2.flags & 4) != 0) {
                S0();
                return false;
            }
            this.f14573m0 = iH;
            ByteBuffer byteBufferN = this.Q.n(iH);
            this.f14574n0 = byteBufferN;
            if (byteBufferN != null) {
                byteBufferN.position(this.D.offset);
                ByteBuffer byteBuffer2 = this.f14574n0;
                MediaCodec.BufferInfo bufferInfo3 = this.D;
                byteBuffer2.limit(bufferInfo3.offset + bufferInfo3.size);
            }
            if (this.f14565e0) {
                MediaCodec.BufferInfo bufferInfo4 = this.D;
                if (bufferInfo4.presentationTimeUs == 0 && (bufferInfo4.flags & 4) != 0) {
                    long j10 = this.A0;
                    if (j10 != -9223372036854775807L) {
                        bufferInfo4.presentationTimeUs = j10;
                    }
                }
            }
            this.f14575o0 = E0(this.D.presentationTimeUs);
            long j11 = this.B0;
            long j12 = this.D.presentationTimeUs;
            this.f14576p0 = j11 == j12;
            p1(j12);
        }
        if (this.f14564d0 && this.f14591y0) {
            try {
                lVar = this.Q;
                byteBuffer = this.f14574n0;
                i8 = this.f14573m0;
                bufferInfo = this.D;
                z8 = false;
            } catch (IllegalStateException unused2) {
                z8 = false;
            }
            try {
                zT0 = T0(j8, j9, lVar, byteBuffer, i8, bufferInfo.flags, 1, bufferInfo.presentationTimeUs, this.f14575o0, this.f14576p0, this.I);
            } catch (IllegalStateException unused3) {
                S0();
                if (this.D0) {
                    X0();
                }
                return z8;
            }
        } else {
            z8 = false;
            l lVar2 = this.Q;
            ByteBuffer byteBuffer3 = this.f14574n0;
            int i9 = this.f14573m0;
            MediaCodec.BufferInfo bufferInfo5 = this.D;
            zT0 = T0(j8, j9, lVar2, byteBuffer3, i9, bufferInfo5.flags, 1, bufferInfo5.presentationTimeUs, this.f14575o0, this.f14576p0, this.I);
        }
        if (zT0) {
            P0(this.D.presentationTimeUs);
            boolean z9 = (this.D.flags & 4) != 0;
            c1();
            if (!z9) {
                return true;
            }
            S0();
        }
        return z8;
    }

    private boolean k0(n nVar, r1 r1Var, com.google.android.exoplayer2.drm.j jVar, com.google.android.exoplayer2.drm.j jVar2) throws v0.r {
        z0.q qVarW0;
        if (jVar == jVar2) {
            return false;
        }
        if (jVar2 == null || jVar == null || m0.f15859a < 23) {
            return true;
        }
        UUID uuid = v0.j.f17324e;
        if (uuid.equals(jVar.c()) || uuid.equals(jVar2.c()) || (qVarW0 = w0(jVar2)) == null) {
            return true;
        }
        return !nVar.f14556g && (qVarW0.f19209c ? false : jVar2.f(r1Var.f17538r));
    }

    private boolean l0() throws v0.r {
        int i8;
        if (this.Q == null || (i8 = this.f14585v0) == 2 || this.C0) {
            return false;
        }
        if (i8 == 0 && j1()) {
            h0();
        }
        if (this.f14572l0 < 0) {
            int iG = this.Q.g();
            this.f14572l0 = iG;
            if (iG < 0) {
                return false;
            }
            this.f14590y.f18988i = this.Q.k(iG);
            this.f14590y.k();
        }
        if (this.f14585v0 == 1) {
            if (!this.f14569i0) {
                this.f14591y0 = true;
                this.Q.m(this.f14572l0, 0, 0, 0L, 4);
                b1();
            }
            this.f14585v0 = 2;
            return false;
        }
        if (this.f14567g0) {
            this.f14567g0 = false;
            ByteBuffer byteBuffer = this.f14590y.f18988i;
            byte[] bArr = L0;
            byteBuffer.put(bArr);
            this.Q.m(this.f14572l0, 0, bArr.length, 0L, 0);
            b1();
            this.f14589x0 = true;
            return true;
        }
        if (this.f14583u0 == 1) {
            for (int i9 = 0; i9 < this.R.f17540t.size(); i9++) {
                this.f14590y.f18988i.put(this.R.f17540t.get(i9));
            }
            this.f14583u0 = 2;
        }
        int iPosition = this.f14590y.f18988i.position();
        s1 s1VarC = C();
        try {
            int iP = P(s1VarC, this.f14590y, 0);
            if (j()) {
                this.B0 = this.A0;
            }
            if (iP == -3) {
                return false;
            }
            if (iP == -5) {
                if (this.f14583u0 == 2) {
                    this.f14590y.k();
                    this.f14583u0 = 1;
                }
                N0(s1VarC);
                return true;
            }
            if (this.f14590y.q()) {
                if (this.f14583u0 == 2) {
                    this.f14590y.k();
                    this.f14583u0 = 1;
                }
                this.C0 = true;
                if (!this.f14589x0) {
                    S0();
                    return false;
                }
                try {
                    if (!this.f14569i0) {
                        this.f14591y0 = true;
                        this.Q.m(this.f14572l0, 0, 0, 0L, 4);
                        b1();
                    }
                    return false;
                } catch (MediaCodec.CryptoException e8) {
                    throw z(e8, this.H, m0.U(e8.getErrorCode()));
                }
            }
            if (!this.f14589x0 && !this.f14590y.s()) {
                this.f14590y.k();
                if (this.f14583u0 == 2) {
                    this.f14583u0 = 1;
                }
                return true;
            }
            boolean zX = this.f14590y.x();
            if (zX) {
                this.f14590y.f18987h.b(iPosition);
            }
            if (this.Z && !zX) {
                p2.w.b(this.f14590y.f18988i);
                if (this.f14590y.f18988i.position() == 0) {
                    return true;
                }
                this.Z = false;
            }
            y0.g gVar = this.f14590y;
            long jD = gVar.f18990k;
            i iVar = this.f14570j0;
            if (iVar != null) {
                jD = iVar.d(this.H, gVar);
                this.A0 = Math.max(this.A0, this.f14570j0.b(this.H));
            }
            long j8 = jD;
            if (this.f14590y.p()) {
                this.C.add(Long.valueOf(j8));
            }
            if (this.E0) {
                this.B.a(j8, this.H);
                this.E0 = false;
            }
            this.A0 = Math.max(this.A0, j8);
            this.f14590y.w();
            if (this.f14590y.o()) {
                A0(this.f14590y);
            }
            R0(this.f14590y);
            try {
                if (zX) {
                    this.Q.o(this.f14572l0, 0, this.f14590y.f18987h, j8, 0);
                } else {
                    this.Q.m(this.f14572l0, 0, this.f14590y.f18988i.limit(), j8, 0);
                }
                b1();
                this.f14589x0 = true;
                this.f14583u0 = 0;
                this.H0.f18977c++;
                return true;
            } catch (MediaCodec.CryptoException e9) {
                throw z(e9, this.H, m0.U(e9.getErrorCode()));
            }
        } catch (g.a e10) {
            K0(e10);
            V0(0);
            m0();
            return true;
        }
    }

    private void m0() {
        try {
            this.Q.flush();
        } finally {
            Z0();
        }
    }

    protected static boolean m1(r1 r1Var) {
        int i8 = r1Var.K;
        return i8 == 0 || i8 == 2;
    }

    private boolean n1(r1 r1Var) throws v0.r {
        if (m0.f15859a >= 23 && this.Q != null && this.f14587w0 != 3 && getState() != 0) {
            float fT0 = t0(this.P, r1Var, G());
            float f8 = this.U;
            if (f8 == fT0) {
                return true;
            }
            if (fT0 == -1.0f) {
                h0();
                return false;
            }
            if (f8 == -1.0f && fT0 <= this.f14586w) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fT0);
            this.Q.e(bundle);
            this.U = fT0;
        }
        return true;
    }

    private void o1() throws v0.r {
        try {
            this.L.setMediaDrmSession(w0(this.K).f19208b);
            d1(this.K);
            this.f14585v0 = 0;
            this.f14587w0 = 0;
        } catch (MediaCryptoException e8) {
            throw z(e8, this.H, 6006);
        }
    }

    private List<n> p0(boolean z8) throws v.c {
        List<n> listV0 = v0(this.f14582u, this.H, z8);
        if (listV0.isEmpty() && z8) {
            listV0 = v0(this.f14582u, this.H, false);
            if (!listV0.isEmpty()) {
                p2.r.i("MediaCodecRenderer", "Drm session requires secure decoder for " + this.H.f17538r + ", but no secure decoder available. Trying to proceed with " + listV0 + ".");
            }
        }
        return listV0;
    }

    private z0.q w0(com.google.android.exoplayer2.drm.j jVar) throws v0.r {
        y0.b bVarH = jVar.h();
        if (bVarH == null || (bVarH instanceof z0.q)) {
            return (z0.q) bVarH;
        }
        throw z(new IllegalArgumentException("Expecting FrameworkCryptoConfig but found: " + bVarH), this.H, 6001);
    }

    protected void A0(y0.g gVar) throws v0.r {
    }

    @Override // v0.d3
    public boolean F() {
        return this.H != null && (H() || B0() || (this.f14571k0 != -9223372036854775807L && SystemClock.elapsedRealtime() < this.f14571k0));
    }

    @Override // v0.f
    protected void I() {
        this.H = null;
        this.I0 = -9223372036854775807L;
        this.J0 = -9223372036854775807L;
        this.K0 = 0;
        o0();
    }

    protected final void I0() throws v0.r {
        r1 r1Var;
        if (this.Q != null || this.f14577q0 || (r1Var = this.H) == null) {
            return;
        }
        if (this.K == null && k1(r1Var)) {
            C0(this.H);
            return;
        }
        d1(this.K);
        String str = this.H.f17538r;
        com.google.android.exoplayer2.drm.j jVar = this.J;
        if (jVar != null) {
            if (this.L == null) {
                z0.q qVarW0 = w0(jVar);
                if (qVarW0 != null) {
                    try {
                        MediaCrypto mediaCrypto = new MediaCrypto(qVarW0.f19207a, qVarW0.f19208b);
                        this.L = mediaCrypto;
                        this.M = !qVarW0.f19209c && mediaCrypto.requiresSecureDecoderComponent(str);
                    } catch (MediaCryptoException e8) {
                        throw z(e8, this.H, 6006);
                    }
                } else if (this.J.g() == null) {
                    return;
                }
            }
            if (z0.q.f19206d) {
                int state = this.J.getState();
                if (state == 1) {
                    j.a aVar = (j.a) p2.a.e(this.J.g());
                    throw z(aVar, this.H, aVar.f4520g);
                }
                if (state != 4) {
                    return;
                }
            }
        }
        try {
            J0(this.L, this.M);
        } catch (b e9) {
            throw z(e9, this.H, 4001);
        }
    }

    @Override // v0.f
    protected void J(boolean z8, boolean z9) throws v0.r {
        this.H0 = new y0.e();
    }

    @Override // v0.f
    protected void K(long j8, boolean z8) throws v0.r {
        this.C0 = false;
        this.D0 = false;
        this.F0 = false;
        if (this.f14577q0) {
            this.A.k();
            this.f14592z.k();
            this.f14578r0 = false;
        } else {
            n0();
        }
        if (this.B.k() > 0) {
            this.E0 = true;
        }
        this.B.c();
        int i8 = this.K0;
        if (i8 != 0) {
            this.J0 = this.F[i8 - 1];
            this.I0 = this.E[i8 - 1];
            this.K0 = 0;
        }
    }

    protected abstract void K0(Exception exc);

    @Override // v0.f
    protected void L() {
        try {
            f0();
            X0();
        } finally {
            g1(null);
        }
    }

    protected abstract void L0(String str, l.a aVar, long j8, long j9);

    @Override // v0.f
    protected void M() {
    }

    protected abstract void M0(String str);

    @Override // v0.f
    protected void N() {
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected y0.i N0(v0.s1 r12) throws v0.r {
        /*
            Method dump skipped, instructions count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: m1.o.N0(v0.s1):y0.i");
    }

    @Override // v0.f
    protected void O(r1[] r1VarArr, long j8, long j9) throws v0.r {
        if (this.J0 == -9223372036854775807L) {
            p2.a.f(this.I0 == -9223372036854775807L);
            this.I0 = j8;
            this.J0 = j9;
            return;
        }
        int i8 = this.K0;
        if (i8 == this.F.length) {
            p2.r.i("MediaCodecRenderer", "Too many stream changes, so dropping offset: " + this.F[this.K0 - 1]);
        } else {
            this.K0 = i8 + 1;
        }
        long[] jArr = this.E;
        int i9 = this.K0;
        jArr[i9 - 1] = j8;
        this.F[i9 - 1] = j9;
        this.G[i9 - 1] = this.A0;
    }

    protected abstract void O0(r1 r1Var, MediaFormat mediaFormat) throws v0.r;

    protected void P0(long j8) {
        while (true) {
            int i8 = this.K0;
            if (i8 == 0 || j8 < this.G[0]) {
                return;
            }
            long[] jArr = this.E;
            this.I0 = jArr[0];
            this.J0 = this.F[0];
            int i9 = i8 - 1;
            this.K0 = i9;
            System.arraycopy(jArr, 1, jArr, 0, i9);
            long[] jArr2 = this.F;
            System.arraycopy(jArr2, 1, jArr2, 0, this.K0);
            long[] jArr3 = this.G;
            System.arraycopy(jArr3, 1, jArr3, 0, this.K0);
            Q0();
        }
    }

    protected void Q0() {
    }

    protected abstract void R0(y0.g gVar) throws v0.r;

    protected abstract boolean T0(long j8, long j9, l lVar, ByteBuffer byteBuffer, int i8, int i9, int i10, long j10, boolean z8, boolean z9, r1 r1Var) throws v0.r;

    protected abstract y0.i U(n nVar, r1 r1Var, r1 r1Var2);

    protected void X0() {
        try {
            l lVar = this.Q;
            if (lVar != null) {
                lVar.a();
                this.H0.f18976b++;
                M0(this.X.f14550a);
            }
            this.Q = null;
            try {
                MediaCrypto mediaCrypto = this.L;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
            }
        } catch (Throwable th) {
            this.Q = null;
            try {
                MediaCrypto mediaCrypto2 = this.L;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
            }
        }
    }

    protected void Y0() throws v0.r {
    }

    protected void Z0() {
        b1();
        c1();
        this.f14571k0 = -9223372036854775807L;
        this.f14591y0 = false;
        this.f14589x0 = false;
        this.f14567g0 = false;
        this.f14568h0 = false;
        this.f14575o0 = false;
        this.f14576p0 = false;
        this.C.clear();
        this.A0 = -9223372036854775807L;
        this.B0 = -9223372036854775807L;
        i iVar = this.f14570j0;
        if (iVar != null) {
            iVar.c();
        }
        this.f14585v0 = 0;
        this.f14587w0 = 0;
        this.f14583u0 = this.f14581t0 ? 1 : 0;
    }

    @Override // v0.f3
    public final int a(r1 r1Var) throws v0.r {
        try {
            return l1(this.f14582u, r1Var);
        } catch (v.c e8) {
            throw z(e8, r1Var, 4002);
        }
    }

    protected void a1() {
        Z0();
        this.G0 = null;
        this.f14570j0 = null;
        this.V = null;
        this.X = null;
        this.R = null;
        this.S = null;
        this.T = false;
        this.f14593z0 = false;
        this.U = -1.0f;
        this.Y = 0;
        this.Z = false;
        this.f14561a0 = false;
        this.f14562b0 = false;
        this.f14563c0 = false;
        this.f14564d0 = false;
        this.f14565e0 = false;
        this.f14566f0 = false;
        this.f14569i0 = false;
        this.f14581t0 = false;
        this.f14583u0 = 0;
        this.M = false;
    }

    @Override // v0.d3
    public boolean d() {
        return this.D0;
    }

    protected m e0(Throwable th, n nVar) {
        return new m(th, nVar);
    }

    protected final void e1() {
        this.F0 = true;
    }

    protected final void f1(v0.r rVar) {
        this.G0 = rVar;
    }

    protected boolean i1(n nVar) {
        return true;
    }

    protected boolean j1() {
        return false;
    }

    protected boolean k1(r1 r1Var) {
        return false;
    }

    protected abstract int l1(q qVar, r1 r1Var) throws v.c;

    @Override // v0.f, v0.d3
    public void n(float f8, float f9) throws v0.r {
        this.O = f8;
        this.P = f9;
        n1(this.R);
    }

    protected final boolean n0() throws v0.r {
        boolean zO0 = o0();
        if (zO0) {
            I0();
        }
        return zO0;
    }

    protected boolean o0() {
        if (this.Q == null) {
            return false;
        }
        int i8 = this.f14587w0;
        if (i8 == 3 || this.f14561a0 || ((this.f14562b0 && !this.f14593z0) || (this.f14563c0 && this.f14591y0))) {
            X0();
            return true;
        }
        if (i8 == 2) {
            int i9 = m0.f15859a;
            p2.a.f(i9 >= 23);
            if (i9 >= 23) {
                try {
                    o1();
                } catch (v0.r e8) {
                    p2.r.j("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e8);
                    X0();
                    return true;
                }
            }
        }
        m0();
        return false;
    }

    @Override // v0.f, v0.f3
    public final int p() {
        return 8;
    }

    protected final void p1(long j8) throws v0.r {
        boolean z8;
        r1 r1VarI = this.B.i(j8);
        if (r1VarI == null && this.T) {
            r1VarI = this.B.h();
        }
        if (r1VarI != null) {
            this.I = r1VarI;
            z8 = true;
        } else {
            z8 = false;
        }
        if (z8 || (this.T && this.I != null)) {
            O0(this.I, this.S);
            this.T = false;
        }
    }

    @Override // v0.d3
    public void q(long j8, long j9) throws v0.r {
        boolean z8 = false;
        if (this.F0) {
            this.F0 = false;
            S0();
        }
        v0.r rVar = this.G0;
        if (rVar != null) {
            this.G0 = null;
            throw rVar;
        }
        try {
            if (this.D0) {
                Y0();
                return;
            }
            if (this.H != null || V0(2)) {
                I0();
                if (this.f14577q0) {
                    j0.a("bypassRender");
                    while (T(j8, j9)) {
                    }
                } else {
                    if (this.Q == null) {
                        this.H0.f18978d += R(j8);
                        V0(1);
                        this.H0.c();
                    }
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    j0.a("drainAndFeed");
                    while (j0(j8, j9) && h1(jElapsedRealtime)) {
                    }
                    while (l0() && h1(jElapsedRealtime)) {
                    }
                }
                j0.c();
                this.H0.c();
            }
        } catch (IllegalStateException e8) {
            if (!F0(e8)) {
                throw e8;
            }
            K0(e8);
            if (m0.f15859a >= 21 && H0(e8)) {
                z8 = true;
            }
            if (z8) {
                X0();
            }
            throw A(e0(e8, r0()), this.H, z8, 4003);
        }
    }

    protected final l q0() {
        return this.Q;
    }

    protected final n r0() {
        return this.X;
    }

    protected boolean s0() {
        return false;
    }

    protected abstract float t0(float f8, r1 r1Var, r1[] r1VarArr);

    protected final MediaFormat u0() {
        return this.S;
    }

    protected abstract List<n> v0(q qVar, r1 r1Var, boolean z8) throws v.c;

    protected abstract l.a x0(n nVar, r1 r1Var, MediaCrypto mediaCrypto, float f8);

    protected final long y0() {
        return this.J0;
    }

    protected float z0() {
        return this.O;
    }
}
