package de.amberhome.viewpager;

import android.support.v4.view.ViewPager;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.ViewWrapper;

@BA.ActivityObject
@BA.ShortName("AHViewPagerFixedTabs")
/* loaded from: classes.dex */
public class FixedTabsWrapper extends ViewWrapper<FixedTabsView> {
    /* JADX WARN: Multi-variable type inference failed */
    public void Initialize(BA ba, ViewPagerWrapper Pager) {
        super.Initialize(ba, "");
        ((FixedTabsView) getObject()).setViewPager((ViewPager) Pager.getObject(), Pager.mEventName);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    @BA.Hide
    public void innerInitialize(BA ba, String EventName, boolean keepOldObject) {
        if (!keepOldObject) {
            setObject(new FixedTabsView(ba));
        }
        super.innerInitialize(ba, EventName, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextSize(float size) {
        ((FixedTabsView) getObject()).setTextSize(size);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public float getTextSize() {
        return ((FixedTabsView) getObject()).getTextSize();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextColor(int color) {
        ((FixedTabsView) getObject()).setTextColor(color);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getTextColor() {
        return ((FixedTabsView) getObject()).getTextColor();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setLineColor(int color) {
        ((FixedTabsView) getObject()).setLineColor(color);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getLineColor() {
        return ((FixedTabsView) getObject()).getLineColor();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setLineColorSelected(int color) {
        ((FixedTabsView) getObject()).setLineColorSelected(color);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getLineColorSelected() {
        return ((FixedTabsView) getObject()).getLineColorSelected();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setLineHeight(int height) {
        ((FixedTabsView) getObject()).setLineHeight(height);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getLineHeight() {
        return ((FixedTabsView) getObject()).getLineHeight();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setLineHeightSelected(int height) {
        ((FixedTabsView) getObject()).setLineHeightSelected(height);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getLineHeightSelected() {
        return ((FixedTabsView) getObject()).getLineHeightSelected();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setUpperCaseTitle(boolean Flag) {
        ((FixedTabsView) getObject()).setUpperCaseTitle(Flag);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void NotifyDataChange() {
        ((FixedTabsView) getObject()).notifyDatasetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void RefreshTitles() {
        ((FixedTabsView) getObject()).refreshTitles();
    }
}
