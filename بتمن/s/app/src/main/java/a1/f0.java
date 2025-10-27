package a1;

import a1.e0;
import java.io.IOException;

/* loaded from: classes.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f128a = new byte[10];

    /* renamed from: b, reason: collision with root package name */
    private boolean f129b;

    /* renamed from: c, reason: collision with root package name */
    private int f130c;

    /* renamed from: d, reason: collision with root package name */
    private long f131d;

    /* renamed from: e, reason: collision with root package name */
    private int f132e;

    /* renamed from: f, reason: collision with root package name */
    private int f133f;

    /* renamed from: g, reason: collision with root package name */
    private int f134g;

    public void a(e0 e0Var, e0.a aVar) {
        if (this.f130c > 0) {
            e0Var.f(this.f131d, this.f132e, this.f133f, this.f134g, aVar);
            this.f130c = 0;
        }
    }

    public void b() {
        this.f129b = false;
        this.f130c = 0;
    }

    public void c(e0 e0Var, long j8, int i8, int i9, int i10, e0.a aVar) {
        p2.a.g(this.f134g <= i9 + i10, "TrueHD chunk samples must be contiguous in the sample queue.");
        if (this.f129b) {
            int i11 = this.f130c;
            int i12 = i11 + 1;
            this.f130c = i12;
            if (i11 == 0) {
                this.f131d = j8;
                this.f132e = i8;
                this.f133f = 0;
            }
            this.f133f += i9;
            this.f134g = i10;
            if (i12 >= 16) {
                a(e0Var, aVar);
            }
        }
    }

    public void d(m mVar) throws IOException {
        if (this.f129b) {
            return;
        }
        mVar.n(this.f128a, 0, 10);
        mVar.k();
        if (x0.b.i(this.f128a) == 0) {
            return;
        }
        this.f129b = true;
    }
}
