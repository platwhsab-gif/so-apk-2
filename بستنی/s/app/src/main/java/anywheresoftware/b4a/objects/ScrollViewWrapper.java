package anywheresoftware.b4a.objects;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.v4.media.TransportMediator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.DynamicBuilder;
import java.util.HashMap;

@BA.ActivityObject
@BA.ShortName("ScrollView")
/* loaded from: classes.dex */
public class ScrollViewWrapper extends ViewWrapper<ScrollView> {
    private PanelWrapper pw = new PanelWrapper();

    public void Initialize(BA ba, int Height) {
        Initialize2(ba, Height, "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Initialize2(BA ba, int Height, String EventName) {
        super.Initialize(ba, EventName);
        PanelWrapper p = new PanelWrapper();
        p.Initialize(ba, "");
        ((ScrollView) getObject()).addView((View) p.getObject(), -1, Height);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // anywheresoftware.b4a.objects.ViewWrapper
    @BA.Hide
    public void innerInitialize(BA ba, String EventName, boolean keepOldObject) {
        if (!keepOldObject) {
            setObject(new MyScrollView(ba.context));
        }
        super.innerInitialize(ba, EventName, true);
        if (ba.subExists(String.valueOf(EventName) + "_scrollchanged") && (getObject() instanceof MyScrollView)) {
            MyScrollView m = (MyScrollView) getObject();
            m.ba = ba;
            m.eventName = EventName;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PanelWrapper getPanel() {
        this.pw.setObject((ViewGroup) ((ScrollView) getObject()).getChildAt(0));
        return this.pw;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void FullScroll(boolean Bottom) {
        ((ScrollView) getObject()).fullScroll(Bottom ? TransportMediator.KEYCODE_MEDIA_RECORD : 33);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getScrollPosition() {
        return ((ScrollView) getObject()).getScrollY();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setScrollPosition(int Scroll) {
        ((ScrollView) getObject()).smoothScrollTo(0, Scroll);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void ScrollToNow(int Scroll) {
        ((ScrollView) getObject()).scrollTo(0, Scroll);
    }

    @BA.Hide
    public static View build(Object prev, HashMap<String, Object> props, boolean designer, Object tag) throws Exception {
        if (prev == null) {
            prev = ViewWrapper.buildNativeView((Context) tag, MyScrollView.class, props, designer);
        }
        ScrollView v = (ScrollView) ViewWrapper.build(prev, props, designer);
        if (v.getChildCount() > 0) {
            v.removeAllViews();
        }
        HashMap<String, Object> drawProps = (HashMap) props.get("drawable");
        Drawable d = (Drawable) DynamicBuilder.build(prev, drawProps, designer, null);
        if (props.containsKey("innerHeight")) {
            BALayout b = new BALayout((Context) tag);
            v.addView(b, -1, (int) (((Integer) props.get("innerHeight")).intValue() * BALayout.getDeviceScale()));
            b.setBackgroundDrawable(d);
        } else {
            v.setBackgroundDrawable(d);
        }
        return v;
    }

    @BA.Hide
    public static class MyScrollView extends ScrollView {
        public BA ba;
        public String eventName;

        public MyScrollView(Context context) {
            super(context);
        }

        @Override // android.view.View
        protected void onScrollChanged(int l, int t, int oldl, int oldt) {
            super.onScrollChanged(l, t, oldl, oldt);
            if (this.ba != null) {
                this.ba.raiseEventFromUI(this, String.valueOf(this.eventName) + "_scrollchanged", Integer.valueOf(t));
            }
        }
    }
}
