package anywheresoftware.b4a.objects;

import android.content.Context;
import android.view.View;
import android.widget.ProgressBar;
import anywheresoftware.b4a.BA;
import java.util.HashMap;

@BA.ActivityObject
@BA.ShortName("ProgressBar")
/* loaded from: classes.dex */
public class ProgressBarWrapper extends ViewWrapper<ProgressBar> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // anywheresoftware.b4a.objects.ViewWrapper
    @BA.Hide
    public void innerInitialize(BA ba, String eventName, boolean keepOldObject) {
        if (!keepOldObject) {
            ProgressBar pb1 = new ProgressBar(ba.context, null, android.R.attr.progressBarStyleHorizontal);
            ProgressBar pb = new ProgressBar(ba.context, null, android.R.attr.progressBarStyle);
            pb1.setIndeterminateDrawable(pb.getIndeterminateDrawable());
            setObject(pb1);
            ((ProgressBar) getObject()).setMax(100);
            ((ProgressBar) getObject()).setIndeterminate(false);
        }
        super.innerInitialize(ba, eventName, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getProgress() {
        return ((ProgressBar) getObject()).getProgress();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setProgress(int value) {
        ((ProgressBar) getObject()).setProgress(value);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setIndeterminate(boolean value) {
        ((ProgressBar) getObject()).setIndeterminate(value);
        ((ProgressBar) getObject()).invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean getIndeterminate() {
        return ((ProgressBar) getObject()).isIndeterminate();
    }

    @BA.Hide
    public static View build(Object prev, HashMap<String, Object> props, boolean designer, Object tag) throws Exception {
        boolean indeterminate = ((Boolean) props.get("indeterminate")).booleanValue();
        if (prev == null) {
            String nativeClass = (String) props.get("nativeClass");
            if (nativeClass != null && nativeClass.length() > 0) {
                ViewWrapper.buildNativeView((Context) tag, ProgressBar.class, props, designer);
            } else {
                ProgressBar pb1 = new ProgressBar((Context) tag, null, android.R.attr.progressBarStyleHorizontal);
                ProgressBar pb = new ProgressBar((Context) tag, null, android.R.attr.progressBarStyle);
                pb1.setIndeterminateDrawable(pb.getIndeterminateDrawable());
                prev = pb1;
            }
        }
        ProgressBar v = (ProgressBar) ViewWrapper.build(prev, props, designer);
        v.setIndeterminate(indeterminate);
        v.setMax(100);
        if (designer) {
            v.setProgress(20);
        }
        return v;
    }
}
