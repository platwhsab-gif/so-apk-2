package w0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.e;
import com.google.android.exoplayer2.drm.j;
import com.google.android.exoplayer2.metadata.Metadata;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import m1.o;
import o2.r0;
import o2.z;
import u1.x;
import v0.e2;
import v0.m2;
import v0.q2;
import v0.r3;
import v0.t2;
import v0.u2;
import v0.w3;
import v0.z1;
import w0.c;
import w0.t1;
import x0.t;

/* loaded from: classes.dex */
public final class s1 implements c, t1.a {
    private boolean A;

    /* renamed from: a, reason: collision with root package name */
    private final Context f18166a;

    /* renamed from: b, reason: collision with root package name */
    private final t1 f18167b;

    /* renamed from: c, reason: collision with root package name */
    private final PlaybackSession f18168c;

    /* renamed from: i, reason: collision with root package name */
    private String f18174i;

    /* renamed from: j, reason: collision with root package name */
    private PlaybackMetrics.Builder f18175j;

    /* renamed from: k, reason: collision with root package name */
    private int f18176k;

    /* renamed from: n, reason: collision with root package name */
    private q2 f18179n;

    /* renamed from: o, reason: collision with root package name */
    private b f18180o;

    /* renamed from: p, reason: collision with root package name */
    private b f18181p;

    /* renamed from: q, reason: collision with root package name */
    private b f18182q;

    /* renamed from: r, reason: collision with root package name */
    private v0.r1 f18183r;

    /* renamed from: s, reason: collision with root package name */
    private v0.r1 f18184s;

    /* renamed from: t, reason: collision with root package name */
    private v0.r1 f18185t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f18186u;

    /* renamed from: v, reason: collision with root package name */
    private int f18187v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f18188w;

    /* renamed from: x, reason: collision with root package name */
    private int f18189x;

    /* renamed from: y, reason: collision with root package name */
    private int f18190y;

    /* renamed from: z, reason: collision with root package name */
    private int f18191z;

    /* renamed from: e, reason: collision with root package name */
    private final r3.d f18170e = new r3.d();

    /* renamed from: f, reason: collision with root package name */
    private final r3.b f18171f = new r3.b();

    /* renamed from: h, reason: collision with root package name */
    private final HashMap<String, Long> f18173h = new HashMap<>();

    /* renamed from: g, reason: collision with root package name */
    private final HashMap<String, Long> f18172g = new HashMap<>();

    /* renamed from: d, reason: collision with root package name */
    private final long f18169d = SystemClock.elapsedRealtime();

    /* renamed from: l, reason: collision with root package name */
    private int f18177l = 0;

    /* renamed from: m, reason: collision with root package name */
    private int f18178m = 0;

    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f18192a;

        /* renamed from: b, reason: collision with root package name */
        public final int f18193b;

        public a(int i8, int i9) {
            this.f18192a = i8;
            this.f18193b = i9;
        }
    }

    private static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final v0.r1 f18194a;

        /* renamed from: b, reason: collision with root package name */
        public final int f18195b;

        /* renamed from: c, reason: collision with root package name */
        public final String f18196c;

        public b(v0.r1 r1Var, int i8, String str) {
            this.f18194a = r1Var;
            this.f18195b = i8;
            this.f18196c = str;
        }
    }

    private s1(Context context, PlaybackSession playbackSession) {
        this.f18166a = context.getApplicationContext();
        this.f18168c = playbackSession;
        r1 r1Var = new r1();
        this.f18167b = r1Var;
        r1Var.d(this);
    }

    private boolean A0(b bVar) {
        return bVar != null && bVar.f18196c.equals(this.f18167b.a());
    }

    public static s1 B0(Context context) {
        MediaMetricsManager mediaMetricsManager = (MediaMetricsManager) context.getSystemService("media_metrics");
        if (mediaMetricsManager == null) {
            return null;
        }
        return new s1(context, mediaMetricsManager.createPlaybackSession());
    }

    private void C0() {
        PlaybackMetrics.Builder builder = this.f18175j;
        if (builder != null && this.A) {
            builder.setAudioUnderrunCount(this.f18191z);
            this.f18175j.setVideoFramesDropped(this.f18189x);
            this.f18175j.setVideoFramesPlayed(this.f18190y);
            Long l8 = this.f18172g.get(this.f18174i);
            this.f18175j.setNetworkTransferDurationMillis(l8 == null ? 0L : l8.longValue());
            Long l9 = this.f18173h.get(this.f18174i);
            this.f18175j.setNetworkBytesRead(l9 == null ? 0L : l9.longValue());
            this.f18175j.setStreamSource((l9 == null || l9.longValue() <= 0) ? 0 : 1);
            this.f18168c.reportPlaybackMetrics(this.f18175j.build());
        }
        this.f18175j = null;
        this.f18174i = null;
        this.f18191z = 0;
        this.f18189x = 0;
        this.f18190y = 0;
        this.f18183r = null;
        this.f18184s = null;
        this.f18185t = null;
        this.A = false;
    }

    @SuppressLint({"SwitchIntDef"})
    private static int D0(int i8) {
        switch (p2.m0.U(i8)) {
            case 6002:
                return 24;
            case 6003:
                return 28;
            case 6004:
                return 25;
            case 6005:
                return 26;
            default:
                return 27;
        }
    }

    private static DrmInitData E0(com.google.common.collect.q<w3.a> qVar) {
        DrmInitData drmInitData;
        com.google.common.collect.s0<w3.a> it = qVar.iterator();
        while (it.hasNext()) {
            w3.a next = it.next();
            for (int i8 = 0; i8 < next.f17705g; i8++) {
                if (next.e(i8) && (drmInitData = next.b(i8).f17541u) != null) {
                    return drmInitData;
                }
            }
        }
        return null;
    }

    private static int F0(DrmInitData drmInitData) {
        for (int i8 = 0; i8 < drmInitData.f4430j; i8++) {
            UUID uuid = drmInitData.e(i8).f4432h;
            if (uuid.equals(v0.j.f17323d)) {
                return 3;
            }
            if (uuid.equals(v0.j.f17324e)) {
                return 2;
            }
            if (uuid.equals(v0.j.f17322c)) {
                return 6;
            }
        }
        return 1;
    }

    private static a G0(q2 q2Var, Context context, boolean z8) {
        int i8;
        boolean z9;
        if (q2Var.f17515g == 1001) {
            return new a(20, 0);
        }
        if (q2Var instanceof v0.r) {
            v0.r rVar = (v0.r) q2Var;
            z9 = rVar.f17519j == 1;
            i8 = rVar.f17523n;
        } else {
            i8 = 0;
            z9 = false;
        }
        Throwable th = (Throwable) p2.a.e(q2Var.getCause());
        if (!(th instanceof IOException)) {
            if (z9 && (i8 == 0 || i8 == 1)) {
                return new a(35, 0);
            }
            if (z9 && i8 == 3) {
                return new a(15, 0);
            }
            if (z9 && i8 == 2) {
                return new a(23, 0);
            }
            if (th instanceof o.b) {
                return new a(13, p2.m0.V(((o.b) th).f14597j));
            }
            if (th instanceof m1.m) {
                return new a(14, p2.m0.V(((m1.m) th).f14549h));
            }
            if (th instanceof OutOfMemoryError) {
                return new a(14, 0);
            }
            if (th instanceof t.b) {
                return new a(17, ((t.b) th).f18566g);
            }
            if (th instanceof t.e) {
                return new a(18, ((t.e) th).f18571g);
            }
            if (p2.m0.f15859a < 16 || !(th instanceof MediaCodec.CryptoException)) {
                return new a(22, 0);
            }
            int errorCode = ((MediaCodec.CryptoException) th).getErrorCode();
            return new a(D0(errorCode), errorCode);
        }
        if (th instanceof o2.d0) {
            return new a(5, ((o2.d0) th).f15152j);
        }
        if ((th instanceof o2.c0) || (th instanceof m2)) {
            return new a(z8 ? 10 : 11, 0);
        }
        if ((th instanceof o2.b0) || (th instanceof r0.a)) {
            if (p2.y.d(context).f() == 1) {
                return new a(3, 0);
            }
            Throwable cause = th.getCause();
            return cause instanceof UnknownHostException ? new a(6, 0) : cause instanceof SocketTimeoutException ? new a(7, 0) : ((th instanceof o2.b0) && ((o2.b0) th).f15145i == 1) ? new a(4, 0) : new a(8, 0);
        }
        if (q2Var.f17515g == 1002) {
            return new a(21, 0);
        }
        if (!(th instanceof j.a)) {
            if (!(th instanceof z.b) || !(th.getCause() instanceof FileNotFoundException)) {
                return new a(9, 0);
            }
            Throwable cause2 = ((Throwable) p2.a.e(th.getCause())).getCause();
            return (p2.m0.f15859a >= 21 && (cause2 instanceof ErrnoException) && ((ErrnoException) cause2).errno == OsConstants.EACCES) ? new a(32, 0) : new a(31, 0);
        }
        Throwable th2 = (Throwable) p2.a.e(th.getCause());
        int i9 = p2.m0.f15859a;
        if (i9 < 21 || !(th2 instanceof MediaDrm.MediaDrmStateException)) {
            return (i9 < 23 || !(th2 instanceof MediaDrmResetException)) ? (i9 < 18 || !(th2 instanceof NotProvisionedException)) ? (i9 < 18 || !(th2 instanceof DeniedByServerException)) ? th2 instanceof z0.v ? new a(23, 0) : th2 instanceof e.C0071e ? new a(28, 0) : new a(30, 0) : new a(29, 0) : new a(24, 0) : new a(27, 0);
        }
        int iV = p2.m0.V(((MediaDrm.MediaDrmStateException) th2).getDiagnosticInfo());
        return new a(D0(iV), iV);
    }

    private static Pair<String, String> H0(String str) {
        String[] strArrQ0 = p2.m0.Q0(str, "-");
        return Pair.create(strArrQ0[0], strArrQ0.length >= 2 ? strArrQ0[1] : null);
    }

    private static int J0(Context context) {
        switch (p2.y.d(context).f()) {
            case 0:
                return 0;
            case 1:
                return 9;
            case 2:
                return 2;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
            case 8:
            default:
                return 1;
            case 7:
                return 3;
            case 9:
                return 8;
            case 10:
                return 7;
        }
    }

    private static int K0(z1 z1Var) {
        z1.h hVar = z1Var.f17744h;
        if (hVar == null) {
            return 0;
        }
        int iP0 = p2.m0.p0(hVar.f17808a, hVar.f17809b);
        if (iP0 == 0) {
            return 3;
        }
        if (iP0 != 1) {
            return iP0 != 2 ? 1 : 4;
        }
        return 5;
    }

    private static int L0(int i8) {
        if (i8 == 1) {
            return 2;
        }
        if (i8 != 2) {
            return i8 != 3 ? 1 : 4;
        }
        return 3;
    }

    private void M0(c.b bVar) {
        for (int i8 = 0; i8 < bVar.d(); i8++) {
            int iB = bVar.b(i8);
            c.a aVarC = bVar.c(iB);
            if (iB == 0) {
                this.f18167b.b(aVarC);
            } else if (iB == 11) {
                this.f18167b.e(aVarC, this.f18176k);
            } else {
                this.f18167b.f(aVarC);
            }
        }
    }

    private void N0(long j8) {
        int iJ0 = J0(this.f18166a);
        if (iJ0 != this.f18178m) {
            this.f18178m = iJ0;
            this.f18168c.reportNetworkEvent(new NetworkEvent.Builder().setNetworkType(iJ0).setTimeSinceCreatedMillis(j8 - this.f18169d).build());
        }
    }

    private void O0(long j8) {
        q2 q2Var = this.f18179n;
        if (q2Var == null) {
            return;
        }
        a aVarG0 = G0(q2Var, this.f18166a, this.f18187v == 4);
        this.f18168c.reportPlaybackErrorEvent(new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(j8 - this.f18169d).setErrorCode(aVarG0.f18192a).setSubErrorCode(aVarG0.f18193b).setException(q2Var).build());
        this.A = true;
        this.f18179n = null;
    }

    private void P0(u2 u2Var, c.b bVar, long j8) {
        if (u2Var.q() != 2) {
            this.f18186u = false;
        }
        if (u2Var.n() == null) {
            this.f18188w = false;
        } else if (bVar.a(10)) {
            this.f18188w = true;
        }
        int iX0 = X0(u2Var);
        if (this.f18177l != iX0) {
            this.f18177l = iX0;
            this.A = true;
            this.f18168c.reportPlaybackStateEvent(new PlaybackStateEvent.Builder().setState(this.f18177l).setTimeSinceCreatedMillis(j8 - this.f18169d).build());
        }
    }

    private void Q0(u2 u2Var, c.b bVar, long j8) {
        if (bVar.a(2)) {
            w3 w3VarU = u2Var.u();
            boolean zC = w3VarU.c(2);
            boolean zC2 = w3VarU.c(1);
            boolean zC3 = w3VarU.c(3);
            if (zC || zC2 || zC3) {
                if (!zC) {
                    V0(j8, null, 0);
                }
                if (!zC2) {
                    R0(j8, null, 0);
                }
                if (!zC3) {
                    T0(j8, null, 0);
                }
            }
        }
        if (A0(this.f18180o)) {
            b bVar2 = this.f18180o;
            v0.r1 r1Var = bVar2.f18194a;
            if (r1Var.f17544x != -1) {
                V0(j8, r1Var, bVar2.f18195b);
                this.f18180o = null;
            }
        }
        if (A0(this.f18181p)) {
            b bVar3 = this.f18181p;
            R0(j8, bVar3.f18194a, bVar3.f18195b);
            this.f18181p = null;
        }
        if (A0(this.f18182q)) {
            b bVar4 = this.f18182q;
            T0(j8, bVar4.f18194a, bVar4.f18195b);
            this.f18182q = null;
        }
    }

    private void R0(long j8, v0.r1 r1Var, int i8) {
        if (p2.m0.c(this.f18184s, r1Var)) {
            return;
        }
        int i9 = (this.f18184s == null && i8 == 0) ? 1 : i8;
        this.f18184s = r1Var;
        W0(0, j8, r1Var, i9);
    }

    private void S0(u2 u2Var, c.b bVar) {
        DrmInitData drmInitDataE0;
        if (bVar.a(0)) {
            c.a aVarC = bVar.c(0);
            if (this.f18175j != null) {
                U0(aVarC.f18015b, aVarC.f18017d);
            }
        }
        if (bVar.a(2) && this.f18175j != null && (drmInitDataE0 = E0(u2Var.u().b())) != null) {
            ((PlaybackMetrics.Builder) p2.m0.j(this.f18175j)).setDrmType(F0(drmInitDataE0));
        }
        if (bVar.a(1011)) {
            this.f18191z++;
        }
    }

    private void T0(long j8, v0.r1 r1Var, int i8) {
        if (p2.m0.c(this.f18185t, r1Var)) {
            return;
        }
        int i9 = (this.f18185t == null && i8 == 0) ? 1 : i8;
        this.f18185t = r1Var;
        W0(2, j8, r1Var, i9);
    }

    private void U0(r3 r3Var, x.b bVar) {
        int iF;
        PlaybackMetrics.Builder builder = this.f18175j;
        if (bVar == null || (iF = r3Var.f(bVar.f17013a)) == -1) {
            return;
        }
        r3Var.j(iF, this.f18171f);
        r3Var.r(this.f18171f.f17598i, this.f18170e);
        builder.setStreamType(K0(this.f18170e.f17612i));
        r3.d dVar = this.f18170e;
        if (dVar.f17623t != -9223372036854775807L && !dVar.f17621r && !dVar.f17618o && !dVar.h()) {
            builder.setMediaDurationMillis(this.f18170e.f());
        }
        builder.setPlaybackType(this.f18170e.h() ? 2 : 1);
        this.A = true;
    }

    private void V0(long j8, v0.r1 r1Var, int i8) {
        if (p2.m0.c(this.f18183r, r1Var)) {
            return;
        }
        int i9 = (this.f18183r == null && i8 == 0) ? 1 : i8;
        this.f18183r = r1Var;
        W0(1, j8, r1Var, i9);
    }

    private void W0(int i8, long j8, v0.r1 r1Var, int i9) {
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i8).setTimeSinceCreatedMillis(j8 - this.f18169d);
        if (r1Var != null) {
            timeSinceCreatedMillis.setTrackState(1);
            timeSinceCreatedMillis.setTrackChangeReason(L0(i9));
            String str = r1Var.f17537q;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = r1Var.f17538r;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = r1Var.f17535o;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i10 = r1Var.f17534n;
            if (i10 != -1) {
                timeSinceCreatedMillis.setBitrate(i10);
            }
            int i11 = r1Var.f17543w;
            if (i11 != -1) {
                timeSinceCreatedMillis.setWidth(i11);
            }
            int i12 = r1Var.f17544x;
            if (i12 != -1) {
                timeSinceCreatedMillis.setHeight(i12);
            }
            int i13 = r1Var.E;
            if (i13 != -1) {
                timeSinceCreatedMillis.setChannelCount(i13);
            }
            int i14 = r1Var.F;
            if (i14 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i14);
            }
            String str4 = r1Var.f17529i;
            if (str4 != null) {
                Pair<String, String> pairH0 = H0(str4);
                timeSinceCreatedMillis.setLanguage((String) pairH0.first);
                Object obj = pairH0.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f8 = r1Var.f17545y;
            if (f8 != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f8);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.A = true;
        this.f18168c.reportTrackChangeEvent(timeSinceCreatedMillis.build());
    }

    private int X0(u2 u2Var) {
        int iQ = u2Var.q();
        if (this.f18186u) {
            return 5;
        }
        if (this.f18188w) {
            return 13;
        }
        if (iQ == 4) {
            return 11;
        }
        if (iQ == 2) {
            int i8 = this.f18177l;
            if (i8 == 0 || i8 == 2) {
                return 2;
            }
            if (u2Var.j()) {
                return u2Var.z() != 0 ? 10 : 6;
            }
            return 7;
        }
        if (iQ == 3) {
            if (u2Var.j()) {
                return u2Var.z() != 0 ? 9 : 3;
            }
            return 4;
        }
        if (iQ != 1 || this.f18177l == 0) {
            return this.f18177l;
        }
        return 12;
    }

    @Override // w0.c
    public /* synthetic */ void A(c.a aVar, int i8) {
        w0.b.V(this, aVar, i8);
    }

    @Override // w0.c
    public /* synthetic */ void B(c.a aVar, y0.e eVar) {
        w0.b.g(this, aVar, eVar);
    }

    @Override // w0.c
    public /* synthetic */ void C(c.a aVar, int i8, int i9) {
        w0.b.a0(this, aVar, i8, i9);
    }

    @Override // w0.t1.a
    public void D(c.a aVar, String str) {
    }

    @Override // w0.c
    public void E(c.a aVar, q2 q2Var) {
        this.f18179n = q2Var;
    }

    @Override // w0.c
    public /* synthetic */ void F(c.a aVar, Metadata metadata) {
        w0.b.L(this, aVar, metadata);
    }

    @Override // w0.c
    public /* synthetic */ void G(c.a aVar, int i8, y0.e eVar) {
        w0.b.p(this, aVar, i8, eVar);
    }

    @Override // w0.c
    public /* synthetic */ void H(c.a aVar, float f8) {
        w0.b.n0(this, aVar, f8);
    }

    @Override // w0.c
    public /* synthetic */ void I(c.a aVar, boolean z8) {
        w0.b.Y(this, aVar, z8);
    }

    public LogSessionId I0() {
        return this.f18168c.getSessionId();
    }

    @Override // w0.c
    public /* synthetic */ void J(c.a aVar, int i8) {
        w0.b.O(this, aVar, i8);
    }

    @Override // w0.c
    public /* synthetic */ void K(c.a aVar, long j8) {
        w0.b.j(this, aVar, j8);
    }

    @Override // w0.c
    public /* synthetic */ void L(c.a aVar, z1 z1Var, int i8) {
        w0.b.J(this, aVar, z1Var, i8);
    }

    @Override // w0.c
    public /* synthetic */ void M(c.a aVar, x0.e eVar) {
        w0.b.a(this, aVar, eVar);
    }

    @Override // w0.c
    public /* synthetic */ void N(c.a aVar) {
        w0.b.X(this, aVar);
    }

    @Override // w0.c
    public /* synthetic */ void O(c.a aVar, int i8, int i9, int i10, float f8) {
        w0.b.m0(this, aVar, i8, i9, i10, f8);
    }

    @Override // w0.c
    public /* synthetic */ void P(c.a aVar) {
        w0.b.R(this, aVar);
    }

    @Override // w0.c
    public /* synthetic */ void Q(c.a aVar, y0.e eVar) {
        w0.b.i0(this, aVar, eVar);
    }

    @Override // w0.c
    public /* synthetic */ void R(c.a aVar) {
        w0.b.w(this, aVar);
    }

    @Override // w0.c
    public /* synthetic */ void S(c.a aVar, int i8, y0.e eVar) {
        w0.b.q(this, aVar, i8, eVar);
    }

    @Override // w0.c
    public void T(c.a aVar, u2.e eVar, u2.e eVar2, int i8) {
        if (i8 == 1) {
            this.f18186u = true;
        }
        this.f18176k = i8;
    }

    @Override // w0.c
    public /* synthetic */ void U(c.a aVar, Exception exc) {
        w0.b.A(this, aVar, exc);
    }

    @Override // w0.c
    public /* synthetic */ void V(c.a aVar, u1.q qVar, u1.t tVar) {
        w0.b.G(this, aVar, qVar, tVar);
    }

    @Override // w0.c
    public /* synthetic */ void W(c.a aVar, String str, long j8, long j9) {
        w0.b.d(this, aVar, str, j8, j9);
    }

    @Override // w0.c
    public /* synthetic */ void X(c.a aVar) {
        w0.b.v(this, aVar);
    }

    @Override // w0.c
    public /* synthetic */ void Y(c.a aVar, v0.r1 r1Var) {
        w0.b.h(this, aVar, r1Var);
    }

    @Override // w0.c
    public /* synthetic */ void Z(c.a aVar, int i8) {
        w0.b.z(this, aVar, i8);
    }

    @Override // w0.c
    public /* synthetic */ void a(c.a aVar, Object obj, long j8) {
        w0.b.U(this, aVar, obj, j8);
    }

    @Override // w0.t1.a
    public void a0(c.a aVar, String str, boolean z8) {
        x.b bVar = aVar.f18017d;
        if ((bVar == null || !bVar.b()) && str.equals(this.f18174i)) {
            C0();
        }
        this.f18172g.remove(str);
        this.f18173h.remove(str);
    }

    @Override // w0.c
    public /* synthetic */ void b(c.a aVar, w3 w3Var) {
        w0.b.c0(this, aVar, w3Var);
    }

    @Override // w0.c
    public void b0(c.a aVar, y0.e eVar) {
        this.f18189x += eVar.f18981g;
        this.f18190y += eVar.f18979e;
    }

    @Override // w0.c
    public /* synthetic */ void c(c.a aVar, String str, long j8) {
        w0.b.c(this, aVar, str, j8);
    }

    @Override // w0.c
    public /* synthetic */ void c0(c.a aVar) {
        w0.b.y(this, aVar);
    }

    @Override // w0.c
    public /* synthetic */ void d(c.a aVar, boolean z8) {
        w0.b.Z(this, aVar, z8);
    }

    @Override // w0.c
    public /* synthetic */ void d0(c.a aVar, int i8, long j8) {
        w0.b.C(this, aVar, i8, j8);
    }

    @Override // w0.c
    public /* synthetic */ void e(c.a aVar, Exception exc) {
        w0.b.k(this, aVar, exc);
    }

    @Override // w0.c
    public /* synthetic */ void e0(c.a aVar, int i8, v0.r1 r1Var) {
        w0.b.s(this, aVar, i8, r1Var);
    }

    @Override // w0.c
    public /* synthetic */ void f(c.a aVar, q2 q2Var) {
        w0.b.Q(this, aVar, q2Var);
    }

    @Override // w0.c
    public /* synthetic */ void f0(c.a aVar, boolean z8, int i8) {
        w0.b.M(this, aVar, z8, i8);
    }

    @Override // w0.c
    public /* synthetic */ void g(c.a aVar) {
        w0.b.W(this, aVar);
    }

    @Override // w0.c
    public /* synthetic */ void g0(c.a aVar, u2.b bVar) {
        w0.b.m(this, aVar, bVar);
    }

    @Override // w0.c
    public /* synthetic */ void h(c.a aVar, List list) {
        w0.b.o(this, aVar, list);
    }

    @Override // w0.c
    public /* synthetic */ void h0(c.a aVar, int i8, long j8, long j9) {
        w0.b.l(this, aVar, i8, j8, j9);
    }

    @Override // w0.c
    public /* synthetic */ void i(c.a aVar, Exception exc) {
        w0.b.e0(this, aVar, exc);
    }

    @Override // w0.c
    public /* synthetic */ void i0(c.a aVar, u1.q qVar, u1.t tVar) {
        w0.b.F(this, aVar, qVar, tVar);
    }

    @Override // w0.c
    public /* synthetic */ void j(c.a aVar, String str) {
        w0.b.e(this, aVar, str);
    }

    @Override // w0.c
    public /* synthetic */ void j0(c.a aVar) {
        w0.b.B(this, aVar);
    }

    @Override // w0.c
    public /* synthetic */ void k(c.a aVar, boolean z8, int i8) {
        w0.b.S(this, aVar, z8, i8);
    }

    @Override // w0.c
    public void k0(u2 u2Var, c.b bVar) {
        if (bVar.d() == 0) {
            return;
        }
        M0(bVar);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        S0(u2Var, bVar);
        O0(jElapsedRealtime);
        Q0(u2Var, bVar, jElapsedRealtime);
        N0(jElapsedRealtime);
        P0(u2Var, bVar, jElapsedRealtime);
        if (bVar.a(1028)) {
            this.f18167b.c(bVar.c(1028));
        }
    }

    @Override // w0.c
    public /* synthetic */ void l(c.a aVar, e2 e2Var) {
        w0.b.K(this, aVar, e2Var);
    }

    @Override // w0.c
    public /* synthetic */ void l0(c.a aVar, int i8) {
        w0.b.T(this, aVar, i8);
    }

    @Override // w0.c
    public void m(c.a aVar, u1.q qVar, u1.t tVar, IOException iOException, boolean z8) {
        this.f18187v = tVar.f16988a;
    }

    @Override // w0.c
    public void m0(c.a aVar, u1.t tVar) {
        if (aVar.f18017d == null) {
            return;
        }
        b bVar = new b((v0.r1) p2.a.e(tVar.f16990c), tVar.f16991d, this.f18167b.g(aVar.f18015b, (x.b) p2.a.e(aVar.f18017d)));
        int i8 = tVar.f16989b;
        if (i8 != 0) {
            if (i8 == 1) {
                this.f18181p = bVar;
                return;
            } else if (i8 != 2) {
                if (i8 != 3) {
                    return;
                }
                this.f18182q = bVar;
                return;
            }
        }
        this.f18180o = bVar;
    }

    @Override // w0.c
    public /* synthetic */ void n(c.a aVar, t2 t2Var) {
        w0.b.N(this, aVar, t2Var);
    }

    @Override // w0.c
    public /* synthetic */ void n0(c.a aVar, y0.e eVar) {
        w0.b.f(this, aVar, eVar);
    }

    @Override // w0.c
    public void o(c.a aVar, int i8, long j8, long j9) {
        x.b bVar = aVar.f18017d;
        if (bVar != null) {
            String strG = this.f18167b.g(aVar.f18015b, (x.b) p2.a.e(bVar));
            Long l8 = this.f18173h.get(strG);
            Long l9 = this.f18172g.get(strG);
            this.f18173h.put(strG, Long.valueOf((l8 == null ? 0L : l8.longValue()) + j8));
            this.f18172g.put(strG, Long.valueOf((l9 != null ? l9.longValue() : 0L) + i8));
        }
    }

    @Override // w0.c
    public /* synthetic */ void o0(c.a aVar) {
        w0.b.x(this, aVar);
    }

    @Override // w0.c
    public /* synthetic */ void p(c.a aVar, v0.r1 r1Var, y0.i iVar) {
        w0.b.l0(this, aVar, r1Var, iVar);
    }

    @Override // w0.c
    public /* synthetic */ void p0(c.a aVar, int i8, String str, long j8) {
        w0.b.r(this, aVar, i8, str, j8);
    }

    @Override // w0.c
    public /* synthetic */ void q(c.a aVar, boolean z8) {
        w0.b.E(this, aVar, z8);
    }

    @Override // w0.c
    public /* synthetic */ void q0(c.a aVar, int i8) {
        w0.b.b0(this, aVar, i8);
    }

    @Override // w0.c
    public /* synthetic */ void r(c.a aVar, d2.e eVar) {
        w0.b.n(this, aVar, eVar);
    }

    @Override // w0.c
    public /* synthetic */ void r0(c.a aVar, boolean z8) {
        w0.b.I(this, aVar, z8);
    }

    @Override // w0.c
    public /* synthetic */ void s(c.a aVar, String str, long j8) {
        w0.b.f0(this, aVar, str, j8);
    }

    @Override // w0.t1.a
    public void s0(c.a aVar, String str, String str2) {
    }

    @Override // w0.c
    public /* synthetic */ void t(c.a aVar, v0.r1 r1Var, y0.i iVar) {
        w0.b.i(this, aVar, r1Var, iVar);
    }

    @Override // w0.c
    public /* synthetic */ void t0(c.a aVar, u1.q qVar, u1.t tVar) {
        w0.b.H(this, aVar, qVar, tVar);
    }

    @Override // w0.c
    public /* synthetic */ void u(c.a aVar, long j8, int i8) {
        w0.b.j0(this, aVar, j8, i8);
    }

    @Override // w0.c
    public /* synthetic */ void u0(c.a aVar, v0.r1 r1Var) {
        w0.b.k0(this, aVar, r1Var);
    }

    @Override // w0.c
    public /* synthetic */ void v(c.a aVar, u1.t tVar) {
        w0.b.d0(this, aVar, tVar);
    }

    @Override // w0.c
    public /* synthetic */ void v0(c.a aVar, boolean z8) {
        w0.b.D(this, aVar, z8);
    }

    @Override // w0.c
    public /* synthetic */ void w(c.a aVar, v0.p pVar) {
        w0.b.t(this, aVar, pVar);
    }

    @Override // w0.c
    public /* synthetic */ void w0(c.a aVar, String str, long j8, long j9) {
        w0.b.g0(this, aVar, str, j8, j9);
    }

    @Override // w0.t1.a
    public void x(c.a aVar, String str) {
        x.b bVar = aVar.f18017d;
        if (bVar == null || !bVar.b()) {
            C0();
            this.f18174i = str;
            this.f18175j = new PlaybackMetrics.Builder().setPlayerName("ExoPlayerLib").setPlayerVersion("2.18.0");
            U0(aVar.f18015b, aVar.f18017d);
        }
    }

    @Override // w0.c
    public /* synthetic */ void x0(c.a aVar, Exception exc) {
        w0.b.b(this, aVar, exc);
    }

    @Override // w0.c
    public /* synthetic */ void y(c.a aVar, int i8) {
        w0.b.P(this, aVar, i8);
    }

    @Override // w0.c
    public void y0(c.a aVar, q2.y yVar) {
        b bVar = this.f18180o;
        if (bVar != null) {
            v0.r1 r1Var = bVar.f18194a;
            if (r1Var.f17544x == -1) {
                this.f18180o = new b(r1Var.b().j0(yVar.f16104g).Q(yVar.f16105h).E(), bVar.f18195b, bVar.f18196c);
            }
        }
    }

    @Override // w0.c
    public /* synthetic */ void z(c.a aVar, String str) {
        w0.b.h0(this, aVar, str);
    }

    @Override // w0.c
    public /* synthetic */ void z0(c.a aVar, int i8, boolean z8) {
        w0.b.u(this, aVar, i8, z8);
    }
}
