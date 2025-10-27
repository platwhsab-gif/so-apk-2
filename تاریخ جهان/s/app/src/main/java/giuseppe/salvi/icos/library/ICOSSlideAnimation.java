package giuseppe.salvi.icos.library;

import android.R;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.BA;

@BA.ActivityObject
@BA.Version(1.4f)
@BA.Author("Giuseppe Salvi")
@BA.ShortName("ICOSSlideAnimation")
/* loaded from: classes.dex */
public class ICOSSlideAnimation extends AbsObjectWrapper<Animation> {
    protected BA ba;
    protected String eventName;

    public void SlideFadeFromLeft(BA ba, String EventName, float SlideValue, long Duration) {
        AnimationSet set = new AnimationSet(true);
        Animation animation1 = new AlphaAnimation(0.0f, 1.0f);
        animation1.setDuration(Duration);
        animation1.setFillAfter(true);
        set.addAnimation(animation1);
        Animation animation = new TranslateAnimation(0, -SlideValue, 0, 0.0f, 0, 0.0f, 0, 0.0f);
        animation.setDuration(Duration);
        animation.setFillAfter(true);
        set.addAnimation(animation);
        raisevents(ba, EventName, set);
        set.reset();
    }

    public void SlideFadeToLeft(BA ba, String EventName, float SlideValue, long Duration) {
        AnimationSet set = new AnimationSet(true);
        Animation animation1 = new AlphaAnimation(1.0f, 0.0f);
        animation1.setDuration(Duration);
        animation1.setFillAfter(true);
        set.addAnimation(animation1);
        Animation animation = new TranslateAnimation(0, 0.0f, 0, -SlideValue, 0, 0.0f, 0, 0.0f);
        animation.setDuration(Duration);
        animation.setFillAfter(true);
        set.addAnimation(animation);
        raisevents(ba, EventName, set);
        set.reset();
    }

    public void SlideFadeFromRight(BA ba, String EventName, float SlideValue, long Duration) {
        AnimationSet set = new AnimationSet(true);
        Animation animation1 = new AlphaAnimation(0.0f, 1.0f);
        animation1.setDuration(Duration);
        animation1.setFillAfter(true);
        set.addAnimation(animation1);
        Animation animation = new TranslateAnimation(0, SlideValue, 0, 0.0f, 0, 0.0f, 0, 0.0f);
        animation.setDuration(Duration);
        animation.setFillAfter(true);
        set.addAnimation(animation);
        raisevents(ba, EventName, set);
        set.reset();
    }

    public void SlideFadeToRight(BA ba, String EventName, float SlideValue, long Duration) {
        AnimationSet set = new AnimationSet(true);
        Animation animation1 = new AlphaAnimation(1.0f, 0.0f);
        animation1.setDuration(Duration);
        animation1.setFillAfter(true);
        set.addAnimation(animation1);
        Animation animation = new TranslateAnimation(0, 0.0f, 0, SlideValue, 0, 0.0f, 0, 0.0f);
        animation.setDuration(Duration);
        animation.setFillAfter(true);
        set.addAnimation(animation);
        raisevents(ba, EventName, set);
        set.reset();
    }

    public void SlideFadeFromTop(BA ba, String EventName, float SlideValue, long Duration) {
        AnimationSet set = new AnimationSet(true);
        Animation animation1 = new AlphaAnimation(0.0f, 1.0f);
        animation1.setDuration(Duration);
        animation1.setFillAfter(true);
        set.addAnimation(animation1);
        Animation animation = new TranslateAnimation(0, 0.0f, 0, 0.0f, 0, -SlideValue, 0, 0.0f);
        animation.setDuration(Duration);
        animation.setFillAfter(true);
        set.addAnimation(animation);
        raisevents(ba, EventName, set);
        set.reset();
    }

    public void SlideFadeToTop(BA ba, String EventName, float SlideValue, long Duration) {
        AnimationSet set = new AnimationSet(true);
        Animation animation1 = new AlphaAnimation(1.0f, 0.0f);
        animation1.setDuration(Duration);
        animation1.setFillAfter(true);
        set.addAnimation(animation1);
        Animation animation = new TranslateAnimation(0, 0.0f, 0, 0.0f, 0, 0.0f, 0, -SlideValue);
        animation.setDuration(Duration);
        animation.setFillAfter(true);
        set.addAnimation(animation);
        raisevents(ba, EventName, set);
        set.reset();
    }

    public void SlideFadeFromBottom(BA ba, String EventName, float SlideValue, long Duration) {
        AnimationSet set = new AnimationSet(true);
        Animation animation1 = new AlphaAnimation(0.0f, 1.0f);
        animation1.setDuration(Duration);
        animation1.setFillAfter(true);
        set.addAnimation(animation1);
        Animation animation = new TranslateAnimation(0, 0.0f, 0, 0.0f, 0, SlideValue, 0, 0.0f);
        animation.setDuration(Duration);
        animation.setFillAfter(true);
        set.addAnimation(animation);
        raisevents(ba, EventName, set);
        set.reset();
    }

    public void SlideFadeToBottom(BA ba, String EventName, float SlideValue, long Duration) {
        AnimationSet set = new AnimationSet(true);
        Animation animation1 = new AlphaAnimation(1.0f, 0.0f);
        animation1.setDuration(Duration);
        animation1.setFillAfter(true);
        set.addAnimation(animation1);
        Animation animation = new TranslateAnimation(0, 0.0f, 0, 0.0f, 0, 0.0f, 0, SlideValue);
        animation.setDuration(Duration);
        animation.setFillAfter(true);
        set.addAnimation(animation);
        raisevents(ba, EventName, set);
        set.reset();
    }

    public void SlideFromLeft(BA ba, String EventName, float SlideValue, long Duration) {
        Animation animation = new TranslateAnimation(0, -SlideValue, 0, 0.0f, 0, 0.0f, 0, 0.0f);
        animation.setDuration(Duration);
        animation.setFillEnabled(true);
        raisevents(ba, EventName, animation);
        animation.reset();
    }

    public void SlideToLeft(BA ba, String EventName, float SlideValue, long Duration) {
        Animation animation = new TranslateAnimation(0, 0.0f, 0, -SlideValue, 0, 0.0f, 0, 0.0f);
        animation.setDuration(Duration);
        animation.setFillEnabled(true);
        raisevents(ba, EventName, animation);
        animation.reset();
    }

    public void SlideFromRight(BA ba, String EventName, float SlideValue, long Duration) {
        Animation animation = new TranslateAnimation(0, SlideValue, 0, 0.0f, 0, 0.0f, 0, 0.0f);
        animation.setDuration(Duration);
        animation.setFillEnabled(true);
        raisevents(ba, EventName, animation);
        animation.reset();
    }

    public void SlideToRight(BA ba, String EventName, float SlideValue, long Duration) {
        Animation animation = new TranslateAnimation(0, 0.0f, 0, SlideValue, 0, 0.0f, 0, 0.0f);
        animation.setDuration(Duration);
        animation.setFillEnabled(true);
        raisevents(ba, EventName, animation);
        animation.reset();
    }

    public void SlideFromTop(BA ba, String EventName, float SlideValue, long Duration) {
        Animation animation = new TranslateAnimation(0, 0.0f, 0, 0.0f, 0, -SlideValue, 0, 0.0f);
        animation.setDuration(Duration);
        animation.setFillEnabled(true);
        raisevents(ba, EventName, animation);
        animation.reset();
    }

    public void SlideToTop(BA ba, String EventName, float SlideValue, long Duration) {
        Animation animation = new TranslateAnimation(0, 0.0f, 0, 0.0f, 0, 0.0f, 0, -SlideValue);
        animation.setDuration(Duration);
        animation.setFillEnabled(true);
        raisevents(ba, EventName, animation);
        animation.reset();
    }

    public void SlideFromBottom(BA ba, String EventName, float SlideValue, long Duration) {
        Animation animation = new TranslateAnimation(0, 0.0f, 0, 0.0f, 0, SlideValue, 0, 0.0f);
        animation.setDuration(Duration);
        animation.setFillEnabled(true);
        raisevents(ba, EventName, animation);
        animation.reset();
    }

    public void SlideToBottom(BA ba, String EventName, float SlideValue, long Duration) {
        Animation animation = new TranslateAnimation(0, 0.0f, 0, 0.0f, 0, 0.0f, 0, SlideValue);
        animation.setDuration(Duration);
        animation.setFillEnabled(true);
        raisevents(ba, EventName, animation);
        animation.reset();
    }

    public void SlideFromLeftToRight(BA ba, String EventName, float SlideValue, long Duration) {
        Animation animation = new TranslateAnimation(0, -SlideValue, 0, SlideValue, 0, 0.0f, 0, 0.0f);
        animation.setDuration(Duration);
        animation.setFillEnabled(true);
        raisevents(ba, EventName, animation);
        animation.reset();
    }

    public void SlideFromRightToLeft(BA ba, String EventName, float SlideValue, long Duration) {
        Animation animation = new TranslateAnimation(0, SlideValue, 0, -SlideValue, 0, 0.0f, 0, 0.0f);
        animation.setDuration(Duration);
        animation.setFillEnabled(true);
        raisevents(ba, EventName, animation);
        animation.reset();
    }

    public void SlideFromTopToBottom(BA ba, String EventName, float SlideValue, long Duration) {
        Animation animation = new TranslateAnimation(0, 0.0f, 0, 0.0f, 0, -SlideValue, 0, SlideValue);
        animation.setDuration(Duration);
        animation.setFillEnabled(true);
        raisevents(ba, EventName, animation);
        animation.reset();
    }

    public void SlideFromBottomToTop(BA ba, String EventName, float SlideValue, long Duration) {
        Animation animation = new TranslateAnimation(0, 0.0f, 0, 0.0f, 0, SlideValue, 0, -SlideValue);
        animation.setDuration(Duration);
        animation.setFillEnabled(true);
        raisevents(ba, EventName, animation);
        animation.reset();
    }

    public void AutoRepeat() {
        getObject().setRepeatCount(-1);
    }

    public void AutoReverse() {
        getObject().setRepeatMode(2);
    }

    public void setStartAnimAtTime(long Seconds) {
        getObject().setStartOffset(Seconds);
    }

    public void StartAnim(View view) {
        view.startAnimation(getObject());
    }

    public void StopAnin(View view) {
        view.clearAnimation();
    }

    private void raisevents(final BA ba, String EventName, Animation animation) {
        animation.setInterpolator(ba.context, R.anim.linear_interpolator);
        setObject(animation);
        this.eventName = String.valueOf(EventName) + "_animationend".toLowerCase(BA.cul);
        if (ba.subExists(this.eventName)) {
            animation.setAnimationListener(new Animation.AnimationListener() { // from class: giuseppe.salvi.icos.library.ICOSSlideAnimation.1
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation2) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation2) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation2) {
                    ba.raiseEvent(animation2, ICOSSlideAnimation.this.eventName, new Object[0]);
                }
            });
        }
    }

    public static double getVersion() {
        return 1.4d;
    }
}
