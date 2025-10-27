package saba.steacher.ir;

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
import anywheresoftware.b4a.samples.httputils2.httputils2service;
import com.DoubleTaptoClose.alirezasajedi.doubletaptoclose;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class zemnkhedmat extends Activity implements B4AActivity {
    static boolean afterFirstLayout = false;
    public static final boolean fullScreen = true;
    public static final boolean includeTitle = false;
    public static zemnkhedmat mostCurrent;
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
    public httputils2service _httputils2service = null;
    public main _main = null;
    public starter _starter = null;
    public home _home = null;
    public homefree _homefree = null;
    public samane _samane = null;
    public fish _fish = null;
    public bank _bank = null;
    public eskanspinner _eskanspinner = null;
    public footballspinner _footballspinner = null;
    public ordogahspinner _ordogahspinner = null;
    public khanespinner _khanespinner = null;
    public p1 _p1 = null;
    public varzeshspinner _varzeshspinner = null;
    public p10 _p10 = null;
    public libreryspinner _libreryspinner = null;
    public nemonesoal _nemonesoal = null;
    public eskan _eskan = null;
    public p12 _p12 = null;
    public kashf _kashf = null;
    public mataleb _mataleb = null;
    public search _search = null;
    public call _call = null;
    public fav _fav = null;
    public p11 _p11 = null;
    public sanad _sanad = null;
    public rayadars _rayadars = null;
    public eblagh _eblagh = null;
    public sandogh _sandogh = null;
    public bekfa _bekfa = null;
    public vam _vam = null;
    public zemn _zemn = null;
    public p7 _p7 = null;
    public p8 _p8 = null;
    public p9 _p9 = null;
    public p3 _p3 = null;
    public p5 _p5 = null;
    public p2 _p2 = null;
    public p4 _p4 = null;
    public p6 _p6 = null;
    public setting1 _setting1 = null;
    public code _code = null;
    public quizzemn _quizzemn = null;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) throws SecurityException {
        Activity activity;
        super.onCreate(bundle);
        mostCurrent = this;
        if (processBA == null) {
            processBA = new BA(getApplicationContext(), null, null, "saba.steacher.ir", "saba.steacher.ir.zemnkhedmat");
            processBA.loadHtSubs(getClass());
            BALayout.setDeviceScale(getApplicationContext().getResources().getDisplayMetrics().density);
        } else if (previousOne != null && (activity = previousOne.get()) != null && activity != this) {
            BA.LogInfo("Killing previous instance (zemnkhedmat).");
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
            if (!zemnkhedmat.afterFirstLayout && zemnkhedmat.mostCurrent != null) {
                if (zemnkhedmat.mostCurrent.layout.getWidth() == 0) {
                    BA.handler.postDelayed(this, 5L);
                    return;
                }
                zemnkhedmat.mostCurrent.layout.getLayoutParams().height = zemnkhedmat.mostCurrent.layout.getHeight();
                zemnkhedmat.mostCurrent.layout.getLayoutParams().width = zemnkhedmat.mostCurrent.layout.getWidth();
                zemnkhedmat.afterFirstLayout = true;
                zemnkhedmat.mostCurrent.afterFirstLayout();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void afterFirstLayout() {
        if (this == mostCurrent) {
            this.activityBA = new BA(this, this.layout, processBA, "saba.steacher.ir", "saba.steacher.ir.zemnkhedmat");
            processBA.sharedProcessBA.activityBA = new WeakReference<>(this.activityBA);
            ViewWrapper.lastId = 0;
            this._activity = new ActivityWrapper(this.activityBA, "activity");
            Msgbox.isDismissing = false;
            if (BA.isShellModeRuntimeCheck(processBA)) {
                if (isFirst) {
                    processBA.raiseEvent2(null, true, "SHELL", false, new Object[0]);
                }
                processBA.raiseEvent2(null, true, "CREATE", true, "saba.steacher.ir.zemnkhedmat", processBA, this.activityBA, this._activity, Float.valueOf(Common.Density), mostCurrent);
                this._activity.reinitializeForShell(this.activityBA, "activity");
            }
            initializeProcessGlobals();
            initializeGlobals();
            BA.LogInfo("** Activity (zemnkhedmat) Create, isFirst = " + isFirst + " **");
            processBA.raiseEvent2(null, true, "activity_create", false, Boolean.valueOf(isFirst));
            isFirst = false;
            if (this == mostCurrent) {
                processBA.setActivityPaused(false);
                BA.LogInfo("** Activity (zemnkhedmat) Resume **");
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
            zemnkhedmat.processBA.raiseEventFromUI(menuItem.getTitle(), this.eventName + "_click", new Object[0]);
            return true;
        }
    }

    public static Class<?> getObject() {
        return zemnkhedmat.class;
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
            Boolean bool = (Boolean) zemnkhedmat.processBA.raiseEvent2(zemnkhedmat.this._activity, false, "activity_keypress", false, Integer.valueOf(i));
            if (bool == null || bool.booleanValue()) {
                return true;
            }
            if (i != 4) {
                return false;
            }
            zemnkhedmat.this.finish();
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
            BA.LogInfo("** Activity (zemnkhedmat) Pause, UserClosed = " + this.activityBA.activity.isFinishing() + " **");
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
            if (zemnkhedmat.mostCurrent != null && zemnkhedmat.mostCurrent == this.activity.get()) {
                zemnkhedmat.processBA.setActivityPaused(false);
                BA.LogInfo("** Activity (zemnkhedmat) Resume **");
                zemnkhedmat.processBA.raiseEvent(zemnkhedmat.mostCurrent._activity, "activity_resume", (Object[]) null);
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
        activityWrapper.SetBackgroundImageNew(Common.LoadBitmap(File.getDirAssets(), "Menu zemn.jpg").getObject());
        mostCurrent._scrollview1.getPanel().LoadLayout("LButtonstylezemn", mostCurrent.activityBA);
        mostCurrent._scrollview1.getPanel().setHeight(Common.PerYToCurrent(150.0f, mostCurrent.activityBA));
        mostCurrent._d._initialize(processBA, "لطفا برای خروج مجدداً کلید بازگشت را فشار دهید.");
        ButtonWrapper buttonWrapper = mostCurrent._button1;
        Colors colors = Common.Colors;
        buttonWrapper.setColor(0);
        ButtonWrapper buttonWrapper2 = mostCurrent._button2;
        Colors colors2 = Common.Colors;
        buttonWrapper2.setColor(0);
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
        labelWrapper3.setTextColor(-16777216);
        listViewWrapper.getSingleLineLayout().Label.setLeft(-5);
        listViewWrapper.getSingleLineLayout().Label.setTop(Common.PerXToCurrent(1.0f, mostCurrent.activityBA));
        listViewWrapper.AddSingleLine2(BA.ObjectToCharSequence(" "), 0);
        listViewWrapper.AddSingleLine2(BA.ObjectToCharSequence("ارتباط با ما از طریق ایمیل"), 1);
        listViewWrapper.AddSingleLine2(BA.ObjectToCharSequence("دیگر برنامه های ما"), 3);
        listViewWrapper.AddSingleLine2(BA.ObjectToCharSequence("نظر دادن به برنامه"), 4);
        listViewWrapper.AddSingleLine2(BA.ObjectToCharSequence("خروج"), 6);
        mostCurrent._sm.getMenu().AddView((View) listViewWrapper.getObject(), 0, 0, Common.PerXToCurrent(70.0f, mostCurrent.activityBA), Common.PerYToCurrent(100.0f, mostCurrent.activityBA));
        mostCurrent._btn1.setText(BA.ObjectToCharSequence("پدافند غیر عامل"));
        mostCurrent._btn2.setText(BA.ObjectToCharSequence("آشنایی با وصیت نامه امام خمینی (ره)"));
        mostCurrent._btn3.setText(BA.ObjectToCharSequence("روش ها و فنون تدریس"));
        mostCurrent._btn4.setText(BA.ObjectToCharSequence("تربیت در پرتو عبادت"));
        mostCurrent._btn5.setText(BA.ObjectToCharSequence("آشنایی با علوم و معارف دفاع مقدس"));
        mostCurrent._btn6.setText(BA.ObjectToCharSequence("مشکلات تربیتی دانش آموزان"));
        mostCurrent._btn7.setText(BA.ObjectToCharSequence("سند تحول بنیادین"));
        mostCurrent._btn8.setText(BA.ObjectToCharSequence("شمیم دانش"));
        mostCurrent._btn9.setText(BA.ObjectToCharSequence("سوالات بدو خدمت ارزشیابی و روانشناسی"));
        mostCurrent._btn10.setText(BA.ObjectToCharSequence("آینده پژوهی"));
        mostCurrent._btn11.setText(BA.ObjectToCharSequence("اصول طراحی عصر اندیشه"));
        mostCurrent._btn12.setText(BA.ObjectToCharSequence("مدیریت ابزار و اطلاعات سازمانی"));
        mostCurrent._btn13.setText(BA.ObjectToCharSequence("واژه های اسمانی"));
        mostCurrent._btn14.setText(BA.ObjectToCharSequence("اداب و اسرار نماز"));
        mostCurrent._btn15.setText(BA.ObjectToCharSequence("نظارت بالینی"));
        mostCurrent._btn16.setText(BA.ObjectToCharSequence("آشنایی با امور بیمه و قوانین ان"));
        mostCurrent._btn17.setText(BA.ObjectToCharSequence("تفسیر ایات برگزیده"));
        mostCurrent._btn18.setText(BA.ObjectToCharSequence("جهان بینی اسلامی2(جهان بینی توحیدی)"));
        mostCurrent._btn19.setText(BA.ObjectToCharSequence("هوشمند سازی مدارس"));
        mostCurrent._btn20.setText(BA.ObjectToCharSequence("شناسایی و استفاده از ظرفیت های ذهنی"));
        mostCurrent._scrollview1.getPanel().setHeight(Common.PerYToCurrent(160.0f, mostCurrent.activityBA));
        mostCurrent._d1.setEnabled(false);
        ButtonWrapper buttonWrapper3 = mostCurrent._d1;
        Colors colors5 = Common.Colors;
        buttonWrapper3.setColor(0);
        File file3 = Common.File;
        File file4 = Common.File;
        String dirAssets = File.getDirAssets();
        File file5 = Common.File;
        File.Copy(dirAssets, "1.pdf", File.getDirDefaultExternal(), "1.pdf");
        File file6 = Common.File;
        File file7 = Common.File;
        String dirAssets2 = File.getDirAssets();
        File file8 = Common.File;
        File.Copy(dirAssets2, "2.pdf", File.getDirDefaultExternal(), "2.pdf");
        File file9 = Common.File;
        File file10 = Common.File;
        String dirAssets3 = File.getDirAssets();
        File file11 = Common.File;
        File.Copy(dirAssets3, "3.pdf", File.getDirDefaultExternal(), "3.pdf");
        File file12 = Common.File;
        File file13 = Common.File;
        String dirAssets4 = File.getDirAssets();
        File file14 = Common.File;
        File.Copy(dirAssets4, "4.pdf", File.getDirDefaultExternal(), "4.pdf");
        File file15 = Common.File;
        File file16 = Common.File;
        String dirAssets5 = File.getDirAssets();
        File file17 = Common.File;
        File.Copy(dirAssets5, "5.pdf", File.getDirDefaultExternal(), "5.pdf");
        File file18 = Common.File;
        File file19 = Common.File;
        String dirAssets6 = File.getDirAssets();
        File file20 = Common.File;
        File.Copy(dirAssets6, "6.pdf", File.getDirDefaultExternal(), "6.pdf");
        File file21 = Common.File;
        File file22 = Common.File;
        String dirAssets7 = File.getDirAssets();
        File file23 = Common.File;
        File.Copy(dirAssets7, "7.pdf", File.getDirDefaultExternal(), "7.pdf");
        File file24 = Common.File;
        File file25 = Common.File;
        String dirAssets8 = File.getDirAssets();
        File file26 = Common.File;
        File.Copy(dirAssets8, "8.pdf", File.getDirDefaultExternal(), "8.pdf");
        File file27 = Common.File;
        File file28 = Common.File;
        String dirAssets9 = File.getDirAssets();
        File file29 = Common.File;
        File.Copy(dirAssets9, "9.pdf", File.getDirDefaultExternal(), "9.pdf");
        File file30 = Common.File;
        File file31 = Common.File;
        String dirAssets10 = File.getDirAssets();
        File file32 = Common.File;
        File.Copy(dirAssets10, "10.pdf", File.getDirDefaultExternal(), "10.pdf");
        File file33 = Common.File;
        File file34 = Common.File;
        String dirAssets11 = File.getDirAssets();
        File file35 = Common.File;
        File.Copy(dirAssets11, "11.pdf", File.getDirDefaultExternal(), "11.pdf");
        File file36 = Common.File;
        File file37 = Common.File;
        String dirAssets12 = File.getDirAssets();
        File file38 = Common.File;
        File.Copy(dirAssets12, "12.pdf", File.getDirDefaultExternal(), "12.pdf");
        File file39 = Common.File;
        File file40 = Common.File;
        String dirAssets13 = File.getDirAssets();
        File file41 = Common.File;
        File.Copy(dirAssets13, "13.pdf", File.getDirDefaultExternal(), "13.pdf");
        File file42 = Common.File;
        File file43 = Common.File;
        String dirAssets14 = File.getDirAssets();
        File file44 = Common.File;
        File.Copy(dirAssets14, "14.pdf", File.getDirDefaultExternal(), "14.pdf");
        File file45 = Common.File;
        File file46 = Common.File;
        String dirAssets15 = File.getDirAssets();
        File file47 = Common.File;
        File.Copy(dirAssets15, "15.pdf", File.getDirDefaultExternal(), "15.pdf");
        File file48 = Common.File;
        File file49 = Common.File;
        String dirAssets16 = File.getDirAssets();
        File file50 = Common.File;
        File.Copy(dirAssets16, "16.pdf", File.getDirDefaultExternal(), "16.pdf");
        File file51 = Common.File;
        File file52 = Common.File;
        String dirAssets17 = File.getDirAssets();
        File file53 = Common.File;
        File.Copy(dirAssets17, "17.pdf", File.getDirDefaultExternal(), "17.pdf");
        File file54 = Common.File;
        File file55 = Common.File;
        String dirAssets18 = File.getDirAssets();
        File file56 = Common.File;
        File.Copy(dirAssets18, "18.pdf", File.getDirDefaultExternal(), "18.pdf");
        File file57 = Common.File;
        File file58 = Common.File;
        String dirAssets19 = File.getDirAssets();
        File file59 = Common.File;
        File.Copy(dirAssets19, "19.pdf", File.getDirDefaultExternal(), "19.pdf");
        File file60 = Common.File;
        File file61 = Common.File;
        String dirAssets20 = File.getDirAssets();
        File file62 = Common.File;
        File.Copy(dirAssets20, "20.pdf", File.getDirDefaultExternal(), "20.pdf");
        return "";
    }

    public static boolean _activity_keypress(int i) throws Exception {
        KeyCodes keyCodes = Common.KeyCodes;
        if (i != 4) {
            return false;
        }
        BA ba = processBA;
        homefree homefreeVar = mostCurrent._homefree;
        Common.StartActivity(ba, homefree.getObject());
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
        IntentWrapper intentWrapper = new IntentWrapper();
        StringBuilder sbAppend = new StringBuilder().append("file:///");
        File file = Common.File;
        intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.getDirDefaultExternal()).append("/1.pdf").toString());
        intentWrapper.SetType("application/pdf");
        intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
        Common.StartActivity(processBA, intentWrapper.getObject());
        return "";
    }

    public static String _btn10_click() throws Exception {
        IntentWrapper intentWrapper = new IntentWrapper();
        StringBuilder sbAppend = new StringBuilder().append("file:///");
        File file = Common.File;
        intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.getDirDefaultExternal()).append("/10.pdf").toString());
        intentWrapper.SetType("application/pdf");
        intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
        Common.StartActivity(processBA, intentWrapper.getObject());
        return "";
    }

    public static String _btn11_click() throws Exception {
        IntentWrapper intentWrapper = new IntentWrapper();
        StringBuilder sbAppend = new StringBuilder().append("file:///");
        File file = Common.File;
        intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.getDirDefaultExternal()).append("/11.pdf").toString());
        intentWrapper.SetType("application/pdf");
        intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
        Common.StartActivity(processBA, intentWrapper.getObject());
        return "";
    }

    public static String _btn12_click() throws Exception {
        IntentWrapper intentWrapper = new IntentWrapper();
        StringBuilder sbAppend = new StringBuilder().append("file:///");
        File file = Common.File;
        intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.getDirDefaultExternal()).append("/12.pdf").toString());
        intentWrapper.SetType("application/pdf");
        intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
        Common.StartActivity(processBA, intentWrapper.getObject());
        return "";
    }

    public static String _btn13_click() throws Exception {
        IntentWrapper intentWrapper = new IntentWrapper();
        StringBuilder sbAppend = new StringBuilder().append("file:///");
        File file = Common.File;
        intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.getDirDefaultExternal()).append("/13.pdf").toString());
        intentWrapper.SetType("application/pdf");
        intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
        Common.StartActivity(processBA, intentWrapper.getObject());
        return "";
    }

    public static String _btn14_click() throws Exception {
        IntentWrapper intentWrapper = new IntentWrapper();
        StringBuilder sbAppend = new StringBuilder().append("file:///");
        File file = Common.File;
        intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.getDirDefaultExternal()).append("/14.pdf").toString());
        intentWrapper.SetType("application/pdf");
        intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
        Common.StartActivity(processBA, intentWrapper.getObject());
        return "";
    }

    public static String _btn15_click() throws Exception {
        IntentWrapper intentWrapper = new IntentWrapper();
        StringBuilder sbAppend = new StringBuilder().append("file:///");
        File file = Common.File;
        intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.getDirDefaultExternal()).append("/15.pdf").toString());
        intentWrapper.SetType("application/pdf");
        intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
        Common.StartActivity(processBA, intentWrapper.getObject());
        return "";
    }

    public static String _btn16_click() throws Exception {
        IntentWrapper intentWrapper = new IntentWrapper();
        StringBuilder sbAppend = new StringBuilder().append("file:///");
        File file = Common.File;
        intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.getDirDefaultExternal()).append("/16.pdf").toString());
        intentWrapper.SetType("application/pdf");
        intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
        Common.StartActivity(processBA, intentWrapper.getObject());
        return "";
    }

    public static String _btn17_click() throws Exception {
        IntentWrapper intentWrapper = new IntentWrapper();
        StringBuilder sbAppend = new StringBuilder().append("file:///");
        File file = Common.File;
        intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.getDirDefaultExternal()).append("/17.pdf").toString());
        intentWrapper.SetType("application/pdf");
        intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
        Common.StartActivity(processBA, intentWrapper.getObject());
        return "";
    }

    public static String _btn18_click() throws Exception {
        IntentWrapper intentWrapper = new IntentWrapper();
        StringBuilder sbAppend = new StringBuilder().append("file:///");
        File file = Common.File;
        intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.getDirDefaultExternal()).append("/18.pdf").toString());
        intentWrapper.SetType("application/pdf");
        intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
        Common.StartActivity(processBA, intentWrapper.getObject());
        return "";
    }

    public static String _btn19_click() throws Exception {
        IntentWrapper intentWrapper = new IntentWrapper();
        StringBuilder sbAppend = new StringBuilder().append("file:///");
        File file = Common.File;
        intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.getDirDefaultExternal()).append("/19.pdf").toString());
        intentWrapper.SetType("application/pdf");
        intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
        Common.StartActivity(processBA, intentWrapper.getObject());
        return "";
    }

    public static String _btn2_click() throws Exception {
        IntentWrapper intentWrapper = new IntentWrapper();
        StringBuilder sbAppend = new StringBuilder().append("file:///");
        File file = Common.File;
        intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.getDirDefaultExternal()).append("/2.pdf").toString());
        intentWrapper.SetType("application/pdf");
        intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
        Common.StartActivity(processBA, intentWrapper.getObject());
        return "";
    }

    public static String _btn20_click() throws Exception {
        IntentWrapper intentWrapper = new IntentWrapper();
        StringBuilder sbAppend = new StringBuilder().append("file:///");
        File file = Common.File;
        intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.getDirDefaultExternal()).append("/20.pdf").toString());
        intentWrapper.SetType("application/pdf");
        intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
        Common.StartActivity(processBA, intentWrapper.getObject());
        return "";
    }

    public static String _btn3_click() throws Exception {
        IntentWrapper intentWrapper = new IntentWrapper();
        StringBuilder sbAppend = new StringBuilder().append("file:///");
        File file = Common.File;
        intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.getDirDefaultExternal()).append("/3.pdf").toString());
        intentWrapper.SetType("application/pdf");
        intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
        Common.StartActivity(processBA, intentWrapper.getObject());
        return "";
    }

    public static String _btn4_click() throws Exception {
        IntentWrapper intentWrapper = new IntentWrapper();
        StringBuilder sbAppend = new StringBuilder().append("file:///");
        File file = Common.File;
        intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.getDirDefaultExternal()).append("/4.pdf").toString());
        intentWrapper.SetType("application/pdf");
        intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
        Common.StartActivity(processBA, intentWrapper.getObject());
        return "";
    }

    public static String _btn5_click() throws Exception {
        IntentWrapper intentWrapper = new IntentWrapper();
        StringBuilder sbAppend = new StringBuilder().append("file:///");
        File file = Common.File;
        intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.getDirDefaultExternal()).append("/5.pdf").toString());
        intentWrapper.SetType("application/pdf");
        intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
        Common.StartActivity(processBA, intentWrapper.getObject());
        return "";
    }

    public static String _btn6_click() throws Exception {
        IntentWrapper intentWrapper = new IntentWrapper();
        StringBuilder sbAppend = new StringBuilder().append("file:///");
        File file = Common.File;
        intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.getDirDefaultExternal()).append("/6.pdf").toString());
        intentWrapper.SetType("application/pdf");
        intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
        Common.StartActivity(processBA, intentWrapper.getObject());
        return "";
    }

    public static String _btn7_click() throws Exception {
        IntentWrapper intentWrapper = new IntentWrapper();
        StringBuilder sbAppend = new StringBuilder().append("file:///");
        File file = Common.File;
        intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.getDirDefaultExternal()).append("/7.pdf").toString());
        intentWrapper.SetType("application/pdf");
        intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
        Common.StartActivity(processBA, intentWrapper.getObject());
        return "";
    }

    public static String _btn8_click() throws Exception {
        IntentWrapper intentWrapper = new IntentWrapper();
        StringBuilder sbAppend = new StringBuilder().append("file:///");
        File file = Common.File;
        intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.getDirDefaultExternal()).append("/8.pdf").toString());
        intentWrapper.SetType("application/pdf");
        intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
        Common.StartActivity(processBA, intentWrapper.getObject());
        return "";
    }

    public static String _btn9_click() throws Exception {
        IntentWrapper intentWrapper = new IntentWrapper();
        StringBuilder sbAppend = new StringBuilder().append("file:///");
        File file = Common.File;
        intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(File.getDirDefaultExternal()).append("/9.pdf").toString());
        intentWrapper.SetType("application/pdf");
        intentWrapper.WrapAsIntentChooser("انتخاب برنامه پی دی اف خوان به منظور نمایش نمونه سوال");
        Common.StartActivity(processBA, intentWrapper.getObject());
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
        return "";
    }

    public static String _lv_itemclick(int i, Object obj) throws Exception {
        switch (BA.switchObjectToInt(obj, 1, 2, 3, 4, 6)) {
            case 0:
                mostCurrent._send.To.Add("mohamadsefidi2012@gmail.com");
                mostCurrent._send.Subject = "سامانه هوشمند فرهنگیان";
                Common.StartActivity(processBA, mostCurrent._send.GetIntent());
                break;
            case 2:
                BA ba = processBA;
                Phone.PhoneIntents phoneIntents = mostCurrent._p;
                Common.StartActivity(ba, Phone.PhoneIntents.OpenBrowser("http://cafebazaar.ir/developer/sabarayaneh"));
                break;
            case 3:
                IntentWrapper intentWrapper = new IntentWrapper();
                intentWrapper.Initialize(IntentWrapper.ACTION_EDIT, "bazaar://details?id=saba.steacher.ir");
                Common.StartActivity(processBA, intentWrapper.getObject());
                break;
            case 4:
                Common.ExitApplication();
                break;
        }
        return "";
    }

    public static String _process_globals() throws Exception {
        return "";
    }
}
