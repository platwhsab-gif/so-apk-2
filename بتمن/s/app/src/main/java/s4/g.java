package s4;

import android.graphics.RectF;

/* loaded from: classes.dex */
public class g {
    public static float[] a(RectF rectF) {
        return new float[]{rectF.centerX(), rectF.centerY()};
    }

    public static float[] b(RectF rectF) {
        float f8 = rectF.left;
        float f9 = rectF.top;
        float f10 = rectF.right;
        float f11 = rectF.bottom;
        return new float[]{f8, f9, f10, f9, f10, f11, f8, f11};
    }

    public static float[] c(float[] fArr) {
        return new float[]{(float) Math.sqrt(Math.pow(fArr[0] - fArr[2], 2.0d) + Math.pow(fArr[1] - fArr[3], 2.0d)), (float) Math.sqrt(Math.pow(fArr[2] - fArr[4], 2.0d) + Math.pow(fArr[3] - fArr[5], 2.0d))};
    }

    public static RectF d(float[] fArr) {
        RectF rectF = new RectF(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
        for (int i8 = 1; i8 < fArr.length; i8 += 2) {
            float fRound = Math.round(fArr[i8 - 1] * 10.0f) / 10.0f;
            float fRound2 = Math.round(fArr[i8] * 10.0f) / 10.0f;
            float f8 = rectF.left;
            if (fRound < f8) {
                f8 = fRound;
            }
            rectF.left = f8;
            float f9 = rectF.top;
            if (fRound2 < f9) {
                f9 = fRound2;
            }
            rectF.top = f9;
            float f10 = rectF.right;
            if (fRound <= f10) {
                fRound = f10;
            }
            rectF.right = fRound;
            float f11 = rectF.bottom;
            if (fRound2 <= f11) {
                fRound2 = f11;
            }
            rectF.bottom = fRound2;
        }
        rectF.sort();
        return rectF;
    }
}
