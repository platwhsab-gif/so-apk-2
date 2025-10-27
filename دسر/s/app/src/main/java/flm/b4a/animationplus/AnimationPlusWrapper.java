package flm.b4a.animationplus;

import android.util.Log;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.AnticipateOvershootInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.CycleInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.AnimationWrapper;

@BA.Version(2.0f)
@BA.ActivityObject
@BA.ShortName("AnimationPlus")
/* loaded from: classes.dex */
public class AnimationPlusWrapper extends AnimationWrapper {
    public static final int INTERPOLATOR_ACCELERATE = 4;
    public static final int INTERPOLATOR_ACCELERATE_DECELERATE = 5;
    public static final int INTERPOLATOR_ANTICIPATE = 1;
    public static final int INTERPOLATOR_ANTICIPATE_OVERSHOOT = 2;
    public static final int INTERPOLATOR_BOUNCE = 7;
    public static final int INTERPOLATOR_CYCLE = 8;
    public static final int INTERPOLATOR_DECELERATE = 6;
    public static final int INTERPOLATOR_LINEAR = 0;
    public static final int INTERPOLATOR_OVERSHOOT = 3;
    public static final int REPEAT_INFINITE = -1;

    public void SetInterpolatorWithParam(int Interpolator, float Param) {
        switch (Interpolator) {
            case 1:
                getObject().setInterpolator(new AnticipateInterpolator(Param));
                break;
            case 2:
                getObject().setInterpolator(new AnticipateOvershootInterpolator(Param));
                break;
            case 3:
                getObject().setInterpolator(new OvershootInterpolator(Param));
                break;
            case 4:
                getObject().setInterpolator(new AccelerateInterpolator(Param));
                break;
            case 5:
                getObject().setInterpolator(new AccelerateDecelerateInterpolator());
                break;
            case 6:
                getObject().setInterpolator(new DecelerateInterpolator(Param));
                break;
            case 7:
                getObject().setInterpolator(new BounceInterpolator());
                break;
            case 8:
                getObject().setInterpolator(new CycleInterpolator(Param));
                break;
            default:
                getObject().setInterpolator(new LinearInterpolator());
                break;
        }
    }

    public void SetInterpolator(int Interpolator) {
        switch (Interpolator) {
            case 1:
                getObject().setInterpolator(new AnticipateInterpolator());
                break;
            case 2:
                getObject().setInterpolator(new AnticipateOvershootInterpolator());
                break;
            case 3:
                getObject().setInterpolator(new OvershootInterpolator());
                break;
            case 4:
                getObject().setInterpolator(new AccelerateInterpolator());
                break;
            case 5:
                getObject().setInterpolator(new AccelerateDecelerateInterpolator());
                break;
            case 6:
                getObject().setInterpolator(new DecelerateInterpolator());
                break;
            case 7:
                getObject().setInterpolator(new BounceInterpolator());
                break;
            case 8:
                Log.e("B4A", "The Cycle Interpolator needs a parameter (number of cycles).");
                break;
            default:
                getObject().setInterpolator(new LinearInterpolator());
                break;
        }
    }

    public long getStartOffset() {
        return getObject().getStartOffset();
    }

    public void setStartOffset(long startOffset) {
        getObject().setStartOffset(startOffset);
    }

    public boolean getPersistAfter() {
        return getObject().getFillAfter();
    }

    public void setPersistAfter(boolean persistAfter) {
        getObject().setFillAfter(persistAfter);
    }
}
