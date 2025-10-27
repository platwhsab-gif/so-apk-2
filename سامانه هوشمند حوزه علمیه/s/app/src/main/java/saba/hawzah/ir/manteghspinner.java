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
import anywheresoftware.b4a.audio.VideoViewWrapper;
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
import anywheresoftware.b4a.objects.ServiceHelper;
import anywheresoftware.b4a.objects.SlidingMenuWrapper;
import anywheresoftware.b4a.objects.SpinnerWrapper;
import anywheresoftware.b4a.objects.ViewWrapper;
import anywheresoftware.b4a.objects.streams.File;
import anywheresoftware.b4a.phone.Phone;
import anywheresoftware.b4a.samples.httputils2.httputils2service;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class manteghspinner extends Activity implements B4AActivity {
    static boolean afterFirstLayout = false;
    public static final boolean fullScreen = true;
    public static final boolean includeTitle = false;
    public static manteghspinner mostCurrent;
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
    public SlidingMenuWrapper _sm = null;
    public Phone.Email _send = null;
    public Phone.PhoneIntents _p = null;
    public SpinnerWrapper _spinner1 = null;
    public VideoViewWrapper _vw = null;
    public PanelWrapper _panel1 = null;
    public ButtonWrapper _button1 = null;
    public ButtonWrapper _button2 = null;
    public ButtonWrapper _button3 = null;
    public ButtonWrapper _button4 = null;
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
    public p2 _p2 = null;
    public p6 _p6 = null;
    public p7 _p7 = null;
    public mataleb _mataleb = null;
    public call _call = null;
    public search _search = null;
    public nemonesoal _nemonesoal = null;
    public maraje _maraje = null;
    public amozesh _amozesh = null;
    public fav _fav = null;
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
            processBA = new BA(getApplicationContext(), null, null, "saba.hawzah.ir", "saba.hawzah.ir.manteghspinner");
            processBA.loadHtSubs(getClass());
            BALayout.setDeviceScale(getApplicationContext().getResources().getDisplayMetrics().density);
        } else if (previousOne != null && (activity = previousOne.get()) != null && activity != this) {
            BA.LogInfo("Killing previous instance (manteghspinner).");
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
            if (!manteghspinner.afterFirstLayout && manteghspinner.mostCurrent != null) {
                if (manteghspinner.mostCurrent.layout.getWidth() == 0) {
                    BA.handler.postDelayed(this, 5L);
                    return;
                }
                manteghspinner.mostCurrent.layout.getLayoutParams().height = manteghspinner.mostCurrent.layout.getHeight();
                manteghspinner.mostCurrent.layout.getLayoutParams().width = manteghspinner.mostCurrent.layout.getWidth();
                manteghspinner.afterFirstLayout = true;
                manteghspinner.mostCurrent.afterFirstLayout();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void afterFirstLayout() {
        if (this == mostCurrent) {
            this.activityBA = new BA(this, this.layout, processBA, "saba.hawzah.ir", "saba.hawzah.ir.manteghspinner");
            processBA.sharedProcessBA.activityBA = new WeakReference<>(this.activityBA);
            ViewWrapper.lastId = 0;
            this._activity = new ActivityWrapper(this.activityBA, "activity");
            Msgbox.isDismissing = false;
            if (BA.isShellModeRuntimeCheck(processBA)) {
                if (isFirst) {
                    processBA.raiseEvent2(null, true, "SHELL", false, new Object[0]);
                }
                processBA.raiseEvent2(null, true, "CREATE", true, "saba.hawzah.ir.manteghspinner", processBA, this.activityBA, this._activity, Float.valueOf(Common.Density), mostCurrent);
                this._activity.reinitializeForShell(this.activityBA, "activity");
            }
            initializeProcessGlobals();
            initializeGlobals();
            BA.LogInfo("** Activity (manteghspinner) Create, isFirst = " + isFirst + " **");
            processBA.raiseEvent2(null, true, "activity_create", false, Boolean.valueOf(isFirst));
            isFirst = false;
            if (this == mostCurrent) {
                processBA.setActivityPaused(false);
                BA.LogInfo("** Activity (manteghspinner) Resume **");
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
            manteghspinner.processBA.raiseEventFromUI(menuItem.getTitle(), this.eventName + "_click", new Object[0]);
            return true;
        }
    }

    public static Class<?> getObject() {
        return manteghspinner.class;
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
            Boolean bool = (Boolean) manteghspinner.processBA.raiseEvent2(manteghspinner.this._activity, false, "activity_keypress", false, Integer.valueOf(i));
            if (bool == null || bool.booleanValue()) {
                return true;
            }
            if (i != 4) {
                return false;
            }
            manteghspinner.this.finish();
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
            BA.LogInfo("** Activity (manteghspinner) Pause, UserClosed = " + this.activityBA.activity.isFinishing() + " **");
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
            if (manteghspinner.mostCurrent != null && manteghspinner.mostCurrent == this.activity.get()) {
                manteghspinner.processBA.setActivityPaused(false);
                BA.LogInfo("** Activity (manteghspinner) Resume **");
                manteghspinner.processBA.raiseEvent(manteghspinner.mostCurrent._activity, "activity_resume", (Object[]) null);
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
        mostCurrent._vw.Initialize(mostCurrent.activityBA, "vw");
        mostCurrent._panel1.AddView((View) mostCurrent._vw.getObject(), 0, 0, mostCurrent._panel1.getWidth(), mostCurrent._panel1.getHeight());
        PanelWrapper panelWrapper = mostCurrent._panel1;
        Colors colors = Common.Colors;
        panelWrapper.setColor(0);
        mostCurrent._spinner1.Add("بخش مورد نظر خود را انتخاب کنید");
        mostCurrent._spinner1.Add("منطق ۱ - منطق چیست - جلسه ۱");
        mostCurrent._spinner1.Add("منطق ۱ - سِمَت، مباحث و انواع منطق - جلسه ۲");
        mostCurrent._spinner1.Add("منطق ۱ - تاریخ منطق - جلسه ۳");
        mostCurrent._spinner1.Add("منطق ۱ - انواع لفظ - جلسه ۴");
        mostCurrent._spinner1.Add("منطق ۱ - مفهوم - جلسه ۵");
        mostCurrent._spinner1.Add("منطق ۱ - قواعد تعریف - جلسه ۶");
        mostCurrent._spinner1.Add("منطق ۱ - کلیات خمس - جلسه 7");
        mostCurrent._spinner1.Add("منطق ۱ - قضیه چیست - جلسه 8");
        mostCurrent._spinner1.Add("منطق ۱ - انواع استدلال - جلسه ۹");
        mostCurrent._spinner1.Add("منطق ۱ – استدلال غیر مباشر(استقرا٬ قیاس٬ تمثیل) – جلسه ۱۰");
        mostCurrent._spinner1.Add("منطق ۱ - شرایط قیاس اقترانی - جلسه ۱۱");
        mostCurrent._spinner1.Add("منطق ۱ - اقسام قیاس استثنایی - جلسه 12");
        mostCurrent._spinner1.Add("منطق ۱ - صناعات خمس و مبادی استدلال - جلسه ۱۳");
        mostCurrent._spinner1.Add("منطق ۱ - برهان - جلسه ۱۴");
        mostCurrent._spinner1.Add("منطق ۱ - مغالطه - جلسه ۱۵");
        mostCurrent._spinner1.Add("منطق ۱ - انواع مغالطه درونی ـ جلسه ۱۶");
        mostCurrent._spinner1.Add("منطق ۱ - انواع مغالطه بیرونی - جلسه ۱۷");
        mostCurrent._spinner1.Add("منطق ۱ - جدل - جلسه ۱۸");
        mostCurrent._spinner1.Add("منطق ۱ - خطابه و شعر - جلسه ۱۹");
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
        File file = Common.File;
        listViewWrapper.SetBackgroundImageNew(Common.LoadBitmap(File.getDirAssets(), "slide menu.jpg").getObject());
        LabelWrapper labelWrapper2 = listViewWrapper.getSingleLineLayout().Label;
        Gravity gravity = Common.Gravity;
        labelWrapper2.setGravity(17);
        LabelWrapper labelWrapper3 = listViewWrapper.getSingleLineLayout().Label;
        Colors colors3 = Common.Colors;
        labelWrapper3.setTextColor(-1);
        listViewWrapper.getSingleLineLayout().Label.setLeft(-5);
        listViewWrapper.getSingleLineLayout().Label.setTop(Common.PerXToCurrent(1.0f, mostCurrent.activityBA));
        listViewWrapper.AddSingleLine2(BA.ObjectToCharSequence(" "), 0);
        listViewWrapper.AddSingleLine2(BA.ObjectToCharSequence("ارتباط با ما از طریق ایمیل"), 1);
        listViewWrapper.AddSingleLine2(BA.ObjectToCharSequence("دیگر برنامه های ما"), 3);
        listViewWrapper.AddSingleLine2(BA.ObjectToCharSequence("نظر دادن به برنامه"), 4);
        listViewWrapper.AddSingleLine2(BA.ObjectToCharSequence("خروج"), 6);
        mostCurrent._sm.getMenu().AddView((View) listViewWrapper.getObject(), 0, 0, Common.PerXToCurrent(70.0f, mostCurrent.activityBA), Common.PerYToCurrent(100.0f, mostCurrent.activityBA));
        mostCurrent._panel1.setVisible(false);
        return "";
    }

    public static boolean _activity_keypress(int i) throws Exception {
        KeyCodes keyCodes = Common.KeyCodes;
        if (i != 4) {
            return false;
        }
        BA ba = processBA;
        amozesh amozeshVar = mostCurrent._amozesh;
        Common.StartActivity(ba, amozesh.getObject());
        mostCurrent._activity.Finish();
        return true;
    }

    public static String _activity_pause(boolean z) throws Exception {
        return "";
    }

    public static String _activity_resume() throws Exception {
        return "";
    }

    public static String _button1_click() throws Exception {
        mostCurrent._panel1.setVisible(true);
        mostCurrent._vw.Play();
        return "";
    }

    public static String _button2_click() throws Exception {
        mostCurrent._vw.Pause();
        return "";
    }

    public static String _button3_click() throws Exception {
        CharSequence charSequenceObjectToCharSequence = BA.ObjectToCharSequence("منبع آموزش ها سایت «حوزه مجازی مهندس طلبه» و فیلم\u200cهای کتاب منطق ۱ (منتظری مقدم) می باشد - http://onlinehawzah.com/منطق/ ");
        CharSequence charSequenceObjectToCharSequence2 = BA.ObjectToCharSequence(" ");
        File file = Common.File;
        int iMsgbox2 = Common.Msgbox2(charSequenceObjectToCharSequence, charSequenceObjectToCharSequence2, "بازگشت", "", "", Common.LoadBitmap(File.getDirAssets(), "msgbox4.png").getObject(), mostCurrent.activityBA);
        DialogResponse dialogResponse = Common.DialogResponse;
        if (iMsgbox2 == -1) {
        }
        return "";
    }

    public static String _button4_click() throws Exception {
        mostCurrent._vw.Pause();
        mostCurrent._activity.Finish();
        BA ba = processBA;
        amozesh amozeshVar = mostCurrent._amozesh;
        Common.StartActivity(ba, amozesh.getObject());
        return "";
    }

    public static String _globals() throws Exception {
        mostCurrent._sm = new SlidingMenuWrapper();
        mostCurrent._send = new Phone.Email();
        mostCurrent._p = new Phone.PhoneIntents();
        mostCurrent._spinner1 = new SpinnerWrapper();
        mostCurrent._vw = new VideoViewWrapper();
        mostCurrent._panel1 = new PanelWrapper();
        mostCurrent._button1 = new ButtonWrapper();
        mostCurrent._button2 = new ButtonWrapper();
        mostCurrent._button3 = new ButtonWrapper();
        mostCurrent._button4 = new ButtonWrapper();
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

    public static String _panel1_longclick() throws Exception {
        return "";
    }

    public static String _process_globals() throws Exception {
        return "";
    }

    public static String _spinner1_itemclick(int i, Object obj) throws Exception {
        switch (i) {
            case 1:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "https://hw19.cdn.asset.aparat.com/aparat-video/549ca7937f3db7ff36f0e196aeb9347311605507-480p__60011.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case 2:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "https://hw13.cdn.asset.aparat.com/aparat-video/75cb79e069d7501bfd23634ec46f67a411639489-480p__94427.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case 3:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "https://hw19.cdn.asset.aparat.com/aparat-video/2c52cdb4e250fd7d205b5b8fe91ad9a111648512-480p__40249.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case 4:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "https://hw7.cdn.asset.aparat.com/aparat-video/b40025af97578c6d9fec1360df0d1bcd11659507-480p__59636.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case 5:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "https://hw16.cdn.asset.aparat.com/aparat-video/892aaac9a7a671d2c76718e48816849911670613-480p__66914.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case 6:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "https://hw20.cdn.asset.aparat.com/aparat-video/dce1eeb9f78bb0a282c93f8cbf3bfc0111680601-480p__88855.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case 7:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "https://hw1.cdn.asset.aparat.com/aparat-video/8a5aeedf0c4bac2b852ccba51bf7061911718939-480p__65147.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case 8:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "https://hw4.cdn.asset.aparat.com/aparat-video/faa711fd107856b0119b21aa51fe59a411730020-480p__79352.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case 9:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "https://hw18.cdn.asset.aparat.com/aparat-video/e906fcaf1dcbd078f7ca69271b04c0d211740729-480p__85871.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case 10:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "https://hw19.cdn.asset.aparat.com/aparat-video/78426ade8c9fc714fd5a6a14e7b3930e11806247-480p__30078.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case 11:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "https://hw19.cdn.asset.aparat.com/aparat-video/8eb0afef4e53095019b9468725c54dd811817369-480p__65931.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case 12:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "https://hw19.cdn.asset.aparat.com/aparat-video/8eb0afef4e53095019b9468725c54dd811817369-480p__65931.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case 13:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "https://hw2.cdn.asset.aparat.com/aparat-video/8684d285678f0eb0004175cd4028275611863412-480p__54946.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_7 /* 14 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "https://hw13.cdn.asset.aparat.com/aparat-video/2c5f70e8de611d092806c8d0cdd6c63f11876067-480p__87078.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case 15:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "https://hw19.cdn.asset.aparat.com/aparat-video/f5513f6fae34532424eafb52858e00ed11888523-480p__87041.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case 16:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "https://hw6.cdn.asset.aparat.com/aparat-video/838393603e49e6e0568546ec5dd23bd611941033-480p__27615.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case 17:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "https://hw17.cdn.asset.aparat.com/aparat-video/d36618083c36847807f542df066bec6711954188-480p__26662.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_POUND /* 18 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "https://hw20.cdn.asset.aparat.com/aparat-video/a421f2e4b00fee97a953a8373c6e2e3c11964517-480p__41241.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case 19:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "https://hw16.cdn.asset.aparat.com/aparat-video/ad3c327d074aab5c09c5d66f1498c31b11975955-480p__57613.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
        }
        return "";
    }

    public static String _webview1_pagefinished(String str) throws Exception {
        Common.ProgressDialogHide();
        return "";
    }
}
