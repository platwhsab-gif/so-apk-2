package de.amberhome.objects.appcompat;

import android.graphics.drawable.Drawable;
import android.support.v7.widget.PopupMenu;
import android.view.MenuItem;
import android.view.View;
import anywheresoftware.b4a.BA;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

@BA.ActivityObject
@BA.ShortName("ACPopupMenu")
/* loaded from: classes.dex */
public class ACPopupMenuWrapper {
    private BA mBa;
    private String mEventName;
    private PopupMenu mPopupMenu;
    private boolean mShowIcons = false;

    public void Initialize(BA ba, String EventName, View View) {
        this.mBa = ba;
        this.mEventName = EventName.toLowerCase(BA.cul);
        this.mPopupMenu = new PopupMenu(ba.activity, View);
        this.mPopupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: de.amberhome.objects.appcompat.ACPopupMenuWrapper.1
            @Override // android.support.v7.widget.PopupMenu.OnMenuItemClickListener
            public boolean onMenuItemClick(MenuItem menuItem) {
                ACPopupMenuWrapper.this.mBa.raiseEventFromUI(this, ACPopupMenuWrapper.this.mEventName + "_itemclicked", new ACMenuItemWrapper(menuItem));
                return true;
            }
        });
        this.mPopupMenu.setOnDismissListener(new PopupMenu.OnDismissListener() { // from class: de.amberhome.objects.appcompat.ACPopupMenuWrapper.2
            @Override // android.support.v7.widget.PopupMenu.OnDismissListener
            public void onDismiss(PopupMenu arg0) {
                ACPopupMenuWrapper.this.mBa.raiseEventFromUI(this, ACPopupMenuWrapper.this.mEventName + "_closed", new Object[0]);
            }
        });
    }

    public ACMenuItemWrapper AddMenuItem(int ItemId, CharSequence Title, Drawable Icon) {
        MenuItem item = this.mPopupMenu.getMenu().add(0, ItemId, 0, Title);
        if (Icon != null) {
            item.setIcon(Icon);
            if (!this.mShowIcons) {
                ShowIcons(true);
                this.mShowIcons = true;
            }
        }
        return new ACMenuItemWrapper(item);
    }

    public void RemoveMenuItem(int ItemId) {
        this.mPopupMenu.getMenu().removeItem(ItemId);
    }

    public MenuItem GetItem(int ItemId) {
        return this.mPopupMenu.getMenu().getItem(ItemId);
    }

    public void Show() {
        this.mPopupMenu.show();
    }

    public void Close() {
        this.mPopupMenu.dismiss();
    }

    public ACMenuWrapper GetMenu() {
        return new ACMenuWrapper(this.mPopupMenu.getMenu());
    }

    private void ShowIcons(boolean Show) {
        try {
            Field[] fields = this.mPopupMenu.getClass().getDeclaredFields();
            for (Field field : fields) {
                if ("mPopup".equals(field.getName())) {
                    field.setAccessible(true);
                    Object menuPopupHelper = field.get(this.mPopupMenu);
                    Class<?> classPopupHelper = Class.forName(menuPopupHelper.getClass().getName());
                    Method setForceIcons = classPopupHelper.getMethod("setForceShowIcon", Boolean.TYPE);
                    setForceIcons.invoke(menuPopupHelper, true);
                    return;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
