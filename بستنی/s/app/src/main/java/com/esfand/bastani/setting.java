package com.esfand.bastani;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.view.MotionEventCompat;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CheckBox;
import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.B4AActivity;
import anywheresoftware.b4a.B4AMenuItem;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.Msgbox;
import anywheresoftware.b4a.agraham.dialogs.InputDialog;
import anywheresoftware.b4a.agraham.reflection.Reflection;
import anywheresoftware.b4a.keywords.Bit;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.keywords.constants.Colors;
import anywheresoftware.b4a.keywords.constants.DialogResponse;
import anywheresoftware.b4a.keywords.constants.Gravity;
import anywheresoftware.b4a.keywords.constants.KeyCodes;
import anywheresoftware.b4a.keywords.constants.TypefaceWrapper;
import anywheresoftware.b4a.objects.ActivityWrapper;
import anywheresoftware.b4a.objects.ButtonWrapper;
import anywheresoftware.b4a.objects.CompoundButtonWrapper;
import anywheresoftware.b4a.objects.ConcreteViewWrapper;
import anywheresoftware.b4a.objects.ImageViewWrapper;
import anywheresoftware.b4a.objects.LabelWrapper;
import anywheresoftware.b4a.objects.PanelWrapper;
import anywheresoftware.b4a.objects.ScrollViewWrapper;
import anywheresoftware.b4a.objects.ServiceHelper;
import anywheresoftware.b4a.objects.SpinnerWrapper;
import anywheresoftware.b4a.objects.ViewWrapper;
import anywheresoftware.b4a.objects.collections.List;
import anywheresoftware.b4a.objects.drawable.CanvasWrapper;
import anywheresoftware.b4a.objects.drawable.GradientDrawable;
import anywheresoftware.b4a.objects.streams.File;
import anywheresoftware.b4a.sql.SQL;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class setting extends Activity implements B4AActivity {
    static boolean afterFirstLayout;
    public static final boolean fullScreen = false;
    public static final boolean includeTitle = false;
    public static setting mostCurrent;
    public static WeakReference<Activity> previousOne;
    public static BA processBA;
    ActivityWrapper _activity;
    BA activityBA;
    BALayout layout;
    ArrayList<B4AMenuItem> menuItems;
    static boolean isFirst = true;
    private static boolean processGlobalsRun = false;
    public static byte[] _vvvvvv5 = null;
    private Boolean onKeySubExist = null;
    private Boolean onKeyUpSubExist = null;
    public Common __c = null;
    public List _vvvvvvvv3 = null;
    public ScrollViewWrapper _vvvvvvvv2 = null;
    public InputDialog.ColorDialog _vvvvvvvvv1 = null;
    public PanelWrapper _vvvvvvvv6 = null;
    public PanelWrapper _vvvvvvvv7 = null;
    public PanelWrapper _pnl_texture = null;
    public PanelWrapper _pnl_back = null;
    public ImageViewWrapper _img_p1 = null;
    public ImageViewWrapper _img_p2 = null;
    public ImageViewWrapper _img_p3 = null;
    public ImageViewWrapper _img_p4 = null;
    public File.InputStreamWrapper _vvvvvv6 = null;
    public CanvasWrapper.BitmapWrapper _vvvvvv7 = null;
    public PanelWrapper _pnl_save = null;
    public ButtonWrapper _btn_save = null;
    public ButtonWrapper _btn_cancel = null;
    public ButtonWrapper _btn_default = null;
    public TypefaceWrapper _vvvvvvvv1 = null;
    public main _vvv5 = null;
    public content _vvv6 = null;
    public favorite _vvv7 = null;
    public fehrest _vvv0 = null;
    public search _vvvv1 = null;
    public info _vvvv3 = null;
    public reference _vvvv4 = null;
    public splash _vvvv5 = null;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) throws SecurityException {
        Activity activity;
        super.onCreate(bundle);
        if (isFirst) {
            processBA = new BA(getApplicationContext(), null, null, "com.esfand.bastani", "com.esfand.bastani.setting");
            processBA.loadHtSubs(getClass());
            BALayout.setDeviceScale(getApplicationContext().getResources().getDisplayMetrics().density);
        } else if (previousOne != null && (activity = previousOne.get()) != null && activity != this) {
            BA.LogInfo("Killing previous instance (setting).");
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
            if (!setting.afterFirstLayout && setting.mostCurrent != null) {
                if (setting.mostCurrent.layout.getWidth() == 0) {
                    BA.handler.postDelayed(this, 5L);
                    return;
                }
                setting.mostCurrent.layout.getLayoutParams().height = setting.mostCurrent.layout.getHeight();
                setting.mostCurrent.layout.getLayoutParams().width = setting.mostCurrent.layout.getWidth();
                setting.afterFirstLayout = true;
                setting.mostCurrent.afterFirstLayout();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void afterFirstLayout() {
        if (this == mostCurrent) {
            this.activityBA = new BA(this, this.layout, processBA, "com.esfand.bastani", "com.esfand.bastani.setting");
            processBA.sharedProcessBA.activityBA = new WeakReference<>(this.activityBA);
            ViewWrapper.lastId = 0;
            this._activity = new ActivityWrapper(this.activityBA, "activity");
            Msgbox.isDismissing = false;
            if (BA.isShellModeRuntimeCheck(processBA)) {
                if (isFirst) {
                    processBA.raiseEvent2(null, true, "SHELL", false, new Object[0]);
                }
                processBA.raiseEvent2(null, true, "CREATE", true, "com.esfand.bastani.setting", processBA, this.activityBA, this._activity, Float.valueOf(Common.Density), mostCurrent);
                this._activity.reinitializeForShell(this.activityBA, "activity");
            }
            initializeProcessGlobals();
            initializeGlobals();
            BA.LogInfo("** Activity (setting) Create, isFirst = " + isFirst + " **");
            processBA.raiseEvent2(null, true, "activity_create", false, Boolean.valueOf(isFirst));
            isFirst = false;
            if (this == mostCurrent) {
                processBA.setActivityPaused(false);
                BA.LogInfo("** Activity (setting) Resume **");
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
            setting.processBA.raiseEvent(menuItem.getTitle(), this.eventName + "_click", new Object[0]);
            return true;
        }
    }

    public static Class<?> getObject() {
        return setting.class;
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
            Boolean bool = (Boolean) setting.processBA.raiseEvent2(setting.this._activity, false, "activity_keypress", false, Integer.valueOf(i));
            if (bool == null || bool.booleanValue()) {
                return true;
            }
            if (i != 4) {
                return false;
            }
            setting.this.finish();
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
            BA.LogInfo("** Activity (setting) Pause, UserClosed = " + this.activityBA.activity.isFinishing() + " **");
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
            if (setting.mostCurrent != null && setting.mostCurrent == this.activity.get()) {
                setting.processBA.setActivityPaused(false);
                BA.LogInfo("** Activity (setting) Resume **");
                setting.processBA.raiseEvent(setting.mostCurrent._activity, "activity_resume", (Object[]) null);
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

    public static class _explistviewitem {
        public boolean Expanded;
        public boolean IsInitialized;
        public boolean IsParent;
        public int childto;
        public boolean exp;
        public int id;
        public String txt1;
        public String txt2;

        public void Initialize() {
            this.IsInitialized = true;
            this.IsParent = false;
            this.Expanded = false;
            this.id = 0;
            this.childto = 0;
            this.txt1 = "";
            this.txt2 = "";
            this.exp = false;
        }

        public String toString() {
            return BA.TypeToString(this, false);
        }
    }

    public static void initializeProcessGlobals() {
        try {
            Class.forName(BA.applicationContext.getPackageName() + ".main").getMethod("initializeProcessGlobals", new Class[0]).invoke(null, null);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String _activity_create(boolean z) throws Exception {
        ActivityWrapper activityWrapper = mostCurrent._activity;
        Colors colors = Common.Colors;
        activityWrapper.setColor(-1);
        TypefaceWrapper typefaceWrapper = mostCurrent._vvvvvvvv1;
        TypefaceWrapper typefaceWrapper2 = Common.Typeface;
        typefaceWrapper.setObject(TypefaceWrapper.LoadFromAssets("zar.ttf"));
        main mainVar = mostCurrent._vvv5;
        main._txt_search = "";
        mostCurrent._vvvvvvvv2.Initialize(mostCurrent.activityBA, Common.DipToCurrent(1000));
        if (mostCurrent._activity.getHeight() >= mostCurrent._activity.getWidth()) {
            mostCurrent._activity.AddView((View) mostCurrent._vvvvvvvv2.getObject(), 0, 0, Common.PerXToCurrent(100.0f, mostCurrent.activityBA), (int) (mostCurrent._activity.getHeight() * 0.92d));
        } else {
            mostCurrent._activity.AddView((View) mostCurrent._vvvvvvvv2.getObject(), 0, 0, Common.PerXToCurrent(100.0f, mostCurrent.activityBA), (int) (mostCurrent._activity.getHeight() * 0.87d));
        }
        mostCurrent._vvvvvvvv3.Initialize();
        _explistviewitem _explistviewitemVar = new _explistviewitem();
        _explistviewitemVar.Initialize();
        _explistviewitemVar.Expanded = false;
        _explistviewitemVar.id = 0;
        _explistviewitemVar.childto = 0;
        _explistviewitemVar.IsParent = true;
        _explistviewitemVar.exp = true;
        _explistviewitemVar.txt1 = "تنظیم قلم متن";
        _explistviewitemVar.txt2 = "نوع، اندازه و رنگ قلم قابل تنظیم می باشد";
        mostCurrent._vvvvvvvv3.Add(_explistviewitemVar);
        _explistviewitem _explistviewitemVar2 = new _explistviewitem();
        _explistviewitemVar2.Initialize();
        _explistviewitemVar2.Expanded = false;
        _explistviewitemVar2.id = 1;
        _explistviewitemVar2.childto = 0;
        _explistviewitemVar2.IsParent = false;
        _explistviewitemVar2.exp = false;
        _explistviewitemVar2.txt1 = "نوع قلم";
        mostCurrent._vvvvvvvv3.Add(_explistviewitemVar2);
        _explistviewitem _explistviewitemVar3 = new _explistviewitem();
        _explistviewitemVar3.Initialize();
        _explistviewitemVar3.Expanded = false;
        _explistviewitemVar3.id = 2;
        _explistviewitemVar3.childto = 0;
        _explistviewitemVar3.IsParent = false;
        _explistviewitemVar3.exp = false;
        _explistviewitemVar3.txt1 = "اندازه قلم";
        mostCurrent._vvvvvvvv3.Add(_explistviewitemVar3);
        _explistviewitem _explistviewitemVar4 = new _explistviewitem();
        _explistviewitemVar4.Initialize();
        _explistviewitemVar4.Expanded = false;
        _explistviewitemVar4.id = 3;
        _explistviewitemVar4.childto = 0;
        _explistviewitemVar4.IsParent = false;
        _explistviewitemVar4.exp = false;
        _explistviewitemVar4.txt1 = "رنگ قلم";
        mostCurrent._vvvvvvvv3.Add(_explistviewitemVar4);
        _explistviewitem _explistviewitemVar5 = new _explistviewitem();
        _explistviewitemVar5.Initialize();
        _explistviewitemVar5.Expanded = false;
        _explistviewitemVar5.id = 8;
        _explistviewitemVar5.childto = 0;
        _explistviewitemVar5.IsParent = true;
        _explistviewitemVar5.exp = false;
        _explistviewitemVar5.txt1 = "حالت مطالعه در شب";
        mostCurrent._vvvvvvvv3.Add(_explistviewitemVar5);
        _explistviewitem _explistviewitemVar6 = new _explistviewitem();
        _explistviewitemVar6.Initialize();
        _explistviewitemVar6.Expanded = false;
        _explistviewitemVar6.id = 9;
        _explistviewitemVar6.childto = 0;
        _explistviewitemVar6.IsParent = true;
        _explistviewitemVar6.exp = false;
        _explistviewitemVar6.txt1 = "روشن ماندن صفحه";
        _explistviewitemVar6.txt2 = "تنظیم روشن ماندن صفحه هنگام مطالعه";
        mostCurrent._vvvvvvvv3.Add(_explistviewitemVar6);
        _explistviewitem _explistviewitemVar7 = new _explistviewitem();
        _explistviewitemVar7.Initialize();
        _explistviewitemVar7.Expanded = false;
        _explistviewitemVar7.id = 10;
        _explistviewitemVar7.childto = 0;
        _explistviewitemVar7.IsParent = true;
        _explistviewitemVar7.exp = false;
        _explistviewitemVar7.txt1 = "فاصله بین خطوط متن";
        mostCurrent._vvvvvvvv3.Add(_explistviewitemVar7);
        _explistviewitem _explistviewitemVar8 = new _explistviewitem();
        _explistviewitemVar8.Initialize();
        _explistviewitemVar8.Expanded = false;
        _explistviewitemVar8.id = 11;
        _explistviewitemVar8.childto = 0;
        _explistviewitemVar8.IsParent = true;
        _explistviewitemVar8.exp = false;
        _explistviewitemVar8.txt1 = "تصویر پس زمینه";
        _explistviewitemVar8.txt2 = "تنظیم به عنوان تصویر پس زمینه متن";
        mostCurrent._vvvvvvvv3.Add(_explistviewitemVar8);
        _vvvvvvvv4();
        mostCurrent._pnl_save.Initialize(mostCurrent.activityBA, "pnl_save");
        if (mostCurrent._activity.getHeight() >= mostCurrent._activity.getWidth()) {
            mostCurrent._activity.AddView((View) mostCurrent._pnl_save.getObject(), (int) (mostCurrent._activity.getWidth() * 0.01d), (int) (mostCurrent._activity.getHeight() * 0.92d), (int) (mostCurrent._activity.getWidth() * 0.98d), (int) (mostCurrent._activity.getHeight() * 0.08d));
        } else {
            mostCurrent._activity.AddView((View) mostCurrent._pnl_save.getObject(), 0, (int) (mostCurrent._activity.getHeight() * 0.87d), mostCurrent._activity.getWidth(), (int) (mostCurrent._activity.getHeight() * 0.13d));
        }
        _vvvvv7((ConcreteViewWrapper) AbsObjectWrapper.ConvertToWrapper(new ConcreteViewWrapper(), (View) mostCurrent._pnl_save.getObject()), "label_bg");
        mostCurrent._pnl_save.BringToFront();
        mostCurrent._btn_cancel.Initialize(mostCurrent.activityBA, "btn_cancel");
        ButtonWrapper buttonWrapper = mostCurrent._btn_cancel;
        Colors colors2 = Common.Colors;
        buttonWrapper.setColor(Colors.Gray);
        mostCurrent._btn_cancel.setTextSize(14.0f);
        mostCurrent._btn_default.Initialize(mostCurrent.activityBA, "btn_default");
        ButtonWrapper buttonWrapper2 = mostCurrent._btn_default;
        Colors colors3 = Common.Colors;
        buttonWrapper2.setColor(Colors.Gray);
        mostCurrent._btn_default.setTextSize(14.0f);
        mostCurrent._btn_save.Initialize(mostCurrent.activityBA, "btn_save");
        ButtonWrapper buttonWrapper3 = mostCurrent._btn_save;
        Colors colors4 = Common.Colors;
        buttonWrapper3.setColor(Colors.Gray);
        mostCurrent._btn_save.setTextSize(14.0f);
        float width = (float) (mostCurrent._pnl_save.getWidth() / 3.0d);
        float height = (float) (mostCurrent._pnl_save.getHeight() * 0.8d);
        float f = (float) ((width - (height * 2.0f)) / 2.0d);
        mostCurrent._pnl_save.AddView((View) mostCurrent._btn_cancel.getObject(), (int) f, (int) (mostCurrent._pnl_save.getHeight() * 0.1d), (int) (height * 2.0f), (int) height);
        mostCurrent._pnl_save.AddView((View) mostCurrent._btn_default.getObject(), (int) ((3.0f * f) + (height * 2.0f)), (int) (mostCurrent._pnl_save.getHeight() * 0.1d), (int) (height * 2.0f), (int) height);
        mostCurrent._pnl_save.AddView((View) mostCurrent._btn_save.getObject(), (int) ((5.0f * f) + (4.0f * height)), (int) (mostCurrent._pnl_save.getHeight() * 0.1d), (int) (height * 2.0f), (int) height);
        CanvasWrapper.BitmapWrapper bitmapWrapper = new CanvasWrapper.BitmapWrapper();
        File file = Common.File;
        bitmapWrapper.Initialize(File.getDirAssets(), "cancel.png");
        mostCurrent._btn_cancel.SetBackgroundImage(bitmapWrapper.getObject());
        ButtonWrapper buttonWrapper4 = mostCurrent._btn_cancel;
        Gravity gravity = Common.Gravity;
        buttonWrapper4.setGravity(Gravity.FILL);
        File file2 = Common.File;
        bitmapWrapper.Initialize(File.getDirAssets(), "default.png");
        mostCurrent._btn_default.SetBackgroundImage(bitmapWrapper.getObject());
        ButtonWrapper buttonWrapper5 = mostCurrent._btn_default;
        Gravity gravity2 = Common.Gravity;
        buttonWrapper5.setGravity(Gravity.FILL);
        File file3 = Common.File;
        bitmapWrapper.Initialize(File.getDirAssets(), "save.png");
        mostCurrent._btn_save.SetBackgroundImage(bitmapWrapper.getObject());
        ButtonWrapper buttonWrapper6 = mostCurrent._btn_save;
        Gravity gravity3 = Common.Gravity;
        buttonWrapper6.setGravity(Gravity.FILL);
        return "";
    }

    public static boolean _activity_keypress(int i) throws Exception {
        KeyCodes keyCodes = Common.KeyCodes;
        if (i == 4 && _vv3()) {
            new ConcreteViewWrapper();
            int numberOfViews = mostCurrent._vvvvvvvv2.getPanel().getNumberOfViews() - 1;
            for (int i2 = 0; i2 <= numberOfViews; i2 = i2 + 0 + 1) {
                mostCurrent._vvvvvvvv2.getPanel().GetView(i2).setEnabled(true);
            }
            _vv2();
            return true;
        }
        KeyCodes keyCodes2 = Common.KeyCodes;
        if (i != 4) {
            return false;
        }
        _btn_cancel_click();
        return true;
    }

    public static String _activity_pause(boolean z) throws Exception {
        return "";
    }

    public static String _activity_resume() throws Exception {
        return "";
    }

    public static String _btn_cancel_click() throws Exception {
        boolean z = false;
        SQL.CursorWrapper cursorWrapper = new SQL.CursorWrapper();
        main mainVar = mostCurrent._vvv5;
        cursorWrapper.setObject(main._v5.ExecQuery("SELECT * FROM setting where srl_setting=2 "));
        cursorWrapper.setPosition(0);
        main mainVar2 = mostCurrent._vvv5;
        if (main._select_font1.equals(cursorWrapper.GetString("n_font1"))) {
            main mainVar3 = mostCurrent._vvv5;
            if (main._select_size1 == cursorWrapper.GetInt("size_font1")) {
                main mainVar4 = mostCurrent._vvv5;
                if (main._color_r1 == cursorWrapper.GetInt("color_r1")) {
                    main mainVar5 = mostCurrent._vvv5;
                    if (main._color_g1 == cursorWrapper.GetInt("color_g1")) {
                        main mainVar6 = mostCurrent._vvv5;
                        if (main._color_b1 == cursorWrapper.GetInt("color_b1")) {
                            main mainVar7 = mostCurrent._vvv5;
                            if (main._select_font2.equals(cursorWrapper.GetString("n_font2"))) {
                                main mainVar8 = mostCurrent._vvv5;
                                if (main._select_size2 == cursorWrapper.GetInt("size_font2")) {
                                    main mainVar9 = mostCurrent._vvv5;
                                    if (main._color_r2 == cursorWrapper.GetInt("color_r2")) {
                                        main mainVar10 = mostCurrent._vvv5;
                                        if (main._color_g2 == cursorWrapper.GetInt("color_g2")) {
                                            main mainVar11 = mostCurrent._vvv5;
                                            if (main._color_b2 == cursorWrapper.GetInt("color_b2")) {
                                                main mainVar12 = mostCurrent._vvv5;
                                                if (main._srl_texture == cursorWrapper.GetInt("srl_texture")) {
                                                    main mainVar13 = mostCurrent._vvv5;
                                                    if (main._space_line == cursorWrapper.GetDouble("space_line").doubleValue()) {
                                                        main mainVar14 = mostCurrent._vvv5;
                                                        if (!main._chb_light || cursorWrapper.GetInt("is_light") != 0) {
                                                            main mainVar15 = mostCurrent._vvv5;
                                                            if (main._chb_light || cursorWrapper.GetInt("is_light") != 1) {
                                                                main mainVar16 = mostCurrent._vvv5;
                                                                if (!main._chb_rotate || cursorWrapper.GetInt("is_rotate") != 0) {
                                                                    main mainVar17 = mostCurrent._vvv5;
                                                                    if (main._chb_rotate || cursorWrapper.GetInt("is_rotate") != 1) {
                                                                        z = true;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        cursorWrapper.Close();
        if (!z) {
            int iMsgbox2 = Common.Msgbox2("آیا تغییرات ذخیره گردد", "", "بله", "", "خیر", (Bitmap) Common.Null, mostCurrent.activityBA);
            DialogResponse dialogResponse = Common.DialogResponse;
            if (iMsgbox2 == -1) {
                _btn_save_click();
            }
        }
        main mainVar18 = mostCurrent._vvv5;
        if (main._page_num != 0) {
            content contentVar = mostCurrent._vvv6;
            main mainVar19 = mostCurrent._vvv5;
            content._p_no = main._page_num;
        }
        BA ba = mostCurrent.activityBA;
        main mainVar20 = mostCurrent._vvv5;
        Common.StartActivity(ba, main._page_target);
        mostCurrent._activity.Finish();
        return "";
    }

    public static String _btn_default_click() throws Exception {
        SQL.CursorWrapper cursorWrapper = new SQL.CursorWrapper();
        main mainVar = mostCurrent._vvv5;
        cursorWrapper.setObject(main._v5.ExecQuery("SELECT * FROM setting where srl_setting=1 "));
        int rowCount = cursorWrapper.getRowCount() - 1;
        for (int i = 0; i <= rowCount; i = i + 0 + 1) {
            cursorWrapper.setPosition(i);
            main mainVar2 = mostCurrent._vvv5;
            main._select_font1 = cursorWrapper.GetString("n_font1");
            main mainVar3 = mostCurrent._vvv5;
            main mainVar4 = mostCurrent._vvv5;
            SQL sql = main._v5;
            main mainVar5 = mostCurrent._vvv5;
            main._s_f1 = sql.ExecQuerySingleResult2("select Font_En from Fonts where Font_Show=?", new String[]{main._select_font1});
            main mainVar6 = mostCurrent._vvv5;
            main._select_size1 = cursorWrapper.GetInt("size_font1");
            main mainVar7 = mostCurrent._vvv5;
            main._color_r1 = cursorWrapper.GetInt("color_r1");
            main mainVar8 = mostCurrent._vvv5;
            main._color_g1 = cursorWrapper.GetInt("color_g1");
            main mainVar9 = mostCurrent._vvv5;
            main._color_b1 = cursorWrapper.GetInt("color_b1");
            main mainVar10 = mostCurrent._vvv5;
            main._select_font2 = cursorWrapper.GetString("n_font2");
            main mainVar11 = mostCurrent._vvv5;
            main mainVar12 = mostCurrent._vvv5;
            SQL sql2 = main._v5;
            main mainVar13 = mostCurrent._vvv5;
            main._s_f2 = sql2.ExecQuerySingleResult2("select Font_En from Fonts where Font_Show=?", new String[]{main._select_font2});
            main mainVar14 = mostCurrent._vvv5;
            main._select_size2 = cursorWrapper.GetInt("size_font2");
            main mainVar15 = mostCurrent._vvv5;
            main._color_r2 = cursorWrapper.GetInt("color_r2");
            main mainVar16 = mostCurrent._vvv5;
            main._color_g2 = cursorWrapper.GetInt("color_g2");
            main mainVar17 = mostCurrent._vvv5;
            main._color_b2 = cursorWrapper.GetInt("color_b2");
            main mainVar18 = mostCurrent._vvv5;
            main._srl_texture = cursorWrapper.GetInt("srl_texture");
            main mainVar19 = mostCurrent._vvv5;
            main._space_line = cursorWrapper.GetDouble("space_line").doubleValue();
            if (cursorWrapper.GetDouble("is_light").doubleValue() == 1.0d) {
                main mainVar20 = mostCurrent._vvv5;
                main._chb_light = true;
            } else {
                main mainVar21 = mostCurrent._vvv5;
                main._chb_light = false;
            }
            if (cursorWrapper.GetDouble("is_rotate").doubleValue() == 1.0d) {
                main mainVar22 = mostCurrent._vvv5;
                main._chb_rotate = true;
            } else {
                main mainVar23 = mostCurrent._vvv5;
                main._chb_rotate = false;
            }
        }
        cursorWrapper.Close();
        _vvvvvvvv4();
        return "";
    }

    public static String _btn_save_click() throws Exception {
        main mainVar = mostCurrent._vvv5;
        SQL sql = main._v5;
        main mainVar2 = mostCurrent._vvv5;
        main mainVar3 = mostCurrent._vvv5;
        main mainVar4 = mostCurrent._vvv5;
        main mainVar5 = mostCurrent._vvv5;
        main mainVar6 = mostCurrent._vvv5;
        main mainVar7 = mostCurrent._vvv5;
        main mainVar8 = mostCurrent._vvv5;
        main mainVar9 = mostCurrent._vvv5;
        main mainVar10 = mostCurrent._vvv5;
        main mainVar11 = mostCurrent._vvv5;
        main mainVar12 = mostCurrent._vvv5;
        main mainVar13 = mostCurrent._vvv5;
        main mainVar14 = mostCurrent._vvv5;
        main mainVar15 = mostCurrent._vvv5;
        sql.ExecNonQuery2("update setting set n_font1=? ,size_font1=? ,color_r1=?,color_g1=?,color_b1=?,n_font2=? ,size_font2=? ,color_r2=?,color_g2=?,color_b2=?,srl_texture=?,space_line=?,is_light=?,is_rotate=? where srl_setting=2", Common.ArrayToList(new Object[]{main._select_font1, Integer.valueOf(main._select_size1), Integer.valueOf(main._color_r1), Integer.valueOf(main._color_g1), Integer.valueOf(main._color_b1), main._select_font2, Integer.valueOf(main._select_size2), Integer.valueOf(main._color_r2), Integer.valueOf(main._color_g2), Integer.valueOf(main._color_b2), Integer.valueOf(main._srl_texture), Double.valueOf(main._space_line), Boolean.valueOf(main._chb_light), Boolean.valueOf(main._chb_rotate)}));
        main mainVar16 = mostCurrent._vvv5;
        if (main._page_num != 0) {
            content contentVar = mostCurrent._vvv6;
            main mainVar17 = mostCurrent._vvv5;
            content._p_no = main._page_num;
        }
        BA ba = mostCurrent.activityBA;
        main mainVar18 = mostCurrent._vvv5;
        Common.StartActivity(ba, main._page_target);
        mostCurrent._activity.Finish();
        return "";
    }

    public static String _chbox1_click() throws Exception {
        CompoundButtonWrapper.CheckBoxWrapper checkBoxWrapper = new CompoundButtonWrapper.CheckBoxWrapper();
        checkBoxWrapper.setObject((CheckBox) Common.Sender(mostCurrent.activityBA));
        main mainVar = mostCurrent._vvv5;
        main._chb_rotate = checkBoxWrapper.getChecked();
        return "";
    }

    public static String _chbox2_click() throws Exception {
        CompoundButtonWrapper.CheckBoxWrapper checkBoxWrapper = new CompoundButtonWrapper.CheckBoxWrapper();
        checkBoxWrapper.setObject((CheckBox) Common.Sender(mostCurrent.activityBA));
        main mainVar = mostCurrent._vvv5;
        main._chb_light = checkBoxWrapper.getChecked();
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String _vvvvvvvv5(_explistviewitem _explistviewitemVar, PanelWrapper panelWrapper) throws Exception {
        LabelWrapper labelWrapper = new LabelWrapper();
        LabelWrapper labelWrapper2 = new LabelWrapper();
        ImageViewWrapper imageViewWrapper = new ImageViewWrapper();
        ImageViewWrapper imageViewWrapper2 = new ImageViewWrapper();
        SQL.CursorWrapper cursorWrapper = new SQL.CursorWrapper();
        labelWrapper.Initialize(mostCurrent.activityBA, "");
        labelWrapper2.Initialize(mostCurrent.activityBA, "");
        imageViewWrapper.Initialize(mostCurrent.activityBA, "");
        imageViewWrapper2.Initialize(mostCurrent.activityBA, "");
        if (_explistviewitemVar.IsParent) {
            if (_explistviewitemVar.txt2.equals("")) {
                panelWrapper.AddView((View) labelWrapper.getObject(), (int) (panelWrapper.getWidth() * 0.3d), 0, (int) (panelWrapper.getWidth() * 0.68d), (int) (panelWrapper.getHeight() * 0.9d));
            } else {
                panelWrapper.AddView((View) labelWrapper.getObject(), (int) (panelWrapper.getWidth() * 0.3d), (int) (panelWrapper.getHeight() * 0.08d), (int) (panelWrapper.getWidth() * 0.68d), (int) (panelWrapper.getHeight() * 0.5d));
            }
        } else if (_explistviewitemVar.txt2.equals("")) {
            panelWrapper.AddView((View) labelWrapper.getObject(), (int) (panelWrapper.getWidth() * 0.4d), 0, (int) (panelWrapper.getWidth() * 0.58d), (int) (panelWrapper.getHeight() * 0.9d));
        } else {
            panelWrapper.AddView((View) labelWrapper.getObject(), (int) (panelWrapper.getWidth() * 0.4d), (int) (panelWrapper.getHeight() * 0.08d), (int) (panelWrapper.getWidth() * 0.58d), (int) (panelWrapper.getHeight() * 0.75d));
        }
        Gravity gravity = Common.Gravity;
        labelWrapper.setGravity(5);
        Gravity gravity2 = Common.Gravity;
        labelWrapper.setGravity(16);
        if (_explistviewitemVar.IsParent) {
            labelWrapper.setTextSize(20.0f);
        } else {
            labelWrapper.setTextSize(18.0f);
        }
        Colors colors = Common.Colors;
        labelWrapper.setTextColor(-16777216);
        labelWrapper.setText(_explistviewitemVar.txt1);
        labelWrapper.setTypeface(mostCurrent._vvvvvvvv1.getObject());
        if (_explistviewitemVar.IsParent) {
            panelWrapper.AddView((View) labelWrapper2.getObject(), (int) (panelWrapper.getWidth() * 0.3d), (int) (panelWrapper.getHeight() * 0.5d), (int) (panelWrapper.getWidth() * 0.68d), (int) (panelWrapper.getHeight() * 0.5d));
            Gravity gravity3 = Common.Gravity;
            labelWrapper2.setGravity(16);
            labelWrapper2.setTextSize(16.0f);
            Colors colors2 = Common.Colors;
            labelWrapper2.setTextColor(Colors.DarkGray);
            labelWrapper2.setText(_explistviewitemVar.txt2);
            labelWrapper2.setTypeface(mostCurrent._vvvvvvvv1.getObject());
        }
        Gravity gravity4 = Common.Gravity;
        labelWrapper2.setGravity(5);
        Gravity gravity5 = Common.Gravity;
        labelWrapper2.setGravity(16);
        if (_explistviewitemVar.id == 0) {
            panelWrapper.AddView((View) imageViewWrapper.getObject(), (int) (panelWrapper.getWidth() * 0.05d), (int) (panelWrapper.getHeight() * 0.2d), (int) (panelWrapper.getWidth() * 0.08d), (int) (panelWrapper.getWidth() * 0.08d));
            Gravity gravity6 = Common.Gravity;
            imageViewWrapper.setGravity(Gravity.FILL);
            File file = Common.File;
            imageViewWrapper.setBitmap(Common.LoadBitmap(File.getDirAssets(), "setting.png").getObject());
        }
        if (_explistviewitemVar.id == 1) {
            SpinnerWrapper spinnerWrapper = new SpinnerWrapper();
            spinnerWrapper.Initialize(mostCurrent.activityBA, "setfont1");
            main mainVar = mostCurrent._vvv5;
            cursorWrapper.setObject(main._v5.ExecQuery("SELECT Font_Show FROM Fonts "));
            int rowCount = cursorWrapper.getRowCount() - 1;
            for (int i = 0; i <= rowCount; i = i + 0 + 1) {
                cursorWrapper.setPosition(i);
                spinnerWrapper.Add(cursorWrapper.GetString("Font_Show"));
            }
            cursorWrapper.Close();
            panelWrapper.AddView((View) spinnerWrapper.getObject(), (int) (panelWrapper.getWidth() * 0.05d), (int) (panelWrapper.getHeight() * 0.06d), (int) (panelWrapper.getWidth() * 0.3d), (int) (panelWrapper.getHeight() * 0.95d));
            Colors colors3 = Common.Colors;
            spinnerWrapper.setTextColor(-16777216);
            Colors colors4 = Common.Colors;
            spinnerWrapper.setDropdownTextColor(-1);
            main mainVar2 = mostCurrent._vvv5;
            spinnerWrapper.setSelectedIndex(spinnerWrapper.IndexOf(main._select_font1));
        }
        if (_explistviewitemVar.id == 2) {
            SpinnerWrapper spinnerWrapper2 = new SpinnerWrapper();
            spinnerWrapper2.Initialize(mostCurrent.activityBA, "Setsize1");
            for (int i2 = 12; i2 <= 28; i2 = i2 + 0 + 1) {
                spinnerWrapper2.Add(BA.NumberToString(i2));
            }
            panelWrapper.AddView((View) spinnerWrapper2.getObject(), (int) (panelWrapper.getWidth() * 0.05d), (int) (panelWrapper.getHeight() * 0.06d), (int) (panelWrapper.getWidth() * 0.3d), (int) (panelWrapper.getHeight() * 0.95d));
            Colors colors5 = Common.Colors;
            spinnerWrapper2.setTextColor(-16777216);
            Colors colors6 = Common.Colors;
            spinnerWrapper2.setDropdownTextColor(-1);
            main mainVar3 = mostCurrent._vvv5;
            spinnerWrapper2.setSelectedIndex(spinnerWrapper2.IndexOf(BA.NumberToString(main._select_size1)));
        }
        if (_explistviewitemVar.id == 3) {
            mostCurrent._vvvvvvvv6.Initialize(mostCurrent.activityBA, "Setcolor1");
            panelWrapper.AddView((View) mostCurrent._vvvvvvvv6.getObject(), (int) (panelWrapper.getWidth() * 0.05d), (int) (panelWrapper.getHeight() * 0.06d), (int) (panelWrapper.getWidth() * 0.3d), (int) (panelWrapper.getHeight() * 0.8d));
            GradientDrawable gradientDrawable = new GradientDrawable();
            Colors colors7 = Common.Colors;
            main mainVar4 = mostCurrent._vvv5;
            int i3 = main._color_r1;
            main mainVar5 = mostCurrent._vvv5;
            int i4 = main._color_g1;
            main mainVar6 = mostCurrent._vvv5;
            Colors colors8 = Common.Colors;
            main mainVar7 = mostCurrent._vvv5;
            int i5 = main._color_r1;
            main mainVar8 = mostCurrent._vvv5;
            int i6 = main._color_g1;
            main mainVar9 = mostCurrent._vvv5;
            gradientDrawable.Initialize((GradientDrawable.Orientation) BA.getEnumFromString(GradientDrawable.Orientation.class, "TOP_BOTTOM"), new int[]{Colors.RGB(i3, i4, main._color_b1), Colors.RGB(i5, i6, main._color_b1)});
            gradientDrawable.setCornerRadius(Common.DipToCurrent(5));
            mostCurrent._vvvvvvvv6.setBackground(gradientDrawable.getObject());
        }
        if (_explistviewitemVar.id == 4) {
            panelWrapper.AddView((View) imageViewWrapper.getObject(), (int) (panelWrapper.getWidth() * 0.05d), (int) (panelWrapper.getHeight() * 0.2d), (int) (panelWrapper.getWidth() * 0.08d), (int) (panelWrapper.getWidth() * 0.08d));
            Gravity gravity7 = Common.Gravity;
            imageViewWrapper.setGravity(Gravity.FILL);
            File file2 = Common.File;
            imageViewWrapper.setBitmap(Common.LoadBitmap(File.getDirAssets(), "setting.png").getObject());
        }
        if (_explistviewitemVar.id == 5) {
            SpinnerWrapper spinnerWrapper3 = new SpinnerWrapper();
            spinnerWrapper3.Initialize(mostCurrent.activityBA, "setfont2");
            main mainVar10 = mostCurrent._vvv5;
            cursorWrapper.setObject(main._v5.ExecQuery("SELECT Font_Show FROM Fonts "));
            int rowCount2 = cursorWrapper.getRowCount() - 1;
            for (int i7 = 0; i7 <= rowCount2; i7 = i7 + 0 + 1) {
                cursorWrapper.setPosition(i7);
                spinnerWrapper3.Add(cursorWrapper.GetString("Font_Show"));
            }
            cursorWrapper.Close();
            panelWrapper.AddView((View) spinnerWrapper3.getObject(), (int) (panelWrapper.getWidth() * 0.05d), (int) (panelWrapper.getHeight() * 0.06d), (int) (panelWrapper.getWidth() * 0.3d), (int) (panelWrapper.getHeight() * 0.95d));
            Colors colors9 = Common.Colors;
            spinnerWrapper3.setTextColor(-16777216);
            Colors colors10 = Common.Colors;
            spinnerWrapper3.setDropdownTextColor(-1);
            main mainVar11 = mostCurrent._vvv5;
            spinnerWrapper3.setSelectedIndex(spinnerWrapper3.IndexOf(main._select_font2));
        }
        if (_explistviewitemVar.id == 6) {
            SpinnerWrapper spinnerWrapper4 = new SpinnerWrapper();
            spinnerWrapper4.Initialize(mostCurrent.activityBA, "Setsize2");
            for (int i8 = 12; i8 <= 28; i8 = i8 + 0 + 1) {
                spinnerWrapper4.Add(BA.NumberToString(i8));
            }
            panelWrapper.AddView((View) spinnerWrapper4.getObject(), (int) (panelWrapper.getWidth() * 0.05d), (int) (panelWrapper.getHeight() * 0.06d), (int) (panelWrapper.getWidth() * 0.3d), (int) (panelWrapper.getHeight() * 0.95d));
            Colors colors11 = Common.Colors;
            spinnerWrapper4.setTextColor(-16777216);
            Colors colors12 = Common.Colors;
            spinnerWrapper4.setDropdownTextColor(-1);
            main mainVar12 = mostCurrent._vvv5;
            spinnerWrapper4.setSelectedIndex(spinnerWrapper4.IndexOf(BA.NumberToString(main._select_size2)));
        }
        if (_explistviewitemVar.id == 7) {
            mostCurrent._vvvvvvvv7.Initialize(mostCurrent.activityBA, "Setcolor2");
            panelWrapper.AddView((View) mostCurrent._vvvvvvvv7.getObject(), (int) (panelWrapper.getWidth() * 0.05d), (int) (panelWrapper.getHeight() * 0.06d), (int) (panelWrapper.getWidth() * 0.3d), (int) (panelWrapper.getHeight() * 0.8d));
            anywheresoftware.b4a.objects.drawable.GradientDrawable gradientDrawable2 = new anywheresoftware.b4a.objects.drawable.GradientDrawable();
            Colors colors13 = Common.Colors;
            main mainVar13 = mostCurrent._vvv5;
            int i9 = main._color_r2;
            main mainVar14 = mostCurrent._vvv5;
            int i10 = main._color_g2;
            main mainVar15 = mostCurrent._vvv5;
            Colors colors14 = Common.Colors;
            main mainVar16 = mostCurrent._vvv5;
            int i11 = main._color_r2;
            main mainVar17 = mostCurrent._vvv5;
            int i12 = main._color_g2;
            main mainVar18 = mostCurrent._vvv5;
            gradientDrawable2.Initialize((GradientDrawable.Orientation) BA.getEnumFromString(GradientDrawable.Orientation.class, "TOP_BOTTOM"), new int[]{Colors.RGB(i9, i10, main._color_b2), Colors.RGB(i11, i12, main._color_b2)});
            gradientDrawable2.setCornerRadius(Common.DipToCurrent(5));
            mostCurrent._vvvvvvvv7.setBackground(gradientDrawable2.getObject());
        }
        if (_explistviewitemVar.id == 8) {
            CompoundButtonWrapper.CheckBoxWrapper checkBoxWrapper = new CompoundButtonWrapper.CheckBoxWrapper();
            checkBoxWrapper.Initialize(mostCurrent.activityBA, "chbox1");
            main mainVar19 = mostCurrent._vvv5;
            checkBoxWrapper.setChecked(main._chb_rotate);
            panelWrapper.AddView((View) checkBoxWrapper.getObject(), (int) (panelWrapper.getWidth() * 0.05d), (int) (panelWrapper.getHeight() * 0.06d), (int) (panelWrapper.getWidth() * 0.3d), (int) (panelWrapper.getHeight() * 0.84d));
        }
        if (_explistviewitemVar.id == 9) {
            CompoundButtonWrapper.CheckBoxWrapper checkBoxWrapper2 = new CompoundButtonWrapper.CheckBoxWrapper();
            checkBoxWrapper2.Initialize(mostCurrent.activityBA, "chbox2");
            main mainVar20 = mostCurrent._vvv5;
            checkBoxWrapper2.setChecked(main._chb_light);
            panelWrapper.AddView((View) checkBoxWrapper2.getObject(), (int) (panelWrapper.getWidth() * 0.05d), (int) (panelWrapper.getHeight() * 0.06d), (int) (panelWrapper.getWidth() * 0.3d), (int) (panelWrapper.getHeight() * 0.84d));
        }
        if (_explistviewitemVar.id == 10) {
            SpinnerWrapper spinnerWrapper5 = new SpinnerWrapper();
            spinnerWrapper5.Initialize(mostCurrent.activityBA, "Space_line");
            spinnerWrapper5.Add(BA.NumberToString(0.5d));
            spinnerWrapper5.Add(BA.NumberToString(1));
            spinnerWrapper5.Add(BA.NumberToString(1.5d));
            spinnerWrapper5.Add(BA.NumberToString(2));
            panelWrapper.AddView((View) spinnerWrapper5.getObject(), (int) (panelWrapper.getWidth() * 0.05d), (int) (panelWrapper.getHeight() * 0.15d), (int) (panelWrapper.getWidth() * 0.28d), (int) (panelWrapper.getHeight() * 0.7d));
            Colors colors15 = Common.Colors;
            spinnerWrapper5.setTextColor(-16777216);
            Colors colors16 = Common.Colors;
            spinnerWrapper5.setDropdownTextColor(-1);
            main mainVar21 = mostCurrent._vvv5;
            spinnerWrapper5.setSelectedIndex(spinnerWrapper5.IndexOf(BA.NumberToString(main._space_line)));
        }
        if (_explistviewitemVar.id == 11) {
            panelWrapper.AddView((View) imageViewWrapper2.getObject(), (int) (panelWrapper.getWidth() * 0.05d), (int) (panelWrapper.getHeight() * 0.05d), (int) (panelWrapper.getWidth() * 0.12d), (int) (panelWrapper.getHeight() * 0.85d));
            Gravity gravity8 = Common.Gravity;
            imageViewWrapper2.setGravity(Gravity.FILL);
            SQL.CursorWrapper cursorWrapper2 = new SQL.CursorWrapper();
            main mainVar22 = mostCurrent._vvv5;
            SQL sql = main._v5;
            main mainVar23 = mostCurrent._vvv5;
            cursorWrapper2.setObject(sql.ExecQuery2("select pic from texture where srl_texture =? ", new String[]{BA.NumberToString(main._srl_texture)}));
            int rowCount3 = cursorWrapper2.getRowCount() - 1;
            for (int i13 = 0; i13 <= rowCount3; i13 = i13 + 0 + 1) {
                cursorWrapper2.setPosition(i13);
                _vvvvvv5 = cursorWrapper2.GetBlob("pic");
                if (_vvvvvv5 != null) {
                    mostCurrent._vvvvvv6.InitializeFromBytesArray(_vvvvvv5, 0, _vvvvvv5.length);
                    mostCurrent._vvvvvv7.Initialize2(mostCurrent._vvvvvv6.getObject());
                    mostCurrent._vvvvvv6.Close();
                    imageViewWrapper2.setBitmap(mostCurrent._vvvvvv7.getObject());
                }
            }
            cursorWrapper2.Close();
        }
        CanvasWrapper canvasWrapper = new CanvasWrapper();
        canvasWrapper.Initialize((View) panelWrapper.getObject());
        float height = panelWrapper.getHeight() - Common.DipToCurrent(2);
        float fPerXToCurrent = Common.PerXToCurrent(100.0f, mostCurrent.activityBA);
        float height2 = panelWrapper.getHeight() - Common.DipToCurrent(2);
        Colors colors17 = Common.Colors;
        canvasWrapper.DrawLine(0.0f, height, fPerXToCurrent, height2, Colors.Gray, Common.DipToCurrent(1));
        panelWrapper.setTag(_explistviewitemVar);
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String _vvvvvvvv4() throws Exception {
        int i;
        for (int numberOfViews = mostCurrent._vvvvvvvv2.getPanel().getNumberOfViews() - 1; numberOfViews >= 0; numberOfViews = (numberOfViews + 0) - 1) {
            mostCurrent._vvvvvvvv2.getPanel().RemoveViewAt(numberOfViews);
        }
        int iDipToCurrent = Common.DipToCurrent(60);
        int iDipToCurrent2 = Common.DipToCurrent(40);
        int iPerXToCurrent = Common.PerXToCurrent(5.0f, mostCurrent.activityBA);
        int i2 = 0;
        int size = mostCurrent._vvvvvvvv3.getSize() - 1;
        for (int i3 = 0; i3 <= size; i3 = i3 + 0 + 1) {
            new _explistviewitem();
            _explistviewitem _explistviewitemVar = (_explistviewitem) mostCurrent._vvvvvvvv3.Get(i3);
            if (_explistviewitemVar.IsParent) {
                PanelWrapper panelWrapper = new PanelWrapper();
                panelWrapper.Initialize(mostCurrent.activityBA, "pnl");
                mostCurrent._vvvvvvvv2.getPanel().AddView((View) panelWrapper.getObject(), 0, i2, Common.PerXToCurrent(100.0f, mostCurrent.activityBA), iDipToCurrent);
                _vvvvvvvv5(_explistviewitemVar, panelWrapper);
                i = i2 + iDipToCurrent;
            } else {
                i = i2;
            }
            if (_explistviewitemVar.Expanded) {
                int size2 = mostCurrent._vvvvvvvv3.getSize() - 1;
                for (int i4 = 0; i4 <= size2; i4 = i4 + 0 + 1) {
                    new _explistviewitem();
                    _explistviewitem _explistviewitemVar2 = (_explistviewitem) mostCurrent._vvvvvvvv3.Get(i4);
                    if (_explistviewitemVar2.childto == _explistviewitemVar.id && !_explistviewitemVar2.IsParent && _explistviewitemVar2.id != _explistviewitemVar.id) {
                        PanelWrapper panelWrapper2 = new PanelWrapper();
                        panelWrapper2.Initialize(mostCurrent.activityBA, "pnl");
                        mostCurrent._vvvvvvvv2.getPanel().AddView((View) panelWrapper2.getObject(), 0, i, Common.PerXToCurrent(100.0f, mostCurrent.activityBA) - iPerXToCurrent, iDipToCurrent2);
                        _vvvvvvvv5(_explistviewitemVar2, panelWrapper2);
                        i += iDipToCurrent2;
                    }
                }
            }
            i2 = i;
        }
        PanelWrapper panel = mostCurrent._vvvvvvvv2.getPanel();
        Colors colors = Common.Colors;
        panel.setColor(-1);
        mostCurrent._vvvvvvvv2.getPanel().setHeight(i2);
        return "";
    }

    public static int[] _vvvvvvvv0(int i) throws Exception {
        Bit bit = Common.Bit;
        Bit bit2 = Common.Bit;
        Bit bit3 = Common.Bit;
        Bit bit4 = Common.Bit;
        Bit bit5 = Common.Bit;
        Bit bit6 = Common.Bit;
        Bit bit7 = Common.Bit;
        return new int[]{Bit.UnsignedShiftRight(Bit.And(i, -16777216), 24), Bit.UnsignedShiftRight(Bit.And(i, 16711680), 16), Bit.UnsignedShiftRight(Bit.And(i, MotionEventCompat.ACTION_POINTER_INDEX_MASK), 8), Bit.And(i, 255)};
    }

    public static String _globals() throws Exception {
        mostCurrent._vvvvvvvv3 = new List();
        mostCurrent._vvvvvvvv2 = new ScrollViewWrapper();
        mostCurrent._vvvvvvvvv1 = new InputDialog.ColorDialog();
        mostCurrent._vvvvvvvv6 = new PanelWrapper();
        mostCurrent._vvvvvvvv7 = new PanelWrapper();
        mostCurrent._pnl_texture = new PanelWrapper();
        mostCurrent._pnl_back = new PanelWrapper();
        mostCurrent._img_p1 = new ImageViewWrapper();
        mostCurrent._img_p2 = new ImageViewWrapper();
        mostCurrent._img_p3 = new ImageViewWrapper();
        mostCurrent._img_p4 = new ImageViewWrapper();
        _vvvvvv5 = new byte[0];
        mostCurrent._vvvvvv6 = new File.InputStreamWrapper();
        mostCurrent._vvvvvv7 = new CanvasWrapper.BitmapWrapper();
        mostCurrent._pnl_save = new PanelWrapper();
        mostCurrent._btn_save = new ButtonWrapper();
        mostCurrent._btn_cancel = new ButtonWrapper();
        mostCurrent._btn_default = new ButtonWrapper();
        mostCurrent._vvvvvvvv1 = new TypefaceWrapper();
        return "";
    }

    public static String _vv2() throws Exception {
        if (!_vv3()) {
            return "";
        }
        mostCurrent._pnl_back.setLeft(mostCurrent._activity.getWidth() + mostCurrent._pnl_back.getWidth());
        mostCurrent._pnl_texture.setLeft(mostCurrent._activity.getWidth() + mostCurrent._pnl_texture.getWidth());
        mostCurrent._pnl_texture.setVisible(false);
        return "";
    }

    public static String _img_p1_click() throws Exception {
        main mainVar = mostCurrent._vvv5;
        main._srl_texture = 1;
        _pnl_back_touch(1, 0.0f, 0.0f);
        _vvvvvvvv4();
        return "";
    }

    public static String _img_p2_click() throws Exception {
        main mainVar = mostCurrent._vvv5;
        main._srl_texture = 2;
        _pnl_back_touch(1, 0.0f, 0.0f);
        _vvvvvvvv4();
        return "";
    }

    public static String _img_p3_click() throws Exception {
        main mainVar = mostCurrent._vvv5;
        main._srl_texture = 3;
        _pnl_back_touch(1, 0.0f, 0.0f);
        _vvvvvvvv4();
        return "";
    }

    public static String _img_p4_click() throws Exception {
        main mainVar = mostCurrent._vvv5;
        main._srl_texture = 4;
        _pnl_back_touch(1, 0.0f, 0.0f);
        _vvvvvvvv4();
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String _vvvvvvvvv2(PanelWrapper panelWrapper, float f, int i, int i2) throws Exception {
        CanvasWrapper.RectWrapper rectWrapper = new CanvasWrapper.RectWrapper();
        CanvasWrapper canvasWrapper = new CanvasWrapper();
        float f2 = (float) (f / 2.0d);
        rectWrapper.Initialize((int) f2, (int) f2, (int) (panelWrapper.getWidth() - f2), (int) (panelWrapper.getHeight() - f2));
        canvasWrapper.Initialize((View) panelWrapper.getObject());
        canvasWrapper.DrawRect(rectWrapper.getObject(), i, true, i);
        canvasWrapper.DrawRect(rectWrapper.getObject(), i2, false, f);
        return "";
    }

    public static boolean _vv3() throws Exception {
        if (mostCurrent._pnl_texture.IsInitialized()) {
            return mostCurrent._pnl_texture.getVisible();
        }
        return false;
    }

    public static String _pnl_back_touch(int i, float f, float f2) throws Exception {
        if (i == 1) {
            new ConcreteViewWrapper();
            int numberOfViews = mostCurrent._vvvvvvvv2.getPanel().getNumberOfViews() - 1;
            for (int i2 = 0; i2 <= numberOfViews; i2 = i2 + 0 + 1) {
                mostCurrent._vvvvvvvv2.getPanel().GetView(i2).setEnabled(true);
            }
            _vv2();
            return "";
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String _pnl_click() throws Exception {
        ConcreteViewWrapper concreteViewWrapper = new ConcreteViewWrapper();
        concreteViewWrapper.setObject((View) Common.Sender(mostCurrent.activityBA));
        new _explistviewitem();
        _explistviewitem _explistviewitemVar = (_explistviewitem) concreteViewWrapper.getTag();
        if (_explistviewitemVar.id == 11) {
            new ConcreteViewWrapper();
            int numberOfViews = mostCurrent._vvvvvvvv2.getPanel().getNumberOfViews() - 1;
            for (int i = 0; i <= numberOfViews; i = i + 0 + 1) {
                mostCurrent._vvvvvvvv2.getPanel().GetView(i).setEnabled(false);
            }
            mostCurrent._pnl_texture.Initialize(mostCurrent.activityBA, "pnl_texture");
            mostCurrent._activity.AddView((View) mostCurrent._pnl_texture.getObject(), (int) (mostCurrent._activity.getWidth() * 0.1d), (int) (mostCurrent._activity.getWidth() * 0.1d), (int) (mostCurrent._activity.getWidth() * 0.8d), (int) (mostCurrent._activity.getWidth() * 0.8d));
            mostCurrent._pnl_back.Initialize(mostCurrent.activityBA, "pnl_back");
            PanelWrapper panelWrapper = mostCurrent._pnl_back;
            Colors colors = Common.Colors;
            panelWrapper.setColor(0);
            mostCurrent._activity.AddView((View) mostCurrent._pnl_back.getObject(), -Common.PerXToCurrent(100.0f, mostCurrent.activityBA), 0, Common.PerXToCurrent(100.0f, mostCurrent.activityBA), Common.PerYToCurrent(100.0f, mostCurrent.activityBA));
            PanelWrapper panelWrapper2 = mostCurrent._pnl_texture;
            Colors colors2 = Common.Colors;
            Colors colors3 = Common.Colors;
            _vvvvvvvvv2(panelWrapper2, 4.0f, -1, Colors.Gray);
            mostCurrent._pnl_texture.setVisible(false);
            _vv4();
            int i2 = 1;
            while (true) {
                int i3 = i2;
                if (i3 <= 4) {
                    if (i3 == 1) {
                        mostCurrent._img_p1.Initialize(mostCurrent.activityBA, "img_p1");
                        mostCurrent._pnl_texture.AddView((View) mostCurrent._img_p1.getObject(), (int) (mostCurrent._pnl_texture.getWidth() * 0.1d), (int) (mostCurrent._pnl_texture.getHeight() * 0.1d), (int) (mostCurrent._pnl_texture.getWidth() * 0.3d), (int) (mostCurrent._pnl_texture.getHeight() * 0.3d));
                        ImageViewWrapper imageViewWrapper = mostCurrent._img_p1;
                        Gravity gravity = Common.Gravity;
                        imageViewWrapper.setGravity(Gravity.FILL);
                        mostCurrent._img_p1.setBitmap(_vvvvvvvvv3(i3).getObject());
                    }
                    if (i3 == 2) {
                        mostCurrent._img_p2.Initialize(mostCurrent.activityBA, "img_p2");
                        mostCurrent._pnl_texture.AddView((View) mostCurrent._img_p2.getObject(), (int) (mostCurrent._pnl_texture.getWidth() * 0.6d), (int) (mostCurrent._pnl_texture.getHeight() * 0.1d), (int) (mostCurrent._pnl_texture.getWidth() * 0.3d), (int) (mostCurrent._pnl_texture.getHeight() * 0.3d));
                        ImageViewWrapper imageViewWrapper2 = mostCurrent._img_p2;
                        Gravity gravity2 = Common.Gravity;
                        imageViewWrapper2.setGravity(Gravity.FILL);
                        mostCurrent._img_p2.setBitmap(_vvvvvvvvv3(i3).getObject());
                    }
                    if (i3 == 3) {
                        mostCurrent._img_p3.Initialize(mostCurrent.activityBA, "img_p3");
                        mostCurrent._pnl_texture.AddView((View) mostCurrent._img_p3.getObject(), (int) (mostCurrent._pnl_texture.getWidth() * 0.1d), (int) (mostCurrent._pnl_texture.getHeight() * 0.6d), (int) (mostCurrent._pnl_texture.getWidth() * 0.3d), (int) (mostCurrent._pnl_texture.getHeight() * 0.3d));
                        ImageViewWrapper imageViewWrapper3 = mostCurrent._img_p3;
                        Gravity gravity3 = Common.Gravity;
                        imageViewWrapper3.setGravity(Gravity.FILL);
                        mostCurrent._img_p3.setBitmap(_vvvvvvvvv3(i3).getObject());
                    }
                    if (i3 == 4) {
                        mostCurrent._img_p4.Initialize(mostCurrent.activityBA, "img_p4");
                        mostCurrent._pnl_texture.AddView((View) mostCurrent._img_p4.getObject(), (int) (mostCurrent._pnl_texture.getWidth() * 0.6d), (int) (mostCurrent._pnl_texture.getHeight() * 0.6d), (int) (mostCurrent._pnl_texture.getWidth() * 0.3d), (int) (mostCurrent._pnl_texture.getHeight() * 0.3d));
                        ImageViewWrapper imageViewWrapper4 = mostCurrent._img_p4;
                        Gravity gravity4 = Common.Gravity;
                        imageViewWrapper4.setGravity(Gravity.FILL);
                        mostCurrent._img_p4.setBitmap(_vvvvvvvvv3(i3).getObject());
                    }
                    i2 = i3 + 0 + 1;
                } else {
                    return "";
                }
            }
        } else {
            if (_explistviewitemVar.IsParent && _explistviewitemVar.exp) {
                _explistviewitemVar.Expanded = Common.Not(_explistviewitemVar.Expanded);
                _vvvvvvvv4();
            }
            if (mostCurrent._pnl_texture.IsInitialized() && mostCurrent._pnl_texture.getVisible()) {
                mostCurrent._pnl_texture.setVisible(false);
            }
            return "";
        }
    }

    public static String _pnl_texture_touch(int i, float f, float f2) throws Exception {
        return "";
    }

    public static String _process_globals() throws Exception {
        return "";
    }

    public static CanvasWrapper.BitmapWrapper _vvvvvvvvv3(int i) throws Exception {
        CanvasWrapper.BitmapWrapper bitmapWrapper = new CanvasWrapper.BitmapWrapper();
        File file = Common.File;
        bitmapWrapper.InitializeSample(File.getDirInternal(), "texture" + BA.NumberToString(i) + ".jpg", 60, 100);
        return bitmapWrapper;
    }

    public static String _setcolor1_click() throws Exception {
        InputDialog.ColorDialog colorDialog = mostCurrent._vvvvvvvvv1;
        Colors colors = Common.Colors;
        main mainVar = mostCurrent._vvv5;
        int i = main._color_r1;
        main mainVar2 = mostCurrent._vvv5;
        int i2 = main._color_g1;
        main mainVar3 = mostCurrent._vvv5;
        colorDialog.setRGB(Colors.RGB(i, i2, main._color_b1));
        mostCurrent._vvvvvvvvv1.Show("لطفا رنگ را انتخاب کنید", "انتخاب", "انصراف", "", mostCurrent.activityBA, (Bitmap) Common.Null);
        if (mostCurrent._vvvvvvvvv1.getResponse() != -3) {
            mostCurrent._vvvvvvvv6.setColor(mostCurrent._vvvvvvvvv1.getRGB());
            int[] iArr = new int[0];
            int[] iArr_vvvvvvvv0 = _vvvvvvvv0(mostCurrent._vvvvvvvvv1.getRGB());
            main mainVar4 = mostCurrent._vvv5;
            main._color_r1 = iArr_vvvvvvvv0[1];
            main mainVar5 = mostCurrent._vvv5;
            main._color_g1 = iArr_vvvvvvvv0[2];
            main mainVar6 = mostCurrent._vvv5;
            main._color_b1 = iArr_vvvvvvvv0[3];
            anywheresoftware.b4a.objects.drawable.GradientDrawable gradientDrawable = new anywheresoftware.b4a.objects.drawable.GradientDrawable();
            Colors colors2 = Common.Colors;
            main mainVar7 = mostCurrent._vvv5;
            int i3 = main._color_r1;
            main mainVar8 = mostCurrent._vvv5;
            int i4 = main._color_g1;
            main mainVar9 = mostCurrent._vvv5;
            Colors colors3 = Common.Colors;
            main mainVar10 = mostCurrent._vvv5;
            int i5 = main._color_r1;
            main mainVar11 = mostCurrent._vvv5;
            int i6 = main._color_g1;
            main mainVar12 = mostCurrent._vvv5;
            gradientDrawable.Initialize((GradientDrawable.Orientation) BA.getEnumFromString(GradientDrawable.Orientation.class, "TOP_BOTTOM"), new int[]{Colors.RGB(i3, i4, main._color_b1), Colors.RGB(i5, i6, main._color_b1)});
            gradientDrawable.setCornerRadius(Common.DipToCurrent(5));
            mostCurrent._vvvvvvvv6.setBackground(gradientDrawable.getObject());
            return "";
        }
        return "";
    }

    public static String _setcolor2_click() throws Exception {
        InputDialog.ColorDialog colorDialog = mostCurrent._vvvvvvvvv1;
        Colors colors = Common.Colors;
        main mainVar = mostCurrent._vvv5;
        int i = main._color_r2;
        main mainVar2 = mostCurrent._vvv5;
        int i2 = main._color_g2;
        main mainVar3 = mostCurrent._vvv5;
        colorDialog.setRGB(Colors.RGB(i, i2, main._color_b2));
        mostCurrent._vvvvvvvvv1.Show("لطفا رنگ را انتخاب کنید", "انتخاب", "انصراف", "", mostCurrent.activityBA, (Bitmap) Common.Null);
        if (mostCurrent._vvvvvvvvv1.getResponse() != -3) {
            mostCurrent._vvvvvvvv7.setColor(mostCurrent._vvvvvvvvv1.getRGB());
            int[] iArr = new int[0];
            int[] iArr_vvvvvvvv0 = _vvvvvvvv0(mostCurrent._vvvvvvvvv1.getRGB());
            main mainVar4 = mostCurrent._vvv5;
            main._color_r2 = iArr_vvvvvvvv0[1];
            main mainVar5 = mostCurrent._vvv5;
            main._color_g2 = iArr_vvvvvvvv0[2];
            main mainVar6 = mostCurrent._vvv5;
            main._color_b2 = iArr_vvvvvvvv0[3];
            anywheresoftware.b4a.objects.drawable.GradientDrawable gradientDrawable = new anywheresoftware.b4a.objects.drawable.GradientDrawable();
            Colors colors2 = Common.Colors;
            main mainVar7 = mostCurrent._vvv5;
            int i3 = main._color_r2;
            main mainVar8 = mostCurrent._vvv5;
            int i4 = main._color_g2;
            main mainVar9 = mostCurrent._vvv5;
            Colors colors3 = Common.Colors;
            main mainVar10 = mostCurrent._vvv5;
            int i5 = main._color_r2;
            main mainVar11 = mostCurrent._vvv5;
            int i6 = main._color_g2;
            main mainVar12 = mostCurrent._vvv5;
            gradientDrawable.Initialize((GradientDrawable.Orientation) BA.getEnumFromString(GradientDrawable.Orientation.class, "TOP_BOTTOM"), new int[]{Colors.RGB(i3, i4, main._color_b2), Colors.RGB(i5, i6, main._color_b2)});
            gradientDrawable.setCornerRadius(Common.DipToCurrent(5));
            mostCurrent._vvvvvvvv7.setBackground(gradientDrawable.getObject());
            return "";
        }
        return "";
    }

    public static String _setfont1_itemclick(int i, Object obj) throws Exception {
        SpinnerWrapper spinnerWrapper = new SpinnerWrapper();
        spinnerWrapper.setObject((SpinnerWrapper.B4ASpinner) Common.Sender(mostCurrent.activityBA));
        main mainVar = mostCurrent._vvv5;
        main._select_font1 = spinnerWrapper.getSelectedItem();
        main mainVar2 = mostCurrent._vvv5;
        main mainVar3 = mostCurrent._vvv5;
        SQL sql = main._v5;
        main mainVar4 = mostCurrent._vvv5;
        main._s_f1 = sql.ExecQuerySingleResult2("select Font_En from Fonts where Font_Show=?", new String[]{main._select_font1});
        return "";
    }

    public static String _setfont2_itemclick(int i, Object obj) throws Exception {
        SpinnerWrapper spinnerWrapper = new SpinnerWrapper();
        spinnerWrapper.setObject((SpinnerWrapper.B4ASpinner) Common.Sender(mostCurrent.activityBA));
        main mainVar = mostCurrent._vvv5;
        main._select_font2 = spinnerWrapper.getSelectedItem();
        main mainVar2 = mostCurrent._vvv5;
        main mainVar3 = mostCurrent._vvv5;
        SQL sql = main._v5;
        main mainVar4 = mostCurrent._vvv5;
        main._s_f2 = sql.ExecQuerySingleResult2("select Font_En from Fonts where Font_Show=?", new String[]{main._select_font2});
        return "";
    }

    public static String _vvvvv7(ConcreteViewWrapper concreteViewWrapper, String str) throws Exception {
        Reflection reflection = new Reflection();
        int iObjectToNumber = (int) BA.ObjectToNumber(reflection.GetStaticField(BA.ObjectToString(reflection.GetStaticField("anywheresoftware.b4a.BA", "packageName")) + ".R$drawable", str));
        reflection.Target = reflection.GetContext(processBA);
        reflection.Target = reflection.RunMethod("getResources");
        concreteViewWrapper.setBackground((Drawable) reflection.RunMethod2("getDrawable", BA.NumberToString(iObjectToNumber), "java.lang.int"));
        return "";
    }

    public static String _setsize1_itemclick(int i, Object obj) throws Exception {
        SpinnerWrapper spinnerWrapper = new SpinnerWrapper();
        spinnerWrapper.setObject((SpinnerWrapper.B4ASpinner) Common.Sender(mostCurrent.activityBA));
        main mainVar = mostCurrent._vvv5;
        main._select_size1 = (int) Double.parseDouble(spinnerWrapper.getSelectedItem());
        return "";
    }

    public static String _setsize2_itemclick(int i, Object obj) throws Exception {
        SpinnerWrapper spinnerWrapper = new SpinnerWrapper();
        spinnerWrapper.setObject((SpinnerWrapper.B4ASpinner) Common.Sender(mostCurrent.activityBA));
        main mainVar = mostCurrent._vvv5;
        main._select_size2 = (int) Double.parseDouble(spinnerWrapper.getSelectedItem());
        return "";
    }

    public static String _vv4() throws Exception {
        if (_vv3()) {
            return "";
        }
        mostCurrent._pnl_back.BringToFront();
        mostCurrent._pnl_texture.BringToFront();
        mostCurrent._pnl_back.setLeft(0);
        mostCurrent._pnl_back.setTop(0);
        mostCurrent._pnl_back.setWidth(mostCurrent._activity.getWidth());
        mostCurrent._pnl_back.setHeight(mostCurrent._activity.getHeight());
        mostCurrent._pnl_texture.setLeft((int) (mostCurrent._activity.getWidth() * 0.1d));
        mostCurrent._pnl_texture.setTop((int) (mostCurrent._activity.getHeight() * 0.1d));
        mostCurrent._pnl_texture.setWidth((int) (mostCurrent._activity.getWidth() * 0.8d));
        mostCurrent._pnl_texture.setHeight((int) (mostCurrent._activity.getHeight() * 0.8d));
        mostCurrent._pnl_texture.setVisible(true);
        return "";
    }

    public static String _space_line_itemclick(int i, Object obj) throws Exception {
        SpinnerWrapper spinnerWrapper = new SpinnerWrapper();
        spinnerWrapper.setObject((SpinnerWrapper.B4ASpinner) Common.Sender(mostCurrent.activityBA));
        main mainVar = mostCurrent._vvv5;
        main._space_line = Double.parseDouble(spinnerWrapper.getSelectedItem());
        return "";
    }
}
