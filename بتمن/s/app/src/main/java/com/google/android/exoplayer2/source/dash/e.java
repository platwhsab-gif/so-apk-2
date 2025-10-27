package com.google.android.exoplayer2.source.dash;

import a1.d0;
import a1.e0;
import android.os.Handler;
import android.os.Message;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import o2.i;
import p2.a0;
import p2.m0;
import u1.o0;
import v0.m2;
import v0.r1;
import v0.s1;
import w1.f;

/* loaded from: classes.dex */
public final class e implements Handler.Callback {

    /* renamed from: g, reason: collision with root package name */
    private final o2.b f4772g;

    /* renamed from: h, reason: collision with root package name */
    private final b f4773h;

    /* renamed from: l, reason: collision with root package name */
    private y1.c f4777l;

    /* renamed from: m, reason: collision with root package name */
    private long f4778m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f4779n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f4780o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f4781p;

    /* renamed from: k, reason: collision with root package name */
    private final TreeMap<Long, Long> f4776k = new TreeMap<>();

    /* renamed from: j, reason: collision with root package name */
    private final Handler f4775j = m0.x(this);

    /* renamed from: i, reason: collision with root package name */
    private final p1.a f4774i = new p1.a();

    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final long f4782a;

        /* renamed from: b, reason: collision with root package name */
        public final long f4783b;

        public a(long j8, long j9) {
            this.f4782a = j8;
            this.f4783b = j9;
        }
    }

    public interface b {
        void a();

        void b(long j8);
    }

    public final class c implements e0 {

        /* renamed from: a, reason: collision with root package name */
        private final o0 f4784a;

        /* renamed from: b, reason: collision with root package name */
        private final s1 f4785b = new s1();

        /* renamed from: c, reason: collision with root package name */
        private final n1.d f4786c = new n1.d();

        /* renamed from: d, reason: collision with root package name */
        private long f4787d = -9223372036854775807L;

        c(o2.b bVar) {
            this.f4784a = o0.l(bVar);
        }

        private n1.d g() {
            this.f4786c.k();
            if (this.f4784a.S(this.f4785b, this.f4786c, 0, false) != -4) {
                return null;
            }
            this.f4786c.w();
            return this.f4786c;
        }

        private void k(long j8, long j9) {
            e.this.f4775j.sendMessage(e.this.f4775j.obtainMessage(1, new a(j8, j9)));
        }

        private void l() {
            while (this.f4784a.K(false)) {
                n1.d dVarG = g();
                if (dVarG != null) {
                    long j8 = dVarG.f18990k;
                    Metadata metadataA = e.this.f4774i.a(dVarG);
                    if (metadataA != null) {
                        EventMessage eventMessage = (EventMessage) metadataA.c(0);
                        if (e.h(eventMessage.f4555g, eventMessage.f4556h)) {
                            m(j8, eventMessage);
                        }
                    }
                }
            }
            this.f4784a.s();
        }

        private void m(long j8, EventMessage eventMessage) {
            long jF = e.f(eventMessage);
            if (jF == -9223372036854775807L) {
                return;
            }
            k(j8, jF);
        }

        @Override // a1.e0
        public void a(a0 a0Var, int i8, int i9) {
            this.f4784a.d(a0Var, i8);
        }

        @Override // a1.e0
        public void b(r1 r1Var) {
            this.f4784a.b(r1Var);
        }

        @Override // a1.e0
        public /* synthetic */ int c(i iVar, int i8, boolean z8) {
            return d0.a(this, iVar, i8, z8);
        }

        @Override // a1.e0
        public /* synthetic */ void d(a0 a0Var, int i8) {
            d0.b(this, a0Var, i8);
        }

        @Override // a1.e0
        public int e(i iVar, int i8, boolean z8, int i9) throws IOException {
            return this.f4784a.c(iVar, i8, z8);
        }

        @Override // a1.e0
        public void f(long j8, int i8, int i9, int i10, e0.a aVar) {
            this.f4784a.f(j8, i8, i9, i10, aVar);
            l();
        }

        public boolean h(long j8) {
            return e.this.j(j8);
        }

        public void i(f fVar) {
            long j8 = this.f4787d;
            if (j8 == -9223372036854775807L || fVar.f18263h > j8) {
                this.f4787d = fVar.f18263h;
            }
            e.this.m(fVar);
        }

        public boolean j(f fVar) {
            long j8 = this.f4787d;
            return e.this.n(j8 != -9223372036854775807L && j8 < fVar.f18262g);
        }

        public void n() {
            this.f4784a.T();
        }
    }

    public e(y1.c cVar, b bVar, o2.b bVar2) {
        this.f4777l = cVar;
        this.f4773h = bVar;
        this.f4772g = bVar2;
    }

    private Map.Entry<Long, Long> e(long j8) {
        return this.f4776k.ceilingEntry(Long.valueOf(j8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long f(EventMessage eventMessage) {
        try {
            return m0.I0(m0.D(eventMessage.f4559k));
        } catch (m2 unused) {
            return -9223372036854775807L;
        }
    }

    private void g(long j8, long j9) {
        Long l8 = this.f4776k.get(Long.valueOf(j9));
        if (l8 != null && l8.longValue() <= j8) {
            return;
        }
        this.f4776k.put(Long.valueOf(j9), Long.valueOf(j8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean h(String str, String str2) {
        return "urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2));
    }

    private void i() {
        if (this.f4779n) {
            this.f4780o = true;
            this.f4779n = false;
            this.f4773h.a();
        }
    }

    private void l() {
        this.f4773h.b(this.f4778m);
    }

    private void p() {
        Iterator<Map.Entry<Long, Long>> it = this.f4776k.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getKey().longValue() < this.f4777l.f19034h) {
                it.remove();
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.f4781p) {
            return true;
        }
        if (message.what != 1) {
            return false;
        }
        a aVar = (a) message.obj;
        g(aVar.f4782a, aVar.f4783b);
        return true;
    }

    boolean j(long j8) {
        y1.c cVar = this.f4777l;
        boolean z8 = false;
        if (!cVar.f19030d) {
            return false;
        }
        if (this.f4780o) {
            return true;
        }
        Map.Entry<Long, Long> entryE = e(cVar.f19034h);
        if (entryE != null && entryE.getValue().longValue() < j8) {
            this.f4778m = entryE.getKey().longValue();
            l();
            z8 = true;
        }
        if (z8) {
            i();
        }
        return z8;
    }

    public c k() {
        return new c(this.f4772g);
    }

    void m(f fVar) {
        this.f4779n = true;
    }

    boolean n(boolean z8) {
        if (!this.f4777l.f19030d) {
            return false;
        }
        if (this.f4780o) {
            return true;
        }
        if (!z8) {
            return false;
        }
        i();
        return true;
    }

    public void o() {
        this.f4781p = true;
        this.f4775j.removeCallbacksAndMessages(null);
    }

    public void q(y1.c cVar) {
        this.f4780o = false;
        this.f4778m = -9223372036854775807L;
        this.f4777l = cVar;
        p();
    }
}
