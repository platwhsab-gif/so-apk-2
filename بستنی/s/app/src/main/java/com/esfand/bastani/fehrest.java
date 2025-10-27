package com.esfand.bastani;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.B4AActivity;
import anywheresoftware.b4a.B4AMenuItem;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.Msgbox;
import anywheresoftware.b4a.agraham.reflection.Reflection;
import anywheresoftware.b4a.agraham.richstring.RichStringBuilder;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.keywords.DateTime;
import anywheresoftware.b4a.keywords.constants.Colors;
import anywheresoftware.b4a.keywords.constants.Gravity;
import anywheresoftware.b4a.keywords.constants.KeyCodes;
import anywheresoftware.b4a.keywords.constants.TypefaceWrapper;
import anywheresoftware.b4a.object.XmlLayoutBuilder;
import anywheresoftware.b4a.objects.ActivityWrapper;
import anywheresoftware.b4a.objects.AnimationWrapper;
import anywheresoftware.b4a.objects.ButtonWrapper;
import anywheresoftware.b4a.objects.ConcreteViewWrapper;
import anywheresoftware.b4a.objects.EditTextWrapper;
import anywheresoftware.b4a.objects.IME;
import anywheresoftware.b4a.objects.LabelWrapper;
import anywheresoftware.b4a.objects.PanelWrapper;
import anywheresoftware.b4a.objects.ScrollViewWrapper;
import anywheresoftware.b4a.objects.ServiceHelper;
import anywheresoftware.b4a.objects.ViewWrapper;
import anywheresoftware.b4a.objects.drawable.CanvasWrapper;
import anywheresoftware.b4a.objects.drawable.GradientDrawable;
import anywheresoftware.b4a.objects.streams.File;
import anywheresoftware.b4a.sql.SQL;
import anywheresoftware.b4j.object.JavaObject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes.dex */
public class fehrest extends Activity implements B4AActivity {
    static boolean afterFirstLayout;
    public static final boolean fullScreen = false;
    public static final boolean includeTitle = false;
    public static fehrest mostCurrent;
    public static WeakReference<Activity> previousOne;
    public static BA processBA;
    ActivityWrapper _activity;
    BA activityBA;
    BALayout layout;
    ArrayList<B4AMenuItem> menuItems;
    static boolean isFirst = true;
    private static boolean processGlobalsRun = false;
    public static int _max_pn = 0;
    public static int _current_pn = 0;
    public static int _top_list = 0;
    public static float _vvvvvvv1 = 0.0f;
    public static float _vvvvvvv2 = 0.0f;
    public static float _vvvvvvv3 = 0.0f;
    public static long _vvvvvvv4 = 0;
    public static String _old_s = "";
    public static int _txt_size = 0;
    public static int _max_size = 0;
    public static int _min_size = 0;
    public static byte[] _vvvvvvv7 = null;
    private Boolean onKeySubExist = null;
    private Boolean onKeyUpSubExist = null;
    public Common __c = null;
    public ScrollViewWrapper _sv_list = null;
    public EditTextWrapper _edt_search = null;
    public PanelWrapper _pnl_header = null;
    public PanelWrapper _pnl_main = null;
    public IME _vvvvvvv5 = null;
    public LabelWrapper _lbl_page = null;
    public ButtonWrapper _btn_toplist = null;
    public AnimationWrapper _vvvvvvv6 = null;
    public ButtonWrapper _btn_r1 = null;
    public ButtonWrapper _btn_l1 = null;
    public ButtonWrapper _btn_zoomin = null;
    public ButtonWrapper _btn_zoomout = null;
    public XmlLayoutBuilder _vvvvv3 = null;
    public PanelWrapper _panel1 = null;
    public main _vvv5 = null;
    public content _vvv6 = null;
    public favorite _vvv7 = null;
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
            processBA = new BA(getApplicationContext(), null, null, "com.esfand.bastani", "com.esfand.bastani.fehrest");
            processBA.loadHtSubs(getClass());
            BALayout.setDeviceScale(getApplicationContext().getResources().getDisplayMetrics().density);
        } else if (previousOne != null && (activity = previousOne.get()) != null && activity != this) {
            BA.LogInfo("Killing previous instance (fehrest).");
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
            if (!fehrest.afterFirstLayout && fehrest.mostCurrent != null) {
                if (fehrest.mostCurrent.layout.getWidth() == 0) {
                    BA.handler.postDelayed(this, 5L);
                    return;
                }
                fehrest.mostCurrent.layout.getLayoutParams().height = fehrest.mostCurrent.layout.getHeight();
                fehrest.mostCurrent.layout.getLayoutParams().width = fehrest.mostCurrent.layout.getWidth();
                fehrest.afterFirstLayout = true;
                fehrest.mostCurrent.afterFirstLayout();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void afterFirstLayout() {
        if (this == mostCurrent) {
            this.activityBA = new BA(this, this.layout, processBA, "com.esfand.bastani", "com.esfand.bastani.fehrest");
            processBA.sharedProcessBA.activityBA = new WeakReference<>(this.activityBA);
            ViewWrapper.lastId = 0;
            this._activity = new ActivityWrapper(this.activityBA, "activity");
            Msgbox.isDismissing = false;
            if (BA.isShellModeRuntimeCheck(processBA)) {
                if (isFirst) {
                    processBA.raiseEvent2(null, true, "SHELL", false, new Object[0]);
                }
                processBA.raiseEvent2(null, true, "CREATE", true, "com.esfand.bastani.fehrest", processBA, this.activityBA, this._activity, Float.valueOf(Common.Density), mostCurrent);
                this._activity.reinitializeForShell(this.activityBA, "activity");
            }
            initializeProcessGlobals();
            initializeGlobals();
            BA.LogInfo("** Activity (fehrest) Create, isFirst = " + isFirst + " **");
            processBA.raiseEvent2(null, true, "activity_create", false, Boolean.valueOf(isFirst));
            isFirst = false;
            if (this == mostCurrent) {
                processBA.setActivityPaused(false);
                BA.LogInfo("** Activity (fehrest) Resume **");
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
            fehrest.processBA.raiseEvent(menuItem.getTitle(), this.eventName + "_click", new Object[0]);
            return true;
        }
    }

    public static Class<?> getObject() {
        return fehrest.class;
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
            Boolean bool = (Boolean) fehrest.processBA.raiseEvent2(fehrest.this._activity, false, "activity_keypress", false, Integer.valueOf(i));
            if (bool == null || bool.booleanValue()) {
                return true;
            }
            if (i != 4) {
                return false;
            }
            fehrest.this.finish();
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
            BA.LogInfo("** Activity (fehrest) Pause, UserClosed = " + this.activityBA.activity.isFinishing() + " **");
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
            if (fehrest.mostCurrent != null && fehrest.mostCurrent == this.activity.get()) {
                fehrest.processBA.setActivityPaused(false);
                BA.LogInfo("** Activity (fehrest) Resume **");
                fehrest.processBA.raiseEvent(fehrest.mostCurrent._activity, "activity_resume", (Object[]) null);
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
        mostCurrent._vvvvvvv5.Initialize("IME");
        CanvasWrapper.BitmapWrapper bitmapWrapper = new CanvasWrapper.BitmapWrapper();
        main mainVar = mostCurrent._vvv5;
        SQL sql = main._v5;
        main mainVar2 = mostCurrent._vvv5;
        String strExecQuerySingleResult2 = sql.ExecQuerySingleResult2("select pic_name from texture where srl_texture=?", new String[]{BA.NumberToString(main._srl_texture)});
        File file = Common.File;
        bitmapWrapper.Initialize(File.getDirInternal(), strExecQuerySingleResult2);
        mostCurrent._activity.SetBackgroundImage(bitmapWrapper.getObject());
        if (z) {
            _current_pn = 1;
        }
        main mainVar3 = mostCurrent._vvv5;
        main._txt_search = "";
        mostCurrent._pnl_header.Initialize(mostCurrent.activityBA, "pnl_header");
        PanelWrapper panelWrapper = mostCurrent._pnl_header;
        Colors colors = Common.Colors;
        panelWrapper.setColor(Colors.LightGray);
        ButtonWrapper buttonWrapper = new ButtonWrapper();
        LabelWrapper labelWrapper = new LabelWrapper();
        CanvasWrapper.BitmapWrapper bitmapWrapper2 = new CanvasWrapper.BitmapWrapper();
        buttonWrapper.Initialize(mostCurrent.activityBA, "btn_search");
        File file2 = Common.File;
        bitmapWrapper2.Initialize(File.getDirAssets(), "search_fehrest.png");
        buttonWrapper.SetBackgroundImage(bitmapWrapper2.getObject());
        Gravity gravity = Common.Gravity;
        buttonWrapper.setGravity(Gravity.FILL);
        mostCurrent._edt_search.Initialize(mostCurrent.activityBA, "edt_search");
        _vvvvv7((ConcreteViewWrapper) AbsObjectWrapper.ConvertToWrapper(new ConcreteViewWrapper(), (View) mostCurrent._edt_search.getObject()), "label_bg");
        EditTextWrapper editTextWrapper = mostCurrent._edt_search;
        Colors colors2 = Common.Colors;
        editTextWrapper.setTextColor(-16777216);
        mostCurrent._edt_search.setTextSize(14.0f);
        mostCurrent._edt_search.setHint("جستجو در فهرست");
        mostCurrent._pnl_header.Initialize(mostCurrent.activityBA, "pnl_header");
        mostCurrent._activity.AddView((View) mostCurrent._pnl_header.getObject(), 0, 0, mostCurrent._activity.getWidth(), (int) (mostCurrent._activity.getHeight() * 0.08d));
        PanelWrapper panelWrapper2 = mostCurrent._pnl_header;
        Colors colors3 = Common.Colors;
        panelWrapper2.setColor(0);
        mostCurrent._pnl_header.AddView((View) buttonWrapper.getObject(), (int) (mostCurrent._pnl_header.getWidth() * 0.1d), (int) (mostCurrent._pnl_header.getHeight() * 0.2d), (int) (mostCurrent._pnl_header.getHeight() * 0.6d), (int) (mostCurrent._pnl_header.getHeight() * 0.6d));
        mostCurrent._pnl_header.AddView((View) mostCurrent._edt_search.getObject(), (int) (mostCurrent._pnl_header.getWidth() * 0.3d), (int) (mostCurrent._pnl_header.getHeight() * 0.15d), (int) (mostCurrent._pnl_header.getWidth() * 0.67d), (int) (mostCurrent._pnl_header.getHeight() * 0.7d));
        new TypefaceWrapper();
        labelWrapper.Initialize(mostCurrent.activityBA, "lbl_header");
        RichStringBuilder.RichString richString = new RichStringBuilder.RichString();
        richString.Initialize("فهرست مطالب");
        TypefaceWrapper typefaceWrapper = Common.Typeface;
        richString.Style(1, 0, richString.getLength());
        labelWrapper.setText(" " + BA.ObjectToString(richString));
        Gravity gravity2 = Common.Gravity;
        Gravity gravity3 = Common.Gravity;
        labelWrapper.setGravity(21);
        Colors colors4 = Common.Colors;
        labelWrapper.setTextColor(-16777216);
        labelWrapper.setTextSize(19.0f);
        labelWrapper.setTypeface(TypefaceWrapper.LoadFromAssets("zar.ttf"));
        mostCurrent._pnl_header.AddView((View) labelWrapper.getObject(), (int) (mostCurrent._pnl_header.getWidth() * 0.31d), (int) (mostCurrent._pnl_header.getHeight() * 0.16d), (int) (mostCurrent._pnl_header.getWidth() * 0.66d), (int) (mostCurrent._pnl_header.getHeight() * 0.68d));
        labelWrapper.SendToBack();
        GradientDrawable gradientDrawable = new GradientDrawable();
        Colors colors5 = Common.Colors;
        Colors colors6 = Common.Colors;
        gradientDrawable.Initialize((GradientDrawable.Orientation) BA.getEnumFromString(GradientDrawable.Orientation.class, "RIGHT_LEFT"), new int[]{Colors.Gray, Colors.LightGray});
        gradientDrawable.setCornerRadius(Common.DipToCurrent(5));
        PanelWrapper panelWrapper3 = new PanelWrapper();
        panelWrapper3.Initialize(mostCurrent.activityBA, "pnl_header_line");
        mostCurrent._activity.AddView((View) panelWrapper3.getObject(), 0, (int) (mostCurrent._activity.getHeight() * 0.08d), mostCurrent._activity.getWidth(), (int) (mostCurrent._activity.getHeight() * 0.005d));
        panelWrapper3.setBackground(gradientDrawable.getObject());
        mostCurrent._edt_search.setWrap(false);
        mostCurrent._edt_search.setSingleLine(true);
        mostCurrent._edt_search.setVisible(false);
        main mainVar4 = mostCurrent._vvv5;
        _max_pn = (int) Double.parseDouble(main._v5.ExecQuerySingleResult("SELECT max(srl_content) FROM content "));
        mostCurrent._pnl_main.Initialize(mostCurrent.activityBA, "pnl_main");
        mostCurrent._activity.AddView((View) mostCurrent._pnl_main.getObject(), 0, (int) (mostCurrent._activity.getHeight() * 0.09d), Common.PerXToCurrent(100.0f, mostCurrent.activityBA), (int) (mostCurrent._activity.getHeight() * 0.91d));
        new TypefaceWrapper();
        mostCurrent._lbl_page.Initialize(mostCurrent.activityBA, "lbl_page");
        LabelWrapper labelWrapper2 = mostCurrent._lbl_page;
        Colors colors7 = Common.Colors;
        labelWrapper2.setTextColor(-16777216);
        mostCurrent._lbl_page.setTextSize(14.0f);
        LabelWrapper labelWrapper3 = mostCurrent._lbl_page;
        Gravity gravity4 = Common.Gravity;
        Gravity gravity5 = Common.Gravity;
        labelWrapper3.setGravity(19);
        mostCurrent._lbl_page.setTypeface(TypefaceWrapper.LoadFromAssets("zar.ttf"));
        mostCurrent._lbl_page.setText("صفحه " + BA.NumberToString(_current_pn) + " از " + BA.NumberToString(_max_pn));
        _max_size = 28;
        _min_size = 12;
        main mainVar5 = mostCurrent._vvv5;
        _txt_size = main._select_size1;
        _create_list("");
        Reflection reflection = new Reflection();
        reflection.RunStaticMethod("ir.adad.AdadB4APlugin", "createAdView", new Object[]{reflection.GetActivity(processBA), "bottom", "center"}, new String[]{"android.app.Activity", "java.lang.String", "java.lang.String"});
        main mainVar6 = mostCurrent._vvv5;
        switch (BA.switchObjectToInt(Integer.valueOf(main._v7), 2)) {
            case 0:
                mostCurrent._vvvvv3.LoadXmlLayout(mostCurrent.activityBA, (ViewGroup) mostCurrent._pnl_header.getObject(), "adad");
                break;
        }
        return "";
    }

    public static boolean _activity_keypress(int i) throws Exception {
        KeyCodes keyCodes = Common.KeyCodes;
        if (i != 4) {
            return false;
        }
        BA ba = mostCurrent.activityBA;
        main mainVar = mostCurrent._vvv5;
        Common.StartActivity(ba, main.getObject());
        mostCurrent._activity.Finish();
        return true;
    }

    public static String _activity_pause(boolean z) throws Exception {
        return "";
    }

    public static String _activity_resume() throws Exception {
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String _btn_search_click() throws Exception {
        AnimationWrapper animationWrapper = new AnimationWrapper();
        new ButtonWrapper().setObject((Button) Common.Sender(mostCurrent.activityBA));
        if (!mostCurrent._edt_search.getVisible()) {
            animationWrapper.InitializeTranslate(mostCurrent.activityBA, "", 0.0f, -r5.getHeight(), 0.0f, r5.getTop());
            animationWrapper.setDuration(600L);
            animationWrapper.Start((View) mostCurrent._edt_search.getObject());
            mostCurrent._edt_search.setVisible(true);
            mostCurrent._vvvvvvv5.ShowKeyboard((View) mostCurrent._edt_search.getObject());
            return "";
        }
        mostCurrent._edt_search.setText("");
        mostCurrent._edt_search.setVisible(false);
        animationWrapper.InitializeScale(mostCurrent.activityBA, "", 0.0f, 0.0f, 0.0f, -r5.getHeight());
        animationWrapper.setDuration(900L);
        animationWrapper.Start((View) mostCurrent._edt_search.getObject());
        mostCurrent._vvvvvvv5.HideKeyboard(mostCurrent.activityBA);
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String _create_list(String str) throws Exception {
        mostCurrent._pnl_main.RemoveAllViews();
        _top_list = (int) (mostCurrent._pnl_main.getHeight() * 0.005d);
        mostCurrent._sv_list.Initialize(mostCurrent.activityBA, 0);
        SQL.CursorWrapper cursorWrapper = new SQL.CursorWrapper();
        if (!str.equals("")) {
            main mainVar = mostCurrent._vvv5;
            cursorWrapper.setObject(main._v5.ExecQuery("SELECT srl_content,n_fehrest FROM content where n_fehrest like \"" + ("%" + str + "%") + Common.QUOTE));
        } else {
            main mainVar2 = mostCurrent._vvv5;
            cursorWrapper.setObject(main._v5.ExecQuery("SELECT srl_content,n_fehrest FROM content"));
        }
        mostCurrent._pnl_main.setHeight((int) (mostCurrent._activity.getHeight() * 0.91d));
        mostCurrent._pnl_main.AddView((View) mostCurrent._sv_list.getObject(), 0, 0, mostCurrent._pnl_main.getWidth(), mostCurrent._pnl_main.getHeight());
        String[] strArr = new String[cursorWrapper.getColumnCount()];
        Arrays.fill(strArr, "");
        int rowCount = cursorWrapper.getRowCount() - 1;
        for (int i = 0; i <= rowCount; i = i + 0 + 1) {
            cursorWrapper.setPosition(i);
            int columnCount = cursorWrapper.getColumnCount() - 1;
            for (int i2 = 0; i2 <= columnCount; i2 = i2 + 0 + 1) {
                strArr[i2] = cursorWrapper.GetString2(i2);
            }
            _create_pnl(strArr, 0);
        }
        cursorWrapper.Close();
        mostCurrent._sv_list.getPanel().setHeight(_top_list);
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String _create_pnl(String[] strArr, int i) throws Exception {
        new TypefaceWrapper();
        anywheresoftware.b4a.objects.drawable.GradientDrawable gradientDrawable = new anywheresoftware.b4a.objects.drawable.GradientDrawable();
        anywheresoftware.b4a.objects.drawable.GradientDrawable gradientDrawable2 = new anywheresoftware.b4a.objects.drawable.GradientDrawable();
        anywheresoftware.b4a.objects.drawable.GradientDrawable gradientDrawable3 = new anywheresoftware.b4a.objects.drawable.GradientDrawable();
        int[] iArr = new int[2];
        Colors colors = Common.Colors;
        Colors colors2 = Common.Colors;
        int[] iArr2 = {Colors.RGB(140, 170, 225), Colors.RGB(140, 170, 225)};
        Colors colors3 = Common.Colors;
        Colors colors4 = Common.Colors;
        int[] iArr3 = {Colors.Gray, Colors.LightGray};
        if (i != 0) {
            Colors colors5 = Common.Colors;
            iArr[0] = Colors.RGB(250, 250, 200);
            Colors colors6 = Common.Colors;
            iArr[1] = Colors.RGB(250, 250, 200);
        } else {
            Colors colors7 = Common.Colors;
            iArr[0] = -1;
            Colors colors8 = Common.Colors;
            iArr[1] = -1;
        }
        gradientDrawable.Initialize((GradientDrawable.Orientation) BA.getEnumFromString(GradientDrawable.Orientation.class, "TOP_BOTTOM"), iArr2);
        gradientDrawable2.Initialize((GradientDrawable.Orientation) BA.getEnumFromString(GradientDrawable.Orientation.class, "RIGHT_LEFT"), iArr3);
        gradientDrawable3.Initialize((GradientDrawable.Orientation) BA.getEnumFromString(GradientDrawable.Orientation.class, "RIGHT_LEFT"), iArr);
        gradientDrawable.setCornerRadius(Common.DipToCurrent(20));
        gradientDrawable2.setCornerRadius(Common.DipToCurrent(10));
        gradientDrawable3.setCornerRadius(Common.DipToCurrent(8));
        PanelWrapper panelWrapper = new PanelWrapper();
        panelWrapper.Initialize(mostCurrent.activityBA, "pnl_list");
        if (i != 0) {
            panelWrapper.setTag(Double.valueOf(-Double.parseDouble(strArr[0])));
        } else {
            panelWrapper.setTag(strArr[0]);
        }
        Colors colors9 = Common.Colors;
        panelWrapper.setColor(0);
        if (i != 0) {
            mostCurrent._sv_list.getPanel().AddView((View) panelWrapper.getObject(), (int) (mostCurrent._sv_list.getWidth() * 0.03d), _top_list, (int) (mostCurrent._sv_list.getWidth() * 0.94d), (int) (mostCurrent._pnl_main.getHeight() * 0.1d));
        } else {
            mostCurrent._sv_list.getPanel().AddView((View) panelWrapper.getObject(), (int) (mostCurrent._sv_list.getWidth() * 0.03d), _top_list, (int) (mostCurrent._sv_list.getWidth() * 0.94d), (int) (mostCurrent._pnl_main.getHeight() * 0.1d));
        }
        RichStringBuilder.RichString richString = new RichStringBuilder.RichString();
        richString.Initialize(strArr[1]);
        LabelWrapper labelWrapper = new LabelWrapper();
        labelWrapper.Initialize(mostCurrent.activityBA, "");
        Gravity gravity = Common.Gravity;
        Gravity gravity2 = Common.Gravity;
        labelWrapper.setGravity(21);
        Colors colors10 = Common.Colors;
        main mainVar = mostCurrent._vvv5;
        int i2 = main._color_r1;
        main mainVar2 = mostCurrent._vvv5;
        int i3 = main._color_g1;
        main mainVar3 = mostCurrent._vvv5;
        labelWrapper.setTextColor(Colors.RGB(i2, i3, main._color_b1));
        TypefaceWrapper typefaceWrapper = Common.Typeface;
        richString.Style(0, 0, richString.getLength());
        labelWrapper.setTextSize((_txt_size - 0) - 1);
        TypefaceWrapper typefaceWrapper2 = Common.Typeface;
        main mainVar4 = mostCurrent._vvv5;
        labelWrapper.setTypeface(TypefaceWrapper.LoadFromAssets(main._s_f1));
        labelWrapper.setText(richString.getObject());
        panelWrapper.AddView((View) labelWrapper.getObject(), (int) (panelWrapper.getWidth() * 0.02d), (int) (panelWrapper.getHeight() * 0.01d), (int) (panelWrapper.getWidth() * (0.94d - (0.025d * (-1)))), (int) (panelWrapper.getHeight() * 0.98d));
        new TypefaceWrapper();
        LabelWrapper labelWrapper2 = new LabelWrapper();
        labelWrapper2.Initialize(mostCurrent.activityBA, "");
        labelWrapper2.setText(strArr[0]);
        Gravity gravity3 = Common.Gravity;
        Gravity gravity4 = Common.Gravity;
        labelWrapper2.setGravity(51);
        labelWrapper2.setTextSize(_txt_size - 4);
        Colors colors11 = Common.Colors;
        main mainVar5 = mostCurrent._vvv5;
        int i4 = main._color_r1;
        main mainVar6 = mostCurrent._vvv5;
        int i5 = main._color_g1;
        main mainVar7 = mostCurrent._vvv5;
        labelWrapper2.setTextColor(Colors.RGB(i4, i5, main._color_b1));
        main mainVar8 = mostCurrent._vvv5;
        labelWrapper2.setTypeface(TypefaceWrapper.LoadFromAssets(main._s_f1));
        panelWrapper.AddView((View) labelWrapper2.getObject(), (int) (panelWrapper.getWidth() * 0.04d), (int) (panelWrapper.getHeight() * 0.55d), (int) (panelWrapper.getWidth() * 0.2d), (int) (panelWrapper.getHeight() * 0.45d));
        PanelWrapper panelWrapper2 = new PanelWrapper();
        panelWrapper2.Initialize(mostCurrent.activityBA, "");
        panelWrapper2.setBackground(gradientDrawable2.getObject());
        mostCurrent._sv_list.getPanel().AddView((View) panelWrapper2.getObject(), (int) (mostCurrent._sv_list.getWidth() * 0.03d), (int) (_top_list + panelWrapper.getHeight() + (mostCurrent._pnl_main.getHeight() * 0.004d)), (int) (mostCurrent._sv_list.getWidth() * 0.94d), (int) (mostCurrent._activity.getHeight() * 0.002d));
        _top_list = (int) (_top_list + (mostCurrent._pnl_main.getHeight() * 0.109d));
        return "";
    }

    public static String _edt_search_textchanged(String str, String str2) throws Exception {
        if (str2.equals("")) {
            _create_list("");
            return "";
        }
        fehrest fehrestVar = mostCurrent;
        if (!_old_s.equals(str2)) {
            fehrest fehrestVar2 = mostCurrent;
            _old_s = str2;
            _create_list(str2);
        }
        return "";
    }

    public static String _globals() throws Exception {
        mostCurrent._sv_list = new ScrollViewWrapper();
        mostCurrent._edt_search = new EditTextWrapper();
        mostCurrent._pnl_header = new PanelWrapper();
        _top_list = 0;
        mostCurrent._pnl_main = new PanelWrapper();
        _vvvvvvv1 = 0.0f;
        _vvvvvvv2 = 0.0f;
        _vvvvvvv3 = 0.0f;
        _vvvvvvv4 = 0L;
        fehrest fehrestVar = mostCurrent;
        _old_s = "";
        mostCurrent._vvvvvvv5 = new IME();
        mostCurrent._lbl_page = new LabelWrapper();
        mostCurrent._btn_toplist = new ButtonWrapper();
        mostCurrent._vvvvvvv6 = new AnimationWrapper();
        mostCurrent._btn_r1 = new ButtonWrapper();
        mostCurrent._btn_l1 = new ButtonWrapper();
        mostCurrent._btn_zoomin = new ButtonWrapper();
        mostCurrent._btn_zoomout = new ButtonWrapper();
        _txt_size = 0;
        _max_size = 0;
        _min_size = 0;
        _vvvvvvv7 = new byte[0];
        mostCurrent._vvvvv3 = new XmlLayoutBuilder();
        mostCurrent._panel1 = new PanelWrapper();
        return "";
    }

    public static String _pnl_list_click() throws Exception {
        return "";
    }

    public static String _pnl_list_touch(int i, float f, float f2) throws Exception {
        ActivityWrapper activityWrapper = mostCurrent._activity;
        if (i == 2) {
            DateTime dateTime = Common.DateTime;
            if (DateTime.getNow() - _vvvvvvv4 < 20 || Common.Abs(Common.Round(f) - _vvvvvvv3) < Common.DipToCurrent(1)) {
                return "";
            }
        }
        PanelWrapper panelWrapper = new PanelWrapper();
        panelWrapper.setObject((ViewGroup) Common.Sender(mostCurrent.activityBA));
        if (Common.Ceil(BA.ObjectToNumber(panelWrapper.getTag())) == 0.0d) {
            return "";
        }
        switch (BA.switchObjectToInt(Integer.valueOf(i), 1, 0)) {
            case 0:
                if (f > 0.0f && f < panelWrapper.getWidth() && f2 > 0.0f && f2 < panelWrapper.getHeight()) {
                    content contentVar = mostCurrent._vvv6;
                    content._p_no = (int) BA.ObjectToNumber(panelWrapper.getTag());
                    main mainVar = mostCurrent._vvv5;
                    content contentVar2 = mostCurrent._vvv6;
                    main._content_p_n1 = content._p_no;
                    main mainVar2 = mostCurrent._vvv5;
                    main._content_target1 = "fehrest";
                    BA ba = mostCurrent.activityBA;
                    content contentVar3 = mostCurrent._vvv6;
                    Common.StartActivity(ba, content.getObject());
                    if (BA.ObjectToNumber(panelWrapper.getTag()) < 0.0d) {
                        Colors colors = Common.Colors;
                        panelWrapper.setColor(Colors.RGB(250, 250, 200));
                        break;
                    } else {
                        Colors colors2 = Common.Colors;
                        panelWrapper.setColor(0);
                        break;
                    }
                }
                break;
            case 1:
                Colors colors3 = Common.Colors;
                panelWrapper.setColor(Colors.LightGray);
                _vvvvvvv1 = f;
                _vvvvvvv2 = f2;
                break;
            default:
                if (BA.ObjectToNumber(panelWrapper.getTag()) < 0.0d) {
                    Colors colors4 = Common.Colors;
                    panelWrapper.setColor(Colors.RGB(250, 250, 200));
                    break;
                } else {
                    Colors colors5 = Common.Colors;
                    panelWrapper.setColor(0);
                    break;
                }
        }
        return BA.ObjectToString(true);
    }

    public static String _process_globals() throws Exception {
        _max_pn = 0;
        _current_pn = 0;
        return "";
    }

    public static String _vvvvv7(ConcreteViewWrapper concreteViewWrapper, String str) throws Exception {
        Reflection reflection = new Reflection();
        int iObjectToNumber = (int) BA.ObjectToNumber(reflection.GetStaticField(BA.ObjectToString(reflection.GetStaticField("anywheresoftware.b4a.BA", "packageName")) + ".R$drawable", str));
        reflection.Target = reflection.GetContext(processBA);
        reflection.Target = reflection.RunMethod("getResources");
        concreteViewWrapper.setBackground((Drawable) reflection.RunMethod2("getDrawable", BA.NumberToString(iObjectToNumber), "java.lang.int"));
        return "";
    }

    public static String _vvvvvvv0(ConcreteViewWrapper concreteViewWrapper, int i, int i2, int i3, int i4) throws Exception {
        JavaObject javaObject = new JavaObject();
        javaObject.setObject(concreteViewWrapper.getObject());
        javaObject.RunMethod("setPadding", new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)});
        return "";
    }
}
