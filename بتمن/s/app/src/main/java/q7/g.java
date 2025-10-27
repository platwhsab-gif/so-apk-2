package q7;

import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import q7.h;

/* loaded from: classes.dex */
public final class g implements Closeable {
    private static final ExecutorService F = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), l7.c.F("OkHttp Http2Connection", true));
    final m A;
    final Socket B;
    final q7.j C;
    final l D;
    final Set<Integer> E;

    /* renamed from: g, reason: collision with root package name */
    final boolean f16206g;

    /* renamed from: h, reason: collision with root package name */
    final j f16207h;

    /* renamed from: j, reason: collision with root package name */
    final String f16209j;

    /* renamed from: k, reason: collision with root package name */
    int f16210k;

    /* renamed from: l, reason: collision with root package name */
    int f16211l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f16212m;

    /* renamed from: n, reason: collision with root package name */
    private final ScheduledExecutorService f16213n;

    /* renamed from: o, reason: collision with root package name */
    private final ExecutorService f16214o;

    /* renamed from: p, reason: collision with root package name */
    final q7.l f16215p;

    /* renamed from: y, reason: collision with root package name */
    long f16224y;

    /* renamed from: i, reason: collision with root package name */
    final Map<Integer, q7.i> f16208i = new LinkedHashMap();

    /* renamed from: q, reason: collision with root package name */
    private long f16216q = 0;

    /* renamed from: r, reason: collision with root package name */
    private long f16217r = 0;

    /* renamed from: s, reason: collision with root package name */
    private long f16218s = 0;

    /* renamed from: t, reason: collision with root package name */
    private long f16219t = 0;

    /* renamed from: u, reason: collision with root package name */
    private long f16220u = 0;

    /* renamed from: v, reason: collision with root package name */
    private long f16221v = 0;

    /* renamed from: w, reason: collision with root package name */
    private long f16222w = 0;

    /* renamed from: x, reason: collision with root package name */
    long f16223x = 0;

    /* renamed from: z, reason: collision with root package name */
    m f16225z = new m();

    class a extends l7.b {

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f16226h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ q7.b f16227i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, Object[] objArr, int i8, q7.b bVar) {
            super(str, objArr);
            this.f16226h = i8;
            this.f16227i = bVar;
        }

        @Override // l7.b
        public void k() {
            try {
                g.this.j0(this.f16226h, this.f16227i);
            } catch (IOException unused) {
                g.this.F();
            }
        }
    }

    class b extends l7.b {

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f16229h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ long f16230i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, Object[] objArr, int i8, long j8) {
            super(str, objArr);
            this.f16229h = i8;
            this.f16230i = j8;
        }

        @Override // l7.b
        public void k() {
            try {
                g.this.C.K(this.f16229h, this.f16230i);
            } catch (IOException unused) {
                g.this.F();
            }
        }
    }

    class c extends l7.b {
        c(String str, Object... objArr) {
            super(str, objArr);
        }

        @Override // l7.b
        public void k() {
            g.this.i0(false, 2, 0);
        }
    }

    class d extends l7.b {

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f16233h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ List f16234i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, Object[] objArr, int i8, List list) {
            super(str, objArr);
            this.f16233h = i8;
            this.f16234i = list;
        }

        @Override // l7.b
        public void k() {
            if (g.this.f16215p.b(this.f16233h, this.f16234i)) {
                try {
                    g.this.C.y(this.f16233h, q7.b.CANCEL);
                    synchronized (g.this) {
                        g.this.E.remove(Integer.valueOf(this.f16233h));
                    }
                } catch (IOException unused) {
                }
            }
        }
    }

    class e extends l7.b {

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f16236h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ List f16237i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ boolean f16238j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, Object[] objArr, int i8, List list, boolean z8) {
            super(str, objArr);
            this.f16236h = i8;
            this.f16237i = list;
            this.f16238j = z8;
        }

        @Override // l7.b
        public void k() {
            boolean zD = g.this.f16215p.d(this.f16236h, this.f16237i, this.f16238j);
            if (zD) {
                try {
                    g.this.C.y(this.f16236h, q7.b.CANCEL);
                } catch (IOException unused) {
                    return;
                }
            }
            if (zD || this.f16238j) {
                synchronized (g.this) {
                    g.this.E.remove(Integer.valueOf(this.f16236h));
                }
            }
        }
    }

    class f extends l7.b {

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f16240h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ v7.c f16241i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ int f16242j;

        /* renamed from: k, reason: collision with root package name */
        final /* synthetic */ boolean f16243k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(String str, Object[] objArr, int i8, v7.c cVar, int i9, boolean z8) {
            super(str, objArr);
            this.f16240h = i8;
            this.f16241i = cVar;
            this.f16242j = i9;
            this.f16243k = z8;
        }

        @Override // l7.b
        public void k() {
            try {
                boolean zA = g.this.f16215p.a(this.f16240h, this.f16241i, this.f16242j, this.f16243k);
                if (zA) {
                    g.this.C.y(this.f16240h, q7.b.CANCEL);
                }
                if (zA || this.f16243k) {
                    synchronized (g.this) {
                        g.this.E.remove(Integer.valueOf(this.f16240h));
                    }
                }
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: q7.g$g, reason: collision with other inner class name */
    class C0190g extends l7.b {

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f16245h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ q7.b f16246i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0190g(String str, Object[] objArr, int i8, q7.b bVar) {
            super(str, objArr);
            this.f16245h = i8;
            this.f16246i = bVar;
        }

        @Override // l7.b
        public void k() {
            g.this.f16215p.c(this.f16245h, this.f16246i);
            synchronized (g.this) {
                g.this.E.remove(Integer.valueOf(this.f16245h));
            }
        }
    }

    public static class h {

        /* renamed from: a, reason: collision with root package name */
        Socket f16248a;

        /* renamed from: b, reason: collision with root package name */
        String f16249b;

        /* renamed from: c, reason: collision with root package name */
        v7.e f16250c;

        /* renamed from: d, reason: collision with root package name */
        v7.d f16251d;

        /* renamed from: e, reason: collision with root package name */
        j f16252e = j.f16257a;

        /* renamed from: f, reason: collision with root package name */
        q7.l f16253f = q7.l.f16318a;

        /* renamed from: g, reason: collision with root package name */
        boolean f16254g;

        /* renamed from: h, reason: collision with root package name */
        int f16255h;

        public h(boolean z8) {
            this.f16254g = z8;
        }

        public g a() {
            return new g(this);
        }

        public h b(j jVar) {
            this.f16252e = jVar;
            return this;
        }

        public h c(int i8) {
            this.f16255h = i8;
            return this;
        }

        public h d(Socket socket, String str, v7.e eVar, v7.d dVar) {
            this.f16248a = socket;
            this.f16249b = str;
            this.f16250c = eVar;
            this.f16251d = dVar;
            return this;
        }
    }

    final class i extends l7.b {
        i() {
            super("OkHttp %s ping", g.this.f16209j);
        }

        @Override // l7.b
        public void k() {
            boolean z8;
            synchronized (g.this) {
                if (g.this.f16217r < g.this.f16216q) {
                    z8 = true;
                } else {
                    g.h(g.this);
                    z8 = false;
                }
            }
            g gVar = g.this;
            if (z8) {
                gVar.F();
            } else {
                gVar.i0(false, 1, 0);
            }
        }
    }

    public static abstract class j {

        /* renamed from: a, reason: collision with root package name */
        public static final j f16257a = new a();

        class a extends j {
            a() {
            }

            @Override // q7.g.j
            public void c(q7.i iVar) throws IOException {
                iVar.f(q7.b.REFUSED_STREAM);
            }
        }

        public void b(g gVar) {
        }

        public abstract void c(q7.i iVar) throws IOException;
    }

    final class k extends l7.b {

        /* renamed from: h, reason: collision with root package name */
        final boolean f16258h;

        /* renamed from: i, reason: collision with root package name */
        final int f16259i;

        /* renamed from: j, reason: collision with root package name */
        final int f16260j;

        k(boolean z8, int i8, int i9) {
            super("OkHttp %s ping %08x%08x", g.this.f16209j, Integer.valueOf(i8), Integer.valueOf(i9));
            this.f16258h = z8;
            this.f16259i = i8;
            this.f16260j = i9;
        }

        @Override // l7.b
        public void k() {
            g.this.i0(this.f16258h, this.f16259i, this.f16260j);
        }
    }

    class l extends l7.b implements h.b {

        /* renamed from: h, reason: collision with root package name */
        final q7.h f16262h;

        class a extends l7.b {

            /* renamed from: h, reason: collision with root package name */
            final /* synthetic */ q7.i f16264h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(String str, Object[] objArr, q7.i iVar) {
                super(str, objArr);
                this.f16264h = iVar;
            }

            @Override // l7.b
            public void k() {
                try {
                    g.this.f16207h.c(this.f16264h);
                } catch (IOException e8) {
                    r7.g.l().s(4, "Http2Connection.Listener failure for " + g.this.f16209j, e8);
                    try {
                        this.f16264h.f(q7.b.PROTOCOL_ERROR);
                    } catch (IOException unused) {
                    }
                }
            }
        }

        class b extends l7.b {

            /* renamed from: h, reason: collision with root package name */
            final /* synthetic */ boolean f16266h;

            /* renamed from: i, reason: collision with root package name */
            final /* synthetic */ m f16267i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(String str, Object[] objArr, boolean z8, m mVar) {
                super(str, objArr);
                this.f16266h = z8;
                this.f16267i = mVar;
            }

            @Override // l7.b
            public void k() {
                l.this.l(this.f16266h, this.f16267i);
            }
        }

        class c extends l7.b {
            c(String str, Object... objArr) {
                super(str, objArr);
            }

            @Override // l7.b
            public void k() {
                g gVar = g.this;
                gVar.f16207h.b(gVar);
            }
        }

        l(q7.h hVar) {
            super("OkHttp %s", g.this.f16209j);
            this.f16262h = hVar;
        }

        @Override // q7.h.b
        public void a() {
        }

        @Override // q7.h.b
        public void b(int i8, q7.b bVar) {
            if (g.this.a0(i8)) {
                g.this.Z(i8, bVar);
                return;
            }
            q7.i iVarB0 = g.this.b0(i8);
            if (iVarB0 != null) {
                iVarB0.r(bVar);
            }
        }

        @Override // q7.h.b
        public void c(boolean z8, int i8, int i9, List<q7.c> list) {
            if (g.this.a0(i8)) {
                g.this.X(i8, list, z8);
                return;
            }
            synchronized (g.this) {
                q7.i iVarK = g.this.K(i8);
                if (iVarK != null) {
                    iVarK.q(list);
                    if (z8) {
                        iVarK.p();
                        return;
                    }
                    return;
                }
                if (g.this.f16212m) {
                    return;
                }
                g gVar = g.this;
                if (i8 <= gVar.f16210k) {
                    return;
                }
                if (i8 % 2 == gVar.f16211l % 2) {
                    return;
                }
                q7.i iVar = new q7.i(i8, g.this, false, z8, l7.c.G(list));
                g gVar2 = g.this;
                gVar2.f16210k = i8;
                gVar2.f16208i.put(Integer.valueOf(i8), iVar);
                g.F.execute(new a("OkHttp %s stream %d", new Object[]{g.this.f16209j, Integer.valueOf(i8)}, iVar));
            }
        }

        @Override // q7.h.b
        public void d(int i8, long j8) {
            g gVar = g.this;
            if (i8 == 0) {
                synchronized (gVar) {
                    g gVar2 = g.this;
                    gVar2.f16224y += j8;
                    gVar2.notifyAll();
                }
                return;
            }
            q7.i iVarK = gVar.K(i8);
            if (iVarK != null) {
                synchronized (iVarK) {
                    iVarK.c(j8);
                }
            }
        }

        @Override // q7.h.b
        public void e(int i8, q7.b bVar, v7.f fVar) {
            q7.i[] iVarArr;
            fVar.u();
            synchronized (g.this) {
                iVarArr = (q7.i[]) g.this.f16208i.values().toArray(new q7.i[g.this.f16208i.size()]);
                g.this.f16212m = true;
            }
            for (q7.i iVar : iVarArr) {
                if (iVar.i() > i8 && iVar.l()) {
                    iVar.r(q7.b.REFUSED_STREAM);
                    g.this.b0(iVar.i());
                }
            }
        }

        @Override // q7.h.b
        public void f(boolean z8, m mVar) {
            try {
                g.this.f16213n.execute(new b("OkHttp %s ACK Settings", new Object[]{g.this.f16209j}, z8, mVar));
            } catch (RejectedExecutionException unused) {
            }
        }

        @Override // q7.h.b
        public void g(boolean z8, int i8, int i9) {
            if (!z8) {
                try {
                    g.this.f16213n.execute(g.this.new k(true, i8, i9));
                    return;
                } catch (RejectedExecutionException unused) {
                    return;
                }
            }
            synchronized (g.this) {
                try {
                    if (i8 == 1) {
                        g.e(g.this);
                    } else if (i8 == 2) {
                        g.u(g.this);
                    } else if (i8 == 3) {
                        g.y(g.this);
                        g.this.notifyAll();
                    }
                } finally {
                }
            }
        }

        @Override // q7.h.b
        public void h(int i8, int i9, int i10, boolean z8) {
        }

        @Override // q7.h.b
        public void i(int i8, int i9, List<q7.c> list) {
            g.this.Y(i9, list);
        }

        @Override // q7.h.b
        public void j(boolean z8, int i8, v7.e eVar, int i9) throws IOException {
            if (g.this.a0(i8)) {
                g.this.V(i8, eVar, i9, z8);
                return;
            }
            q7.i iVarK = g.this.K(i8);
            if (iVarK == null) {
                g.this.k0(i8, q7.b.PROTOCOL_ERROR);
                long j8 = i9;
                g.this.g0(j8);
                eVar.skip(j8);
                return;
            }
            iVarK.o(eVar, i9);
            if (z8) {
                iVarK.p();
            }
        }

        @Override // l7.b
        protected void k() throws Throwable {
            q7.b bVar;
            q7.b bVar2 = q7.b.INTERNAL_ERROR;
            try {
                try {
                    this.f16262h.e(this);
                    while (this.f16262h.b(false, this)) {
                    }
                    bVar = q7.b.NO_ERROR;
                } catch (IOException unused) {
                    bVar = bVar2;
                } catch (Throwable th) {
                    th = th;
                    bVar = bVar2;
                    try {
                        g.this.C(bVar, bVar2);
                    } catch (IOException unused2) {
                    }
                    l7.c.f(this.f16262h);
                    throw th;
                }
                try {
                    try {
                        g.this.C(bVar, q7.b.CANCEL);
                    } catch (Throwable th2) {
                        th = th2;
                        g.this.C(bVar, bVar2);
                        l7.c.f(this.f16262h);
                        throw th;
                    }
                } catch (IOException unused3) {
                    q7.b bVar3 = q7.b.PROTOCOL_ERROR;
                    g.this.C(bVar3, bVar3);
                    l7.c.f(this.f16262h);
                }
            } catch (IOException unused4) {
            }
            l7.c.f(this.f16262h);
        }

        void l(boolean z8, m mVar) {
            q7.i[] iVarArr;
            long j8;
            synchronized (g.this.C) {
                synchronized (g.this) {
                    int iD = g.this.A.d();
                    if (z8) {
                        g.this.A.a();
                    }
                    g.this.A.h(mVar);
                    int iD2 = g.this.A.d();
                    iVarArr = null;
                    if (iD2 == -1 || iD2 == iD) {
                        j8 = 0;
                    } else {
                        j8 = iD2 - iD;
                        if (!g.this.f16208i.isEmpty()) {
                            iVarArr = (q7.i[]) g.this.f16208i.values().toArray(new q7.i[g.this.f16208i.size()]);
                        }
                    }
                }
                try {
                    g gVar = g.this;
                    gVar.C.a(gVar.A);
                } catch (IOException unused) {
                    g.this.F();
                }
            }
            if (iVarArr != null) {
                for (q7.i iVar : iVarArr) {
                    synchronized (iVar) {
                        iVar.c(j8);
                    }
                }
            }
            g.F.execute(new c("OkHttp %s settings", g.this.f16209j));
        }
    }

    g(h hVar) {
        m mVar = new m();
        this.A = mVar;
        this.E = new LinkedHashSet();
        this.f16215p = hVar.f16253f;
        boolean z8 = hVar.f16254g;
        this.f16206g = z8;
        this.f16207h = hVar.f16252e;
        int i8 = z8 ? 1 : 2;
        this.f16211l = i8;
        if (z8) {
            this.f16211l = i8 + 2;
        }
        if (z8) {
            this.f16225z.i(7, 16777216);
        }
        String str = hVar.f16249b;
        this.f16209j = str;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, l7.c.F(l7.c.q("OkHttp %s Writer", str), false));
        this.f16213n = scheduledThreadPoolExecutor;
        if (hVar.f16255h != 0) {
            i iVar = new i();
            int i9 = hVar.f16255h;
            scheduledThreadPoolExecutor.scheduleAtFixedRate(iVar, i9, i9, TimeUnit.MILLISECONDS);
        }
        this.f16214o = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), l7.c.F(l7.c.q("OkHttp %s Push Observer", str), true));
        mVar.i(7, 65535);
        mVar.i(5, 16384);
        this.f16224y = mVar.d();
        this.B = hVar.f16248a;
        this.C = new q7.j(hVar.f16251d, z8);
        this.D = new l(new q7.h(hVar.f16250c, z8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F() {
        try {
            q7.b bVar = q7.b.PROTOCOL_ERROR;
            C(bVar, bVar);
        } catch (IOException unused) {
        }
    }

    private q7.i N(int i8, List<q7.c> list, boolean z8) throws IOException {
        int i9;
        q7.i iVar;
        boolean z9;
        boolean z10 = !z8;
        synchronized (this.C) {
            synchronized (this) {
                if (this.f16211l > 1073741823) {
                    d0(q7.b.REFUSED_STREAM);
                }
                if (this.f16212m) {
                    throw new q7.a();
                }
                i9 = this.f16211l;
                this.f16211l = i9 + 2;
                iVar = new q7.i(i9, this, z10, false, null);
                z9 = !z8 || this.f16224y == 0 || iVar.f16282b == 0;
                if (iVar.m()) {
                    this.f16208i.put(Integer.valueOf(i9), iVar);
                }
            }
            if (i8 == 0) {
                this.C.F(z10, i9, i8, list);
            } else {
                if (this.f16206g) {
                    throw new IllegalArgumentException("client streams shouldn't have associated stream IDs");
                }
                this.C.u(i8, i9, list);
            }
        }
        if (z9) {
            this.C.flush();
        }
        return iVar;
    }

    private synchronized void W(l7.b bVar) {
        if (!this.f16212m) {
            this.f16214o.execute(bVar);
        }
    }

    static /* synthetic */ long e(g gVar) {
        long j8 = gVar.f16217r;
        gVar.f16217r = 1 + j8;
        return j8;
    }

    static /* synthetic */ long h(g gVar) {
        long j8 = gVar.f16216q;
        gVar.f16216q = 1 + j8;
        return j8;
    }

    static /* synthetic */ long u(g gVar) {
        long j8 = gVar.f16219t;
        gVar.f16219t = 1 + j8;
        return j8;
    }

    static /* synthetic */ long y(g gVar) {
        long j8 = gVar.f16221v;
        gVar.f16221v = 1 + j8;
        return j8;
    }

    void C(q7.b bVar, q7.b bVar2) throws IOException {
        q7.i[] iVarArr = null;
        try {
            d0(bVar);
            e = null;
        } catch (IOException e8) {
            e = e8;
        }
        synchronized (this) {
            if (!this.f16208i.isEmpty()) {
                iVarArr = (q7.i[]) this.f16208i.values().toArray(new q7.i[this.f16208i.size()]);
                this.f16208i.clear();
            }
        }
        if (iVarArr != null) {
            for (q7.i iVar : iVarArr) {
                try {
                    iVar.f(bVar2);
                } catch (IOException e9) {
                    if (e != null) {
                        e = e9;
                    }
                }
            }
        }
        try {
            this.C.close();
        } catch (IOException e10) {
            if (e == null) {
                e = e10;
            }
        }
        try {
            this.B.close();
        } catch (IOException e11) {
            e = e11;
        }
        this.f16213n.shutdown();
        this.f16214o.shutdown();
        if (e != null) {
            throw e;
        }
    }

    synchronized q7.i K(int i8) {
        return this.f16208i.get(Integer.valueOf(i8));
    }

    public synchronized boolean L(long j8) {
        if (this.f16212m) {
            return false;
        }
        if (this.f16219t < this.f16218s) {
            if (j8 >= this.f16222w) {
                return false;
            }
        }
        return true;
    }

    public synchronized int M() {
        return this.A.e(Integer.MAX_VALUE);
    }

    public q7.i U(List<q7.c> list, boolean z8) throws IOException {
        return N(0, list, z8);
    }

    void V(int i8, v7.e eVar, int i9, boolean z8) throws IOException {
        v7.c cVar = new v7.c();
        long j8 = i9;
        eVar.P(j8);
        eVar.p(cVar, j8);
        if (cVar.d0() == j8) {
            W(new f("OkHttp %s Push Data[%s]", new Object[]{this.f16209j, Integer.valueOf(i8)}, i8, cVar, i9, z8));
            return;
        }
        throw new IOException(cVar.d0() + " != " + i9);
    }

    void X(int i8, List<q7.c> list, boolean z8) {
        try {
            W(new e("OkHttp %s Push Headers[%s]", new Object[]{this.f16209j, Integer.valueOf(i8)}, i8, list, z8));
        } catch (RejectedExecutionException unused) {
        }
    }

    void Y(int i8, List<q7.c> list) {
        synchronized (this) {
            if (this.E.contains(Integer.valueOf(i8))) {
                k0(i8, q7.b.PROTOCOL_ERROR);
                return;
            }
            this.E.add(Integer.valueOf(i8));
            try {
                W(new d("OkHttp %s Push Request[%s]", new Object[]{this.f16209j, Integer.valueOf(i8)}, i8, list));
            } catch (RejectedExecutionException unused) {
            }
        }
    }

    void Z(int i8, q7.b bVar) {
        W(new C0190g("OkHttp %s Push Reset[%s]", new Object[]{this.f16209j, Integer.valueOf(i8)}, i8, bVar));
    }

    boolean a0(int i8) {
        return i8 != 0 && (i8 & 1) == 0;
    }

    synchronized q7.i b0(int i8) {
        q7.i iVarRemove;
        iVarRemove = this.f16208i.remove(Integer.valueOf(i8));
        notifyAll();
        return iVarRemove;
    }

    void c0() {
        synchronized (this) {
            long j8 = this.f16219t;
            long j9 = this.f16218s;
            if (j8 < j9) {
                return;
            }
            this.f16218s = j9 + 1;
            this.f16222w = System.nanoTime() + 1000000000;
            try {
                this.f16213n.execute(new c("OkHttp %s ping", this.f16209j));
            } catch (RejectedExecutionException unused) {
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        C(q7.b.NO_ERROR, q7.b.CANCEL);
    }

    public void d0(q7.b bVar) throws IOException {
        synchronized (this.C) {
            synchronized (this) {
                if (this.f16212m) {
                    return;
                }
                this.f16212m = true;
                this.C.l(this.f16210k, bVar, l7.c.f14405a);
            }
        }
    }

    public void e0() throws IOException {
        f0(true);
    }

    void f0(boolean z8) throws IOException {
        if (z8) {
            this.C.b();
            this.C.C(this.f16225z);
            if (this.f16225z.d() != 65535) {
                this.C.K(0, r6 - 65535);
            }
        }
        new Thread(this.D).start();
    }

    public void flush() throws IOException {
        this.C.flush();
    }

    synchronized void g0(long j8) {
        long j9 = this.f16223x + j8;
        this.f16223x = j9;
        if (j9 >= this.f16225z.d() / 2) {
            l0(0, this.f16223x);
            this.f16223x = 0L;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
    
        r3 = java.lang.Math.min((int) java.lang.Math.min(r12, r3), r8.C.r());
        r6 = r3;
        r8.f16224y -= r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h0(int r9, boolean r10, v7.c r11, long r12) throws java.io.IOException {
        /*
            r8 = this;
            r0 = 0
            r1 = 0
            int r3 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r3 != 0) goto Ld
            q7.j r12 = r8.C
            r12.e(r10, r9, r11, r0)
            return
        Ld:
            int r3 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r3 <= 0) goto L67
            monitor-enter(r8)
        L12:
            long r3 = r8.f16224y     // Catch: java.lang.Throwable -> L56 java.lang.InterruptedException -> L58
            int r5 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r5 > 0) goto L30
            java.util.Map<java.lang.Integer, q7.i> r3 = r8.f16208i     // Catch: java.lang.Throwable -> L56 java.lang.InterruptedException -> L58
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L56 java.lang.InterruptedException -> L58
            boolean r3 = r3.containsKey(r4)     // Catch: java.lang.Throwable -> L56 java.lang.InterruptedException -> L58
            if (r3 == 0) goto L28
            r8.wait()     // Catch: java.lang.Throwable -> L56 java.lang.InterruptedException -> L58
            goto L12
        L28:
            java.io.IOException r9 = new java.io.IOException     // Catch: java.lang.Throwable -> L56 java.lang.InterruptedException -> L58
            java.lang.String r10 = "stream closed"
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L56 java.lang.InterruptedException -> L58
            throw r9     // Catch: java.lang.Throwable -> L56 java.lang.InterruptedException -> L58
        L30:
            long r3 = java.lang.Math.min(r12, r3)     // Catch: java.lang.Throwable -> L56
            int r4 = (int) r3     // Catch: java.lang.Throwable -> L56
            q7.j r3 = r8.C     // Catch: java.lang.Throwable -> L56
            int r3 = r3.r()     // Catch: java.lang.Throwable -> L56
            int r3 = java.lang.Math.min(r4, r3)     // Catch: java.lang.Throwable -> L56
            long r4 = r8.f16224y     // Catch: java.lang.Throwable -> L56
            long r6 = (long) r3     // Catch: java.lang.Throwable -> L56
            long r4 = r4 - r6
            r8.f16224y = r4     // Catch: java.lang.Throwable -> L56
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L56
            long r12 = r12 - r6
            q7.j r4 = r8.C
            if (r10 == 0) goto L51
            int r5 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r5 != 0) goto L51
            r5 = 1
            goto L52
        L51:
            r5 = 0
        L52:
            r4.e(r5, r9, r11, r3)
            goto Ld
        L56:
            r9 = move-exception
            goto L65
        L58:
            java.lang.Thread r9 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L56
            r9.interrupt()     // Catch: java.lang.Throwable -> L56
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L56
            r9.<init>()     // Catch: java.lang.Throwable -> L56
            throw r9     // Catch: java.lang.Throwable -> L56
        L65:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L56
            throw r9
        L67:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: q7.g.h0(int, boolean, v7.c, long):void");
    }

    void i0(boolean z8, int i8, int i9) {
        try {
            this.C.t(z8, i8, i9);
        } catch (IOException unused) {
            F();
        }
    }

    void j0(int i8, q7.b bVar) throws IOException {
        this.C.y(i8, bVar);
    }

    void k0(int i8, q7.b bVar) {
        try {
            this.f16213n.execute(new a("OkHttp %s stream %d", new Object[]{this.f16209j, Integer.valueOf(i8)}, i8, bVar));
        } catch (RejectedExecutionException unused) {
        }
    }

    void l0(int i8, long j8) {
        try {
            this.f16213n.execute(new b("OkHttp Window Update %s stream %d", new Object[]{this.f16209j, Integer.valueOf(i8)}, i8, j8));
        } catch (RejectedExecutionException unused) {
        }
    }
}
