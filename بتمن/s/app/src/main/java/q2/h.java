package q2;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import com.google.android.exoplayer2.video.PlaceholderSurface;
import java.nio.ByteBuffer;
import java.util.List;
import m1.l;
import m1.v;
import p2.j0;
import p2.m0;
import q2.w;
import v0.e3;
import v0.r1;
import v0.s1;

/* loaded from: classes.dex */
public class h extends m1.o {

    /* renamed from: v1, reason: collision with root package name */
    private static final int[] f16017v1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};

    /* renamed from: w1, reason: collision with root package name */
    private static boolean f16018w1;

    /* renamed from: x1, reason: collision with root package name */
    private static boolean f16019x1;
    private final Context M0;
    private final k N0;
    private final w.a O0;
    private final long P0;
    private final int Q0;
    private final boolean R0;
    private a S0;
    private boolean T0;
    private boolean U0;
    private Surface V0;
    private PlaceholderSurface W0;
    private boolean X0;
    private int Y0;
    private boolean Z0;

    /* renamed from: a1, reason: collision with root package name */
    private boolean f16020a1;

    /* renamed from: b1, reason: collision with root package name */
    private boolean f16021b1;

    /* renamed from: c1, reason: collision with root package name */
    private long f16022c1;

    /* renamed from: d1, reason: collision with root package name */
    private long f16023d1;

    /* renamed from: e1, reason: collision with root package name */
    private long f16024e1;

    /* renamed from: f1, reason: collision with root package name */
    private int f16025f1;

    /* renamed from: g1, reason: collision with root package name */
    private int f16026g1;

    /* renamed from: h1, reason: collision with root package name */
    private int f16027h1;

    /* renamed from: i1, reason: collision with root package name */
    private long f16028i1;

    /* renamed from: j1, reason: collision with root package name */
    private long f16029j1;

    /* renamed from: k1, reason: collision with root package name */
    private long f16030k1;

    /* renamed from: l1, reason: collision with root package name */
    private int f16031l1;

    /* renamed from: m1, reason: collision with root package name */
    private int f16032m1;

    /* renamed from: n1, reason: collision with root package name */
    private int f16033n1;

    /* renamed from: o1, reason: collision with root package name */
    private int f16034o1;

    /* renamed from: p1, reason: collision with root package name */
    private float f16035p1;

    /* renamed from: q1, reason: collision with root package name */
    private y f16036q1;

    /* renamed from: r1, reason: collision with root package name */
    private boolean f16037r1;

    /* renamed from: s1, reason: collision with root package name */
    private int f16038s1;

    /* renamed from: t1, reason: collision with root package name */
    b f16039t1;

    /* renamed from: u1, reason: collision with root package name */
    private i f16040u1;

    protected static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f16041a;

        /* renamed from: b, reason: collision with root package name */
        public final int f16042b;

        /* renamed from: c, reason: collision with root package name */
        public final int f16043c;

        public a(int i8, int i9, int i10) {
            this.f16041a = i8;
            this.f16042b = i9;
            this.f16043c = i10;
        }
    }

    private final class b implements l.c, Handler.Callback {

        /* renamed from: g, reason: collision with root package name */
        private final Handler f16044g;

        public b(m1.l lVar) {
            Handler handlerX = m0.x(this);
            this.f16044g = handlerX;
            lVar.c(this, handlerX);
        }

        private void b(long j8) {
            h hVar = h.this;
            if (this != hVar.f16039t1) {
                return;
            }
            if (j8 == Long.MAX_VALUE) {
                hVar.Q1();
                return;
            }
            try {
                hVar.P1(j8);
            } catch (v0.r e8) {
                h.this.f1(e8);
            }
        }

        @Override // m1.l.c
        public void a(m1.l lVar, long j8, long j9) {
            if (m0.f15859a >= 30) {
                b(j8);
            } else {
                this.f16044g.sendMessageAtFrontOfQueue(Message.obtain(this.f16044g, 0, (int) (j8 >> 32), (int) j8));
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            b(m0.V0(message.arg1, message.arg2));
            return true;
        }
    }

    public h(Context context, l.b bVar, m1.q qVar, long j8, boolean z8, Handler handler, w wVar, int i8) {
        this(context, bVar, qVar, j8, z8, handler, wVar, i8, 30.0f);
    }

    public h(Context context, l.b bVar, m1.q qVar, long j8, boolean z8, Handler handler, w wVar, int i8, float f8) {
        super(2, bVar, qVar, z8, f8);
        this.P0 = j8;
        this.Q0 = i8;
        Context applicationContext = context.getApplicationContext();
        this.M0 = applicationContext;
        this.N0 = new k(applicationContext);
        this.O0 = new w.a(handler, wVar);
        this.R0 = w1();
        this.f16023d1 = -9223372036854775807L;
        this.f16032m1 = -1;
        this.f16033n1 = -1;
        this.f16035p1 = -1.0f;
        this.Y0 = 1;
        this.f16038s1 = 0;
        t1();
    }

    private static Point A1(m1.n nVar, r1 r1Var) {
        int i8 = r1Var.f17544x;
        int i9 = r1Var.f17543w;
        boolean z8 = i8 > i9;
        int i10 = z8 ? i8 : i9;
        if (z8) {
            i8 = i9;
        }
        float f8 = i8 / i10;
        for (int i11 : f16017v1) {
            int i12 = (int) (i11 * f8);
            if (i11 <= i10 || i12 <= i8) {
                break;
            }
            if (m0.f15859a >= 21) {
                int i13 = z8 ? i12 : i11;
                if (!z8) {
                    i11 = i12;
                }
                Point pointB = nVar.b(i13, i11);
                if (nVar.u(pointB.x, pointB.y, r1Var.f17545y)) {
                    return pointB;
                }
            } else {
                try {
                    int iL = m0.l(i11, 16) * 16;
                    int iL2 = m0.l(i12, 16) * 16;
                    if (iL * iL2 <= m1.v.N()) {
                        int i14 = z8 ? iL2 : iL;
                        if (!z8) {
                            iL = iL2;
                        }
                        return new Point(i14, iL);
                    }
                } catch (v.c unused) {
                }
            }
        }
        return null;
    }

    private static List<m1.n> C1(m1.q qVar, r1 r1Var, boolean z8, boolean z9) throws v.c {
        String str = r1Var.f17538r;
        if (str == null) {
            return com.google.common.collect.q.r();
        }
        List<m1.n> listA = qVar.a(str, z8, z9);
        String strM = m1.v.m(r1Var);
        if (strM == null) {
            return com.google.common.collect.q.n(listA);
        }
        return com.google.common.collect.q.l().g(listA).g(qVar.a(strM, z8, z9)).h();
    }

    protected static int D1(m1.n nVar, r1 r1Var) {
        if (r1Var.f17539s == -1) {
            return z1(nVar, r1Var);
        }
        int size = r1Var.f17540t.size();
        int length = 0;
        for (int i8 = 0; i8 < size; i8++) {
            length += r1Var.f17540t.get(i8).length;
        }
        return r1Var.f17539s + length;
    }

    private static boolean F1(long j8) {
        return j8 < -30000;
    }

    private static boolean G1(long j8) {
        return j8 < -500000;
    }

    private void I1() {
        if (this.f16025f1 > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.O0.n(this.f16025f1, jElapsedRealtime - this.f16024e1);
            this.f16025f1 = 0;
            this.f16024e1 = jElapsedRealtime;
        }
    }

    private void K1() {
        int i8 = this.f16031l1;
        if (i8 != 0) {
            this.O0.B(this.f16030k1, i8);
            this.f16030k1 = 0L;
            this.f16031l1 = 0;
        }
    }

    private void L1() {
        int i8 = this.f16032m1;
        if (i8 == -1 && this.f16033n1 == -1) {
            return;
        }
        y yVar = this.f16036q1;
        if (yVar != null && yVar.f16104g == i8 && yVar.f16105h == this.f16033n1 && yVar.f16106i == this.f16034o1 && yVar.f16107j == this.f16035p1) {
            return;
        }
        y yVar2 = new y(this.f16032m1, this.f16033n1, this.f16034o1, this.f16035p1);
        this.f16036q1 = yVar2;
        this.O0.D(yVar2);
    }

    private void M1() {
        if (this.X0) {
            this.O0.A(this.V0);
        }
    }

    private void N1() {
        y yVar = this.f16036q1;
        if (yVar != null) {
            this.O0.D(yVar);
        }
    }

    private void O1(long j8, long j9, r1 r1Var) {
        i iVar = this.f16040u1;
        if (iVar != null) {
            iVar.g(j8, j9, r1Var, u0());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q1() {
        e1();
    }

    private void R1() {
        Surface surface = this.V0;
        PlaceholderSurface placeholderSurface = this.W0;
        if (surface == placeholderSurface) {
            this.V0 = null;
        }
        placeholderSurface.release();
        this.W0 = null;
    }

    private static void U1(m1.l lVar, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("hdr10-plus-info", bArr);
        lVar.e(bundle);
    }

    private void V1() {
        this.f16023d1 = this.P0 > 0 ? SystemClock.elapsedRealtime() + this.P0 : -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [m1.o, q2.h, v0.f] */
    /* JADX WARN: Type inference failed for: r5v8, types: [android.view.Surface] */
    private void W1(Object obj) throws v0.r {
        PlaceholderSurface placeholderSurfaceC = obj instanceof Surface ? (Surface) obj : null;
        if (placeholderSurfaceC == null) {
            PlaceholderSurface placeholderSurface = this.W0;
            if (placeholderSurface != null) {
                placeholderSurfaceC = placeholderSurface;
            } else {
                m1.n nVarR0 = r0();
                if (nVarR0 != null && b2(nVarR0)) {
                    placeholderSurfaceC = PlaceholderSurface.c(this.M0, nVarR0.f14556g);
                    this.W0 = placeholderSurfaceC;
                }
            }
        }
        if (this.V0 == placeholderSurfaceC) {
            if (placeholderSurfaceC == null || placeholderSurfaceC == this.W0) {
                return;
            }
            N1();
            M1();
            return;
        }
        this.V0 = placeholderSurfaceC;
        this.N0.m(placeholderSurfaceC);
        this.X0 = false;
        int state = getState();
        m1.l lVarQ0 = q0();
        if (lVarQ0 != null) {
            if (m0.f15859a < 23 || placeholderSurfaceC == null || this.T0) {
                X0();
                I0();
            } else {
                X1(lVarQ0, placeholderSurfaceC);
            }
        }
        if (placeholderSurfaceC == null || placeholderSurfaceC == this.W0) {
            t1();
            s1();
            return;
        }
        N1();
        s1();
        if (state == 2) {
            V1();
        }
    }

    private boolean b2(m1.n nVar) {
        return m0.f15859a >= 23 && !this.f16037r1 && !u1(nVar.f14550a) && (!nVar.f14556g || PlaceholderSurface.b(this.M0));
    }

    private void s1() {
        m1.l lVarQ0;
        this.Z0 = false;
        if (m0.f15859a < 23 || !this.f16037r1 || (lVarQ0 = q0()) == null) {
            return;
        }
        this.f16039t1 = new b(lVarQ0);
    }

    private void t1() {
        this.f16036q1 = null;
    }

    private static void v1(MediaFormat mediaFormat, int i8) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", i8);
    }

    private static boolean w1() {
        return "NVIDIA".equals(m0.f15861c);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:614:0x0836  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean y1() {
        /*
            Method dump skipped, instructions count: 3064
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: q2.h.y1():boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int z1(m1.n r10, v0.r1 r11) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: q2.h.z1(m1.n, v0.r1):int");
    }

    @Override // m1.o
    @TargetApi(29)
    protected void A0(y0.g gVar) throws v0.r {
        if (this.U0) {
            ByteBuffer byteBuffer = (ByteBuffer) p2.a.e(gVar.f18991l);
            if (byteBuffer.remaining() >= 7) {
                byte b8 = byteBuffer.get();
                short s8 = byteBuffer.getShort();
                short s9 = byteBuffer.getShort();
                byte b9 = byteBuffer.get();
                byte b10 = byteBuffer.get();
                byteBuffer.position(0);
                if (b8 == -75 && s8 == 60 && s9 == 1 && b9 == 4 && b10 == 0) {
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    byteBuffer.position(0);
                    U1(q0(), bArr);
                }
            }
        }
    }

    protected a B1(m1.n nVar, r1 r1Var, r1[] r1VarArr) {
        int iZ1;
        int iMax = r1Var.f17543w;
        int iMax2 = r1Var.f17544x;
        int iD1 = D1(nVar, r1Var);
        if (r1VarArr.length == 1) {
            if (iD1 != -1 && (iZ1 = z1(nVar, r1Var)) != -1) {
                iD1 = Math.min((int) (iD1 * 1.5f), iZ1);
            }
            return new a(iMax, iMax2, iD1);
        }
        int length = r1VarArr.length;
        boolean z8 = false;
        for (int i8 = 0; i8 < length; i8++) {
            r1 r1VarE = r1VarArr[i8];
            if (r1Var.D != null && r1VarE.D == null) {
                r1VarE = r1VarE.b().J(r1Var.D).E();
            }
            if (nVar.e(r1Var, r1VarE).f19001d != 0) {
                int i9 = r1VarE.f17543w;
                z8 |= i9 == -1 || r1VarE.f17544x == -1;
                iMax = Math.max(iMax, i9);
                iMax2 = Math.max(iMax2, r1VarE.f17544x);
                iD1 = Math.max(iD1, D1(nVar, r1VarE));
            }
        }
        if (z8) {
            p2.r.i("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
            Point pointA1 = A1(nVar, r1Var);
            if (pointA1 != null) {
                iMax = Math.max(iMax, pointA1.x);
                iMax2 = Math.max(iMax2, pointA1.y);
                iD1 = Math.max(iD1, z1(nVar, r1Var.b().j0(iMax).Q(iMax2).E()));
                p2.r.i("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
            }
        }
        return new a(iMax, iMax2, iD1);
    }

    @SuppressLint({"InlinedApi"})
    @TargetApi(21)
    protected MediaFormat E1(r1 r1Var, String str, a aVar, float f8, boolean z8, int i8) {
        Pair<Integer, Integer> pairQ;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", r1Var.f17543w);
        mediaFormat.setInteger("height", r1Var.f17544x);
        p2.u.e(mediaFormat, r1Var.f17540t);
        p2.u.c(mediaFormat, "frame-rate", r1Var.f17545y);
        p2.u.d(mediaFormat, "rotation-degrees", r1Var.f17546z);
        p2.u.b(mediaFormat, r1Var.D);
        if ("video/dolby-vision".equals(r1Var.f17538r) && (pairQ = m1.v.q(r1Var)) != null) {
            p2.u.d(mediaFormat, "profile", ((Integer) pairQ.first).intValue());
        }
        mediaFormat.setInteger("max-width", aVar.f16041a);
        mediaFormat.setInteger("max-height", aVar.f16042b);
        p2.u.d(mediaFormat, "max-input-size", aVar.f16043c);
        if (m0.f15859a >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f8 != -1.0f) {
                mediaFormat.setFloat("operating-rate", f8);
            }
        }
        if (z8) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i8 != 0) {
            v1(mediaFormat, i8);
        }
        return mediaFormat;
    }

    @Override // m1.o, v0.d3
    public boolean F() {
        PlaceholderSurface placeholderSurface;
        if (super.F() && (this.Z0 || (((placeholderSurface = this.W0) != null && this.V0 == placeholderSurface) || q0() == null || this.f16037r1))) {
            this.f16023d1 = -9223372036854775807L;
            return true;
        }
        if (this.f16023d1 == -9223372036854775807L) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.f16023d1) {
            return true;
        }
        this.f16023d1 = -9223372036854775807L;
        return false;
    }

    protected boolean H1(long j8, boolean z8) throws v0.r {
        int iR = R(j8);
        if (iR == 0) {
            return false;
        }
        if (z8) {
            y0.e eVar = this.H0;
            eVar.f18978d += iR;
            eVar.f18980f += this.f16027h1;
        } else {
            this.H0.f18984j++;
            d2(iR, this.f16027h1);
        }
        n0();
        return true;
    }

    @Override // m1.o, v0.f
    protected void I() {
        t1();
        s1();
        this.X0 = false;
        this.f16039t1 = null;
        try {
            super.I();
        } finally {
            this.O0.m(this.H0);
        }
    }

    @Override // m1.o, v0.f
    protected void J(boolean z8, boolean z9) throws v0.r {
        super.J(z8, z9);
        boolean z10 = B().f17291a;
        p2.a.f((z10 && this.f16038s1 == 0) ? false : true);
        if (this.f16037r1 != z10) {
            this.f16037r1 = z10;
            X0();
        }
        this.O0.o(this.H0);
        this.f16020a1 = z9;
        this.f16021b1 = false;
    }

    void J1() {
        this.f16021b1 = true;
        if (this.Z0) {
            return;
        }
        this.Z0 = true;
        this.O0.A(this.V0);
        this.X0 = true;
    }

    @Override // m1.o, v0.f
    protected void K(long j8, boolean z8) throws v0.r {
        super.K(j8, z8);
        s1();
        this.N0.j();
        this.f16028i1 = -9223372036854775807L;
        this.f16022c1 = -9223372036854775807L;
        this.f16026g1 = 0;
        if (z8) {
            V1();
        } else {
            this.f16023d1 = -9223372036854775807L;
        }
    }

    @Override // m1.o
    protected void K0(Exception exc) {
        p2.r.d("MediaCodecVideoRenderer", "Video codec error", exc);
        this.O0.C(exc);
    }

    @Override // m1.o, v0.f
    @TargetApi(17)
    protected void L() {
        try {
            super.L();
        } finally {
            if (this.W0 != null) {
                R1();
            }
        }
    }

    @Override // m1.o
    protected void L0(String str, l.a aVar, long j8, long j9) {
        this.O0.k(str, j8, j9);
        this.T0 = u1(str);
        this.U0 = ((m1.n) p2.a.e(r0())).n();
        if (m0.f15859a < 23 || !this.f16037r1) {
            return;
        }
        this.f16039t1 = new b((m1.l) p2.a.e(q0()));
    }

    @Override // m1.o, v0.f
    protected void M() {
        super.M();
        this.f16025f1 = 0;
        this.f16024e1 = SystemClock.elapsedRealtime();
        this.f16029j1 = SystemClock.elapsedRealtime() * 1000;
        this.f16030k1 = 0L;
        this.f16031l1 = 0;
        this.N0.k();
    }

    @Override // m1.o
    protected void M0(String str) {
        this.O0.l(str);
    }

    @Override // m1.o, v0.f
    protected void N() {
        this.f16023d1 = -9223372036854775807L;
        I1();
        K1();
        this.N0.l();
        super.N();
    }

    @Override // m1.o
    protected y0.i N0(s1 s1Var) throws v0.r {
        y0.i iVarN0 = super.N0(s1Var);
        this.O0.p(s1Var.f17629b, iVarN0);
        return iVarN0;
    }

    @Override // m1.o
    protected void O0(r1 r1Var, MediaFormat mediaFormat) {
        m1.l lVarQ0 = q0();
        if (lVarQ0 != null) {
            lVarQ0.j(this.Y0);
        }
        if (this.f16037r1) {
            this.f16032m1 = r1Var.f17543w;
            this.f16033n1 = r1Var.f17544x;
        } else {
            p2.a.e(mediaFormat);
            boolean z8 = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            this.f16032m1 = z8 ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
            this.f16033n1 = z8 ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
        }
        float f8 = r1Var.A;
        this.f16035p1 = f8;
        if (m0.f15859a >= 21) {
            int i8 = r1Var.f17546z;
            if (i8 == 90 || i8 == 270) {
                int i9 = this.f16032m1;
                this.f16032m1 = this.f16033n1;
                this.f16033n1 = i9;
                this.f16035p1 = 1.0f / f8;
            }
        } else {
            this.f16034o1 = r1Var.f17546z;
        }
        this.N0.g(r1Var.f17545y);
    }

    @Override // m1.o
    protected void P0(long j8) {
        super.P0(j8);
        if (this.f16037r1) {
            return;
        }
        this.f16027h1--;
    }

    protected void P1(long j8) throws v0.r {
        p1(j8);
        L1();
        this.H0.f18979e++;
        J1();
        P0(j8);
    }

    @Override // m1.o
    protected void Q0() {
        super.Q0();
        s1();
    }

    @Override // m1.o
    protected void R0(y0.g gVar) throws v0.r {
        boolean z8 = this.f16037r1;
        if (!z8) {
            this.f16027h1++;
        }
        if (m0.f15859a >= 23 || !z8) {
            return;
        }
        P1(gVar.f18990k);
    }

    protected void S1(m1.l lVar, int i8, long j8) {
        L1();
        j0.a("releaseOutputBuffer");
        lVar.i(i8, true);
        j0.c();
        this.f16029j1 = SystemClock.elapsedRealtime() * 1000;
        this.H0.f18979e++;
        this.f16026g1 = 0;
        J1();
    }

    @Override // m1.o
    protected boolean T0(long j8, long j9, m1.l lVar, ByteBuffer byteBuffer, int i8, int i9, int i10, long j10, boolean z8, boolean z9, r1 r1Var) throws v0.r {
        long j11;
        boolean z10;
        h hVar;
        m1.l lVar2;
        int i11;
        long j12;
        long j13;
        p2.a.e(lVar);
        if (this.f16022c1 == -9223372036854775807L) {
            this.f16022c1 = j8;
        }
        if (j10 != this.f16028i1) {
            this.N0.h(j10);
            this.f16028i1 = j10;
        }
        long jY0 = y0();
        long j14 = j10 - jY0;
        if (z8 && !z9) {
            c2(lVar, i8, j14);
            return true;
        }
        double dZ0 = z0();
        boolean z11 = getState() == 2;
        long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        double d8 = j10 - j8;
        Double.isNaN(d8);
        Double.isNaN(dZ0);
        long j15 = (long) (d8 / dZ0);
        if (z11) {
            j15 -= jElapsedRealtime - j9;
        }
        if (this.V0 == this.W0) {
            if (!F1(j15)) {
                return false;
            }
            c2(lVar, i8, j14);
            e2(j15);
            return true;
        }
        long j16 = jElapsedRealtime - this.f16029j1;
        if (this.f16021b1 ? this.Z0 : !(z11 || this.f16020a1)) {
            j11 = j16;
            z10 = false;
        } else {
            j11 = j16;
            z10 = true;
        }
        if (!(this.f16023d1 == -9223372036854775807L && j8 >= jY0 && (z10 || (z11 && a2(j15, j11))))) {
            if (z11 && j8 != this.f16022c1) {
                long jNanoTime = System.nanoTime();
                long jB = this.N0.b((j15 * 1000) + jNanoTime);
                long j17 = (jB - jNanoTime) / 1000;
                boolean z12 = this.f16023d1 != -9223372036854775807L;
                if (Y1(j17, j9, z9) && H1(j8, z12)) {
                    return false;
                }
                if (Z1(j17, j9, z9)) {
                    if (z12) {
                        c2(lVar, i8, j14);
                    } else {
                        x1(lVar, i8, j14);
                    }
                    j15 = j17;
                } else {
                    j15 = j17;
                    if (m0.f15859a >= 21) {
                        if (j15 < 50000) {
                            hVar = this;
                            hVar.O1(j14, jB, r1Var);
                            lVar2 = lVar;
                            i11 = i8;
                            j12 = j14;
                            j13 = jB;
                            hVar.T1(lVar2, i11, j12, j13);
                        }
                    } else if (j15 < 30000) {
                        if (j15 > 11000) {
                            try {
                                Thread.sleep((j15 - 10000) / 1000);
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                                return false;
                            }
                        }
                        O1(j14, jB, r1Var);
                        S1(lVar, i8, j14);
                    }
                }
            }
            return false;
        }
        long jNanoTime2 = System.nanoTime();
        O1(j14, jNanoTime2, r1Var);
        if (m0.f15859a >= 21) {
            hVar = this;
            lVar2 = lVar;
            i11 = i8;
            j12 = j14;
            j13 = jNanoTime2;
            hVar.T1(lVar2, i11, j12, j13);
        }
        S1(lVar, i8, j14);
        e2(j15);
        return true;
    }

    protected void T1(m1.l lVar, int i8, long j8, long j9) {
        L1();
        j0.a("releaseOutputBuffer");
        lVar.f(i8, j9);
        j0.c();
        this.f16029j1 = SystemClock.elapsedRealtime() * 1000;
        this.H0.f18979e++;
        this.f16026g1 = 0;
        J1();
    }

    @Override // m1.o
    protected y0.i U(m1.n nVar, r1 r1Var, r1 r1Var2) {
        y0.i iVarE = nVar.e(r1Var, r1Var2);
        int i8 = iVarE.f19002e;
        int i9 = r1Var2.f17543w;
        a aVar = this.S0;
        if (i9 > aVar.f16041a || r1Var2.f17544x > aVar.f16042b) {
            i8 |= 256;
        }
        if (D1(nVar, r1Var2) > this.S0.f16043c) {
            i8 |= 64;
        }
        int i10 = i8;
        return new y0.i(nVar.f14550a, r1Var, r1Var2, i10 != 0 ? 0 : iVarE.f19001d, i10);
    }

    protected void X1(m1.l lVar, Surface surface) {
        lVar.l(surface);
    }

    protected boolean Y1(long j8, long j9, boolean z8) {
        return G1(j8) && !z8;
    }

    @Override // m1.o
    protected void Z0() {
        super.Z0();
        this.f16027h1 = 0;
    }

    protected boolean Z1(long j8, long j9, boolean z8) {
        return F1(j8) && !z8;
    }

    protected boolean a2(long j8, long j9) {
        return F1(j8) && j9 > 100000;
    }

    protected void c2(m1.l lVar, int i8, long j8) {
        j0.a("skipVideoBuffer");
        lVar.i(i8, false);
        j0.c();
        this.H0.f18980f++;
    }

    protected void d2(int i8, int i9) {
        y0.e eVar = this.H0;
        eVar.f18982h += i8;
        int i10 = i8 + i9;
        eVar.f18981g += i10;
        this.f16025f1 += i10;
        int i11 = this.f16026g1 + i10;
        this.f16026g1 = i11;
        eVar.f18983i = Math.max(i11, eVar.f18983i);
        int i12 = this.Q0;
        if (i12 <= 0 || this.f16025f1 < i12) {
            return;
        }
        I1();
    }

    @Override // v0.d3, v0.f3
    public String e() {
        return "MediaCodecVideoRenderer";
    }

    @Override // m1.o
    protected m1.m e0(Throwable th, m1.n nVar) {
        return new g(th, nVar, this.V0);
    }

    protected void e2(long j8) {
        this.H0.a(j8);
        this.f16030k1 += j8;
        this.f16031l1++;
    }

    @Override // m1.o
    protected boolean i1(m1.n nVar) {
        return this.V0 != null || b2(nVar);
    }

    @Override // m1.o
    protected int l1(m1.q qVar, r1 r1Var) throws v.c {
        boolean z8;
        int i8 = 0;
        if (!p2.v.s(r1Var.f17538r)) {
            return e3.a(0);
        }
        boolean z9 = r1Var.f17541u != null;
        List<m1.n> listC1 = C1(qVar, r1Var, z9, false);
        if (z9 && listC1.isEmpty()) {
            listC1 = C1(qVar, r1Var, false, false);
        }
        if (listC1.isEmpty()) {
            return e3.a(1);
        }
        if (!m1.o.m1(r1Var)) {
            return e3.a(2);
        }
        m1.n nVar = listC1.get(0);
        boolean zM = nVar.m(r1Var);
        if (zM) {
            z8 = true;
        } else {
            for (int i9 = 1; i9 < listC1.size(); i9++) {
                m1.n nVar2 = listC1.get(i9);
                if (nVar2.m(r1Var)) {
                    nVar = nVar2;
                    z8 = false;
                    zM = true;
                    break;
                }
            }
            z8 = true;
        }
        int i10 = zM ? 4 : 3;
        int i11 = nVar.p(r1Var) ? 16 : 8;
        int i12 = nVar.f14557h ? 64 : 0;
        int i13 = z8 ? 128 : 0;
        if (zM) {
            List<m1.n> listC12 = C1(qVar, r1Var, z9, true);
            if (!listC12.isEmpty()) {
                m1.n nVar3 = m1.v.u(listC12, r1Var).get(0);
                if (nVar3.m(r1Var) && nVar3.p(r1Var)) {
                    i8 = 32;
                }
            }
        }
        return e3.c(i10, i11, i8, i12, i13);
    }

    @Override // m1.o, v0.f, v0.d3
    public void n(float f8, float f9) throws v0.r {
        super.n(f8, f9);
        this.N0.i(f8);
    }

    @Override // v0.f, v0.y2.b
    public void r(int i8, Object obj) throws v0.r {
        if (i8 == 1) {
            W1(obj);
            return;
        }
        if (i8 == 7) {
            this.f16040u1 = (i) obj;
            return;
        }
        if (i8 == 10) {
            int iIntValue = ((Integer) obj).intValue();
            if (this.f16038s1 != iIntValue) {
                this.f16038s1 = iIntValue;
                if (this.f16037r1) {
                    X0();
                    return;
                }
                return;
            }
            return;
        }
        if (i8 != 4) {
            if (i8 != 5) {
                super.r(i8, obj);
                return;
            } else {
                this.N0.o(((Integer) obj).intValue());
                return;
            }
        }
        this.Y0 = ((Integer) obj).intValue();
        m1.l lVarQ0 = q0();
        if (lVarQ0 != null) {
            lVarQ0.j(this.Y0);
        }
    }

    @Override // m1.o
    protected boolean s0() {
        return this.f16037r1 && m0.f15859a < 23;
    }

    @Override // m1.o
    protected float t0(float f8, r1 r1Var, r1[] r1VarArr) {
        float fMax = -1.0f;
        for (r1 r1Var2 : r1VarArr) {
            float f9 = r1Var2.f17545y;
            if (f9 != -1.0f) {
                fMax = Math.max(fMax, f9);
            }
        }
        if (fMax == -1.0f) {
            return -1.0f;
        }
        return fMax * f8;
    }

    protected boolean u1(String str) {
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (h.class) {
            if (!f16018w1) {
                f16019x1 = y1();
                f16018w1 = true;
            }
        }
        return f16019x1;
    }

    @Override // m1.o
    protected List<m1.n> v0(m1.q qVar, r1 r1Var, boolean z8) throws v.c {
        return m1.v.u(C1(qVar, r1Var, z8, this.f16037r1), r1Var);
    }

    @Override // m1.o
    @TargetApi(17)
    protected l.a x0(m1.n nVar, r1 r1Var, MediaCrypto mediaCrypto, float f8) {
        PlaceholderSurface placeholderSurface = this.W0;
        if (placeholderSurface != null && placeholderSurface.f4872g != nVar.f14556g) {
            R1();
        }
        String str = nVar.f14552c;
        a aVarB1 = B1(nVar, r1Var, G());
        this.S0 = aVarB1;
        MediaFormat mediaFormatE1 = E1(r1Var, str, aVarB1, f8, this.R0, this.f16037r1 ? this.f16038s1 : 0);
        if (this.V0 == null) {
            if (!b2(nVar)) {
                throw new IllegalStateException();
            }
            if (this.W0 == null) {
                this.W0 = PlaceholderSurface.c(this.M0, nVar.f14556g);
            }
            this.V0 = this.W0;
        }
        return l.a.b(nVar, mediaFormatE1, r1Var, this.V0, mediaCrypto);
    }

    protected void x1(m1.l lVar, int i8, long j8) {
        j0.a("dropVideoBuffer");
        lVar.i(i8, false);
        j0.c();
        d2(0, 1);
    }
}
