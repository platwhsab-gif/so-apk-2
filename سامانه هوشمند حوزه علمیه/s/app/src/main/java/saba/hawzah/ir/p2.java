package saba.hawzah.ir;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import anywheresoftware.b4a.B4AActivity;
import anywheresoftware.b4a.B4AMenuItem;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.Msgbox;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.keywords.constants.Colors;
import anywheresoftware.b4a.keywords.constants.DialogResponse;
import anywheresoftware.b4a.keywords.constants.Gravity;
import anywheresoftware.b4a.keywords.constants.KeyCodes;
import anywheresoftware.b4a.keywords.constants.TypefaceWrapper;
import anywheresoftware.b4a.objects.ActivityWrapper;
import anywheresoftware.b4a.objects.ButtonWrapper;
import anywheresoftware.b4a.objects.IntentWrapper;
import anywheresoftware.b4a.objects.LabelWrapper;
import anywheresoftware.b4a.objects.ListViewWrapper;
import anywheresoftware.b4a.objects.PanelWrapper;
import anywheresoftware.b4a.objects.ScrollViewWrapper;
import anywheresoftware.b4a.objects.ServiceHelper;
import anywheresoftware.b4a.objects.SlidingMenuWrapper;
import anywheresoftware.b4a.objects.ViewWrapper;
import anywheresoftware.b4a.objects.streams.File;
import anywheresoftware.b4a.phone.Phone;
import anywheresoftware.b4a.samples.httputils2.httpjob;
import anywheresoftware.b4a.samples.httputils2.httputils2service;
import com.DoubleTaptoClose.alirezasajedi.doubletaptoclose;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class p2 extends Activity implements B4AActivity {
    static boolean afterFirstLayout = false;
    public static final boolean fullScreen = true;
    public static final boolean includeTitle = false;
    public static p2 mostCurrent;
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
    public ButtonWrapper _button1 = null;
    public ButtonWrapper _button2 = null;
    public Phone.PhoneIntents _p = null;
    public SlidingMenuWrapper _sm = null;
    public doubletaptoclose _d = null;
    public Phone.Email _send = null;
    public ScrollViewWrapper _scrollview1 = null;
    public ButtonWrapper _btn1 = null;
    public ButtonWrapper _btn2 = null;
    public ButtonWrapper _btn3 = null;
    public ButtonWrapper _btn4 = null;
    public ButtonWrapper _btn5 = null;
    public ButtonWrapper _btn6 = null;
    public ButtonWrapper _btn7 = null;
    public ButtonWrapper _btn8 = null;
    public ButtonWrapper _btn9 = null;
    public ButtonWrapper _btn10 = null;
    public ButtonWrapper _btn11 = null;
    public ButtonWrapper _btn12 = null;
    public ButtonWrapper _btn13 = null;
    public ButtonWrapper _btn14 = null;
    public ButtonWrapper _btn15 = null;
    public ButtonWrapper _btn16 = null;
    public ButtonWrapper _btn17 = null;
    public ButtonWrapper _btn18 = null;
    public ButtonWrapper _btn19 = null;
    public ButtonWrapper _btn20 = null;
    public ButtonWrapper _d1 = null;
    public httpjob _joz1 = null;
    public httpjob _joz2 = null;
    public httpjob _joz3 = null;
    public httpjob _joz4 = null;
    public httpjob _joz5 = null;
    public httpjob _joz6 = null;
    public httpjob _joz7 = null;
    public httpjob _joz8 = null;
    public httpjob _joz9 = null;
    public httpjob _joz10 = null;
    public httpjob _joz11 = null;
    public httpjob _joz12 = null;
    public httpjob _joz13 = null;
    public httpjob _joz14 = null;
    public httpjob _joz15 = null;
    public httpjob _joz16 = null;
    public httpjob _joz17 = null;
    public httpjob _joz18 = null;
    public httpjob _joz19 = null;
    public httpjob _joz20 = null;
    public httpjob _joz21 = null;
    public httpjob _joz22 = null;
    public httpjob _joz23 = null;
    public httpjob _joz24 = null;
    public httpjob _joz25 = null;
    public ButtonWrapper _btn21 = null;
    public ButtonWrapper _btn22 = null;
    public ButtonWrapper _btn23 = null;
    public ButtonWrapper _btn24 = null;
    public ButtonWrapper _btn25 = null;
    public httputils2service _httputils2service = null;
    public main _main = null;
    public starter _starter = null;
    public homefree _homefree = null;
    public home _home = null;
    public p9 _p9 = null;
    public p3 _p3 = null;
    public p10 _p10 = null;
    public samin _samin = null;
    public p4 _p4 = null;
    public p1 _p1 = null;
    public p5 _p5 = null;
    public p8 _p8 = null;
    public p6 _p6 = null;
    public p7 _p7 = null;
    public mataleb _mataleb = null;
    public call _call = null;
    public search _search = null;
    public nemonesoal _nemonesoal = null;
    public maraje _maraje = null;
    public amozesh _amozesh = null;
    public fav _fav = null;
    public manteghspinner _manteghspinner = null;
    public sarfspinner _sarfspinner = null;
    public nahvspinner _nahvspinner = null;
    public ahkamspinner _ahkamspinner = null;
    public otherspinner _otherspinner = null;
    public setting1 _setting1 = null;
    public code _code = null;
    public ganjine _ganjine = null;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) throws SecurityException {
        Activity activity;
        super.onCreate(bundle);
        mostCurrent = this;
        if (processBA == null) {
            processBA = new BA(getApplicationContext(), null, null, "saba.hawzah.ir", "saba.hawzah.ir.p2");
            processBA.loadHtSubs(getClass());
            BALayout.setDeviceScale(getApplicationContext().getResources().getDisplayMetrics().density);
        } else if (previousOne != null && (activity = previousOne.get()) != null && activity != this) {
            BA.LogInfo("Killing previous instance (p2).");
            activity.finish();
        }
        processBA.setActivityPaused(true);
        processBA.runHook("oncreate", this, null);
        getWindow().requestFeature(1);
        getWindow().setFlags(1024, 1024);
        processBA.sharedProcessBA.activityBA = null;
        this.layout = new BALayout(this);
        setContentView(this.layout);
        afterFirstLayout = false;
        WaitForLayout waitForLayout = new WaitForLayout();
        if (ServiceHelper.StarterHelper.startFromActivity(processBA, waitForLayout, false)) {
            BA.handler.postDelayed(waitForLayout, 5L);
        }
    }

    static class WaitForLayout implements Runnable {
        WaitForLayout() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!p2.afterFirstLayout && p2.mostCurrent != null) {
                if (p2.mostCurrent.layout.getWidth() == 0) {
                    BA.handler.postDelayed(this, 5L);
                    return;
                }
                p2.mostCurrent.layout.getLayoutParams().height = p2.mostCurrent.layout.getHeight();
                p2.mostCurrent.layout.getLayoutParams().width = p2.mostCurrent.layout.getWidth();
                p2.afterFirstLayout = true;
                p2.mostCurrent.afterFirstLayout();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void afterFirstLayout() {
        if (this == mostCurrent) {
            this.activityBA = new BA(this, this.layout, processBA, "saba.hawzah.ir", "saba.hawzah.ir.p2");
            processBA.sharedProcessBA.activityBA = new WeakReference<>(this.activityBA);
            ViewWrapper.lastId = 0;
            this._activity = new ActivityWrapper(this.activityBA, "activity");
            Msgbox.isDismissing = false;
            if (BA.isShellModeRuntimeCheck(processBA)) {
                if (isFirst) {
                    processBA.raiseEvent2(null, true, "SHELL", false, new Object[0]);
                }
                processBA.raiseEvent2(null, true, "CREATE", true, "saba.hawzah.ir.p2", processBA, this.activityBA, this._activity, Float.valueOf(Common.Density), mostCurrent);
                this._activity.reinitializeForShell(this.activityBA, "activity");
            }
            initializeProcessGlobals();
            initializeGlobals();
            BA.LogInfo("** Activity (p2) Create, isFirst = " + isFirst + " **");
            processBA.raiseEvent2(null, true, "activity_create", false, Boolean.valueOf(isFirst));
            isFirst = false;
            if (this == mostCurrent) {
                processBA.setActivityPaused(false);
                BA.LogInfo("** Activity (p2) Resume **");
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
            p2.processBA.raiseEventFromUI(menuItem.getTitle(), this.eventName + "_click", new Object[0]);
            return true;
        }
    }

    public static Class<?> getObject() {
        return p2.class;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (processBA.runHook("onkeydown", this, new Object[]{Integer.valueOf(i), keyEvent})) {
            return true;
        }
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
            Boolean bool = (Boolean) p2.processBA.raiseEvent2(p2.this._activity, false, "activity_keypress", false, Integer.valueOf(i));
            if (bool == null || bool.booleanValue()) {
                return true;
            }
            if (i != 4) {
                return false;
            }
            p2.this.finish();
            return true;
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        Boolean bool;
        if (processBA.runHook("onkeyup", this, new Object[]{Integer.valueOf(i), keyEvent})) {
            return true;
        }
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
        if (this._activity != null && this == mostCurrent) {
            Msgbox.dismiss(true);
            BA.LogInfo("** Activity (p2) Pause, UserClosed = " + this.activityBA.activity.isFinishing() + " **");
            if (mostCurrent != null) {
                processBA.raiseEvent2(this._activity, true, "activity_pause", false, Boolean.valueOf(this.activityBA.activity.isFinishing()));
            }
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
            if (p2.mostCurrent != null && p2.mostCurrent == this.activity.get()) {
                p2.processBA.setActivityPaused(false);
                BA.LogInfo("** Activity (p2) Resume **");
                p2.processBA.raiseEvent(p2.mostCurrent._activity, "activity_resume", (Object[]) null);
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

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        for (int i2 = 0; i2 < strArr.length; i2++) {
            Object[] objArr = new Object[2];
            objArr[0] = strArr[i2];
            objArr[1] = Boolean.valueOf(iArr[i2] == 0);
            processBA.raiseEventFromDifferentThread(null, null, 0, "activity_permissionresult", true, objArr);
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
        mostCurrent._activity.LoadLayout("Lp", mostCurrent.activityBA);
        ActivityWrapper activityWrapper = mostCurrent._activity;
        File file = Common.File;
        activityWrapper.SetBackgroundImageNew(Common.LoadBitmap(File.getDirAssets(), "Menu P1.jpg").getObject());
        mostCurrent._scrollview1.getPanel().LoadLayout("LButtonLayout", mostCurrent.activityBA);
        mostCurrent._scrollview1.getPanel().setHeight(Common.PerYToCurrent(150.0f, mostCurrent.activityBA));
        mostCurrent._d._initialize(processBA, "لطفا برای خروج مجدداً کلید بازگشت را فشار دهید.");
        ButtonWrapper buttonWrapper = mostCurrent._button1;
        Colors colors = Common.Colors;
        buttonWrapper.setColor(0);
        ButtonWrapper buttonWrapper2 = mostCurrent._button2;
        Colors colors2 = Common.Colors;
        buttonWrapper2.setColor(0);
        mostCurrent._joz1._initialize(processBA, "j1", getObject());
        mostCurrent._joz2._initialize(processBA, "j2", getObject());
        mostCurrent._joz3._initialize(processBA, "j3", getObject());
        mostCurrent._joz4._initialize(processBA, "j4", getObject());
        mostCurrent._joz5._initialize(processBA, "j5", getObject());
        mostCurrent._joz6._initialize(processBA, "j6", getObject());
        mostCurrent._joz7._initialize(processBA, "j7", getObject());
        mostCurrent._joz8._initialize(processBA, "j8", getObject());
        mostCurrent._joz9._initialize(processBA, "j9", getObject());
        mostCurrent._joz10._initialize(processBA, "j10", getObject());
        mostCurrent._joz11._initialize(processBA, "j11", getObject());
        mostCurrent._joz12._initialize(processBA, "j12", getObject());
        mostCurrent._joz13._initialize(processBA, "j13", getObject());
        mostCurrent._joz14._initialize(processBA, "j14", getObject());
        mostCurrent._joz15._initialize(processBA, "j15", getObject());
        mostCurrent._joz16._initialize(processBA, "j16", getObject());
        mostCurrent._joz17._initialize(processBA, "j17", getObject());
        mostCurrent._joz18._initialize(processBA, "j18", getObject());
        mostCurrent._joz19._initialize(processBA, "j19", getObject());
        mostCurrent._joz20._initialize(processBA, "j20", getObject());
        mostCurrent._joz21._initialize(processBA, "j21", getObject());
        mostCurrent._joz22._initialize(processBA, "j22", getObject());
        mostCurrent._joz23._initialize(processBA, "j23", getObject());
        mostCurrent._joz24._initialize(processBA, "j24", getObject());
        mostCurrent._joz25._initialize(processBA, "j25", getObject());
        mostCurrent._activity.LoadLayout("Lsm", mostCurrent.activityBA);
        mostCurrent._sm.Initialize(mostCurrent.activityBA, "sm");
        mostCurrent._sm.setBehindOffset(Common.PerXToCurrent(40.0f, mostCurrent.activityBA));
        SlidingMenuWrapper slidingMenuWrapper = mostCurrent._sm;
        SlidingMenuWrapper slidingMenuWrapper2 = mostCurrent._sm;
        slidingMenuWrapper.setMode(SlidingMenuWrapper.RIGHT);
        PanelWrapper menu = mostCurrent._sm.getMenu();
        Colors colors3 = Common.Colors;
        menu.setColor(Colors.ARGB(225, 181, 205, 205));
        ListViewWrapper listViewWrapper = new ListViewWrapper();
        listViewWrapper.Initialize(mostCurrent.activityBA, "lv");
        listViewWrapper.getSingleLineLayout().Label.setTextSize(14.0f);
        LabelWrapper labelWrapper = listViewWrapper.getSingleLineLayout().Label;
        TypefaceWrapper typefaceWrapper = Common.Typeface;
        labelWrapper.setTypeface(TypefaceWrapper.LoadFromAssets("BTitrBd.ttf"));
        File file2 = Common.File;
        listViewWrapper.SetBackgroundImageNew(Common.LoadBitmap(File.getDirAssets(), "slide menu.jpg").getObject());
        LabelWrapper labelWrapper2 = listViewWrapper.getSingleLineLayout().Label;
        Gravity gravity = Common.Gravity;
        labelWrapper2.setGravity(17);
        LabelWrapper labelWrapper3 = listViewWrapper.getSingleLineLayout().Label;
        Colors colors4 = Common.Colors;
        labelWrapper3.setTextColor(-1);
        listViewWrapper.getSingleLineLayout().Label.setLeft(-5);
        listViewWrapper.getSingleLineLayout().Label.setTop(Common.PerXToCurrent(1.0f, mostCurrent.activityBA));
        listViewWrapper.AddSingleLine2(BA.ObjectToCharSequence(" "), 0);
        listViewWrapper.AddSingleLine2(BA.ObjectToCharSequence("ارتباط با ما از طریق ایمیل"), 1);
        listViewWrapper.AddSingleLine2(BA.ObjectToCharSequence("دیگر برنامه های ما"), 3);
        listViewWrapper.AddSingleLine2(BA.ObjectToCharSequence("نظر دادن به برنامه"), 4);
        listViewWrapper.AddSingleLine2(BA.ObjectToCharSequence("خروج"), 6);
        mostCurrent._sm.getMenu().AddView((View) listViewWrapper.getObject(), 0, 0, Common.PerXToCurrent(70.0f, mostCurrent.activityBA), Common.PerYToCurrent(100.0f, mostCurrent.activityBA));
        mostCurrent._btn1.setText(BA.ObjectToCharSequence(" قرآن 2 (اصلی)"));
        mostCurrent._btn2.setText(BA.ObjectToCharSequence(" تاریخ 2 (اصلی)"));
        mostCurrent._btn3.setText(BA.ObjectToCharSequence(" منطق 2 (اصلی)"));
        mostCurrent._btn4.setText(BA.ObjectToCharSequence(" منطق 3 (اصلی)"));
        mostCurrent._btn5.setText(BA.ObjectToCharSequence(" نحو 2 ابن عقیل (اصلی)"));
        mostCurrent._btn6.setText(BA.ObjectToCharSequence(" نحو 2 سیوطی (اصلی)"));
        mostCurrent._btn7.setText(BA.ObjectToCharSequence(" نحو 3 ابن عقیل (اصلی)"));
        mostCurrent._btn8.setText(BA.ObjectToCharSequence(" نحو 3 سیوطی (اصلی)"));
        mostCurrent._btn9.setText(BA.ObjectToCharSequence(" اخلاق 2 (ارتقایی)"));
        mostCurrent._btn10.setText(BA.ObjectToCharSequence(" قرآن 2 (ارتقایی)"));
        mostCurrent._btn11.setText(BA.ObjectToCharSequence(" تاریخ 2 (ارتقایی)"));
        mostCurrent._btn12.setText(BA.ObjectToCharSequence(" عقاید 2 (ارتقایی)"));
        mostCurrent._btn13.setText(BA.ObjectToCharSequence(" منطق 3 (ارتقایی)"));
        mostCurrent._btn14.setText(BA.ObjectToCharSequence(" منطق 2 بخش اول (ارتقایی)"));
        mostCurrent._btn15.setText(BA.ObjectToCharSequence(" منطق 2 بخش دوم (ارتقایی)"));
        mostCurrent._btn16.setText(BA.ObjectToCharSequence(" نحو2 بخش اول (ارتقایی)"));
        mostCurrent._btn17.setText(BA.ObjectToCharSequence(" نحو2 بخش دوم (ارتقایی)"));
        mostCurrent._btn18.setText(BA.ObjectToCharSequence(" نحو3 بخش اول (ارتقایی)"));
        mostCurrent._btn19.setText(BA.ObjectToCharSequence(" نحو3 بخش دوم (ارتقایی)"));
        mostCurrent._btn20.setText(BA.ObjectToCharSequence("  نحو 2 ابن عقیل بخش اول (ارتقایی)"));
        mostCurrent._btn21.setText(BA.ObjectToCharSequence(" نحو 2 ابن عقیل بخش دوم (ارتقایی)"));
        mostCurrent._btn22.setText(BA.ObjectToCharSequence("  نحو 3 ابن عقیل بخش اول (ارتقایی)"));
        mostCurrent._btn23.setText(BA.ObjectToCharSequence("  نحو 3 ابن عقیل بخش دوم (ارتقایی)"));
        ButtonWrapper buttonWrapper3 = mostCurrent._btn24;
        Colors colors5 = Common.Colors;
        buttonWrapper3.setColor(0);
        ButtonWrapper buttonWrapper4 = mostCurrent._btn25;
        Colors colors6 = Common.Colors;
        buttonWrapper4.setColor(0);
        mostCurrent._scrollview1.getPanel().setHeight(Common.PerYToCurrent(180.0f, mostCurrent.activityBA));
        mostCurrent._d1.setText(BA.ObjectToCharSequence("دانلود پکیج نمونه سوالات پایه دوم"));
        File file3 = Common.File;
        File file4 = Common.File;
        if (!File.Exists(File.getDirDefaultExternal(), "hawzah/2/1.pdf")) {
            return "";
        }
        File file5 = Common.File;
        File file6 = Common.File;
        if (!File.Exists(File.getDirDefaultExternal(), "hawzah/2/2.pdf")) {
            return "";
        }
        File file7 = Common.File;
        File file8 = Common.File;
        if (!File.Exists(File.getDirDefaultExternal(), "hawzah/2/3.pdf")) {
            return "";
        }
        File file9 = Common.File;
        File file10 = Common.File;
        if (!File.Exists(File.getDirDefaultExternal(), "hawzah/2/4.pdf")) {
            return "";
        }
        File file11 = Common.File;
        File file12 = Common.File;
        if (!File.Exists(File.getDirDefaultExternal(), "hawzah/2/5.pdf")) {
            return "";
        }
        File file13 = Common.File;
        File file14 = Common.File;
        if (!File.Exists(File.getDirDefaultExternal(), "hawzah/2/6.pdf")) {
            return "";
        }
        File file15 = Common.File;
        File file16 = Common.File;
        if (!File.Exists(File.getDirDefaultExternal(), "hawzah/2/7.pdf")) {
            return "";
        }
        File file17 = Common.File;
        File file18 = Common.File;
        if (!File.Exists(File.getDirDefaultExternal(), "hawzah/2/8.pdf")) {
            return "";
        }
        File file19 = Common.File;
        File file20 = Common.File;
        if (!File.Exists(File.getDirDefaultExternal(), "hawzah/2/9.pdf")) {
            return "";
        }
        File file21 = Common.File;
        File file22 = Common.File;
        if (!File.Exists(File.getDirDefaultExternal(), "hawzah/2/10.pdf")) {
            return "";
        }
        File file23 = Common.File;
        File file24 = Common.File;
        if (!File.Exists(File.getDirDefaultExternal(), "hawzah/2/11.pdf")) {
            return "";
        }
        File file25 = Common.File;
        File file26 = Common.File;
        if (!File.Exists(File.getDirDefaultExternal(), "hawzah/2/12.pdf")) {
            return "";
        }
        File file27 = Common.File;
        File file28 = Common.File;
        if (!File.Exists(File.getDirDefaultExternal(), "hawzah/2/13.pdf")) {
            return "";
        }
        File file29 = Common.File;
        File file30 = Common.File;
        if (!File.Exists(File.getDirDefaultExternal(), "hawzah/2/14.pdf")) {
            return "";
        }
        File file31 = Common.File;
        File file32 = Common.File;
        if (!File.Exists(File.getDirDefaultExternal(), "hawzah/2/15.pdf")) {
            return "";
        }
        File file33 = Common.File;
        File file34 = Common.File;
        if (!File.Exists(File.getDirDefaultExternal(), "hawzah/2/16.pdf")) {
            return "";
        }
        File file35 = Common.File;
        File file36 = Common.File;
        if (!File.Exists(File.getDirDefaultExternal(), "hawzah/2/17.pdf")) {
            return "";
        }
        File file37 = Common.File;
        File file38 = Common.File;
        if (!File.Exists(File.getDirDefaultExternal(), "hawzah/2/18.pdf")) {
            return "";
        }
        File file39 = Common.File;
        File file40 = Common.File;
        if (!File.Exists(File.getDirDefaultExternal(), "hawzah/2/19.pdf")) {
            return "";
        }
        File file41 = Common.File;
        File file42 = Common.File;
        if (!File.Exists(File.getDirDefaultExternal(), "hawzah/2/20.pdf")) {
            return "";
        }
        File file43 = Common.File;
        File file44 = Common.File;
        if (!File.Exists(File.getDirDefaultExternal(), "hawzah/2/21.pdf")) {
            return "";
        }
        File file45 = Common.File;
        File file46 = Common.File;
        if (!File.Exists(File.getDirDefaultExternal(), "hawzah/2/22.pdf")) {
            return "";
        }
        File file47 = Common.File;
        File file48 = Common.File;
        if (File.Exists(File.getDirDefaultExternal(), "hawzah/2/23.pdf")) {
            mostCurrent._d1.setEnabled(false);
            ButtonWrapper buttonWrapper5 = mostCurrent._d1;
            Colors colors7 = Common.Colors;
            buttonWrapper5.setColor(0);
            ButtonWrapper buttonWrapper6 = mostCurrent._d1;
            Colors colors8 = Common.Colors;
            buttonWrapper6.setTextColor(0);
            return "";
        }
        return "";
    }

    public static boolean _activity_keypress(int i) throws Exception {
        KeyCodes keyCodes = Common.KeyCodes;
        if (i != 4) {
            return false;
        }
        BA ba = processBA;
        nemonesoal nemonesoalVar = mostCurrent._nemonesoal;
        Common.StartActivity(ba, nemonesoal.getObject());
        mostCurrent._activity.Finish();
        return true;
    }

    public static String _activity_pause(boolean z) throws Exception {
        return "";
    }

    public static String _activity_resume() throws Exception {
        return "";
    }

    public static String _btn1_click() throws Exception {
        File file = Common.File;
        File file2 = Common.File;
        if (File.Exists(File.getDirDefaultExternal(), "hawzah/2/1.pdf")) {
            IntentWrapper intentWrapper = new IntentWrapper();
            StringBuilder sbAppend = new StringBuilder().append("file://");
            File file3 = Common.File;
            StringBuilder sb = new StringBuilder();
            File file4 = Common.File;
            intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.Combine(sb.append(File.getDirDefaultExternal()).append("/hawzah/2").toString(), "1.pdf")).toString());
            intentWrapper.SetType("application/pdf");
            intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
            Common.StartActivity(processBA, intentWrapper.getObject());
            return "";
        }
        Common.ToastMessageShow(BA.ObjectToCharSequence("فایل مورد نظر یافت نشد . ابتدا می بایست فایل را از طریق دکمه صورتی رنگ بالا دانلود نمایید"), false);
        return "";
    }

    public static String _btn10_click() throws Exception {
        File file = Common.File;
        File file2 = Common.File;
        if (File.Exists(File.getDirDefaultExternal(), "hawzah/2/10.pdf")) {
            IntentWrapper intentWrapper = new IntentWrapper();
            StringBuilder sbAppend = new StringBuilder().append("file://");
            File file3 = Common.File;
            StringBuilder sb = new StringBuilder();
            File file4 = Common.File;
            intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.Combine(sb.append(File.getDirDefaultExternal()).append("/hawzah/2").toString(), "10.pdf")).toString());
            intentWrapper.SetType("application/pdf");
            intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
            Common.StartActivity(processBA, intentWrapper.getObject());
            return "";
        }
        Common.ToastMessageShow(BA.ObjectToCharSequence("فایل مورد نظر یافت نشد . ابتدا می بایست فایل را از طریق دکمه صورتی رنگ بالا دانلود نمایید"), false);
        return "";
    }

    public static String _btn11_click() throws Exception {
        File file = Common.File;
        File file2 = Common.File;
        if (File.Exists(File.getDirDefaultExternal(), "hawzah/2/11.pdf")) {
            IntentWrapper intentWrapper = new IntentWrapper();
            StringBuilder sbAppend = new StringBuilder().append("file://");
            File file3 = Common.File;
            StringBuilder sb = new StringBuilder();
            File file4 = Common.File;
            intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.Combine(sb.append(File.getDirDefaultExternal()).append("/hawzah/2").toString(), "11.pdf")).toString());
            intentWrapper.SetType("application/pdf");
            intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
            Common.StartActivity(processBA, intentWrapper.getObject());
            return "";
        }
        Common.ToastMessageShow(BA.ObjectToCharSequence("فایل مورد نظر یافت نشد . ابتدا می بایست فایل را از طریق دکمه صورتی رنگ بالا دانلود نمایید"), false);
        return "";
    }

    public static String _btn12_click() throws Exception {
        File file = Common.File;
        File file2 = Common.File;
        if (File.Exists(File.getDirDefaultExternal(), "hawzah/2/12.pdf")) {
            IntentWrapper intentWrapper = new IntentWrapper();
            StringBuilder sbAppend = new StringBuilder().append("file://");
            File file3 = Common.File;
            StringBuilder sb = new StringBuilder();
            File file4 = Common.File;
            intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.Combine(sb.append(File.getDirDefaultExternal()).append("/hawzah/2").toString(), "12.pdf")).toString());
            intentWrapper.SetType("application/pdf");
            intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
            Common.StartActivity(processBA, intentWrapper.getObject());
            return "";
        }
        Common.ToastMessageShow(BA.ObjectToCharSequence("فایل مورد نظر یافت نشد . ابتدا می بایست فایل را از طریق دکمه صورتی رنگ بالا دانلود نمایید"), false);
        return "";
    }

    public static String _btn13_click() throws Exception {
        File file = Common.File;
        File file2 = Common.File;
        if (File.Exists(File.getDirDefaultExternal(), "hawzah/2/13.pdf")) {
            IntentWrapper intentWrapper = new IntentWrapper();
            StringBuilder sbAppend = new StringBuilder().append("file://");
            File file3 = Common.File;
            StringBuilder sb = new StringBuilder();
            File file4 = Common.File;
            intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.Combine(sb.append(File.getDirDefaultExternal()).append("/hawzah/2").toString(), "13.pdf")).toString());
            intentWrapper.SetType("application/pdf");
            intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
            Common.StartActivity(processBA, intentWrapper.getObject());
            return "";
        }
        Common.ToastMessageShow(BA.ObjectToCharSequence("فایل مورد نظر یافت نشد . ابتدا می بایست فایل را از طریق دکمه صورتی رنگ بالا دانلود نمایید"), false);
        return "";
    }

    public static String _btn14_click() throws Exception {
        File file = Common.File;
        File file2 = Common.File;
        if (File.Exists(File.getDirDefaultExternal(), "hawzah/2/14.pdf")) {
            IntentWrapper intentWrapper = new IntentWrapper();
            StringBuilder sbAppend = new StringBuilder().append("file://");
            File file3 = Common.File;
            StringBuilder sb = new StringBuilder();
            File file4 = Common.File;
            intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.Combine(sb.append(File.getDirDefaultExternal()).append("/hawzah/2").toString(), "14.pdf")).toString());
            intentWrapper.SetType("application/pdf");
            intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
            Common.StartActivity(processBA, intentWrapper.getObject());
            return "";
        }
        Common.ToastMessageShow(BA.ObjectToCharSequence("فایل مورد نظر یافت نشد . ابتدا می بایست فایل را از طریق دکمه صورتی رنگ بالا دانلود نمایید"), false);
        return "";
    }

    public static String _btn15_click() throws Exception {
        File file = Common.File;
        File file2 = Common.File;
        if (File.Exists(File.getDirDefaultExternal(), "hawzah/2/15.pdf")) {
            IntentWrapper intentWrapper = new IntentWrapper();
            StringBuilder sbAppend = new StringBuilder().append("file://");
            File file3 = Common.File;
            StringBuilder sb = new StringBuilder();
            File file4 = Common.File;
            intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.Combine(sb.append(File.getDirDefaultExternal()).append("/hawzah/2").toString(), "15.pdf")).toString());
            intentWrapper.SetType("application/pdf");
            intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
            Common.StartActivity(processBA, intentWrapper.getObject());
            return "";
        }
        Common.ToastMessageShow(BA.ObjectToCharSequence("فایل مورد نظر یافت نشد . ابتدا می بایست فایل را از طریق دکمه صورتی رنگ بالا دانلود نمایید"), false);
        return "";
    }

    public static String _btn16_click() throws Exception {
        File file = Common.File;
        File file2 = Common.File;
        if (File.Exists(File.getDirDefaultExternal(), "hawzah/2/16.pdf")) {
            IntentWrapper intentWrapper = new IntentWrapper();
            StringBuilder sbAppend = new StringBuilder().append("file://");
            File file3 = Common.File;
            StringBuilder sb = new StringBuilder();
            File file4 = Common.File;
            intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.Combine(sb.append(File.getDirDefaultExternal()).append("/hawzah/2").toString(), "16.pdf")).toString());
            intentWrapper.SetType("application/pdf");
            intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
            Common.StartActivity(processBA, intentWrapper.getObject());
            return "";
        }
        Common.ToastMessageShow(BA.ObjectToCharSequence("فایل مورد نظر یافت نشد . ابتدا می بایست فایل را از طریق دکمه صورتی رنگ بالا دانلود نمایید"), false);
        return "";
    }

    public static String _btn17_click() throws Exception {
        File file = Common.File;
        File file2 = Common.File;
        if (File.Exists(File.getDirDefaultExternal(), "hawzah/2/17.pdf")) {
            IntentWrapper intentWrapper = new IntentWrapper();
            StringBuilder sbAppend = new StringBuilder().append("file://");
            File file3 = Common.File;
            StringBuilder sb = new StringBuilder();
            File file4 = Common.File;
            intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.Combine(sb.append(File.getDirDefaultExternal()).append("/hawzah/2").toString(), "17.pdf")).toString());
            intentWrapper.SetType("application/pdf");
            intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
            Common.StartActivity(processBA, intentWrapper.getObject());
            return "";
        }
        Common.ToastMessageShow(BA.ObjectToCharSequence("فایل مورد نظر یافت نشد . ابتدا می بایست فایل را از طریق دکمه صورتی رنگ بالا دانلود نمایید"), false);
        return "";
    }

    public static String _btn18_click() throws Exception {
        File file = Common.File;
        File file2 = Common.File;
        if (File.Exists(File.getDirDefaultExternal(), "hawzah/2/18.pdf")) {
            IntentWrapper intentWrapper = new IntentWrapper();
            StringBuilder sbAppend = new StringBuilder().append("file://");
            File file3 = Common.File;
            StringBuilder sb = new StringBuilder();
            File file4 = Common.File;
            intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.Combine(sb.append(File.getDirDefaultExternal()).append("/hawzah/2").toString(), "18.pdf")).toString());
            intentWrapper.SetType("application/pdf");
            intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
            Common.StartActivity(processBA, intentWrapper.getObject());
            return "";
        }
        Common.ToastMessageShow(BA.ObjectToCharSequence("فایل مورد نظر یافت نشد . ابتدا می بایست فایل را از طریق دکمه صورتی رنگ بالا دانلود نمایید"), false);
        return "";
    }

    public static String _btn19_click() throws Exception {
        File file = Common.File;
        File file2 = Common.File;
        if (File.Exists(File.getDirDefaultExternal(), "hawzah/2/19.pdf")) {
            IntentWrapper intentWrapper = new IntentWrapper();
            StringBuilder sbAppend = new StringBuilder().append("file://");
            File file3 = Common.File;
            StringBuilder sb = new StringBuilder();
            File file4 = Common.File;
            intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.Combine(sb.append(File.getDirDefaultExternal()).append("/hawzah/2").toString(), "19.pdf")).toString());
            intentWrapper.SetType("application/pdf");
            intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
            Common.StartActivity(processBA, intentWrapper.getObject());
            return "";
        }
        Common.ToastMessageShow(BA.ObjectToCharSequence("فایل مورد نظر یافت نشد . ابتدا می بایست فایل را از طریق دکمه صورتی رنگ بالا دانلود نمایید"), false);
        return "";
    }

    public static String _btn2_click() throws Exception {
        File file = Common.File;
        File file2 = Common.File;
        if (File.Exists(File.getDirDefaultExternal(), "hawzah/2/2.pdf")) {
            IntentWrapper intentWrapper = new IntentWrapper();
            StringBuilder sbAppend = new StringBuilder().append("file://");
            File file3 = Common.File;
            StringBuilder sb = new StringBuilder();
            File file4 = Common.File;
            intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.Combine(sb.append(File.getDirDefaultExternal()).append("/hawzah/2").toString(), "2.pdf")).toString());
            intentWrapper.SetType("application/pdf");
            intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
            Common.StartActivity(processBA, intentWrapper.getObject());
            return "";
        }
        Common.ToastMessageShow(BA.ObjectToCharSequence("فایل مورد نظر یافت نشد . ابتدا می بایست فایل را از طریق دکمه صورتی رنگ بالا دانلود نمایید"), false);
        return "";
    }

    public static String _btn20_click() throws Exception {
        File file = Common.File;
        File file2 = Common.File;
        if (File.Exists(File.getDirDefaultExternal(), "hawzah/2/20.pdf")) {
            IntentWrapper intentWrapper = new IntentWrapper();
            StringBuilder sbAppend = new StringBuilder().append("file://");
            File file3 = Common.File;
            StringBuilder sb = new StringBuilder();
            File file4 = Common.File;
            intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.Combine(sb.append(File.getDirDefaultExternal()).append("/hawzah/2").toString(), "20.pdf")).toString());
            intentWrapper.SetType("application/pdf");
            intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
            Common.StartActivity(processBA, intentWrapper.getObject());
            return "";
        }
        Common.ToastMessageShow(BA.ObjectToCharSequence("فایل مورد نظر یافت نشد . ابتدا می بایست فایل را از طریق دکمه صورتی رنگ بالا دانلود نمایید"), false);
        return "";
    }

    public static String _btn21_click() throws Exception {
        File file = Common.File;
        File file2 = Common.File;
        if (File.Exists(File.getDirDefaultExternal(), "hawzah/2/21.pdf")) {
            IntentWrapper intentWrapper = new IntentWrapper();
            StringBuilder sbAppend = new StringBuilder().append("file://");
            File file3 = Common.File;
            StringBuilder sb = new StringBuilder();
            File file4 = Common.File;
            intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.Combine(sb.append(File.getDirDefaultExternal()).append("/hawzah/2").toString(), "21.pdf")).toString());
            intentWrapper.SetType("application/pdf");
            intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
            Common.StartActivity(processBA, intentWrapper.getObject());
            return "";
        }
        Common.ToastMessageShow(BA.ObjectToCharSequence("فایل مورد نظر یافت نشد . ابتدا می بایست فایل را از طریق دکمه صورتی رنگ بالا دانلود نمایید"), false);
        return "";
    }

    public static String _btn22_click() throws Exception {
        File file = Common.File;
        File file2 = Common.File;
        if (File.Exists(File.getDirDefaultExternal(), "hawzah/2/22.pdf")) {
            IntentWrapper intentWrapper = new IntentWrapper();
            StringBuilder sbAppend = new StringBuilder().append("file://");
            File file3 = Common.File;
            StringBuilder sb = new StringBuilder();
            File file4 = Common.File;
            intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.Combine(sb.append(File.getDirDefaultExternal()).append("/hawzah/2").toString(), "22.pdf")).toString());
            intentWrapper.SetType("application/pdf");
            intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
            Common.StartActivity(processBA, intentWrapper.getObject());
            return "";
        }
        Common.ToastMessageShow(BA.ObjectToCharSequence("فایل مورد نظر یافت نشد . ابتدا می بایست فایل را از طریق دکمه صورتی رنگ بالا دانلود نمایید"), false);
        return "";
    }

    public static String _btn23_click() throws Exception {
        File file = Common.File;
        File file2 = Common.File;
        if (File.Exists(File.getDirDefaultExternal(), "hawzah/2/23.pdf")) {
            IntentWrapper intentWrapper = new IntentWrapper();
            StringBuilder sbAppend = new StringBuilder().append("file://");
            File file3 = Common.File;
            StringBuilder sb = new StringBuilder();
            File file4 = Common.File;
            intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.Combine(sb.append(File.getDirDefaultExternal()).append("/hawzah/2").toString(), "23.pdf")).toString());
            intentWrapper.SetType("application/pdf");
            intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
            Common.StartActivity(processBA, intentWrapper.getObject());
            return "";
        }
        Common.ToastMessageShow(BA.ObjectToCharSequence("فایل مورد نظر یافت نشد . ابتدا می بایست فایل را از طریق دکمه صورتی رنگ بالا دانلود نمایید"), false);
        return "";
    }

    public static String _btn3_click() throws Exception {
        File file = Common.File;
        File file2 = Common.File;
        if (File.Exists(File.getDirDefaultExternal(), "hawzah/2/3.pdf")) {
            IntentWrapper intentWrapper = new IntentWrapper();
            StringBuilder sbAppend = new StringBuilder().append("file://");
            File file3 = Common.File;
            StringBuilder sb = new StringBuilder();
            File file4 = Common.File;
            intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.Combine(sb.append(File.getDirDefaultExternal()).append("/hawzah/2").toString(), "3.pdf")).toString());
            intentWrapper.SetType("application/pdf");
            intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
            Common.StartActivity(processBA, intentWrapper.getObject());
            return "";
        }
        Common.ToastMessageShow(BA.ObjectToCharSequence("فایل مورد نظر یافت نشد . ابتدا می بایست فایل را از طریق دکمه صورتی رنگ بالا دانلود نمایید"), false);
        return "";
    }

    public static String _btn4_click() throws Exception {
        File file = Common.File;
        File file2 = Common.File;
        if (File.Exists(File.getDirDefaultExternal(), "hawzah/2/4.pdf")) {
            IntentWrapper intentWrapper = new IntentWrapper();
            StringBuilder sbAppend = new StringBuilder().append("file://");
            File file3 = Common.File;
            StringBuilder sb = new StringBuilder();
            File file4 = Common.File;
            intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.Combine(sb.append(File.getDirDefaultExternal()).append("/hawzah/2").toString(), "4.pdf")).toString());
            intentWrapper.SetType("application/pdf");
            intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
            Common.StartActivity(processBA, intentWrapper.getObject());
            return "";
        }
        Common.ToastMessageShow(BA.ObjectToCharSequence("فایل مورد نظر یافت نشد . ابتدا می بایست فایل را از طریق دکمه صورتی رنگ بالا دانلود نمایید"), false);
        return "";
    }

    public static String _btn5_click() throws Exception {
        File file = Common.File;
        File file2 = Common.File;
        if (File.Exists(File.getDirDefaultExternal(), "hawzah/2/5.pdf")) {
            IntentWrapper intentWrapper = new IntentWrapper();
            StringBuilder sbAppend = new StringBuilder().append("file://");
            File file3 = Common.File;
            StringBuilder sb = new StringBuilder();
            File file4 = Common.File;
            intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.Combine(sb.append(File.getDirDefaultExternal()).append("/hawzah/2").toString(), "5.pdf")).toString());
            intentWrapper.SetType("application/pdf");
            intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
            Common.StartActivity(processBA, intentWrapper.getObject());
            return "";
        }
        Common.ToastMessageShow(BA.ObjectToCharSequence("فایل مورد نظر یافت نشد . ابتدا می بایست فایل را از طریق دکمه صورتی رنگ بالا دانلود نمایید"), false);
        return "";
    }

    public static String _btn6_click() throws Exception {
        File file = Common.File;
        File file2 = Common.File;
        if (File.Exists(File.getDirDefaultExternal(), "hawzah/2/6.pdf")) {
            IntentWrapper intentWrapper = new IntentWrapper();
            StringBuilder sbAppend = new StringBuilder().append("file://");
            File file3 = Common.File;
            StringBuilder sb = new StringBuilder();
            File file4 = Common.File;
            intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.Combine(sb.append(File.getDirDefaultExternal()).append("/hawzah/2").toString(), "6.pdf")).toString());
            intentWrapper.SetType("application/pdf");
            intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
            Common.StartActivity(processBA, intentWrapper.getObject());
            return "";
        }
        Common.ToastMessageShow(BA.ObjectToCharSequence("فایل مورد نظر یافت نشد . ابتدا می بایست فایل را از طریق دکمه صورتی رنگ بالا دانلود نمایید"), false);
        return "";
    }

    public static String _btn7_click() throws Exception {
        File file = Common.File;
        File file2 = Common.File;
        if (File.Exists(File.getDirDefaultExternal(), "hawzah/2/7.pdf")) {
            IntentWrapper intentWrapper = new IntentWrapper();
            StringBuilder sbAppend = new StringBuilder().append("file://");
            File file3 = Common.File;
            StringBuilder sb = new StringBuilder();
            File file4 = Common.File;
            intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.Combine(sb.append(File.getDirDefaultExternal()).append("/hawzah/2").toString(), "7.pdf")).toString());
            intentWrapper.SetType("application/pdf");
            intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
            Common.StartActivity(processBA, intentWrapper.getObject());
            return "";
        }
        Common.ToastMessageShow(BA.ObjectToCharSequence("فایل مورد نظر یافت نشد . ابتدا می بایست فایل را از طریق دکمه صورتی رنگ بالا دانلود نمایید"), false);
        return "";
    }

    public static String _btn8_click() throws Exception {
        File file = Common.File;
        File file2 = Common.File;
        if (File.Exists(File.getDirDefaultExternal(), "hawzah/2/8.pdf")) {
            IntentWrapper intentWrapper = new IntentWrapper();
            StringBuilder sbAppend = new StringBuilder().append("file://");
            File file3 = Common.File;
            StringBuilder sb = new StringBuilder();
            File file4 = Common.File;
            intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.Combine(sb.append(File.getDirDefaultExternal()).append("/hawzah/2").toString(), "8.pdf")).toString());
            intentWrapper.SetType("application/pdf");
            intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
            Common.StartActivity(processBA, intentWrapper.getObject());
            return "";
        }
        Common.ToastMessageShow(BA.ObjectToCharSequence("فایل مورد نظر یافت نشد . ابتدا می بایست فایل را از طریق دکمه صورتی رنگ بالا دانلود نمایید"), false);
        return "";
    }

    public static String _btn9_click() throws Exception {
        File file = Common.File;
        File file2 = Common.File;
        if (File.Exists(File.getDirDefaultExternal(), "hawzah/2/9.pdf")) {
            IntentWrapper intentWrapper = new IntentWrapper();
            StringBuilder sbAppend = new StringBuilder().append("file://");
            File file3 = Common.File;
            StringBuilder sb = new StringBuilder();
            File file4 = Common.File;
            intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.Combine(sb.append(File.getDirDefaultExternal()).append("/hawzah/2").toString(), "9.pdf")).toString());
            intentWrapper.SetType("application/pdf");
            intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
            Common.StartActivity(processBA, intentWrapper.getObject());
            return "";
        }
        Common.ToastMessageShow(BA.ObjectToCharSequence("فایل مورد نظر یافت نشد . ابتدا می بایست فایل را از طریق دکمه صورتی رنگ بالا دانلود نمایید"), false);
        return "";
    }

    public static String _button1_click() throws Exception {
        Common.ExitApplication();
        return "";
    }

    public static String _button2_click() throws Exception {
        mostCurrent._sm.ShowMenu();
        return "";
    }

    public static String _d1_click() throws Exception {
        CharSequence charSequenceObjectToCharSequence = BA.ObjectToCharSequence("در صورت اطمینان از دانلود پکیج نمونه سوالات ، گزینه دانلود را انتخاب نمایید");
        CharSequence charSequenceObjectToCharSequence2 = BA.ObjectToCharSequence(" ");
        File file = Common.File;
        int iMsgbox2 = Common.Msgbox2(charSequenceObjectToCharSequence, charSequenceObjectToCharSequence2, "دانلود", "لغو", "", Common.LoadBitmap(File.getDirAssets(), "msgboxd.png").getObject(), mostCurrent.activityBA);
        DialogResponse dialogResponse = Common.DialogResponse;
        if (iMsgbox2 == -1) {
            Common.ProgressDialogShow2(mostCurrent.activityBA, BA.ObjectToCharSequence("در حال دانلود - لطفا کمی منتظر بمانید ...( به منظور اینکه در فرآیند دانلود خطایی رخ ندهد لطفا تا پایان دانلود بانک نمونه سوال از برنامه خارج نشوید )"), false);
            mostCurrent._joz1._download("http://ftp.ismc.ir/amoozesh/Question_Bank/Emtehanat/1395/Khordad95/p2/%D9%82%D8%B1%D8%A2%D9%862.pdf");
            mostCurrent._joz2._download("http://ftp.ismc.ir/amoozesh/Question_Bank/Emtehanat/1395/Khordad95/p2/%D8%AA%D8%A7%D8%B1%DB%8C%D8%AE2.pdf");
            mostCurrent._joz3._download("http://ftp.ismc.ir/amoozesh/Question_Bank/Emtehanat/1395/Khordad95/p2/%D9%85%D9%86%D8%B7%D9%822.pdf");
            mostCurrent._joz4._download("http://ftp.ismc.ir/amoozesh/Question_Bank/Emtehanat/1395/Khordad95/p2/%D9%85%D9%86%D8%B7%D9%823.pdf");
            mostCurrent._joz5._download("http://ftp.ismc.ir/amoozesh/Question_Bank/Emtehanat/1395/Khordad95/p2/%D9%86%D8%AD%D9%882%20%D8%A7%D8%A8%D9%86%20%D8%B9%D9%82%DB%8C%D9%84.pdf");
            mostCurrent._joz6._download("http://ftp.ismc.ir/amoozesh/Question_Bank/Emtehanat/1395/Khordad95/p2/%D9%86%D8%AD%D9%882%20%D8%B3%DB%8C%D9%88%D8%B7%DB%8C.pdf");
            mostCurrent._joz7._download("http://ftp.ismc.ir/amoozesh/Question_Bank/Emtehanat/1395/Khordad95/p2/%D9%86%D8%AD%D9%883%20%D8%A7%D8%A8%D9%86%20%D8%B9%D9%82%DB%8C%D9%84.pdf");
            mostCurrent._joz8._download("http://ftp.ismc.ir/amoozesh/Question_Bank/Emtehanat/1395/Khordad95/p2/%D9%86%D8%AD%D9%883%20%D8%B3%DB%8C%D9%88%D8%B7%DB%8C.pdf");
            mostCurrent._joz9._download("http://ftp.ismc.ir/amoozesh/Question_Bank/Emtehanat/1395/Mordad95/Erteghaei/p2/%D8%A7%D8%AE%D9%84%D8%A7%D9%822.pdf");
            mostCurrent._joz10._download("http://ftp.ismc.ir/amoozesh/Question_Bank/Emtehanat/1395/Mordad95/Erteghaei/p2/%D9%82%D8%B1%D8%A2%D9%862.pdf");
            mostCurrent._joz11._download("http://ftp.ismc.ir/amoozesh/Question_Bank/Emtehanat/1395/Mordad95/Erteghaei/p2/%D8%AA%D8%A7%D8%B1%DB%8C%D8%AE2.pdf");
            mostCurrent._joz12._download("http://ftp.ismc.ir/amoozesh/Question_Bank/Emtehanat/1395/Mordad95/Erteghaei/p2/%D8%B9%D9%82%D8%A7%DB%8C%D8%AF2.pdf");
            mostCurrent._joz13._download("http://ftp.ismc.ir/amoozesh/Question_Bank/Emtehanat/1395/Mordad95/Erteghaei/p2/%D9%85%D9%86%D8%B7%D9%823.pdf");
            mostCurrent._joz14._download("http://ftp.ismc.ir/amoozesh/Question_Bank/Emtehanat/1395/Mordad95/Erteghaei/p2/%D9%85%D9%86%D8%B7%D9%82%202%20%D8%A8%201.pdf");
            mostCurrent._joz15._download("http://ftp.ismc.ir/amoozesh/Question_Bank/Emtehanat/1395/Mordad95/Erteghaei/p2/%D9%85%D9%86%D8%B7%D9%822%20%D8%A8%202.pdf");
            mostCurrent._joz16._download("http://ftp.ismc.ir/amoozesh/Question_Bank/Emtehanat/1395/Mordad95/Erteghaei/p2/%D9%86%D8%AD%D9%882%20%D8%A8%201.pdf");
            mostCurrent._joz17._download("http://ftp.ismc.ir/amoozesh/Question_Bank/Emtehanat/1395/Mordad95/Erteghaei/p2/%D9%86%D8%AD%D9%882%D8%A82.pdf");
            mostCurrent._joz18._download("http://ftp.ismc.ir/amoozesh/Question_Bank/Emtehanat/1395/Mordad95/Erteghaei/p2/%D9%86%D8%AD%D9%883%20%D8%A8%201.pdf");
            mostCurrent._joz19._download("http://ftp.ismc.ir/amoozesh/Question_Bank/Emtehanat/1395/Mordad95/Erteghaei/p2/%D9%86%D8%AD%D9%88%203%20%D8%A8%202.pdf");
            mostCurrent._joz20._download("http://ftp.ismc.ir/amoozesh/Question_Bank/Emtehanat/1395/Mordad95/Erteghaei/p2/%D9%86%D8%AD%D9%882%20%D8%A8%201%20%D8%A7%D8%A8%D9%86%20%D8%B9%D9%82%DB%8C%D9%84.pdf");
            mostCurrent._joz21._download("http://ftp.ismc.ir/amoozesh/Question_Bank/Emtehanat/1395/Mordad95/Erteghaei/p2/%D9%86%D8%AD%D9%882%20%D8%A82%20%D8%A7%D8%A8%D9%86%20%D8%B9%D9%82%DB%8C%D9%84.pdf");
            mostCurrent._joz22._download("http://ftp.ismc.ir/amoozesh/Question_Bank/Emtehanat/1395/Mordad95/Erteghaei/p2/%D9%86%D8%AD%D9%883%20%D8%A8%201%20%D8%A7%D8%A8%D9%86%20%D8%B9%D9%82%DB%8C%D9%84.pdf");
            mostCurrent._joz23._download("http://ftp.ismc.ir/amoozesh/Question_Bank/Emtehanat/1395/Mordad95/Erteghaei/p2/%D9%86%D8%AD%D9%883%20%D8%A8%202%20%D8%A7%D8%A8%D9%86%20%D8%B9%D9%82%DB%8C%D9%84.pdf");
            return "";
        }
        return "";
    }

    public static String _globals() throws Exception {
        mostCurrent._button1 = new ButtonWrapper();
        mostCurrent._button2 = new ButtonWrapper();
        mostCurrent._p = new Phone.PhoneIntents();
        mostCurrent._sm = new SlidingMenuWrapper();
        mostCurrent._d = new doubletaptoclose();
        mostCurrent._send = new Phone.Email();
        mostCurrent._scrollview1 = new ScrollViewWrapper();
        mostCurrent._btn1 = new ButtonWrapper();
        mostCurrent._btn2 = new ButtonWrapper();
        mostCurrent._btn3 = new ButtonWrapper();
        mostCurrent._btn4 = new ButtonWrapper();
        mostCurrent._btn5 = new ButtonWrapper();
        mostCurrent._btn6 = new ButtonWrapper();
        mostCurrent._btn7 = new ButtonWrapper();
        mostCurrent._btn8 = new ButtonWrapper();
        mostCurrent._btn9 = new ButtonWrapper();
        mostCurrent._btn10 = new ButtonWrapper();
        mostCurrent._btn11 = new ButtonWrapper();
        mostCurrent._btn12 = new ButtonWrapper();
        mostCurrent._btn13 = new ButtonWrapper();
        mostCurrent._btn14 = new ButtonWrapper();
        mostCurrent._btn15 = new ButtonWrapper();
        mostCurrent._btn16 = new ButtonWrapper();
        mostCurrent._btn17 = new ButtonWrapper();
        mostCurrent._btn18 = new ButtonWrapper();
        mostCurrent._btn19 = new ButtonWrapper();
        mostCurrent._btn20 = new ButtonWrapper();
        mostCurrent._d1 = new ButtonWrapper();
        mostCurrent._joz1 = new httpjob();
        mostCurrent._joz2 = new httpjob();
        mostCurrent._joz3 = new httpjob();
        mostCurrent._joz4 = new httpjob();
        mostCurrent._joz5 = new httpjob();
        mostCurrent._joz6 = new httpjob();
        mostCurrent._joz7 = new httpjob();
        mostCurrent._joz8 = new httpjob();
        mostCurrent._joz9 = new httpjob();
        mostCurrent._joz10 = new httpjob();
        mostCurrent._joz11 = new httpjob();
        mostCurrent._joz12 = new httpjob();
        mostCurrent._joz13 = new httpjob();
        mostCurrent._joz14 = new httpjob();
        mostCurrent._joz15 = new httpjob();
        mostCurrent._joz16 = new httpjob();
        mostCurrent._joz17 = new httpjob();
        mostCurrent._joz18 = new httpjob();
        mostCurrent._joz19 = new httpjob();
        mostCurrent._joz20 = new httpjob();
        mostCurrent._joz21 = new httpjob();
        mostCurrent._joz22 = new httpjob();
        mostCurrent._joz23 = new httpjob();
        mostCurrent._joz24 = new httpjob();
        mostCurrent._joz25 = new httpjob();
        mostCurrent._btn21 = new ButtonWrapper();
        mostCurrent._btn22 = new ButtonWrapper();
        mostCurrent._btn23 = new ButtonWrapper();
        mostCurrent._btn24 = new ButtonWrapper();
        mostCurrent._btn25 = new ButtonWrapper();
        return "";
    }

    public static String _jobdone(httpjob httpjobVar) throws Exception {
        if (mostCurrent._joz1._success) {
            new File.OutputStreamWrapper();
            File file = Common.File;
            File file2 = Common.File;
            File.OutputStreamWrapper outputStreamWrapperOpenOutput = File.OpenOutput(File.getDirDefaultExternal(), "hawzah/2/1.pdf", false);
            File file3 = Common.File;
            File.Copy2(mostCurrent._joz1._getinputstream().getObject(), outputStreamWrapperOpenOutput.getObject());
            outputStreamWrapperOpenOutput.Close();
            if (mostCurrent._joz2._success) {
                new File.OutputStreamWrapper();
                File file4 = Common.File;
                File file5 = Common.File;
                File.OutputStreamWrapper outputStreamWrapperOpenOutput2 = File.OpenOutput(File.getDirDefaultExternal(), "hawzah/2/2.pdf", false);
                File file6 = Common.File;
                File.Copy2(mostCurrent._joz2._getinputstream().getObject(), outputStreamWrapperOpenOutput2.getObject());
                outputStreamWrapperOpenOutput2.Close();
                if (mostCurrent._joz3._success) {
                    new File.OutputStreamWrapper();
                    File file7 = Common.File;
                    File file8 = Common.File;
                    File.OutputStreamWrapper outputStreamWrapperOpenOutput3 = File.OpenOutput(File.getDirDefaultExternal(), "hawzah/2/3.pdf", false);
                    File file9 = Common.File;
                    File.Copy2(mostCurrent._joz3._getinputstream().getObject(), outputStreamWrapperOpenOutput3.getObject());
                    outputStreamWrapperOpenOutput3.Close();
                    if (mostCurrent._joz4._success) {
                        new File.OutputStreamWrapper();
                        File file10 = Common.File;
                        File file11 = Common.File;
                        File.OutputStreamWrapper outputStreamWrapperOpenOutput4 = File.OpenOutput(File.getDirDefaultExternal(), "hawzah/2/4.pdf", false);
                        File file12 = Common.File;
                        File.Copy2(mostCurrent._joz4._getinputstream().getObject(), outputStreamWrapperOpenOutput4.getObject());
                        outputStreamWrapperOpenOutput4.Close();
                        if (mostCurrent._joz5._success) {
                            new File.OutputStreamWrapper();
                            File file13 = Common.File;
                            File file14 = Common.File;
                            File.OutputStreamWrapper outputStreamWrapperOpenOutput5 = File.OpenOutput(File.getDirDefaultExternal(), "hawzah/2/5.pdf", false);
                            File file15 = Common.File;
                            File.Copy2(mostCurrent._joz5._getinputstream().getObject(), outputStreamWrapperOpenOutput5.getObject());
                            outputStreamWrapperOpenOutput5.Close();
                            if (mostCurrent._joz6._success) {
                                new File.OutputStreamWrapper();
                                File file16 = Common.File;
                                File file17 = Common.File;
                                File.OutputStreamWrapper outputStreamWrapperOpenOutput6 = File.OpenOutput(File.getDirDefaultExternal(), "hawzah/2/6.pdf", false);
                                File file18 = Common.File;
                                File.Copy2(mostCurrent._joz6._getinputstream().getObject(), outputStreamWrapperOpenOutput6.getObject());
                                outputStreamWrapperOpenOutput6.Close();
                                if (mostCurrent._joz7._success) {
                                    new File.OutputStreamWrapper();
                                    File file19 = Common.File;
                                    File file20 = Common.File;
                                    File.OutputStreamWrapper outputStreamWrapperOpenOutput7 = File.OpenOutput(File.getDirDefaultExternal(), "hawzah/2/7.pdf", false);
                                    File file21 = Common.File;
                                    File.Copy2(mostCurrent._joz7._getinputstream().getObject(), outputStreamWrapperOpenOutput7.getObject());
                                    outputStreamWrapperOpenOutput7.Close();
                                    if (mostCurrent._joz8._success) {
                                        new File.OutputStreamWrapper();
                                        File file22 = Common.File;
                                        File file23 = Common.File;
                                        File.OutputStreamWrapper outputStreamWrapperOpenOutput8 = File.OpenOutput(File.getDirDefaultExternal(), "hawzah/2/8.pdf", false);
                                        File file24 = Common.File;
                                        File.Copy2(mostCurrent._joz8._getinputstream().getObject(), outputStreamWrapperOpenOutput8.getObject());
                                        outputStreamWrapperOpenOutput8.Close();
                                        if (mostCurrent._joz9._success) {
                                            new File.OutputStreamWrapper();
                                            File file25 = Common.File;
                                            File file26 = Common.File;
                                            File.OutputStreamWrapper outputStreamWrapperOpenOutput9 = File.OpenOutput(File.getDirDefaultExternal(), "hawzah/2/9.pdf", false);
                                            File file27 = Common.File;
                                            File.Copy2(mostCurrent._joz9._getinputstream().getObject(), outputStreamWrapperOpenOutput9.getObject());
                                            outputStreamWrapperOpenOutput9.Close();
                                            if (mostCurrent._joz10._success) {
                                                new File.OutputStreamWrapper();
                                                File file28 = Common.File;
                                                File file29 = Common.File;
                                                File.OutputStreamWrapper outputStreamWrapperOpenOutput10 = File.OpenOutput(File.getDirDefaultExternal(), "hawzah/2/10.pdf", false);
                                                File file30 = Common.File;
                                                File.Copy2(mostCurrent._joz10._getinputstream().getObject(), outputStreamWrapperOpenOutput10.getObject());
                                                outputStreamWrapperOpenOutput10.Close();
                                                if (mostCurrent._joz11._success) {
                                                    new File.OutputStreamWrapper();
                                                    File file31 = Common.File;
                                                    File file32 = Common.File;
                                                    File.OutputStreamWrapper outputStreamWrapperOpenOutput11 = File.OpenOutput(File.getDirDefaultExternal(), "hawzah/2/11.pdf", false);
                                                    File file33 = Common.File;
                                                    File.Copy2(mostCurrent._joz11._getinputstream().getObject(), outputStreamWrapperOpenOutput11.getObject());
                                                    outputStreamWrapperOpenOutput11.Close();
                                                    if (mostCurrent._joz12._success) {
                                                        new File.OutputStreamWrapper();
                                                        File file34 = Common.File;
                                                        File file35 = Common.File;
                                                        File.OutputStreamWrapper outputStreamWrapperOpenOutput12 = File.OpenOutput(File.getDirDefaultExternal(), "hawzah/2/12.pdf", false);
                                                        File file36 = Common.File;
                                                        File.Copy2(mostCurrent._joz12._getinputstream().getObject(), outputStreamWrapperOpenOutput12.getObject());
                                                        outputStreamWrapperOpenOutput12.Close();
                                                        if (mostCurrent._joz13._success) {
                                                            new File.OutputStreamWrapper();
                                                            File file37 = Common.File;
                                                            File file38 = Common.File;
                                                            File.OutputStreamWrapper outputStreamWrapperOpenOutput13 = File.OpenOutput(File.getDirDefaultExternal(), "hawzah/2/13.pdf", false);
                                                            File file39 = Common.File;
                                                            File.Copy2(mostCurrent._joz13._getinputstream().getObject(), outputStreamWrapperOpenOutput13.getObject());
                                                            outputStreamWrapperOpenOutput13.Close();
                                                            if (mostCurrent._joz14._success) {
                                                                new File.OutputStreamWrapper();
                                                                File file40 = Common.File;
                                                                File file41 = Common.File;
                                                                File.OutputStreamWrapper outputStreamWrapperOpenOutput14 = File.OpenOutput(File.getDirDefaultExternal(), "hawzah/2/14.pdf", false);
                                                                File file42 = Common.File;
                                                                File.Copy2(mostCurrent._joz14._getinputstream().getObject(), outputStreamWrapperOpenOutput14.getObject());
                                                                outputStreamWrapperOpenOutput14.Close();
                                                                if (mostCurrent._joz15._success) {
                                                                    new File.OutputStreamWrapper();
                                                                    File file43 = Common.File;
                                                                    File file44 = Common.File;
                                                                    File.OutputStreamWrapper outputStreamWrapperOpenOutput15 = File.OpenOutput(File.getDirDefaultExternal(), "hawzah/2/15.pdf", false);
                                                                    File file45 = Common.File;
                                                                    File.Copy2(mostCurrent._joz15._getinputstream().getObject(), outputStreamWrapperOpenOutput15.getObject());
                                                                    outputStreamWrapperOpenOutput15.Close();
                                                                    if (mostCurrent._joz16._success) {
                                                                        new File.OutputStreamWrapper();
                                                                        File file46 = Common.File;
                                                                        File file47 = Common.File;
                                                                        File.OutputStreamWrapper outputStreamWrapperOpenOutput16 = File.OpenOutput(File.getDirDefaultExternal(), "hawzah/2/16.pdf", false);
                                                                        File file48 = Common.File;
                                                                        File.Copy2(mostCurrent._joz16._getinputstream().getObject(), outputStreamWrapperOpenOutput16.getObject());
                                                                        outputStreamWrapperOpenOutput16.Close();
                                                                        if (mostCurrent._joz17._success) {
                                                                            new File.OutputStreamWrapper();
                                                                            File file49 = Common.File;
                                                                            File file50 = Common.File;
                                                                            File.OutputStreamWrapper outputStreamWrapperOpenOutput17 = File.OpenOutput(File.getDirDefaultExternal(), "hawzah/2/17.pdf", false);
                                                                            File file51 = Common.File;
                                                                            File.Copy2(mostCurrent._joz17._getinputstream().getObject(), outputStreamWrapperOpenOutput17.getObject());
                                                                            outputStreamWrapperOpenOutput17.Close();
                                                                            if (mostCurrent._joz18._success) {
                                                                                new File.OutputStreamWrapper();
                                                                                File file52 = Common.File;
                                                                                File file53 = Common.File;
                                                                                File.OutputStreamWrapper outputStreamWrapperOpenOutput18 = File.OpenOutput(File.getDirDefaultExternal(), "hawzah/2/18.pdf", false);
                                                                                File file54 = Common.File;
                                                                                File.Copy2(mostCurrent._joz18._getinputstream().getObject(), outputStreamWrapperOpenOutput18.getObject());
                                                                                outputStreamWrapperOpenOutput18.Close();
                                                                                if (mostCurrent._joz19._success) {
                                                                                    new File.OutputStreamWrapper();
                                                                                    File file55 = Common.File;
                                                                                    File file56 = Common.File;
                                                                                    File.OutputStreamWrapper outputStreamWrapperOpenOutput19 = File.OpenOutput(File.getDirDefaultExternal(), "hawzah/2/19.pdf", false);
                                                                                    File file57 = Common.File;
                                                                                    File.Copy2(mostCurrent._joz19._getinputstream().getObject(), outputStreamWrapperOpenOutput19.getObject());
                                                                                    outputStreamWrapperOpenOutput19.Close();
                                                                                    if (mostCurrent._joz20._success) {
                                                                                        new File.OutputStreamWrapper();
                                                                                        File file58 = Common.File;
                                                                                        File file59 = Common.File;
                                                                                        File.OutputStreamWrapper outputStreamWrapperOpenOutput20 = File.OpenOutput(File.getDirDefaultExternal(), "hawzah/2/20.pdf", false);
                                                                                        File file60 = Common.File;
                                                                                        File.Copy2(mostCurrent._joz20._getinputstream().getObject(), outputStreamWrapperOpenOutput20.getObject());
                                                                                        outputStreamWrapperOpenOutput20.Close();
                                                                                        if (mostCurrent._joz21._success) {
                                                                                            new File.OutputStreamWrapper();
                                                                                            File file61 = Common.File;
                                                                                            File file62 = Common.File;
                                                                                            File.OutputStreamWrapper outputStreamWrapperOpenOutput21 = File.OpenOutput(File.getDirDefaultExternal(), "hawzah/2/21.pdf", false);
                                                                                            File file63 = Common.File;
                                                                                            File.Copy2(mostCurrent._joz21._getinputstream().getObject(), outputStreamWrapperOpenOutput21.getObject());
                                                                                            outputStreamWrapperOpenOutput21.Close();
                                                                                            if (mostCurrent._joz22._success) {
                                                                                                new File.OutputStreamWrapper();
                                                                                                File file64 = Common.File;
                                                                                                File file65 = Common.File;
                                                                                                File.OutputStreamWrapper outputStreamWrapperOpenOutput22 = File.OpenOutput(File.getDirDefaultExternal(), "hawzah/2/22.pdf", false);
                                                                                                File file66 = Common.File;
                                                                                                File.Copy2(mostCurrent._joz22._getinputstream().getObject(), outputStreamWrapperOpenOutput22.getObject());
                                                                                                outputStreamWrapperOpenOutput22.Close();
                                                                                                if (mostCurrent._joz23._success) {
                                                                                                    Common.ProgressDialogHide();
                                                                                                    Common.ToastMessageShow(BA.ObjectToCharSequence("دانلود با موفقیت انجام شد !"), false);
                                                                                                    new File.OutputStreamWrapper();
                                                                                                    File file67 = Common.File;
                                                                                                    File file68 = Common.File;
                                                                                                    File.OutputStreamWrapper outputStreamWrapperOpenOutput23 = File.OpenOutput(File.getDirDefaultExternal(), "hawzah/2/23.pdf", false);
                                                                                                    File file69 = Common.File;
                                                                                                    File.Copy2(mostCurrent._joz23._getinputstream().getObject(), outputStreamWrapperOpenOutput23.getObject());
                                                                                                    outputStreamWrapperOpenOutput23.Close();
                                                                                                    mostCurrent._joz1._release();
                                                                                                    mostCurrent._joz2._release();
                                                                                                    mostCurrent._joz3._release();
                                                                                                    mostCurrent._joz4._release();
                                                                                                    mostCurrent._joz5._release();
                                                                                                    mostCurrent._joz6._release();
                                                                                                    mostCurrent._joz7._release();
                                                                                                    mostCurrent._joz8._release();
                                                                                                    mostCurrent._joz9._release();
                                                                                                    mostCurrent._joz10._release();
                                                                                                    mostCurrent._joz11._release();
                                                                                                    mostCurrent._joz12._release();
                                                                                                    mostCurrent._joz13._release();
                                                                                                    mostCurrent._joz14._release();
                                                                                                    mostCurrent._joz15._release();
                                                                                                    mostCurrent._joz16._release();
                                                                                                    mostCurrent._joz17._release();
                                                                                                    mostCurrent._joz18._release();
                                                                                                    mostCurrent._joz19._release();
                                                                                                    mostCurrent._joz20._release();
                                                                                                    mostCurrent._joz21._release();
                                                                                                    mostCurrent._joz22._release();
                                                                                                    mostCurrent._joz23._release();
                                                                                                    return "";
                                                                                                }
                                                                                                return "";
                                                                                            }
                                                                                            return "";
                                                                                        }
                                                                                        return "";
                                                                                    }
                                                                                    return "";
                                                                                }
                                                                                return "";
                                                                            }
                                                                            return "";
                                                                        }
                                                                        return "";
                                                                    }
                                                                    return "";
                                                                }
                                                                return "";
                                                            }
                                                            return "";
                                                        }
                                                        return "";
                                                    }
                                                    return "";
                                                }
                                                return "";
                                            }
                                            return "";
                                        }
                                        return "";
                                    }
                                    return "";
                                }
                                return "";
                            }
                            return "";
                        }
                        return "";
                    }
                    return "";
                }
                return "";
            }
            return "";
        }
        return "";
    }

    public static String _lv_itemclick(int i, Object obj) throws Exception {
        switch (BA.switchObjectToInt(obj, 1, 2, 3, 4, 5, 6)) {
            case 0:
                mostCurrent._send.To.Add("mohamadsefidi2012@gmail.com");
                mostCurrent._send.Subject = "سامانه هوشمند حوزه علمیه";
                Common.StartActivity(processBA, mostCurrent._send.GetIntent());
                break;
            case 2:
                BA ba = processBA;
                Phone.PhoneIntents phoneIntents = mostCurrent._p;
                Common.StartActivity(ba, Phone.PhoneIntents.OpenBrowser("http://cafebazaar.ir/developer/sabarayaneh"));
                break;
            case 3:
                IntentWrapper intentWrapper = new IntentWrapper();
                intentWrapper.Initialize(IntentWrapper.ACTION_EDIT, "bazaar://details?id=saba.hawzah.ir");
                Common.StartActivity(processBA, intentWrapper.getObject());
                break;
            case 4:
                BA ba2 = processBA;
                Phone.PhoneIntents phoneIntents2 = mostCurrent._p;
                Common.StartActivity(ba2, Phone.PhoneIntents.OpenBrowser("http://cafebazaar.ir/app/?id=saba.hawzah.ir"));
                break;
            case 5:
                Common.ExitApplication();
                break;
        }
        return "";
    }

    public static String _process_globals() throws Exception {
        return "";
    }
}
