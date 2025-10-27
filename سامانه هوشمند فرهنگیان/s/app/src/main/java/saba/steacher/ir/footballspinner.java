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
import anywheresoftware.b4a.objects.IntentWrapper;
import anywheresoftware.b4a.objects.LabelWrapper;
import anywheresoftware.b4a.objects.ListViewWrapper;
import anywheresoftware.b4a.objects.PanelWrapper;
import anywheresoftware.b4a.objects.ServiceHelper;
import anywheresoftware.b4a.objects.SlidingMenuWrapper;
import anywheresoftware.b4a.objects.SpinnerWrapper;
import anywheresoftware.b4a.objects.ViewWrapper;
import anywheresoftware.b4a.objects.WebViewWrapper;
import anywheresoftware.b4a.objects.streams.File;
import anywheresoftware.b4a.phone.Phone;
import anywheresoftware.b4a.samples.httputils2.httputils2service;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class footballspinner extends Activity implements B4AActivity {
    static boolean afterFirstLayout = false;
    public static final boolean fullScreen = true;
    public static final boolean includeTitle = false;
    public static footballspinner mostCurrent;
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
    public WebViewWrapper _webview1 = null;
    public SlidingMenuWrapper _sm = null;
    public Phone.Email _send = null;
    public Phone.PhoneIntents _p = null;
    public SpinnerWrapper _spinner1 = null;
    public httputils2service _httputils2service = null;
    public main _main = null;
    public starter _starter = null;
    public home _home = null;
    public homefree _homefree = null;
    public zemnkhedmat _zemnkhedmat = null;
    public samane _samane = null;
    public fish _fish = null;
    public bank _bank = null;
    public eskanspinner _eskanspinner = null;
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
            processBA = new BA(getApplicationContext(), null, null, "saba.steacher.ir", "saba.steacher.ir.footballspinner");
            processBA.loadHtSubs(getClass());
            BALayout.setDeviceScale(getApplicationContext().getResources().getDisplayMetrics().density);
        } else if (previousOne != null && (activity = previousOne.get()) != null && activity != this) {
            BA.LogInfo("Killing previous instance (footballspinner).");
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
            if (!footballspinner.afterFirstLayout && footballspinner.mostCurrent != null) {
                if (footballspinner.mostCurrent.layout.getWidth() == 0) {
                    BA.handler.postDelayed(this, 5L);
                    return;
                }
                footballspinner.mostCurrent.layout.getLayoutParams().height = footballspinner.mostCurrent.layout.getHeight();
                footballspinner.mostCurrent.layout.getLayoutParams().width = footballspinner.mostCurrent.layout.getWidth();
                footballspinner.afterFirstLayout = true;
                footballspinner.mostCurrent.afterFirstLayout();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void afterFirstLayout() {
        if (this == mostCurrent) {
            this.activityBA = new BA(this, this.layout, processBA, "saba.steacher.ir", "saba.steacher.ir.footballspinner");
            processBA.sharedProcessBA.activityBA = new WeakReference<>(this.activityBA);
            ViewWrapper.lastId = 0;
            this._activity = new ActivityWrapper(this.activityBA, "activity");
            Msgbox.isDismissing = false;
            if (BA.isShellModeRuntimeCheck(processBA)) {
                if (isFirst) {
                    processBA.raiseEvent2(null, true, "SHELL", false, new Object[0]);
                }
                processBA.raiseEvent2(null, true, "CREATE", true, "saba.steacher.ir.footballspinner", processBA, this.activityBA, this._activity, Float.valueOf(Common.Density), mostCurrent);
                this._activity.reinitializeForShell(this.activityBA, "activity");
            }
            initializeProcessGlobals();
            initializeGlobals();
            BA.LogInfo("** Activity (footballspinner) Create, isFirst = " + isFirst + " **");
            processBA.raiseEvent2(null, true, "activity_create", false, Boolean.valueOf(isFirst));
            isFirst = false;
            if (this == mostCurrent) {
                processBA.setActivityPaused(false);
                BA.LogInfo("** Activity (footballspinner) Resume **");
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
            footballspinner.processBA.raiseEventFromUI(menuItem.getTitle(), this.eventName + "_click", new Object[0]);
            return true;
        }
    }

    public static Class<?> getObject() {
        return footballspinner.class;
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
            Boolean bool = (Boolean) footballspinner.processBA.raiseEvent2(footballspinner.this._activity, false, "activity_keypress", false, Integer.valueOf(i));
            if (bool == null || bool.booleanValue()) {
                return true;
            }
            if (i != 4) {
                return false;
            }
            footballspinner.this.finish();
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
            BA.LogInfo("** Activity (footballspinner) Pause, UserClosed = " + this.activityBA.activity.isFinishing() + " **");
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
            if (footballspinner.mostCurrent != null && footballspinner.mostCurrent == this.activity.get()) {
                footballspinner.processBA.setActivityPaused(false);
                BA.LogInfo("** Activity (footballspinner) Resume **");
                footballspinner.processBA.raiseEvent(footballspinner.mostCurrent._activity, "activity_resume", (Object[]) null);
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
        mostCurrent._activity.LoadLayout("LBankspinner", mostCurrent.activityBA);
        File file = Common.File;
        File file2 = Common.File;
        mostCurrent._webview1.LoadHtml(File.ReadString(File.getDirAssets(), "pic2.html"));
        mostCurrent._spinner1.Add("لطفاً استان مورد نظرتان را انتخاب کنید");
        mostCurrent._spinner1.Add("آذربایجان شرقی");
        mostCurrent._spinner1.Add("آذربایجان غربی");
        mostCurrent._spinner1.Add("اردبیل");
        mostCurrent._spinner1.Add("اصفهان");
        mostCurrent._spinner1.Add("البرز");
        mostCurrent._spinner1.Add("ایلام");
        mostCurrent._spinner1.Add("بوشهر");
        mostCurrent._spinner1.Add("تهران");
        mostCurrent._spinner1.Add("چهارمحال و بختیاری");
        mostCurrent._spinner1.Add("خراسان جنوبی");
        mostCurrent._spinner1.Add("خراسان رضوی");
        mostCurrent._spinner1.Add("خراسان شمالی");
        mostCurrent._spinner1.Add("خوزستان");
        mostCurrent._spinner1.Add("زنجان");
        mostCurrent._spinner1.Add("سمنان");
        mostCurrent._spinner1.Add("سیستان و بلوچستان");
        mostCurrent._spinner1.Add("فارس");
        mostCurrent._spinner1.Add("قزوین");
        mostCurrent._spinner1.Add("قم");
        mostCurrent._spinner1.Add("کردستان");
        mostCurrent._spinner1.Add("کرمان");
        mostCurrent._spinner1.Add("کرمانشاه");
        mostCurrent._spinner1.Add("کهکیلویه و بویراحمد");
        mostCurrent._spinner1.Add("گلستان");
        mostCurrent._spinner1.Add("گیلان");
        mostCurrent._spinner1.Add("لرستان");
        mostCurrent._spinner1.Add("مازندران");
        mostCurrent._spinner1.Add("مرکزی");
        mostCurrent._spinner1.Add("هرمزگان");
        mostCurrent._spinner1.Add("همدان");
        mostCurrent._spinner1.Add("یزد");
        WebViewWrapper webViewWrapper = mostCurrent._webview1;
        Colors colors = Common.Colors;
        webViewWrapper.setColor(Colors.RGB(213, 249, 149));
        mostCurrent._activity.LoadLayout("Lsm", mostCurrent.activityBA);
        mostCurrent._sm.Initialize(mostCurrent.activityBA, "sm");
        mostCurrent._sm.setBehindOffset(Common.PerXToCurrent(40.0f, mostCurrent.activityBA));
        SlidingMenuWrapper slidingMenuWrapper = mostCurrent._sm;
        SlidingMenuWrapper slidingMenuWrapper2 = mostCurrent._sm;
        slidingMenuWrapper.setMode(SlidingMenuWrapper.RIGHT);
        PanelWrapper menu = mostCurrent._sm.getMenu();
        Colors colors2 = Common.Colors;
        menu.setColor(Colors.ARGB(225, 181, 205, 205));
        ListViewWrapper listViewWrapper = new ListViewWrapper();
        listViewWrapper.Initialize(mostCurrent.activityBA, "lv");
        listViewWrapper.getSingleLineLayout().Label.setTextSize(14.0f);
        LabelWrapper labelWrapper = listViewWrapper.getSingleLineLayout().Label;
        TypefaceWrapper typefaceWrapper = Common.Typeface;
        labelWrapper.setTypeface(TypefaceWrapper.LoadFromAssets("BTitrBd.ttf"));
        File file3 = Common.File;
        listViewWrapper.SetBackgroundImageNew(Common.LoadBitmap(File.getDirAssets(), "slide menu.jpg").getObject());
        LabelWrapper labelWrapper2 = listViewWrapper.getSingleLineLayout().Label;
        Gravity gravity = Common.Gravity;
        labelWrapper2.setGravity(17);
        LabelWrapper labelWrapper3 = listViewWrapper.getSingleLineLayout().Label;
        Colors colors3 = Common.Colors;
        labelWrapper3.setTextColor(-16777216);
        listViewWrapper.getSingleLineLayout().Label.setLeft(-5);
        listViewWrapper.getSingleLineLayout().Label.setTop(Common.PerXToCurrent(1.0f, mostCurrent.activityBA));
        listViewWrapper.AddSingleLine2(BA.ObjectToCharSequence(" "), 0);
        listViewWrapper.AddSingleLine2(BA.ObjectToCharSequence("ارتباط با ما از طریق ایمیل"), 1);
        listViewWrapper.AddSingleLine2(BA.ObjectToCharSequence("دیگر برنامه های ما"), 3);
        listViewWrapper.AddSingleLine2(BA.ObjectToCharSequence("نظر دادن به برنامه"), 4);
        listViewWrapper.AddSingleLine2(BA.ObjectToCharSequence("خروج"), 6);
        mostCurrent._sm.getMenu().AddView((View) listViewWrapper.getObject(), 0, 0, Common.PerXToCurrent(70.0f, mostCurrent.activityBA), Common.PerYToCurrent(100.0f, mostCurrent.activityBA));
        return "";
    }

    public static boolean _activity_keypress(int i) throws Exception {
        KeyCodes keyCodes = Common.KeyCodes;
        if (i != 4) {
            return false;
        }
        BA ba = processBA;
        bank bankVar = mostCurrent._bank;
        Common.StartActivity(ba, bank.getObject());
        mostCurrent._activity.Finish();
        return true;
    }

    public static String _activity_pause(boolean z) throws Exception {
        return "";
    }

    public static String _activity_resume() throws Exception {
        return "";
    }

    public static String _globals() throws Exception {
        mostCurrent._webview1 = new WebViewWrapper();
        mostCurrent._sm = new SlidingMenuWrapper();
        mostCurrent._send = new Phone.Email();
        mostCurrent._p = new Phone.PhoneIntents();
        mostCurrent._spinner1 = new SpinnerWrapper();
        return "";
    }

    public static String _lv_itemclick(int i, Object obj) throws Exception {
        switch (BA.switchObjectToInt(obj, 1, 2, 3, 4, 5, 6)) {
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
                BA ba2 = processBA;
                Phone.PhoneIntents phoneIntents2 = mostCurrent._p;
                Common.StartActivity(ba2, Phone.PhoneIntents.OpenBrowser("http://cafebazaar.ir/app/?id=saba.steacher.ir"));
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

    public static String _spinner1_itemclick(int i, Object obj) throws Exception {
        switch (i) {
            case 0:
                File file = Common.File;
                File file2 = Common.File;
                mostCurrent._webview1.LoadHtml(File.ReadString(File.getDirAssets(), "pic2.html"));
                break;
            case 1:
                File file3 = Common.File;
                File file4 = Common.File;
                mostCurrent._webview1.LoadHtml(File.ReadString(File.getDirAssets(), "B-2-1.html"));
                break;
            case 2:
                File file5 = Common.File;
                File file6 = Common.File;
                mostCurrent._webview1.LoadHtml(File.ReadString(File.getDirAssets(), "B-2-2.html"));
                break;
            case 3:
                File file7 = Common.File;
                File file8 = Common.File;
                mostCurrent._webview1.LoadHtml(File.ReadString(File.getDirAssets(), "B-2-3.html"));
                break;
            case 4:
                File file9 = Common.File;
                File file10 = Common.File;
                mostCurrent._webview1.LoadHtml(File.ReadString(File.getDirAssets(), "B-2-4.html"));
                break;
            case 5:
                File file11 = Common.File;
                File file12 = Common.File;
                mostCurrent._webview1.LoadHtml(File.ReadString(File.getDirAssets(), "B-2-5.html"));
                break;
            case 6:
                File file13 = Common.File;
                File file14 = Common.File;
                mostCurrent._webview1.LoadHtml(File.ReadString(File.getDirAssets(), "B-2-6.html"));
                break;
            case 7:
                File file15 = Common.File;
                File file16 = Common.File;
                mostCurrent._webview1.LoadHtml(File.ReadString(File.getDirAssets(), "B-2-7.html"));
                break;
            case 8:
                File file17 = Common.File;
                File file18 = Common.File;
                mostCurrent._webview1.LoadHtml(File.ReadString(File.getDirAssets(), "B-2-8.html"));
                break;
            case 9:
                File file19 = Common.File;
                File file20 = Common.File;
                mostCurrent._webview1.LoadHtml(File.ReadString(File.getDirAssets(), "B-2-9.html"));
                break;
            case 10:
                File file21 = Common.File;
                File file22 = Common.File;
                mostCurrent._webview1.LoadHtml(File.ReadString(File.getDirAssets(), "B-2-10.html"));
                break;
            case 11:
                File file23 = Common.File;
                File file24 = Common.File;
                mostCurrent._webview1.LoadHtml(File.ReadString(File.getDirAssets(), "B-2-11.html"));
                break;
            case 12:
                File file25 = Common.File;
                File file26 = Common.File;
                mostCurrent._webview1.LoadHtml(File.ReadString(File.getDirAssets(), "B-2-12.html"));
                break;
            case 13:
                File file27 = Common.File;
                File file28 = Common.File;
                mostCurrent._webview1.LoadHtml(File.ReadString(File.getDirAssets(), "B-2-13.html"));
                break;
            case KeyCodes.KEYCODE_7 /* 14 */:
                File file29 = Common.File;
                File file30 = Common.File;
                mostCurrent._webview1.LoadHtml(File.ReadString(File.getDirAssets(), "B-2-14.html"));
                break;
            case 15:
                File file31 = Common.File;
                File file32 = Common.File;
                mostCurrent._webview1.LoadHtml(File.ReadString(File.getDirAssets(), "B-2-15.html"));
                break;
            case 16:
                File file33 = Common.File;
                File file34 = Common.File;
                mostCurrent._webview1.LoadHtml(File.ReadString(File.getDirAssets(), "B-2-16.html"));
                break;
            case 17:
                File file35 = Common.File;
                File file36 = Common.File;
                mostCurrent._webview1.LoadHtml(File.ReadString(File.getDirAssets(), "B-2-17.html"));
                break;
            case KeyCodes.KEYCODE_POUND /* 18 */:
                File file37 = Common.File;
                File file38 = Common.File;
                mostCurrent._webview1.LoadHtml(File.ReadString(File.getDirAssets(), "B-2-18.html"));
                break;
            case 19:
                File file39 = Common.File;
                File file40 = Common.File;
                mostCurrent._webview1.LoadHtml(File.ReadString(File.getDirAssets(), "B-2-19.html"));
                break;
            case KeyCodes.KEYCODE_DPAD_DOWN /* 20 */:
                File file41 = Common.File;
                File file42 = Common.File;
                mostCurrent._webview1.LoadHtml(File.ReadString(File.getDirAssets(), "B-2-20.html"));
                break;
            case KeyCodes.KEYCODE_DPAD_LEFT /* 21 */:
                File file43 = Common.File;
                File file44 = Common.File;
                mostCurrent._webview1.LoadHtml(File.ReadString(File.getDirAssets(), "B-2-21.html"));
                break;
            case KeyCodes.KEYCODE_DPAD_RIGHT /* 22 */:
                File file45 = Common.File;
                File file46 = Common.File;
                mostCurrent._webview1.LoadHtml(File.ReadString(File.getDirAssets(), "B-2-22.html"));
                break;
            case KeyCodes.KEYCODE_DPAD_CENTER /* 23 */:
                File file47 = Common.File;
                File file48 = Common.File;
                mostCurrent._webview1.LoadHtml(File.ReadString(File.getDirAssets(), "B-2-23.html"));
                break;
            case KeyCodes.KEYCODE_VOLUME_UP /* 24 */:
                File file49 = Common.File;
                File file50 = Common.File;
                mostCurrent._webview1.LoadHtml(File.ReadString(File.getDirAssets(), "B-2-24.html"));
                break;
            case KeyCodes.KEYCODE_VOLUME_DOWN /* 25 */:
                File file51 = Common.File;
                File file52 = Common.File;
                mostCurrent._webview1.LoadHtml(File.ReadString(File.getDirAssets(), "B-2-25.html"));
                break;
            case KeyCodes.KEYCODE_POWER /* 26 */:
                File file53 = Common.File;
                File file54 = Common.File;
                mostCurrent._webview1.LoadHtml(File.ReadString(File.getDirAssets(), "B-2-26.html"));
                break;
            case KeyCodes.KEYCODE_CAMERA /* 27 */:
                File file55 = Common.File;
                File file56 = Common.File;
                mostCurrent._webview1.LoadHtml(File.ReadString(File.getDirAssets(), "B-2-27.html"));
                break;
            case KeyCodes.KEYCODE_CLEAR /* 28 */:
                File file57 = Common.File;
                File file58 = Common.File;
                mostCurrent._webview1.LoadHtml(File.ReadString(File.getDirAssets(), "B-2-28.html"));
                break;
            case KeyCodes.KEYCODE_A /* 29 */:
                File file59 = Common.File;
                File file60 = Common.File;
                mostCurrent._webview1.LoadHtml(File.ReadString(File.getDirAssets(), "B-2-29.html"));
                break;
            case KeyCodes.KEYCODE_B /* 30 */:
                File file61 = Common.File;
                File file62 = Common.File;
                mostCurrent._webview1.LoadHtml(File.ReadString(File.getDirAssets(), "B-2-30.html"));
                break;
            case KeyCodes.KEYCODE_C /* 31 */:
                File file63 = Common.File;
                File file64 = Common.File;
                mostCurrent._webview1.LoadHtml(File.ReadString(File.getDirAssets(), "B-2-31.html"));
                break;
        }
        return "";
    }

    public static String _webview1_pagefinished(String str) throws Exception {
        Common.ProgressDialogHide();
        return "";
    }
}
