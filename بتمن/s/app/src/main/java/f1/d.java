package f1;

import a1.b0;
import a1.c0;
import a1.e0;
import a1.n;

/* loaded from: classes.dex */
public final class d implements n {

    /* renamed from: g, reason: collision with root package name */
    private final long f11488g;

    /* renamed from: h, reason: collision with root package name */
    private final n f11489h;

    class a implements b0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ b0 f11490a;

        a(b0 b0Var) {
            this.f11490a = b0Var;
        }

        @Override // a1.b0
        public boolean g() {
            return this.f11490a.g();
        }

        @Override // a1.b0
        public b0.a i(long j8) {
            b0.a aVarI = this.f11490a.i(j8);
            c0 c0Var = aVarI.f97a;
            c0 c0Var2 = new c0(c0Var.f102a, c0Var.f103b + d.this.f11488g);
            c0 c0Var3 = aVarI.f98b;
            return new b0.a(c0Var2, new c0(c0Var3.f102a, c0Var3.f103b + d.this.f11488g));
        }

        @Override // a1.b0
        public long j() {
            return this.f11490a.j();
        }
    }

    public d(long j8, n nVar) {
        this.f11488g = j8;
        this.f11489h = nVar;
    }

    @Override // a1.n
    public e0 d(int i8, int i9) {
        return this.f11489h.d(i8, i9);
    }

    @Override // a1.n
    public void j(b0 b0Var) {
        this.f11489h.j(new a(b0Var));
    }

    @Override // a1.n
    public void o() {
        this.f11489h.o();
    }
}
