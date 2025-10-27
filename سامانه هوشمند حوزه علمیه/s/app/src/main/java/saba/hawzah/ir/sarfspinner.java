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
public class sarfspinner extends Activity implements B4AActivity {
    static boolean afterFirstLayout = false;
    public static final boolean fullScreen = true;
    public static final boolean includeTitle = false;
    public static sarfspinner mostCurrent;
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
    public manteghspinner _manteghspinner = null;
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
            processBA = new BA(getApplicationContext(), null, null, "saba.hawzah.ir", "saba.hawzah.ir.sarfspinner");
            processBA.loadHtSubs(getClass());
            BALayout.setDeviceScale(getApplicationContext().getResources().getDisplayMetrics().density);
        } else if (previousOne != null && (activity = previousOne.get()) != null && activity != this) {
            BA.LogInfo("Killing previous instance (sarfspinner).");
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
            if (!sarfspinner.afterFirstLayout && sarfspinner.mostCurrent != null) {
                if (sarfspinner.mostCurrent.layout.getWidth() == 0) {
                    BA.handler.postDelayed(this, 5L);
                    return;
                }
                sarfspinner.mostCurrent.layout.getLayoutParams().height = sarfspinner.mostCurrent.layout.getHeight();
                sarfspinner.mostCurrent.layout.getLayoutParams().width = sarfspinner.mostCurrent.layout.getWidth();
                sarfspinner.afterFirstLayout = true;
                sarfspinner.mostCurrent.afterFirstLayout();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void afterFirstLayout() {
        if (this == mostCurrent) {
            this.activityBA = new BA(this, this.layout, processBA, "saba.hawzah.ir", "saba.hawzah.ir.sarfspinner");
            processBA.sharedProcessBA.activityBA = new WeakReference<>(this.activityBA);
            ViewWrapper.lastId = 0;
            this._activity = new ActivityWrapper(this.activityBA, "activity");
            Msgbox.isDismissing = false;
            if (BA.isShellModeRuntimeCheck(processBA)) {
                if (isFirst) {
                    processBA.raiseEvent2(null, true, "SHELL", false, new Object[0]);
                }
                processBA.raiseEvent2(null, true, "CREATE", true, "saba.hawzah.ir.sarfspinner", processBA, this.activityBA, this._activity, Float.valueOf(Common.Density), mostCurrent);
                this._activity.reinitializeForShell(this.activityBA, "activity");
            }
            initializeProcessGlobals();
            initializeGlobals();
            BA.LogInfo("** Activity (sarfspinner) Create, isFirst = " + isFirst + " **");
            processBA.raiseEvent2(null, true, "activity_create", false, Boolean.valueOf(isFirst));
            isFirst = false;
            if (this == mostCurrent) {
                processBA.setActivityPaused(false);
                BA.LogInfo("** Activity (sarfspinner) Resume **");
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
            sarfspinner.processBA.raiseEventFromUI(menuItem.getTitle(), this.eventName + "_click", new Object[0]);
            return true;
        }
    }

    public static Class<?> getObject() {
        return sarfspinner.class;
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
            Boolean bool = (Boolean) sarfspinner.processBA.raiseEvent2(sarfspinner.this._activity, false, "activity_keypress", false, Integer.valueOf(i));
            if (bool == null || bool.booleanValue()) {
                return true;
            }
            if (i != 4) {
                return false;
            }
            sarfspinner.this.finish();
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
            BA.LogInfo("** Activity (sarfspinner) Pause, UserClosed = " + this.activityBA.activity.isFinishing() + " **");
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
            if (sarfspinner.mostCurrent != null && sarfspinner.mostCurrent == this.activity.get()) {
                sarfspinner.processBA.setActivityPaused(false);
                BA.LogInfo("** Activity (sarfspinner) Resume **");
                sarfspinner.processBA.raiseEvent(sarfspinner.mostCurrent._activity, "activity_resume", (Object[]) null);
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
        mostCurrent._spinner1.Add("*** فیلم آموزشی کتاب «صرف ساده»- بخش اول ***");
        mostCurrent._spinner1.Add("مقدمه");
        mostCurrent._spinner1.Add("مقدمه-اشتقاق-تشخیص حروف اصلی وزاید- بخش 1");
        mostCurrent._spinner1.Add("مقدمه-اشتقاق-تشخیص حروف اصلی وزاید - بخش 2");
        mostCurrent._spinner1.Add("مقدمه-اشتقاق-تشخیص حروف اصلی وزاید - بخش 3");
        mostCurrent._spinner1.Add("وزن");
        mostCurrent._spinner1.Add("انواع کلمه-ادغام،اعلال,تخفیف همزه_الحاق - بخش 1");
        mostCurrent._spinner1.Add("انواع کلمه-ادغام،اعلال,تخفیف همزه_الحاق - بخش 2");
        mostCurrent._spinner1.Add("انواع کلمه-ادغام،اعلال,تخفیف همزه_الحاق - بخش 3");
        mostCurrent._spinner1.Add("تعریف وتقسیم فعل");
        mostCurrent._spinner1.Add("ماضی معلوم");
        mostCurrent._spinner1.Add("مضارع معلوم");
        mostCurrent._spinner1.Add("امر معلوم");
        mostCurrent._spinner1.Add("ماضی مجهول");
        mostCurrent._spinner1.Add("فعل متعدی به حرف جر - بخش 1");
        mostCurrent._spinner1.Add("فعل متعدی به حرف جر - بخش 2");
        mostCurrent._spinner1.Add("مضاعف");
        mostCurrent._spinner1.Add("مضاعف 2");
        mostCurrent._spinner1.Add("معتل");
        mostCurrent._spinner1.Add("معتل 2");
        mostCurrent._spinner1.Add("معتل 3");
        mostCurrent._spinner1.Add("اجوف");
        mostCurrent._spinner1.Add("ناقص");
        mostCurrent._spinner1.Add("لفیف");
        mostCurrent._spinner1.Add("مهموز");
        mostCurrent._spinner1.Add("مهموز 2");
        mostCurrent._spinner1.Add("خصوصیات فعل ماضی");
        mostCurrent._spinner1.Add("خصوصیات فعل مضارع");
        mostCurrent._spinner1.Add("*** فیلم آموزشی کتاب «صرف ساده»- بخش دوم ***");
        mostCurrent._spinner1.Add("خصوصیات فعل ماضی");
        mostCurrent._spinner1.Add("خصوصیات فعل مضارع 1");
        mostCurrent._spinner1.Add("خصوصیات فعل مضارع 2");
        mostCurrent._spinner1.Add("فعل ثلاثی مزید");
        mostCurrent._spinner1.Add("باب افعال");
        mostCurrent._spinner1.Add("باب افعال 2");
        mostCurrent._spinner1.Add("باب تفعیل");
        mostCurrent._spinner1.Add("باب مفاعله-باب افتعال 1");
        mostCurrent._spinner1.Add("باب افتعال 2");
        mostCurrent._spinner1.Add("باب انفعال-باب تفعّل");
        mostCurrent._spinner1.Add("باب تفاعل-باب افعلال");
        mostCurrent._spinner1.Add("باب استفعال-باب افعیلال");
        mostCurrent._spinner1.Add("فعل رباعی");
        mostCurrent._spinner1.Add("فعل منحوت-فعل غیر منصرف-فعل جامد-اسم فعل");
        mostCurrent._spinner1.Add("اسم-مقدمه");
        mostCurrent._spinner1.Add("تقسیمات اسم");
        mostCurrent._spinner1.Add("قواعد اعلال مخصوص اسم 1");
        mostCurrent._spinner1.Add("قواعد اعلال مخصوص اسم 2");
        mostCurrent._spinner1.Add("مصدر 1");
        mostCurrent._spinner1.Add("مصدر 2");
        mostCurrent._spinner1.Add("اسم فاعل");
        mostCurrent._spinner1.Add("اسم مفعول");
        mostCurrent._spinner1.Add("صفت مشبهه");
        mostCurrent._spinner1.Add("*** فیلم آموزشی کتاب «صرف ساده»- بخش سوم ***");
        mostCurrent._spinner1.Add("اسم مبالغه");
        mostCurrent._spinner1.Add("اسم تفضیل 1");
        mostCurrent._spinner1.Add("اسم تفضیل 2");
        mostCurrent._spinner1.Add("اسم مکان و اسم زمان");
        mostCurrent._spinner1.Add("اسم آلت");
        mostCurrent._spinner1.Add("مذکر و مونث");
        mostCurrent._spinner1.Add("علامت های تانیث");
        mostCurrent._spinner1.Add("یکسانی تذکیر و تانیث-جواز تذکیر و تانیث");
        mostCurrent._spinner1.Add("اسناد فعل به مونث");
        mostCurrent._spinner1.Add("مثنی");
        mostCurrent._spinner1.Add("جمع مذکر سالم");
        mostCurrent._spinner1.Add("جمع مونث سالم 1");
        mostCurrent._spinner1.Add("جمع مونث سالم 2");
        mostCurrent._spinner1.Add("جمع مکسر");
        mostCurrent._spinner1.Add("جمع قله و کثره");
        mostCurrent._spinner1.Add("جمع الجمع-منتهی الجموع-صیغه ی منتهی الجموع");
        mostCurrent._spinner1.Add("منسوب 1");
        mostCurrent._spinner1.Add("منسوب 2");
        mostCurrent._spinner1.Add("مصغر 1");
        mostCurrent._spinner1.Add("مصغر 2");
        mostCurrent._spinner1.Add("مصغر 3");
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
        CharSequence charSequenceObjectToCharSequence = BA.ObjectToCharSequence("منبع آموزش ها سایت «حوزه مجازی مهندس طلبه» و فیلم\u200cهای کتاب\u200c صرف ساده می باشد - http://onlinehawzah.com/صرف-ساده/ ");
        CharSequence charSequenceObjectToCharSequence2 = BA.ObjectToCharSequence(" ");
        File file = Common.File;
        int iMsgbox2 = Common.Msgbox2(charSequenceObjectToCharSequence, charSequenceObjectToCharSequence2, "بازگشت", "", "", Common.LoadBitmap(File.getDirAssets(), "msgbox1.png").getObject(), mostCurrent.activityBA);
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
            case 2:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf1/01/1-0-002.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case 3:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf1/02/2-1-049.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case 4:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf1/02/2-2-111.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case 5:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf1/02/2-3-345.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case 6:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf1/03/3-1-919.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case 7:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf1/04/4-1-201.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case 8:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf1/04/4-2-215.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case 9:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf1/04/4-3-004.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case 10:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf1/05/5-1-451.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case 11:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf1/06/6-1-212.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case 12:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf1/07/7-1-224.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case 13:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf1/08/8-1-222.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_7 /* 14 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf1/09/9-1-334.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case 15:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf1/10/10-1-997.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case 16:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf1/10/10-2-190.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case 17:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf1/11/11-1-234.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_POUND /* 18 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf1/12/12-1-231.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case 19:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf1/13/13-1-123.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_DPAD_DOWN /* 20 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf1/14/14-1-211.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_DPAD_LEFT /* 21 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf1/15/15-1-556.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_DPAD_RIGHT /* 22 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf1/16/16-1-667.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_DPAD_CENTER /* 23 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf1/17/17-1-101.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_VOLUME_UP /* 24 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf1/18/18-1-731.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_VOLUME_DOWN /* 25 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf1/19/19-1-887.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_POWER /* 26 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf1/20/20-1-663.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_CAMERA /* 27 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf1/21/21-1-293.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_CLEAR /* 28 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf1/22/22-1-294.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_B /* 30 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf2-on/low/01_low.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_C /* 31 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf2-on/low/02_low.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case 32:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf2-on/low/03_low.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_E /* 33 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf2-on/low/04_low.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_F /* 34 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf2-on/low/05_low.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_G /* 35 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf2-on/low/06_low.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_H /* 36 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf2-on/low/07_low.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_I /* 37 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf2-on/low/08_low.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_J /* 38 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf2-on/low/09_low.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_K /* 39 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf2-on/low/10_low.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_L /* 40 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf2-on/low/11_low.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_M /* 41 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf2-on/low/12_low.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_N /* 42 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf2-on/low/13_low.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_O /* 43 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf2-on/low/14_low.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_P /* 44 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf2-on/low/15_low.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_Q /* 45 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf2-on/low/16_low.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_R /* 46 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf2-on/low/17_low.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_S /* 47 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf2-on/low/18_low.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case 48:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf2-on/low/19_low.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_U /* 49 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf2-on/low/20_low.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_V /* 50 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf2-on/low/21_low.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_W /* 51 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf2-on/low/22_low.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_X /* 52 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf2-on/low/23_low.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_Z /* 54 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf3/sarf3-012-6030243.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_COMMA /* 55 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf3/sarf3-022-6030512.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_PERIOD /* 56 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf3/sarf3-032-6030521.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_ALT_LEFT /* 57 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf3/sarf3-042-6030182.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_ALT_RIGHT /* 58 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf3/sarf3-052-6030214.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_SHIFT_LEFT /* 59 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf3/sarf3-062-6030287.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_SHIFT_RIGHT /* 60 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf3/sarf3-072-6030185.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_TAB /* 61 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf3/sarf3-082-6030853.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_SPACE /* 62 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf3/sarf3-092-6030521.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_SYM /* 63 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf3/sarf3-102-6030555.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case 64:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf3/sarf3-112-6030771.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_ENVELOPE /* 65 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf3/sarf3-122-6030258.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_ENTER /* 66 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf3/sarf3-132-6030603.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_DEL /* 67 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf3/sarf3-142-6030222.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_GRAVE /* 68 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf3/sarf3-152-6030252.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_MINUS /* 69 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf3/sarf3-162-6030299.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_EQUALS /* 70 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf3/sarf3-172-6030555.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_LEFT_BRACKET /* 71 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf3/sarf3-182-6030211.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_RIGHT_BRACKET /* 72 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf3/sarf3-192-6030228.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_BACKSLASH /* 73 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf3/sarf3-202-6030603.mp4");
                Common.ToastMessageShow(BA.ObjectToCharSequence("درحال بارگزاری فیلم"), true);
                break;
            case KeyCodes.KEYCODE_SEMICOLON /* 74 */:
                mostCurrent._vw.Stop();
                mostCurrent._vw.LoadVideo("http", "http://dl.onlinehawzah.com/admin/movie/9011001/sarf3/sarf3-212-6030258.mp4");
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
