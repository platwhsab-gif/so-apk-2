package k1;

import k1.i0;
import v0.r1;

/* loaded from: classes.dex */
public final class r implements m {

    /* renamed from: b, reason: collision with root package name */
    private a1.e0 f13861b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f13862c;

    /* renamed from: e, reason: collision with root package name */
    private int f13864e;

    /* renamed from: f, reason: collision with root package name */
    private int f13865f;

    /* renamed from: a, reason: collision with root package name */
    private final p2.a0 f13860a = new p2.a0(10);

    /* renamed from: d, reason: collision with root package name */
    private long f13863d = -9223372036854775807L;

    @Override // k1.m
    public void b() {
        this.f13862c = false;
        this.f13863d = -9223372036854775807L;
    }

    @Override // k1.m
    public void c(p2.a0 a0Var) {
        p2.a.h(this.f13861b);
        if (this.f13862c) {
            int iA = a0Var.a();
            int i8 = this.f13865f;
            if (i8 < 10) {
                int iMin = Math.min(iA, 10 - i8);
                System.arraycopy(a0Var.d(), a0Var.e(), this.f13860a.d(), this.f13865f, iMin);
                if (this.f13865f + iMin == 10) {
                    this.f13860a.O(0);
                    if (73 != this.f13860a.C() || 68 != this.f13860a.C() || 51 != this.f13860a.C()) {
                        p2.r.i("Id3Reader", "Discarding invalid ID3 tag");
                        this.f13862c = false;
                        return;
                    } else {
                        this.f13860a.P(3);
                        this.f13864e = this.f13860a.B() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iA, this.f13864e - this.f13865f);
            this.f13861b.d(a0Var, iMin2);
            this.f13865f += iMin2;
        }
    }

    @Override // k1.m
    public void d() {
        int i8;
        p2.a.h(this.f13861b);
        if (this.f13862c && (i8 = this.f13864e) != 0 && this.f13865f == i8) {
            long j8 = this.f13863d;
            if (j8 != -9223372036854775807L) {
                this.f13861b.f(j8, 1, i8, 0, null);
            }
            this.f13862c = false;
        }
    }

    @Override // k1.m
    public void e(a1.n nVar, i0.d dVar) {
        dVar.a();
        a1.e0 e0VarD = nVar.d(dVar.c(), 5);
        this.f13861b = e0VarD;
        e0VarD.b(new r1.b().S(dVar.b()).e0("application/id3").E());
    }

    @Override // k1.m
    public void f(long j8, int i8) {
        if ((i8 & 4) == 0) {
            return;
        }
        this.f13862c = true;
        if (j8 != -9223372036854775807L) {
            this.f13863d = j8;
        }
        this.f13864e = 0;
        this.f13865f = 0;
    }
}
