package de.amberhome.viewpager;

import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.ViewWrapper;

@BA.ActivityObject
@BA.ShortName("AHViewPagerTabs")
/* loaded from: classes.dex */
public class ViewPagerTabsWrapper extends ViewWrapper<ViewPagerTabs> {
    /* JADX WARN: Multi-variable type inference failed */
    public void Initialize(BA ba, ViewPagerWrapper Pager) {
        super.Initialize(ba, "");
        ((ViewPagerTabs) getObject()).setViewPager(Pager, Pager.mEventName);
    }

    @Override // anywheresoftware.b4a.objects.ViewWrapper
    @BA.Hide
    public void innerInitialize(BA ba, String EventName, boolean keepOldObject) {
        if (!keepOldObject) {
            setObject(new ViewPagerTabs(ba));
        }
        super.innerInitialize(ba, EventName, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getPosition() {
        return ((ViewPagerTabs) getObject()).getPosition();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTabPaddingLeft(int padding) {
        ((ViewPagerTabs) getObject()).setTabPaddingLeft(padding);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getTabPaddingLeft() {
        return ((ViewPagerTabs) getObject()).getTabPaddingLeft();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTabPaddingTop(int padding) {
        ((ViewPagerTabs) getObject()).setTabPaddingTop(padding);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getTabPaddingTop() {
        return ((ViewPagerTabs) getObject()).getTabPaddingTop();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTabPaddingRight(int padding) {
        ((ViewPagerTabs) getObject()).setTabPaddingRight(padding);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getTabPaddingRight() {
        return ((ViewPagerTabs) getObject()).getTabPaddingRight();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTabPaddingBottom(int padding) {
        ((ViewPagerTabs) getObject()).setTabPaddingBottom(padding);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getTabPaddingBottom() {
        return ((ViewPagerTabs) getObject()).getTabPaddingBottom();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void SetTabPadding(int Left, int Top, int Right, int Bottom) {
        ((ViewPagerTabs) getObject()).setTabPadding(Left, Top, Right, Bottom);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBackgroundColorPressed(int color) {
        ((ViewPagerTabs) getObject()).setBackgroundColorPressed(color);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getBackgroundColorPressed() {
        return ((ViewPagerTabs) getObject()).getBackgroundColorPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextSize(float size) {
        ((ViewPagerTabs) getObject()).setTextSize(size);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public float getTextSize() {
        return ((ViewPagerTabs) getObject()).getTextSize();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextColor(int color) {
        ((ViewPagerTabs) getObject()).setTextColor(color);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getTextColor() {
        return ((ViewPagerTabs) getObject()).getTextColor();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextColorCenter(int color) {
        ((ViewPagerTabs) getObject()).setTextColorCenter(color);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getTextColorCenter() {
        return ((ViewPagerTabs) getObject()).getTextColorCenter();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setLineColorCenter(int color) {
        ((ViewPagerTabs) getObject()).setLineColorCenter(color);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getLineColorCenter() {
        return ((ViewPagerTabs) getObject()).getLineColorCenter();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setLineHeight(int height) {
        ((ViewPagerTabs) getObject()).setLineHeight(height);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getLineHeight() {
        return ((ViewPagerTabs) getObject()).getLineHeight();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setOutsideOffset(int offset) {
        ((ViewPagerTabs) getObject()).setOutsideOffset(offset);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getOutsideOffset() {
        return ((ViewPagerTabs) getObject()).getOutsideOffset();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setUpperCaseTitle(boolean Flag) {
        ((ViewPagerTabs) getObject()).setUpperCaseTitle(Flag);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void NotifyDataChange() {
        ((ViewPagerTabs) getObject()).notifyDatasetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void RefreshTitles() {
        ((ViewPagerTabs) getObject()).refreshTitles();
    }
}
