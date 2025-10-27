package anywheresoftware.b4a.objects;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TabHost;
import android.widget.TabWidget;
import android.widget.TextView;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.objects.drawable.BitmapDrawable;
import java.util.HashMap;

@BA.ActivityObject
@BA.ShortName("TabHost")
/* loaded from: classes.dex */
public class TabHostWrapper extends ViewWrapper<TabHost> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // anywheresoftware.b4a.objects.ViewWrapper
    @BA.Hide
    public void innerInitialize(final BA ba, final String eventName, boolean keepOldObject) {
        if (!keepOldObject) {
            setObject(new TabHost(ba.context, null));
        }
        super.innerInitialize(ba, eventName, true);
        initializeTabWidget(ba.context, (TabHost) getObject());
        if (ba.subExists(String.valueOf(eventName) + "_tabchanged")) {
            ((TabHost) getObject()).setOnTabChangedListener(new TabHost.OnTabChangeListener() { // from class: anywheresoftware.b4a.objects.TabHostWrapper.1
                @Override // android.widget.TabHost.OnTabChangeListener
                public void onTabChanged(String tabId) {
                    ba.raiseEvent2(TabHostWrapper.this.getObject(), false, String.valueOf(eventName) + "_tabchanged", false, new Object[0]);
                }
            });
        }
        MyContentFactory m = new MyContentFactory(new View(ba.context));
        TabHost.TabSpec ts = ((TabHost) getObject()).newTabSpec("~temp");
        ts.setContent(m);
        ts.setIndicator("");
        ((TabHost) getObject()).addTab(ts);
    }

    private static void initializeTabWidget(Context context, TabHost tabHost) {
        TabWidget tw = new TabWidget(context);
        LinearLayout ll = new LinearLayout(context);
        int pad = Common.DipToCurrent(5);
        ll.setPadding(pad, pad, pad, pad);
        ll.setOrientation(1);
        tw.setId(R.id.tabs);
        ll.addView(tw, new ViewGroup.LayoutParams(-1, -2));
        FrameLayout fl = new FrameLayout(context);
        fl.setId(R.id.tabcontent);
        fl.setPadding(pad, pad, pad, pad);
        ll.addView(fl, new ViewGroup.LayoutParams(-1, -1));
        tabHost.addView(ll, new ViewGroup.LayoutParams(-1, -1));
        tabHost.setup();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void AddTab2(String Title, View View) {
        if (((TabHost) getObject()).getCurrentTabTag().equals("~temp")) {
            ((TabHost) getObject()).clearAllTabs();
        }
        MyContentFactory m = new MyContentFactory(View);
        TabHost.TabSpec ts = ((TabHost) getObject()).newTabSpec("");
        ts.setContent(m);
        ts.setIndicator(Title);
        ((TabHost) getObject()).addTab(ts);
    }

    @BA.RaisesSynchronousEvents
    public void AddTab(BA ba, String Title, String LayoutFile) throws Exception {
        AddTab2(Title, createPanelForLayoutFile(ba, LayoutFile));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private View createPanelForLayoutFile(BA ba, String LayoutFile) throws Exception {
        PanelWrapper pw = new PanelWrapper();
        pw.Initialize(ba, "");
        int yfix = 84;
        if (BA.applicationContext.getApplicationInfo().targetSdkVersion >= 11 && Build.VERSION.SDK_INT >= 11 && Common.GetDeviceLayoutValues(ba).getApproximateScreenSize() < 5.0d) {
            yfix = 68;
        }
        ((ViewGroup) pw.getObject()).setLayoutParams(new ViewGroup.LayoutParams(getWidth() - Common.DipToCurrent(20), getHeight() - Common.DipToCurrent(yfix)));
        pw.LoadLayout(LayoutFile, ba);
        return (View) pw.getObject();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void AddTabWithIcon2(String Title, Bitmap DefaultBitmap, Bitmap SelectedBitmap, View View) {
        if (((TabHost) getObject()).getCurrentTabTag().equals("~temp")) {
            ((TabHost) getObject()).clearAllTabs();
        }
        MyContentFactory m = new MyContentFactory(View);
        TabHost.TabSpec ts = ((TabHost) getObject()).newTabSpec("");
        ts.setContent(m);
        BitmapDrawable bd1 = new BitmapDrawable();
        bd1.Initialize(DefaultBitmap);
        BitmapDrawable bd2 = new BitmapDrawable();
        bd2.Initialize(SelectedBitmap);
        StateListDrawable sd = new StateListDrawable();
        sd.addState(new int[]{16842913}, bd2.getObject());
        sd.addState(new int[0], bd1.getObject());
        ts.setIndicator(Title, sd);
        ((TabHost) getObject()).addTab(ts);
    }

    @BA.RaisesSynchronousEvents
    public void AddTabWithIcon(BA ba, String Title, Bitmap DefaultBitmap, Bitmap SelectedBitmap, String LayoutFile) throws Exception {
        AddTabWithIcon2(Title, DefaultBitmap, SelectedBitmap, createPanelForLayoutFile(ba, LayoutFile));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getCurrentTab() {
        return ((TabHost) getObject()).getCurrentTab();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @BA.RaisesSynchronousEvents
    public void setCurrentTab(int Index) {
        ((TabHost) getObject()).setCurrentTab(Index);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getTabCount() {
        return ((TabHost) getObject()).getTabWidget().getTabCount();
    }

    private static class MyContentFactory implements TabHost.TabContentFactory {
        private View view;

        public MyContentFactory(View view) {
            this.view = view;
        }

        @Override // android.widget.TabHost.TabContentFactory
        public View createTabContent(String tag) {
            return this.view;
        }
    }

    @BA.Hide
    public static class MyTabHost extends TabHost {
        public MyTabHost(Context context) {
            super(context, null);
        }
    }

    @BA.Hide
    public static View build(Object prev, HashMap<String, Object> props, boolean designer, Object tag) throws Exception {
        boolean firstTime = false;
        if (prev == null) {
            firstTime = true;
            prev = ViewWrapper.buildNativeView((Context) tag, MyTabHost.class, props, designer);
        }
        TabHost th = (TabHost) ViewWrapper.build(prev, props, designer);
        if (designer && firstTime) {
            initializeTabWidget((Context) tag, th);
            TextView v = new TextView((Context) tag);
            v.setText("This is an example page.\nTab pages should be added programmatically.");
            for (int i = 1; i <= 3; i++) {
                MyContentFactory m = new MyContentFactory(v);
                TabHost.TabSpec ts = th.newTabSpec("");
                ts.setContent(m);
                ts.setIndicator("Page " + i);
                th.addTab(ts);
            }
        }
        return th;
    }
}
