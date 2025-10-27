package x0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import java.nio.ByteBuffer;
import java.util.List;
import m1.l;
import m1.v;
import p2.m0;
import v0.d3;
import v0.e3;
import v0.r1;
import v0.s1;
import v0.t2;
import x0.s;
import x0.t;

/* loaded from: classes.dex */
public class d0 extends m1.o implements p2.t {
    private final Context M0;
    private final s.a N0;
    private final t O0;
    private int P0;
    private boolean Q0;
    private r1 R0;
    private long S0;
    private boolean T0;
    private boolean U0;
    private boolean V0;
    private boolean W0;
    private d3.a X0;

    private final class b implements t.c {
        private b() {
        }

        @Override // x0.t.c
        public void a(long j8) {
            d0.this.N0.B(j8);
        }

        @Override // x0.t.c
        public void b(boolean z8) {
            d0.this.N0.C(z8);
        }

        @Override // x0.t.c
        public void c(Exception exc) {
            p2.r.d("MediaCodecAudioRenderer", "Audio sink error", exc);
            d0.this.N0.l(exc);
        }

        @Override // x0.t.c
        public void d() {
            if (d0.this.X0 != null) {
                d0.this.X0.a();
            }
        }

        @Override // x0.t.c
        public void e(int i8, long j8, long j9) {
            d0.this.N0.D(i8, j8, j9);
        }

        @Override // x0.t.c
        public void f() {
            d0.this.y1();
        }

        @Override // x0.t.c
        public void g() {
            if (d0.this.X0 != null) {
                d0.this.X0.b();
            }
        }
    }

    public d0(Context context, l.b bVar, m1.q qVar, boolean z8, Handler handler, s sVar, t tVar) {
        super(1, bVar, qVar, z8, 44100.0f);
        this.M0 = context.getApplicationContext();
        this.O0 = tVar;
        this.N0 = new s.a(handler, sVar);
        tVar.j(new b());
    }

    private static boolean s1(String str) {
        if (m0.f15859a < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(m0.f15861c)) {
            String str2 = m0.f15860b;
            if (str2.startsWith("zeroflte") || str2.startsWith("herolte") || str2.startsWith("heroqlte")) {
                return true;
            }
        }
        return false;
    }

    private static boolean t1() {
        if (m0.f15859a == 23) {
            String str = m0.f15862d;
            if ("ZTE B2017G".equals(str) || "AXON 7 mini".equals(str)) {
                return true;
            }
        }
        return false;
    }

    private int u1(m1.n nVar, r1 r1Var) {
        int i8;
        if (!"OMX.google.raw.decoder".equals(nVar.f14550a) || (i8 = m0.f15859a) >= 24 || (i8 == 23 && m0.w0(this.M0))) {
            return r1Var.f17539s;
        }
        return -1;
    }

    private static List<m1.n> w1(m1.q qVar, r1 r1Var, boolean z8, t tVar) throws v.c {
        m1.n nVarV;
        String str = r1Var.f17538r;
        if (str == null) {
            return com.google.common.collect.q.r();
        }
        if (tVar.a(r1Var) && (nVarV = m1.v.v()) != null) {
            return com.google.common.collect.q.s(nVarV);
        }
        List<m1.n> listA = qVar.a(str, z8, false);
        String strM = m1.v.m(r1Var);
        return strM == null ? com.google.common.collect.q.n(listA) : com.google.common.collect.q.l().g(listA).g(qVar.a(strM, z8, false)).h();
    }

    private void z1() {
        long jK = this.O0.k(d());
        if (jK != Long.MIN_VALUE) {
            if (!this.U0) {
                jK = Math.max(this.S0, jK);
            }
            this.S0 = jK;
            this.U0 = false;
        }
    }

    @Override // m1.o, v0.d3
    public boolean F() {
        return this.O0.h() || super.F();
    }

    @Override // m1.o, v0.f
    protected void I() {
        this.V0 = true;
        try {
            this.O0.flush();
            try {
                super.I();
            } finally {
            }
        } catch (Throwable th) {
            try {
                super.I();
                throw th;
            } finally {
            }
        }
    }

    @Override // m1.o, v0.f
    protected void J(boolean z8, boolean z9) throws v0.r {
        super.J(z8, z9);
        this.N0.p(this.H0);
        if (B().f17291a) {
            this.O0.q();
        } else {
            this.O0.l();
        }
        this.O0.p(E());
    }

    @Override // m1.o, v0.f
    protected void K(long j8, boolean z8) throws v0.r {
        super.K(j8, z8);
        if (this.W0) {
            this.O0.u();
        } else {
            this.O0.flush();
        }
        this.S0 = j8;
        this.T0 = true;
        this.U0 = true;
    }

    @Override // m1.o
    protected void K0(Exception exc) {
        p2.r.d("MediaCodecAudioRenderer", "Audio codec error", exc);
        this.N0.k(exc);
    }

    @Override // m1.o, v0.f
    protected void L() {
        try {
            super.L();
        } finally {
            if (this.V0) {
                this.V0 = false;
                this.O0.c();
            }
        }
    }

    @Override // m1.o
    protected void L0(String str, l.a aVar, long j8, long j9) {
        this.N0.m(str, j8, j9);
    }

    @Override // m1.o, v0.f
    protected void M() {
        super.M();
        this.O0.S();
    }

    @Override // m1.o
    protected void M0(String str) {
        this.N0.n(str);
    }

    @Override // m1.o, v0.f
    protected void N() {
        z1();
        this.O0.pause();
        super.N();
    }

    @Override // m1.o
    protected y0.i N0(s1 s1Var) throws v0.r {
        y0.i iVarN0 = super.N0(s1Var);
        this.N0.q(s1Var.f17629b, iVarN0);
        return iVarN0;
    }

    @Override // m1.o
    protected void O0(r1 r1Var, MediaFormat mediaFormat) throws v0.r {
        int i8;
        r1 r1Var2 = this.R0;
        int[] iArr = null;
        if (r1Var2 != null) {
            r1Var = r1Var2;
        } else if (q0() != null) {
            r1 r1VarE = new r1.b().e0("audio/raw").Y("audio/raw".equals(r1Var.f17538r) ? r1Var.G : (m0.f15859a < 24 || !mediaFormat.containsKey("pcm-encoding")) ? mediaFormat.containsKey("v-bits-per-sample") ? m0.b0(mediaFormat.getInteger("v-bits-per-sample")) : 2 : mediaFormat.getInteger("pcm-encoding")).N(r1Var.H).O(r1Var.I).H(mediaFormat.getInteger("channel-count")).f0(mediaFormat.getInteger("sample-rate")).E();
            if (this.Q0 && r1VarE.E == 6 && (i8 = r1Var.E) < 6) {
                iArr = new int[i8];
                for (int i9 = 0; i9 < r1Var.E; i9++) {
                    iArr[i9] = i9;
                }
            }
            r1Var = r1VarE;
        }
        try {
            this.O0.t(r1Var, 0, iArr);
        } catch (t.a e8) {
            throw z(e8, e8.f18565g, 5001);
        }
    }

    @Override // m1.o
    protected void Q0() {
        super.Q0();
        this.O0.n();
    }

    @Override // m1.o
    protected void R0(y0.g gVar) {
        if (!this.T0 || gVar.p()) {
            return;
        }
        if (Math.abs(gVar.f18990k - this.S0) > 500000) {
            this.S0 = gVar.f18990k;
        }
        this.T0 = false;
    }

    @Override // m1.o
    protected boolean T0(long j8, long j9, m1.l lVar, ByteBuffer byteBuffer, int i8, int i9, int i10, long j10, boolean z8, boolean z9, r1 r1Var) throws v0.r {
        p2.a.e(byteBuffer);
        if (this.R0 != null && (i9 & 2) != 0) {
            ((m1.l) p2.a.e(lVar)).i(i8, false);
            return true;
        }
        if (z8) {
            if (lVar != null) {
                lVar.i(i8, false);
            }
            this.H0.f18980f += i10;
            this.O0.n();
            return true;
        }
        try {
            if (!this.O0.s(byteBuffer, j10, i10)) {
                return false;
            }
            if (lVar != null) {
                lVar.i(i8, false);
            }
            this.H0.f18979e += i10;
            return true;
        } catch (t.b e8) {
            throw A(e8, e8.f18568i, e8.f18567h, 5001);
        } catch (t.e e9) {
            throw A(e9, r1Var, e9.f18572h, 5002);
        }
    }

    @Override // m1.o
    protected y0.i U(m1.n nVar, r1 r1Var, r1 r1Var2) {
        y0.i iVarE = nVar.e(r1Var, r1Var2);
        int i8 = iVarE.f19002e;
        if (u1(nVar, r1Var2) > this.P0) {
            i8 |= 64;
        }
        int i9 = i8;
        return new y0.i(nVar.f14550a, r1Var, r1Var2, i9 != 0 ? 0 : iVarE.f19001d, i9);
    }

    @Override // m1.o
    protected void Y0() throws v0.r {
        try {
            this.O0.f();
        } catch (t.e e8) {
            throw A(e8, e8.f18573i, e8.f18572h, 5002);
        }
    }

    @Override // p2.t
    public void b(t2 t2Var) {
        this.O0.b(t2Var);
    }

    @Override // m1.o, v0.d3
    public boolean d() {
        return super.d() && this.O0.d();
    }

    @Override // v0.d3, v0.f3
    public String e() {
        return "MediaCodecAudioRenderer";
    }

    @Override // p2.t
    public t2 g() {
        return this.O0.g();
    }

    @Override // m1.o
    protected boolean k1(r1 r1Var) {
        return this.O0.a(r1Var);
    }

    @Override // m1.o
    protected int l1(m1.q qVar, r1 r1Var) throws v.c {
        boolean z8;
        if (!p2.v.o(r1Var.f17538r)) {
            return e3.a(0);
        }
        int i8 = m0.f15859a >= 21 ? 32 : 0;
        boolean z9 = true;
        boolean z10 = r1Var.K != 0;
        boolean zM1 = m1.o.m1(r1Var);
        int i9 = 8;
        if (zM1 && this.O0.a(r1Var) && (!z10 || m1.v.v() != null)) {
            return e3.b(4, 8, i8);
        }
        if ((!"audio/raw".equals(r1Var.f17538r) || this.O0.a(r1Var)) && this.O0.a(m0.c0(2, r1Var.E, r1Var.F))) {
            List<m1.n> listW1 = w1(qVar, r1Var, false, this.O0);
            if (listW1.isEmpty()) {
                return e3.a(1);
            }
            if (!zM1) {
                return e3.a(2);
            }
            m1.n nVar = listW1.get(0);
            boolean zM = nVar.m(r1Var);
            if (zM) {
                z9 = zM;
                z8 = true;
            } else {
                for (int i10 = 1; i10 < listW1.size(); i10++) {
                    m1.n nVar2 = listW1.get(i10);
                    if (nVar2.m(r1Var)) {
                        nVar = nVar2;
                        z8 = false;
                        break;
                    }
                }
                z9 = zM;
                z8 = true;
            }
            int i11 = z9 ? 4 : 3;
            if (z9 && nVar.p(r1Var)) {
                i9 = 16;
            }
            return e3.c(i11, i9, i8, nVar.f14557h ? 64 : 0, z8 ? 128 : 0);
        }
        return e3.a(1);
    }

    @Override // p2.t
    public long m() {
        if (getState() == 2) {
            z1();
        }
        return this.S0;
    }

    @Override // v0.f, v0.y2.b
    public void r(int i8, Object obj) throws v0.r {
        if (i8 == 2) {
            this.O0.e(((Float) obj).floatValue());
        }
        if (i8 == 3) {
            this.O0.m((e) obj);
            return;
        }
        if (i8 == 6) {
            this.O0.r((w) obj);
            return;
        }
        switch (i8) {
            case 9:
                this.O0.v(((Boolean) obj).booleanValue());
                break;
            case 10:
                this.O0.i(((Integer) obj).intValue());
                break;
            case 11:
                this.X0 = (d3.a) obj;
                break;
            default:
                super.r(i8, obj);
                break;
        }
    }

    @Override // m1.o
    protected float t0(float f8, r1 r1Var, r1[] r1VarArr) {
        int iMax = -1;
        for (r1 r1Var2 : r1VarArr) {
            int i8 = r1Var2.F;
            if (i8 != -1) {
                iMax = Math.max(iMax, i8);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return f8 * iMax;
    }

    @Override // m1.o
    protected List<m1.n> v0(m1.q qVar, r1 r1Var, boolean z8) throws v.c {
        return m1.v.u(w1(qVar, r1Var, z8, this.O0), r1Var);
    }

    protected int v1(m1.n nVar, r1 r1Var, r1[] r1VarArr) {
        int iU1 = u1(nVar, r1Var);
        if (r1VarArr.length == 1) {
            return iU1;
        }
        for (r1 r1Var2 : r1VarArr) {
            if (nVar.e(r1Var, r1Var2).f19001d != 0) {
                iU1 = Math.max(iU1, u1(nVar, r1Var2));
            }
        }
        return iU1;
    }

    @Override // m1.o
    protected l.a x0(m1.n nVar, r1 r1Var, MediaCrypto mediaCrypto, float f8) {
        this.P0 = v1(nVar, r1Var, G());
        this.Q0 = s1(nVar.f14550a);
        MediaFormat mediaFormatX1 = x1(r1Var, nVar.f14552c, this.P0, f8);
        this.R0 = "audio/raw".equals(nVar.f14551b) && !"audio/raw".equals(r1Var.f17538r) ? r1Var : null;
        return l.a.a(nVar, mediaFormatX1, r1Var, mediaCrypto);
    }

    @SuppressLint({"InlinedApi"})
    protected MediaFormat x1(r1 r1Var, String str, int i8, float f8) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("channel-count", r1Var.E);
        mediaFormat.setInteger("sample-rate", r1Var.F);
        p2.u.e(mediaFormat, r1Var.f17540t);
        p2.u.d(mediaFormat, "max-input-size", i8);
        int i9 = m0.f15859a;
        if (i9 >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f8 != -1.0f && !t1()) {
                mediaFormat.setFloat("operating-rate", f8);
            }
        }
        if (i9 <= 28 && "audio/ac4".equals(r1Var.f17538r)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (i9 >= 24 && this.O0.o(m0.c0(4, r1Var.E, r1Var.F)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        if (i9 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        return mediaFormat;
    }

    @Override // v0.f, v0.d3
    public p2.t y() {
        return this;
    }

    protected void y1() {
        this.U0 = true;
    }
}
