package saba.hawzah.ir;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.NotificationCompatApi21;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import anywheresoftware.b4a.B4AActivity;
import anywheresoftware.b4a.B4AMenuItem;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.Msgbox;
import anywheresoftware.b4a.inappbilling3.EtechInApp;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.keywords.constants.Colors;
import anywheresoftware.b4a.keywords.constants.Gravity;
import anywheresoftware.b4a.keywords.constants.KeyCodes;
import anywheresoftware.b4a.keywords.constants.TypefaceWrapper;
import anywheresoftware.b4a.objects.ActivityWrapper;
import anywheresoftware.b4a.objects.ButtonWrapper;
import anywheresoftware.b4a.objects.IbHelper;
import anywheresoftware.b4a.objects.IntentWrapper;
import anywheresoftware.b4a.objects.LabelWrapper;
import anywheresoftware.b4a.objects.ListViewWrapper;
import anywheresoftware.b4a.objects.PanelWrapper;
import anywheresoftware.b4a.objects.ServiceHelper;
import anywheresoftware.b4a.objects.SlidingMenuWrapper;
import anywheresoftware.b4a.objects.Timer;
import anywheresoftware.b4a.objects.ViewWrapper;
import anywheresoftware.b4a.objects.drawable.BitmapDrawable;
import anywheresoftware.b4a.objects.streams.File;
import anywheresoftware.b4a.phone.Phone;
import anywheresoftware.b4a.samples.httputils2.httputils2service;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class homefree extends Activity implements B4AActivity {
    static boolean afterFirstLayout = false;
    public static final boolean fullScreen = true;
    public static final boolean includeTitle = false;
    public static homefree mostCurrent;
    public static WeakReference<Activity> previousOne;
    public static BA processBA;
    ActivityWrapper _activity;
    BA activityBA;
    BALayout layout;
    ArrayList<B4AMenuItem> menuItems;
    static boolean isFirst = true;
    private static boolean processGlobalsRun = false;
    public static EtechInApp _payment = null;
    public static Phone.PhoneId _id = null;
    public static boolean _pardakht = false;
    public static String _rsacode = "";
    public static Timer _tim = null;
    public static int _ext = 0;
    private Boolean onKeySubExist = null;
    private Boolean onKeyUpSubExist = null;
    public Common __c = null;
    public ListViewWrapper _listview1 = null;
    public ButtonWrapper _button1 = null;
    public ButtonWrapper _button2 = null;
    public Phone.PhoneIntents _p = null;
    public SlidingMenuWrapper _sm = null;
    public Phone.Email _send = null;
    public httputils2service _httputils2service = null;
    public main _main = null;
    public starter _starter = null;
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
            processBA = new BA(getApplicationContext(), null, null, "saba.hawzah.ir", "saba.hawzah.ir.homefree");
            processBA.loadHtSubs(getClass());
            BALayout.setDeviceScale(getApplicationContext().getResources().getDisplayMetrics().density);
        } else if (previousOne != null && (activity = previousOne.get()) != null && activity != this) {
            BA.LogInfo("Killing previous instance (homefree).");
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
            if (!homefree.afterFirstLayout && homefree.mostCurrent != null) {
                if (homefree.mostCurrent.layout.getWidth() == 0) {
                    BA.handler.postDelayed(this, 5L);
                    return;
                }
                homefree.mostCurrent.layout.getLayoutParams().height = homefree.mostCurrent.layout.getHeight();
                homefree.mostCurrent.layout.getLayoutParams().width = homefree.mostCurrent.layout.getWidth();
                homefree.afterFirstLayout = true;
                homefree.mostCurrent.afterFirstLayout();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void afterFirstLayout() {
        if (this == mostCurrent) {
            this.activityBA = new BA(this, this.layout, processBA, "saba.hawzah.ir", "saba.hawzah.ir.homefree");
            processBA.sharedProcessBA.activityBA = new WeakReference<>(this.activityBA);
            ViewWrapper.lastId = 0;
            this._activity = new ActivityWrapper(this.activityBA, "activity");
            Msgbox.isDismissing = false;
            if (BA.isShellModeRuntimeCheck(processBA)) {
                if (isFirst) {
                    processBA.raiseEvent2(null, true, "SHELL", false, new Object[0]);
                }
                processBA.raiseEvent2(null, true, "CREATE", true, "saba.hawzah.ir.homefree", processBA, this.activityBA, this._activity, Float.valueOf(Common.Density), mostCurrent);
                this._activity.reinitializeForShell(this.activityBA, "activity");
            }
            initializeProcessGlobals();
            initializeGlobals();
            BA.LogInfo("** Activity (homefree) Create, isFirst = " + isFirst + " **");
            processBA.raiseEvent2(null, true, "activity_create", false, Boolean.valueOf(isFirst));
            isFirst = false;
            if (this == mostCurrent) {
                processBA.setActivityPaused(false);
                BA.LogInfo("** Activity (homefree) Resume **");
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
            homefree.processBA.raiseEventFromUI(menuItem.getTitle(), this.eventName + "_click", new Object[0]);
            return true;
        }
    }

    public static Class<?> getObject() {
        return homefree.class;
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
            Boolean bool = (Boolean) homefree.processBA.raiseEvent2(homefree.this._activity, false, "activity_keypress", false, Integer.valueOf(i));
            if (bool == null || bool.booleanValue()) {
                return true;
            }
            if (i != 4) {
                return false;
            }
            homefree.this.finish();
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
            BA.LogInfo("** Activity (homefree) Pause, UserClosed = " + this.activityBA.activity.isFinishing() + " **");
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
            if (homefree.mostCurrent != null && homefree.mostCurrent == this.activity.get()) {
                homefree.processBA.setActivityPaused(false);
                BA.LogInfo("** Activity (homefree) Resume **");
                homefree.processBA.raiseEvent(homefree.mostCurrent._activity, "activity_resume", (Object[]) null);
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
        mostCurrent._activity.LoadLayout("Lhome", mostCurrent.activityBA);
        ActivityWrapper activityWrapper = mostCurrent._activity;
        File file = Common.File;
        activityWrapper.SetBackgroundImageNew(Common.LoadBitmap(File.getDirAssets(), "Menu.jpg").getObject());
        ButtonWrapper buttonWrapper = mostCurrent._button1;
        Colors colors = Common.Colors;
        buttonWrapper.setColor(0);
        ButtonWrapper buttonWrapper2 = mostCurrent._button2;
        Colors colors2 = Common.Colors;
        buttonWrapper2.setColor(0);
        mostCurrent._listview1.AddSingleLine2(BA.ObjectToCharSequence("آموزش"), 1);
        mostCurrent._listview1.AddSingleLine2(BA.ObjectToCharSequence("موتور جستجوی پرسش و پاسخ دینی امین"), 2);
        mostCurrent._listview1.AddSingleLine2(BA.ObjectToCharSequence("بانک سوالات امتحانی حوزه های علمیه"), 3);
        mostCurrent._listview1.AddSingleLine2(BA.ObjectToCharSequence("سایت های رسمی مراجع عظام"), 9);
        mostCurrent._listview1.AddSingleLine2(BA.ObjectToCharSequence("منابع"), 7);
        mostCurrent._listview1.AddSingleLine2(BA.ObjectToCharSequence("***   نسخه طلایی   ***"), 13);
        mostCurrent._listview1.AddSingleLine2(BA.ObjectToCharSequence("رأی دادن به برنامه"), 10);
        mostCurrent._listview1.AddSingleLine2(BA.ObjectToCharSequence("دیگر برنامه های ما"), 11);
        mostCurrent._listview1.AddSingleLine2(BA.ObjectToCharSequence("خروج"), 12);
        LabelWrapper labelWrapper = mostCurrent._listview1.getSingleLineLayout().Label;
        Colors colors3 = Common.Colors;
        labelWrapper.setTextColor(-16777216);
        mostCurrent._listview1.getSingleLineLayout().Label.setTextSize(12.0f);
        LabelWrapper labelWrapper2 = mostCurrent._listview1.getSingleLineLayout().Label;
        TypefaceWrapper typefaceWrapper = Common.Typeface;
        labelWrapper2.setTypeface(TypefaceWrapper.LoadFromAssets("BTitrBd.ttf"));
        LabelWrapper labelWrapper3 = mostCurrent._listview1.getSingleLineLayout().Label;
        Gravity gravity = Common.Gravity;
        labelWrapper3.setGravity(17);
        BitmapDrawable bitmapDrawable = new BitmapDrawable();
        File file2 = Common.File;
        bitmapDrawable.Initialize(Common.LoadBitmap(File.getDirAssets(), "button.png").getObject());
        mostCurrent._listview1.getSingleLineLayout().Background = bitmapDrawable.getObject();
        LabelWrapper labelWrapper4 = mostCurrent._listview1.getSingleLineLayout().Label;
        Gravity gravity2 = Common.Gravity;
        labelWrapper4.setGravity(17);
        mostCurrent._listview1.getSingleLineLayout().setItemHeight(Common.DipToCurrent(56));
        mostCurrent._activity.LoadLayout("Lsm", mostCurrent.activityBA);
        mostCurrent._sm.Initialize(mostCurrent.activityBA, "sm");
        mostCurrent._sm.setBehindOffset(Common.PerXToCurrent(40.0f, mostCurrent.activityBA));
        SlidingMenuWrapper slidingMenuWrapper = mostCurrent._sm;
        SlidingMenuWrapper slidingMenuWrapper2 = mostCurrent._sm;
        slidingMenuWrapper.setMode(SlidingMenuWrapper.RIGHT);
        PanelWrapper menu = mostCurrent._sm.getMenu();
        Colors colors4 = Common.Colors;
        menu.setColor(Colors.ARGB(225, 181, 205, 205));
        ListViewWrapper listViewWrapper = new ListViewWrapper();
        listViewWrapper.Initialize(mostCurrent.activityBA, "lv");
        listViewWrapper.getSingleLineLayout().Label.setTextSize(14.0f);
        LabelWrapper labelWrapper5 = listViewWrapper.getSingleLineLayout().Label;
        TypefaceWrapper typefaceWrapper2 = Common.Typeface;
        labelWrapper5.setTypeface(TypefaceWrapper.LoadFromAssets("BTitrBd.ttf"));
        File file3 = Common.File;
        listViewWrapper.SetBackgroundImageNew(Common.LoadBitmap(File.getDirAssets(), "slide menu.jpg").getObject());
        LabelWrapper labelWrapper6 = listViewWrapper.getSingleLineLayout().Label;
        Gravity gravity3 = Common.Gravity;
        labelWrapper6.setGravity(17);
        LabelWrapper labelWrapper7 = listViewWrapper.getSingleLineLayout().Label;
        Colors colors5 = Common.Colors;
        labelWrapper7.setTextColor(-1);
        listViewWrapper.getSingleLineLayout().Label.setLeft(-5);
        listViewWrapper.getSingleLineLayout().Label.setTop(Common.PerXToCurrent(1.0f, mostCurrent.activityBA));
        listViewWrapper.AddSingleLine2(BA.ObjectToCharSequence(" "), 0);
        listViewWrapper.AddSingleLine2(BA.ObjectToCharSequence("ارتباط با ما از طریق ایمیل"), 1);
        listViewWrapper.AddSingleLine2(BA.ObjectToCharSequence("دیگر برنامه های ما"), 3);
        listViewWrapper.AddSingleLine2(BA.ObjectToCharSequence("نظر دادن به برنامه"), 4);
        listViewWrapper.AddSingleLine2(BA.ObjectToCharSequence("خرید نسخه طلایی"), 5);
        listViewWrapper.AddSingleLine2(BA.ObjectToCharSequence("خروج"), 6);
        mostCurrent._sm.getMenu().AddView((View) listViewWrapper.getObject(), 0, 0, Common.PerXToCurrent(70.0f, mostCurrent.activityBA), Common.PerYToCurrent(100.0f, mostCurrent.activityBA));
        _payment.Initialize(processBA, "pardakht", _rsacode);
        File file4 = Common.File;
        File file5 = Common.File;
        if (!File.Exists(File.getDirInternal(), "Success-payhoze.txt")) {
            File file6 = Common.File;
            File file7 = Common.File;
            if (!File.Exists(File.getDirDefaultExternal(), "Success-payhoze.txt")) {
                return "";
            }
        }
        mostCurrent._activity.Finish();
        Common.StartActivity(processBA, "Home");
        return "";
    }

    public static boolean _activity_keypress(int i) throws Exception {
        KeyCodes keyCodes = Common.KeyCodes;
        if (i == 4 && _ext == 1) {
            Common.ExitApplication();
            return false;
        }
        KeyCodes keyCodes2 = Common.KeyCodes;
        if (i != 4 || _ext != 0) {
            return false;
        }
        Common.ToastMessageShow(BA.ObjectToCharSequence("برای خروج مجددا کلید بازگشت را فشار دهید"), false);
        _ext = 1;
        _tim.Initialize(processBA, "tim", 2000L);
        _tim.setEnabled(true);
        return true;
    }

    public static String _activity_pause(boolean z) throws Exception {
        return "";
    }

    public static String _activity_resume() throws Exception {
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

    public static boolean _checkconnection() throws Exception {
        new Phone();
        if (Phone.GetDataState().equals("CONNECTED") || Phone.GetSettings("wifi_on").equals(BA.NumberToString(1))) {
            return true;
        }
        return (Phone.GetDataState().equals("DISCONNECTED") || Phone.GetDataState().equals("SUSPENDED")) ? false : true;
    }

    public static String _globals() throws Exception {
        mostCurrent._listview1 = new ListViewWrapper();
        mostCurrent._button1 = new ButtonWrapper();
        mostCurrent._button2 = new ButtonWrapper();
        mostCurrent._p = new Phone.PhoneIntents();
        mostCurrent._sm = new SlidingMenuWrapper();
        mostCurrent._send = new Phone.Email();
        _ext = 0;
        return "";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static String _listview1_itemclick(int i, Object obj) throws Exception {
        switch (BA.switchObjectToInt(obj, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13)) {
            case 0:
                if (_checkconnection()) {
                    File file = Common.File;
                    File file2 = Common.File;
                    if (!File.Exists(File.getDirInternal(), "fileamozesh.txt")) {
                        File file3 = Common.File;
                        File file4 = Common.File;
                        File.WriteString(File.getDirInternal(), "fileamozesh.txt", "0");
                    }
                    File file5 = Common.File;
                    File file6 = Common.File;
                    int i2 = (int) Double.parseDouble(File.ReadString(File.getDirInternal(), "fileamozesh.txt"));
                    if (i2 < 5) {
                        mostCurrent._activity.Finish();
                        Common.StartActivity(processBA, "Amozesh");
                        File file7 = Common.File;
                        File file8 = Common.File;
                        File.WriteString(File.getDirInternal(), "fileamozesh.txt", BA.NumberToString(i2 + 1));
                    } else {
                        Common.Msgbox(BA.ObjectToCharSequence("شما می توانید تنها برای 5 بار از بخش آموزش به صورت رایگان استفاده نمایید و برای استفاده دائم از این قابلیت باید نسخه طلایی برنامه را خریداری نمایید"), BA.ObjectToCharSequence("*** توجه ***"), mostCurrent.activityBA);
                    }
                } else {
                    Common.Msgbox(BA.ObjectToCharSequence("لطفاً از اتصال تلفن همراه به اینترنت مطمئن شوید زیرا برای استفاده از این بخش باید به اینترنت متصل باشید "), BA.ObjectToCharSequence(""), mostCurrent.activityBA);
                }
                return "";
            case 1:
                if (_checkconnection()) {
                    mostCurrent._activity.Finish();
                    Common.StartActivity(processBA, "samin");
                } else {
                    Common.ToastMessageShow(BA.ObjectToCharSequence("دستگاه به اینترنت متصل نیست . برای استفاده از این بخش ابتدا دستگاه خود را به اینترنت متصل نمایید"), false);
                }
                return "";
            case 2:
                if (_checkconnection()) {
                    File file9 = Common.File;
                    File file10 = Common.File;
                    if (!File.Exists(File.getDirInternal(), "filenemonesoal.txt")) {
                        File file11 = Common.File;
                        File file12 = Common.File;
                        File.WriteString(File.getDirInternal(), "filenemonesoal.txt", "0");
                    }
                    File file13 = Common.File;
                    File file14 = Common.File;
                    int i3 = (int) Double.parseDouble(File.ReadString(File.getDirInternal(), "filenemonesoal.txt"));
                    if (i3 < 5) {
                        mostCurrent._activity.Finish();
                        Common.StartActivity(processBA, "nemonesoal");
                        File file15 = Common.File;
                        File file16 = Common.File;
                        File.WriteString(File.getDirInternal(), "filenemonesoal.txt", BA.NumberToString(i3 + 1));
                    } else {
                        Common.Msgbox(BA.ObjectToCharSequence("شما می توانید تنها برای 5 بار از بخش بانک سوالات امتحانی به صورت رایگان استفاده نمایید و برای استفاده دائم از این قابلیت باید نسخه طلایی برنامه را خریداری نمایید"), BA.ObjectToCharSequence("*** توجه ***"), mostCurrent.activityBA);
                    }
                } else {
                    Common.Msgbox(BA.ObjectToCharSequence("لطفاً از اتصال تلفن همراه به اینترنت مطمئن شوید زیرا برای استفاده از این بخش باید به اینترنت متصل باشید "), BA.ObjectToCharSequence(""), mostCurrent.activityBA);
                }
                return "";
            case 3:
                mostCurrent._activity.Finish();
                Common.StartActivity(processBA, "porseshvapasokh");
                return "";
            case 4:
                File file17 = Common.File;
                File file18 = Common.File;
                if (!File.Exists(File.getDirInternal(), "fileganjine.txt")) {
                    File file19 = Common.File;
                    File file20 = Common.File;
                    File.WriteString(File.getDirInternal(), "fileganjine.txt", "0");
                }
                File file21 = Common.File;
                File file22 = Common.File;
                int i4 = (int) Double.parseDouble(File.ReadString(File.getDirInternal(), "fileganjine.txt"));
                if (i4 < 5) {
                    mostCurrent._activity.Finish();
                    Common.StartActivity(processBA, "ganjine");
                    File file23 = Common.File;
                    File file24 = Common.File;
                    File.WriteString(File.getDirInternal(), "fileganjine.txt", BA.NumberToString(i4 + 1));
                } else {
                    Common.Msgbox(BA.ObjectToCharSequence("شما می توانید تنها برای 5 بار از بخش گنجینه معارف به صورت رایگان استفاده نمایید و برای استفاده دائم از این قابلیت باید نسخه طلایی برنامه را خریداری نمایید"), BA.ObjectToCharSequence("*** توجه ***"), mostCurrent.activityBA);
                }
                return "";
            case 5:
                mostCurrent._activity.Finish();
                Common.StartActivity(processBA, "ahadis");
                return "";
            case 6:
                mostCurrent._activity.Finish();
                Common.StartActivity(processBA, NotificationCompatApi21.CATEGORY_CALL);
                return "";
            case 7:
                mostCurrent._activity.Finish();
                Common.StartActivity(processBA, "book");
                return "";
            case 8:
                if (_checkconnection()) {
                    mostCurrent._activity.Finish();
                    Common.StartActivity(processBA, "maraje");
                } else {
                    Common.ToastMessageShow(BA.ObjectToCharSequence("دستگاه به اینترنت متصل نیست . برای استفاده از این بخش ابتدا دستگاه خود را به اینترنت متصل نمایید"), false);
                }
                return "";
            case 9:
                IntentWrapper intentWrapper = new IntentWrapper();
                intentWrapper.Initialize(IntentWrapper.ACTION_EDIT, "bazaar://details?id=saba.hawzah.ir");
                Common.StartActivity(processBA, intentWrapper.getObject());
                return "";
            case 10:
                BA ba = processBA;
                Phone.PhoneIntents phoneIntents = mostCurrent._p;
                Common.StartActivity(ba, Phone.PhoneIntents.OpenBrowser("http://cafebazaar.ir/developer/sabarayaneh"));
                return "";
            case 11:
                Common.ExitApplication();
                return "";
            case 12:
                if (!_pardakht) {
                    Common.Msgbox(BA.ObjectToCharSequence("مشکلی پیش اومد"), BA.ObjectToCharSequence("خطا"), mostCurrent.activityBA);
                    return "";
                }
                _payment.RequestPayment(processBA, "hawzah", IbHelper.ITEM_TYPE_INAPP, BA.ObjectToString(_id));
                return "";
            default:
                return "";
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static String _lv_itemclick(int i, Object obj) throws Exception {
        switch (BA.switchObjectToInt(obj, 1, 2, 3, 4, 5, 6)) {
            case 0:
                mostCurrent._send.To.Add("mohamadsefidi2012@gmail.com");
                mostCurrent._send.Subject = "سامانه هوشمند حوزه علمیه";
                Common.StartActivity(processBA, mostCurrent._send.GetIntent());
                return "";
            case 1:
            default:
                return "";
            case 2:
                BA ba = processBA;
                Phone.PhoneIntents phoneIntents = mostCurrent._p;
                Common.StartActivity(ba, Phone.PhoneIntents.OpenBrowser("http://cafebazaar.ir/developer/sabarayaneh"));
                return "";
            case 3:
                IntentWrapper intentWrapper = new IntentWrapper();
                intentWrapper.Initialize(IntentWrapper.ACTION_EDIT, "bazaar://details?id=saba.hawzah.ir");
                Common.StartActivity(processBA, intentWrapper.getObject());
                return "";
            case 4:
                if (!_pardakht) {
                    Common.Msgbox(BA.ObjectToCharSequence("مشکلی پیش اومد"), BA.ObjectToCharSequence("خطا"), mostCurrent.activityBA);
                    return "";
                }
                _payment.RequestPayment(processBA, "hawzah", IbHelper.ITEM_TYPE_INAPP, BA.ObjectToString(_id));
                return "";
            case 5:
                Common.ExitApplication();
                return "";
        }
    }

    public static String _pardakht_billingsupported(boolean z, String str) throws Exception {
        _pardakht = z;
        return "";
    }

    public static String _pardakht_purchasecompleted(boolean z, EtechInApp.Prchase prchase) throws Exception {
        if (z) {
            Common.ToastMessageShow(BA.ObjectToCharSequence("ممنونیم خرید انجام شد"), false);
            File file = Common.File;
            File file2 = Common.File;
            File.WriteString(File.getDirInternal(), "Success-payhoze.txt", "paysuccess");
            mostCurrent._activity.Finish();
            Common.StartActivity(processBA, "Home");
            return "";
        }
        Common.ToastMessageShow(BA.ObjectToCharSequence("خرید انجام نشد"), false);
        return "";
    }

    public static String _process_globals() throws Exception {
        _payment = new EtechInApp();
        _id = new Phone.PhoneId();
        _pardakht = false;
        _rsacode = "MIHNMA0GCSqGSIb3DQEBAQUAA4G7ADCBtwKBrwC/4b9n/2pK4iQNXQiifg8GHrFF/owvuog/nNYrOBT7SOiwlZtxUsuWPn8RZe2L22jiXei0+hEMTJiydbOi1LymLoC1DVZkxCQR7boQbY1Zd437JFkxLUS3L2IajUcsLO0+67ukHdxhFLXZouWeEfkDWVladkWXkRQoBYq2XZomOGj5A0UTkDB156OT0wSAXAbBrCCyJeUGBH24vYXdW7n9VCWbXzpKQ8Wht3bhVDMCAwEAAQ==";
        _tim = new Timer();
        return "";
    }

    public static String _tim_tick() throws Exception {
        _ext = 0;
        _tim.setEnabled(false);
        return "";
    }
}
