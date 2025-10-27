package ir.worlds.history;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.B4AActivity;
import anywheresoftware.b4a.B4AMenuItem;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.Msgbox;
import anywheresoftware.b4a.ariagplib.AriaMarkets;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.keywords.constants.Colors;
import anywheresoftware.b4a.keywords.constants.Gravity;
import anywheresoftware.b4a.keywords.constants.KeyCodes;
import anywheresoftware.b4a.keywords.constants.TypefaceWrapper;
import anywheresoftware.b4a.objects.ActivityWrapper;
import anywheresoftware.b4a.objects.ButtonWrapper;
import anywheresoftware.b4a.objects.CompoundButtonWrapper;
import anywheresoftware.b4a.objects.ImageViewWrapper;
import anywheresoftware.b4a.objects.LabelWrapper;
import anywheresoftware.b4a.objects.PanelWrapper;
import anywheresoftware.b4a.objects.SeekBarWrapper;
import anywheresoftware.b4a.objects.ServiceHelper;
import anywheresoftware.b4a.objects.SpinnerWrapper;
import anywheresoftware.b4a.objects.StringUtils;
import anywheresoftware.b4a.objects.ViewWrapper;
import de.amberhome.navdrawer.NavigationDrawer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class settings extends Activity implements B4AActivity {
    static boolean afterFirstLayout = false;
    public static final boolean fullScreen = true;
    public static final boolean includeTitle = false;
    public static settings mostCurrent;
    public static WeakReference<Activity> previousOne;
    public static BA processBA;
    ActivityWrapper _activity;
    BA activityBA;
    BALayout layout;
    ArrayList<B4AMenuItem> menuItems;
    static boolean isFirst = true;
    private static boolean processGlobalsRun = false;
    public static String _bg = "";
    public static String _bg1 = "";
    private Boolean onKeySubExist = null;
    private Boolean onKeyUpSubExist = null;
    public Common __c = null;
    public LabelWrapper _label9 = null;
    public SeekBarWrapper _seekbar1 = null;
    public SpinnerWrapper _spinner1 = null;
    public ButtonWrapper _button3 = null;
    public LabelWrapper _label1 = null;
    public ButtonWrapper _button1 = null;
    public LabelWrapper _label2 = null;
    public ButtonWrapper _button2 = null;
    public LabelWrapper _label3 = null;
    public StringUtils _stu = null;
    public LabelWrapper _label5 = null;
    public LabelWrapper _label7 = null;
    public CompoundButtonWrapper.CheckBoxWrapper _checkbox1 = null;
    public ButtonWrapper _button4 = null;
    public NavigationDrawer _navi = null;
    public PanelWrapper _pcantent = null;
    public ButtonWrapper _button13 = null;
    public ButtonWrapper _button14 = null;
    public ButtonWrapper _button7 = null;
    public ImageViewWrapper _imageviewp = null;
    public ButtonWrapper _button8 = null;
    public ButtonWrapper _button6 = null;
    public ImageViewWrapper _imageviewl = null;
    public main _main = null;
    public home _home = null;
    public aboutus _aboutus = null;
    public content _content = null;
    public contactus _contactus = null;
    public changefontbylabelsize _changefontbylabelsize = null;
    public page _page = null;
    public starter _starter = null;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) throws SecurityException {
        Activity activity;
        super.onCreate(bundle);
        if (isFirst) {
            processBA = new BA(getApplicationContext(), null, null, "ir.worlds.history", "ir.worlds.history.settings");
            processBA.loadHtSubs(getClass());
            BALayout.setDeviceScale(getApplicationContext().getResources().getDisplayMetrics().density);
        } else if (previousOne != null && (activity = previousOne.get()) != null && activity != this) {
            BA.LogInfo("Killing previous instance (settings).");
            activity.finish();
        }
        processBA.runHook("oncreate", this, null);
        getWindow().requestFeature(1);
        getWindow().setFlags(1024, 1024);
        mostCurrent = this;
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
            if (!settings.afterFirstLayout && settings.mostCurrent != null) {
                if (settings.mostCurrent.layout.getWidth() == 0) {
                    BA.handler.postDelayed(this, 5L);
                    return;
                }
                settings.mostCurrent.layout.getLayoutParams().height = settings.mostCurrent.layout.getHeight();
                settings.mostCurrent.layout.getLayoutParams().width = settings.mostCurrent.layout.getWidth();
                settings.afterFirstLayout = true;
                settings.mostCurrent.afterFirstLayout();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void afterFirstLayout() {
        if (this == mostCurrent) {
            this.activityBA = new BA(this, this.layout, processBA, "ir.worlds.history", "ir.worlds.history.settings");
            processBA.sharedProcessBA.activityBA = new WeakReference<>(this.activityBA);
            ViewWrapper.lastId = 0;
            this._activity = new ActivityWrapper(this.activityBA, "activity");
            Msgbox.isDismissing = false;
            if (BA.isShellModeRuntimeCheck(processBA)) {
                if (isFirst) {
                    processBA.raiseEvent2(null, true, "SHELL", false, new Object[0]);
                }
                processBA.raiseEvent2(null, true, "CREATE", true, "ir.worlds.history.settings", processBA, this.activityBA, this._activity, Float.valueOf(Common.Density), mostCurrent);
                this._activity.reinitializeForShell(this.activityBA, "activity");
            }
            initializeProcessGlobals();
            initializeGlobals();
            BA.LogInfo("** Activity (settings) Create, isFirst = " + isFirst + " **");
            processBA.raiseEvent2(null, true, "activity_create", false, Boolean.valueOf(isFirst));
            isFirst = false;
            if (this == mostCurrent) {
                processBA.setActivityPaused(false);
                BA.LogInfo("** Activity (settings) Resume **");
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
            settings.processBA.raiseEvent(menuItem.getTitle(), this.eventName + "_click", new Object[0]);
            return true;
        }
    }

    public static Class<?> getObject() {
        return settings.class;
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
            Boolean bool = (Boolean) settings.processBA.raiseEvent2(settings.this._activity, false, "activity_keypress", false, Integer.valueOf(i));
            if (bool == null || bool.booleanValue()) {
                return true;
            }
            if (i != 4) {
                return false;
            }
            settings.this.finish();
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
            BA.LogInfo("** Activity (settings) Pause, UserClosed = " + this.activityBA.activity.isFinishing() + " **");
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
            if (settings.mostCurrent != null && settings.mostCurrent == this.activity.get()) {
                settings.processBA.setActivityPaused(false);
                BA.LogInfo("** Activity (settings) Resume **");
                settings.processBA.raiseEvent(settings.mostCurrent._activity, "activity_resume", (Object[]) null);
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
        _slide();
        LabelWrapper labelWrapper = mostCurrent._label2;
        Colors colors = Common.Colors;
        labelWrapper.setTextColor(-1);
        LabelWrapper labelWrapper2 = mostCurrent._label2;
        TypefaceWrapper typefaceWrapper = Common.Typeface;
        labelWrapper2.setTypeface(TypefaceWrapper.LoadFromAssets("BRoyaBd.ttf"));
        LabelWrapper labelWrapper3 = mostCurrent._label2;
        Gravity gravity = Common.Gravity;
        labelWrapper3.setGravity(5);
        mostCurrent._label2.setText("تنظیمات");
        changefontbylabelsize changefontbylabelsizeVar = mostCurrent._changefontbylabelsize;
        changefontbylabelsize._fittolabelsize(mostCurrent.activityBA, mostCurrent._label2);
        mostCurrent._label9.setText("متن نمونه");
        mostCurrent._spinner1.AddAll(Common.ArrayToList(new String[]{"مشکی", "آبی", "زرد", "قرمز", "سفید"}));
        SpinnerWrapper spinnerWrapper = mostCurrent._spinner1;
        Colors colors2 = Common.Colors;
        spinnerWrapper.setTextColor(-16777216);
        mostCurrent._spinner1.setColor(-1381654);
        SpinnerWrapper spinnerWrapper2 = mostCurrent._spinner1;
        Colors colors3 = Common.Colors;
        spinnerWrapper2.setDropdownTextColor(-1);
        mostCurrent._label9.setTextSize(mostCurrent._seekbar1.getValue());
        LabelWrapper labelWrapper4 = mostCurrent._label9;
        home homeVar = mostCurrent._home;
        labelWrapper4.setTextSize((float) Double.parseDouble(home._s));
        LabelWrapper labelWrapper5 = mostCurrent._label9;
        home homeVar2 = mostCurrent._home;
        labelWrapper5.setTextColor((int) Double.parseDouble(home._c));
        LabelWrapper labelWrapper6 = mostCurrent._label9;
        Gravity gravity2 = Common.Gravity;
        labelWrapper6.setGravity(17);
        mostCurrent._button3.setText("ذخیره");
        ButtonWrapper buttonWrapper = mostCurrent._button3;
        TypefaceWrapper typefaceWrapper2 = Common.Typeface;
        buttonWrapper.setTypeface(TypefaceWrapper.LoadFromAssets("BRoyabd.ttf"));
        LabelWrapper labelWrapper7 = mostCurrent._label3;
        TypefaceWrapper typefaceWrapper3 = Common.Typeface;
        labelWrapper7.setTypeface(TypefaceWrapper.LoadFromAssets("BRoya.ttf"));
        LabelWrapper labelWrapper8 = mostCurrent._label5;
        TypefaceWrapper typefaceWrapper4 = Common.Typeface;
        labelWrapper8.setTypeface(TypefaceWrapper.LoadFromAssets("BRoya.ttf"));
        LabelWrapper labelWrapper9 = mostCurrent._label7;
        TypefaceWrapper typefaceWrapper5 = Common.Typeface;
        labelWrapper9.setTypeface(TypefaceWrapper.LoadFromAssets("BRoya.ttf"));
        LabelWrapper labelWrapper10 = mostCurrent._label3;
        Colors colors4 = Common.Colors;
        labelWrapper10.setTextColor(Colors.DarkGray);
        LabelWrapper labelWrapper11 = mostCurrent._label5;
        Colors colors5 = Common.Colors;
        labelWrapper11.setTextColor(Colors.DarkGray);
        LabelWrapper labelWrapper12 = mostCurrent._label7;
        Colors colors6 = Common.Colors;
        labelWrapper12.setTextColor(Colors.DarkGray);
        changefontbylabelsize changefontbylabelsizeVar2 = mostCurrent._changefontbylabelsize;
        changefontbylabelsize._fittolabelsize(mostCurrent.activityBA, mostCurrent._label3);
        changefontbylabelsize changefontbylabelsizeVar3 = mostCurrent._changefontbylabelsize;
        changefontbylabelsize._fittolabelsize(mostCurrent.activityBA, mostCurrent._label5);
        changefontbylabelsize changefontbylabelsizeVar4 = mostCurrent._changefontbylabelsize;
        changefontbylabelsize._fittolabelsize(mostCurrent.activityBA, mostCurrent._label7);
        LabelWrapper labelWrapper13 = mostCurrent._label3;
        Gravity gravity3 = Common.Gravity;
        labelWrapper13.setGravity(5);
        LabelWrapper labelWrapper14 = mostCurrent._label5;
        Gravity gravity4 = Common.Gravity;
        labelWrapper14.setGravity(5);
        LabelWrapper labelWrapper15 = mostCurrent._label7;
        Gravity gravity5 = Common.Gravity;
        labelWrapper15.setGravity(5);
        mostCurrent._label3.setText("اندازه قلم:");
        mostCurrent._label5.setText("رنگ:");
        mostCurrent._label7.setText("حالت مطالعه:");
        mostCurrent._button4.setText("بازگردانی به حالت پیشفرض");
        ButtonWrapper buttonWrapper2 = mostCurrent._button4;
        Gravity gravity6 = Common.Gravity;
        buttonWrapper2.setGravity(17);
        mostCurrent._button4.setTextSize(mostCurrent._label7.getTextSize());
        mostCurrent._checkbox1.setText("مطالعه در شب");
        CompoundButtonWrapper.CheckBoxWrapper checkBoxWrapper = mostCurrent._checkbox1;
        Colors colors7 = Common.Colors;
        checkBoxWrapper.setTextColor(-16777216);
        ButtonWrapper buttonWrapper3 = mostCurrent._button4;
        TypefaceWrapper typefaceWrapper6 = Common.Typeface;
        buttonWrapper3.setTypeface(TypefaceWrapper.LoadFromAssets("BRoya.ttf"));
        CompoundButtonWrapper.CheckBoxWrapper checkBoxWrapper2 = mostCurrent._checkbox1;
        TypefaceWrapper typefaceWrapper7 = Common.Typeface;
        checkBoxWrapper2.setTypeface(TypefaceWrapper.LoadFromAssets("BRoya.ttf"));
        LabelWrapper labelWrapper16 = mostCurrent._label9;
        TypefaceWrapper typefaceWrapper8 = Common.Typeface;
        labelWrapper16.setTypeface(TypefaceWrapper.LoadFromAssets("BRoya.ttf"));
        SeekBarWrapper seekBarWrapper = mostCurrent._seekbar1;
        home homeVar3 = mostCurrent._home;
        seekBarWrapper.setValue((int) Double.parseDouble(home._s));
        return "";
    }

    public static boolean _activity_keypress(int i) throws Exception {
        KeyCodes keyCodes = Common.KeyCodes;
        if (i == 4 && mostCurrent._navi.IsDrawerOpen2(mostCurrent._navi.GRAVITY_RIGHT)) {
            mostCurrent._navi.CloseDrawer2(mostCurrent._navi.GRAVITY_RIGHT);
            return true;
        }
        BA ba = mostCurrent.activityBA;
        home homeVar = mostCurrent._home;
        Common.StartActivity(ba, home.getObject());
        mostCurrent._activity.Finish();
        return false;
    }

    public static String _activity_pause(boolean z) throws Exception {
        return "";
    }

    public static String _activity_resume() throws Exception {
        return "";
    }

    public static String _button1_click() throws Exception {
        BA ba = mostCurrent.activityBA;
        home homeVar = mostCurrent._home;
        Common.StartActivity(ba, home.getObject());
        mostCurrent._activity.Finish();
        return "";
    }

    public static String _button13_click() throws Exception {
        new AriaMarkets().Cafebazaar_SafheNazar("ir.worlds.history");
        return "";
    }

    public static String _button14_click() throws Exception {
        BA ba = mostCurrent.activityBA;
        home homeVar = mostCurrent._home;
        Common.StartActivity(ba, home.getObject());
        mostCurrent._activity.Finish();
        return "";
    }

    public static String _button2_click() throws Exception {
        mostCurrent._navi.OpenDrawer2(mostCurrent._navi.GRAVITY_RIGHT);
        return "";
    }

    public static String _button3_click() throws Exception {
        home homeVar = mostCurrent._home;
        home._f._update1("size", BA.NumberToString(mostCurrent._label9.getTextSize()), "1");
        home homeVar2 = mostCurrent._home;
        home._f._update1("color", BA.NumberToString(mostCurrent._label9.getTextColor()), "1");
        settings settingsVar = mostCurrent;
        _bg = _bg1;
        Common.ToastMessageShow("تنظیمات انجام شد.", false);
        BA ba = mostCurrent.activityBA;
        home homeVar3 = mostCurrent._home;
        Common.StartActivity(ba, home.getObject());
        mostCurrent._activity.Finish();
        return "";
    }

    public static String _button4_click() throws Exception {
        LabelWrapper labelWrapper = mostCurrent._label9;
        Colors colors = Common.Colors;
        labelWrapper.setTextColor(-16777216);
        mostCurrent._label9.setTextSize(18.0f);
        LabelWrapper labelWrapper2 = mostCurrent._label9;
        Colors colors2 = Common.Colors;
        labelWrapper2.setColor(-1);
        mostCurrent._seekbar1.setValue(18);
        mostCurrent._checkbox1.setChecked(false);
        return "";
    }

    public static String _button6_click() throws Exception {
        Common.StartActivity(mostCurrent.activityBA, "contactus");
        mostCurrent._activity.Finish();
        return "";
    }

    public static String _button7_click() throws Exception {
        Common.ExitApplication();
        return "";
    }

    public static String _button8_click() throws Exception {
        new AriaMarkets().Cafebazaar_SafheBarname("ir.worlds.history");
        mostCurrent._activity.Finish();
        return "";
    }

    public static String _checkbox1_checkedchange(boolean z) throws Exception {
        if (mostCurrent._checkbox1.getChecked()) {
            LabelWrapper labelWrapper = mostCurrent._label9;
            Colors colors = Common.Colors;
            labelWrapper.setColor(-16777216);
            LabelWrapper labelWrapper2 = mostCurrent._label9;
            Colors colors2 = Common.Colors;
            labelWrapper2.setTextColor(-1);
            settings settingsVar = mostCurrent;
            _bg1 = "Colors.black";
            return "";
        }
        LabelWrapper labelWrapper3 = mostCurrent._label9;
        Colors colors3 = Common.Colors;
        labelWrapper3.setColor(-1);
        LabelWrapper labelWrapper4 = mostCurrent._label9;
        Colors colors4 = Common.Colors;
        labelWrapper4.setTextColor(-16777216);
        settings settingsVar2 = mostCurrent;
        _bg1 = "";
        return "";
    }

    public static String _globals() throws Exception {
        mostCurrent._label9 = new LabelWrapper();
        mostCurrent._seekbar1 = new SeekBarWrapper();
        mostCurrent._spinner1 = new SpinnerWrapper();
        mostCurrent._button3 = new ButtonWrapper();
        mostCurrent._label1 = new LabelWrapper();
        mostCurrent._button1 = new ButtonWrapper();
        mostCurrent._label2 = new LabelWrapper();
        mostCurrent._button2 = new ButtonWrapper();
        mostCurrent._label3 = new LabelWrapper();
        mostCurrent._stu = new StringUtils();
        mostCurrent._label5 = new LabelWrapper();
        mostCurrent._label7 = new LabelWrapper();
        settings settingsVar = mostCurrent;
        _bg1 = "";
        mostCurrent._checkbox1 = new CompoundButtonWrapper.CheckBoxWrapper();
        mostCurrent._button4 = new ButtonWrapper();
        mostCurrent._navi = new NavigationDrawer();
        mostCurrent._pcantent = new PanelWrapper();
        mostCurrent._button2 = new ButtonWrapper();
        mostCurrent._button13 = new ButtonWrapper();
        mostCurrent._button14 = new ButtonWrapper();
        mostCurrent._button7 = new ButtonWrapper();
        mostCurrent._imageviewp = new ImageViewWrapper();
        mostCurrent._button8 = new ButtonWrapper();
        mostCurrent._button6 = new ButtonWrapper();
        mostCurrent._imageviewl = new ImageViewWrapper();
        return "";
    }

    public static String _panelmenu_touch(int i, float f, float f2) throws Exception {
        return "";
    }

    public static String _process_globals() throws Exception {
        _bg = "";
        return "";
    }

    public static String _seekbar1_valuechanged(int i, boolean z) throws Exception {
        mostCurrent._label9.setTextSize(i);
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String _slide() throws Exception {
        mostCurrent._navi.Initialize2(mostCurrent.activityBA, "navi", (PanelWrapper) AbsObjectWrapper.ConvertToWrapper(new PanelWrapper(), (ViewGroup) mostCurrent._activity.getObject()), Common.PerXToCurrent(65.0f, mostCurrent.activityBA), mostCurrent._navi.GRAVITY_RIGHT);
        mostCurrent._navi.getNavigationPanel().LoadLayout("menusettings", mostCurrent.activityBA);
        mostCurrent._pcantent.Initialize(mostCurrent.activityBA, "");
        mostCurrent._navi.getContentPanel().AddView((View) mostCurrent._pcantent.getObject(), 0, 0, Common.PerXToCurrent(100.0f, mostCurrent.activityBA), Common.PerYToCurrent(100.0f, mostCurrent.activityBA));
        mostCurrent._pcantent.SendToBack();
        mostCurrent._pcantent.LoadLayout("setting", mostCurrent.activityBA);
        mostCurrent._imageviewp.setTop(Common.PerYToCurrent(5.0f, mostCurrent.activityBA));
        mostCurrent._button14.setTop(Common.PerYToCurrent(30.0f, mostCurrent.activityBA));
        mostCurrent._button13.setTop(Common.PerYToCurrent(38.0f, mostCurrent.activityBA));
        mostCurrent._button8.setTop(Common.PerYToCurrent(46.0f, mostCurrent.activityBA));
        mostCurrent._button6.setTop(Common.PerYToCurrent(54.0f, mostCurrent.activityBA));
        mostCurrent._button7.setTop(Common.PerYToCurrent(62.0f, mostCurrent.activityBA));
        mostCurrent._imageviewl.setTop(Common.PerYToCurrent(90.0f, mostCurrent.activityBA));
        return "";
    }

    public static String _spinner1_itemclick(int i, Object obj) throws Exception {
        switch (i) {
            case 0:
                LabelWrapper labelWrapper = mostCurrent._label9;
                Colors colors = Common.Colors;
                labelWrapper.setTextColor(-16777216);
                break;
            case 1:
                LabelWrapper labelWrapper2 = mostCurrent._label9;
                Colors colors2 = Common.Colors;
                labelWrapper2.setTextColor(Colors.Blue);
                break;
            case 2:
                LabelWrapper labelWrapper3 = mostCurrent._label9;
                Colors colors3 = Common.Colors;
                labelWrapper3.setTextColor(-256);
                break;
            case 3:
                LabelWrapper labelWrapper4 = mostCurrent._label9;
                Colors colors4 = Common.Colors;
                labelWrapper4.setTextColor(-65536);
                break;
            case 4:
                LabelWrapper labelWrapper5 = mostCurrent._label9;
                Colors colors5 = Common.Colors;
                labelWrapper5.setTextColor(-1);
                break;
        }
        return "";
    }
}
