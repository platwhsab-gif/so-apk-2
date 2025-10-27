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
import anywheresoftware.b4a.agraham.reflection.Reflection;
import anywheresoftware.b4a.ariagplib.AriaMarkets;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.keywords.constants.Colors;
import anywheresoftware.b4a.keywords.constants.Gravity;
import anywheresoftware.b4a.keywords.constants.KeyCodes;
import anywheresoftware.b4a.keywords.constants.TypefaceWrapper;
import anywheresoftware.b4a.objects.ActivityWrapper;
import anywheresoftware.b4a.objects.ButtonWrapper;
import anywheresoftware.b4a.objects.ImageViewWrapper;
import anywheresoftware.b4a.objects.LabelWrapper;
import anywheresoftware.b4a.objects.PanelWrapper;
import anywheresoftware.b4a.objects.ScrollViewWrapper;
import anywheresoftware.b4a.objects.ServiceHelper;
import anywheresoftware.b4a.objects.ViewWrapper;
import anywheresoftware.b4a.objects.streams.File;
import anywheresoftware.b4a.sql.SQL;
import de.amberhome.navdrawer.NavigationDrawer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class content extends Activity implements B4AActivity {
    static boolean afterFirstLayout = false;
    public static final boolean fullScreen = true;
    public static final boolean includeTitle = false;
    public static content mostCurrent;
    public static WeakReference<Activity> previousOne;
    public static BA processBA;
    ActivityWrapper _activity;
    BA activityBA;
    BALayout layout;
    ArrayList<B4AMenuItem> menuItems;
    static boolean isFirst = true;
    private static boolean processGlobalsRun = false;
    public static int _id1 = 0;
    public static SQL.CursorWrapper _cu = null;
    public static SQL.CursorWrapper _cu2 = null;
    public static int _stop = 0;
    public static int _aval = 0;
    public static int _dovom = 0;
    public static String _farman = "";
    private Boolean onKeySubExist = null;
    private Boolean onKeyUpSubExist = null;
    public Common __c = null;
    public LabelWrapper _label1 = null;
    public ButtonWrapper _button1 = null;
    public LabelWrapper _label2 = null;
    public ButtonWrapper _button2 = null;
    public ScrollViewWrapper _scrollview1 = null;
    public PanelWrapper _panel1 = null;
    public LabelWrapper _label3 = null;
    public SQL _sql1 = null;
    public NavigationDrawer _navi = null;
    public PanelWrapper _pcantent = null;
    public ButtonWrapper _button3 = null;
    public ButtonWrapper _button4 = null;
    public ButtonWrapper _button5 = null;
    public ButtonWrapper _button7 = null;
    public ImageViewWrapper _imageviewp = null;
    public ButtonWrapper _button8 = null;
    public ButtonWrapper _button6 = null;
    public ImageViewWrapper _imageviewl = null;
    public ScrollViewWrapper _scr = null;
    public main _main = null;
    public home _home = null;
    public aboutus _aboutus = null;
    public contactus _contactus = null;
    public changefontbylabelsize _changefontbylabelsize = null;
    public settings _settings = null;
    public page _page = null;
    public starter _starter = null;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) throws SecurityException {
        Activity activity;
        super.onCreate(bundle);
        if (isFirst) {
            processBA = new BA(getApplicationContext(), null, null, "ir.worlds.history", "ir.worlds.history.content");
            processBA.loadHtSubs(getClass());
            BALayout.setDeviceScale(getApplicationContext().getResources().getDisplayMetrics().density);
        } else if (previousOne != null && (activity = previousOne.get()) != null && activity != this) {
            BA.LogInfo("Killing previous instance (content).");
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
            if (!content.afterFirstLayout && content.mostCurrent != null) {
                if (content.mostCurrent.layout.getWidth() == 0) {
                    BA.handler.postDelayed(this, 5L);
                    return;
                }
                content.mostCurrent.layout.getLayoutParams().height = content.mostCurrent.layout.getHeight();
                content.mostCurrent.layout.getLayoutParams().width = content.mostCurrent.layout.getWidth();
                content.afterFirstLayout = true;
                content.mostCurrent.afterFirstLayout();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void afterFirstLayout() {
        if (this == mostCurrent) {
            this.activityBA = new BA(this, this.layout, processBA, "ir.worlds.history", "ir.worlds.history.content");
            processBA.sharedProcessBA.activityBA = new WeakReference<>(this.activityBA);
            ViewWrapper.lastId = 0;
            this._activity = new ActivityWrapper(this.activityBA, "activity");
            Msgbox.isDismissing = false;
            if (BA.isShellModeRuntimeCheck(processBA)) {
                if (isFirst) {
                    processBA.raiseEvent2(null, true, "SHELL", false, new Object[0]);
                }
                processBA.raiseEvent2(null, true, "CREATE", true, "ir.worlds.history.content", processBA, this.activityBA, this._activity, Float.valueOf(Common.Density), mostCurrent);
                this._activity.reinitializeForShell(this.activityBA, "activity");
            }
            initializeProcessGlobals();
            initializeGlobals();
            BA.LogInfo("** Activity (content) Create, isFirst = " + isFirst + " **");
            processBA.raiseEvent2(null, true, "activity_create", false, Boolean.valueOf(isFirst));
            isFirst = false;
            if (this == mostCurrent) {
                processBA.setActivityPaused(false);
                BA.LogInfo("** Activity (content) Resume **");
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
            content.processBA.raiseEvent(menuItem.getTitle(), this.eventName + "_click", new Object[0]);
            return true;
        }
    }

    public static Class<?> getObject() {
        return content.class;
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
            Boolean bool = (Boolean) content.processBA.raiseEvent2(content.this._activity, false, "activity_keypress", false, Integer.valueOf(i));
            if (bool == null || bool.booleanValue()) {
                return true;
            }
            if (i != 4) {
                return false;
            }
            content.this.finish();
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
            BA.LogInfo("** Activity (content) Pause, UserClosed = " + this.activityBA.activity.isFinishing() + " **");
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
            if (content.mostCurrent != null && content.mostCurrent == this.activity.get()) {
                content.processBA.setActivityPaused(false);
                BA.LogInfo("** Activity (content) Resume **");
                content.processBA.raiseEvent(content.mostCurrent._activity, "activity_resume", (Object[]) null);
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

    /* JADX WARN: Multi-variable type inference failed */
    public static String _activity_create(boolean z) throws Exception {
        _slide();
        mostCurrent._label2.setText("فهرست");
        LabelWrapper labelWrapper = mostCurrent._label2;
        Colors colors = Common.Colors;
        labelWrapper.setTextColor(-1);
        LabelWrapper labelWrapper2 = mostCurrent._label2;
        TypefaceWrapper typefaceWrapper = Common.Typeface;
        labelWrapper2.setTypeface(TypefaceWrapper.LoadFromAssets("BRoyaBd.ttf"));
        LabelWrapper labelWrapper3 = mostCurrent._label2;
        Gravity gravity = Common.Gravity;
        labelWrapper3.setGravity(5);
        changefontbylabelsize changefontbylabelsizeVar = mostCurrent._changefontbylabelsize;
        changefontbylabelsize._fittolabelsize(mostCurrent.activityBA, mostCurrent._label2);
        _aval = 0;
        _dovom = 10;
        content contentVar = mostCurrent;
        _farman = "multipanel";
        SQL sql = mostCurrent._sql1;
        File file = Common.File;
        sql.Initialize(File.getDirInternal(), "multipanel.db", false);
        _cu.setObject(mostCurrent._sql1.ExecQuery("SELECT id , txt FROM tbl ORDER BY id LIMIT " + BA.NumberToString(_aval) + " , " + BA.NumberToString(_dovom) + ""));
        int rowCount = _cu.getRowCount() - 1;
        for (int i = 0; i <= rowCount; i = i + 0 + 1) {
            _cu.setPosition(i);
            PanelWrapper panelWrapper = new PanelWrapper();
            panelWrapper.Initialize(mostCurrent.activityBA, "p");
            mostCurrent._scr.getPanel().AddView((View) panelWrapper.getObject(), 0, _stop, Common.PerXToCurrent(100.0f, mostCurrent.activityBA), Common.PerYToCurrent(100.0f, mostCurrent.activityBA));
            _stop += Common.PerYToCurrent(11.0f, mostCurrent.activityBA);
            panelWrapper.LoadLayout("Contentdb", mostCurrent.activityBA);
            mostCurrent._label3.setText(_cu.GetString("txt"));
            LabelWrapper labelWrapper4 = mostCurrent._label3;
            TypefaceWrapper typefaceWrapper2 = Common.Typeface;
            labelWrapper4.setTypeface(TypefaceWrapper.LoadFromAssets("BRoyaBd.ttf"));
            LabelWrapper labelWrapper5 = mostCurrent._label3;
            Gravity gravity2 = Common.Gravity;
            labelWrapper5.setGravity(5);
            changefontbylabelsize changefontbylabelsizeVar2 = mostCurrent._changefontbylabelsize;
            changefontbylabelsize._fittolabelsize(mostCurrent.activityBA, mostCurrent._label3);
            LabelWrapper labelWrapper6 = mostCurrent._label3;
            Colors colors2 = Common.Colors;
            labelWrapper6.setTextColor(Colors.DarkGray);
            mostCurrent._panel1.setTag(Integer.valueOf(_cu.GetInt("id")));
            mostCurrent._scr.getPanel().setHeight(_stop);
        }
        Reflection reflection = new Reflection();
        reflection.RunStaticMethod("ir.adad.AdadB4APlugin", "createAdView", new Object[]{reflection.GetActivity(processBA), "bottom", "center"}, new String[]{"android.app.Activity", "java.lang.String", "java.lang.String"});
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

    public static String _button2_click() throws Exception {
        mostCurrent._navi.OpenDrawer2(mostCurrent._navi.GRAVITY_RIGHT);
        return "";
    }

    public static String _button3_click() throws Exception {
        new AriaMarkets().Cafebazaar_SafheNazar("ir.worlds.history");
        return "";
    }

    public static String _button4_click() throws Exception {
        BA ba = mostCurrent.activityBA;
        home homeVar = mostCurrent._home;
        Common.StartActivity(ba, home.getObject());
        mostCurrent._activity.Finish();
        return "";
    }

    public static String _button5_click() throws Exception {
        BA ba = mostCurrent.activityBA;
        settings settingsVar = mostCurrent._settings;
        Common.StartActivity(ba, settings.getObject());
        mostCurrent._activity.Finish();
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

    public static String _globals() throws Exception {
        mostCurrent._label1 = new LabelWrapper();
        mostCurrent._button1 = new ButtonWrapper();
        mostCurrent._label2 = new LabelWrapper();
        mostCurrent._button2 = new ButtonWrapper();
        mostCurrent._scrollview1 = new ScrollViewWrapper();
        mostCurrent._panel1 = new PanelWrapper();
        mostCurrent._label3 = new LabelWrapper();
        mostCurrent._sql1 = new SQL();
        _stop = Common.PerYToCurrent(0.0f, mostCurrent.activityBA);
        mostCurrent._navi = new NavigationDrawer();
        mostCurrent._pcantent = new PanelWrapper();
        mostCurrent._button2 = new ButtonWrapper();
        mostCurrent._button3 = new ButtonWrapper();
        mostCurrent._button4 = new ButtonWrapper();
        mostCurrent._button5 = new ButtonWrapper();
        mostCurrent._button7 = new ButtonWrapper();
        mostCurrent._imageviewp = new ImageViewWrapper();
        mostCurrent._button8 = new ButtonWrapper();
        mostCurrent._button6 = new ButtonWrapper();
        mostCurrent._imageviewl = new ImageViewWrapper();
        _aval = 0;
        _dovom = 0;
        content contentVar = mostCurrent;
        _farman = "";
        mostCurrent._scr = new ScrollViewWrapper();
        return "";
    }

    public static String _panel1_click() throws Exception {
        PanelWrapper panelWrapper = new PanelWrapper();
        panelWrapper.setObject((ViewGroup) Common.Sender(mostCurrent.activityBA));
        _id1 = (int) BA.ObjectToNumber(panelWrapper.getTag());
        BA ba = mostCurrent.activityBA;
        page pageVar = mostCurrent._page;
        Common.StartActivity(ba, page.getObject());
        return "";
    }

    public static String _panelmenu_touch(int i, float f, float f2) throws Exception {
        return "";
    }

    public static String _process_globals() throws Exception {
        _id1 = 0;
        _cu = new SQL.CursorWrapper();
        _cu2 = new SQL.CursorWrapper();
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String _scr_scrollchanged(int i) throws Exception {
        try {
            if (i == mostCurrent._scr.getPanel().getHeight() - mostCurrent._scr.getHeight()) {
                content contentVar = mostCurrent;
                if (_farman.equals("multipanel")) {
                    _aval += 10;
                    _dovom = _dovom;
                    _cu2.setObject(mostCurrent._sql1.ExecQuery("SELECT id , txt FROM tbl ORDER BY id LIMIT " + BA.NumberToString(_aval) + " , " + BA.NumberToString(_dovom) + ""));
                    int rowCount = _cu2.getRowCount() - 1;
                    for (int i2 = 0; i2 <= rowCount; i2 = i2 + 0 + 1) {
                        _cu2.setPosition(i2);
                        PanelWrapper panelWrapper = new PanelWrapper();
                        panelWrapper.Initialize(mostCurrent.activityBA, "p");
                        mostCurrent._scr.getPanel().AddView((View) panelWrapper.getObject(), 0, _stop, Common.PerXToCurrent(100.0f, mostCurrent.activityBA), Common.PerYToCurrent(100.0f, mostCurrent.activityBA));
                        _stop += Common.PerYToCurrent(11.0f, mostCurrent.activityBA);
                        panelWrapper.LoadLayout("Contentdb", mostCurrent.activityBA);
                        mostCurrent._label3.setText(_cu2.GetString("txt"));
                        LabelWrapper labelWrapper = mostCurrent._label3;
                        TypefaceWrapper typefaceWrapper = Common.Typeface;
                        labelWrapper.setTypeface(TypefaceWrapper.LoadFromAssets("BRoyaBd.ttf"));
                        LabelWrapper labelWrapper2 = mostCurrent._label3;
                        Gravity gravity = Common.Gravity;
                        labelWrapper2.setGravity(5);
                        changefontbylabelsize changefontbylabelsizeVar = mostCurrent._changefontbylabelsize;
                        changefontbylabelsize._fittolabelsize(mostCurrent.activityBA, mostCurrent._label3);
                        LabelWrapper labelWrapper3 = mostCurrent._label3;
                        Colors colors = Common.Colors;
                        labelWrapper3.setTextColor(Colors.DarkGray);
                        mostCurrent._panel1.setTag(Integer.valueOf(_cu2.GetInt("id")));
                        mostCurrent._scr.getPanel().setHeight(_stop);
                    }
                    content contentVar2 = mostCurrent;
                    _farman = "ss";
                    return "";
                }
                content contentVar3 = mostCurrent;
                _farman = "multipanel";
                return "";
            }
            return "";
        } catch (Exception e) {
            processBA.setLastException(e);
            Common.Log("2");
            return "";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String _slide() throws Exception {
        mostCurrent._navi.Initialize2(mostCurrent.activityBA, "navi", (PanelWrapper) AbsObjectWrapper.ConvertToWrapper(new PanelWrapper(), (ViewGroup) mostCurrent._activity.getObject()), Common.PerXToCurrent(65.0f, mostCurrent.activityBA), mostCurrent._navi.GRAVITY_RIGHT);
        mostCurrent._navi.getNavigationPanel().LoadLayout("menu", mostCurrent.activityBA);
        mostCurrent._navi.getNavigationPanel().BringToFront();
        mostCurrent._pcantent.Initialize(mostCurrent.activityBA, "");
        mostCurrent._navi.getContentPanel().AddView((View) mostCurrent._pcantent.getObject(), 0, 0, Common.PerXToCurrent(100.0f, mostCurrent.activityBA), Common.PerYToCurrent(100.0f, mostCurrent.activityBA));
        mostCurrent._pcantent.SendToBack();
        mostCurrent._pcantent.LoadLayout("content", mostCurrent.activityBA);
        mostCurrent._imageviewp.setTop(Common.PerYToCurrent(5.0f, mostCurrent.activityBA));
        mostCurrent._button4.setTop(Common.PerYToCurrent(30.0f, mostCurrent.activityBA));
        mostCurrent._button5.setTop(Common.PerYToCurrent(38.0f, mostCurrent.activityBA));
        mostCurrent._button3.setTop(Common.PerYToCurrent(46.0f, mostCurrent.activityBA));
        mostCurrent._button8.setTop(Common.PerYToCurrent(54.0f, mostCurrent.activityBA));
        mostCurrent._button6.setTop(Common.PerYToCurrent(62.0f, mostCurrent.activityBA));
        mostCurrent._button7.setTop(Common.PerYToCurrent(70.0f, mostCurrent.activityBA));
        mostCurrent._imageviewl.setTop(Common.PerYToCurrent(90.0f, mostCurrent.activityBA));
        return "";
    }
}
