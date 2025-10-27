package b0;

import android.view.animation.Interpolator;

/* loaded from: classes.dex */
abstract class d implements Interpolator {

    /* renamed from: a, reason: collision with root package name */
    private final float[] f2919a;

    /* renamed from: b, reason: collision with root package name */
    private final float f2920b;

    protected d(float[] fArr) {
        this.f2919a = fArr;
        this.f2920b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f8) {
        if (f8 >= 1.0f) {
            return 1.0f;
        }
        if (f8 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f2919a;
        int iMin = Math.min((int) ((fArr.length - 1) * f8), fArr.length - 2);
        float f9 = this.f2920b;
        float f10 = (f8 - (iMin * f9)) / f9;
        float[] fArr2 = this.f2919a;
        return fArr2[iMin] + (f10 * (fArr2[iMin + 1] - fArr2[iMin]));
    }
}
