package anywheresoftware.b4a.objects;

import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import android.view.animation.ScaleAnimation;
import android.view.animation.Transformation;
import android.view.animation.TranslateAnimation;
import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.BA;

@BA.ActivityObject
@BA.Version(1.02f)
@BA.ShortName("Animation")
/* loaded from: classes.dex */
public class AnimationWrapper extends AbsObjectWrapper<Animation> {
    public static final int REPEAT_RESTART = 1;
    public static final int REPEAT_REVERSE = 2;

    private interface MyAnimation {
        void applyTransformation(float f, Transformation transformation);

        boolean getFillBefore();
    }

    public void InitializeAlpha(BA ba, String EventName, float FromAlpha, float ToAlpha) {
        AlphaAnimation aa = new AlphaAnimation(FromAlpha, ToAlpha);
        init(ba, EventName, aa);
    }

    public void InitializeScaleCenter(BA ba, String EventName, float FromX, float FromY, float ToX, float ToY, View View) {
        ViewGroup.LayoutParams lp = View.getLayoutParams();
        ScaleAnimation sa = new MyScaleAnimation(FromX, ToX, FromY, ToY, lp.width / 2, lp.height / 2);
        init(ba, EventName, sa);
    }

    public void InitializeScale(BA ba, String EventName, float FromX, float FromY, float ToX, float ToY) {
        ScaleAnimation sa = new MyScaleAnimation(FromX, ToX, FromY, ToY, 0.0f, 0.0f);
        init(ba, EventName, sa);
    }

    public void InitializeRotate(BA ba, String EventName, float FromDegrees, float ToDegrees) {
        Animation a = new RotateAnimation(FromDegrees, ToDegrees);
        init(ba, EventName, a);
    }

    public void InitializeRotateCenter(BA ba, String EventName, float FromDegrees, float ToDegrees, View View) {
        ViewGroup.LayoutParams lp = View.getLayoutParams();
        Animation a = new RotateAnimation(FromDegrees, ToDegrees, lp.width / 2, lp.height / 2);
        init(ba, EventName, a);
    }

    public void InitializeTranslate(BA ba, String EventName, float FromDX, float FromDY, float ToDX, float ToDY) {
        Animation a = new MyTranslateAnimation(FromDX, ToDX, FromDY, ToDY);
        a.setFillEnabled(true);
        init(ba, EventName, a);
    }

    private void init(final BA ba, String EventName, final Animation a) {
        setObject(a);
        final String eventName = String.valueOf(EventName.toLowerCase(BA.cul)) + "_animationend";
        if (ba.subExists(eventName)) {
            a.setAnimationListener(new Animation.AnimationListener() { // from class: anywheresoftware.b4a.objects.AnimationWrapper.1
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    ba.raiseEvent(a, eventName, new Object[0]);
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }
            });
        }
    }

    public void Start(View View) {
        View.startAnimation(getObject());
    }

    public static void Stop(View View) {
        View.clearAnimation();
    }

    public int getRepeatCount() {
        return getObject().getRepeatCount();
    }

    public void setRepeatCount(int value) {
        getObject().setRepeatCount(value);
    }

    public int getRepeatMode() {
        return getObject().getRepeatMode();
    }

    public void setRepeatMode(int mode) {
        if (mode == 2) {
            getObject().setFillEnabled(false);
        }
        getObject().setRepeatMode(mode);
    }

    public long getDuration() {
        return getObject().getDuration();
    }

    public void setDuration(long value) {
        getObject().setDuration(value);
    }

    @BA.Hide
    public static class MyScaleAnimation extends ScaleAnimation implements MyAnimation {
        private AnimationBugFix a;

        public MyScaleAnimation(float fromX, float toX, float fromY, float toY, float pivotX, float pivotY) {
            super(fromX, toX, fromY, toY, pivotX, pivotY);
            this.a = new AnimationBugFix(this);
        }

        public void getInvalidateRegion(int left, int top, int right, int bottom, RectF invalidate, Transformation transformation) {
            this.a.getInvalidateRegion(left, top, right, bottom, invalidate, transformation);
        }

        public void initializeInvalidateRegion(int left, int top, int right, int bottom) {
            this.a.initializeInvalidateRegion(left, top, right, bottom);
        }

        @Override // android.view.animation.ScaleAnimation, android.view.animation.Animation, anywheresoftware.b4a.objects.AnimationWrapper.MyAnimation
        public void applyTransformation(float interpolatedTime, Transformation t) {
            super.applyTransformation(interpolatedTime, t);
        }

        @Override // android.view.animation.Animation
        public void reset() {
            this.a.reset();
            super.reset();
        }
    }

    @BA.Hide
    public static class MyTranslateAnimation extends TranslateAnimation implements MyAnimation {
        private AnimationBugFix a;

        public MyTranslateAnimation(float fromXDelta, float toXDelta, float fromYDelta, float toYDelta) {
            super(fromXDelta, toXDelta, fromYDelta, toYDelta);
            this.a = new AnimationBugFix(this);
        }

        public void getInvalidateRegion(int left, int top, int right, int bottom, RectF invalidate, Transformation transformation) {
            this.a.getInvalidateRegion(left, top, right, bottom, invalidate, transformation);
        }

        public void initializeInvalidateRegion(int left, int top, int right, int bottom) {
            this.a.initializeInvalidateRegion(left, top, right, bottom);
        }

        @Override // android.view.animation.TranslateAnimation, android.view.animation.Animation, anywheresoftware.b4a.objects.AnimationWrapper.MyAnimation
        public void applyTransformation(float interpolatedTime, Transformation t) {
            super.applyTransformation(interpolatedTime, t);
        }

        @Override // android.view.animation.Animation
        public void reset() {
            this.a.reset();
            super.reset();
        }
    }

    private static class AnimationBugFix {
        private MyAnimation parent;
        RectF mPreviousRegion = new RectF();
        RectF mRegion = new RectF();
        Transformation mTransformation = new Transformation();
        Transformation mPreviousTransformation = new Transformation();

        public AnimationBugFix(MyAnimation parent) {
            this.parent = parent;
        }

        public void getInvalidateRegion(int left, int top, int right, int bottom, RectF invalidate, Transformation transformation) {
            RectF tempRegion = this.mRegion;
            RectF previousRegion = this.mPreviousRegion;
            invalidate.set(left, top, right, bottom);
            transformation.getMatrix().mapRect(invalidate);
            invalidate.inset(-5.0f, -5.0f);
            tempRegion.set(invalidate);
            invalidate.union(previousRegion);
            previousRegion.set(tempRegion);
            Transformation tempTransformation = this.mTransformation;
            Transformation previousTransformation = this.mPreviousTransformation;
            tempTransformation.set(transformation);
            transformation.set(previousTransformation);
            previousTransformation.set(tempTransformation);
        }

        public void initializeInvalidateRegion(int left, int top, int right, int bottom) {
            RectF region = this.mPreviousRegion;
            region.set(left, top, right, bottom);
            region.inset(-1.0f, -1.0f);
            if (this.parent.getFillBefore()) {
                Transformation previousTransformation = this.mPreviousTransformation;
                this.parent.applyTransformation(0.0f, previousTransformation);
            }
        }

        public void reset() {
            this.mPreviousRegion.setEmpty();
            this.mPreviousTransformation.clear();
        }
    }
}
