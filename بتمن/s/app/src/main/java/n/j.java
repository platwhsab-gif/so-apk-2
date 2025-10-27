package n;

/* loaded from: classes.dex */
final class j {

    /* renamed from: k, reason: collision with root package name */
    static final j f14820k;

    /* renamed from: a, reason: collision with root package name */
    private final float f14821a;

    /* renamed from: b, reason: collision with root package name */
    private final float f14822b;

    /* renamed from: c, reason: collision with root package name */
    private final float f14823c;

    /* renamed from: d, reason: collision with root package name */
    private final float f14824d;

    /* renamed from: e, reason: collision with root package name */
    private final float f14825e;

    /* renamed from: f, reason: collision with root package name */
    private final float f14826f;

    /* renamed from: g, reason: collision with root package name */
    private final float[] f14827g;

    /* renamed from: h, reason: collision with root package name */
    private final float f14828h;

    /* renamed from: i, reason: collision with root package name */
    private final float f14829i;

    /* renamed from: j, reason: collision with root package name */
    private final float f14830j;

    static {
        float[] fArr = b.f14787c;
        double dH = b.h(50.0f);
        Double.isNaN(dH);
        f14820k = k(fArr, (float) ((dH * 63.66197723675813d) / 100.0d), 50.0f, 2.0f, false);
    }

    private j(float f8, float f9, float f10, float f11, float f12, float f13, float[] fArr, float f14, float f15, float f16) {
        this.f14826f = f8;
        this.f14821a = f9;
        this.f14822b = f10;
        this.f14823c = f11;
        this.f14824d = f12;
        this.f14825e = f13;
        this.f14827g = fArr;
        this.f14828h = f14;
        this.f14829i = f15;
        this.f14830j = f16;
    }

    static j k(float[] fArr, float f8, float f9, float f10, boolean z8) {
        float[][] fArr2 = b.f14785a;
        float f11 = (fArr[0] * fArr2[0][0]) + (fArr[1] * fArr2[0][1]) + (fArr[2] * fArr2[0][2]);
        float f12 = (fArr[0] * fArr2[1][0]) + (fArr[1] * fArr2[1][1]) + (fArr[2] * fArr2[1][2]);
        float f13 = (fArr[0] * fArr2[2][0]) + (fArr[1] * fArr2[2][1]) + (fArr[2] * fArr2[2][2]);
        float f14 = (f10 / 10.0f) + 0.8f;
        float fD = ((double) f14) >= 0.9d ? b.d(0.59f, 0.69f, (f14 - 0.9f) * 10.0f) : b.d(0.525f, 0.59f, (f14 - 0.8f) * 10.0f);
        float fExp = z8 ? 1.0f : (1.0f - (((float) Math.exp(((-f8) - 42.0f) / 92.0f)) * 0.2777778f)) * f14;
        double d8 = fExp;
        if (d8 > 1.0d) {
            fExp = 1.0f;
        } else if (d8 < 0.0d) {
            fExp = 0.0f;
        }
        float[] fArr3 = {(((100.0f / f11) * fExp) + 1.0f) - fExp, (((100.0f / f12) * fExp) + 1.0f) - fExp, (((100.0f / f13) * fExp) + 1.0f) - fExp};
        float f15 = 1.0f / ((5.0f * f8) + 1.0f);
        float f16 = f15 * f15 * f15 * f15;
        float f17 = 1.0f - f16;
        double d9 = f8;
        Double.isNaN(d9);
        float fCbrt = (f16 * f8) + (0.1f * f17 * f17 * ((float) Math.cbrt(d9 * 5.0d)));
        float fH = b.h(f9) / fArr[1];
        double d10 = fH;
        float fSqrt = ((float) Math.sqrt(d10)) + 1.48f;
        float fPow = 0.725f / ((float) Math.pow(d10, 0.2d));
        double d11 = fArr3[0] * fCbrt * f11;
        Double.isNaN(d11);
        double d12 = fArr3[1] * fCbrt * f12;
        Double.isNaN(d12);
        double d13 = fArr3[2] * fCbrt * f13;
        Double.isNaN(d13);
        float[] fArr4 = {(float) Math.pow(d11 / 100.0d, 0.42d), (float) Math.pow(d12 / 100.0d, 0.42d), (float) Math.pow(d13 / 100.0d, 0.42d)};
        float[] fArr5 = {(fArr4[0] * 400.0f) / (fArr4[0] + 27.13f), (fArr4[1] * 400.0f) / (fArr4[1] + 27.13f), (fArr4[2] * 400.0f) / (fArr4[2] + 27.13f)};
        return new j(fH, ((fArr5[0] * 2.0f) + fArr5[1] + (fArr5[2] * 0.05f)) * fPow, fPow, fPow, fD, f14, fArr3, fCbrt, (float) Math.pow(fCbrt, 0.25d), fSqrt);
    }

    float a() {
        return this.f14821a;
    }

    float b() {
        return this.f14824d;
    }

    float c() {
        return this.f14828h;
    }

    float d() {
        return this.f14829i;
    }

    float e() {
        return this.f14826f;
    }

    float f() {
        return this.f14822b;
    }

    float g() {
        return this.f14825e;
    }

    float h() {
        return this.f14823c;
    }

    float[] i() {
        return this.f14827g;
    }

    float j() {
        return this.f14830j;
    }
}
