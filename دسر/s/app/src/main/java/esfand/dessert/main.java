package esfand.dessert;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import anywheresoftware.b4a.B4AActivity;
import anywheresoftware.b4a.B4AMenuItem;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.Msgbox;
import anywheresoftware.b4a.agraham.reflection.Reflection;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.keywords.DateTime;
import anywheresoftware.b4a.keywords.constants.Colors;
import anywheresoftware.b4a.keywords.constants.DialogResponse;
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
import anywheresoftware.b4a.objects.ServiceHelper;
import anywheresoftware.b4a.objects.ViewWrapper;
import anywheresoftware.b4a.objects.collections.List;
import anywheresoftware.b4a.objects.drawable.CanvasWrapper;
import anywheresoftware.b4a.objects.streams.File;
import anywheresoftware.b4a.phone.PackageManagerWrapper;
import anywheresoftware.b4a.phone.Phone;
import anywheresoftware.b4a.sql.SQL;
import flm.b4a.animationplus.AnimationPlusWrapper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes.dex */
public class main extends Activity implements B4AActivity {
    static boolean afterFirstLayout;
    public static final boolean fullScreen = false;
    public static final boolean includeTitle = false;
    public static main mostCurrent;
    public static WeakReference<Activity> previousOne;
    public static BA processBA;
    ActivityWrapper _activity;
    BA activityBA;
    BALayout layout;
    ArrayList<B4AMenuItem> menuItems;
    static boolean isFirst = true;
    private static boolean processGlobalsRun = false;
    public static SQL _v5 = null;
    public static int _color_r1 = 0;
    public static int _color_g1 = 0;
    public static int _color_b1 = 0;
    public static int _color_r2 = 0;
    public static int _color_g2 = 0;
    public static int _color_b2 = 0;
    public static int _select_size1 = 0;
    public static int _select_size2 = 0;
    public static int _srl_texture = 0;
    public static String _select_font1 = "";
    public static String _select_font2 = "";
    public static String _s_f1 = "";
    public static String _s_f2 = "";
    public static double _space_line = 0.0d;
    public static boolean _chb_light = false;
    public static boolean _chb_rotate = false;
    public static int _page_num = 0;
    public static int _content_p_n1 = 0;
    public static int _content_p_n2 = 0;
    public static int _favor_p_n1 = 0;
    public static int _search_p_n1 = 0;
    public static String _page_target = "";
    public static String _content_target1 = "";
    public static String _content_target2 = "";
    public static String _favor_target1 = "";
    public static String _search_target1 = "";
    public static String _txt_search = "";
    public static String _v6 = "";
    public static boolean _close_content = false;
    public static int _v7 = 0;
    public static int _v0 = 0;
    public static String _push_str_0 = "";
    public static String _push_str_00 = "";
    public static String _push_str_000 = "";
    public static String _push_str_0000 = "";
    public static String _push_str_00000 = "";
    public static String _push_str_1 = "";
    public static String[] _vvvv6 = null;
    public static String[] _vvvv7 = null;
    private Boolean onKeySubExist = null;
    private Boolean onKeyUpSubExist = null;
    public Common __c = null;
    public TypefaceWrapper _typ_f = null;
    public ImageViewWrapper _img_logo = null;
    public LabelWrapper _lbl_title = null;
    public AnimationPlusWrapper _vvvvv1 = null;
    public XmlLayoutBuilder _vvvvv3 = null;
    public PanelWrapper _panel1 = null;
    public NotificationWrapper _vvvvv4 = null;
    public content _vvv6 = null;
    public favorite _vvv7 = null;
    public fehrest _vvv0 = null;
    public search _vvvv1 = null;
    public setting _vvvv2 = null;
    public info _vvvv3 = null;
    public reference _vvvv4 = null;
    public splash _vvvv5 = null;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) throws SecurityException {
        Activity activity;
        super.onCreate(bundle);
        if (isFirst) {
            processBA = new BA(getApplicationContext(), null, null, "esfand.dessert", "esfand.dessert.main");
            processBA.loadHtSubs(getClass());
            BALayout.setDeviceScale(getApplicationContext().getResources().getDisplayMetrics().density);
        } else if (previousOne != null && (activity = previousOne.get()) != null && activity != this) {
            BA.LogInfo("Killing previous instance (main).");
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
            if (!main.afterFirstLayout && main.mostCurrent != null) {
                if (main.mostCurrent.layout.getWidth() == 0) {
                    BA.handler.postDelayed(this, 5L);
                    return;
                }
                main.mostCurrent.layout.getLayoutParams().height = main.mostCurrent.layout.getHeight();
                main.mostCurrent.layout.getLayoutParams().width = main.mostCurrent.layout.getWidth();
                main.afterFirstLayout = true;
                main.mostCurrent.afterFirstLayout();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void afterFirstLayout() {
        if (this == mostCurrent) {
            this.activityBA = new BA(this, this.layout, processBA, "esfand.dessert", "esfand.dessert.main");
            processBA.sharedProcessBA.activityBA = new WeakReference<>(this.activityBA);
            ViewWrapper.lastId = 0;
            this._activity = new ActivityWrapper(this.activityBA, "activity");
            Msgbox.isDismissing = false;
            if (BA.isShellModeRuntimeCheck(processBA)) {
                if (isFirst) {
                    processBA.raiseEvent2(null, true, "SHELL", false, new Object[0]);
                }
                processBA.raiseEvent2(null, true, "CREATE", true, "esfand.dessert.main", processBA, this.activityBA, this._activity, Float.valueOf(Common.Density), mostCurrent);
                this._activity.reinitializeForShell(this.activityBA, "activity");
            }
            initializeProcessGlobals();
            initializeGlobals();
            BA.LogInfo("** Activity (main) Create, isFirst = " + isFirst + " **");
            processBA.raiseEvent2(null, true, "activity_create", false, Boolean.valueOf(isFirst));
            isFirst = false;
            if (this == mostCurrent) {
                processBA.setActivityPaused(false);
                BA.LogInfo("** Activity (main) Resume **");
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
            main.processBA.raiseEvent(menuItem.getTitle(), this.eventName + "_click", new Object[0]);
            return true;
        }
    }

    public static Class<?> getObject() {
        return main.class;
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
            Boolean bool = (Boolean) main.processBA.raiseEvent2(main.this._activity, false, "activity_keypress", false, Integer.valueOf(i));
            if (bool == null || bool.booleanValue()) {
                return true;
            }
            if (i != 4) {
                return false;
            }
            main.this.finish();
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
            BA.LogInfo("** Activity (main) Pause, UserClosed = " + this.activityBA.activity.isFinishing() + " **");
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
            if (main.mostCurrent != null && main.mostCurrent == this.activity.get()) {
                main.processBA.setActivityPaused(false);
                BA.LogInfo("** Activity (main) Resume **");
                main.processBA.raiseEvent(main.mostCurrent._activity, "activity_resume", (Object[]) null);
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

    public static boolean isAnyActivityVisible() {
        return (reference.mostCurrent != null) | false | (mostCurrent != null) | (content.mostCurrent != null) | (favorite.mostCurrent != null) | (fehrest.mostCurrent != null) | (search.mostCurrent != null) | (setting.mostCurrent != null) | (info.mostCurrent != null) | (splash.mostCurrent != null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String _activity_create(boolean z) throws Exception {
        if (z) {
            _v0 = 0;
            BA ba = mostCurrent.activityBA;
            splash splashVar = mostCurrent._vvvv5;
            Common.StartActivity(ba, splash.getObject());
        }
        _v7 = 2;
        main mainVar = mostCurrent;
        _vvvv6 = new String[]{"com.esfand.poost", "com.esfand.baby", "com.esfand.moo", "com.esfand.bastani", "com.esfand.pizza", "com.esfand.mak", "com.esfand.moraba", "com.esfand.rejimi"};
        main mainVar2 = mostCurrent;
        _vvvv7 = new String[]{"جوانسازی پوست - پوست صاف و سالم", "مراقبتهای ویژه کودک", "مراقبت های ویژه مو - رفع شوره و ریزش", "آموزش آشپزی - بستنی ها طرز تهیه بستنی", "آموزش آشپزی - پیتزاها", "آموزش آشپزی - ماکارانی و پاستا", "آموزش آشپزی - مربا", "آموزش آشپزی - غذاهای سالم و رژیمی"};
        _txt_search = "";
        _close_content = false;
        if (z) {
            File file = Common.File;
            File file2 = Common.File;
            if (!File.Exists(File.getDirInternal(), "book1.db")) {
                File file3 = Common.File;
                File file4 = Common.File;
                String dirAssets = File.getDirAssets();
                File file5 = Common.File;
                File.Copy(dirAssets, "book1.db", File.getDirInternal(), "book1.db");
            }
            SQL sql = _v5;
            File file6 = Common.File;
            sql.Initialize(File.getDirInternal(), "book1.db", true);
        }
        _v6 = _get_packagename();
        ActivityWrapper activityWrapper = mostCurrent._activity;
        Colors colors = Common.Colors;
        activityWrapper.setColor(-1);
        SQL.CursorWrapper cursorWrapper = new SQL.CursorWrapper();
        cursorWrapper.setObject(_v5.ExecQuery("SELECT * FROM setting where srl_setting=2 "));
        int rowCount = cursorWrapper.getRowCount() - 1;
        for (int i = 0; i <= rowCount; i = i + 0 + 1) {
            cursorWrapper.setPosition(i);
            _select_font1 = cursorWrapper.GetString("n_font1");
            _select_size1 = cursorWrapper.GetInt("size_font1");
            _color_r1 = cursorWrapper.GetInt("color_r1");
            _color_g1 = cursorWrapper.GetInt("color_g1");
            _color_b1 = cursorWrapper.GetInt("color_b1");
            _select_font2 = cursorWrapper.GetString("n_font2");
            _select_size2 = cursorWrapper.GetInt("size_font2");
            _color_r2 = cursorWrapper.GetInt("color_r2");
            _color_g2 = cursorWrapper.GetInt("color_g2");
            _color_b2 = cursorWrapper.GetInt("color_b2");
            _srl_texture = cursorWrapper.GetInt("srl_texture");
            _space_line = cursorWrapper.GetDouble("space_line").doubleValue();
            if (cursorWrapper.GetDouble("is_light").doubleValue() == 1.0d) {
                _chb_light = true;
            } else {
                _chb_light = false;
            }
            if (cursorWrapper.GetDouble("is_rotate").doubleValue() == 1.0d) {
                _chb_rotate = true;
            } else {
                _chb_rotate = false;
            }
        }
        cursorWrapper.Close();
        _s_f1 = _v5.ExecQuerySingleResult2("select Font_En from Fonts where Font_Show=?", new String[]{_select_font1});
        _s_f2 = _v5.ExecQuerySingleResult2("select Font_En from Fonts where Font_Show=?", new String[]{_select_font2});
        byte[] bArr = new byte[0];
        cursorWrapper.setObject(_v5.ExecQuery("SELECT * FROM texture"));
        int rowCount2 = cursorWrapper.getRowCount() - 1;
        for (int i2 = 0; i2 <= rowCount2; i2 = i2 + 0 + 1) {
            cursorWrapper.setPosition(i2);
            File file7 = Common.File;
            File file8 = Common.File;
            if (Common.Not(File.Exists(File.getDirInternal(), cursorWrapper.GetString("pic_name")))) {
                byte[] bArrGetBlob = cursorWrapper.GetBlob("pic");
                new File.OutputStreamWrapper();
                File file9 = Common.File;
                File file10 = Common.File;
                File.OutputStreamWrapper outputStreamWrapperOpenOutput = File.OpenOutput(File.getDirInternal(), cursorWrapper.GetString("pic_name"), false);
                outputStreamWrapperOpenOutput.WriteBytes(bArrGetBlob, 0, bArrGetBlob.length);
                outputStreamWrapperOpenOutput.Close();
            }
        }
        cursorWrapper.Close();
        String strExecQuerySingleResult2 = _v5.ExecQuerySingleResult2("select pic_name from texture where srl_texture=?", new String[]{BA.NumberToString(_srl_texture)});
        CanvasWrapper.BitmapWrapper bitmapWrapper = new CanvasWrapper.BitmapWrapper();
        File file11 = Common.File;
        bitmapWrapper.Initialize(File.getDirInternal(), strExecQuerySingleResult2);
        mostCurrent._activity.SetBackgroundImage(bitmapWrapper.getObject());
        PanelWrapper panelWrapper = new PanelWrapper();
        panelWrapper.Initialize(mostCurrent.activityBA, "pnl_top");
        mostCurrent._activity.AddView((View) panelWrapper.getObject(), 0, 0, mostCurrent._activity.getWidth(), (int) (mostCurrent._activity.getHeight() * 0.01d));
        Colors colors2 = Common.Colors;
        panelWrapper.setColor(Colors.RGB(18, 185, 204));
        ActivityWrapper activityWrapper2 = mostCurrent._activity;
        Colors colors3 = Common.Colors;
        activityWrapper2.setColor(-1);
        TypefaceWrapper typefaceWrapper = mostCurrent._typ_f;
        TypefaceWrapper typefaceWrapper2 = Common.Typeface;
        typefaceWrapper.setObject(TypefaceWrapper.LoadFromAssets("byekan.ttf"));
        mostCurrent._img_logo.Initialize(mostCurrent.activityBA, "img_logo");
        ImageViewWrapper imageViewWrapper = mostCurrent._img_logo;
        Gravity gravity = Common.Gravity;
        imageViewWrapper.setGravity(Gravity.FILL);
        ImageViewWrapper imageViewWrapper2 = mostCurrent._img_logo;
        File file12 = Common.File;
        imageViewWrapper2.setBitmap(Common.LoadBitmap(File.getDirAssets(), "esfand1.png").getObject());
        mostCurrent._activity.AddView((View) mostCurrent._img_logo.getObject(), (int) (mostCurrent._activity.getWidth() * 0.6d), (int) (mostCurrent._activity.getHeight() * 0.02d), (int) (mostCurrent._activity.getHeight() * 0.09d * 3.0d), (int) (mostCurrent._activity.getHeight() * 0.09d));
        PanelWrapper panelWrapper2 = new PanelWrapper();
        panelWrapper2.Initialize(mostCurrent.activityBA, "pnl_line1");
        Colors colors4 = Common.Colors;
        panelWrapper2.setColor(Colors.LightGray);
        mostCurrent._activity.AddView((View) panelWrapper2.getObject(), 0, (int) (mostCurrent._activity.getHeight() * 0.25d), mostCurrent._activity.getWidth(), (int) (mostCurrent._activity.getHeight() * 0.002d));
        PanelWrapper panelWrapper3 = new PanelWrapper();
        panelWrapper3.Initialize(mostCurrent.activityBA, "pnl_line2");
        Colors colors5 = Common.Colors;
        panelWrapper3.setColor(Colors.LightGray);
        mostCurrent._activity.AddView((View) panelWrapper3.getObject(), 0, (int) (mostCurrent._activity.getHeight() * 0.4d), mostCurrent._activity.getWidth(), (int) (mostCurrent._activity.getHeight() * 0.002d));
        PanelWrapper panelWrapper4 = new PanelWrapper();
        panelWrapper4.Initialize(mostCurrent.activityBA, "pnl_line3");
        Colors colors6 = Common.Colors;
        panelWrapper4.setColor(Colors.LightGray);
        mostCurrent._activity.AddView((View) panelWrapper4.getObject(), 0, (int) (mostCurrent._activity.getHeight() * 0.55d), mostCurrent._activity.getWidth(), (int) (mostCurrent._activity.getHeight() * 0.002d));
        ButtonWrapper buttonWrapper = new ButtonWrapper();
        ButtonWrapper buttonWrapper2 = new ButtonWrapper();
        ButtonWrapper buttonWrapper3 = new ButtonWrapper();
        ButtonWrapper buttonWrapper4 = new ButtonWrapper();
        ButtonWrapper buttonWrapper5 = new ButtonWrapper();
        ButtonWrapper buttonWrapper6 = new ButtonWrapper();
        ButtonWrapper buttonWrapper7 = new ButtonWrapper();
        ButtonWrapper buttonWrapper8 = new ButtonWrapper();
        ButtonWrapper buttonWrapper9 = new ButtonWrapper();
        new ButtonWrapper();
        buttonWrapper2.Initialize(mostCurrent.activityBA, "btn_fehrest");
        buttonWrapper2.setTag(1);
        buttonWrapper3.Initialize(mostCurrent.activityBA, "btn_fehrest");
        buttonWrapper3.setTag(2);
        buttonWrapper5.Initialize(mostCurrent.activityBA, "btn_fehrest");
        buttonWrapper5.setTag(3);
        buttonWrapper.Initialize(mostCurrent.activityBA, "btn_fehrest");
        buttonWrapper.setTag(4);
        buttonWrapper4.Initialize(mostCurrent.activityBA, "btn_fehrest");
        buttonWrapper4.setTag(5);
        buttonWrapper6.Initialize(mostCurrent.activityBA, "btn_fehrest");
        buttonWrapper6.setTag(6);
        buttonWrapper7.Initialize(mostCurrent.activityBA, "btn_fehrest");
        buttonWrapper7.setTag(7);
        buttonWrapper8.Initialize(mostCurrent.activityBA, "btn_fehrest");
        buttonWrapper8.setTag(8);
        buttonWrapper9.Initialize(mostCurrent.activityBA, "btn_fehrest");
        buttonWrapper9.setTag(9);
        File file13 = Common.File;
        buttonWrapper2.SetBackgroundImage(Common.LoadBitmap(File.getDirAssets(), "fehrest.png").getObject());
        File file14 = Common.File;
        buttonWrapper3.SetBackgroundImage(Common.LoadBitmap(File.getDirAssets(), "main_favor.png").getObject());
        File file15 = Common.File;
        buttonWrapper5.SetBackgroundImage(Common.LoadBitmap(File.getDirAssets(), "edame.png").getObject());
        File file16 = Common.File;
        buttonWrapper.SetBackgroundImage(Common.LoadBitmap(File.getDirAssets(), "main_setting.png").getObject());
        File file17 = Common.File;
        buttonWrapper4.SetBackgroundImage(Common.LoadBitmap(File.getDirAssets(), "emtiaz.png").getObject());
        File file18 = Common.File;
        buttonWrapper6.SetBackgroundImage(Common.LoadBitmap(File.getDirAssets(), "info.png").getObject());
        File file19 = Common.File;
        buttonWrapper7.SetBackgroundImage(Common.LoadBitmap(File.getDirAssets(), "other.png").getObject());
        File file20 = Common.File;
        buttonWrapper8.SetBackgroundImage(Common.LoadBitmap(File.getDirAssets(), "source.png").getObject());
        File file21 = Common.File;
        buttonWrapper9.SetBackgroundImage(Common.LoadBitmap(File.getDirAssets(), "moarefi.png").getObject());
        mostCurrent._activity.AddView((View) buttonWrapper3.getObject(), (int) (mostCurrent._activity.getWidth() * 0.1d), (int) (mostCurrent._activity.getHeight() * 0.26d), (int) (mostCurrent._activity.getWidth() * 0.2d), (int) (mostCurrent._activity.getWidth() * 0.2d));
        mostCurrent._activity.AddView((View) buttonWrapper5.getObject(), (int) (mostCurrent._activity.getWidth() * 0.4d), (int) (mostCurrent._activity.getHeight() * 0.26d), (int) (mostCurrent._activity.getWidth() * 0.2d), (int) (mostCurrent._activity.getWidth() * 0.2d));
        mostCurrent._activity.AddView((View) buttonWrapper2.getObject(), (int) (mostCurrent._activity.getWidth() * 0.7d), (int) (mostCurrent._activity.getHeight() * 0.26d), (int) (mostCurrent._activity.getWidth() * 0.2d), (int) (mostCurrent._activity.getWidth() * 0.2d));
        mostCurrent._activity.AddView((View) buttonWrapper.getObject(), (int) (mostCurrent._activity.getWidth() * 0.4d), (int) (mostCurrent._activity.getHeight() * 0.41d), (int) (mostCurrent._activity.getWidth() * 0.2d), (int) (mostCurrent._activity.getWidth() * 0.2d));
        mostCurrent._activity.AddView((View) buttonWrapper4.getObject(), (int) (mostCurrent._activity.getWidth() * 0.7d), (int) (mostCurrent._activity.getHeight() * 0.41d), (int) (mostCurrent._activity.getWidth() * 0.2d), (int) (mostCurrent._activity.getWidth() * 0.2d));
        mostCurrent._activity.AddView((View) buttonWrapper9.getObject(), (int) (mostCurrent._activity.getWidth() * 0.1d), (int) (mostCurrent._activity.getHeight() * 0.41d), (int) (mostCurrent._activity.getWidth() * 0.2d), (int) (mostCurrent._activity.getWidth() * 0.2d));
        mostCurrent._activity.AddView((View) buttonWrapper8.getObject(), 0, (int) ((mostCurrent._activity.getHeight() * 0.9d) - ((mostCurrent._activity.getWidth() * 0.33d) / 2.0d)), (int) (mostCurrent._activity.getWidth() * 0.33d), (int) ((mostCurrent._activity.getWidth() * 0.33d) / 2.0d));
        mostCurrent._activity.AddView((View) buttonWrapper6.getObject(), (int) (mostCurrent._activity.getWidth() * 0.33d), (int) ((mostCurrent._activity.getHeight() * 0.9d) - ((mostCurrent._activity.getWidth() * 0.33d) / 2.0d)), (int) ((mostCurrent._activity.getWidth() * 0.33d) + (mostCurrent._activity.getWidth() * 0.005d)), (int) ((mostCurrent._activity.getWidth() * 0.33d) / 2.0d));
        mostCurrent._activity.AddView((View) buttonWrapper7.getObject(), (int) ((mostCurrent._activity.getWidth() * 0.33d * 2.0d) + (mostCurrent._activity.getWidth() * 0.004d)), (int) ((mostCurrent._activity.getHeight() * 0.9d) - ((mostCurrent._activity.getWidth() * 0.33d) / 2.0d)), (int) ((mostCurrent._activity.getWidth() * 0.33d) + (mostCurrent._activity.getWidth() * 0.01d)), (int) ((mostCurrent._activity.getWidth() * 0.33d) / 2.0d));
        PanelWrapper panelWrapper5 = new PanelWrapper();
        panelWrapper5.Initialize(mostCurrent.activityBA, "pnl_footer");
        Colors colors7 = Common.Colors;
        panelWrapper5.setColor(Colors.RGB(18, 185, 204));
        mostCurrent._activity.AddView((View) panelWrapper5.getObject(), 0, (int) (mostCurrent._activity.getHeight() * 0.9d), mostCurrent._activity.getWidth(), (int) (mostCurrent._activity.getHeight() * 0.1d));
        LabelWrapper labelWrapper = new LabelWrapper();
        labelWrapper.Initialize(mostCurrent.activityBA, "lbl_sazeh");
        Colors colors8 = Common.Colors;
        labelWrapper.setTextColor(-1);
        Gravity gravity2 = Common.Gravity;
        labelWrapper.setGravity(17);
        labelWrapper.setTextSize(20.0f);
        labelWrapper.setTypeface(mostCurrent._typ_f.getObject());
        labelWrapper.setText("گروه نرم افزاری اسفند - دسر");
        panelWrapper5.AddView((View) labelWrapper.getObject(), (int) (panelWrapper5.getWidth() * 0.1d), (int) (panelWrapper5.getHeight() * 0.1d), (int) (panelWrapper5.getWidth() * 0.8d), (int) (panelWrapper5.getHeight() * 0.8d));
        Reflection reflection = new Reflection();
        reflection.RunStaticMethod("ir.adad.AdadB4APlugin", "createAdView", new Object[]{reflection.GetActivity(processBA), "bottom", "center"}, new String[]{"android.app.Activity", "java.lang.String", "java.lang.String"});
        return "";
    }

    public static boolean _activity_keypress(int i) throws Exception {
        KeyCodes keyCodes = Common.KeyCodes;
        if (i != 4) {
            return false;
        }
        switch (_v7) {
            case 1:
                int iMsgbox2 = Common.Msgbox2("جهت حمایت از ما امتیاز ثبت می نمایید ؟", "", "بله", "", "خیر", (Bitmap) Common.Null, mostCurrent.activityBA);
                DialogResponse dialogResponse = Common.DialogResponse;
                if (iMsgbox2 == -1) {
                    _sabt_nazar();
                    break;
                } else {
                    mostCurrent._activity.Finish();
                    Common.ExitApplication();
                    break;
                }
            case 2:
                Common.ToastMessageShow("دیگر برنامه های گروه اسفند را نیز از کافه بازار دانلود کنید", true);
                int iMsgbox22 = Common.Msgbox2("جهت حمایت از ما امتیاز ثبت می نمایید؟", "ثبت انتقاد و پیشنهاد", "بله،ثبت امتیاز", "", "خیر،خروج", (Bitmap) Common.Null, mostCurrent.activityBA);
                DialogResponse dialogResponse2 = Common.DialogResponse;
                if (iMsgbox22 == -1) {
                    _sabt_nazar();
                    break;
                } else {
                    DialogResponse dialogResponse3 = Common.DialogResponse;
                    if (iMsgbox22 == -2) {
                        Common.ToastMessageShow("دیگر برنامه های گروه اسفند را نیز دانلود کنید", true);
                        IntentWrapper intentWrapper = new IntentWrapper();
                        PackageManagerWrapper packageManagerWrapper = new PackageManagerWrapper();
                        intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, "bazaar://collection?slug=by_author&aid=esfand2");
                        new List();
                        intentWrapper.SetComponent(BA.ObjectToString(packageManagerWrapper.QueryIntentActivities(intentWrapper.getObject()).Get(0)));
                        Common.StartActivity(mostCurrent.activityBA, intentWrapper.getObject());
                        main mainVar = mostCurrent;
                        int iRnd = Common.Rnd(-1, _vvvv6.length);
                        if (iRnd == -1) {
                            iRnd = 0;
                        }
                        main mainVar2 = mostCurrent;
                        String str = _vvvv6[iRnd];
                        main mainVar3 = mostCurrent;
                        _vvvv0(str, "logo1", _vvvv7[iRnd], "کاملا رایگان-برای دانلود از کافه بازار اینجا کلیک کنید", 1);
                        mostCurrent._activity.Finish();
                        Common.ExitApplication();
                        break;
                    }
                }
                break;
        }
        return true;
    }

    public static String _activity_pause(boolean z) throws Exception {
        return "";
    }

    public static String _activity_resume() throws Exception {
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String _btn_fehrest_click() throws Exception {
        ButtonWrapper buttonWrapper = new ButtonWrapper();
        buttonWrapper.setObject((Button) Common.Sender(mostCurrent.activityBA));
        mostCurrent._vvvvv1.InitializeScaleCenter(mostCurrent.activityBA, "AnimPlus", 0.0f, 0.0f, 1.0f, 1.0f, (View) buttonWrapper.getObject());
        AnimationPlusWrapper animationPlusWrapper = mostCurrent._vvvvv1;
        AnimationPlusWrapper animationPlusWrapper2 = mostCurrent._vvvvv1;
        animationPlusWrapper.SetInterpolator(3);
        mostCurrent._vvvvv1.setDuration(200L);
        mostCurrent._vvvvv1.Start((View) buttonWrapper.getObject());
        _vvvvv2(200L);
        switch (BA.switchObjectToInt(buttonWrapper.getTag(), 1, 2, 3, 4, 5, 6, 7, 8, 9, 10)) {
            case 0:
                BA ba = mostCurrent.activityBA;
                fehrest fehrestVar = mostCurrent._vvv0;
                Common.StartActivity(ba, fehrest.getObject());
                break;
            case 1:
                _favor_p_n1 = 0;
                _favor_target1 = "main";
                BA ba2 = mostCurrent.activityBA;
                favorite favoriteVar = mostCurrent._vvv7;
                Common.StartActivity(ba2, favorite.getObject());
                break;
            case 2:
                int i = (int) Double.parseDouble(_v5.ExecQuerySingleResult("select sign from setting where srl_setting = 2"));
                if (i == 0) {
                    Common.ToastMessageShow("نشانه گذاری نشده است", false);
                    break;
                } else {
                    _content_p_n1 = i;
                    _content_target1 = "main";
                    content contentVar = mostCurrent._vvv6;
                    content._p_no = i;
                    BA ba3 = mostCurrent.activityBA;
                    content contentVar2 = mostCurrent._vvv6;
                    Common.StartActivity(ba3, content.getObject());
                    break;
                }
            case 3:
                _page_num = 0;
                _page_target = "main";
                BA ba4 = mostCurrent.activityBA;
                setting settingVar = mostCurrent._vvvv2;
                Common.StartActivity(ba4, setting.getObject());
                break;
            case 4:
                IntentWrapper intentWrapper = new IntentWrapper();
                intentWrapper.Initialize(IntentWrapper.ACTION_EDIT, "bazaar://details?id=" + _v6);
                Common.StartActivity(mostCurrent.activityBA, intentWrapper.getObject());
                File file = Common.File;
                File file2 = Common.File;
                File.WriteString(File.getDirInternal(), "nazar", BA.ObjectToString(true));
                break;
            case 5:
                BA ba5 = mostCurrent.activityBA;
                info infoVar = mostCurrent._vvvv3;
                Common.StartActivity(ba5, info.getObject());
                break;
            case 6:
                new Phone.PhoneIntents();
                Common.StartActivity(mostCurrent.activityBA, Phone.PhoneIntents.OpenBrowser("bazaar://collection?slug=by_author&aid=esfand2"));
                break;
            case 7:
                BA ba6 = mostCurrent.activityBA;
                reference referenceVar = mostCurrent._vvvv4;
                Common.StartActivity(ba6, reference.getObject());
                break;
            case 8:
                String str = "اپلیکیشن دسر\nhttp://cafebazaar.ir/app/?id=" + _v6;
                IntentWrapper intentWrapper2 = new IntentWrapper();
                intentWrapper2.Initialize(IntentWrapper.ACTION_SEND, "");
                intentWrapper2.SetType("text/plain");
                intentWrapper2.PutExtra("android.intent.extra.TEXT", str);
                intentWrapper2.WrapAsIntentChooser("ارسال از طریق:");
                Common.StartActivity(mostCurrent.activityBA, intentWrapper2.getObject());
                break;
            case 9:
                IntentWrapper intentWrapper3 = new IntentWrapper();
                intentWrapper3.Initialize(IntentWrapper.ACTION_EDIT, "bazaar://details?id=" + _v6);
                Common.StartActivity(mostCurrent.activityBA, intentWrapper3.getObject());
                break;
        }
        return "";
    }

    public static String _get_packagename() throws Exception {
        Reflection reflection = new Reflection();
        _v6 = "";
        _v6 = BA.ObjectToString(reflection.GetStaticField("anywheresoftware.b4a.BA", "packageName"));
        return _v6;
    }

    public static String _globals() throws Exception {
        mostCurrent._typ_f = new TypefaceWrapper();
        mostCurrent._img_logo = new ImageViewWrapper();
        mostCurrent._lbl_title = new LabelWrapper();
        mostCurrent._vvvvv1 = new AnimationPlusWrapper();
        mostCurrent._vvvvv3 = new XmlLayoutBuilder();
        mostCurrent._panel1 = new PanelWrapper();
        main mainVar = mostCurrent;
        _push_str_0 = "";
        main mainVar2 = mostCurrent;
        _push_str_00 = "";
        main mainVar3 = mostCurrent;
        _push_str_000 = "";
        main mainVar4 = mostCurrent;
        _push_str_0000 = "";
        main mainVar5 = mostCurrent;
        _push_str_00000 = "";
        main mainVar6 = mostCurrent;
        _push_str_1 = "";
        mostCurrent._vvvvv4 = new NotificationWrapper();
        main mainVar7 = mostCurrent;
        _vvvv6 = new String[0];
        main mainVar8 = mostCurrent;
        Arrays.fill(_vvvv6, "");
        main mainVar9 = mostCurrent;
        _vvvv7 = new String[0];
        main mainVar10 = mostCurrent;
        Arrays.fill(_vvvv7, "");
        return "";
    }

    public static String _img_logo_click() throws Exception {
        if (_v7 == 2) {
            main mainVar = mostCurrent;
            int iRnd = Common.Rnd(-1, _vvvv6.length);
            if (iRnd == -1) {
                iRnd = 0;
            }
            IntentWrapper intentWrapper = new IntentWrapper();
            PackageManagerWrapper packageManagerWrapper = new PackageManagerWrapper();
            StringBuilder sbAppend = new StringBuilder().append("bazaar://details?id=");
            main mainVar2 = mostCurrent;
            intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, sbAppend.append(_vvvv6[iRnd]).toString());
            new List();
            intentWrapper.SetComponent(BA.ObjectToString(packageManagerWrapper.QueryIntentActivities(intentWrapper.getObject()).Get(0)));
            Common.StartActivity(mostCurrent.activityBA, intentWrapper.getObject());
            return "";
        }
        return "";
    }

    public static void initializeProcessGlobals() {
        if (!processGlobalsRun) {
            processGlobalsRun = true;
            try {
                _process_globals();
                content._process_globals();
                favorite._process_globals();
                fehrest._process_globals();
                search._process_globals();
                setting._process_globals();
                info._process_globals();
                reference._process_globals();
                splash._process_globals();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static String _process_globals() throws Exception {
        _v5 = new SQL();
        _color_r1 = 0;
        _color_g1 = 0;
        _color_b1 = 0;
        _color_r2 = 0;
        _color_g2 = 0;
        _color_b2 = 0;
        _select_size1 = 0;
        _select_size2 = 0;
        _srl_texture = 0;
        _select_font1 = "";
        _select_font2 = "";
        _s_f1 = "";
        _s_f2 = "";
        _space_line = 0.0d;
        _chb_light = false;
        _chb_rotate = false;
        _page_num = 0;
        _content_p_n1 = 0;
        _content_p_n2 = 0;
        _favor_p_n1 = 0;
        _search_p_n1 = 0;
        _page_target = "";
        _content_target1 = "";
        _content_target2 = "";
        _favor_target1 = "";
        _search_target1 = "";
        _txt_search = "";
        _v6 = "";
        _close_content = false;
        _v7 = 0;
        _v0 = 0;
        return "";
    }

    public static String _vvvv0(String str, String str2, String str3, String str4, int i) throws Exception {
        mostCurrent._vvvvv4.Initialize();
        mostCurrent._vvvvv4.setSound(false);
        mostCurrent._vvvvv4.setVibrate(false);
        mostCurrent._vvvvv4.setAutoCancel(true);
        mostCurrent._vvvvv4.setIcon(str2);
        mostCurrent._vvvvv4.setLight(true);
        mostCurrent._vvvvv4.setNumber(i);
        new Phone.PhoneIntents();
        mostCurrent._vvvvv4.SetInfo(processBA, str3, str4, Phone.PhoneIntents.OpenBrowser("bazaar://details?id=" + str));
        mostCurrent._vvvvv4.setSound(false);
        mostCurrent._vvvvv4.setVibrate(false);
        mostCurrent._vvvvv4.Notify(i);
        return "";
    }

    public static String _sabt_nazar() throws Exception {
        IntentWrapper intentWrapper = new IntentWrapper();
        intentWrapper.Initialize(IntentWrapper.ACTION_EDIT, "bazaar://details?id=" + _v6);
        Common.StartActivity(mostCurrent.activityBA, intentWrapper.getObject());
        return "";
    }

    public static String _vvvvv2(long j) throws Exception {
        if (j > 1000) {
            j = 1000;
        }
        DateTime dateTime = Common.DateTime;
        long now = DateTime.getNow();
        while (true) {
            DateTime dateTime2 = Common.DateTime;
            if (DateTime.getNow() <= now + j) {
                Common.DoEvents();
            } else {
                return "";
            }
        }
    }
}
