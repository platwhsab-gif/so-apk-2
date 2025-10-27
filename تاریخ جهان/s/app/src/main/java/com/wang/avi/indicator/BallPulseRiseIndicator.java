package com.wang.avi.indicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.animation.LinearInterpolator;
import com.nineoldandroids.animation.ObjectAnimator;
import com.nineoldandroids.animation.PropertyValuesHolder;

/* loaded from: classes.dex */
public class BallPulseRiseIndicator extends BaseIndicatorController {
    @Override // com.wang.avi.indicator.BaseIndicatorController
    public void draw(Canvas canvas, Paint paint) {
        float width = getWidth() / 10;
        canvas.drawCircle(getWidth() / 4, width * 2.0f, width, paint);
        canvas.drawCircle((getWidth() * 3) / 4, width * 2.0f, width, paint);
        canvas.drawCircle(width, getHeight() - (2.0f * width), width, paint);
        canvas.drawCircle(getWidth() / 2, getHeight() - (2.0f * width), width, paint);
        canvas.drawCircle(getWidth() - width, getHeight() - (2.0f * width), width, paint);
    }

    @Override // com.wang.avi.indicator.BaseIndicatorController
    public void createAnimation() {
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(getTarget(), PropertyValuesHolder.ofFloat("rotationX", 0.0f, 360.0f));
        objectAnimatorOfPropertyValuesHolder.setInterpolator(new LinearInterpolator());
        objectAnimatorOfPropertyValuesHolder.setRepeatCount(-1);
        objectAnimatorOfPropertyValuesHolder.setDuration(1500L);
        objectAnimatorOfPropertyValuesHolder.start();
    }
}
