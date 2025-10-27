package j1;

import a1.b0;
import a1.c0;
import a1.m;
import a1.o;
import java.io.EOFException;
import java.io.IOException;
import p2.m0;

/* loaded from: classes.dex */
final class a implements g {

    /* renamed from: a, reason: collision with root package name */
    private final f f13413a;

    /* renamed from: b, reason: collision with root package name */
    private final long f13414b;

    /* renamed from: c, reason: collision with root package name */
    private final long f13415c;

    /* renamed from: d, reason: collision with root package name */
    private final i f13416d;

    /* renamed from: e, reason: collision with root package name */
    private int f13417e;

    /* renamed from: f, reason: collision with root package name */
    private long f13418f;

    /* renamed from: g, reason: collision with root package name */
    private long f13419g;

    /* renamed from: h, reason: collision with root package name */
    private long f13420h;

    /* renamed from: i, reason: collision with root package name */
    private long f13421i;

    /* renamed from: j, reason: collision with root package name */
    private long f13422j;

    /* renamed from: k, reason: collision with root package name */
    private long f13423k;

    /* renamed from: l, reason: collision with root package name */
    private long f13424l;

    private final class b implements b0 {
        private b() {
        }

        @Override // a1.b0
        public boolean g() {
            return true;
        }

        @Override // a1.b0
        public b0.a i(long j8) {
            return new b0.a(new c0(j8, m0.r((a.this.f13414b + ((a.this.f13416d.c(j8) * (a.this.f13415c - a.this.f13414b)) / a.this.f13418f)) - 30000, a.this.f13414b, a.this.f13415c - 1)));
        }

        @Override // a1.b0
        public long j() {
            return a.this.f13416d.b(a.this.f13418f);
        }
    }

    public a(i iVar, long j8, long j9, long j10, long j11, boolean z8) {
        p2.a.a(j8 >= 0 && j9 > j8);
        this.f13416d = iVar;
        this.f13414b = j8;
        this.f13415c = j9;
        if (j10 == j9 - j8 || z8) {
            this.f13418f = j11;
            this.f13417e = 4;
        } else {
            this.f13417e = 0;
        }
        this.f13413a = new f();
    }

    private long i(m mVar) throws IOException {
        if (this.f13421i == this.f13422j) {
            return -1L;
        }
        long position = mVar.getPosition();
        if (!this.f13413a.d(mVar, this.f13422j)) {
            long j8 = this.f13421i;
            if (j8 != position) {
                return j8;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.f13413a.a(mVar, false);
        mVar.k();
        long j9 = this.f13420h;
        f fVar = this.f13413a;
        long j10 = fVar.f13444c;
        long j11 = j9 - j10;
        int i8 = fVar.f13449h + fVar.f13450i;
        if (0 <= j11 && j11 < 72000) {
            return -1L;
        }
        if (j11 < 0) {
            this.f13422j = position;
            this.f13424l = j10;
        } else {
            this.f13421i = mVar.getPosition() + i8;
            this.f13423k = this.f13413a.f13444c;
        }
        long j12 = this.f13422j;
        long j13 = this.f13421i;
        if (j12 - j13 < 100000) {
            this.f13422j = j13;
            return j13;
        }
        long position2 = mVar.getPosition() - (i8 * (j11 <= 0 ? 2L : 1L));
        long j14 = this.f13422j;
        long j15 = this.f13421i;
        return m0.r(position2 + ((j11 * (j14 - j15)) / (this.f13424l - this.f13423k)), j15, j14 - 1);
    }

    private void k(m mVar) throws IOException {
        while (true) {
            this.f13413a.c(mVar);
            this.f13413a.a(mVar, false);
            f fVar = this.f13413a;
            if (fVar.f13444c > this.f13420h) {
                mVar.k();
                return;
            } else {
                mVar.l(fVar.f13449h + fVar.f13450i);
                this.f13421i = mVar.getPosition();
                this.f13423k = this.f13413a.f13444c;
            }
        }
    }

    @Override // j1.g
    public long b(m mVar) throws IOException {
        int i8 = this.f13417e;
        if (i8 == 0) {
            long position = mVar.getPosition();
            this.f13419g = position;
            this.f13417e = 1;
            long j8 = this.f13415c - 65307;
            if (j8 > position) {
                return j8;
            }
        } else if (i8 != 1) {
            if (i8 == 2) {
                long jI = i(mVar);
                if (jI != -1) {
                    return jI;
                }
                this.f13417e = 3;
            } else if (i8 != 3) {
                if (i8 == 4) {
                    return -1L;
                }
                throw new IllegalStateException();
            }
            k(mVar);
            this.f13417e = 4;
            return -(this.f13423k + 2);
        }
        this.f13418f = j(mVar);
        this.f13417e = 4;
        return this.f13419g;
    }

    @Override // j1.g
    public void c(long j8) {
        this.f13420h = m0.r(j8, 0L, this.f13418f - 1);
        this.f13417e = 2;
        this.f13421i = this.f13414b;
        this.f13422j = this.f13415c;
        this.f13423k = 0L;
        this.f13424l = this.f13418f;
    }

    @Override // j1.g
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public b a() {
        if (this.f13418f != 0) {
            return new b();
        }
        return null;
    }

    long j(m mVar) throws IOException {
        long j8;
        f fVar;
        this.f13413a.b();
        if (!this.f13413a.c(mVar)) {
            throw new EOFException();
        }
        this.f13413a.a(mVar, false);
        f fVar2 = this.f13413a;
        mVar.l(fVar2.f13449h + fVar2.f13450i);
        do {
            j8 = this.f13413a.f13444c;
            f fVar3 = this.f13413a;
            if ((fVar3.f13443b & 4) == 4 || !fVar3.c(mVar) || mVar.getPosition() >= this.f13415c || !this.f13413a.a(mVar, true)) {
                break;
            }
            fVar = this.f13413a;
        } while (o.e(mVar, fVar.f13449h + fVar.f13450i));
        return j8;
    }
}
