package x0;

import android.annotation.SuppressLint;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.media.metrics.LogSessionId;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import p2.m0;
import v0.r1;
import v0.t2;
import w0.u1;
import x0.a0;
import x0.g;
import x0.t;
import x0.v;

/* loaded from: classes.dex */
public final class z implements t {

    /* renamed from: c0, reason: collision with root package name */
    public static boolean f18622c0 = false;
    private int A;
    private long B;
    private long C;
    private long D;
    private long E;
    private int F;
    private boolean G;
    private boolean H;
    private long I;
    private float J;
    private x0.g[] K;
    private ByteBuffer[] L;
    private ByteBuffer M;
    private int N;
    private ByteBuffer O;
    private byte[] P;
    private int Q;
    private int R;
    private boolean S;
    private boolean T;
    private boolean U;
    private boolean V;
    private int W;
    private w X;
    private boolean Y;
    private long Z;

    /* renamed from: a, reason: collision with root package name */
    private final x0.f f18623a;

    /* renamed from: a0, reason: collision with root package name */
    private boolean f18624a0;

    /* renamed from: b, reason: collision with root package name */
    private final c f18625b;

    /* renamed from: b0, reason: collision with root package name */
    private boolean f18626b0;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f18627c;

    /* renamed from: d, reason: collision with root package name */
    private final y f18628d;

    /* renamed from: e, reason: collision with root package name */
    private final k0 f18629e;

    /* renamed from: f, reason: collision with root package name */
    private final x0.g[] f18630f;

    /* renamed from: g, reason: collision with root package name */
    private final x0.g[] f18631g;

    /* renamed from: h, reason: collision with root package name */
    private final ConditionVariable f18632h;

    /* renamed from: i, reason: collision with root package name */
    private final v f18633i;

    /* renamed from: j, reason: collision with root package name */
    private final ArrayDeque<i> f18634j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f18635k;

    /* renamed from: l, reason: collision with root package name */
    private final int f18636l;

    /* renamed from: m, reason: collision with root package name */
    private l f18637m;

    /* renamed from: n, reason: collision with root package name */
    private final j<t.b> f18638n;

    /* renamed from: o, reason: collision with root package name */
    private final j<t.e> f18639o;

    /* renamed from: p, reason: collision with root package name */
    private final d f18640p;

    /* renamed from: q, reason: collision with root package name */
    private u1 f18641q;

    /* renamed from: r, reason: collision with root package name */
    private t.c f18642r;

    /* renamed from: s, reason: collision with root package name */
    private f f18643s;

    /* renamed from: t, reason: collision with root package name */
    private f f18644t;

    /* renamed from: u, reason: collision with root package name */
    private AudioTrack f18645u;

    /* renamed from: v, reason: collision with root package name */
    private x0.e f18646v;

    /* renamed from: w, reason: collision with root package name */
    private i f18647w;

    /* renamed from: x, reason: collision with root package name */
    private i f18648x;

    /* renamed from: y, reason: collision with root package name */
    private t2 f18649y;

    /* renamed from: z, reason: collision with root package name */
    private ByteBuffer f18650z;

    class a extends Thread {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ AudioTrack f18651g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, AudioTrack audioTrack) {
            super(str);
            this.f18651g = audioTrack;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                this.f18651g.flush();
                this.f18651g.release();
            } finally {
                z.this.f18632h.open();
            }
        }
    }

    private static final class b {
        public static void a(AudioTrack audioTrack, u1 u1Var) {
            LogSessionId logSessionIdA = u1Var.a();
            if (logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            audioTrack.setLogSessionId(logSessionIdA);
        }
    }

    public interface c {
        t2 a(t2 t2Var);

        long b(long j8);

        long c();

        boolean d(boolean z8);

        x0.g[] e();
    }

    interface d {

        /* renamed from: a, reason: collision with root package name */
        public static final d f18653a = new a0.a().g();

        int a(int i8, int i9, int i10, int i11, int i12, double d8);
    }

    public static final class e {

        /* renamed from: b, reason: collision with root package name */
        private c f18655b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f18656c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f18657d;

        /* renamed from: a, reason: collision with root package name */
        private x0.f f18654a = x0.f.f18470c;

        /* renamed from: e, reason: collision with root package name */
        private int f18658e = 0;

        /* renamed from: f, reason: collision with root package name */
        d f18659f = d.f18653a;

        public z f() {
            if (this.f18655b == null) {
                this.f18655b = new g(new x0.g[0]);
            }
            return new z(this, null);
        }

        public e g(x0.f fVar) {
            p2.a.e(fVar);
            this.f18654a = fVar;
            return this;
        }

        public e h(boolean z8) {
            this.f18657d = z8;
            return this;
        }

        public e i(boolean z8) {
            this.f18656c = z8;
            return this;
        }

        public e j(int i8) {
            this.f18658e = i8;
            return this;
        }
    }

    private static final class f {

        /* renamed from: a, reason: collision with root package name */
        public final r1 f18660a;

        /* renamed from: b, reason: collision with root package name */
        public final int f18661b;

        /* renamed from: c, reason: collision with root package name */
        public final int f18662c;

        /* renamed from: d, reason: collision with root package name */
        public final int f18663d;

        /* renamed from: e, reason: collision with root package name */
        public final int f18664e;

        /* renamed from: f, reason: collision with root package name */
        public final int f18665f;

        /* renamed from: g, reason: collision with root package name */
        public final int f18666g;

        /* renamed from: h, reason: collision with root package name */
        public final int f18667h;

        /* renamed from: i, reason: collision with root package name */
        public final x0.g[] f18668i;

        public f(r1 r1Var, int i8, int i9, int i10, int i11, int i12, int i13, int i14, x0.g[] gVarArr) {
            this.f18660a = r1Var;
            this.f18661b = i8;
            this.f18662c = i9;
            this.f18663d = i10;
            this.f18664e = i11;
            this.f18665f = i12;
            this.f18666g = i13;
            this.f18667h = i14;
            this.f18668i = gVarArr;
        }

        private AudioTrack d(boolean z8, x0.e eVar, int i8) {
            int i9 = m0.f15859a;
            return i9 >= 29 ? f(z8, eVar, i8) : i9 >= 21 ? e(z8, eVar, i8) : g(eVar, i8);
        }

        private AudioTrack e(boolean z8, x0.e eVar, int i8) {
            return new AudioTrack(i(eVar, z8), z.L(this.f18664e, this.f18665f, this.f18666g), this.f18667h, 1, i8);
        }

        private AudioTrack f(boolean z8, x0.e eVar, int i8) {
            return new AudioTrack.Builder().setAudioAttributes(i(eVar, z8)).setAudioFormat(z.L(this.f18664e, this.f18665f, this.f18666g)).setTransferMode(1).setBufferSizeInBytes(this.f18667h).setSessionId(i8).setOffloadedPlayback(this.f18662c == 1).build();
        }

        private AudioTrack g(x0.e eVar, int i8) {
            int iF0 = m0.f0(eVar.f18446i);
            int i9 = this.f18664e;
            int i10 = this.f18665f;
            int i11 = this.f18666g;
            int i12 = this.f18667h;
            return i8 == 0 ? new AudioTrack(iF0, i9, i10, i11, i12, 1) : new AudioTrack(iF0, i9, i10, i11, i12, 1, i8);
        }

        private static AudioAttributes i(x0.e eVar, boolean z8) {
            return z8 ? j() : eVar.b().f18450a;
        }

        private static AudioAttributes j() {
            return new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
        }

        public AudioTrack a(boolean z8, x0.e eVar, int i8) throws t.b {
            try {
                AudioTrack audioTrackD = d(z8, eVar, i8);
                int state = audioTrackD.getState();
                if (state == 1) {
                    return audioTrackD;
                }
                try {
                    audioTrackD.release();
                } catch (Exception unused) {
                }
                throw new t.b(state, this.f18664e, this.f18665f, this.f18667h, this.f18660a, l(), null);
            } catch (IllegalArgumentException | UnsupportedOperationException e8) {
                throw new t.b(0, this.f18664e, this.f18665f, this.f18667h, this.f18660a, l(), e8);
            }
        }

        public boolean b(f fVar) {
            return fVar.f18662c == this.f18662c && fVar.f18666g == this.f18666g && fVar.f18664e == this.f18664e && fVar.f18665f == this.f18665f && fVar.f18663d == this.f18663d;
        }

        public f c(int i8) {
            return new f(this.f18660a, this.f18661b, this.f18662c, this.f18663d, this.f18664e, this.f18665f, this.f18666g, i8, this.f18668i);
        }

        public long h(long j8) {
            return (j8 * 1000000) / this.f18664e;
        }

        public long k(long j8) {
            return (j8 * 1000000) / this.f18660a.F;
        }

        public boolean l() {
            return this.f18662c == 1;
        }
    }

    public static class g implements c {

        /* renamed from: a, reason: collision with root package name */
        private final x0.g[] f18669a;

        /* renamed from: b, reason: collision with root package name */
        private final h0 f18670b;

        /* renamed from: c, reason: collision with root package name */
        private final j0 f18671c;

        public g(x0.g... gVarArr) {
            this(gVarArr, new h0(), new j0());
        }

        public g(x0.g[] gVarArr, h0 h0Var, j0 j0Var) {
            x0.g[] gVarArr2 = new x0.g[gVarArr.length + 2];
            this.f18669a = gVarArr2;
            System.arraycopy(gVarArr, 0, gVarArr2, 0, gVarArr.length);
            this.f18670b = h0Var;
            this.f18671c = j0Var;
            gVarArr2[gVarArr.length] = h0Var;
            gVarArr2[gVarArr.length + 1] = j0Var;
        }

        @Override // x0.z.c
        public t2 a(t2 t2Var) {
            this.f18671c.j(t2Var.f17662g);
            this.f18671c.i(t2Var.f17663h);
            return t2Var;
        }

        @Override // x0.z.c
        public long b(long j8) {
            return this.f18671c.h(j8);
        }

        @Override // x0.z.c
        public long c() {
            return this.f18670b.q();
        }

        @Override // x0.z.c
        public boolean d(boolean z8) {
            this.f18670b.w(z8);
            return z8;
        }

        @Override // x0.z.c
        public x0.g[] e() {
            return this.f18669a;
        }
    }

    public static final class h extends RuntimeException {
        private h(String str) {
            super(str);
        }

        /* synthetic */ h(String str, a aVar) {
            this(str);
        }
    }

    private static final class i {

        /* renamed from: a, reason: collision with root package name */
        public final t2 f18672a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f18673b;

        /* renamed from: c, reason: collision with root package name */
        public final long f18674c;

        /* renamed from: d, reason: collision with root package name */
        public final long f18675d;

        private i(t2 t2Var, boolean z8, long j8, long j9) {
            this.f18672a = t2Var;
            this.f18673b = z8;
            this.f18674c = j8;
            this.f18675d = j9;
        }

        /* synthetic */ i(t2 t2Var, boolean z8, long j8, long j9, a aVar) {
            this(t2Var, z8, j8, j9);
        }
    }

    private static final class j<T extends Exception> {

        /* renamed from: a, reason: collision with root package name */
        private final long f18676a;

        /* renamed from: b, reason: collision with root package name */
        private T f18677b;

        /* renamed from: c, reason: collision with root package name */
        private long f18678c;

        public j(long j8) {
            this.f18676a = j8;
        }

        public void a() {
            this.f18677b = null;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: T extends java.lang.Exception */
        public void b(T t8) throws Exception {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f18677b == null) {
                this.f18677b = t8;
                this.f18678c = this.f18676a + jElapsedRealtime;
            }
            if (jElapsedRealtime < this.f18678c) {
                return;
            }
            T t9 = this.f18677b;
            a();
            throw t9;
        }
    }

    private final class k implements v.a {
        private k() {
        }

        /* synthetic */ k(z zVar, a aVar) {
            this();
        }

        @Override // x0.v.a
        public void a(long j8) {
            if (z.this.f18642r != null) {
                z.this.f18642r.a(j8);
            }
        }

        @Override // x0.v.a
        public void b(int i8, long j8) {
            if (z.this.f18642r != null) {
                z.this.f18642r.e(i8, j8, SystemClock.elapsedRealtime() - z.this.Z);
            }
        }

        @Override // x0.v.a
        public void c(long j8) {
            p2.r.i("DefaultAudioSink", "Ignoring impossibly large audio latency: " + j8);
        }

        @Override // x0.v.a
        public void d(long j8, long j9, long j10, long j11) {
            String str = "Spurious audio timestamp (frame position mismatch): " + j8 + ", " + j9 + ", " + j10 + ", " + j11 + ", " + z.this.T() + ", " + z.this.U();
            if (z.f18622c0) {
                throw new h(str, null);
            }
            p2.r.i("DefaultAudioSink", str);
        }

        @Override // x0.v.a
        public void e(long j8, long j9, long j10, long j11) {
            String str = "Spurious audio timestamp (system clock mismatch): " + j8 + ", " + j9 + ", " + j10 + ", " + j11 + ", " + z.this.T() + ", " + z.this.U();
            if (z.f18622c0) {
                throw new h(str, null);
            }
            p2.r.i("DefaultAudioSink", str);
        }
    }

    private final class l {

        /* renamed from: a, reason: collision with root package name */
        private final Handler f18680a = new Handler();

        /* renamed from: b, reason: collision with root package name */
        private final AudioTrack.StreamEventCallback f18681b;

        class a extends AudioTrack.StreamEventCallback {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ z f18683a;

            a(z zVar) {
                this.f18683a = zVar;
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public void onDataRequest(AudioTrack audioTrack, int i8) {
                p2.a.f(audioTrack == z.this.f18645u);
                if (z.this.f18642r == null || !z.this.U) {
                    return;
                }
                z.this.f18642r.g();
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public void onTearDown(AudioTrack audioTrack) {
                p2.a.f(audioTrack == z.this.f18645u);
                if (z.this.f18642r == null || !z.this.U) {
                    return;
                }
                z.this.f18642r.g();
            }
        }

        public l() {
            this.f18681b = new a(z.this);
        }

        public void a(AudioTrack audioTrack) {
            Handler handler = this.f18680a;
            handler.getClass();
            audioTrack.registerStreamEventCallback(new n2.p(handler), this.f18681b);
        }

        public void b(AudioTrack audioTrack) {
            audioTrack.unregisterStreamEventCallback(this.f18681b);
            this.f18680a.removeCallbacksAndMessages(null);
        }
    }

    private z(e eVar) {
        this.f18623a = eVar.f18654a;
        c cVar = eVar.f18655b;
        this.f18625b = cVar;
        int i8 = m0.f15859a;
        this.f18627c = i8 >= 21 && eVar.f18656c;
        this.f18635k = i8 >= 23 && eVar.f18657d;
        this.f18636l = i8 >= 29 ? eVar.f18658e : 0;
        this.f18640p = eVar.f18659f;
        this.f18632h = new ConditionVariable(true);
        this.f18633i = new v(new k(this, null));
        y yVar = new y();
        this.f18628d = yVar;
        k0 k0Var = new k0();
        this.f18629e = k0Var;
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new g0(), yVar, k0Var);
        Collections.addAll(arrayList, cVar.e());
        this.f18630f = (x0.g[]) arrayList.toArray(new x0.g[0]);
        this.f18631g = new x0.g[]{new c0()};
        this.J = 1.0f;
        this.f18646v = x0.e.f18442m;
        this.W = 0;
        this.X = new w(0, 0.0f);
        t2 t2Var = t2.f17660j;
        this.f18648x = new i(t2Var, false, 0L, 0L, null);
        this.f18649y = t2Var;
        this.R = -1;
        this.K = new x0.g[0];
        this.L = new ByteBuffer[0];
        this.f18634j = new ArrayDeque<>();
        this.f18638n = new j<>(100L);
        this.f18639o = new j<>(100L);
    }

    /* synthetic */ z(e eVar, a aVar) {
        this(eVar);
    }

    private void E(long j8) {
        t2 t2VarA = k0() ? this.f18625b.a(M()) : t2.f17660j;
        boolean zD = k0() ? this.f18625b.d(R()) : false;
        this.f18634j.add(new i(t2VarA, zD, Math.max(0L, j8), this.f18644t.h(U()), null));
        j0();
        t.c cVar = this.f18642r;
        if (cVar != null) {
            cVar.b(zD);
        }
    }

    private long F(long j8) {
        while (!this.f18634j.isEmpty() && j8 >= this.f18634j.getFirst().f18675d) {
            this.f18648x = this.f18634j.remove();
        }
        i iVar = this.f18648x;
        long j9 = j8 - iVar.f18675d;
        if (iVar.f18672a.equals(t2.f17660j)) {
            return this.f18648x.f18674c + j9;
        }
        if (this.f18634j.isEmpty()) {
            return this.f18648x.f18674c + this.f18625b.b(j9);
        }
        i first = this.f18634j.getFirst();
        return first.f18674c - m0.Z(first.f18675d - j8, this.f18648x.f18672a.f17662g);
    }

    private long G(long j8) {
        return j8 + this.f18644t.h(this.f18625b.c());
    }

    private AudioTrack H(f fVar) throws t.b {
        try {
            return fVar.a(this.Y, this.f18646v, this.W);
        } catch (t.b e8) {
            t.c cVar = this.f18642r;
            if (cVar != null) {
                cVar.c(e8);
            }
            throw e8;
        }
    }

    private AudioTrack I() throws t.b {
        try {
            return H((f) p2.a.e(this.f18644t));
        } catch (t.b e8) {
            f fVar = this.f18644t;
            if (fVar.f18667h > 1000000) {
                f fVarC = fVar.c(1000000);
                try {
                    AudioTrack audioTrackH = H(fVarC);
                    this.f18644t = fVarC;
                    return audioTrackH;
                } catch (t.b unused) {
                    Z();
                    throw e8;
                }
            }
            Z();
            throw e8;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0029 -> B:5:0x0009). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean J() throws java.lang.Exception {
        /*
            r9 = this;
            int r0 = r9.R
            r1 = -1
            r2 = 1
            r3 = 0
            if (r0 != r1) goto Lb
            r9.R = r3
        L9:
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            int r4 = r9.R
            x0.g[] r5 = r9.K
            int r6 = r5.length
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r6) goto L2f
            r4 = r5[r4]
            if (r0 == 0) goto L1f
            r4.f()
        L1f:
            r9.b0(r7)
            boolean r0 = r4.d()
            if (r0 != 0) goto L29
            return r3
        L29:
            int r0 = r9.R
            int r0 = r0 + r2
            r9.R = r0
            goto L9
        L2f:
            java.nio.ByteBuffer r0 = r9.O
            if (r0 == 0) goto L3b
            r9.n0(r0, r7)
            java.nio.ByteBuffer r0 = r9.O
            if (r0 == 0) goto L3b
            return r3
        L3b:
            r9.R = r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: x0.z.J():boolean");
    }

    private void K() {
        int i8 = 0;
        while (true) {
            x0.g[] gVarArr = this.K;
            if (i8 >= gVarArr.length) {
                return;
            }
            x0.g gVar = gVarArr[i8];
            gVar.flush();
            this.L[i8] = gVar.a();
            i8++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static AudioFormat L(int i8, int i9, int i10) {
        return new AudioFormat.Builder().setSampleRate(i8).setChannelMask(i9).setEncoding(i10).build();
    }

    private t2 M() {
        return P().f18672a;
    }

    private static int N(int i8, int i9, int i10) {
        int minBufferSize = AudioTrack.getMinBufferSize(i8, i9, i10);
        p2.a.f(minBufferSize != -2);
        return minBufferSize;
    }

    private static int O(int i8, ByteBuffer byteBuffer) {
        switch (i8) {
            case 5:
            case 6:
            case 18:
                return x0.b.d(byteBuffer);
            case 7:
            case 8:
                return b0.e(byteBuffer);
            case 9:
                int iM = e0.m(m0.I(byteBuffer, byteBuffer.position()));
                if (iM != -1) {
                    return iM;
                }
                throw new IllegalArgumentException();
            case 10:
                return 1024;
            case 11:
            case 12:
                return 2048;
            case 13:
            default:
                throw new IllegalStateException("Unexpected audio encoding: " + i8);
            case 14:
                int iA = x0.b.a(byteBuffer);
                if (iA == -1) {
                    return 0;
                }
                return x0.b.h(byteBuffer, iA) * 16;
            case 15:
                return 512;
            case 16:
                return 1024;
            case 17:
                return x0.c.c(byteBuffer);
        }
    }

    private i P() {
        i iVar = this.f18647w;
        return iVar != null ? iVar : !this.f18634j.isEmpty() ? this.f18634j.getLast() : this.f18648x;
    }

    @SuppressLint({"InlinedApi"})
    private int Q(AudioFormat audioFormat, AudioAttributes audioAttributes) {
        int i8 = m0.f15859a;
        if (i8 >= 31) {
            return AudioManager.getPlaybackOffloadSupport(audioFormat, audioAttributes);
        }
        if (AudioManager.isOffloadedPlaybackSupported(audioFormat, audioAttributes)) {
            return (i8 == 30 && m0.f15862d.startsWith("Pixel")) ? 2 : 1;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long T() {
        return this.f18644t.f18662c == 0 ? this.B / r0.f18661b : this.C;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long U() {
        return this.f18644t.f18662c == 0 ? this.D / r0.f18663d : this.E;
    }

    private void V() throws t.b {
        u1 u1Var;
        this.f18632h.block();
        AudioTrack audioTrackI = I();
        this.f18645u = audioTrackI;
        if (Y(audioTrackI)) {
            c0(this.f18645u);
            if (this.f18636l != 3) {
                AudioTrack audioTrack = this.f18645u;
                r1 r1Var = this.f18644t.f18660a;
                audioTrack.setOffloadDelayPadding(r1Var.H, r1Var.I);
            }
        }
        if (m0.f15859a >= 31 && (u1Var = this.f18641q) != null) {
            b.a(this.f18645u, u1Var);
        }
        this.W = this.f18645u.getAudioSessionId();
        v vVar = this.f18633i;
        AudioTrack audioTrack2 = this.f18645u;
        f fVar = this.f18644t;
        vVar.s(audioTrack2, fVar.f18662c == 2, fVar.f18666g, fVar.f18663d, fVar.f18667h);
        g0();
        int i8 = this.X.f18611a;
        if (i8 != 0) {
            this.f18645u.attachAuxEffect(i8);
            this.f18645u.setAuxEffectSendLevel(this.X.f18612b);
        }
        this.H = true;
    }

    private static boolean W(int i8) {
        return (m0.f15859a >= 24 && i8 == -6) || i8 == -32;
    }

    private boolean X() {
        return this.f18645u != null;
    }

    private static boolean Y(AudioTrack audioTrack) {
        return m0.f15859a >= 29 && audioTrack.isOffloadedPlayback();
    }

    private void Z() {
        if (this.f18644t.l()) {
            this.f18624a0 = true;
        }
    }

    private void a0() throws IllegalStateException {
        if (this.T) {
            return;
        }
        this.T = true;
        this.f18633i.g(U());
        this.f18645u.stop();
        this.A = 0;
    }

    private void b0(long j8) throws Exception {
        ByteBuffer byteBuffer;
        int length = this.K.length;
        int i8 = length;
        while (i8 >= 0) {
            if (i8 > 0) {
                byteBuffer = this.L[i8 - 1];
            } else {
                byteBuffer = this.M;
                if (byteBuffer == null) {
                    byteBuffer = x0.g.f18476a;
                }
            }
            if (i8 == length) {
                n0(byteBuffer, j8);
            } else {
                x0.g gVar = this.K[i8];
                if (i8 > this.R) {
                    gVar.e(byteBuffer);
                }
                ByteBuffer byteBufferA = gVar.a();
                this.L[i8] = byteBufferA;
                if (byteBufferA.hasRemaining()) {
                    i8++;
                }
            }
            if (byteBuffer.hasRemaining()) {
                return;
            } else {
                i8--;
            }
        }
    }

    private void c0(AudioTrack audioTrack) {
        if (this.f18637m == null) {
            this.f18637m = new l();
        }
        this.f18637m.a(audioTrack);
    }

    private void d0() {
        this.B = 0L;
        this.C = 0L;
        this.D = 0L;
        this.E = 0L;
        this.f18626b0 = false;
        this.F = 0;
        this.f18648x = new i(M(), R(), 0L, 0L, null);
        this.I = 0L;
        this.f18647w = null;
        this.f18634j.clear();
        this.M = null;
        this.N = 0;
        this.O = null;
        this.T = false;
        this.S = false;
        this.R = -1;
        this.f18650z = null;
        this.A = 0;
        this.f18629e.o();
        K();
    }

    private void e0(t2 t2Var, boolean z8) {
        i iVarP = P();
        if (t2Var.equals(iVarP.f18672a) && z8 == iVarP.f18673b) {
            return;
        }
        i iVar = new i(t2Var, z8, -9223372036854775807L, -9223372036854775807L, null);
        if (X()) {
            this.f18647w = iVar;
        } else {
            this.f18648x = iVar;
        }
    }

    private void f0(t2 t2Var) {
        if (X()) {
            try {
                this.f18645u.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(t2Var.f17662g).setPitch(t2Var.f17663h).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e8) {
                p2.r.j("DefaultAudioSink", "Failed to set playback params", e8);
            }
            t2Var = new t2(this.f18645u.getPlaybackParams().getSpeed(), this.f18645u.getPlaybackParams().getPitch());
            this.f18633i.t(t2Var.f17662g);
        }
        this.f18649y = t2Var;
    }

    private void g0() {
        if (X()) {
            if (m0.f15859a >= 21) {
                h0(this.f18645u, this.J);
            } else {
                i0(this.f18645u, this.J);
            }
        }
    }

    private static void h0(AudioTrack audioTrack, float f8) {
        audioTrack.setVolume(f8);
    }

    private static void i0(AudioTrack audioTrack, float f8) {
        audioTrack.setStereoVolume(f8, f8);
    }

    private void j0() {
        x0.g[] gVarArr = this.f18644t.f18668i;
        ArrayList arrayList = new ArrayList();
        for (x0.g gVar : gVarArr) {
            if (gVar.b()) {
                arrayList.add(gVar);
            } else {
                gVar.flush();
            }
        }
        int size = arrayList.size();
        this.K = (x0.g[]) arrayList.toArray(new x0.g[size]);
        this.L = new ByteBuffer[size];
        K();
    }

    private boolean k0() {
        return (this.Y || !"audio/raw".equals(this.f18644t.f18660a.f17538r) || l0(this.f18644t.f18660a.G)) ? false : true;
    }

    private boolean l0(int i8) {
        return this.f18627c && m0.s0(i8);
    }

    private boolean m0(r1 r1Var, x0.e eVar) {
        int iF;
        int iG;
        int iQ;
        if (m0.f15859a < 29 || this.f18636l == 0 || (iF = p2.v.f((String) p2.a.e(r1Var.f17538r), r1Var.f17535o)) == 0 || (iG = m0.G(r1Var.E)) == 0 || (iQ = Q(L(r1Var.F, iG, iF), eVar.b().f18450a)) == 0) {
            return false;
        }
        if (iQ == 1) {
            return ((r1Var.H != 0 || r1Var.I != 0) && (this.f18636l == 1)) ? false : true;
        }
        if (iQ == 2) {
            return true;
        }
        throw new IllegalStateException();
    }

    private void n0(ByteBuffer byteBuffer, long j8) throws Exception {
        int iO0;
        t.c cVar;
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer2 = this.O;
            if (byteBuffer2 != null) {
                p2.a.a(byteBuffer2 == byteBuffer);
            } else {
                this.O = byteBuffer;
                if (m0.f15859a < 21) {
                    int iRemaining = byteBuffer.remaining();
                    byte[] bArr = this.P;
                    if (bArr == null || bArr.length < iRemaining) {
                        this.P = new byte[iRemaining];
                    }
                    int iPosition = byteBuffer.position();
                    byteBuffer.get(this.P, 0, iRemaining);
                    byteBuffer.position(iPosition);
                    this.Q = 0;
                }
            }
            int iRemaining2 = byteBuffer.remaining();
            if (m0.f15859a < 21) {
                int iC = this.f18633i.c(this.D);
                if (iC > 0) {
                    iO0 = this.f18645u.write(this.P, this.Q, Math.min(iRemaining2, iC));
                    if (iO0 > 0) {
                        this.Q += iO0;
                        byteBuffer.position(byteBuffer.position() + iO0);
                    }
                } else {
                    iO0 = 0;
                }
            } else if (this.Y) {
                p2.a.f(j8 != -9223372036854775807L);
                iO0 = p0(this.f18645u, byteBuffer, iRemaining2, j8);
            } else {
                iO0 = o0(this.f18645u, byteBuffer, iRemaining2);
            }
            this.Z = SystemClock.elapsedRealtime();
            if (iO0 < 0) {
                boolean zW = W(iO0);
                if (zW) {
                    Z();
                }
                t.e eVar = new t.e(iO0, this.f18644t.f18660a, zW);
                t.c cVar2 = this.f18642r;
                if (cVar2 != null) {
                    cVar2.c(eVar);
                }
                if (eVar.f18572h) {
                    throw eVar;
                }
                this.f18639o.b(eVar);
                return;
            }
            this.f18639o.a();
            if (Y(this.f18645u)) {
                if (this.E > 0) {
                    this.f18626b0 = false;
                }
                if (this.U && (cVar = this.f18642r) != null && iO0 < iRemaining2 && !this.f18626b0) {
                    cVar.d();
                }
            }
            int i8 = this.f18644t.f18662c;
            if (i8 == 0) {
                this.D += iO0;
            }
            if (iO0 == iRemaining2) {
                if (i8 != 0) {
                    p2.a.f(byteBuffer == this.M);
                    this.E += this.F * this.N;
                }
                this.O = null;
            }
        }
    }

    private static int o0(AudioTrack audioTrack, ByteBuffer byteBuffer, int i8) {
        return audioTrack.write(byteBuffer, i8, 1);
    }

    private int p0(AudioTrack audioTrack, ByteBuffer byteBuffer, int i8, long j8) {
        if (m0.f15859a >= 26) {
            return audioTrack.write(byteBuffer, i8, 1, j8 * 1000);
        }
        if (this.f18650z == null) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
            this.f18650z = byteBufferAllocate;
            byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
            this.f18650z.putInt(1431633921);
        }
        if (this.A == 0) {
            this.f18650z.putInt(4, i8);
            this.f18650z.putLong(8, j8 * 1000);
            this.f18650z.position(0);
            this.A = i8;
        }
        int iRemaining = this.f18650z.remaining();
        if (iRemaining > 0) {
            int iWrite = audioTrack.write(this.f18650z, iRemaining, 1);
            if (iWrite < 0) {
                this.A = 0;
                return iWrite;
            }
            if (iWrite < iRemaining) {
                return 0;
            }
        }
        int iO0 = o0(audioTrack, byteBuffer, i8);
        if (iO0 < 0) {
            this.A = 0;
            return iO0;
        }
        this.A -= iO0;
        return iO0;
    }

    public boolean R() {
        return P().f18673b;
    }

    @Override // x0.t
    public void S() throws IllegalStateException {
        this.U = true;
        if (X()) {
            this.f18633i.u();
            this.f18645u.play();
        }
    }

    @Override // x0.t
    public boolean a(r1 r1Var) {
        return o(r1Var) != 0;
    }

    @Override // x0.t
    public void b(t2 t2Var) {
        t2 t2Var2 = new t2(m0.p(t2Var.f17662g, 0.1f, 8.0f), m0.p(t2Var.f17663h, 0.1f, 8.0f));
        if (!this.f18635k || m0.f15859a < 23) {
            e0(t2Var2, R());
        } else {
            f0(t2Var2);
        }
    }

    @Override // x0.t
    public void c() throws IllegalStateException {
        flush();
        for (x0.g gVar : this.f18630f) {
            gVar.c();
        }
        for (x0.g gVar2 : this.f18631g) {
            gVar2.c();
        }
        this.U = false;
        this.f18624a0 = false;
    }

    @Override // x0.t
    public boolean d() {
        return !X() || (this.S && !h());
    }

    @Override // x0.t
    public void e(float f8) {
        if (this.J != f8) {
            this.J = f8;
            g0();
        }
    }

    @Override // x0.t
    public void f() throws IllegalStateException, t.e {
        if (!this.S && X() && J()) {
            a0();
            this.S = true;
        }
    }

    @Override // x0.t
    public void flush() throws IllegalStateException {
        if (X()) {
            d0();
            if (this.f18633i.i()) {
                this.f18645u.pause();
            }
            if (Y(this.f18645u)) {
                ((l) p2.a.e(this.f18637m)).b(this.f18645u);
            }
            AudioTrack audioTrack = this.f18645u;
            this.f18645u = null;
            if (m0.f15859a < 21 && !this.V) {
                this.W = 0;
            }
            f fVar = this.f18643s;
            if (fVar != null) {
                this.f18644t = fVar;
                this.f18643s = null;
            }
            this.f18633i.q();
            this.f18632h.close();
            new a("ExoPlayer:AudioTrackReleaseThread", audioTrack).start();
        }
        this.f18639o.a();
        this.f18638n.a();
    }

    @Override // x0.t
    public t2 g() {
        return this.f18635k ? this.f18649y : M();
    }

    @Override // x0.t
    public boolean h() {
        return X() && this.f18633i.h(U());
    }

    @Override // x0.t
    public void i(int i8) throws IllegalStateException {
        if (this.W != i8) {
            this.W = i8;
            this.V = i8 != 0;
            flush();
        }
    }

    @Override // x0.t
    public void j(t.c cVar) {
        this.f18642r = cVar;
    }

    @Override // x0.t
    public long k(boolean z8) {
        if (!X() || this.H) {
            return Long.MIN_VALUE;
        }
        return G(F(Math.min(this.f18633i.d(z8), this.f18644t.h(U()))));
    }

    @Override // x0.t
    public void l() throws IllegalStateException {
        if (this.Y) {
            this.Y = false;
            flush();
        }
    }

    @Override // x0.t
    public void m(x0.e eVar) throws IllegalStateException {
        if (this.f18646v.equals(eVar)) {
            return;
        }
        this.f18646v = eVar;
        if (this.Y) {
            return;
        }
        flush();
    }

    @Override // x0.t
    public void n() {
        this.G = true;
    }

    @Override // x0.t
    public int o(r1 r1Var) {
        if (!"audio/raw".equals(r1Var.f17538r)) {
            return ((this.f18624a0 || !m0(r1Var, this.f18646v)) && !this.f18623a.h(r1Var)) ? 0 : 2;
        }
        if (m0.t0(r1Var.G)) {
            int i8 = r1Var.G;
            return (i8 == 2 || (this.f18627c && i8 == 4)) ? 2 : 1;
        }
        p2.r.i("DefaultAudioSink", "Invalid PCM encoding: " + r1Var.G);
        return 0;
    }

    @Override // x0.t
    public void p(u1 u1Var) {
        this.f18641q = u1Var;
    }

    @Override // x0.t
    public void pause() throws IllegalStateException {
        this.U = false;
        if (X() && this.f18633i.p()) {
            this.f18645u.pause();
        }
    }

    @Override // x0.t
    public void q() throws IllegalStateException {
        p2.a.f(m0.f15859a >= 21);
        p2.a.f(this.V);
        if (this.Y) {
            return;
        }
        this.Y = true;
        flush();
    }

    @Override // x0.t
    public void r(w wVar) {
        if (this.X.equals(wVar)) {
            return;
        }
        int i8 = wVar.f18611a;
        float f8 = wVar.f18612b;
        AudioTrack audioTrack = this.f18645u;
        if (audioTrack != null) {
            if (this.X.f18611a != i8) {
                audioTrack.attachAuxEffect(i8);
            }
            if (i8 != 0) {
                this.f18645u.setAuxEffectSendLevel(f8);
            }
        }
        this.X = wVar;
    }

    @Override // x0.t
    public boolean s(ByteBuffer byteBuffer, long j8, int i8) throws Exception {
        ByteBuffer byteBuffer2 = this.M;
        p2.a.a(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.f18643s != null) {
            if (!J()) {
                return false;
            }
            if (this.f18643s.b(this.f18644t)) {
                this.f18644t = this.f18643s;
                this.f18643s = null;
                if (Y(this.f18645u) && this.f18636l != 3) {
                    if (this.f18645u.getPlayState() == 3) {
                        this.f18645u.setOffloadEndOfStream();
                    }
                    AudioTrack audioTrack = this.f18645u;
                    r1 r1Var = this.f18644t.f18660a;
                    audioTrack.setOffloadDelayPadding(r1Var.H, r1Var.I);
                    this.f18626b0 = true;
                }
            } else {
                a0();
                if (h()) {
                    return false;
                }
                flush();
            }
            E(j8);
        }
        if (!X()) {
            try {
                V();
            } catch (t.b e8) {
                if (e8.f18567h) {
                    throw e8;
                }
                this.f18638n.b(e8);
                return false;
            }
        }
        this.f18638n.a();
        if (this.H) {
            this.I = Math.max(0L, j8);
            this.G = false;
            this.H = false;
            if (this.f18635k && m0.f15859a >= 23) {
                f0(this.f18649y);
            }
            E(j8);
            if (this.U) {
                S();
            }
        }
        if (!this.f18633i.k(U())) {
            return false;
        }
        if (this.M == null) {
            p2.a.a(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            f fVar = this.f18644t;
            if (fVar.f18662c != 0 && this.F == 0) {
                int iO = O(fVar.f18666g, byteBuffer);
                this.F = iO;
                if (iO == 0) {
                    return true;
                }
            }
            if (this.f18647w != null) {
                if (!J()) {
                    return false;
                }
                E(j8);
                this.f18647w = null;
            }
            long jK = this.I + this.f18644t.k(T() - this.f18629e.n());
            if (!this.G && Math.abs(jK - j8) > 200000) {
                this.f18642r.c(new t.d(j8, jK));
                this.G = true;
            }
            if (this.G) {
                if (!J()) {
                    return false;
                }
                long j9 = j8 - jK;
                this.I += j9;
                this.G = false;
                E(j8);
                t.c cVar = this.f18642r;
                if (cVar != null && j9 != 0) {
                    cVar.f();
                }
            }
            if (this.f18644t.f18662c == 0) {
                this.B += byteBuffer.remaining();
            } else {
                this.C += this.F * i8;
            }
            this.M = byteBuffer;
            this.N = i8;
        }
        b0(j8);
        if (!this.M.hasRemaining()) {
            this.M = null;
            this.N = 0;
            return true;
        }
        if (!this.f18633i.j(U())) {
            return false;
        }
        p2.r.i("DefaultAudioSink", "Resetting stalled audio track");
        flush();
        return true;
    }

    @Override // x0.t
    public void t(r1 r1Var, int i8, int[] iArr) throws t.a {
        x0.g[] gVarArr;
        int i9;
        int iIntValue;
        int iF;
        int iD0;
        int i10;
        int iD02;
        int i11;
        int iA;
        int[] iArr2;
        if ("audio/raw".equals(r1Var.f17538r)) {
            p2.a.a(m0.t0(r1Var.G));
            iD0 = m0.d0(r1Var.G, r1Var.E);
            x0.g[] gVarArr2 = l0(r1Var.G) ? this.f18631g : this.f18630f;
            this.f18629e.p(r1Var.H, r1Var.I);
            if (m0.f15859a < 21 && r1Var.E == 8 && iArr == null) {
                iArr2 = new int[6];
                for (int i12 = 0; i12 < 6; i12++) {
                    iArr2[i12] = i12;
                }
            } else {
                iArr2 = iArr;
            }
            this.f18628d.n(iArr2);
            g.a aVar = new g.a(r1Var.F, r1Var.E, r1Var.G);
            for (x0.g gVar : gVarArr2) {
                try {
                    g.a aVarG = gVar.g(aVar);
                    if (gVar.b()) {
                        aVar = aVarG;
                    }
                } catch (g.b e8) {
                    throw new t.a(e8, r1Var);
                }
            }
            int i13 = aVar.f18480c;
            int i14 = aVar.f18478a;
            int iG = m0.G(aVar.f18479b);
            gVarArr = gVarArr2;
            iD02 = m0.d0(i13, aVar.f18479b);
            iF = i13;
            i9 = i14;
            iIntValue = iG;
            i10 = 0;
        } else {
            x0.g[] gVarArr3 = new x0.g[0];
            int i15 = r1Var.F;
            if (m0(r1Var, this.f18646v)) {
                gVarArr = gVarArr3;
                i9 = i15;
                iF = p2.v.f((String) p2.a.e(r1Var.f17538r), r1Var.f17535o);
                iIntValue = m0.G(r1Var.E);
                iD0 = -1;
                i10 = 1;
            } else {
                Pair<Integer, Integer> pairF = this.f18623a.f(r1Var);
                if (pairF == null) {
                    throw new t.a("Unable to configure passthrough for: " + r1Var, r1Var);
                }
                int iIntValue2 = ((Integer) pairF.first).intValue();
                gVarArr = gVarArr3;
                i9 = i15;
                iIntValue = ((Integer) pairF.second).intValue();
                iF = iIntValue2;
                iD0 = -1;
                i10 = 2;
            }
            iD02 = -1;
        }
        if (i8 != 0) {
            iA = i8;
            i11 = iF;
        } else {
            i11 = iF;
            iA = this.f18640p.a(N(i9, iIntValue, iF), iF, i10, iD02, i9, this.f18635k ? 8.0d : 1.0d);
        }
        if (i11 == 0) {
            throw new t.a("Invalid output encoding (mode=" + i10 + ") for: " + r1Var, r1Var);
        }
        if (iIntValue == 0) {
            throw new t.a("Invalid output channel config (mode=" + i10 + ") for: " + r1Var, r1Var);
        }
        this.f18624a0 = false;
        f fVar = new f(r1Var, iD0, i10, iD02, i9, iIntValue, i11, iA, gVarArr);
        if (X()) {
            this.f18643s = fVar;
        } else {
            this.f18644t = fVar;
        }
    }

    @Override // x0.t
    public void u() throws IllegalStateException {
        if (m0.f15859a < 25) {
            flush();
            return;
        }
        this.f18639o.a();
        this.f18638n.a();
        if (X()) {
            d0();
            if (this.f18633i.i()) {
                this.f18645u.pause();
            }
            this.f18645u.flush();
            this.f18633i.q();
            v vVar = this.f18633i;
            AudioTrack audioTrack = this.f18645u;
            f fVar = this.f18644t;
            vVar.s(audioTrack, fVar.f18662c == 2, fVar.f18666g, fVar.f18663d, fVar.f18667h);
            this.H = true;
        }
    }

    @Override // x0.t
    public void v(boolean z8) {
        e0(M(), z8);
    }
}
