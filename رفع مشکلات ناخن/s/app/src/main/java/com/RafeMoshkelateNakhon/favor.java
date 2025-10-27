package com.RafeMoshkelateNakhon;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import anywheresoftware.b4a.B4AActivity;
import anywheresoftware.b4a.B4AMenuItem;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.Msgbox;
import anywheresoftware.b4a.agraham.reflection.Reflection;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.keywords.constants.Colors;
import anywheresoftware.b4a.keywords.constants.DialogResponse;
import anywheresoftware.b4a.keywords.constants.Gravity;
import anywheresoftware.b4a.keywords.constants.KeyCodes;
import anywheresoftware.b4a.objects.ActivityWrapper;
import anywheresoftware.b4a.objects.ButtonWrapper;
import anywheresoftware.b4a.objects.ImageViewWrapper;
import anywheresoftware.b4a.objects.IntentWrapper;
import anywheresoftware.b4a.objects.LabelWrapper;
import anywheresoftware.b4a.objects.ListViewWrapper;
import anywheresoftware.b4a.objects.ServiceHelper;
import anywheresoftware.b4a.objects.ViewWrapper;
import anywheresoftware.b4a.objects.drawable.CanvasWrapper;
import anywheresoftware.b4a.objects.streams.File;
import anywheresoftware.b4a.sql.SQL;
import b4a.example.dateutils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class favor extends Activity implements B4AActivity {
    static boolean afterFirstLayout;
    public static final boolean fullScreen = false;
    public static final boolean includeTitle = false;
    public static favor mostCurrent;
    public static WeakReference<Activity> previousOne;
    public static BA processBA;
    ActivityWrapper _activity;
    BA activityBA;
    BALayout layout;
    ArrayList<B4AMenuItem> menuItems;
    static boolean isFirst = true;
    private static boolean processGlobalsRun = false;
    private Boolean onKeySubExist = null;
    private Boolean onKeyUpSubExist = null;
    public Common __c = null;
    public ListViewWrapper _listview1 = null;
    public LabelWrapper _label1 = null;
    public ButtonWrapper _button1 = null;
    public LabelWrapper _vvvvvvvvv5 = null;
    public ImageViewWrapper _vvvvvvvvv6 = null;
    public dateutils _vvvvvvv2 = null;
    public main _vvvvvvv0 = null;
    public content _vvvvvvv3 = null;
    public info _vvvvvvv4 = null;
    public reference _vvvvvvv5 = null;
    public set_font _set_font = null;
    public splash _vvvv7 = null;
    public search _vvvvvvv6 = null;
    public notification _vvvv0 = null;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) throws SecurityException {
        Activity activity;
        super.onCreate(bundle);
        if (isFirst) {
            processBA = new BA(getApplicationContext(), null, null, "com.RafeMoshkelateNakhon", "com.RafeMoshkelateNakhon.favor");
            processBA.loadHtSubs(getClass());
            BALayout.setDeviceScale(getApplicationContext().getResources().getDisplayMetrics().density);
        } else if (previousOne != null && (activity = previousOne.get()) != null && activity != this) {
            BA.LogInfo("Killing previous instance (favor).");
            activity.finish();
        }
        processBA.runHook("oncreate", this, null);
        getWindow().requestFeature(1);
        mostCurrent = this;
        processBA.sharedProcessBA.activityBA = null;
        this.layout = new BALayout(this);
        setContentView(this.layout);
        afterFirstLayout = false;
        WaitForLayout waitForLayout = new WaitForLayout();
        if (ServiceHelper.StarterHelper.startFromActivity(processBA, waitForLayout, true)) {
            BA.handler.postDelayed(waitForLayout, 5L);
        }
    }

    static class WaitForLayout implements Runnable {
        WaitForLayout() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!favor.afterFirstLayout && favor.mostCurrent != null) {
                if (favor.mostCurrent.layout.getWidth() == 0) {
                    BA.handler.postDelayed(this, 5L);
                    return;
                }
                favor.mostCurrent.layout.getLayoutParams().height = favor.mostCurrent.layout.getHeight();
                favor.mostCurrent.layout.getLayoutParams().width = favor.mostCurrent.layout.getWidth();
                favor.afterFirstLayout = true;
                favor.mostCurrent.afterFirstLayout();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void afterFirstLayout() {
        if (this == mostCurrent) {
            this.activityBA = new BA(this, this.layout, processBA, "com.RafeMoshkelateNakhon", "com.RafeMoshkelateNakhon.favor");
            processBA.sharedProcessBA.activityBA = new WeakReference<>(this.activityBA);
            ViewWrapper.lastId = 0;
            this._activity = new ActivityWrapper(this.activityBA, "activity");
            Msgbox.isDismissing = false;
            if (BA.isShellModeRuntimeCheck(processBA)) {
                if (isFirst) {
                    processBA.raiseEvent2(null, true, "SHELL", false, new Object[0]);
                }
                processBA.raiseEvent2(null, true, "CREATE", true, "com.RafeMoshkelateNakhon.favor", processBA, this.activityBA, this._activity, Float.valueOf(Common.Density), mostCurrent);
                this._activity.reinitializeForShell(this.activityBA, "activity");
            }
            initializeProcessGlobals();
            initializeGlobals();
            BA.LogInfo("** Activity (favor) Create, isFirst = " + isFirst + " **");
            processBA.raiseEvent2(null, true, "activity_create", false, Boolean.valueOf(isFirst));
            isFirst = false;
            if (this == mostCurrent) {
                processBA.setActivityPaused(false);
                BA.LogInfo("** Activity (favor) Resume **");
                processBA.raiseEvent(null, "activity_resume", new Object[0]);
                if (Build.VERSION.SDK_INT >= 11) {
                    try {
                        Activity.class.getMethod("invalidateOptionsMenu", new Class[0]).invoke(this, (Object[]) null);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    @Override // anywheresoftware.b4a.B4AActivity
    public void addMenuItem(B4AMenuItem b4AMenuItem) {
        if (this.menuItems == null) {
            this.menuItems = new ArrayList<>();
        }
        this.menuItems.add(b4AMenuItem);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        try {
            if (processBA.subExists("activity_actionbarhomeclick")) {
                Class.forName("android.app.ActionBar").getMethod("setHomeButtonEnabled", Boolean.TYPE).invoke(getClass().getMethod("getActionBar", new Class[0]).invoke(this, new Object[0]), true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (processBA.runHook("oncreateoptionsmenu", this, new Object[]{menu})) {
            return true;
        }
        if (this.menuItems == null) {
            return false;
        }
        Iterator<B4AMenuItem> it = this.menuItems.iterator();
        while (it.hasNext()) {
            B4AMenuItem next = it.next();
            MenuItem menuItemAdd = menu.add(next.title);
            if (next.drawable != null) {
                menuItemAdd.setIcon(next.drawable);
            }
            if (Build.VERSION.SDK_INT >= 11) {
                try {
                    if (next.addToBar) {
                        MenuItem.class.getMethod("setShowAsAction", Integer.TYPE).invoke(menuItemAdd, 1);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            menuItemAdd.setOnMenuItemClickListener(new B4AMenuItemsClickListener(next.eventName.toLowerCase(BA.cul)));
        }
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        processBA.raiseEvent(null, "activity_actionbarhomeclick", new Object[0]);
        return true;
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        super.onPrepareOptionsMenu(menu);
        processBA.runHook("onprepareoptionsmenu", this, new Object[]{menu});
        return true;
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        processBA.runHook("onstart", this, null);
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        processBA.runHook("onstop", this, null);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (processBA.subExists("activity_windowfocuschanged")) {
            processBA.raiseEvent2(null, true, "activity_windowfocuschanged", false, Boolean.valueOf(z));
        }
    }

    private class B4AMenuItemsClickListener implements MenuItem.OnMenuItemClickListener {
        private final String eventName;

        public B4AMenuItemsClickListener(String str) {
            this.eventName = str;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            favor.processBA.raiseEvent(menuItem.getTitle(), this.eventName + "_click", new Object[0]);
            return true;
        }
    }

    public static Class<?> getObject() {
        return favor.class;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (this.onKeySubExist == null) {
            this.onKeySubExist = Boolean.valueOf(processBA.subExists("activity_keypress"));
        }
        if (this.onKeySubExist.booleanValue()) {
            if (i == 4 && Build.VERSION.SDK_INT >= 18) {
                HandleKeyDelayed handleKeyDelayed = new HandleKeyDelayed();
                handleKeyDelayed.kc = i;
                BA.handler.post(handleKeyDelayed);
                return true;
            }
            if (new HandleKeyDelayed().runDirectly(i)) {
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    private class HandleKeyDelayed implements Runnable {
        int kc;

        private HandleKeyDelayed() {
        }

        @Override // java.lang.Runnable
        public void run() {
            runDirectly(this.kc);
        }

        public boolean runDirectly(int i) {
            Boolean bool = (Boolean) favor.processBA.raiseEvent2(favor.this._activity, false, "activity_keypress", false, Integer.valueOf(i));
            if (bool == null || bool.booleanValue()) {
                return true;
            }
            if (i != 4) {
                return false;
            }
            favor.this.finish();
            return true;
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        Boolean bool;
        if (this.onKeyUpSubExist == null) {
            this.onKeyUpSubExist = Boolean.valueOf(processBA.subExists("activity_keyup"));
        }
        if (this.onKeyUpSubExist.booleanValue() && ((bool = (Boolean) processBA.raiseEvent2(this._activity, false, "activity_keyup", false, Integer.valueOf(i))) == null || bool.booleanValue())) {
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        processBA.runHook("onnewintent", this, new Object[]{intent});
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        if (this._activity != null) {
            Msgbox.dismiss(true);
            BA.LogInfo("** Activity (favor) Pause, UserClosed = " + this.activityBA.activity.isFinishing() + " **");
            processBA.raiseEvent2(this._activity, true, "activity_pause", false, Boolean.valueOf(this.activityBA.activity.isFinishing()));
            processBA.setActivityPaused(true);
            mostCurrent = null;
            if (!this.activityBA.activity.isFinishing()) {
                previousOne = new WeakReference<>(this);
            }
            Msgbox.isDismissing = false;
            processBA.runHook("onpause", this, null);
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        previousOne = null;
        processBA.runHook("ondestroy", this, null);
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        mostCurrent = this;
        Msgbox.isDismissing = false;
        if (this.activityBA != null) {
            BA.handler.post(new ResumeMessage(mostCurrent));
        }
        processBA.runHook("onresume", this, null);
    }

    private static class ResumeMessage implements Runnable {
        private final WeakReference<Activity> activity;

        public ResumeMessage(Activity activity) {
            this.activity = new WeakReference<>(activity);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (favor.mostCurrent != null && favor.mostCurrent == this.activity.get()) {
                favor.processBA.setActivityPaused(false);
                BA.LogInfo("** Activity (favor) Resume **");
                favor.processBA.raiseEvent(favor.mostCurrent._activity, "activity_resume", (Object[]) null);
            }
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        processBA.onActivityResult(i, i2, intent);
        processBA.runHook("onactivityresult", this, new Object[]{Integer.valueOf(i), Integer.valueOf(i2)});
    }

    private static void initializeGlobals() {
        processBA.raiseEvent2(null, true, "globals", false, (Object[]) null);
    }

    public static void initializeProcessGlobals() {
        try {
            Class.forName(BA.applicationContext.getPackageName() + ".main").getMethod("initializeProcessGlobals", new Class[0]).invoke(null, null);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static String _activity_create(boolean z) throws Exception {
        mostCurrent._activity.LoadLayout("l_Favor", mostCurrent.activityBA);
        mostCurrent._listview1.Clear();
        CanvasWrapper.BitmapWrapper bitmapWrapper = new CanvasWrapper.BitmapWrapper();
        File file = Common.File;
        bitmapWrapper.Initialize(File.getDirAssets(), "licon.png");
        SQL.CursorWrapper cursorWrapper = new SQL.CursorWrapper();
        main mainVar = mostCurrent._vvvvvvv0;
        cursorWrapper.setObject(main._vvv1.ExecQuery("SELECT * FROM content,Favor where content.srl_content=favor.srl_content"));
        int rowCount = cursorWrapper.getRowCount() - 1;
        for (int i = 0; i <= rowCount; i = i + 0 + 1) {
            cursorWrapper.setPosition(i);
            mostCurrent._listview1.AddTwoLinesAndBitmap2(cursorWrapper.GetString("title"), BA.NumberToString(cursorWrapper.GetInt("content.srl_content")), bitmapWrapper.getObject(), Integer.valueOf(cursorWrapper.GetInt("content.srl_content")));
        }
        cursorWrapper.Close();
        mostCurrent._listview1.getTwoLinesAndBitmap().setItemHeight(Common.PerYToCurrent(15.0f, mostCurrent.activityBA));
        mostCurrent._listview1.getTwoLinesAndBitmap().Label.setLeft(-7);
        mostCurrent._listview1.getTwoLinesAndBitmap().Label.setTop(0);
        mostCurrent._listview1.getTwoLinesAndBitmap().Label.setWidth(mostCurrent._listview1.getWidth() - Common.DipToCurrent(57));
        mostCurrent._listview1.getTwoLinesAndBitmap().Label.setHeight(Common.PerYToCurrent(15.0f, mostCurrent.activityBA));
        LabelWrapper labelWrapper = mostCurrent._listview1.getTwoLinesAndBitmap().Label;
        Gravity gravity = Common.Gravity;
        Gravity gravity2 = Common.Gravity;
        labelWrapper.setGravity(21);
        mostCurrent._listview1.getTwoLinesAndBitmap().SecondLabel.setLeft(5);
        mostCurrent._listview1.getTwoLinesAndBitmap().SecondLabel.setWidth(mostCurrent._listview1.getWidth() - Common.DipToCurrent(50));
        mostCurrent._listview1.getTwoLinesAndBitmap().SecondLabel.setHeight(Common.PerYToCurrent(15.0f, mostCurrent.activityBA));
        mostCurrent._listview1.getTwoLinesAndBitmap().SecondLabel.setTop(45);
        LabelWrapper labelWrapper2 = mostCurrent._listview1.getTwoLinesAndBitmap().SecondLabel;
        Gravity gravity3 = Common.Gravity;
        labelWrapper2.setGravity(3);
        LabelWrapper labelWrapper3 = mostCurrent._listview1.getTwoLinesAndBitmap().Label;
        main mainVar2 = mostCurrent._vvvvvvv0;
        labelWrapper3.setTextSize(main._vvv3);
        LabelWrapper labelWrapper4 = mostCurrent._listview1.getTwoLinesAndBitmap().Label;
        Colors colors = Common.Colors;
        main mainVar3 = mostCurrent._vvvvvvv0;
        int i2 = main._color_r;
        main mainVar4 = mostCurrent._vvvvvvv0;
        int i3 = main._color_g;
        main mainVar5 = mostCurrent._vvvvvvv0;
        labelWrapper4.setTextColor(Colors.RGB(i2, i3, main._color_b));
        LabelWrapper labelWrapper5 = mostCurrent._listview1.getTwoLinesAndBitmap().Label;
        main mainVar6 = mostCurrent._vvvvvvv0;
        labelWrapper5.setTypeface(main._select_f.getObject());
        ImageViewWrapper imageViewWrapper = mostCurrent._listview1.getTwoLinesAndBitmap().ImageView;
        Gravity gravity4 = Common.Gravity;
        imageViewWrapper.setGravity(16);
        mostCurrent._listview1.getTwoLinesAndBitmap().ImageView.setWidth(Common.DipToCurrent(57));
        mostCurrent._listview1.getTwoLinesAndBitmap().ImageView.setHeight(Common.DipToCurrent(30));
        mostCurrent._listview1.getTwoLinesAndBitmap().ImageView.SetLayout(0, (int) (mostCurrent._listview1.getTwoLinesAndBitmap().ImageView.getHeight() / 2.0d), Common.DipToCurrent(57), Common.DipToCurrent(30));
        mostCurrent._listview1.getTwoLinesAndBitmap().ImageView.setLeft(mostCurrent._listview1.getTwoLinesAndBitmap().Label.getWidth() - Common.DipToCurrent(7));
        Reflection reflection = new Reflection();
        reflection.RunStaticMethod("ir.adad.AdadB4APlugin", "createAdView", new Object[]{reflection.GetActivity(processBA), "bottom", "center"}, new String[]{"android.app.Activity", "java.lang.String", "java.lang.String"});
        return "";
    }

    public static boolean _activity_keypress(int i) throws Exception {
        KeyCodes keyCodes = Common.KeyCodes;
        if (i != 4) {
            return false;
        }
        mostCurrent._activity.Finish();
        return true;
    }

    public static String _activity_resume() throws Exception {
        return "";
    }

    public static String _button1_click() throws Exception {
        IntentWrapper intentWrapper = new IntentWrapper();
        StringBuilder sbAppend = new StringBuilder().append("bazaar://details?id=");
        main mainVar = mostCurrent._vvvvvvv0;
        intentWrapper.Initialize(IntentWrapper.ACTION_EDIT, sbAppend.append(main._vvvv3).toString());
        Common.StartActivity(mostCurrent.activityBA, intentWrapper.getObject());
        return "";
    }

    public static String _globals() throws Exception {
        mostCurrent._listview1 = new ListViewWrapper();
        mostCurrent._label1 = new LabelWrapper();
        mostCurrent._button1 = new ButtonWrapper();
        mostCurrent._vvvvvvvvv5 = new LabelWrapper();
        mostCurrent._vvvvvvvvv6 = new ImageViewWrapper();
        return "";
    }

    public static String _listview1_itemclick(int i, Object obj) throws Exception {
        content contentVar = mostCurrent._vvvvvvv3;
        content._v6 = (int) BA.ObjectToNumber(obj);
        BA ba = mostCurrent.activityBA;
        content contentVar2 = mostCurrent._vvvvvvv3;
        Common.StartActivity(ba, content.getObject());
        return "";
    }

    public static String _listview1_itemlongclick(int i, Object obj) throws Exception {
        int iMsgbox2 = Common.Msgbox2("حذف از لیست علاقه مندی ها", "", "حذف", "انصراف", "", (Bitmap) Common.Null, mostCurrent.activityBA);
        DialogResponse dialogResponse = Common.DialogResponse;
        if (iMsgbox2 == -1) {
            main mainVar = mostCurrent._vvvvvvv0;
            main._vvv1.ExecNonQuery2("delete from Favor where srl_content=? ", Common.ArrayToList(new int[]{(int) BA.ObjectToNumber(obj)}));
            mostCurrent._listview1.Clear();
            CanvasWrapper.BitmapWrapper bitmapWrapper = new CanvasWrapper.BitmapWrapper();
            File file = Common.File;
            bitmapWrapper.Initialize(File.getDirAssets(), "licon.png");
            SQL.CursorWrapper cursorWrapper = new SQL.CursorWrapper();
            main mainVar2 = mostCurrent._vvvvvvv0;
            cursorWrapper.setObject(main._vvv1.ExecQuery("SELECT * FROM content,Favor where content.srl_content=favor.srl_content"));
            int rowCount = cursorWrapper.getRowCount() - 1;
            for (int i2 = 0; i2 <= rowCount; i2 = i2 + 0 + 1) {
                cursorWrapper.setPosition(i2);
                mostCurrent._listview1.AddTwoLinesAndBitmap2(cursorWrapper.GetString("title"), BA.NumberToString(cursorWrapper.GetInt("content.srl_content")), bitmapWrapper.getObject(), Integer.valueOf(cursorWrapper.GetInt("content.srl_content")));
            }
            cursorWrapper.Close();
            mostCurrent._listview1.getTwoLinesAndBitmap().setItemHeight(Common.PerYToCurrent(15.0f, mostCurrent.activityBA));
            mostCurrent._listview1.getTwoLinesAndBitmap().Label.setLeft(-8);
            mostCurrent._listview1.getTwoLinesAndBitmap().Label.setTop(0);
            mostCurrent._listview1.getTwoLinesAndBitmap().Label.setWidth(mostCurrent._listview1.getWidth() - Common.DipToCurrent(50));
            mostCurrent._listview1.getTwoLinesAndBitmap().Label.setHeight(Common.PerYToCurrent(15.0f, mostCurrent.activityBA));
            LabelWrapper labelWrapper = mostCurrent._listview1.getTwoLinesAndBitmap().Label;
            Gravity gravity = Common.Gravity;
            Gravity gravity2 = Common.Gravity;
            labelWrapper.setGravity(21);
            mostCurrent._listview1.getTwoLinesAndBitmap().SecondLabel.setLeft(5);
            mostCurrent._listview1.getTwoLinesAndBitmap().SecondLabel.setWidth(mostCurrent._listview1.getWidth() - Common.DipToCurrent(50));
            mostCurrent._listview1.getTwoLinesAndBitmap().SecondLabel.setHeight(Common.PerYToCurrent(15.0f, mostCurrent.activityBA));
            mostCurrent._listview1.getTwoLinesAndBitmap().SecondLabel.setTop(45);
            LabelWrapper labelWrapper2 = mostCurrent._listview1.getTwoLinesAndBitmap().SecondLabel;
            Gravity gravity3 = Common.Gravity;
            labelWrapper2.setGravity(3);
            LabelWrapper labelWrapper3 = mostCurrent._listview1.getTwoLinesAndBitmap().Label;
            main mainVar3 = mostCurrent._vvvvvvv0;
            labelWrapper3.setTextSize(main._vvv3);
            LabelWrapper labelWrapper4 = mostCurrent._listview1.getTwoLinesAndBitmap().Label;
            Colors colors = Common.Colors;
            main mainVar4 = mostCurrent._vvvvvvv0;
            int i3 = main._color_r;
            main mainVar5 = mostCurrent._vvvvvvv0;
            int i4 = main._color_g;
            main mainVar6 = mostCurrent._vvvvvvv0;
            labelWrapper4.setTextColor(Colors.RGB(i3, i4, main._color_b));
            LabelWrapper labelWrapper5 = mostCurrent._listview1.getTwoLinesAndBitmap().Label;
            main mainVar7 = mostCurrent._vvvvvvv0;
            labelWrapper5.setTypeface(main._select_f.getObject());
            ImageViewWrapper imageViewWrapper = mostCurrent._listview1.getTwoLinesAndBitmap().ImageView;
            Gravity gravity4 = Common.Gravity;
            imageViewWrapper.setGravity(16);
            mostCurrent._listview1.getTwoLinesAndBitmap().ImageView.setWidth(Common.DipToCurrent(57));
            mostCurrent._listview1.getTwoLinesAndBitmap().ImageView.setHeight(Common.DipToCurrent(30));
            mostCurrent._listview1.getTwoLinesAndBitmap().ImageView.setLeft(mostCurrent._listview1.getTwoLinesAndBitmap().Label.getWidth() - Common.DipToCurrent(8));
            return "";
        }
        return "";
    }

    public static String _process_globals() throws Exception {
        return "";
    }
}
