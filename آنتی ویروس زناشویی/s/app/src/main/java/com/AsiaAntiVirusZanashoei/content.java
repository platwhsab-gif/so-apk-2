package com.AsiaAntiVirusZanashoei;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import anywheresoftware.b4a.B4AActivity;
import anywheresoftware.b4a.B4AMenuItem;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.Msgbox;
import anywheresoftware.b4a.agraham.reflection.Reflection;
import anywheresoftware.b4a.agraham.richstring.RichStringBuilder;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.keywords.constants.Colors;
import anywheresoftware.b4a.keywords.constants.Gravity;
import anywheresoftware.b4a.keywords.constants.KeyCodes;
import anywheresoftware.b4a.keywords.constants.TypefaceWrapper;
import anywheresoftware.b4a.object.XmlLayoutBuilder;
import anywheresoftware.b4a.objects.ActivityWrapper;
import anywheresoftware.b4a.objects.ButtonWrapper;
import anywheresoftware.b4a.objects.ImageViewWrapper;
import anywheresoftware.b4a.objects.IntentWrapper;
import anywheresoftware.b4a.objects.LabelWrapper;
import anywheresoftware.b4a.objects.NotificationWrapper;
import anywheresoftware.b4a.objects.PanelWrapper;
import anywheresoftware.b4a.objects.ScrollViewWrapper;
import anywheresoftware.b4a.objects.ServiceHelper;
import anywheresoftware.b4a.objects.StringUtils;
import anywheresoftware.b4a.objects.ViewWrapper;
import anywheresoftware.b4a.objects.drawable.CanvasWrapper;
import anywheresoftware.b4a.objects.streams.File;
import anywheresoftware.b4a.phone.Phone;
import anywheresoftware.b4a.sql.SQL;
import b4a.example.dateutils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class content extends Activity implements B4AActivity {
    static boolean afterFirstLayout;
    public static final boolean fullScreen = false;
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
    public static int _bac_target = 0;
    public static int _bac_t = 0;
    public static String _v5 = "";
    public static String _txt_global_all = "";
    public static int _top_i = 0;
    public static int _srl_mmm = 0;
    public static int _srl_me1 = 0;
    public static int _srl_me2 = 0;
    public static int _srl_me3 = 0;
    public static int _srl_menu1_tmp = 0;
    public static int _srl_menu2_tmp = 0;
    public static int _v6 = 0;
    public static byte[] _vvvvvvvvvvvvvvvv3 = null;
    private Boolean onKeySubExist = null;
    private Boolean onKeyUpSubExist = null;
    public Common __c = null;
    public XmlLayoutBuilder _vvvvvvvvvvvvvv1 = null;
    public ButtonWrapper _button2 = null;
    public LabelWrapper _label1 = null;
    public ButtonWrapper _button1 = null;
    public NotificationWrapper _vvv0 = null;
    public Phone.PhoneIntents _vvvv1 = null;
    public LabelWrapper _vvvvvvvvvvvvvvvv7 = null;
    public ScrollViewWrapper _scvtext = null;
    public StringUtils _vvvvvvvvvvvvvvvv6 = null;
    public File.InputStreamWrapper _vvvvvvvvvvvvvvvv4 = null;
    public CanvasWrapper.BitmapWrapper _vvvvvvvvvvvvvvvv5 = null;
    public LabelWrapper _lbl_test = null;
    public ButtonWrapper _vvvvvvvvvvvvvvv6 = null;
    public ButtonWrapper _button3 = null;
    public PanelWrapper _pnl_menu = null;
    public ButtonWrapper _btn_menu2 = null;
    public ButtonWrapper _btn_menu1 = null;
    public ButtonWrapper _btn_r1 = null;
    public ButtonWrapper _btn_l1 = null;
    public ButtonWrapper _btn_r2 = null;
    public ButtonWrapper _btn_l2 = null;
    public ImageViewWrapper _imageview1 = null;
    public PanelWrapper _panel1 = null;
    public dateutils _vvvvvvvvv5 = null;
    public main _vvvvvvvvv6 = null;
    public info _vvvvvvvvv0 = null;
    public reference _vvvvvvvvvv1 = null;
    public set_font _set_font = null;
    public splash _vvvvvvvvvv2 = null;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) throws SecurityException {
        Activity activity;
        super.onCreate(bundle);
        if (isFirst) {
            processBA = new BA(getApplicationContext(), null, null, "com.AsiaAntiVirusZanashoei", "com.AsiaAntiVirusZanashoei.content");
            processBA.loadHtSubs(getClass());
            BALayout.setDeviceScale(getApplicationContext().getResources().getDisplayMetrics().density);
        } else if (previousOne != null && (activity = previousOne.get()) != null && activity != this) {
            BA.LogInfo("Killing previous instance (content).");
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
            this.activityBA = new BA(this, this.layout, processBA, "com.AsiaAntiVirusZanashoei", "com.AsiaAntiVirusZanashoei.content");
            processBA.sharedProcessBA.activityBA = new WeakReference<>(this.activityBA);
            ViewWrapper.lastId = 0;
            this._activity = new ActivityWrapper(this.activityBA, "activity");
            Msgbox.isDismissing = false;
            if (BA.isShellModeRuntimeCheck(processBA)) {
                if (isFirst) {
                    processBA.raiseEvent2(null, true, "SHELL", false, new Object[0]);
                }
                processBA.raiseEvent2(null, true, "CREATE", true, "com.AsiaAntiVirusZanashoei.content", processBA, this.activityBA, this._activity, Float.valueOf(Common.Density), mostCurrent);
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
        mostCurrent._activity.LoadLayout("content", mostCurrent.activityBA);
        _create_text();
        Reflection reflection = new Reflection();
        reflection.Target = mostCurrent._scvtext.getObject();
        reflection.RunMethod2("setVerticalScrollBarEnabled", BA.ObjectToString(false), "java.lang.boolean");
        RichStringBuilder.RichString richString = new RichStringBuilder.RichString();
        LabelWrapper labelWrapper = mostCurrent._label1;
        main mainVar = mostCurrent._vvvvvvvvv6;
        labelWrapper.setTypeface(main._select_f.getObject());
        richString.Initialize(" " + mostCurrent._label1.getText());
        TypefaceWrapper typefaceWrapper = Common.Typeface;
        richString.Style(1, 0, richString.getLength());
        mostCurrent._label1.setText(richString.getObject());
        LabelWrapper labelWrapper2 = mostCurrent._label1;
        main mainVar2 = mostCurrent._vvvvvvvvv6;
        labelWrapper2.setTextSize(main._vvv2);
        CanvasWrapper.BitmapWrapper bitmapWrapper = new CanvasWrapper.BitmapWrapper();
        File file = Common.File;
        bitmapWrapper.Initialize(File.getDirAssets(), "menu1.png");
        mostCurrent._btn_menu1.Initialize(mostCurrent.activityBA, "Btn_menu1");
        mostCurrent._btn_menu1.SetBackgroundImage(bitmapWrapper.getObject());
        mostCurrent._activity.AddView((View) mostCurrent._btn_menu1.getObject(), (int) (mostCurrent._activity.getWidth() * 0.9d), (int) (mostCurrent._activity.getHeight() * 0.9d), (int) (mostCurrent._activity.getWidth() * 0.1d), (int) (mostCurrent._activity.getHeight() * 0.08d));
        mostCurrent._btn_menu1.BringToFront();
        mostCurrent._pnl_menu.Initialize(mostCurrent.activityBA, "pnl_menu");
        PanelWrapper panelWrapper = mostCurrent._pnl_menu;
        Colors colors = Common.Colors;
        panelWrapper.setColor(Colors.RGB(0, 99, 137));
        mostCurrent._activity.AddView((View) mostCurrent._pnl_menu.getObject(), (int) (mostCurrent._activity.getWidth() * 0.3d), (int) (mostCurrent._activity.getHeight() * 0.9d), (int) (mostCurrent._activity.getWidth() * 0.7d), (int) (mostCurrent._activity.getHeight() * 0.08d));
        mostCurrent._pnl_menu.setVisible(false);
        Reflection reflection2 = new Reflection();
        reflection2.RunStaticMethod("ir.adad.AdadB4APlugin", "createAdView", new Object[]{reflection2.GetActivity(processBA), "bottom", "center"}, new String[]{"android.app.Activity", "java.lang.String", "java.lang.String"});
        mostCurrent._vvvvvvvvvvvvvv1.LoadXmlLayout(mostCurrent.activityBA, (ViewGroup) mostCurrent._panel1.getObject(), "adad");
        return "";
    }

    public static boolean _activity_keypress(int i) throws Exception {
        KeyCodes keyCodes = Common.KeyCodes;
        if (i == 4) {
            BA ba = mostCurrent.activityBA;
            main mainVar = mostCurrent._vvvvvvvvv6;
            Common.StartActivity(ba, main.getObject());
            File file = Common.File;
            File file2 = Common.File;
            if (!File.Exists(File.getDirInternal(), "push_str_2")) {
                main mainVar2 = mostCurrent._vvvvvvvvv6;
                _vvvvvvvvvvvvvv2(main._push_str_2, "kamzarar", "آموزش تهیه غذاهای کم ضرر", "کاملا رایگان - دانلود از کافه بازار", 2, "2");
                File file3 = Common.File;
                File file4 = Common.File;
                File.WriteString(File.getDirInternal(), "push_str_2", BA.ObjectToString(true));
            }
            mostCurrent._activity.Finish();
            return false;
        }
        return false;
    }

    public static String _activity_pause(boolean z) throws Exception {
        return "";
    }

    public static String _activity_resume() throws Exception {
        return "";
    }

    public static String _btn_l1_click() throws Exception {
        main mainVar = mostCurrent._vvvvvvvvv6;
        int i = ((int) Double.parseDouble(main._vv0.ExecQuerySingleResult2("select srl_content from content where srl_content=? ", new String[]{BA.NumberToString(_v6)}))) - 1;
        main mainVar2 = mostCurrent._vvvvvvvvv6;
        if (((int) Double.parseDouble(main._vv0.ExecQuerySingleResult("select min(srl_content) from content "))) <= i) {
            _v6 = i;
            _create_text();
            return "";
        }
        return "";
    }

    public static String _btn_l2_click() throws Exception {
        main mainVar = mostCurrent._vvvvvvvvv6;
        _v6 = (int) Double.parseDouble(main._vv0.ExecQuerySingleResult("select min(srl_content) from content "));
        _create_text();
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String _btn_menu1_click() throws Exception {
        CanvasWrapper.BitmapWrapper bitmapWrapper = new CanvasWrapper.BitmapWrapper();
        File file = Common.File;
        bitmapWrapper.Initialize(File.getDirAssets(), "menu2.png");
        mostCurrent._pnl_menu.setVisible(true);
        mostCurrent._btn_menu2.Initialize(mostCurrent.activityBA, "btn_menu2");
        mostCurrent._btn_menu2.SetBackgroundImage(bitmapWrapper.getObject());
        mostCurrent._btn_menu1.setVisible(false);
        mostCurrent._pnl_menu.AddView((View) mostCurrent._btn_menu2.getObject(), 0, 0, (int) (mostCurrent._pnl_menu.getWidth() * 0.15d), mostCurrent._pnl_menu.getHeight());
        mostCurrent._btn_l2.Initialize(mostCurrent.activityBA, "btn_l2");
        mostCurrent._pnl_menu.AddView((View) mostCurrent._btn_l2.getObject(), (int) (mostCurrent._pnl_menu.getWidth() * 0.17d), (int) (mostCurrent._pnl_menu.getHeight() * 0.01d), (int) (mostCurrent._pnl_menu.getWidth() * 0.18d), (int) (mostCurrent._pnl_menu.getWidth() * 0.18d));
        File file2 = Common.File;
        bitmapWrapper.Initialize(File.getDirAssets(), "arrow_left2.png");
        mostCurrent._btn_l2.SetBackgroundImage(bitmapWrapper.getObject());
        mostCurrent._btn_l1.Initialize(mostCurrent.activityBA, "btn_l1");
        mostCurrent._pnl_menu.AddView((View) mostCurrent._btn_l1.getObject(), (int) (mostCurrent._pnl_menu.getWidth() * 0.38d), (int) (mostCurrent._pnl_menu.getHeight() * 0.01d), (int) (mostCurrent._pnl_menu.getWidth() * 0.18d), (int) (mostCurrent._pnl_menu.getWidth() * 0.18d));
        File file3 = Common.File;
        bitmapWrapper.Initialize(File.getDirAssets(), "arrow_left1.png");
        mostCurrent._btn_l1.SetBackgroundImage(bitmapWrapper.getObject());
        mostCurrent._btn_r1.Initialize(mostCurrent.activityBA, "btn_r1");
        mostCurrent._pnl_menu.AddView((View) mostCurrent._btn_r1.getObject(), (int) (mostCurrent._pnl_menu.getWidth() * 0.6d), (int) (mostCurrent._pnl_menu.getHeight() * 0.01d), (int) (mostCurrent._pnl_menu.getWidth() * 0.18d), (int) (mostCurrent._pnl_menu.getWidth() * 0.18d));
        File file4 = Common.File;
        bitmapWrapper.Initialize(File.getDirAssets(), "arrow_right1.png");
        mostCurrent._btn_r1.SetBackgroundImage(bitmapWrapper.getObject());
        mostCurrent._btn_r2.Initialize(mostCurrent.activityBA, "btn_r2");
        mostCurrent._pnl_menu.AddView((View) mostCurrent._btn_r2.getObject(), (int) (mostCurrent._pnl_menu.getWidth() * 0.81d), (int) (mostCurrent._pnl_menu.getHeight() * 0.01d), (int) (mostCurrent._pnl_menu.getWidth() * 0.18d), (int) (mostCurrent._pnl_menu.getWidth() * 0.18d));
        File file5 = Common.File;
        bitmapWrapper.Initialize(File.getDirAssets(), "arrow_right2.png");
        mostCurrent._btn_r2.SetBackgroundImage(bitmapWrapper.getObject());
        return "";
    }

    public static String _btn_menu2_click() throws Exception {
        mostCurrent._pnl_menu.setVisible(false);
        mostCurrent._btn_menu1.setVisible(true);
        return "";
    }

    public static String _btn_r1_click() throws Exception {
        main mainVar = mostCurrent._vvvvvvvvv6;
        int i = _v6 + 1;
        main mainVar2 = mostCurrent._vvvvvvvvv6;
        if (((int) Double.parseDouble(main._vv0.ExecQuerySingleResult("select max(srl_content) from content"))) >= i) {
            _v6 = i;
            _create_text();
            return "";
        }
        return "";
    }

    public static String _btn_r2_click() throws Exception {
        main mainVar = mostCurrent._vvvvvvvvv6;
        _v6 = (int) Double.parseDouble(main._vv0.ExecQuerySingleResult("select max(srl_content) from content "));
        _create_text();
        return "";
    }

    public static String _btnshow_click() throws Exception {
        return "";
    }

    public static String _button1_click() throws Exception {
        return "";
    }

    public static String _button2_click() throws Exception {
        SQL.CursorWrapper cursorWrapper = new SQL.CursorWrapper();
        main mainVar = mostCurrent._vvvvvvvvv6;
        cursorWrapper.setObject(main._vv0.ExecQuery2("SELECT * FROM content where srl_content=?", new String[]{BA.NumberToString(_v6)}));
        cursorWrapper.setPosition(0);
        String str = cursorWrapper.GetString("title") + Common.CRLF + cursorWrapper.GetString("n_content");
        IntentWrapper intentWrapper = new IntentWrapper();
        intentWrapper.Initialize(IntentWrapper.ACTION_SEND, "");
        intentWrapper.SetType("text/plain");
        intentWrapper.PutExtra("android.intent.extra.TEXT", str);
        intentWrapper.WrapAsIntentChooser("اشتراک گذاری از طریق :");
        Common.StartActivity(mostCurrent.activityBA, intentWrapper.getObject());
        cursorWrapper.Close();
        return "";
    }

    public static String _button3_click() throws Exception {
        main mainVar = mostCurrent._vvvvvvvvv6;
        if (((int) Double.parseDouble(main._vv0.ExecQuerySingleResult2("SELECT count(*) FROM Favor where Srl_Content=?", new String[]{BA.NumberToString(_v6)}))) == 0) {
            main mainVar2 = mostCurrent._vvvvvvvvv6;
            main._vv0.ExecNonQuery2("insert into Favor(Srl_Content) values(?) ", Common.ArrayToList(new Object[]{Integer.valueOf(_v6)}));
            Common.ToastMessageShow("این صفحه در لیست علاقه مندی ها قرار گرفت", false);
            return "";
        }
        Common.ToastMessageShow("این صفحه قبلا در لیست علاقه مندی ها قرار گرفته است", false);
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String _create_text() throws Exception {
        int height;
        SQL.CursorWrapper cursorWrapper = new SQL.CursorWrapper();
        _v5 = "";
        _top_i = Common.DipToCurrent(0);
        mostCurrent._scvtext.getPanel().RemoveAllViews();
        mostCurrent._scvtext.getPanel().LoadLayout("content_text", mostCurrent.activityBA);
        main mainVar = mostCurrent._vvvvvvvvv6;
        cursorWrapper.setObject(main._vv0.ExecQuery2("select * from content where srl_content=?", new String[]{BA.NumberToString(_v6)}));
        cursorWrapper.setPosition(0);
        mostCurrent._label1.setText(cursorWrapper.GetString("title"));
        int rowCount = cursorWrapper.getRowCount() - 1;
        for (int i = 0; i <= rowCount; i = i + 0 + 1) {
            _txt_global_all = "";
            _v5 = "";
            cursorWrapper.setPosition(i);
            ImageViewWrapper imageViewWrapper = new ImageViewWrapper();
            LabelWrapper labelWrapper = new LabelWrapper();
            labelWrapper.Initialize(mostCurrent.activityBA, "");
            imageViewWrapper.Initialize(mostCurrent.activityBA, "");
            Gravity gravity = Common.Gravity;
            imageViewWrapper.setGravity(Gravity.FILL);
            imageViewWrapper.setTag(Integer.valueOf(i));
            _vvvvvvvvvvvvvvvv3 = cursorWrapper.GetBlob("pic");
            if (_vvvvvvvvvvvvvvvv3 != null) {
                mostCurrent._vvvvvvvvvvvvvvvv4.InitializeFromBytesArray(_vvvvvvvvvvvvvvvv3, 0, _vvvvvvvvvvvvvvvv3.length);
                mostCurrent._vvvvvvvvvvvvvvvv5.Initialize2(mostCurrent._vvvvvvvvvvvvvvvv4.getObject());
                mostCurrent._vvvvvvvvvvvvvvvv4.Close();
                imageViewWrapper.setBitmap(mostCurrent._vvvvvvvvvvvvvvvv5.getObject());
                float width = (float) (mostCurrent._vvvvvvvvvvvvvvvv5.getWidth() / mostCurrent._scvtext.getWidth());
                if (mostCurrent._vvvvvvvvvvvvvvvv5.getWidth() > mostCurrent._scvtext.getWidth()) {
                    height = (int) (mostCurrent._vvvvvvvvvvvvvvvv5.getHeight() / width);
                } else {
                    height = (int) (mostCurrent._vvvvvvvvvvvvvvvv5.getHeight() / width);
                }
                mostCurrent._scvtext.getPanel().AddView((View) imageViewWrapper.getObject(), 0, _top_i + Common.DipToCurrent(10), mostCurrent._scvtext.getWidth(), height);
                _top_i = _top_i + Common.DipToCurrent(10) + height;
            }
            Gravity gravity2 = Common.Gravity;
            labelWrapper.setGravity(5);
            LabelWrapper labelWrapper2 = mostCurrent._lbl_test;
            Gravity gravity3 = Common.Gravity;
            labelWrapper2.setGravity(5);
            if (cursorWrapper.GetString("n_content") != null) {
                _v5 = cursorWrapper.GetString("n_content");
                labelWrapper.setText(_v5 + Common.CRLF + Common.CRLF);
                _txt_global_all += _v5;
                Colors colors = Common.Colors;
                main mainVar2 = mostCurrent._vvvvvvvvv6;
                int i2 = main._color_r;
                main mainVar3 = mostCurrent._vvvvvvvvv6;
                int i3 = main._color_g;
                main mainVar4 = mostCurrent._vvvvvvvvv6;
                labelWrapper.setTextColor(Colors.RGB(i2, i3, main._color_b));
                main mainVar5 = mostCurrent._vvvvvvvvv6;
                labelWrapper.setTextSize(main._vvv2);
                main mainVar6 = mostCurrent._vvvvvvvvv6;
                labelWrapper.setTypeface(main._select_f.getObject());
                mostCurrent._scvtext.getPanel().AddView((View) labelWrapper.getObject(), 0, _top_i + Common.DipToCurrent(10), mostCurrent._scvtext.getWidth(), Common.DipToCurrent(10));
                int iMeasureMultilineTextHeight = mostCurrent._vvvvvvvvvvvvvvvv6.MeasureMultilineTextHeight((TextView) labelWrapper.getObject(), _v5);
                Reflection reflection = new Reflection();
                reflection.Target = labelWrapper.getObject();
                int iObjectToNumber = (int) BA.ObjectToNumber(reflection.RunMethod("getLineHeight"));
                Reflection reflection2 = new Reflection();
                reflection2.Target = labelWrapper.getObject();
                reflection2.RunMethod3("setLineSpacing", BA.NumberToString(1), "java.lang.float", BA.NumberToString(1.4d), "java.lang.float");
                float fObjectToNumber = (float) (BA.ObjectToNumber(reflection2.RunMethod("getLineHeight")) / iObjectToNumber);
                Reflection reflection3 = new Reflection();
                reflection3.Target = labelWrapper.getObject();
                reflection3.RunMethod3("setLineSpacing", BA.NumberToString(1), "java.lang.float", BA.NumberToString(1.4d), "java.lang.float");
                labelWrapper.setHeight((int) (iMeasureMultilineTextHeight * fObjectToNumber));
            }
            _top_i = _top_i + Common.DipToCurrent(10) + labelWrapper.getHeight();
            mostCurrent._scvtext.getPanel().setHeight(_top_i);
        }
        cursorWrapper.Close();
        mostCurrent._scvtext.setScrollPosition(0);
        Common.DoEvents();
        RichStringBuilder.RichString richString = new RichStringBuilder.RichString();
        LabelWrapper labelWrapper3 = mostCurrent._label1;
        main mainVar7 = mostCurrent._vvvvvvvvv6;
        labelWrapper3.setTypeface(main._select_f.getObject());
        richString.Initialize(" " + mostCurrent._label1.getText());
        TypefaceWrapper typefaceWrapper = Common.Typeface;
        richString.Style(1, 0, richString.getLength());
        mostCurrent._label1.setText(richString.getObject());
        LabelWrapper labelWrapper4 = mostCurrent._label1;
        main mainVar8 = mostCurrent._vvvvvvvvv6;
        labelWrapper4.setTextSize(main._vvv2);
        return "";
    }

    public static String _globals() throws Exception {
        mostCurrent._vvvvvvvvvvvvvv1 = new XmlLayoutBuilder();
        mostCurrent._button2 = new ButtonWrapper();
        mostCurrent._label1 = new LabelWrapper();
        mostCurrent._button1 = new ButtonWrapper();
        mostCurrent._vvv0 = new NotificationWrapper();
        mostCurrent._vvvv1 = new Phone.PhoneIntents();
        mostCurrent._vvvvvvvvvvvvvvvv7 = new LabelWrapper();
        mostCurrent._scvtext = new ScrollViewWrapper();
        mostCurrent._vvvvvvvvvvvvvvvv6 = new StringUtils();
        _vvvvvvvvvvvvvvvv3 = new byte[0];
        mostCurrent._vvvvvvvvvvvvvvvv4 = new File.InputStreamWrapper();
        mostCurrent._vvvvvvvvvvvvvvvv5 = new CanvasWrapper.BitmapWrapper();
        mostCurrent._lbl_test = new LabelWrapper();
        mostCurrent._vvvvvvvvvvvvvvv6 = new ButtonWrapper();
        mostCurrent._button3 = new ButtonWrapper();
        mostCurrent._pnl_menu = new PanelWrapper();
        mostCurrent._btn_menu2 = new ButtonWrapper();
        mostCurrent._btn_menu1 = new ButtonWrapper();
        mostCurrent._btn_r1 = new ButtonWrapper();
        mostCurrent._btn_l1 = new ButtonWrapper();
        mostCurrent._btn_r2 = new ButtonWrapper();
        mostCurrent._btn_l2 = new ButtonWrapper();
        mostCurrent._imageview1 = new ImageViewWrapper();
        mostCurrent._panel1 = new PanelWrapper();
        return "";
    }

    public static String _process_globals() throws Exception {
        _bac_target = 0;
        _bac_t = 0;
        _v5 = "";
        _txt_global_all = "";
        _top_i = 0;
        _top_i = Common.DipToCurrent(0);
        _srl_mmm = 0;
        _srl_me1 = 0;
        _srl_me2 = 0;
        _srl_me3 = 0;
        _srl_menu1_tmp = 0;
        _srl_menu2_tmp = 0;
        _v6 = 0;
        return "";
    }

    public static String _vvvvvvvvvvvvvv2(String str, String str2, String str3, String str4, int i, String str5) throws Exception {
        mostCurrent._vvv0.Initialize();
        mostCurrent._vvv0.setSound(false);
        mostCurrent._vvv0.setVibrate(false);
        mostCurrent._vvv0.setAutoCancel(true);
        mostCurrent._vvv0.setIcon(str2);
        mostCurrent._vvv0.setLight(true);
        mostCurrent._vvv0.setNumber((int) Double.parseDouble(str5));
        NotificationWrapper notificationWrapper = mostCurrent._vvv0;
        BA ba = processBA;
        Phone.PhoneIntents phoneIntents = mostCurrent._vvvv1;
        notificationWrapper.SetInfo(ba, str3, str4, Phone.PhoneIntents.OpenBrowser("bazaar://details?id=" + str));
        mostCurrent._vvv0.setSound(false);
        mostCurrent._vvv0.setVibrate(false);
        mostCurrent._vvv0.Notify(i);
        return "";
    }
}
