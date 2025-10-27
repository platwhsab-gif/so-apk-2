package de.amberhome.objects.appcompat;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.drawable.BitmapDrawable;

@BA.ShortName("ACSubMenu")
/* loaded from: classes.dex */
public class ACSubMenuWrapper extends AbsObjectWrapper<SubMenu> {
    public ACSubMenuWrapper() {
    }

    public ACSubMenuWrapper(SubMenu menu) {
        setObject(menu);
    }

    public void setHeaderIcon(Drawable Icon) {
        getObject().setHeaderIcon(Icon);
    }

    public void setHeaderTitle(CharSequence Title) {
        getObject().setHeaderTitle(Title);
    }

    public void ClearHeader() {
        getObject().clearHeader();
    }

    public void setIcon(Drawable Icon) {
        getObject().setIcon(Icon);
    }

    public ACMenuItemWrapper Add(int ItemId, int SortOrder, CharSequence Title, Bitmap Icon) {
        return AddWithGroup(0, ItemId, SortOrder, Title, Icon);
    }

    public ACMenuItemWrapper AddWithGroup(int GroupId, int ItemId, int SortOrder, CharSequence Title, Bitmap Icon) {
        Drawable d = null;
        if (Icon != null) {
            BitmapDrawable bd = new BitmapDrawable();
            bd.Initialize(Icon);
            Drawable d2 = bd.getObject();
            d = d2;
        }
        return AddWithGroup2(GroupId, ItemId, SortOrder, Title, d);
    }

    public ACMenuItemWrapper Add2(int ItemId, int SortOrder, CharSequence Title, Drawable Icon) {
        return AddWithGroup2(0, ItemId, SortOrder, Title, Icon);
    }

    public ACMenuItemWrapper AddWithGroup2(int GroupId, int ItemId, int SortOrder, CharSequence Title, Drawable Icon) {
        MenuItem item = getObject().add(GroupId, ItemId, 65536 + SortOrder, Title);
        if (Icon != null) {
            item.setIcon(Icon);
        }
        return new ACMenuItemWrapper(item);
    }

    public void SetGroupEnabled(int GroupId, boolean Enable) {
        getObject().setGroupEnabled(GroupId, Enable);
    }

    public void SetGroupVisible(int GroupId, boolean Visible) {
        getObject().setGroupVisible(GroupId, Visible);
    }

    public void SetGroupCheckable(int GroupId, boolean Checkable, boolean Exclusive) {
        getObject().setGroupCheckable(GroupId, Checkable, Exclusive);
    }

    public ACSubMenuWrapper AddSubMenu(int GroupId, int ItemId, int SortOrder, CharSequence Title) {
        SubMenu subMenu = getObject().addSubMenu(GroupId, ItemId, SortOrder, Title);
        return new ACSubMenuWrapper(subMenu);
    }

    public void Clear() {
        getObject().clear();
    }

    public void Close() {
        getObject().close();
    }

    public ACMenuItemWrapper FindItem(int ItemId) {
        MenuItem item = getObject().findItem(ItemId);
        if (item != null) {
            ACMenuItemWrapper ret = new ACMenuItemWrapper(item);
            return ret;
        }
        return null;
    }

    public ACMenuItemWrapper GetItem(int Index) {
        return new ACMenuItemWrapper(getObject().getItem(Index));
    }

    public void RemoveItem(int ItemId) {
        getObject().removeItem(ItemId);
    }

    public void RemoveGroup(int GroupId) {
        getObject().removeGroup(GroupId);
    }

    public int Size() {
        return getObject().size();
    }
}
