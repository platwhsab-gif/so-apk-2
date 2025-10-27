package de.amberhome.objects.appcompat;

import android.support.v7.app.AppCompatActivity;
import android.support.v7.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import anywheresoftware.b4a.BA;

@BA.ActivityObject
@BA.ShortName("ACActionMode")
/* loaded from: classes.dex */
public class ACActionModeWrapper {
    private ActionMode.Callback mActionCallback;
    private ActionMode mActionMode;
    private BA mBa;
    private String mEventName;
    private CharSequence mSubTitle;
    private Object mTag;
    private CharSequence mTitle;

    public void Initialize(BA ba, String EventName) {
        this.mEventName = EventName.toLowerCase(BA.cul);
        this.mBa = ba;
        this.mActionCallback = new ActionMode.Callback() { // from class: de.amberhome.objects.appcompat.ACActionModeWrapper.1
            @Override // android.support.v7.view.ActionMode.Callback
            public boolean onActionItemClicked(ActionMode mode, MenuItem menuItem) {
                ACActionModeWrapper.this.mBa.raiseEventFromUI(this, ACActionModeWrapper.this.mEventName + "_itemclicked", new ACMenuItemWrapper(menuItem));
                return true;
            }

            @Override // android.support.v7.view.ActionMode.Callback
            public boolean onCreateActionMode(ActionMode mode, Menu menu) {
                ACActionModeWrapper.this.mBa.raiseEventFromUI(this, ACActionModeWrapper.this.mEventName + "_created", new ACMenuWrapper(menu));
                return true;
            }

            @Override // android.support.v7.view.ActionMode.Callback
            public void onDestroyActionMode(ActionMode mode) {
                ACActionModeWrapper.this.mBa.raiseEventFromUI(this, ACActionModeWrapper.this.mEventName + "_closed", new Object[0]);
                ACActionModeWrapper.this.mActionMode = null;
            }

            @Override // android.support.v7.view.ActionMode.Callback
            public boolean onPrepareActionMode(ActionMode mode, Menu menu) {
                ACActionModeWrapper.this.mBa.raiseEventFromUI(this, ACActionModeWrapper.this.mEventName + "_prepared", new ACMenuWrapper(menu));
                return true;
            }
        };
    }

    public void Start() {
        this.mActionMode = ((AppCompatActivity) this.mBa.context).startSupportActionMode(this.mActionCallback);
        if (this.mTitle != null) {
            this.mActionMode.setTitle(this.mTitle);
        }
        if (this.mSubTitle != null) {
            this.mActionMode.setSubtitle(this.mSubTitle);
        }
        if (this.mTag != null) {
            this.mActionMode.setTag(this.mTag);
        }
        this.mTitle = this.mActionMode.getTitle();
        this.mSubTitle = this.mActionMode.getSubtitle();
        this.mTag = this.mActionMode.getTag();
    }

    public boolean IsActive() {
        return this.mActionMode != null;
    }

    public void Finish() {
        if (this.mActionMode != null) {
            this.mActionMode.finish();
        }
    }

    public void setTitle(CharSequence Title) {
        this.mTitle = Title;
        if (this.mActionMode != null) {
            this.mActionMode.setTitle(Title);
        }
    }

    public String getTitle() {
        return String.valueOf(this.mTitle);
    }

    public void setSubTitle(CharSequence SubTitle) {
        this.mSubTitle = SubTitle;
        if (this.mActionMode != null) {
            this.mActionMode.setSubtitle(SubTitle);
        }
    }

    public String getSubTitle() {
        return String.valueOf(this.mSubTitle);
    }

    public void Invalidate() {
        if (this.mActionMode != null) {
            this.mActionMode.invalidate();
        }
    }
}
