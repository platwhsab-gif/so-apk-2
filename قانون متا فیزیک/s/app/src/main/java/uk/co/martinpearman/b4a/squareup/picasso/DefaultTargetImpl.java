package uk.co.martinpearman.b4a.squareup.picasso;

import android.graphics.Bitmap;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.drawable.CanvasWrapper;
import com.squareup.picasso.Target;

@BA.Hide
/* loaded from: classes.dex */
public class DefaultTargetImpl implements Target {
    private BA mBA;
    private String mEventName;
    private Object mTag;

    public DefaultTargetImpl(BA pBA, String pEventName, Object pTag) {
        this.mBA = pBA;
        this.mEventName = pEventName;
        this.mTag = pTag;
    }

    public boolean equals(Object pObject) {
        if (pObject == this) {
            return true;
        }
        if (pObject == null || pObject.getClass() != getClass()) {
            return false;
        }
        DefaultTargetImpl target = (DefaultTargetImpl) pObject;
        return this.mBA == target.getBA() && this.mEventName.equals(target.getEventName()) && this.mTag == target.getTag();
    }

    protected BA getBA() {
        return this.mBA;
    }

    protected String getEventName() {
        return this.mEventName;
    }

    protected Object getTag() {
        return this.mTag;
    }

    public int hashCode() {
        int hashCode = this.mBA.hashCode() + 31;
        return (((hashCode * 31) + this.mEventName.hashCode()) * 31) + this.mTag.hashCode();
    }

    public void onError() {
        String eventName = (String.valueOf(this.mEventName) + "_Error").toLowerCase(BA.cul);
        if (this.mBA.subExists(eventName)) {
            this.mBA.raiseEvent(this, eventName, this.mTag);
        }
    }

    public void onSuccess(Bitmap pBitmap) {
        String eventName = (String.valueOf(this.mEventName) + "_Success").toLowerCase(BA.cul);
        if (this.mBA.subExists(eventName)) {
            CanvasWrapper.BitmapWrapper wrapper = new CanvasWrapper.BitmapWrapper();
            wrapper.setObject(pBitmap);
            this.mBA.raiseEvent(this, eventName, wrapper, this.mTag);
        }
    }
}
