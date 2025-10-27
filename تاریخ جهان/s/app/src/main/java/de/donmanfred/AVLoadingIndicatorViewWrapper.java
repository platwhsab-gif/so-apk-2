package de.donmanfred;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.objects.LabelWrapper;
import anywheresoftware.b4a.objects.PanelWrapper;
import anywheresoftware.b4a.objects.ViewWrapper;
import anywheresoftware.b4a.objects.collections.Map;
import com.wang.avi.AVLoadingIndicatorView;

@BA.Version(1.0f)
@BA.ShortName("LoadingIndicatorView")
/* loaded from: classes.dex */
public class AVLoadingIndicatorViewWrapper extends ViewWrapper<AVLoadingIndicatorView> implements Common.DesignerCustomView {
    private BA ba;
    private String eventName;
    private int indicatorId = 0;

    public void Initialize(BA ba, int i) {
        this.indicatorId = i;
        _initialize(ba, null, "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // anywheresoftware.b4a.keywords.Common.DesignerCustomView
    @BA.Hide
    public void _initialize(BA ba, Object obj, String str) {
        this.ba = ba;
        setObject(new AVLoadingIndicatorView(ba.context));
        ((AVLoadingIndicatorView) getObject()).setIndicatorId(this.indicatorId);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setIndicatorId(int i) {
        ((AVLoadingIndicatorView) getObject()).setIndicatorId(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getIndicatorColor() {
        return ((AVLoadingIndicatorView) getObject()).getIndicatorColor();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setIndicatorColor(int i) {
        ((AVLoadingIndicatorView) getObject()).setIndicatorColor(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void AddToParent(ViewGroup viewGroup, @BA.Pixel int i, @BA.Pixel int i2, @BA.Pixel int i3, @BA.Pixel int i4) {
        viewGroup.addView((View) getObject(), new BALayout.LayoutParams(i, i2, i3, i4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // anywheresoftware.b4a.keywords.Common.DesignerCustomView
    public void DesignerCreateView(PanelWrapper panelWrapper, LabelWrapper labelWrapper, Map map) {
        AddToParent((ViewGroup) ((ViewGroup) panelWrapper.getObject()).getParent(), panelWrapper.getLeft(), panelWrapper.getTop(), panelWrapper.getWidth(), panelWrapper.getHeight());
        panelWrapper.RemoveView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void setLeft(int i) {
        ((BALayout.LayoutParams) ((AVLoadingIndicatorView) getObject()).getLayoutParams()).left = i;
        ((AVLoadingIndicatorView) getObject()).getParent().requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public int getLeft() {
        return ((BALayout.LayoutParams) ((AVLoadingIndicatorView) getObject()).getLayoutParams()).left;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void setTop(int i) {
        ((BALayout.LayoutParams) ((AVLoadingIndicatorView) getObject()).getLayoutParams()).top = i;
        ((AVLoadingIndicatorView) getObject()).getParent().requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public int getTop() {
        return ((BALayout.LayoutParams) ((AVLoadingIndicatorView) getObject()).getLayoutParams()).top;
    }

    private static Drawable GetApplicationDrawable(String str) {
        int identifier = BA.applicationContext.getResources().getIdentifier(str, "drawable", BA.packageName);
        if (identifier == 0) {
            return null;
        }
        return BA.applicationContext.getResources().getDrawable(identifier);
    }

    private static int GetApplicationDrawableID(String str) {
        return BA.applicationContext.getResources().getIdentifier(str, "drawable", BA.packageName);
    }
}
