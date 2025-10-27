package flm.b4a.animationplus;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.BA;

@BA.ActivityObject
@BA.ShortName("TransitionDrawable")
/* loaded from: classes.dex */
public class TransitionDrawable extends AbsObjectWrapper<android.graphics.drawable.TransitionDrawable> {
    private Drawable ConvertLayer(Object Layer) throws Exception {
        if (Layer instanceof Bitmap) {
            return new BitmapDrawable(BA.applicationContext.getResources(), (Bitmap) Layer);
        }
        if (Layer instanceof Drawable) {
            return (Drawable) Layer;
        }
        throw new Exception("The layer is neither a Bitmap nor a Drawable.");
    }

    public void Initialize(Object Layer1, Object Layer2) throws Exception {
        setObject(new android.graphics.drawable.TransitionDrawable(new Drawable[]{ConvertLayer(Layer1), ConvertLayer(Layer2)}));
    }

    public void StartTransition_1To2(int Duration) {
        getObject().startTransition(Duration);
    }

    public void ReverseTransition_2To1(int Duration) {
        getObject().reverseTransition(Duration);
    }

    public void ShowFirstLayer() {
        getObject().resetTransition();
    }

    public boolean getCrossFadeEnabled() {
        return getObject().isCrossFadeEnabled();
    }

    public void setCrossFadeEnabled(boolean Enabled) {
        getObject().setCrossFadeEnabled(Enabled);
    }
}
