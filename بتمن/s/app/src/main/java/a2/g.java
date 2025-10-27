package a2;

import android.net.Uri;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.common.collect.q;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class g extends i {

    /* renamed from: d, reason: collision with root package name */
    public final int f245d;

    /* renamed from: e, reason: collision with root package name */
    public final long f246e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f247f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f248g;

    /* renamed from: h, reason: collision with root package name */
    public final long f249h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f250i;

    /* renamed from: j, reason: collision with root package name */
    public final int f251j;

    /* renamed from: k, reason: collision with root package name */
    public final long f252k;

    /* renamed from: l, reason: collision with root package name */
    public final int f253l;

    /* renamed from: m, reason: collision with root package name */
    public final long f254m;

    /* renamed from: n, reason: collision with root package name */
    public final long f255n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f256o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f257p;

    /* renamed from: q, reason: collision with root package name */
    public final DrmInitData f258q;

    /* renamed from: r, reason: collision with root package name */
    public final List<d> f259r;

    /* renamed from: s, reason: collision with root package name */
    public final List<b> f260s;

    /* renamed from: t, reason: collision with root package name */
    public final Map<Uri, c> f261t;

    /* renamed from: u, reason: collision with root package name */
    public final long f262u;

    /* renamed from: v, reason: collision with root package name */
    public final f f263v;

    public static final class b extends e {

        /* renamed from: r, reason: collision with root package name */
        public final boolean f264r;

        /* renamed from: s, reason: collision with root package name */
        public final boolean f265s;

        public b(String str, d dVar, long j8, int i8, long j9, DrmInitData drmInitData, String str2, String str3, long j10, long j11, boolean z8, boolean z9, boolean z10) {
            super(str, dVar, j8, i8, j9, drmInitData, str2, str3, j10, j11, z8);
            this.f264r = z9;
            this.f265s = z10;
        }

        public b c(long j8, int i8) {
            return new b(this.f271g, this.f272h, this.f273i, i8, j8, this.f276l, this.f277m, this.f278n, this.f279o, this.f280p, this.f281q, this.f264r, this.f265s);
        }
    }

    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public final Uri f266a;

        /* renamed from: b, reason: collision with root package name */
        public final long f267b;

        /* renamed from: c, reason: collision with root package name */
        public final int f268c;

        public c(Uri uri, long j8, int i8) {
            this.f266a = uri;
            this.f267b = j8;
            this.f268c = i8;
        }
    }

    public static final class d extends e {

        /* renamed from: r, reason: collision with root package name */
        public final String f269r;

        /* renamed from: s, reason: collision with root package name */
        public final List<b> f270s;

        public d(String str, long j8, long j9, String str2, String str3) {
            this(str, null, "", 0L, -1, -9223372036854775807L, null, str2, str3, j8, j9, false, q.r());
        }

        public d(String str, d dVar, String str2, long j8, int i8, long j9, DrmInitData drmInitData, String str3, String str4, long j10, long j11, boolean z8, List<b> list) {
            super(str, dVar, j8, i8, j9, drmInitData, str3, str4, j10, j11, z8);
            this.f269r = str2;
            this.f270s = q.n(list);
        }

        public d c(long j8, int i8) {
            ArrayList arrayList = new ArrayList();
            long j9 = j8;
            for (int i9 = 0; i9 < this.f270s.size(); i9++) {
                b bVar = this.f270s.get(i9);
                arrayList.add(bVar.c(j9, i8));
                j9 += bVar.f273i;
            }
            return new d(this.f271g, this.f272h, this.f269r, this.f273i, i8, j8, this.f276l, this.f277m, this.f278n, this.f279o, this.f280p, this.f281q, arrayList);
        }
    }

    public static class e implements Comparable<Long> {

        /* renamed from: g, reason: collision with root package name */
        public final String f271g;

        /* renamed from: h, reason: collision with root package name */
        public final d f272h;

        /* renamed from: i, reason: collision with root package name */
        public final long f273i;

        /* renamed from: j, reason: collision with root package name */
        public final int f274j;

        /* renamed from: k, reason: collision with root package name */
        public final long f275k;

        /* renamed from: l, reason: collision with root package name */
        public final DrmInitData f276l;

        /* renamed from: m, reason: collision with root package name */
        public final String f277m;

        /* renamed from: n, reason: collision with root package name */
        public final String f278n;

        /* renamed from: o, reason: collision with root package name */
        public final long f279o;

        /* renamed from: p, reason: collision with root package name */
        public final long f280p;

        /* renamed from: q, reason: collision with root package name */
        public final boolean f281q;

        private e(String str, d dVar, long j8, int i8, long j9, DrmInitData drmInitData, String str2, String str3, long j10, long j11, boolean z8) {
            this.f271g = str;
            this.f272h = dVar;
            this.f273i = j8;
            this.f274j = i8;
            this.f275k = j9;
            this.f276l = drmInitData;
            this.f277m = str2;
            this.f278n = str3;
            this.f279o = j10;
            this.f280p = j11;
            this.f281q = z8;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(Long l8) {
            if (this.f275k > l8.longValue()) {
                return 1;
            }
            return this.f275k < l8.longValue() ? -1 : 0;
        }
    }

    public static final class f {

        /* renamed from: a, reason: collision with root package name */
        public final long f282a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f283b;

        /* renamed from: c, reason: collision with root package name */
        public final long f284c;

        /* renamed from: d, reason: collision with root package name */
        public final long f285d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f286e;

        public f(long j8, boolean z8, long j9, long j10, boolean z9) {
            this.f282a = j8;
            this.f283b = z8;
            this.f284c = j9;
            this.f285d = j10;
            this.f286e = z9;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public g(int r11, java.lang.String r12, java.util.List<java.lang.String> r13, long r14, boolean r16, long r17, boolean r19, int r20, long r21, int r23, long r24, long r26, boolean r28, boolean r29, boolean r30, com.google.android.exoplayer2.drm.DrmInitData r31, java.util.List<a2.g.d> r32, java.util.List<a2.g.b> r33, a2.g.f r34, java.util.Map<android.net.Uri, a2.g.c> r35) {
        /*
            r10 = this;
            r0 = r10
            r1 = r14
            r3 = r12
            r4 = r13
            r5 = r28
            r10.<init>(r12, r13, r5)
            r3 = r11
            r0.f245d = r3
            r3 = r17
            r0.f249h = r3
            r3 = r16
            r0.f248g = r3
            r3 = r19
            r0.f250i = r3
            r3 = r20
            r0.f251j = r3
            r3 = r21
            r0.f252k = r3
            r3 = r23
            r0.f253l = r3
            r3 = r24
            r0.f254m = r3
            r3 = r26
            r0.f255n = r3
            r3 = r29
            r0.f256o = r3
            r3 = r30
            r0.f257p = r3
            r3 = r31
            r0.f258q = r3
            com.google.common.collect.q r3 = com.google.common.collect.q.n(r32)
            r0.f259r = r3
            com.google.common.collect.q r3 = com.google.common.collect.q.n(r33)
            r0.f260s = r3
            com.google.common.collect.r r3 = com.google.common.collect.r.c(r35)
            r0.f261t = r3
            boolean r3 = r33.isEmpty()
            r4 = 0
            if (r3 != 0) goto L60
            java.lang.Object r3 = com.google.common.collect.t.c(r33)
            a2.g$b r3 = (a2.g.b) r3
        L58:
            long r6 = r3.f275k
            long r8 = r3.f273i
            long r6 = r6 + r8
            r0.f262u = r6
            goto L6f
        L60:
            boolean r3 = r32.isEmpty()
            if (r3 != 0) goto L6d
            java.lang.Object r3 = com.google.common.collect.t.c(r32)
            a2.g$d r3 = (a2.g.d) r3
            goto L58
        L6d:
            r0.f262u = r4
        L6f:
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r3 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r3 != 0) goto L79
            goto L89
        L79:
            int r3 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            long r6 = r0.f262u
            if (r3 < 0) goto L84
            long r6 = java.lang.Math.min(r6, r14)
            goto L89
        L84:
            long r6 = r6 + r1
            long r6 = java.lang.Math.max(r4, r6)
        L89:
            r0.f246e = r6
            int r3 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r3 < 0) goto L91
            r1 = 1
            goto L92
        L91:
            r1 = 0
        L92:
            r0.f247f = r1
            r1 = r34
            r0.f263v = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a2.g.<init>(int, java.lang.String, java.util.List, long, boolean, long, boolean, int, long, int, long, long, boolean, boolean, boolean, com.google.android.exoplayer2.drm.DrmInitData, java.util.List, java.util.List, a2.g$f, java.util.Map):void");
    }

    @Override // t1.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public g a(List<StreamKey> list) {
        return this;
    }

    public g c(long j8, int i8) {
        return new g(this.f245d, this.f308a, this.f309b, this.f246e, this.f248g, j8, true, i8, this.f252k, this.f253l, this.f254m, this.f255n, this.f310c, this.f256o, this.f257p, this.f258q, this.f259r, this.f260s, this.f263v, this.f261t);
    }

    public g d() {
        return this.f256o ? this : new g(this.f245d, this.f308a, this.f309b, this.f246e, this.f248g, this.f249h, this.f250i, this.f251j, this.f252k, this.f253l, this.f254m, this.f255n, this.f310c, true, this.f257p, this.f258q, this.f259r, this.f260s, this.f263v, this.f261t);
    }

    public long e() {
        return this.f249h + this.f262u;
    }

    public boolean f(g gVar) {
        if (gVar == null) {
            return true;
        }
        long j8 = this.f252k;
        long j9 = gVar.f252k;
        if (j8 > j9) {
            return true;
        }
        if (j8 < j9) {
            return false;
        }
        int size = this.f259r.size() - gVar.f259r.size();
        if (size != 0) {
            return size > 0;
        }
        int size2 = this.f260s.size();
        int size3 = gVar.f260s.size();
        if (size2 <= size3) {
            return size2 == size3 && this.f256o && !gVar.f256o;
        }
        return true;
    }
}
