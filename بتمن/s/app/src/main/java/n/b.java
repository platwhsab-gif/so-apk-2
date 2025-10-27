package n;

import android.graphics.Color;

/* loaded from: classes.dex */
final class b {

    /* renamed from: a, reason: collision with root package name */
    static final float[][] f14785a = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};

    /* renamed from: b, reason: collision with root package name */
    static final float[][] f14786b = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};

    /* renamed from: c, reason: collision with root package name */
    static final float[] f14787c = {95.047f, 100.0f, 108.883f};

    /* renamed from: d, reason: collision with root package name */
    static final float[][] f14788d = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};

    static int a(float f8) {
        if (f8 < 1.0f) {
            return -16777216;
        }
        if (f8 > 99.0f) {
            return -1;
        }
        float f9 = (f8 + 16.0f) / 116.0f;
        float f10 = (f8 > 8.0f ? 1 : (f8 == 8.0f ? 0 : -1)) > 0 ? f9 * f9 * f9 : f8 / 903.2963f;
        float f11 = f9 * f9 * f9;
        boolean z8 = f11 > 0.008856452f;
        float f12 = z8 ? f11 : ((f9 * 116.0f) - 16.0f) / 903.2963f;
        if (!z8) {
            f11 = ((f9 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = f14787c;
        return o.a.a(f12 * fArr[0], f10 * fArr[1], f11 * fArr[2]);
    }

    static float b(int i8) {
        return c(g(i8));
    }

    static float c(float f8) {
        float f9 = f8 / 100.0f;
        return f9 <= 0.008856452f ? f9 * 903.2963f : (((float) Math.cbrt(f9)) * 116.0f) - 16.0f;
    }

    static float d(float f8, float f9, float f10) {
        return f8 + ((f9 - f8) * f10);
    }

    static float e(int i8) {
        float f8 = i8 / 255.0f;
        return (f8 <= 0.04045f ? f8 / 12.92f : (float) Math.pow((f8 + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    static float[] f(int i8) {
        float fE = e(Color.red(i8));
        float fE2 = e(Color.green(i8));
        float fE3 = e(Color.blue(i8));
        float[][] fArr = f14788d;
        return new float[]{(fArr[0][0] * fE) + (fArr[0][1] * fE2) + (fArr[0][2] * fE3), (fArr[1][0] * fE) + (fArr[1][1] * fE2) + (fArr[1][2] * fE3), (fE * fArr[2][0]) + (fE2 * fArr[2][1]) + (fE3 * fArr[2][2])};
    }

    static float g(int i8) {
        float fE = e(Color.red(i8));
        float fE2 = e(Color.green(i8));
        float fE3 = e(Color.blue(i8));
        float[][] fArr = f14788d;
        return (fE * fArr[1][0]) + (fE2 * fArr[1][1]) + (fE3 * fArr[1][2]);
    }

    static float h(float f8) {
        float fPow;
        if (f8 > 8.0f) {
            double d8 = f8;
            Double.isNaN(d8);
            fPow = (float) Math.pow((d8 + 16.0d) / 116.0d, 3.0d);
        } else {
            fPow = f8 / 903.2963f;
        }
        return fPow * 100.0f;
    }
}
