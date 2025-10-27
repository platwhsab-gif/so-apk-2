package g2;

import android.graphics.Bitmap;
import d2.b;
import d2.g;
import d2.h;
import d2.j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.zip.Inflater;
import p2.a0;
import p2.m0;

/* loaded from: classes.dex */
public final class a extends g {

    /* renamed from: o, reason: collision with root package name */
    private final a0 f11788o;

    /* renamed from: p, reason: collision with root package name */
    private final a0 f11789p;

    /* renamed from: q, reason: collision with root package name */
    private final C0120a f11790q;

    /* renamed from: r, reason: collision with root package name */
    private Inflater f11791r;

    /* renamed from: g2.a$a, reason: collision with other inner class name */
    private static final class C0120a {

        /* renamed from: a, reason: collision with root package name */
        private final a0 f11792a = new a0();

        /* renamed from: b, reason: collision with root package name */
        private final int[] f11793b = new int[256];

        /* renamed from: c, reason: collision with root package name */
        private boolean f11794c;

        /* renamed from: d, reason: collision with root package name */
        private int f11795d;

        /* renamed from: e, reason: collision with root package name */
        private int f11796e;

        /* renamed from: f, reason: collision with root package name */
        private int f11797f;

        /* renamed from: g, reason: collision with root package name */
        private int f11798g;

        /* renamed from: h, reason: collision with root package name */
        private int f11799h;

        /* renamed from: i, reason: collision with root package name */
        private int f11800i;

        /* JADX INFO: Access modifiers changed from: private */
        public void e(a0 a0Var, int i8) {
            int iF;
            if (i8 < 4) {
                return;
            }
            a0Var.P(3);
            int i9 = i8 - 4;
            if ((a0Var.C() & 128) != 0) {
                if (i9 < 7 || (iF = a0Var.F()) < 4) {
                    return;
                }
                this.f11799h = a0Var.I();
                this.f11800i = a0Var.I();
                this.f11792a.K(iF - 4);
                i9 -= 7;
            }
            int iE = this.f11792a.e();
            int iF2 = this.f11792a.f();
            if (iE >= iF2 || i9 <= 0) {
                return;
            }
            int iMin = Math.min(i9, iF2 - iE);
            a0Var.j(this.f11792a.d(), iE, iMin);
            this.f11792a.O(iE + iMin);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f(a0 a0Var, int i8) {
            if (i8 < 19) {
                return;
            }
            this.f11795d = a0Var.I();
            this.f11796e = a0Var.I();
            a0Var.P(11);
            this.f11797f = a0Var.I();
            this.f11798g = a0Var.I();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(a0 a0Var, int i8) {
            if (i8 % 5 != 2) {
                return;
            }
            a0Var.P(2);
            Arrays.fill(this.f11793b, 0);
            int i9 = i8 / 5;
            int i10 = 0;
            while (i10 < i9) {
                int iC = a0Var.C();
                int iC2 = a0Var.C();
                int iC3 = a0Var.C();
                int iC4 = a0Var.C();
                int iC5 = a0Var.C();
                double d8 = iC2;
                double d9 = iC3 - 128;
                Double.isNaN(d9);
                Double.isNaN(d8);
                int i11 = (int) ((1.402d * d9) + d8);
                int i12 = i10;
                double d10 = iC4 - 128;
                Double.isNaN(d10);
                Double.isNaN(d8);
                Double.isNaN(d9);
                Double.isNaN(d10);
                Double.isNaN(d8);
                this.f11793b[iC] = m0.q((int) (d8 + (d10 * 1.772d)), 0, 255) | (m0.q((int) ((d8 - (0.34414d * d10)) - (d9 * 0.71414d)), 0, 255) << 8) | (iC5 << 24) | (m0.q(i11, 0, 255) << 16);
                i10 = i12 + 1;
            }
            this.f11794c = true;
        }

        public d2.b d() {
            int iC;
            if (this.f11795d == 0 || this.f11796e == 0 || this.f11799h == 0 || this.f11800i == 0 || this.f11792a.f() == 0 || this.f11792a.e() != this.f11792a.f() || !this.f11794c) {
                return null;
            }
            this.f11792a.O(0);
            int i8 = this.f11799h * this.f11800i;
            int[] iArr = new int[i8];
            int i9 = 0;
            while (i9 < i8) {
                int iC2 = this.f11792a.C();
                if (iC2 != 0) {
                    iC = i9 + 1;
                    iArr[i9] = this.f11793b[iC2];
                } else {
                    int iC3 = this.f11792a.C();
                    if (iC3 != 0) {
                        iC = ((iC3 & 64) == 0 ? iC3 & 63 : ((iC3 & 63) << 8) | this.f11792a.C()) + i9;
                        Arrays.fill(iArr, i9, iC, (iC3 & 128) == 0 ? 0 : this.f11793b[this.f11792a.C()]);
                    }
                }
                i9 = iC;
            }
            return new b.C0099b().f(Bitmap.createBitmap(iArr, this.f11799h, this.f11800i, Bitmap.Config.ARGB_8888)).k(this.f11797f / this.f11795d).l(0).h(this.f11798g / this.f11796e, 0).i(0).n(this.f11799h / this.f11795d).g(this.f11800i / this.f11796e).a();
        }

        public void h() {
            this.f11795d = 0;
            this.f11796e = 0;
            this.f11797f = 0;
            this.f11798g = 0;
            this.f11799h = 0;
            this.f11800i = 0;
            this.f11792a.K(0);
            this.f11794c = false;
        }
    }

    public a() {
        super("PgsDecoder");
        this.f11788o = new a0();
        this.f11789p = new a0();
        this.f11790q = new C0120a();
    }

    private void C(a0 a0Var) {
        if (a0Var.a() <= 0 || a0Var.h() != 120) {
            return;
        }
        if (this.f11791r == null) {
            this.f11791r = new Inflater();
        }
        if (m0.q0(a0Var, this.f11789p, this.f11791r)) {
            a0Var.M(this.f11789p.d(), this.f11789p.f());
        }
    }

    private static d2.b D(a0 a0Var, C0120a c0120a) {
        int iF = a0Var.f();
        int iC = a0Var.C();
        int I = a0Var.I();
        int iE = a0Var.e() + I;
        d2.b bVarD = null;
        if (iE > iF) {
            a0Var.O(iF);
            return null;
        }
        if (iC != 128) {
            switch (iC) {
                case 20:
                    c0120a.g(a0Var, I);
                    break;
                case 21:
                    c0120a.e(a0Var, I);
                    break;
                case 22:
                    c0120a.f(a0Var, I);
                    break;
            }
        } else {
            bVarD = c0120a.d();
            c0120a.h();
        }
        a0Var.O(iE);
        return bVarD;
    }

    @Override // d2.g
    protected h A(byte[] bArr, int i8, boolean z8) throws j {
        this.f11788o.M(bArr, i8);
        C(this.f11788o);
        this.f11790q.h();
        ArrayList arrayList = new ArrayList();
        while (this.f11788o.a() >= 3) {
            d2.b bVarD = D(this.f11788o, this.f11790q);
            if (bVarD != null) {
                arrayList.add(bVarD);
            }
        }
        return new b(Collections.unmodifiableList(arrayList));
    }
}
