package com.wang.avi.indicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.wang.avi.indicator.BallSpinFadeLoaderIndicator;

/* loaded from: classes.dex */
public class LineSpinFadeLoaderIndicator extends BallSpinFadeLoaderIndicator {
    @Override // com.wang.avi.indicator.BallSpinFadeLoaderIndicator, com.wang.avi.indicator.BaseIndicatorController
    public void draw(Canvas canvas, Paint paint) {
        float width = getWidth() / 10;
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < 8) {
                canvas.save();
                BallSpinFadeLoaderIndicator.Point pointCircleAt = circleAt(getWidth(), getHeight(), (getWidth() / 2.5f) - width, i2 * 0.7853981633974483d);
                canvas.translate(pointCircleAt.x, pointCircleAt.y);
                canvas.scale(this.scaleFloats[i2], this.scaleFloats[i2]);
                canvas.rotate(i2 * 45);
                paint.setAlpha(this.alphas[i2]);
                canvas.drawRoundRect(new RectF(-width, (-width) / 1.5f, 1.5f * width, width / 1.5f), 5.0f, 5.0f, paint);
                canvas.restore();
                i = i2 + 1;
            } else {
                return;
            }
        }
    }
}
