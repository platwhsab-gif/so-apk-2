package flm.b4a.animationplus;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.BA;

@BA.ActivityObject
@BA.ShortName("AnimationDrawable")
/* loaded from: classes.dex */
public class AnimationDrawable extends AbsObjectWrapper<android.graphics.drawable.AnimationDrawable> {
    public void Initialize() {
        setObject(new android.graphics.drawable.AnimationDrawable());
    }

    public void AddFrame(Object Frame, int Duration) throws Exception {
        if (Frame instanceof Bitmap) {
            BitmapDrawable bd = new BitmapDrawable(BA.applicationContext.getResources(), (Bitmap) Frame);
            getObject().addFrame(bd, Duration);
        } else {
            if (Frame instanceof Drawable) {
                getObject().addFrame((Drawable) Frame, Duration);
                return;
            }
            throw new Exception("Frame is neither a Bitmap nor a Drawable.");
        }
    }

    public int GetDuration(int Index) {
        return getObject().getDuration(Index);
    }

    public Drawable GetFrame(int Index) {
        return getObject().getFrame(Index);
    }

    public int GetNumberOfFrames() {
        return getObject().getNumberOfFrames();
    }

    public boolean getOneShot() {
        return getObject().isOneShot();
    }

    public void setOneShot(boolean OneShot) {
        getObject().setOneShot(OneShot);
    }

    public boolean IsRunning() {
        return getObject().isRunning();
    }

    public void Start() {
        getObject().start();
    }

    public void Stop() {
        getObject().stop();
    }
}
