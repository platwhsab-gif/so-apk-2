package de.amberhome.navdrawer;

import android.graphics.drawable.Drawable;
import android.support.v4.view.GravityCompat;
import android.support.v4.view.ViewCompat;
import android.support.v4.widget.ViewDragHelper;
import android.view.View;
import android.view.ViewGroup;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.PanelWrapper;
import de.amberhome.navdrawer.DrawerLayout;
import java.lang.reflect.Field;

@BA.ActivityObject
@BA.Version(1.2f)
@BA.Author("Markus Stipp")
@BA.ShortName("AHNavigationDrawer")
/* loaded from: classes.dex */
public class NavigationDrawer {
    private PanelWrapper mContentPanel;
    private String mEventName;
    private DrawerLayout mNavDrawer;
    private PanelWrapper mNavigationPanel;
    private PanelWrapper mNavigationPanel2;
    private BA mba;
    public int DRAWERSTATE_IDLE = 0;
    public int DRAWERSTATE_SETTLING = 2;
    public int DRAWERSTATE_DRAGGING = 1;
    public int GRAVITY_START = 8388611;
    public int GRAVITY_END = GravityCompat.END;
    public int GRAVITY_LEFT = 3;
    public int GRAVITY_RIGHT = 5;
    public int LOCK_MODE_UNLOCKED = 0;
    public int LOCK_MODE_LOCKED_OPEN = 2;
    public int LOCK_MODE_LOCKED_CLOSED = 1;

    public void Initialize(BA ba, String EventName, PanelWrapper Panel, int NavWidth) {
        Initialize2(ba, EventName, Panel, NavWidth, 8388611);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Initialize2(BA ba, String EventName, PanelWrapper Panel, int NavWidth, int Gravity) {
        DrawerLayout.LayoutParams lp = new DrawerLayout.LayoutParams(-1, -1);
        this.mba = ba;
        this.mEventName = EventName.toLowerCase();
        this.mNavDrawer = new DrawerLayout(ba.context);
        this.mNavDrawer.setLayoutParams(lp);
        this.mContentPanel = new PanelWrapper();
        this.mContentPanel.Initialize(ba, "");
        this.mNavigationPanel = new PanelWrapper();
        this.mNavigationPanel.Initialize(ba, "");
        DrawerLayout.LayoutParams navlp = new DrawerLayout.LayoutParams(NavWidth, -1, Gravity);
        this.mNavDrawer.addView((View) this.mContentPanel.getObject(), -1, -1);
        this.mNavDrawer.addView((View) this.mNavigationPanel.getObject(), navlp);
        ((ViewGroup) Panel.getObject()).addView(this.mNavDrawer);
        this.mNavDrawer.setDrawerListener(new DrawerLayout.DrawerListener() { // from class: de.amberhome.navdrawer.NavigationDrawer.1
            @Override // de.amberhome.navdrawer.DrawerLayout.DrawerListener
            public void onDrawerClosed(View arg0) {
                if (NavigationDrawer.this.mba.subExists(String.valueOf(NavigationDrawer.this.mEventName) + "_drawerclosed")) {
                    DrawerLayout.LayoutParams lp2 = (DrawerLayout.LayoutParams) arg0.getLayoutParams();
                    NavigationDrawer.this.mba.raiseEventFromUI(this, String.valueOf(NavigationDrawer.this.mEventName) + "_drawerclosed", Integer.valueOf(lp2.gravity));
                }
            }

            @Override // de.amberhome.navdrawer.DrawerLayout.DrawerListener
            public void onDrawerOpened(View arg0) {
                if (NavigationDrawer.this.mba.subExists(String.valueOf(NavigationDrawer.this.mEventName) + "_draweropened")) {
                    DrawerLayout.LayoutParams lp2 = (DrawerLayout.LayoutParams) arg0.getLayoutParams();
                    NavigationDrawer.this.mba.raiseEventFromUI(this, String.valueOf(NavigationDrawer.this.mEventName) + "_draweropened", Integer.valueOf(lp2.gravity));
                }
            }

            @Override // de.amberhome.navdrawer.DrawerLayout.DrawerListener
            public void onDrawerSlide(View arg0, float arg1) {
                if (NavigationDrawer.this.mba.subExists(String.valueOf(NavigationDrawer.this.mEventName) + "_drawerslide")) {
                    DrawerLayout.LayoutParams lp2 = (DrawerLayout.LayoutParams) arg0.getLayoutParams();
                    NavigationDrawer.this.mba.raiseEvent(this, String.valueOf(NavigationDrawer.this.mEventName) + "_drawerslide", Float.valueOf(arg1), Integer.valueOf(lp2.gravity));
                }
            }

            @Override // de.amberhome.navdrawer.DrawerLayout.DrawerListener
            public void onDrawerStateChanged(int arg0) {
                if (NavigationDrawer.this.mba.subExists(String.valueOf(NavigationDrawer.this.mEventName) + "_drawerstatechanged")) {
                    NavigationDrawer.this.mba.raiseEventFromUI(this, String.valueOf(NavigationDrawer.this.mEventName) + "_drawerstatechanged", Integer.valueOf(arg0));
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void AddSecondaryDrawer(int Width, int Gravity) {
        this.mNavigationPanel2 = new PanelWrapper();
        this.mNavigationPanel2.Initialize(this.mba, "");
        DrawerLayout.LayoutParams navlp = new DrawerLayout.LayoutParams(Width, -1, Gravity);
        this.mNavDrawer.addView((View) this.mNavigationPanel2.getObject(), navlp);
    }

    public PanelWrapper getContentPanel() {
        return this.mContentPanel;
    }

    public PanelWrapper getNavigationPanel() {
        return this.mNavigationPanel;
    }

    public PanelWrapper getSecondaryNavigationPanel() {
        return this.mNavigationPanel2;
    }

    public void OpenDrawer() {
        this.mNavDrawer.openDrawer(8388611);
    }

    public void OpenDrawer2(int Gravity) {
        this.mNavDrawer.openDrawer(Gravity);
    }

    public void CloseDrawer() {
        this.mNavDrawer.closeDrawer(8388611);
    }

    public void CloseDrawer2(int Gravity) {
        this.mNavDrawer.closeDrawer(Gravity);
    }

    public boolean IsDrawerOpen() {
        return this.mNavDrawer.isDrawerOpen(8388611);
    }

    public boolean IsDrawerOpen2(int Gravity) {
        return this.mNavDrawer.isDrawerOpen(Gravity);
    }

    public void setShadowDrawable(Drawable Drawable) {
        this.mNavDrawer.setDrawerShadow(Drawable, 8388611);
    }

    public void SetShadowDrawable(int Gravity, Drawable Drawable) {
        this.mNavDrawer.setDrawerShadow(Drawable, Gravity);
    }

    public void SetLockMode(int Gravity, int LockMode) {
        this.mNavDrawer.setDrawerLockMode(LockMode, Gravity);
    }

    public int GetLockMode(int Gravity) {
        return this.mNavDrawer.getDrawerLockMode(Gravity);
    }

    public int GetEdgeSize(int Gravity) throws IllegalAccessException, NoSuchFieldException, RuntimeException {
        String dragger;
        DrawerLayout mDrawerLayout = this.mNavDrawer;
        if (GravityCompat.getAbsoluteGravity(Gravity, ViewCompat.getLayoutDirection(this.mNavDrawer)) == 3) {
            dragger = "mLeftDragger";
        } else {
            dragger = "mRightDragger";
        }
        Field mDragger = mDrawerLayout.getClass().getDeclaredField(dragger);
        mDragger.setAccessible(true);
        ViewDragHelper draggerObj = (ViewDragHelper) mDragger.get(mDrawerLayout);
        Field mEdgeSize = draggerObj.getClass().getDeclaredField("mEdgeSize");
        mEdgeSize.setAccessible(true);
        return mEdgeSize.getInt(draggerObj);
    }

    public void SetEdgeSize(int Gravity, int EdgeSize) throws IllegalAccessException, NoSuchFieldException, RuntimeException {
        String dragger;
        DrawerLayout mDrawerLayout = this.mNavDrawer;
        if (GravityCompat.getAbsoluteGravity(Gravity, ViewCompat.getLayoutDirection(this.mNavDrawer)) == 3) {
            dragger = "mLeftDragger";
        } else {
            dragger = "mRightDragger";
        }
        Field mDragger = mDrawerLayout.getClass().getDeclaredField(dragger);
        mDragger.setAccessible(true);
        ViewDragHelper draggerObj = (ViewDragHelper) mDragger.get(mDrawerLayout);
        Field mEdgeSize = draggerObj.getClass().getDeclaredField("mEdgeSize");
        mEdgeSize.setAccessible(true);
        mEdgeSize.setInt(draggerObj, EdgeSize);
    }
}
