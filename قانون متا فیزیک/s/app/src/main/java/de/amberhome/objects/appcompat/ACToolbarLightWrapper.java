package de.amberhome.objects.appcompat;

import android.support.v7.widget.Toolbar;
import android.view.ContextThemeWrapper;
import android.view.MenuItem;
import android.view.View;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.R;
import de.amberhome.objects.internal.InternalToolbar;

@BA.ActivityObject
@BA.ShortName("ACToolBarLight")
/* loaded from: classes.dex */
public class ACToolbarLightWrapper extends ACToolBarWrapper {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // anywheresoftware.b4a.objects.ViewWrapper
    @BA.Hide
    public void innerInitialize(final BA ba, final String eventName, boolean keepOldObject) {
        if (!keepOldObject) {
            ContextThemeWrapper wrapper = new ContextThemeWrapper(ba.context, R.style.ThemeOverlay_AppCompat_ActionBar);
            setObject(new InternalToolbar(wrapper));
            ((InternalToolbar) getObject()).setPopupTheme(R.style.ThemeOverlay_AppCompat_Light);
            ((InternalToolbar) getObject()).setEventName(eventName);
        }
        super.innerInitialize(ba, eventName, true);
        if (ba.subExists(eventName + "_navigationitemclick")) {
            ((Toolbar) getObject()).setNavigationOnClickListener(new View.OnClickListener() { // from class: de.amberhome.objects.appcompat.ACToolbarLightWrapper.1
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    ba.raiseEventFromUI(ACToolbarLightWrapper.this.getObject(), eventName + "_navigationitemclick", new Object[0]);
                }
            });
        }
        if (ba.subExists(eventName + "_menuitemclick")) {
            ((Toolbar) getObject()).setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: de.amberhome.objects.appcompat.ACToolbarLightWrapper.2
                @Override // android.support.v7.widget.Toolbar.OnMenuItemClickListener
                public boolean onMenuItemClick(MenuItem menuItem) {
                    ba.raiseEventFromUI(this, eventName + "_menuitemclick", new ACMenuItemWrapper(menuItem));
                    return true;
                }
            });
        }
    }
}
