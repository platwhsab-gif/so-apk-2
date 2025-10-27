package o2;

import android.content.Context;
import android.net.Uri;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import o2.l;
import o2.v;

/* loaded from: classes.dex */
public final class t implements l {

    /* renamed from: a, reason: collision with root package name */
    private final Context f15315a;

    /* renamed from: b, reason: collision with root package name */
    private final List<q0> f15316b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private final l f15317c;

    /* renamed from: d, reason: collision with root package name */
    private l f15318d;

    /* renamed from: e, reason: collision with root package name */
    private l f15319e;

    /* renamed from: f, reason: collision with root package name */
    private l f15320f;

    /* renamed from: g, reason: collision with root package name */
    private l f15321g;

    /* renamed from: h, reason: collision with root package name */
    private l f15322h;

    /* renamed from: i, reason: collision with root package name */
    private l f15323i;

    /* renamed from: j, reason: collision with root package name */
    private l f15324j;

    /* renamed from: k, reason: collision with root package name */
    private l f15325k;

    public static final class a implements l.a {

        /* renamed from: a, reason: collision with root package name */
        private final Context f15326a;

        /* renamed from: b, reason: collision with root package name */
        private final l.a f15327b;

        /* renamed from: c, reason: collision with root package name */
        private q0 f15328c;

        public a(Context context) {
            this(context, new v.b());
        }

        public a(Context context, l.a aVar) {
            this.f15326a = context.getApplicationContext();
            this.f15327b = aVar;
        }

        @Override // o2.l.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public t a() {
            t tVar = new t(this.f15326a, this.f15327b.a());
            q0 q0Var = this.f15328c;
            if (q0Var != null) {
                tVar.c(q0Var);
            }
            return tVar;
        }
    }

    public t(Context context, l lVar) {
        this.f15315a = context.getApplicationContext();
        this.f15317c = (l) p2.a.e(lVar);
    }

    private void o(l lVar) {
        for (int i8 = 0; i8 < this.f15316b.size(); i8++) {
            lVar.c(this.f15316b.get(i8));
        }
    }

    private l p() {
        if (this.f15319e == null) {
            c cVar = new c(this.f15315a);
            this.f15319e = cVar;
            o(cVar);
        }
        return this.f15319e;
    }

    private l q() {
        if (this.f15320f == null) {
            h hVar = new h(this.f15315a);
            this.f15320f = hVar;
            o(hVar);
        }
        return this.f15320f;
    }

    private l r() {
        if (this.f15323i == null) {
            j jVar = new j();
            this.f15323i = jVar;
            o(jVar);
        }
        return this.f15323i;
    }

    private l s() {
        if (this.f15318d == null) {
            z zVar = new z();
            this.f15318d = zVar;
            o(zVar);
        }
        return this.f15318d;
    }

    private l t() {
        if (this.f15324j == null) {
            l0 l0Var = new l0(this.f15315a);
            this.f15324j = l0Var;
            o(l0Var);
        }
        return this.f15324j;
    }

    private l u() {
        if (this.f15321g == null) {
            try {
                l lVar = (l) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(new Class[0]).newInstance(new Object[0]);
                this.f15321g = lVar;
                o(lVar);
            } catch (ClassNotFoundException unused) {
                p2.r.i("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e8) {
                throw new RuntimeException("Error instantiating RTMP extension", e8);
            }
            if (this.f15321g == null) {
                this.f15321g = this.f15317c;
            }
        }
        return this.f15321g;
    }

    private l v() {
        if (this.f15322h == null) {
            r0 r0Var = new r0();
            this.f15322h = r0Var;
            o(r0Var);
        }
        return this.f15322h;
    }

    private void w(l lVar, q0 q0Var) {
        if (lVar != null) {
            lVar.c(q0Var);
        }
    }

    @Override // o2.l
    public Uri U0() {
        l lVar = this.f15325k;
        if (lVar == null) {
            return null;
        }
        return lVar.U0();
    }

    @Override // o2.l
    public void c(q0 q0Var) {
        p2.a.e(q0Var);
        this.f15317c.c(q0Var);
        this.f15316b.add(q0Var);
        w(this.f15318d, q0Var);
        w(this.f15319e, q0Var);
        w(this.f15320f, q0Var);
        w(this.f15321g, q0Var);
        w(this.f15322h, q0Var);
        w(this.f15323i, q0Var);
        w(this.f15324j, q0Var);
    }

    @Override // o2.l
    public void close() throws IOException {
        l lVar = this.f15325k;
        if (lVar != null) {
            try {
                lVar.close();
            } finally {
                this.f15325k = null;
            }
        }
    }

    @Override // o2.l
    public Map<String, List<String>> i() {
        l lVar = this.f15325k;
        return lVar == null ? Collections.emptyMap() : lVar.i();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    @Override // o2.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long j(o2.p r3) throws java.io.IOException {
        /*
            r2 = this;
            o2.l r0 = r2.f15325k
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            p2.a.f(r0)
            android.net.Uri r0 = r3.f15246a
            java.lang.String r0 = r0.getScheme()
            android.net.Uri r1 = r3.f15246a
            boolean r1 = p2.m0.v0(r1)
            if (r1 == 0) goto L2e
            android.net.Uri r0 = r3.f15246a
            java.lang.String r0 = r0.getPath()
            if (r0 == 0) goto L29
            java.lang.String r1 = "/android_asset/"
            boolean r0 = r0.startsWith(r1)
            if (r0 == 0) goto L29
            goto L36
        L29:
            o2.l r0 = r2.s()
            goto L3a
        L2e:
            java.lang.String r1 = "asset"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L3d
        L36:
            o2.l r0 = r2.p()
        L3a:
            r2.f15325k = r0
            goto L8a
        L3d:
            java.lang.String r1 = "content"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L4a
            o2.l r0 = r2.q()
            goto L3a
        L4a:
            java.lang.String r1 = "rtmp"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L57
            o2.l r0 = r2.u()
            goto L3a
        L57:
            java.lang.String r1 = "udp"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L64
            o2.l r0 = r2.v()
            goto L3a
        L64:
            java.lang.String r1 = "data"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L71
            o2.l r0 = r2.r()
            goto L3a
        L71:
            java.lang.String r1 = "rawresource"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L85
            java.lang.String r1 = "android.resource"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L82
            goto L85
        L82:
            o2.l r0 = r2.f15317c
            goto L3a
        L85:
            o2.l r0 = r2.t()
            goto L3a
        L8a:
            o2.l r0 = r2.f15325k
            long r0 = r0.j(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o2.t.j(o2.p):long");
    }

    @Override // o2.i
    public int read(byte[] bArr, int i8, int i9) throws IOException {
        return ((l) p2.a.e(this.f15325k)).read(bArr, i8, i9);
    }
}
