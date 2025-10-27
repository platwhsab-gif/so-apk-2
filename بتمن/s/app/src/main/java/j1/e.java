package j1;

import a1.m;
import a1.o;
import java.io.IOException;
import java.util.Arrays;
import p2.a0;

/* loaded from: classes.dex */
final class e {

    /* renamed from: a, reason: collision with root package name */
    private final f f13437a = new f();

    /* renamed from: b, reason: collision with root package name */
    private final a0 f13438b = new a0(new byte[65025], 0);

    /* renamed from: c, reason: collision with root package name */
    private int f13439c = -1;

    /* renamed from: d, reason: collision with root package name */
    private int f13440d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f13441e;

    e() {
    }

    private int a(int i8) {
        int i9;
        int i10 = 0;
        this.f13440d = 0;
        do {
            int i11 = this.f13440d;
            int i12 = i8 + i11;
            f fVar = this.f13437a;
            if (i12 >= fVar.f13448g) {
                break;
            }
            int[] iArr = fVar.f13451j;
            this.f13440d = i11 + 1;
            i9 = iArr[i11 + i8];
            i10 += i9;
        } while (i9 == 255);
        return i10;
    }

    public f b() {
        return this.f13437a;
    }

    public a0 c() {
        return this.f13438b;
    }

    public boolean d(m mVar) throws IOException {
        int i8;
        p2.a.f(mVar != null);
        if (this.f13441e) {
            this.f13441e = false;
            this.f13438b.K(0);
        }
        while (!this.f13441e) {
            if (this.f13439c < 0) {
                if (!this.f13437a.c(mVar) || !this.f13437a.a(mVar, true)) {
                    return false;
                }
                f fVar = this.f13437a;
                int iA = fVar.f13449h;
                if ((fVar.f13443b & 1) == 1 && this.f13438b.f() == 0) {
                    iA += a(0);
                    i8 = this.f13440d + 0;
                } else {
                    i8 = 0;
                }
                if (!o.e(mVar, iA)) {
                    return false;
                }
                this.f13439c = i8;
            }
            int iA2 = a(this.f13439c);
            int i9 = this.f13439c + this.f13440d;
            if (iA2 > 0) {
                a0 a0Var = this.f13438b;
                a0Var.c(a0Var.f() + iA2);
                if (!o.d(mVar, this.f13438b.d(), this.f13438b.f(), iA2)) {
                    return false;
                }
                a0 a0Var2 = this.f13438b;
                a0Var2.N(a0Var2.f() + iA2);
                this.f13441e = this.f13437a.f13451j[i9 + (-1)] != 255;
            }
            if (i9 == this.f13437a.f13448g) {
                i9 = -1;
            }
            this.f13439c = i9;
        }
        return true;
    }

    public void e() {
        this.f13437a.b();
        this.f13438b.K(0);
        this.f13439c = -1;
        this.f13441e = false;
    }

    public void f() {
        if (this.f13438b.d().length == 65025) {
            return;
        }
        a0 a0Var = this.f13438b;
        a0Var.M(Arrays.copyOf(a0Var.d(), Math.max(65025, this.f13438b.f())), this.f13438b.f());
    }
}
