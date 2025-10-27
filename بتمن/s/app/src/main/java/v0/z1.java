package v0;

import android.net.Uri;
import android.os.Bundle;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.common.collect.q;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import v0.i;
import v0.z1;

/* loaded from: classes.dex */
public final class z1 implements v0.i {

    /* renamed from: o, reason: collision with root package name */
    public static final z1 f17741o = new c().a();

    /* renamed from: p, reason: collision with root package name */
    public static final i.a<z1> f17742p = new i.a() { // from class: v0.y1
        @Override // v0.i.a
        public final i a(Bundle bundle) {
            return z1.c(bundle);
        }
    };

    /* renamed from: g, reason: collision with root package name */
    public final String f17743g;

    /* renamed from: h, reason: collision with root package name */
    public final h f17744h;

    /* renamed from: i, reason: collision with root package name */
    @Deprecated
    public final i f17745i;

    /* renamed from: j, reason: collision with root package name */
    public final g f17746j;

    /* renamed from: k, reason: collision with root package name */
    public final e2 f17747k;

    /* renamed from: l, reason: collision with root package name */
    public final d f17748l;

    /* renamed from: m, reason: collision with root package name */
    @Deprecated
    public final e f17749m;

    /* renamed from: n, reason: collision with root package name */
    public final j f17750n;

    public static final class b {
    }

    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        private String f17751a;

        /* renamed from: b, reason: collision with root package name */
        private Uri f17752b;

        /* renamed from: c, reason: collision with root package name */
        private String f17753c;

        /* renamed from: d, reason: collision with root package name */
        private d.a f17754d;

        /* renamed from: e, reason: collision with root package name */
        private f.a f17755e;

        /* renamed from: f, reason: collision with root package name */
        private List<StreamKey> f17756f;

        /* renamed from: g, reason: collision with root package name */
        private String f17757g;

        /* renamed from: h, reason: collision with root package name */
        private com.google.common.collect.q<l> f17758h;

        /* renamed from: i, reason: collision with root package name */
        private b f17759i;

        /* renamed from: j, reason: collision with root package name */
        private Object f17760j;

        /* renamed from: k, reason: collision with root package name */
        private e2 f17761k;

        /* renamed from: l, reason: collision with root package name */
        private g.a f17762l;

        /* renamed from: m, reason: collision with root package name */
        private j f17763m;

        public c() {
            this.f17754d = new d.a();
            this.f17755e = new f.a();
            this.f17756f = Collections.emptyList();
            this.f17758h = com.google.common.collect.q.r();
            this.f17762l = new g.a();
            this.f17763m = j.f17817j;
        }

        private c(z1 z1Var) {
            this();
            this.f17754d = z1Var.f17748l.b();
            this.f17751a = z1Var.f17743g;
            this.f17761k = z1Var.f17747k;
            this.f17762l = z1Var.f17746j.b();
            this.f17763m = z1Var.f17750n;
            h hVar = z1Var.f17744h;
            if (hVar != null) {
                this.f17757g = hVar.f17813f;
                this.f17753c = hVar.f17809b;
                this.f17752b = hVar.f17808a;
                this.f17756f = hVar.f17812e;
                this.f17758h = hVar.f17814g;
                this.f17760j = hVar.f17816i;
                f fVar = hVar.f17810c;
                this.f17755e = fVar != null ? fVar.b() : new f.a();
            }
        }

        public z1 a() {
            i iVar;
            p2.a.f(this.f17755e.f17789b == null || this.f17755e.f17788a != null);
            Uri uri = this.f17752b;
            if (uri != null) {
                iVar = new i(uri, this.f17753c, this.f17755e.f17788a != null ? this.f17755e.i() : null, this.f17759i, this.f17756f, this.f17757g, this.f17758h, this.f17760j);
            } else {
                iVar = null;
            }
            String str = this.f17751a;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            e eVarG = this.f17754d.g();
            g gVarF = this.f17762l.f();
            e2 e2Var = this.f17761k;
            if (e2Var == null) {
                e2Var = e2.M;
            }
            return new z1(str2, eVarG, iVar, gVarF, e2Var, this.f17763m);
        }

        public c b(String str) {
            this.f17757g = str;
            return this;
        }

        public c c(String str) {
            this.f17751a = (String) p2.a.e(str);
            return this;
        }

        public c d(String str) {
            this.f17753c = str;
            return this;
        }

        public c e(Object obj) {
            this.f17760j = obj;
            return this;
        }

        public c f(Uri uri) {
            this.f17752b = uri;
            return this;
        }
    }

    public static class d implements v0.i {

        /* renamed from: l, reason: collision with root package name */
        public static final d f17764l = new a().f();

        /* renamed from: m, reason: collision with root package name */
        public static final i.a<e> f17765m = new i.a() { // from class: v0.a2
            @Override // v0.i.a
            public final i a(Bundle bundle) {
                return z1.d.d(bundle);
            }
        };

        /* renamed from: g, reason: collision with root package name */
        public final long f17766g;

        /* renamed from: h, reason: collision with root package name */
        public final long f17767h;

        /* renamed from: i, reason: collision with root package name */
        public final boolean f17768i;

        /* renamed from: j, reason: collision with root package name */
        public final boolean f17769j;

        /* renamed from: k, reason: collision with root package name */
        public final boolean f17770k;

        public static final class a {

            /* renamed from: a, reason: collision with root package name */
            private long f17771a;

            /* renamed from: b, reason: collision with root package name */
            private long f17772b;

            /* renamed from: c, reason: collision with root package name */
            private boolean f17773c;

            /* renamed from: d, reason: collision with root package name */
            private boolean f17774d;

            /* renamed from: e, reason: collision with root package name */
            private boolean f17775e;

            public a() {
                this.f17772b = Long.MIN_VALUE;
            }

            private a(d dVar) {
                this.f17771a = dVar.f17766g;
                this.f17772b = dVar.f17767h;
                this.f17773c = dVar.f17768i;
                this.f17774d = dVar.f17769j;
                this.f17775e = dVar.f17770k;
            }

            public d f() {
                return g();
            }

            @Deprecated
            public e g() {
                return new e(this);
            }

            public a h(long j8) {
                p2.a.a(j8 == Long.MIN_VALUE || j8 >= 0);
                this.f17772b = j8;
                return this;
            }

            public a i(boolean z8) {
                this.f17774d = z8;
                return this;
            }

            public a j(boolean z8) {
                this.f17773c = z8;
                return this;
            }

            public a k(long j8) {
                p2.a.a(j8 >= 0);
                this.f17771a = j8;
                return this;
            }

            public a l(boolean z8) {
                this.f17775e = z8;
                return this;
            }
        }

        private d(a aVar) {
            this.f17766g = aVar.f17771a;
            this.f17767h = aVar.f17772b;
            this.f17768i = aVar.f17773c;
            this.f17769j = aVar.f17774d;
            this.f17770k = aVar.f17775e;
        }

        private static String c(int i8) {
            return Integer.toString(i8, 36);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ e d(Bundle bundle) {
            return new a().k(bundle.getLong(c(0), 0L)).h(bundle.getLong(c(1), Long.MIN_VALUE)).j(bundle.getBoolean(c(2), false)).i(bundle.getBoolean(c(3), false)).l(bundle.getBoolean(c(4), false)).g();
        }

        public a b() {
            return new a();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f17766g == dVar.f17766g && this.f17767h == dVar.f17767h && this.f17768i == dVar.f17768i && this.f17769j == dVar.f17769j && this.f17770k == dVar.f17770k;
        }

        public int hashCode() {
            long j8 = this.f17766g;
            int i8 = ((int) (j8 ^ (j8 >>> 32))) * 31;
            long j9 = this.f17767h;
            return ((((((i8 + ((int) (j9 ^ (j9 >>> 32)))) * 31) + (this.f17768i ? 1 : 0)) * 31) + (this.f17769j ? 1 : 0)) * 31) + (this.f17770k ? 1 : 0);
        }
    }

    @Deprecated
    public static final class e extends d {

        /* renamed from: n, reason: collision with root package name */
        public static final e f17776n = new d.a().g();

        private e(d.a aVar) {
            super(aVar);
        }
    }

    public static final class f {

        /* renamed from: a, reason: collision with root package name */
        public final UUID f17777a;

        /* renamed from: b, reason: collision with root package name */
        @Deprecated
        public final UUID f17778b;

        /* renamed from: c, reason: collision with root package name */
        public final Uri f17779c;

        /* renamed from: d, reason: collision with root package name */
        @Deprecated
        public final com.google.common.collect.r<String, String> f17780d;

        /* renamed from: e, reason: collision with root package name */
        public final com.google.common.collect.r<String, String> f17781e;

        /* renamed from: f, reason: collision with root package name */
        public final boolean f17782f;

        /* renamed from: g, reason: collision with root package name */
        public final boolean f17783g;

        /* renamed from: h, reason: collision with root package name */
        public final boolean f17784h;

        /* renamed from: i, reason: collision with root package name */
        @Deprecated
        public final com.google.common.collect.q<Integer> f17785i;

        /* renamed from: j, reason: collision with root package name */
        public final com.google.common.collect.q<Integer> f17786j;

        /* renamed from: k, reason: collision with root package name */
        private final byte[] f17787k;

        public static final class a {

            /* renamed from: a, reason: collision with root package name */
            private UUID f17788a;

            /* renamed from: b, reason: collision with root package name */
            private Uri f17789b;

            /* renamed from: c, reason: collision with root package name */
            private com.google.common.collect.r<String, String> f17790c;

            /* renamed from: d, reason: collision with root package name */
            private boolean f17791d;

            /* renamed from: e, reason: collision with root package name */
            private boolean f17792e;

            /* renamed from: f, reason: collision with root package name */
            private boolean f17793f;

            /* renamed from: g, reason: collision with root package name */
            private com.google.common.collect.q<Integer> f17794g;

            /* renamed from: h, reason: collision with root package name */
            private byte[] f17795h;

            @Deprecated
            private a() {
                this.f17790c = com.google.common.collect.r.j();
                this.f17794g = com.google.common.collect.q.r();
            }

            private a(f fVar) {
                this.f17788a = fVar.f17777a;
                this.f17789b = fVar.f17779c;
                this.f17790c = fVar.f17781e;
                this.f17791d = fVar.f17782f;
                this.f17792e = fVar.f17783g;
                this.f17793f = fVar.f17784h;
                this.f17794g = fVar.f17786j;
                this.f17795h = fVar.f17787k;
            }

            public f i() {
                return new f(this);
            }
        }

        private f(a aVar) {
            p2.a.f((aVar.f17793f && aVar.f17789b == null) ? false : true);
            UUID uuid = (UUID) p2.a.e(aVar.f17788a);
            this.f17777a = uuid;
            this.f17778b = uuid;
            this.f17779c = aVar.f17789b;
            this.f17780d = aVar.f17790c;
            this.f17781e = aVar.f17790c;
            this.f17782f = aVar.f17791d;
            this.f17784h = aVar.f17793f;
            this.f17783g = aVar.f17792e;
            this.f17785i = aVar.f17794g;
            this.f17786j = aVar.f17794g;
            this.f17787k = aVar.f17795h != null ? Arrays.copyOf(aVar.f17795h, aVar.f17795h.length) : null;
        }

        public a b() {
            return new a();
        }

        public byte[] c() {
            byte[] bArr = this.f17787k;
            if (bArr != null) {
                return Arrays.copyOf(bArr, bArr.length);
            }
            return null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return this.f17777a.equals(fVar.f17777a) && p2.m0.c(this.f17779c, fVar.f17779c) && p2.m0.c(this.f17781e, fVar.f17781e) && this.f17782f == fVar.f17782f && this.f17784h == fVar.f17784h && this.f17783g == fVar.f17783g && this.f17786j.equals(fVar.f17786j) && Arrays.equals(this.f17787k, fVar.f17787k);
        }

        public int hashCode() {
            int iHashCode = this.f17777a.hashCode() * 31;
            Uri uri = this.f17779c;
            return ((((((((((((iHashCode + (uri != null ? uri.hashCode() : 0)) * 31) + this.f17781e.hashCode()) * 31) + (this.f17782f ? 1 : 0)) * 31) + (this.f17784h ? 1 : 0)) * 31) + (this.f17783g ? 1 : 0)) * 31) + this.f17786j.hashCode()) * 31) + Arrays.hashCode(this.f17787k);
        }
    }

    public static final class g implements v0.i {

        /* renamed from: l, reason: collision with root package name */
        public static final g f17796l = new a().f();

        /* renamed from: m, reason: collision with root package name */
        public static final i.a<g> f17797m = new i.a() { // from class: v0.b2
            @Override // v0.i.a
            public final i a(Bundle bundle) {
                return z1.g.d(bundle);
            }
        };

        /* renamed from: g, reason: collision with root package name */
        public final long f17798g;

        /* renamed from: h, reason: collision with root package name */
        public final long f17799h;

        /* renamed from: i, reason: collision with root package name */
        public final long f17800i;

        /* renamed from: j, reason: collision with root package name */
        public final float f17801j;

        /* renamed from: k, reason: collision with root package name */
        public final float f17802k;

        public static final class a {

            /* renamed from: a, reason: collision with root package name */
            private long f17803a;

            /* renamed from: b, reason: collision with root package name */
            private long f17804b;

            /* renamed from: c, reason: collision with root package name */
            private long f17805c;

            /* renamed from: d, reason: collision with root package name */
            private float f17806d;

            /* renamed from: e, reason: collision with root package name */
            private float f17807e;

            public a() {
                this.f17803a = -9223372036854775807L;
                this.f17804b = -9223372036854775807L;
                this.f17805c = -9223372036854775807L;
                this.f17806d = -3.4028235E38f;
                this.f17807e = -3.4028235E38f;
            }

            private a(g gVar) {
                this.f17803a = gVar.f17798g;
                this.f17804b = gVar.f17799h;
                this.f17805c = gVar.f17800i;
                this.f17806d = gVar.f17801j;
                this.f17807e = gVar.f17802k;
            }

            public g f() {
                return new g(this);
            }

            public a g(long j8) {
                this.f17805c = j8;
                return this;
            }

            public a h(float f8) {
                this.f17807e = f8;
                return this;
            }

            public a i(long j8) {
                this.f17804b = j8;
                return this;
            }

            public a j(float f8) {
                this.f17806d = f8;
                return this;
            }

            public a k(long j8) {
                this.f17803a = j8;
                return this;
            }
        }

        @Deprecated
        public g(long j8, long j9, long j10, float f8, float f9) {
            this.f17798g = j8;
            this.f17799h = j9;
            this.f17800i = j10;
            this.f17801j = f8;
            this.f17802k = f9;
        }

        private g(a aVar) {
            this(aVar.f17803a, aVar.f17804b, aVar.f17805c, aVar.f17806d, aVar.f17807e);
        }

        private static String c(int i8) {
            return Integer.toString(i8, 36);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ g d(Bundle bundle) {
            return new g(bundle.getLong(c(0), -9223372036854775807L), bundle.getLong(c(1), -9223372036854775807L), bundle.getLong(c(2), -9223372036854775807L), bundle.getFloat(c(3), -3.4028235E38f), bundle.getFloat(c(4), -3.4028235E38f));
        }

        public a b() {
            return new a();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return this.f17798g == gVar.f17798g && this.f17799h == gVar.f17799h && this.f17800i == gVar.f17800i && this.f17801j == gVar.f17801j && this.f17802k == gVar.f17802k;
        }

        public int hashCode() {
            long j8 = this.f17798g;
            long j9 = this.f17799h;
            int i8 = ((((int) (j8 ^ (j8 >>> 32))) * 31) + ((int) (j9 ^ (j9 >>> 32)))) * 31;
            long j10 = this.f17800i;
            int i9 = (i8 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            float f8 = this.f17801j;
            int iFloatToIntBits = (i9 + (f8 != 0.0f ? Float.floatToIntBits(f8) : 0)) * 31;
            float f9 = this.f17802k;
            return iFloatToIntBits + (f9 != 0.0f ? Float.floatToIntBits(f9) : 0);
        }
    }

    public static class h {

        /* renamed from: a, reason: collision with root package name */
        public final Uri f17808a;

        /* renamed from: b, reason: collision with root package name */
        public final String f17809b;

        /* renamed from: c, reason: collision with root package name */
        public final f f17810c;

        /* renamed from: d, reason: collision with root package name */
        public final b f17811d;

        /* renamed from: e, reason: collision with root package name */
        public final List<StreamKey> f17812e;

        /* renamed from: f, reason: collision with root package name */
        public final String f17813f;

        /* renamed from: g, reason: collision with root package name */
        public final com.google.common.collect.q<l> f17814g;

        /* renamed from: h, reason: collision with root package name */
        @Deprecated
        public final List<k> f17815h;

        /* renamed from: i, reason: collision with root package name */
        public final Object f17816i;

        private h(Uri uri, String str, f fVar, b bVar, List<StreamKey> list, String str2, com.google.common.collect.q<l> qVar, Object obj) {
            this.f17808a = uri;
            this.f17809b = str;
            this.f17810c = fVar;
            this.f17812e = list;
            this.f17813f = str2;
            this.f17814g = qVar;
            q.a aVarL = com.google.common.collect.q.l();
            for (int i8 = 0; i8 < qVar.size(); i8++) {
                aVarL.a(qVar.get(i8).a().i());
            }
            this.f17815h = aVarL.h();
            this.f17816i = obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return this.f17808a.equals(hVar.f17808a) && p2.m0.c(this.f17809b, hVar.f17809b) && p2.m0.c(this.f17810c, hVar.f17810c) && p2.m0.c(this.f17811d, hVar.f17811d) && this.f17812e.equals(hVar.f17812e) && p2.m0.c(this.f17813f, hVar.f17813f) && this.f17814g.equals(hVar.f17814g) && p2.m0.c(this.f17816i, hVar.f17816i);
        }

        public int hashCode() {
            int iHashCode = this.f17808a.hashCode() * 31;
            String str = this.f17809b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            f fVar = this.f17810c;
            int iHashCode3 = (((((iHashCode2 + (fVar == null ? 0 : fVar.hashCode())) * 31) + 0) * 31) + this.f17812e.hashCode()) * 31;
            String str2 = this.f17813f;
            int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f17814g.hashCode()) * 31;
            Object obj = this.f17816i;
            return iHashCode4 + (obj != null ? obj.hashCode() : 0);
        }
    }

    @Deprecated
    public static final class i extends h {
        private i(Uri uri, String str, f fVar, b bVar, List<StreamKey> list, String str2, com.google.common.collect.q<l> qVar, Object obj) {
            super(uri, str, fVar, bVar, list, str2, qVar, obj);
        }
    }

    public static final class j implements v0.i {

        /* renamed from: j, reason: collision with root package name */
        public static final j f17817j = new a().d();

        /* renamed from: k, reason: collision with root package name */
        public static final i.a<j> f17818k = new i.a() { // from class: v0.c2
            @Override // v0.i.a
            public final i a(Bundle bundle) {
                return z1.j.c(bundle);
            }
        };

        /* renamed from: g, reason: collision with root package name */
        public final Uri f17819g;

        /* renamed from: h, reason: collision with root package name */
        public final String f17820h;

        /* renamed from: i, reason: collision with root package name */
        public final Bundle f17821i;

        public static final class a {

            /* renamed from: a, reason: collision with root package name */
            private Uri f17822a;

            /* renamed from: b, reason: collision with root package name */
            private String f17823b;

            /* renamed from: c, reason: collision with root package name */
            private Bundle f17824c;

            public j d() {
                return new j(this);
            }

            public a e(Bundle bundle) {
                this.f17824c = bundle;
                return this;
            }

            public a f(Uri uri) {
                this.f17822a = uri;
                return this;
            }

            public a g(String str) {
                this.f17823b = str;
                return this;
            }
        }

        private j(a aVar) {
            this.f17819g = aVar.f17822a;
            this.f17820h = aVar.f17823b;
            this.f17821i = aVar.f17824c;
        }

        private static String b(int i8) {
            return Integer.toString(i8, 36);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ j c(Bundle bundle) {
            return new a().f((Uri) bundle.getParcelable(b(0))).g(bundle.getString(b(1))).e(bundle.getBundle(b(2))).d();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return p2.m0.c(this.f17819g, jVar.f17819g) && p2.m0.c(this.f17820h, jVar.f17820h);
        }

        public int hashCode() {
            Uri uri = this.f17819g;
            int iHashCode = (uri == null ? 0 : uri.hashCode()) * 31;
            String str = this.f17820h;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }
    }

    @Deprecated
    public static final class k extends l {
        private k(l.a aVar) {
            super(aVar);
        }
    }

    public static class l {

        /* renamed from: a, reason: collision with root package name */
        public final Uri f17825a;

        /* renamed from: b, reason: collision with root package name */
        public final String f17826b;

        /* renamed from: c, reason: collision with root package name */
        public final String f17827c;

        /* renamed from: d, reason: collision with root package name */
        public final int f17828d;

        /* renamed from: e, reason: collision with root package name */
        public final int f17829e;

        /* renamed from: f, reason: collision with root package name */
        public final String f17830f;

        /* renamed from: g, reason: collision with root package name */
        public final String f17831g;

        public static final class a {

            /* renamed from: a, reason: collision with root package name */
            private Uri f17832a;

            /* renamed from: b, reason: collision with root package name */
            private String f17833b;

            /* renamed from: c, reason: collision with root package name */
            private String f17834c;

            /* renamed from: d, reason: collision with root package name */
            private int f17835d;

            /* renamed from: e, reason: collision with root package name */
            private int f17836e;

            /* renamed from: f, reason: collision with root package name */
            private String f17837f;

            /* renamed from: g, reason: collision with root package name */
            private String f17838g;

            private a(l lVar) {
                this.f17832a = lVar.f17825a;
                this.f17833b = lVar.f17826b;
                this.f17834c = lVar.f17827c;
                this.f17835d = lVar.f17828d;
                this.f17836e = lVar.f17829e;
                this.f17837f = lVar.f17830f;
                this.f17838g = lVar.f17831g;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public k i() {
                return new k(this);
            }
        }

        private l(a aVar) {
            this.f17825a = aVar.f17832a;
            this.f17826b = aVar.f17833b;
            this.f17827c = aVar.f17834c;
            this.f17828d = aVar.f17835d;
            this.f17829e = aVar.f17836e;
            this.f17830f = aVar.f17837f;
            this.f17831g = aVar.f17838g;
        }

        public a a() {
            return new a();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof l)) {
                return false;
            }
            l lVar = (l) obj;
            return this.f17825a.equals(lVar.f17825a) && p2.m0.c(this.f17826b, lVar.f17826b) && p2.m0.c(this.f17827c, lVar.f17827c) && this.f17828d == lVar.f17828d && this.f17829e == lVar.f17829e && p2.m0.c(this.f17830f, lVar.f17830f) && p2.m0.c(this.f17831g, lVar.f17831g);
        }

        public int hashCode() {
            int iHashCode = this.f17825a.hashCode() * 31;
            String str = this.f17826b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f17827c;
            int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f17828d) * 31) + this.f17829e) * 31;
            String str3 = this.f17830f;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f17831g;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }
    }

    private z1(String str, e eVar, i iVar, g gVar, e2 e2Var, j jVar) {
        this.f17743g = str;
        this.f17744h = iVar;
        this.f17745i = iVar;
        this.f17746j = gVar;
        this.f17747k = e2Var;
        this.f17748l = eVar;
        this.f17749m = eVar;
        this.f17750n = jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static z1 c(Bundle bundle) {
        String str = (String) p2.a.e(bundle.getString(e(0), ""));
        Bundle bundle2 = bundle.getBundle(e(1));
        g gVar = bundle2 == null ? g.f17796l : (g) g.f17797m.a(bundle2);
        Bundle bundle3 = bundle.getBundle(e(2));
        e2 e2Var = bundle3 == null ? e2.M : (e2) e2.N.a(bundle3);
        Bundle bundle4 = bundle.getBundle(e(3));
        e eVar = bundle4 == null ? e.f17776n : (e) d.f17765m.a(bundle4);
        Bundle bundle5 = bundle.getBundle(e(4));
        return new z1(str, eVar, null, gVar, e2Var, bundle5 == null ? j.f17817j : (j) j.f17818k.a(bundle5));
    }

    public static z1 d(Uri uri) {
        return new c().f(uri).a();
    }

    private static String e(int i8) {
        return Integer.toString(i8, 36);
    }

    public c b() {
        return new c();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z1)) {
            return false;
        }
        z1 z1Var = (z1) obj;
        return p2.m0.c(this.f17743g, z1Var.f17743g) && this.f17748l.equals(z1Var.f17748l) && p2.m0.c(this.f17744h, z1Var.f17744h) && p2.m0.c(this.f17746j, z1Var.f17746j) && p2.m0.c(this.f17747k, z1Var.f17747k) && p2.m0.c(this.f17750n, z1Var.f17750n);
    }

    public int hashCode() {
        int iHashCode = this.f17743g.hashCode() * 31;
        h hVar = this.f17744h;
        return ((((((((iHashCode + (hVar != null ? hVar.hashCode() : 0)) * 31) + this.f17746j.hashCode()) * 31) + this.f17748l.hashCode()) * 31) + this.f17747k.hashCode()) * 31) + this.f17750n.hashCode();
    }
}
