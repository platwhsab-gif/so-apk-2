package com.google.android.exoplayer2.drm;

import android.annotation.SuppressLint;
import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.d;
import com.google.android.exoplayer2.drm.j;
import com.google.android.exoplayer2.drm.k;
import com.google.android.exoplayer2.drm.l;
import com.google.android.exoplayer2.drm.p;
import com.google.common.collect.p0;
import com.google.common.collect.s0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import o2.h0;
import o2.y;
import p2.m0;
import p2.v;
import v0.r1;
import w0.u1;

/* loaded from: classes.dex */
public class e implements l {

    /* renamed from: c, reason: collision with root package name */
    private final UUID f4470c;

    /* renamed from: d, reason: collision with root package name */
    private final p.c f4471d;

    /* renamed from: e, reason: collision with root package name */
    private final s f4472e;

    /* renamed from: f, reason: collision with root package name */
    private final HashMap<String, String> f4473f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f4474g;

    /* renamed from: h, reason: collision with root package name */
    private final int[] f4475h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f4476i;

    /* renamed from: j, reason: collision with root package name */
    private final g f4477j;

    /* renamed from: k, reason: collision with root package name */
    private final h0 f4478k;

    /* renamed from: l, reason: collision with root package name */
    private final h f4479l;

    /* renamed from: m, reason: collision with root package name */
    private final long f4480m;

    /* renamed from: n, reason: collision with root package name */
    private final List<com.google.android.exoplayer2.drm.d> f4481n;

    /* renamed from: o, reason: collision with root package name */
    private final Set<f> f4482o;

    /* renamed from: p, reason: collision with root package name */
    private final Set<com.google.android.exoplayer2.drm.d> f4483p;

    /* renamed from: q, reason: collision with root package name */
    private int f4484q;

    /* renamed from: r, reason: collision with root package name */
    private p f4485r;

    /* renamed from: s, reason: collision with root package name */
    private com.google.android.exoplayer2.drm.d f4486s;

    /* renamed from: t, reason: collision with root package name */
    private com.google.android.exoplayer2.drm.d f4487t;

    /* renamed from: u, reason: collision with root package name */
    private Looper f4488u;

    /* renamed from: v, reason: collision with root package name */
    private Handler f4489v;

    /* renamed from: w, reason: collision with root package name */
    private int f4490w;

    /* renamed from: x, reason: collision with root package name */
    private byte[] f4491x;

    /* renamed from: y, reason: collision with root package name */
    private u1 f4492y;

    /* renamed from: z, reason: collision with root package name */
    volatile d f4493z;

    public static final class b {

        /* renamed from: d, reason: collision with root package name */
        private boolean f4497d;

        /* renamed from: f, reason: collision with root package name */
        private boolean f4499f;

        /* renamed from: a, reason: collision with root package name */
        private final HashMap<String, String> f4494a = new HashMap<>();

        /* renamed from: b, reason: collision with root package name */
        private UUID f4495b = v0.j.f17323d;

        /* renamed from: c, reason: collision with root package name */
        private p.c f4496c = q.f4535d;

        /* renamed from: g, reason: collision with root package name */
        private h0 f4500g = new y();

        /* renamed from: e, reason: collision with root package name */
        private int[] f4498e = new int[0];

        /* renamed from: h, reason: collision with root package name */
        private long f4501h = 300000;

        public e a(s sVar) {
            return new e(this.f4495b, this.f4496c, sVar, this.f4494a, this.f4497d, this.f4498e, this.f4499f, this.f4500g, this.f4501h);
        }

        public b b(boolean z8) {
            this.f4497d = z8;
            return this;
        }

        public b c(boolean z8) {
            this.f4499f = z8;
            return this;
        }

        public b d(int... iArr) {
            for (int i8 : iArr) {
                boolean z8 = true;
                if (i8 != 2 && i8 != 1) {
                    z8 = false;
                }
                p2.a.a(z8);
            }
            this.f4498e = (int[]) iArr.clone();
            return this;
        }

        public b e(UUID uuid, p.c cVar) {
            this.f4495b = (UUID) p2.a.e(uuid);
            this.f4496c = (p.c) p2.a.e(cVar);
            return this;
        }
    }

    private class c implements p.b {
        private c() {
        }

        @Override // com.google.android.exoplayer2.drm.p.b
        public void a(p pVar, byte[] bArr, int i8, int i9, byte[] bArr2) {
            ((d) p2.a.e(e.this.f4493z)).obtainMessage(i8, bArr).sendToTarget();
        }
    }

    @SuppressLint({"HandlerLeak"})
    private class d extends Handler {
        public d(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            if (bArr == null) {
                return;
            }
            for (com.google.android.exoplayer2.drm.d dVar : e.this.f4481n) {
                if (dVar.q(bArr)) {
                    dVar.y(message.what);
                    return;
                }
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.drm.e$e, reason: collision with other inner class name */
    public static final class C0071e extends Exception {
        private C0071e(UUID uuid) {
            super("Media does not support uuid: " + uuid);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class f implements l.b {

        /* renamed from: b, reason: collision with root package name */
        private final k.a f4504b;

        /* renamed from: c, reason: collision with root package name */
        private j f4505c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f4506d;

        public f(k.a aVar) {
            this.f4504b = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e(r1 r1Var) {
            if (e.this.f4484q == 0 || this.f4506d) {
                return;
            }
            e eVar = e.this;
            this.f4505c = eVar.t((Looper) p2.a.e(eVar.f4488u), this.f4504b, r1Var, false);
            e.this.f4482o.add(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f() {
            if (this.f4506d) {
                return;
            }
            j jVar = this.f4505c;
            if (jVar != null) {
                jVar.b(this.f4504b);
            }
            e.this.f4482o.remove(this);
            this.f4506d = true;
        }

        @Override // com.google.android.exoplayer2.drm.l.b
        public void a() {
            m0.K0((Handler) p2.a.e(e.this.f4489v), new Runnable() { // from class: com.google.android.exoplayer2.drm.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f4511g.f();
                }
            });
        }

        public void d(final r1 r1Var) {
            ((Handler) p2.a.e(e.this.f4489v)).post(new Runnable() { // from class: com.google.android.exoplayer2.drm.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f4512g.e(r1Var);
                }
            });
        }
    }

    private class g implements d.a {

        /* renamed from: a, reason: collision with root package name */
        private final Set<com.google.android.exoplayer2.drm.d> f4508a = new HashSet();

        /* renamed from: b, reason: collision with root package name */
        private com.google.android.exoplayer2.drm.d f4509b;

        public g(e eVar) {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.exoplayer2.drm.d.a
        public void a(Exception exc, boolean z8) {
            this.f4509b = null;
            com.google.common.collect.q qVarN = com.google.common.collect.q.n(this.f4508a);
            this.f4508a.clear();
            s0 it = qVarN.iterator();
            while (it.hasNext()) {
                ((com.google.android.exoplayer2.drm.d) it.next()).A(exc, z8);
            }
        }

        @Override // com.google.android.exoplayer2.drm.d.a
        public void b(com.google.android.exoplayer2.drm.d dVar) {
            this.f4508a.add(dVar);
            if (this.f4509b != null) {
                return;
            }
            this.f4509b = dVar;
            dVar.E();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.exoplayer2.drm.d.a
        public void c() {
            this.f4509b = null;
            com.google.common.collect.q qVarN = com.google.common.collect.q.n(this.f4508a);
            this.f4508a.clear();
            s0 it = qVarN.iterator();
            while (it.hasNext()) {
                ((com.google.android.exoplayer2.drm.d) it.next()).z();
            }
        }

        public void d(com.google.android.exoplayer2.drm.d dVar) {
            this.f4508a.remove(dVar);
            if (this.f4509b == dVar) {
                this.f4509b = null;
                if (this.f4508a.isEmpty()) {
                    return;
                }
                com.google.android.exoplayer2.drm.d next = this.f4508a.iterator().next();
                this.f4509b = next;
                next.E();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class h implements d.b {
        private h() {
        }

        @Override // com.google.android.exoplayer2.drm.d.b
        public void a(com.google.android.exoplayer2.drm.d dVar, int i8) {
            if (e.this.f4480m != -9223372036854775807L) {
                e.this.f4483p.remove(dVar);
                ((Handler) p2.a.e(e.this.f4489v)).removeCallbacksAndMessages(dVar);
            }
        }

        @Override // com.google.android.exoplayer2.drm.d.b
        public void b(final com.google.android.exoplayer2.drm.d dVar, int i8) {
            if (i8 == 1 && e.this.f4484q > 0 && e.this.f4480m != -9223372036854775807L) {
                e.this.f4483p.add(dVar);
                ((Handler) p2.a.e(e.this.f4489v)).postAtTime(new Runnable() { // from class: com.google.android.exoplayer2.drm.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        dVar.b(null);
                    }
                }, dVar, SystemClock.uptimeMillis() + e.this.f4480m);
            } else if (i8 == 0) {
                e.this.f4481n.remove(dVar);
                if (e.this.f4486s == dVar) {
                    e.this.f4486s = null;
                }
                if (e.this.f4487t == dVar) {
                    e.this.f4487t = null;
                }
                e.this.f4477j.d(dVar);
                if (e.this.f4480m != -9223372036854775807L) {
                    ((Handler) p2.a.e(e.this.f4489v)).removeCallbacksAndMessages(dVar);
                    e.this.f4483p.remove(dVar);
                }
            }
            e.this.C();
        }
    }

    private e(UUID uuid, p.c cVar, s sVar, HashMap<String, String> map, boolean z8, int[] iArr, boolean z9, h0 h0Var, long j8) {
        p2.a.e(uuid);
        p2.a.b(!v0.j.f17321b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f4470c = uuid;
        this.f4471d = cVar;
        this.f4472e = sVar;
        this.f4473f = map;
        this.f4474g = z8;
        this.f4475h = iArr;
        this.f4476i = z9;
        this.f4478k = h0Var;
        this.f4477j = new g(this);
        this.f4479l = new h();
        this.f4490w = 0;
        this.f4481n = new ArrayList();
        this.f4482o = p0.h();
        this.f4483p = p0.h();
        this.f4480m = j8;
    }

    private j A(int i8, boolean z8) {
        p pVar = (p) p2.a.e(this.f4485r);
        if ((pVar.m() == 2 && z0.q.f19206d) || m0.y0(this.f4475h, i8) == -1 || pVar.m() == 1) {
            return null;
        }
        com.google.android.exoplayer2.drm.d dVar = this.f4486s;
        if (dVar == null) {
            com.google.android.exoplayer2.drm.d dVarX = x(com.google.common.collect.q.r(), true, null, z8);
            this.f4481n.add(dVarX);
            this.f4486s = dVarX;
        } else {
            dVar.a(null);
        }
        return this.f4486s;
    }

    private void B(Looper looper) {
        if (this.f4493z == null) {
            this.f4493z = new d(looper);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C() {
        if (this.f4485r != null && this.f4484q == 0 && this.f4481n.isEmpty() && this.f4482o.isEmpty()) {
            ((p) p2.a.e(this.f4485r)).a();
            this.f4485r = null;
        }
    }

    private void E() {
        s0 it = com.google.common.collect.s.l(this.f4483p).iterator();
        while (it.hasNext()) {
            ((j) it.next()).b(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void F() {
        s0 it = com.google.common.collect.s.l(this.f4482o).iterator();
        while (it.hasNext()) {
            ((f) it.next()).a();
        }
    }

    private void H(j jVar, k.a aVar) {
        jVar.b(aVar);
        if (this.f4480m != -9223372036854775807L) {
            jVar.b(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public j t(Looper looper, k.a aVar, r1 r1Var, boolean z8) {
        List<DrmInitData.SchemeData> listY;
        B(looper);
        DrmInitData drmInitData = r1Var.f17541u;
        if (drmInitData == null) {
            return A(v.k(r1Var.f17538r), z8);
        }
        com.google.android.exoplayer2.drm.d dVarX = null;
        byte b8 = 0;
        if (this.f4491x == null) {
            listY = y((DrmInitData) p2.a.e(drmInitData), this.f4470c, false);
            if (listY.isEmpty()) {
                C0071e c0071e = new C0071e(this.f4470c);
                p2.r.d("DefaultDrmSessionMgr", "DRM error", c0071e);
                if (aVar != null) {
                    aVar.l(c0071e);
                }
                return new o(new j.a(c0071e, 6003));
            }
        } else {
            listY = null;
        }
        if (this.f4474g) {
            Iterator<com.google.android.exoplayer2.drm.d> it = this.f4481n.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                com.google.android.exoplayer2.drm.d next = it.next();
                if (m0.c(next.f4438a, listY)) {
                    dVarX = next;
                    break;
                }
            }
        } else {
            dVarX = this.f4487t;
        }
        if (dVarX == null) {
            dVarX = x(listY, false, aVar, z8);
            if (!this.f4474g) {
                this.f4487t = dVarX;
            }
            this.f4481n.add(dVarX);
        } else {
            dVarX.a(aVar);
        }
        return dVarX;
    }

    private static boolean u(j jVar) {
        return jVar.getState() == 1 && (m0.f15859a < 19 || (((j.a) p2.a.e(jVar.g())).getCause() instanceof ResourceBusyException));
    }

    private boolean v(DrmInitData drmInitData) {
        if (this.f4491x != null) {
            return true;
        }
        if (y(drmInitData, this.f4470c, true).isEmpty()) {
            if (drmInitData.f4430j != 1 || !drmInitData.e(0).d(v0.j.f17321b)) {
                return false;
            }
            p2.r.i("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + this.f4470c);
        }
        String str = drmInitData.f4429i;
        if (str == null || "cenc".equals(str)) {
            return true;
        }
        return "cbcs".equals(str) ? m0.f15859a >= 25 : ("cbc1".equals(str) || "cens".equals(str)) ? false : true;
    }

    private com.google.android.exoplayer2.drm.d w(List<DrmInitData.SchemeData> list, boolean z8, k.a aVar) {
        p2.a.e(this.f4485r);
        com.google.android.exoplayer2.drm.d dVar = new com.google.android.exoplayer2.drm.d(this.f4470c, this.f4485r, this.f4477j, this.f4479l, list, this.f4490w, this.f4476i | z8, z8, this.f4491x, this.f4473f, this.f4472e, (Looper) p2.a.e(this.f4488u), this.f4478k, (u1) p2.a.e(this.f4492y));
        dVar.a(aVar);
        if (this.f4480m != -9223372036854775807L) {
            dVar.a(null);
        }
        return dVar;
    }

    private com.google.android.exoplayer2.drm.d x(List<DrmInitData.SchemeData> list, boolean z8, k.a aVar, boolean z9) {
        com.google.android.exoplayer2.drm.d dVarW = w(list, z8, aVar);
        if (u(dVarW) && !this.f4483p.isEmpty()) {
            E();
            H(dVarW, aVar);
            dVarW = w(list, z8, aVar);
        }
        if (!u(dVarW) || !z9 || this.f4482o.isEmpty()) {
            return dVarW;
        }
        F();
        if (!this.f4483p.isEmpty()) {
            E();
        }
        H(dVarW, aVar);
        return w(list, z8, aVar);
    }

    private static List<DrmInitData.SchemeData> y(DrmInitData drmInitData, UUID uuid, boolean z8) {
        ArrayList arrayList = new ArrayList(drmInitData.f4430j);
        for (int i8 = 0; i8 < drmInitData.f4430j; i8++) {
            DrmInitData.SchemeData schemeDataE = drmInitData.e(i8);
            if ((schemeDataE.d(uuid) || (v0.j.f17322c.equals(uuid) && schemeDataE.d(v0.j.f17321b))) && (schemeDataE.f4435k != null || z8)) {
                arrayList.add(schemeDataE);
            }
        }
        return arrayList;
    }

    private synchronized void z(Looper looper) {
        Looper looper2 = this.f4488u;
        if (looper2 == null) {
            this.f4488u = looper;
            this.f4489v = new Handler(looper);
        } else {
            p2.a.f(looper2 == looper);
            p2.a.e(this.f4489v);
        }
    }

    @Override // com.google.android.exoplayer2.drm.l
    public final void D() {
        int i8 = this.f4484q;
        this.f4484q = i8 + 1;
        if (i8 != 0) {
            return;
        }
        if (this.f4485r == null) {
            p pVarA = this.f4471d.a(this.f4470c);
            this.f4485r = pVarA;
            pVarA.i(new c());
        } else if (this.f4480m != -9223372036854775807L) {
            for (int i9 = 0; i9 < this.f4481n.size(); i9++) {
                this.f4481n.get(i9).a(null);
            }
        }
    }

    public void G(int i8, byte[] bArr) {
        p2.a.f(this.f4481n.isEmpty());
        if (i8 == 1 || i8 == 3) {
            p2.a.e(bArr);
        }
        this.f4490w = i8;
        this.f4491x = bArr;
    }

    @Override // com.google.android.exoplayer2.drm.l
    public final void a() {
        int i8 = this.f4484q - 1;
        this.f4484q = i8;
        if (i8 != 0) {
            return;
        }
        if (this.f4480m != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.f4481n);
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                ((com.google.android.exoplayer2.drm.d) arrayList.get(i9)).b(null);
            }
        }
        F();
        C();
    }

    @Override // com.google.android.exoplayer2.drm.l
    public l.b b(k.a aVar, r1 r1Var) {
        p2.a.f(this.f4484q > 0);
        p2.a.h(this.f4488u);
        f fVar = new f(aVar);
        fVar.d(r1Var);
        return fVar;
    }

    @Override // com.google.android.exoplayer2.drm.l
    public j c(k.a aVar, r1 r1Var) {
        p2.a.f(this.f4484q > 0);
        p2.a.h(this.f4488u);
        return t(this.f4488u, aVar, r1Var, true);
    }

    @Override // com.google.android.exoplayer2.drm.l
    public int d(r1 r1Var) {
        int iM = ((p) p2.a.e(this.f4485r)).m();
        DrmInitData drmInitData = r1Var.f17541u;
        if (drmInitData != null) {
            if (v(drmInitData)) {
                return iM;
            }
            return 1;
        }
        if (m0.y0(this.f4475h, v.k(r1Var.f17538r)) != -1) {
            return iM;
        }
        return 0;
    }

    @Override // com.google.android.exoplayer2.drm.l
    public void e(Looper looper, u1 u1Var) {
        z(looper);
        this.f4492y = u1Var;
    }
}
