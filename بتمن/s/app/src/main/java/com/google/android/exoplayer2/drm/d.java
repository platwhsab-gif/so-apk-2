package com.google.android.exoplayer2.drm;

import android.annotation.SuppressLint;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.j;
import com.google.android.exoplayer2.drm.k;
import com.google.android.exoplayer2.drm.p;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import o2.h0;
import p2.m0;
import u1.t;
import w0.u1;
import z0.u;
import z0.w;

/* loaded from: classes.dex */
class d implements j {

    /* renamed from: a, reason: collision with root package name */
    public final List<DrmInitData.SchemeData> f4438a;

    /* renamed from: b, reason: collision with root package name */
    private final p f4439b;

    /* renamed from: c, reason: collision with root package name */
    private final a f4440c;

    /* renamed from: d, reason: collision with root package name */
    private final b f4441d;

    /* renamed from: e, reason: collision with root package name */
    private final int f4442e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f4443f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f4444g;

    /* renamed from: h, reason: collision with root package name */
    private final HashMap<String, String> f4445h;

    /* renamed from: i, reason: collision with root package name */
    private final p2.i<k.a> f4446i;

    /* renamed from: j, reason: collision with root package name */
    private final h0 f4447j;

    /* renamed from: k, reason: collision with root package name */
    private final u1 f4448k;

    /* renamed from: l, reason: collision with root package name */
    final s f4449l;

    /* renamed from: m, reason: collision with root package name */
    final UUID f4450m;

    /* renamed from: n, reason: collision with root package name */
    final e f4451n;

    /* renamed from: o, reason: collision with root package name */
    private int f4452o;

    /* renamed from: p, reason: collision with root package name */
    private int f4453p;

    /* renamed from: q, reason: collision with root package name */
    private HandlerThread f4454q;

    /* renamed from: r, reason: collision with root package name */
    private c f4455r;

    /* renamed from: s, reason: collision with root package name */
    private y0.b f4456s;

    /* renamed from: t, reason: collision with root package name */
    private j.a f4457t;

    /* renamed from: u, reason: collision with root package name */
    private byte[] f4458u;

    /* renamed from: v, reason: collision with root package name */
    private byte[] f4459v;

    /* renamed from: w, reason: collision with root package name */
    private p.a f4460w;

    /* renamed from: x, reason: collision with root package name */
    private p.d f4461x;

    public interface a {
        void a(Exception exc, boolean z8);

        void b(d dVar);

        void c();
    }

    public interface b {
        void a(d dVar, int i8);

        void b(d dVar, int i8);
    }

    @SuppressLint({"HandlerLeak"})
    private class c extends Handler {

        /* renamed from: a, reason: collision with root package name */
        private boolean f4462a;

        public c(Looper looper) {
            super(looper);
        }

        private boolean a(Message message, u uVar) {
            C0070d c0070d = (C0070d) message.obj;
            if (!c0070d.f4465b) {
                return false;
            }
            int i8 = c0070d.f4468e + 1;
            c0070d.f4468e = i8;
            if (i8 > d.this.f4447j.c(3)) {
                return false;
            }
            long jA = d.this.f4447j.a(new h0.c(new u1.q(c0070d.f4464a, uVar.f19213g, uVar.f19214h, uVar.f19215i, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - c0070d.f4466c, uVar.f19216j), new t(3), uVar.getCause() instanceof IOException ? (IOException) uVar.getCause() : new f(uVar.getCause()), c0070d.f4468e));
            if (jA == -9223372036854775807L) {
                return false;
            }
            synchronized (this) {
                if (this.f4462a) {
                    return false;
                }
                sendMessageDelayed(Message.obtain(message), jA);
                return true;
            }
        }

        void b(int i8, Object obj, boolean z8) {
            obtainMessage(i8, new C0070d(u1.q.a(), z8, SystemClock.elapsedRealtime(), obj)).sendToTarget();
        }

        public synchronized void c() {
            removeCallbacksAndMessages(null);
            this.f4462a = true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Throwable thB;
            C0070d c0070d = (C0070d) message.obj;
            try {
                int i8 = message.what;
                if (i8 == 0) {
                    d dVar = d.this;
                    thB = dVar.f4449l.b(dVar.f4450m, (p.d) c0070d.f4467d);
                } else {
                    if (i8 != 1) {
                        throw new RuntimeException();
                    }
                    d dVar2 = d.this;
                    thB = dVar2.f4449l.a(dVar2.f4450m, (p.a) c0070d.f4467d);
                }
            } catch (u e8) {
                boolean zA = a(message, e8);
                thB = e8;
                if (zA) {
                    return;
                }
            } catch (Exception e9) {
                p2.r.j("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e9);
                thB = e9;
            }
            d.this.f4447j.b(c0070d.f4464a);
            synchronized (this) {
                if (!this.f4462a) {
                    d.this.f4451n.obtainMessage(message.what, Pair.create(c0070d.f4467d, thB)).sendToTarget();
                }
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.drm.d$d, reason: collision with other inner class name */
    private static final class C0070d {

        /* renamed from: a, reason: collision with root package name */
        public final long f4464a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f4465b;

        /* renamed from: c, reason: collision with root package name */
        public final long f4466c;

        /* renamed from: d, reason: collision with root package name */
        public final Object f4467d;

        /* renamed from: e, reason: collision with root package name */
        public int f4468e;

        public C0070d(long j8, boolean z8, long j9, Object obj) {
            this.f4464a = j8;
            this.f4465b = z8;
            this.f4466c = j9;
            this.f4467d = obj;
        }
    }

    @SuppressLint({"HandlerLeak"})
    private class e extends Handler {
        public e(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i8 = message.what;
            if (i8 == 0) {
                d.this.B(obj, obj2);
            } else {
                if (i8 != 1) {
                    return;
                }
                d.this.v(obj, obj2);
            }
        }
    }

    public static final class f extends IOException {
        public f(Throwable th) {
            super(th);
        }
    }

    public d(UUID uuid, p pVar, a aVar, b bVar, List<DrmInitData.SchemeData> list, int i8, boolean z8, boolean z9, byte[] bArr, HashMap<String, String> map, s sVar, Looper looper, h0 h0Var, u1 u1Var) {
        List<DrmInitData.SchemeData> listUnmodifiableList;
        if (i8 == 1 || i8 == 3) {
            p2.a.e(bArr);
        }
        this.f4450m = uuid;
        this.f4440c = aVar;
        this.f4441d = bVar;
        this.f4439b = pVar;
        this.f4442e = i8;
        this.f4443f = z8;
        this.f4444g = z9;
        if (bArr != null) {
            this.f4459v = bArr;
            listUnmodifiableList = null;
        } else {
            listUnmodifiableList = Collections.unmodifiableList((List) p2.a.e(list));
        }
        this.f4438a = listUnmodifiableList;
        this.f4445h = map;
        this.f4449l = sVar;
        this.f4446i = new p2.i<>();
        this.f4447j = h0Var;
        this.f4448k = u1Var;
        this.f4452o = 2;
        this.f4451n = new e(looper);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(Object obj, Object obj2) {
        if (obj == this.f4461x) {
            if (this.f4452o == 2 || r()) {
                this.f4461x = null;
                if (obj2 instanceof Exception) {
                    this.f4440c.a((Exception) obj2, false);
                    return;
                }
                try {
                    this.f4439b.k((byte[]) obj2);
                    this.f4440c.c();
                } catch (Exception e8) {
                    this.f4440c.a(e8, true);
                }
            }
        }
    }

    private boolean C() {
        if (r()) {
            return true;
        }
        try {
            byte[] bArrE = this.f4439b.e();
            this.f4458u = bArrE;
            this.f4439b.n(bArrE, this.f4448k);
            this.f4456s = this.f4439b.d(this.f4458u);
            final int i8 = 3;
            this.f4452o = 3;
            n(new p2.h() { // from class: com.google.android.exoplayer2.drm.b
                @Override // p2.h
                public final void accept(Object obj) {
                    ((k.a) obj).k(i8);
                }
            });
            p2.a.e(this.f4458u);
            return true;
        } catch (NotProvisionedException unused) {
            this.f4440c.b(this);
            return false;
        } catch (Exception e8) {
            u(e8, 1);
            return false;
        }
    }

    private void D(byte[] bArr, int i8, boolean z8) {
        try {
            this.f4460w = this.f4439b.l(bArr, this.f4438a, i8, this.f4445h);
            ((c) m0.j(this.f4455r)).b(1, p2.a.e(this.f4460w), z8);
        } catch (Exception e8) {
            w(e8, true);
        }
    }

    private boolean F() {
        try {
            this.f4439b.g(this.f4458u, this.f4459v);
            return true;
        } catch (Exception e8) {
            u(e8, 1);
            return false;
        }
    }

    private void n(p2.h<k.a> hVar) {
        Iterator<k.a> it = this.f4446i.h().iterator();
        while (it.hasNext()) {
            hVar.accept(it.next());
        }
    }

    private void o(boolean z8) {
        if (this.f4444g) {
            return;
        }
        byte[] bArr = (byte[]) m0.j(this.f4458u);
        int i8 = this.f4442e;
        if (i8 == 0 || i8 == 1) {
            if (this.f4459v == null) {
                D(bArr, 1, z8);
                return;
            }
            if (this.f4452o != 4 && !F()) {
                return;
            }
            long jP = p();
            if (this.f4442e != 0 || jP > 60) {
                if (jP <= 0) {
                    u(new z0.t(), 2);
                    return;
                } else {
                    this.f4452o = 4;
                    n(new p2.h() { // from class: z0.c
                        @Override // p2.h
                        public final void accept(Object obj) {
                            ((k.a) obj).j();
                        }
                    });
                    return;
                }
            }
            p2.r.b("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + jP);
        } else {
            if (i8 != 2) {
                if (i8 != 3) {
                    return;
                }
                p2.a.e(this.f4459v);
                p2.a.e(this.f4458u);
                D(this.f4459v, 3, z8);
                return;
            }
            if (this.f4459v != null && !F()) {
                return;
            }
        }
        D(bArr, 2, z8);
    }

    private long p() {
        if (!v0.j.f17323d.equals(this.f4450m)) {
            return Long.MAX_VALUE;
        }
        Pair pair = (Pair) p2.a.e(w.b(this));
        return Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
    }

    private boolean r() {
        int i8 = this.f4452o;
        return i8 == 3 || i8 == 4;
    }

    private void u(final Exception exc, int i8) {
        this.f4457t = new j.a(exc, m.a(exc, i8));
        p2.r.d("DefaultDrmSession", "DRM session error", exc);
        n(new p2.h() { // from class: com.google.android.exoplayer2.drm.c
            @Override // p2.h
            public final void accept(Object obj) {
                ((k.a) obj).l(exc);
            }
        });
        if (this.f4452o != 4) {
            this.f4452o = 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(Object obj, Object obj2) {
        p2.h<k.a> hVar;
        if (obj == this.f4460w && r()) {
            this.f4460w = null;
            if (obj2 instanceof Exception) {
                w((Exception) obj2, false);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                if (this.f4442e == 3) {
                    this.f4439b.j((byte[]) m0.j(this.f4459v), bArr);
                    hVar = new p2.h() { // from class: z0.b
                        @Override // p2.h
                        public final void accept(Object obj3) {
                            ((k.a) obj3).i();
                        }
                    };
                } else {
                    byte[] bArrJ = this.f4439b.j(this.f4458u, bArr);
                    int i8 = this.f4442e;
                    if ((i8 == 2 || (i8 == 0 && this.f4459v != null)) && bArrJ != null && bArrJ.length != 0) {
                        this.f4459v = bArrJ;
                    }
                    this.f4452o = 4;
                    hVar = new p2.h() { // from class: z0.a
                        @Override // p2.h
                        public final void accept(Object obj3) {
                            ((k.a) obj3).h();
                        }
                    };
                }
                n(hVar);
            } catch (Exception e8) {
                w(e8, true);
            }
        }
    }

    private void w(Exception exc, boolean z8) {
        if (exc instanceof NotProvisionedException) {
            this.f4440c.b(this);
        } else {
            u(exc, z8 ? 1 : 2);
        }
    }

    private void x() {
        if (this.f4442e == 0 && this.f4452o == 4) {
            m0.j(this.f4458u);
            o(false);
        }
    }

    public void A(Exception exc, boolean z8) {
        u(exc, z8 ? 1 : 3);
    }

    public void E() {
        this.f4461x = this.f4439b.c();
        ((c) m0.j(this.f4455r)).b(0, p2.a.e(this.f4461x), true);
    }

    @Override // com.google.android.exoplayer2.drm.j
    public void a(k.a aVar) {
        if (this.f4453p < 0) {
            p2.r.c("DefaultDrmSession", "Session reference count less than zero: " + this.f4453p);
            this.f4453p = 0;
        }
        if (aVar != null) {
            this.f4446i.a(aVar);
        }
        int i8 = this.f4453p + 1;
        this.f4453p = i8;
        if (i8 == 1) {
            p2.a.f(this.f4452o == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.f4454q = handlerThread;
            handlerThread.start();
            this.f4455r = new c(this.f4454q.getLooper());
            if (C()) {
                o(true);
            }
        } else if (aVar != null && r() && this.f4446i.b(aVar) == 1) {
            aVar.k(this.f4452o);
        }
        this.f4441d.a(this, this.f4453p);
    }

    @Override // com.google.android.exoplayer2.drm.j
    public void b(k.a aVar) {
        int i8 = this.f4453p;
        if (i8 <= 0) {
            p2.r.c("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i9 = i8 - 1;
        this.f4453p = i9;
        if (i9 == 0) {
            this.f4452o = 0;
            ((e) m0.j(this.f4451n)).removeCallbacksAndMessages(null);
            ((c) m0.j(this.f4455r)).c();
            this.f4455r = null;
            ((HandlerThread) m0.j(this.f4454q)).quit();
            this.f4454q = null;
            this.f4456s = null;
            this.f4457t = null;
            this.f4460w = null;
            this.f4461x = null;
            byte[] bArr = this.f4458u;
            if (bArr != null) {
                this.f4439b.h(bArr);
                this.f4458u = null;
            }
        }
        if (aVar != null) {
            this.f4446i.c(aVar);
            if (this.f4446i.b(aVar) == 0) {
                aVar.m();
            }
        }
        this.f4441d.b(this, this.f4453p);
    }

    @Override // com.google.android.exoplayer2.drm.j
    public final UUID c() {
        return this.f4450m;
    }

    @Override // com.google.android.exoplayer2.drm.j
    public boolean d() {
        return this.f4443f;
    }

    @Override // com.google.android.exoplayer2.drm.j
    public Map<String, String> e() {
        byte[] bArr = this.f4458u;
        if (bArr == null) {
            return null;
        }
        return this.f4439b.b(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.j
    public boolean f(String str) {
        return this.f4439b.f((byte[]) p2.a.h(this.f4458u), str);
    }

    @Override // com.google.android.exoplayer2.drm.j
    public final j.a g() {
        if (this.f4452o == 1) {
            return this.f4457t;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.drm.j
    public final int getState() {
        return this.f4452o;
    }

    @Override // com.google.android.exoplayer2.drm.j
    public final y0.b h() {
        return this.f4456s;
    }

    public boolean q(byte[] bArr) {
        return Arrays.equals(this.f4458u, bArr);
    }

    public void y(int i8) {
        if (i8 != 2) {
            return;
        }
        x();
    }

    public void z() {
        if (C()) {
            o(true);
        }
    }
}
