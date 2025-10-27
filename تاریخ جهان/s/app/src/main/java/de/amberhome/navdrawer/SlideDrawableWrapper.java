package de.amberhome.navdrawer;

import android.graphics.drawable.Drawable;
import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.BA;

@BA.ShortName("SlideDrawable")
/* loaded from: classes.dex */
public class SlideDrawableWrapper extends AbsObjectWrapper<SlideDrawable> {
    public void Initialize(Drawable wrapped) {
        SlideDrawable sd = new SlideDrawable(wrapped);
        sd.setOffsetBy(0.33333334f);
        setObject(sd);
    }

    public void setOffsetBy(float Offset) {
        getObject().setOffsetBy(Offset);
    }

    public void setOffset(float Offset) {
        getObject().setOffset(Offset);
    }

    public float getOffset() {
        return getObject().getOffset();
    }
}
