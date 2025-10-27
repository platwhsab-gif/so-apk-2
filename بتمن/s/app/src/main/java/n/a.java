package n;

/* loaded from: classes.dex */
class a {

    /* renamed from: a, reason: collision with root package name */
    private final float f14776a;

    /* renamed from: b, reason: collision with root package name */
    private final float f14777b;

    /* renamed from: c, reason: collision with root package name */
    private final float f14778c;

    /* renamed from: d, reason: collision with root package name */
    private final float f14779d;

    /* renamed from: e, reason: collision with root package name */
    private final float f14780e;

    /* renamed from: f, reason: collision with root package name */
    private final float f14781f;

    /* renamed from: g, reason: collision with root package name */
    private final float f14782g;

    /* renamed from: h, reason: collision with root package name */
    private final float f14783h;

    /* renamed from: i, reason: collision with root package name */
    private final float f14784i;

    a(float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        this.f14776a = f8;
        this.f14777b = f9;
        this.f14778c = f10;
        this.f14779d = f11;
        this.f14780e = f12;
        this.f14781f = f13;
        this.f14782g = f14;
        this.f14783h = f15;
        this.f14784i = f16;
    }

    private static a b(float f8, float f9, float f10) {
        float f11 = 1000.0f;
        a aVar = null;
        float f12 = 1000.0f;
        float f13 = 100.0f;
        float f14 = 0.0f;
        while (Math.abs(f14 - f13) > 0.01f) {
            float f15 = ((f13 - f14) / 2.0f) + f14;
            int iP = e(f15, f9, f8).p();
            float fB = b.b(iP);
            float fAbs = Math.abs(f10 - fB);
            if (fAbs < 0.2f) {
                a aVarC = c(iP);
                float fA = aVarC.a(e(aVarC.k(), aVarC.i(), f8));
                if (fA <= 1.0f) {
                    aVar = aVarC;
                    f11 = fAbs;
                    f12 = fA;
                }
            }
            if (f11 == 0.0f && f12 == 0.0f) {
                break;
            }
            if (fB < f10) {
                f14 = f15;
            } else {
                f13 = f15;
            }
        }
        return aVar;
    }

    static a c(int i8) {
        return d(i8, j.f14820k);
    }

    static a d(int i8, j jVar) {
        float[] fArrF = b.f(i8);
        float[][] fArr = b.f14785a;
        float f8 = (fArrF[0] * fArr[0][0]) + (fArrF[1] * fArr[0][1]) + (fArrF[2] * fArr[0][2]);
        float f9 = (fArrF[0] * fArr[1][0]) + (fArrF[1] * fArr[1][1]) + (fArrF[2] * fArr[1][2]);
        float f10 = (fArrF[0] * fArr[2][0]) + (fArrF[1] * fArr[2][1]) + (fArrF[2] * fArr[2][2]);
        float f11 = jVar.i()[0] * f8;
        float f12 = jVar.i()[1] * f9;
        float f13 = jVar.i()[2] * f10;
        double dC = jVar.c() * Math.abs(f11);
        Double.isNaN(dC);
        float fPow = (float) Math.pow(dC / 100.0d, 0.42d);
        double dC2 = jVar.c() * Math.abs(f12);
        Double.isNaN(dC2);
        float fPow2 = (float) Math.pow(dC2 / 100.0d, 0.42d);
        double dC3 = jVar.c() * Math.abs(f13);
        Double.isNaN(dC3);
        float fPow3 = (float) Math.pow(dC3 / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f11) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f12) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f13) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d8 = fSignum;
        Double.isNaN(d8);
        double d9 = fSignum2;
        Double.isNaN(d9);
        double d10 = (d8 * 11.0d) + (d9 * (-12.0d));
        double d11 = fSignum3;
        Double.isNaN(d11);
        double d12 = fSignum + fSignum2;
        Double.isNaN(d11);
        Double.isNaN(d12);
        float f14 = ((float) (d12 - (d11 * 2.0d))) / 9.0f;
        float f15 = fSignum2 * 20.0f;
        float f16 = (((fSignum * 20.0f) + f15) + (21.0f * fSignum3)) / 20.0f;
        float f17 = (((fSignum * 40.0f) + f15) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f14, ((float) (d10 + d11)) / 11.0f)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f18 = fAtan2;
        float f19 = (3.1415927f * f18) / 180.0f;
        float fPow4 = ((float) Math.pow((f17 * jVar.f()) / jVar.a(), jVar.b() * jVar.j())) * 100.0f;
        float fD = jVar.d() * (4.0f / jVar.b()) * ((float) Math.sqrt(fPow4 / 100.0f)) * (jVar.a() + 4.0f);
        Double.isNaN(((double) f18) < 20.14d ? 360.0f + f18 : f18);
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, jVar.e()), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((r9 * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * jVar.g()) * jVar.h()) * ((float) Math.sqrt((r3 * r3) + (f14 * f14)))) / (f16 + 0.305f), 0.9d));
        double d13 = fPow4;
        Double.isNaN(d13);
        float fSqrt = fPow5 * ((float) Math.sqrt(d13 / 100.0d));
        float fD2 = fSqrt * jVar.d();
        float fSqrt2 = ((float) Math.sqrt((fPow5 * jVar.b()) / (jVar.a() + 4.0f))) * 50.0f;
        float f20 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((0.0228f * fD2) + 1.0f)) * 43.85965f;
        double d14 = f19;
        return new a(f18, fSqrt, fPow4, fD, fD2, fSqrt2, f20, fLog * ((float) Math.cos(d14)), fLog * ((float) Math.sin(d14)));
    }

    private static a e(float f8, float f9, float f10) {
        return f(f8, f9, f10, j.f14820k);
    }

    private static a f(float f8, float f9, float f10, j jVar) {
        float fB = 4.0f / jVar.b();
        double d8 = f8;
        Double.isNaN(d8);
        float fSqrt = fB * ((float) Math.sqrt(d8 / 100.0d)) * (jVar.a() + 4.0f) * jVar.d();
        float fD = f9 * jVar.d();
        float fSqrt2 = ((float) Math.sqrt(((f9 / ((float) Math.sqrt(r4))) * jVar.b()) / (jVar.a() + 4.0f))) * 50.0f;
        float f11 = (1.7f * f8) / ((0.007f * f8) + 1.0f);
        double d9 = fD;
        Double.isNaN(d9);
        float fLog = ((float) Math.log((d9 * 0.0228d) + 1.0d)) * 43.85965f;
        double d10 = (3.1415927f * f10) / 180.0f;
        return new a(f10, f9, f8, fSqrt, fD, fSqrt2, f11, fLog * ((float) Math.cos(d10)), fLog * ((float) Math.sin(d10)));
    }

    static int m(float f8, float f9, float f10) {
        return n(f8, f9, f10, j.f14820k);
    }

    static int n(float f8, float f9, float f10, j jVar) {
        if (f9 < 1.0d || Math.round(f10) <= 0.0d || Math.round(f10) >= 100.0d) {
            return b.a(f10);
        }
        float fMin = f8 < 0.0f ? 0.0f : Math.min(360.0f, f8);
        float f11 = f9;
        a aVar = null;
        float f12 = 0.0f;
        boolean z8 = true;
        while (Math.abs(f12 - f9) >= 0.4f) {
            a aVarB = b(fMin, f11, f10);
            if (z8) {
                if (aVarB != null) {
                    return aVarB.o(jVar);
                }
                z8 = false;
            } else if (aVarB == null) {
                f9 = f11;
            } else {
                f12 = f11;
                aVar = aVarB;
            }
            f11 = ((f9 - f12) / 2.0f) + f12;
        }
        return aVar == null ? b.a(f10) : aVar.o(jVar);
    }

    float a(a aVar) {
        float fL = l() - aVar.l();
        float fG = g() - aVar.g();
        float fH = h() - aVar.h();
        return (float) (Math.pow(Math.sqrt((fL * fL) + (fG * fG) + (fH * fH)), 0.63d) * 1.41d);
    }

    float g() {
        return this.f14783h;
    }

    float h() {
        return this.f14784i;
    }

    float i() {
        return this.f14777b;
    }

    float j() {
        return this.f14776a;
    }

    float k() {
        return this.f14778c;
    }

    float l() {
        return this.f14782g;
    }

    int o(j jVar) {
        float fSqrt;
        if (i() == 0.0d || k() == 0.0d) {
            fSqrt = 0.0f;
        } else {
            float fI = i();
            double dK = k();
            Double.isNaN(dK);
            fSqrt = fI / ((float) Math.sqrt(dK / 100.0d));
        }
        double d8 = fSqrt;
        double dPow = Math.pow(1.64d - Math.pow(0.29d, jVar.e()), 0.73d);
        Double.isNaN(d8);
        float fPow = (float) Math.pow(d8 / dPow, 1.1111111111111112d);
        double dJ = (j() * 3.1415927f) / 180.0f;
        Double.isNaN(dJ);
        float fCos = ((float) (Math.cos(2.0d + dJ) + 3.8d)) * 0.25f;
        float fA = jVar.a();
        double dK2 = k();
        Double.isNaN(dK2);
        double dB = jVar.b();
        Double.isNaN(dB);
        double d9 = 1.0d / dB;
        double dJ2 = jVar.j();
        Double.isNaN(dJ2);
        float fPow2 = fA * ((float) Math.pow(dK2 / 100.0d, d9 / dJ2));
        float fG = fCos * 3846.1538f * jVar.g() * jVar.h();
        float f8 = fPow2 / jVar.f();
        float fSin = (float) Math.sin(dJ);
        float fCos2 = (float) Math.cos(dJ);
        float f9 = (((0.305f + f8) * 23.0f) * fPow) / (((fG * 23.0f) + ((11.0f * fPow) * fCos2)) + ((fPow * 108.0f) * fSin));
        float f10 = fCos2 * f9;
        float f11 = f9 * fSin;
        float f12 = f8 * 460.0f;
        float f13 = (((451.0f * f10) + f12) + (288.0f * f11)) / 1403.0f;
        float f14 = ((f12 - (891.0f * f10)) - (261.0f * f11)) / 1403.0f;
        float f15 = ((f12 - (f10 * 220.0f)) - (f11 * 6300.0f)) / 1403.0f;
        Double.isNaN(Math.abs(f13));
        Double.isNaN(Math.abs(f13));
        float fSignum = Math.signum(f13) * (100.0f / jVar.c()) * ((float) Math.pow((float) Math.max(0.0d, (r7 * 27.13d) / (400.0d - r11)), 2.380952380952381d));
        Double.isNaN(Math.abs(f14));
        Double.isNaN(Math.abs(f14));
        float fSignum2 = Math.signum(f14) * (100.0f / jVar.c()) * ((float) Math.pow((float) Math.max(0.0d, (r11 * 27.13d) / (400.0d - r9)), 2.380952380952381d));
        Double.isNaN(Math.abs(f15));
        Double.isNaN(Math.abs(f15));
        float fSignum3 = Math.signum(f15) * (100.0f / jVar.c()) * ((float) Math.pow((float) Math.max(0.0d, (r9 * 27.13d) / (400.0d - r11)), 2.380952380952381d));
        float f16 = fSignum / jVar.i()[0];
        float f17 = fSignum2 / jVar.i()[1];
        float f18 = fSignum3 / jVar.i()[2];
        float[][] fArr = b.f14786b;
        return o.a.a((fArr[0][0] * f16) + (fArr[0][1] * f17) + (fArr[0][2] * f18), (fArr[1][0] * f16) + (fArr[1][1] * f17) + (fArr[1][2] * f18), (f16 * fArr[2][0]) + (f17 * fArr[2][1]) + (f18 * fArr[2][2]));
    }

    int p() {
        return o(j.f14820k);
    }
}
