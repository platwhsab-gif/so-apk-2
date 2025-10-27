package anywheresoftware.b4a.objects;

import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;
import com.jeremyfeinstein.slidingmenu.lib.SlidingMenu;

@BA.Version(1.0f)
@BA.ActivityObject
@BA.ShortName("SlidingMenu")
/* loaded from: classes.dex */
public class SlidingMenuWrapper extends AbsObjectWrapper<SlidingMenu> {
    public static int LEFT = 0;
    public static int RIGHT = 1;
    public static int BOTH = 2;

    public void Initialize(BA ba, String EventName) {
        SlidingMenu sm = new SlidingMenu(ba.activity, 1);
        setObject(sm);
        BALayout panel1 = new BALayout(ba.context);
        BALayout panel2 = new BALayout(ba.context);
        panel1.setLayoutParams(new BALayout.LayoutParams(0, 0, ba.vg.getWidth(), ba.vg.getHeight()));
        panel2.setLayoutParams(new BALayout.LayoutParams(0, 0, ba.vg.getWidth(), ba.vg.getHeight()));
        getObject().setMenu(panel1);
        getObject().setSecondaryMenu(panel2);
    }

    @BA.Pixel
    public void setBehindOffset(int i) {
        getObject().setBehindOffset(i);
    }

    public PanelWrapper getMenu() {
        return (PanelWrapper) AbsObjectWrapper.ConvertToWrapper(new PanelWrapper(), getObject().getMenu());
    }

    public PanelWrapper getSecondaryMenu() {
        return (PanelWrapper) AbsObjectWrapper.ConvertToWrapper(new PanelWrapper(), getObject().getSecondaryMenu());
    }

    public void HideMenus() {
        getObject().showContent();
    }

    public void ShowMenu() {
        getObject().showMenu();
    }

    public void ShowSecondaryMenu() {
        getObject().showSecondaryMenu();
    }

    public boolean getSecondaryVisible() {
        return getObject().isSecondaryMenuShowing();
    }

    public boolean getVisible() {
        return getObject().isMenuShowing();
    }

    public void setMode(int i) {
        getObject().setMode(i);
    }

    public int getMode() {
        return getObject().getMode();
    }
}
