package de.amberhome.objects.appcompat;

import android.graphics.drawable.Drawable;
import android.support.v4.view.MenuItemCompat;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.BA;

@BA.ShortName("ACMenuItem")
/* loaded from: classes.dex */
public class ACMenuItemWrapper extends AbsObjectWrapper<MenuItem> {
    public static int SHOW_AS_ACTION_IF_ROOM = 1;
    public static int SHOW_AS_ACTION_NEVER = 0;
    public static int SHOW_AS_ACTION_WITH_TEXT = 4;
    public static int SHOW_AS_ACTION_ALWAYS = 2;

    public ACMenuItemWrapper() {
    }

    public ACMenuItemWrapper(MenuItem menuItem) {
        setObject(menuItem);
    }

    public void setIcon(Drawable Icon) {
        getObject().setIcon(Icon);
    }

    public Drawable getIcon() {
        return getObject().getIcon();
    }

    public void setCheckable(boolean Cheackable) {
        getObject().setCheckable(Cheackable);
    }

    public boolean getCheckable() {
        return getObject().isCheckable();
    }

    public void setChecked(boolean Checked) {
        getObject().setChecked(Checked);
    }

    public boolean getChecked() {
        return getObject().isChecked();
    }

    public void setEnabled(boolean Enabled) {
        getObject().setEnabled(Enabled);
    }

    public boolean getEnabled() {
        return getObject().isEnabled();
    }

    public void setVisible(boolean Visible) {
        getObject().setVisible(Visible);
    }

    public boolean getVisible() {
        return getObject().isVisible();
    }

    public void setTitle(CharSequence Title) {
        getObject().setTitle(Title);
    }

    public String getTitle() {
        return String.valueOf(getObject().getTitle());
    }

    public int getId() {
        return getObject().getItemId();
    }

    public int getGroupId() {
        return getObject().getGroupId();
    }

    public ACSubMenuWrapper getSubMenu() {
        return new ACSubMenuWrapper(getObject().getSubMenu());
    }

    public void setShowAsAction(int ActionType) {
        MenuItemCompat.setShowAsAction(getObject(), ActionType);
    }

    public void setSearchView(ACSearchViewWrapper SearchView) {
        ViewGroup v = (ViewGroup) SearchView.mSearchView.getParent();
        if (v != null) {
            v.removeView(SearchView.mSearchView);
        }
        MenuItemCompat.setShowAsAction(getObject(), 9);
        MenuItemCompat.setActionView(getObject(), SearchView.mSearchView);
    }

    public void setActionView(View View) {
        MenuItemCompat.setActionView(getObject(), View);
    }

    public void setItemCollapsed(boolean Flag) {
        if (Flag) {
            MenuItemCompat.collapseActionView(getObject());
        } else {
            MenuItemCompat.expandActionView(getObject());
        }
    }

    public boolean getItemCollapsed() {
        return !MenuItemCompat.isActionViewExpanded(getObject());
    }
}
