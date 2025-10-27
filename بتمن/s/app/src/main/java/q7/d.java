package q7;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import v7.s;

/* loaded from: classes.dex */
final class d {

    /* renamed from: a, reason: collision with root package name */
    static final c[] f16172a;

    /* renamed from: b, reason: collision with root package name */
    static final Map<v7.f, Integer> f16173b;

    static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final List<c> f16174a;

        /* renamed from: b, reason: collision with root package name */
        private final v7.e f16175b;

        /* renamed from: c, reason: collision with root package name */
        private final int f16176c;

        /* renamed from: d, reason: collision with root package name */
        private int f16177d;

        /* renamed from: e, reason: collision with root package name */
        c[] f16178e;

        /* renamed from: f, reason: collision with root package name */
        int f16179f;

        /* renamed from: g, reason: collision with root package name */
        int f16180g;

        /* renamed from: h, reason: collision with root package name */
        int f16181h;

        a(int i8, int i9, s sVar) {
            this.f16174a = new ArrayList();
            this.f16178e = new c[8];
            this.f16179f = r0.length - 1;
            this.f16180g = 0;
            this.f16181h = 0;
            this.f16176c = i8;
            this.f16177d = i9;
            this.f16175b = v7.l.b(sVar);
        }

        a(int i8, s sVar) {
            this(i8, i8, sVar);
        }

        private void a() {
            int i8 = this.f16177d;
            int i9 = this.f16181h;
            if (i8 < i9) {
                if (i8 == 0) {
                    b();
                } else {
                    d(i9 - i8);
                }
            }
        }

        private void b() {
            Arrays.fill(this.f16178e, (Object) null);
            this.f16179f = this.f16178e.length - 1;
            this.f16180g = 0;
            this.f16181h = 0;
        }

        private int c(int i8) {
            return this.f16179f + 1 + i8;
        }

        private int d(int i8) {
            int i9;
            int i10 = 0;
            if (i8 > 0) {
                int length = this.f16178e.length;
                while (true) {
                    length--;
                    i9 = this.f16179f;
                    if (length < i9 || i8 <= 0) {
                        break;
                    }
                    c[] cVarArr = this.f16178e;
                    i8 -= cVarArr[length].f16171c;
                    this.f16181h -= cVarArr[length].f16171c;
                    this.f16180g--;
                    i10++;
                }
                c[] cVarArr2 = this.f16178e;
                System.arraycopy(cVarArr2, i9 + 1, cVarArr2, i9 + 1 + i10, this.f16180g);
                this.f16179f += i10;
            }
            return i10;
        }

        private v7.f f(int i8) throws IOException {
            c cVar;
            if (!h(i8)) {
                int iC = c(i8 - d.f16172a.length);
                if (iC >= 0) {
                    c[] cVarArr = this.f16178e;
                    if (iC < cVarArr.length) {
                        cVar = cVarArr[iC];
                    }
                }
                throw new IOException("Header index too large " + (i8 + 1));
            }
            cVar = d.f16172a[i8];
            return cVar.f16169a;
        }

        private void g(int i8, c cVar) {
            this.f16174a.add(cVar);
            int i9 = cVar.f16171c;
            if (i8 != -1) {
                i9 -= this.f16178e[c(i8)].f16171c;
            }
            int i10 = this.f16177d;
            if (i9 > i10) {
                b();
                return;
            }
            int iD = d((this.f16181h + i9) - i10);
            if (i8 == -1) {
                int i11 = this.f16180g + 1;
                c[] cVarArr = this.f16178e;
                if (i11 > cVarArr.length) {
                    c[] cVarArr2 = new c[cVarArr.length * 2];
                    System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                    this.f16179f = this.f16178e.length - 1;
                    this.f16178e = cVarArr2;
                }
                int i12 = this.f16179f;
                this.f16179f = i12 - 1;
                this.f16178e[i12] = cVar;
                this.f16180g++;
            } else {
                this.f16178e[i8 + c(i8) + iD] = cVar;
            }
            this.f16181h += i9;
        }

        private boolean h(int i8) {
            return i8 >= 0 && i8 <= d.f16172a.length - 1;
        }

        private int i() throws IOException {
            return this.f16175b.readByte() & 255;
        }

        private void l(int i8) throws IOException {
            if (h(i8)) {
                this.f16174a.add(d.f16172a[i8]);
                return;
            }
            int iC = c(i8 - d.f16172a.length);
            if (iC >= 0) {
                c[] cVarArr = this.f16178e;
                if (iC < cVarArr.length) {
                    this.f16174a.add(cVarArr[iC]);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i8 + 1));
        }

        private void n(int i8) throws IOException {
            g(-1, new c(f(i8), j()));
        }

        private void o() throws IOException {
            g(-1, new c(d.a(j()), j()));
        }

        private void p(int i8) throws IOException {
            this.f16174a.add(new c(f(i8), j()));
        }

        private void q() throws IOException {
            this.f16174a.add(new c(d.a(j()), j()));
        }

        public List<c> e() {
            ArrayList arrayList = new ArrayList(this.f16174a);
            this.f16174a.clear();
            return arrayList;
        }

        v7.f j() throws IOException {
            int i8 = i();
            boolean z8 = (i8 & 128) == 128;
            int iM = m(i8, 127);
            return z8 ? v7.f.p(k.f().c(this.f16175b.G(iM))) : this.f16175b.g(iM);
        }

        void k() throws IOException {
            while (!this.f16175b.m()) {
                int i8 = this.f16175b.readByte() & 255;
                if (i8 == 128) {
                    throw new IOException("index == 0");
                }
                if ((i8 & 128) == 128) {
                    l(m(i8, 127) - 1);
                } else if (i8 == 64) {
                    o();
                } else if ((i8 & 64) == 64) {
                    n(m(i8, 63) - 1);
                } else if ((i8 & 32) == 32) {
                    int iM = m(i8, 31);
                    this.f16177d = iM;
                    if (iM < 0 || iM > this.f16176c) {
                        throw new IOException("Invalid dynamic table size update " + this.f16177d);
                    }
                    a();
                } else if (i8 == 16 || i8 == 0) {
                    q();
                } else {
                    p(m(i8, 15) - 1);
                }
            }
        }

        int m(int i8, int i9) throws IOException {
            int i10 = i8 & i9;
            if (i10 < i9) {
                return i10;
            }
            int i11 = 0;
            while (true) {
                int i12 = i();
                if ((i12 & 128) == 0) {
                    return i9 + (i12 << i11);
                }
                i9 += (i12 & 127) << i11;
                i11 += 7;
            }
        }
    }

    static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final v7.c f16182a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f16183b;

        /* renamed from: c, reason: collision with root package name */
        private int f16184c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f16185d;

        /* renamed from: e, reason: collision with root package name */
        int f16186e;

        /* renamed from: f, reason: collision with root package name */
        int f16187f;

        /* renamed from: g, reason: collision with root package name */
        c[] f16188g;

        /* renamed from: h, reason: collision with root package name */
        int f16189h;

        /* renamed from: i, reason: collision with root package name */
        int f16190i;

        /* renamed from: j, reason: collision with root package name */
        int f16191j;

        b(int i8, boolean z8, v7.c cVar) {
            this.f16184c = Integer.MAX_VALUE;
            this.f16188g = new c[8];
            this.f16189h = r0.length - 1;
            this.f16190i = 0;
            this.f16191j = 0;
            this.f16186e = i8;
            this.f16187f = i8;
            this.f16183b = z8;
            this.f16182a = cVar;
        }

        b(v7.c cVar) {
            this(4096, true, cVar);
        }

        private void a() {
            int i8 = this.f16187f;
            int i9 = this.f16191j;
            if (i8 < i9) {
                if (i8 == 0) {
                    b();
                } else {
                    c(i9 - i8);
                }
            }
        }

        private void b() {
            Arrays.fill(this.f16188g, (Object) null);
            this.f16189h = this.f16188g.length - 1;
            this.f16190i = 0;
            this.f16191j = 0;
        }

        private int c(int i8) {
            int i9;
            int i10 = 0;
            if (i8 > 0) {
                int length = this.f16188g.length;
                while (true) {
                    length--;
                    i9 = this.f16189h;
                    if (length < i9 || i8 <= 0) {
                        break;
                    }
                    c[] cVarArr = this.f16188g;
                    i8 -= cVarArr[length].f16171c;
                    this.f16191j -= cVarArr[length].f16171c;
                    this.f16190i--;
                    i10++;
                }
                c[] cVarArr2 = this.f16188g;
                System.arraycopy(cVarArr2, i9 + 1, cVarArr2, i9 + 1 + i10, this.f16190i);
                c[] cVarArr3 = this.f16188g;
                int i11 = this.f16189h;
                Arrays.fill(cVarArr3, i11 + 1, i11 + 1 + i10, (Object) null);
                this.f16189h += i10;
            }
            return i10;
        }

        private void d(c cVar) {
            int i8 = cVar.f16171c;
            int i9 = this.f16187f;
            if (i8 > i9) {
                b();
                return;
            }
            c((this.f16191j + i8) - i9);
            int i10 = this.f16190i + 1;
            c[] cVarArr = this.f16188g;
            if (i10 > cVarArr.length) {
                c[] cVarArr2 = new c[cVarArr.length * 2];
                System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                this.f16189h = this.f16188g.length - 1;
                this.f16188g = cVarArr2;
            }
            int i11 = this.f16189h;
            this.f16189h = i11 - 1;
            this.f16188g[i11] = cVar;
            this.f16190i++;
            this.f16191j += i8;
        }

        void e(int i8) {
            this.f16186e = i8;
            int iMin = Math.min(i8, 16384);
            int i9 = this.f16187f;
            if (i9 == iMin) {
                return;
            }
            if (iMin < i9) {
                this.f16184c = Math.min(this.f16184c, iMin);
            }
            this.f16185d = true;
            this.f16187f = iMin;
            a();
        }

        void f(v7.f fVar) throws IOException {
            int iU;
            int i8;
            if (!this.f16183b || k.f().e(fVar) >= fVar.u()) {
                iU = fVar.u();
                i8 = 0;
            } else {
                v7.c cVar = new v7.c();
                k.f().d(fVar, cVar);
                fVar = cVar.X();
                iU = fVar.u();
                i8 = 128;
            }
            h(iU, 127, i8);
            this.f16182a.J(fVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        void g(java.util.List<q7.c> r14) throws java.io.IOException {
            /*
                Method dump skipped, instructions count: 231
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: q7.d.b.g(java.util.List):void");
        }

        void h(int i8, int i9, int i10) {
            int i11;
            v7.c cVar;
            if (i8 < i9) {
                cVar = this.f16182a;
                i11 = i8 | i10;
            } else {
                this.f16182a.n(i10 | i9);
                i11 = i8 - i9;
                while (i11 >= 128) {
                    this.f16182a.n(128 | (i11 & 127));
                    i11 >>>= 7;
                }
                cVar = this.f16182a;
            }
            cVar.n(i11);
        }
    }

    static {
        v7.f fVar = c.f16165f;
        v7.f fVar2 = c.f16166g;
        v7.f fVar3 = c.f16167h;
        v7.f fVar4 = c.f16164e;
        f16172a = new c[]{new c(c.f16168i, ""), new c(fVar, "GET"), new c(fVar, "POST"), new c(fVar2, "/"), new c(fVar2, "/index.html"), new c(fVar3, "http"), new c(fVar3, "https"), new c(fVar4, "200"), new c(fVar4, "204"), new c(fVar4, "206"), new c(fVar4, "304"), new c(fVar4, "400"), new c(fVar4, "404"), new c(fVar4, "500"), new c("accept-charset", ""), new c("accept-encoding", "gzip, deflate"), new c("accept-language", ""), new c("accept-ranges", ""), new c("accept", ""), new c("access-control-allow-origin", ""), new c("age", ""), new c("allow", ""), new c("authorization", ""), new c("cache-control", ""), new c("content-disposition", ""), new c("content-encoding", ""), new c("content-language", ""), new c("content-length", ""), new c("content-location", ""), new c("content-range", ""), new c("content-type", ""), new c("cookie", ""), new c("date", ""), new c("etag", ""), new c("expect", ""), new c("expires", ""), new c("from", ""), new c("host", ""), new c("if-match", ""), new c("if-modified-since", ""), new c("if-none-match", ""), new c("if-range", ""), new c("if-unmodified-since", ""), new c("last-modified", ""), new c("link", ""), new c("location", ""), new c("max-forwards", ""), new c("proxy-authenticate", ""), new c("proxy-authorization", ""), new c("range", ""), new c("referer", ""), new c("refresh", ""), new c("retry-after", ""), new c("server", ""), new c("set-cookie", ""), new c("strict-transport-security", ""), new c("transfer-encoding", ""), new c("user-agent", ""), new c("vary", ""), new c("via", ""), new c("www-authenticate", "")};
        f16173b = b();
    }

    static v7.f a(v7.f fVar) throws IOException {
        int iU = fVar.u();
        for (int i8 = 0; i8 < iU; i8++) {
            byte bN = fVar.n(i8);
            if (bN >= 65 && bN <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + fVar.z());
            }
        }
        return fVar;
    }

    private static Map<v7.f, Integer> b() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(f16172a.length);
        int i8 = 0;
        while (true) {
            c[] cVarArr = f16172a;
            if (i8 >= cVarArr.length) {
                return Collections.unmodifiableMap(linkedHashMap);
            }
            if (!linkedHashMap.containsKey(cVarArr[i8].f16169a)) {
                linkedHashMap.put(cVarArr[i8].f16169a, Integer.valueOf(i8));
            }
            i8++;
        }
    }
}
