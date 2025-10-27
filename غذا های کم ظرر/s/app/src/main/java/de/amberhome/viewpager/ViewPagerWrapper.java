package de.amberhome.viewpager;

import android.support.v4.view.ViewPager;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.ViewWrapper;

@BA.ActivityObject
@BA.Version(1.03f)
@BA.Author("Markus Stipp")
@BA.ShortName("AHViewPager")
/* loaded from: classes.dex */
public class ViewPagerWrapper extends ViewWrapper<ViewPager> {
    protected String mEventName;

    public static void LIBRARY_DOC() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Initialize(BA ba, PageContainerAdapter Layout, String EventName) {
        super.Initialize(ba, EventName);
        Layout.mEventName = EventName.toLowerCase();
        ((ViewPager) getObject()).setAdapter(Layout);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // anywheresoftware.b4a.objects.ViewWrapper
    @BA.Hide
    public void innerInitialize(final BA ba, final String EventName, boolean keepOldObject) {
        if (!keepOldObject) {
            setObject(new ViewPager(ba.context));
        }
        super.innerInitialize(ba, EventName, true);
        this.mEventName = EventName;
        if (ba.subExists(String.valueOf(EventName) + "_pagechanged")) {
            ((ViewPager) getObject()).setOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: de.amberhome.viewpager.ViewPagerWrapper.1
                @Override // android.support.v4.view.ViewPager.OnPageChangeListener
                public void onPageScrollStateChanged(int arg0) {
                }

                @Override // android.support.v4.view.ViewPager.OnPageChangeListener
                public void onPageScrolled(int arg0, float arg1, int arg2) {
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.support.v4.view.ViewPager.OnPageChangeListener
                public void onPageSelected(int arg0) {
                    ba.raiseEvent(ViewPagerWrapper.this.getObject(), String.valueOf(EventName) + "_pagechanged", Integer.valueOf(((ViewPager) ViewPagerWrapper.this.getObject()).getCurrentItem()));
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void GotoPage(int Page, boolean Smooth) {
        ((ViewPager) getObject()).setCurrentItem(Page, Smooth);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCurrentPage(int Page) {
        ((ViewPager) getObject()).setCurrentItem(Page);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getCurrentPage() {
        return ((ViewPager) getObject()).getCurrentItem();
    }
}
