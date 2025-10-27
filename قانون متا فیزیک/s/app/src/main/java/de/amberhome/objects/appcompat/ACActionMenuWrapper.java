package de.amberhome.objects.appcompat;

import android.graphics.Rect;
import android.support.v7.widget.ActionMenuView;
import android.view.MenuItem;
import android.view.View;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.objects.CustomViewWrapper;
import anywheresoftware.b4a.objects.LabelWrapper;
import anywheresoftware.b4a.objects.PanelWrapper;
import anywheresoftware.b4a.objects.R;
import anywheresoftware.b4a.objects.ViewWrapper;
import anywheresoftware.b4a.objects.collections.Map;

@BA.ActivityObject
@BA.ShortName("ACActionMenu")
/* loaded from: classes.dex */
public class ACActionMenuWrapper extends ViewWrapper<ActionMenuView> implements Common.DesignerCustomView {
    public static final int THEME_DARK = 1;
    public static final int THEME_LIGHT = 2;

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void Initialize(BA ba, String EventName) {
        super.Initialize(ba, EventName);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // anywheresoftware.b4a.objects.ViewWrapper
    @BA.Hide
    public void innerInitialize(final BA ba, final String eventName, boolean keepOldObject) {
        if (!keepOldObject) {
            setObject(new ActionMenuView(ba.context));
        }
        super.innerInitialize(ba, eventName, true);
        if (ba.subExists(eventName + "_menuitemclick")) {
            ((ActionMenuView) getObject()).setOnMenuItemClickListener(new ActionMenuView.OnMenuItemClickListener() { // from class: de.amberhome.objects.appcompat.ACActionMenuWrapper.1
                @Override // android.support.v7.widget.ActionMenuView.OnMenuItemClickListener
                public boolean onMenuItemClick(MenuItem menuItem) {
                    ba.raiseEventFromUI(ACActionMenuWrapper.this.getObject(), eventName + "_menuitemclick", new ACMenuItemWrapper(menuItem));
                    return true;
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // anywheresoftware.b4a.keywords.Common.DesignerCustomView
    public void DesignerCreateView(PanelWrapper base, LabelWrapper label, Map props) {
        setBackground(base.getBackground());
        setTag(base.getTag());
        setVisible(base.getVisible());
        setEnabled(base.getEnabled());
        if (props.Get("PopupTheme") != null) {
            if (props.Get("PopupTheme").equals("LIGHT")) {
                setPopupTheme(2);
            } else if (props.Get("PopupTheme").equals("DARK")) {
                setPopupTheme(1);
            }
        }
        CustomViewWrapper.replaceBaseWithView2(base, (View) getObject());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACMenuWrapper getMenu() {
        return new ACMenuWrapper(((ActionMenuView) getObject()).getMenu());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setPopupTheme(int Theme) {
        ((ActionMenuView) getObject()).setPopupTheme(Theme == 1 ? R.style.ThemeOverlay_AppCompat_Dark : R.style.ThemeOverlay_AppCompat_Light);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setOverflowMenuOpen(boolean Show) {
        if (Show) {
            ((ActionMenuView) getObject()).showOverflowMenu();
        } else {
            ((ActionMenuView) getObject()).hideOverflowMenu();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean getOverflowMenuOpen() {
        return ((ActionMenuView) getObject()).isOverflowMenuShowing();
    }

    @Override // anywheresoftware.b4a.keywords.Common.DesignerCustomView
    @BA.Hide
    public void _initialize(BA ba, Object activityClass, String EventName) {
        Initialize(ba, EventName);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void Invalidate2(Rect Rect) {
        super.Invalidate2(Rect);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void Invalidate3(int Left, int Top, int Right, int Bottom) {
        super.Invalidate3(Left, Top, Right, Bottom);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void SetColorAnimated(int Duration, int FromColor, int ToColor) {
        super.SetColorAnimated(Duration, FromColor, ToColor);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void SetVisibleAnimated(int Duration, boolean Visible) {
        super.SetVisibleAnimated(Duration, Visible);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void SetLayoutAnimated(int Duration, int Left, int Top, int Width, int Height) {
        super.SetLayoutAnimated(Duration, Left, Top, Width, Height);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void SetLayout(int Left, int Top, int Width, int Height) {
        super.SetLayout(Left, Top, Width, Height);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void setLeft(int Left) {
        super.setLeft(Left);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public int getLeft() {
        return super.getLeft();
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void setTop(int Top) {
        super.setTop(Top);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public int getTop() {
        return super.getTop();
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void setWidth(int Width) {
        super.setWidth(Width);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public int getWidth() {
        return super.getWidth();
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void setHeight(int Height) {
        super.setHeight(Height);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public int getHeight() {
        return super.getHeight();
    }
}
