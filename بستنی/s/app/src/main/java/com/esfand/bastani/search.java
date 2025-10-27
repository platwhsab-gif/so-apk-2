package com.esfand.bastani;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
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
import anywheresoftware.b4a.objects.streams.File;
import anywheresoftware.b4a.sql.SQL;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes.dex */
public class search extends Activity implements B4AActivity {
    static boolean afterFirstLayout;
    public static final boolean fullScreen = false;
    public static final boolean includeTitle = false;
    public static search mostCurrent;
    public static WeakReference<Activity> previousOne;
    public static BA processBA;
    ActivityWrapper _activity;
    BA activityBA;
    BALayout layout;
    ArrayList<B4AMenuItem> menuItems;
    static boolean isFirst = true;
    private static boolean processGlobalsRun = false;
    public static int _top_list = 0;
    public static float _vvvvvvv1 = 0.0f;
    public static float _vvvvvvv2 = 0.0f;
    public static float _vvvvvvv3 = 0.0f;
    public static long _vvvvvvv4 = 0;
    private Boolean onKeySubExist = null;
    private Boolean onKeyUpSubExist = null;
    public Common __c = null;
    public ScrollViewWrapper _sv_list = null;
    public EditTextWrapper _edt_search = null;
    public PanelWrapper _pnl_header = null;
    public PanelWrapper _pnl_header2 = null;
    public PanelWrapper _pnl_main = null;
    public LabelWrapper _lbl_header = null;
    public ButtonWrapper _btn_search = null;
    public PanelWrapper _pnl_footer = null;
    public LabelWrapper _lbl_find = null;
    public IME _vvvvv0 = null;
    public AnimationWrapper _vvvvvv4 = null;
    public main _vvv5 = null;
    public content _vvv6 = null;
    public favorite _vvv7 = null;
    public fehrest _vvv0 = null;
    public setting _vvvv2 = null;
    public info _vvvv3 = null;
    public reference _vvvv4 = null;
    public splash _vvvv5 = null;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) throws SecurityException {
        Activity activity;
        super.onCreate(bundle);
        if (isFirst) {
            processBA = new BA(getApplicationContext(), null, null, "com.esfand.bastani", "com.esfand.bastani.search");
            processBA.loadHtSubs(getClass());
            BALayout.setDeviceScale(getApplicationContext().getResources().getDisplayMetrics().density);
        } else if (previousOne != null && (activity = previousOne.get()) != null && activity != this) {
            BA.LogInfo("Killing previous instance (search).");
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
            if (!search.afterFirstLayout && search.mostCurrent != null) {
                if (search.mostCurrent.layout.getWidth() == 0) {
                    BA.handler.postDelayed(this, 5L);
                    return;
                }
                search.mostCurrent.layout.getLayoutParams().height = search.mostCurrent.layout.getHeight();
                search.mostCurrent.layout.getLayoutParams().width = search.mostCurrent.layout.getWidth();
                search.afterFirstLayout = true;
                search.mostCurrent.afterFirstLayout();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void afterFirstLayout() {
        if (this == mostCurrent) {
            this.activityBA = new BA(this, this.layout, processBA, "com.esfand.bastani", "com.esfand.bastani.search");
            processBA.sharedProcessBA.activityBA = new WeakReference<>(this.activityBA);
            ViewWrapper.lastId = 0;
            this._activity = new ActivityWrapper(this.activityBA, "activity");
            Msgbox.isDismissing = false;
            if (BA.isShellModeRuntimeCheck(processBA)) {
                if (isFirst) {
                    processBA.raiseEvent2(null, true, "SHELL", false, new Object[0]);
                }
                processBA.raiseEvent2(null, true, "CREATE", true, "com.esfand.bastani.search", processBA, this.activityBA, this._activity, Float.valueOf(Common.Density), mostCurrent);
                this._activity.reinitializeForShell(this.activityBA, "activity");
            }
            initializeProcessGlobals();
            initializeGlobals();
            BA.LogInfo("** Activity (search) Create, isFirst = " + isFirst + " **");
            processBA.raiseEvent2(null, true, "activity_create", false, Boolean.valueOf(isFirst));
            isFirst = false;
            if (this == mostCurrent) {
                processBA.setActivityPaused(false);
                BA.LogInfo("** Activity (search) Resume **");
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
            search.processBA.raiseEvent(menuItem.getTitle(), this.eventName + "_click", new Object[0]);
            return true;
        }
    }

    public static Class<?> getObject() {
        return search.class;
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
            Boolean bool = (Boolean) search.processBA.raiseEvent2(search.this._activity, false, "activity_keypress", false, Integer.valueOf(i));
            if (bool == null || bool.booleanValue()) {
                return true;
            }
            if (i != 4) {
                return false;
            }
            search.this.finish();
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
            BA.LogInfo("** Activity (search) Pause, UserClosed = " + this.activityBA.activity.isFinishing() + " **");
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
            if (search.mostCurrent != null && search.mostCurrent == this.activity.get()) {
                search.processBA.setActivityPaused(false);
                BA.LogInfo("** Activity (search) Resume **");
                search.processBA.raiseEvent(search.mostCurrent._activity, "activity_resume", (Object[]) null);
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
        CanvasWrapper.BitmapWrapper bitmapWrapper = new CanvasWrapper.BitmapWrapper();
        main mainVar = mostCurrent._vvv5;
        SQL sql = main._v5;
        main mainVar2 = mostCurrent._vvv5;
        String strExecQuerySingleResult2 = sql.ExecQuerySingleResult2("select pic_name from texture where srl_texture=?", new String[]{BA.NumberToString(main._srl_texture)});
        File file = Common.File;
        bitmapWrapper.Initialize(File.getDirInternal(), strExecQuerySingleResult2);
        mostCurrent._activity.SetBackgroundImage(bitmapWrapper.getObject());
        new TypefaceWrapper();
        RichStringBuilder.RichString richString = new RichStringBuilder.RichString();
        mostCurrent._pnl_header.Initialize(mostCurrent.activityBA, "pnl_header");
        mostCurrent._activity.AddView((View) mostCurrent._pnl_header.getObject(), 0, 0, mostCurrent._activity.getWidth(), (int) (mostCurrent._activity.getHeight() * 0.08d));
        PanelWrapper panelWrapper = mostCurrent._pnl_header;
        Colors colors = Common.Colors;
        panelWrapper.setColor(0);
        mostCurrent._lbl_header.Initialize(mostCurrent.activityBA, "lbl_header");
        richString.Initialize("جستجو در متن");
        TypefaceWrapper typefaceWrapper = Common.Typeface;
        richString.Style(1, 0, richString.getLength());
        mostCurrent._lbl_header.setText(richString.getObject());
        LabelWrapper labelWrapper = mostCurrent._lbl_header;
        Colors colors2 = Common.Colors;
        labelWrapper.setTextColor(-16777216);
        LabelWrapper labelWrapper2 = mostCurrent._lbl_header;
        Gravity gravity = Common.Gravity;
        labelWrapper2.setGravity(17);
        mostCurrent._lbl_header.setTypeface(TypefaceWrapper.LoadFromAssets("zar.ttf"));
        mostCurrent._lbl_header.setTextSize(19.0f);
        mostCurrent._pnl_header.AddView((View) mostCurrent._lbl_header.getObject(), (int) (mostCurrent._pnl_header.getWidth() * 0.15d), (int) (mostCurrent._pnl_header.getHeight() * 0.15d), (int) (mostCurrent._pnl_header.getWidth() * 0.7d), (int) (mostCurrent._pnl_header.getHeight() * 0.7d));
        mostCurrent._pnl_header2.Initialize(mostCurrent.activityBA, "pnl_header2");
        mostCurrent._activity.AddView((View) mostCurrent._pnl_header2.getObject(), 0, (int) (mostCurrent._activity.getHeight() * 0.08d), mostCurrent._activity.getWidth(), (int) (mostCurrent._activity.getHeight() * 0.08d));
        PanelWrapper panelWrapper2 = mostCurrent._pnl_header2;
        Colors colors3 = Common.Colors;
        panelWrapper2.setColor(Colors.ARGB(120, 225, 225, 225));
        new TypefaceWrapper();
        mostCurrent._edt_search.Initialize(mostCurrent.activityBA, "edt_search");
        _vvvvv7((ConcreteViewWrapper) AbsObjectWrapper.ConvertToWrapper(new ConcreteViewWrapper(), (View) mostCurrent._edt_search.getObject()), "label_bg");
        EditTextWrapper editTextWrapper = mostCurrent._edt_search;
        Colors colors4 = Common.Colors;
        editTextWrapper.setTextColor(-16777216);
        mostCurrent._edt_search.setTextSize(19.0f);
        mostCurrent._edt_search.setHint("جستجو در متن");
        mostCurrent._edt_search.setForceDoneButton(true);
        mostCurrent._edt_search.setSingleLine(true);
        mostCurrent._edt_search.setTypeface(TypefaceWrapper.LoadFromAssets("zar.ttf"));
        mostCurrent._pnl_header2.AddView((View) mostCurrent._edt_search.getObject(), (int) (mostCurrent._pnl_header2.getWidth() * 0.17d), (int) (mostCurrent._pnl_header2.getHeight() * 0.1d), (int) (mostCurrent._pnl_header2.getWidth() * 0.8d), (int) (mostCurrent._pnl_header2.getHeight() * 0.8d));
        mostCurrent._btn_search.Initialize(mostCurrent.activityBA, "btn_search");
        mostCurrent._pnl_header2.AddView((View) mostCurrent._btn_search.getObject(), (int) (mostCurrent._pnl_header2.getWidth() * 0.02d), (int) (mostCurrent._pnl_header2.getHeight() * 0.02d), (int) (mostCurrent._pnl_header2.getHeight() * 0.94d), (int) (mostCurrent._pnl_header2.getHeight() * 0.94d));
        CanvasWrapper.BitmapWrapper bitmapWrapper2 = new CanvasWrapper.BitmapWrapper();
        File file2 = Common.File;
        bitmapWrapper2.Initialize(File.getDirAssets(), "search_fehrest.png");
        mostCurrent._btn_search.SetBackgroundImage(bitmapWrapper2.getObject());
        ButtonWrapper buttonWrapper = mostCurrent._btn_search;
        Gravity gravity2 = Common.Gravity;
        buttonWrapper.setGravity(Gravity.FILL);
        mostCurrent._pnl_main.Initialize(mostCurrent.activityBA, "pnl_main");
        mostCurrent._activity.AddView((View) mostCurrent._pnl_main.getObject(), 0, (int) (mostCurrent._activity.getHeight() * 0.16d), mostCurrent._activity.getWidth(), (int) (mostCurrent._activity.getHeight() * 0.79d));
        PanelWrapper panelWrapper3 = mostCurrent._pnl_main;
        Colors colors5 = Common.Colors;
        panelWrapper3.setColor(0);
        mostCurrent._pnl_footer.Initialize(mostCurrent.activityBA, "pnl_footer");
        mostCurrent._activity.AddView((View) mostCurrent._pnl_footer.getObject(), 0, (int) (mostCurrent._activity.getHeight() * 0.95d), mostCurrent._activity.getWidth(), (int) (mostCurrent._activity.getHeight() * 0.05d));
        PanelWrapper panelWrapper4 = mostCurrent._pnl_footer;
        Colors colors6 = Common.Colors;
        panelWrapper4.setColor(0);
        mostCurrent._lbl_find.Initialize(mostCurrent.activityBA, "lbl_find");
        mostCurrent._pnl_footer.AddView((View) mostCurrent._lbl_find.getObject(), (int) (mostCurrent._pnl_footer.getWidth() * 0.04d), (int) (mostCurrent._pnl_footer.getHeight() * 0.02d), (int) (mostCurrent._pnl_footer.getWidth() * 0.55d), (int) (mostCurrent._pnl_footer.getHeight() * 0.96d));
        LabelWrapper labelWrapper3 = mostCurrent._lbl_find;
        Gravity gravity3 = Common.Gravity;
        Gravity gravity4 = Common.Gravity;
        labelWrapper3.setGravity(19);
        LabelWrapper labelWrapper4 = mostCurrent._lbl_find;
        Colors colors7 = Common.Colors;
        labelWrapper4.setTextColor(-16777216);
        mostCurrent._lbl_find.setTextSize(16.0f);
        main mainVar3 = mostCurrent._vvv5;
        main._v5.ExecQuerySingleResult2("SELECT Font_En FROM Fonts where Font_Show=? ", new String[]{"Zar"});
        LabelWrapper labelWrapper5 = mostCurrent._lbl_find;
        TypefaceWrapper typefaceWrapper2 = Common.Typeface;
        labelWrapper5.setTypeface(TypefaceWrapper.LoadFromAssets("zar.ttf"));
        mostCurrent._sv_list.Initialize(mostCurrent.activityBA, 0);
        mostCurrent._pnl_main.AddView((View) mostCurrent._sv_list.getObject(), 0, 0, mostCurrent._pnl_main.getWidth(), mostCurrent._pnl_main.getHeight());
        mostCurrent._vvvvv0.Initialize("IME1");
        mostCurrent._vvvvv0.AddHandleActionEvent((EditText) mostCurrent._edt_search.getObject(), mostCurrent.activityBA);
        _vvvvvv1(mostCurrent._edt_search);
        main mainVar4 = mostCurrent._vvv5;
        if (!main._txt_search.equals("")) {
            EditTextWrapper editTextWrapper2 = mostCurrent._edt_search;
            main mainVar5 = mostCurrent._vvv5;
            editTextWrapper2.setText(main._txt_search);
            _btn_search_click();
        }
        Reflection reflection = new Reflection();
        reflection.RunStaticMethod("ir.adad.AdadB4APlugin", "createAdView", new Object[]{reflection.GetActivity(processBA), "bottom", "center"}, new String[]{"android.app.Activity", "java.lang.String", "java.lang.String"});
        return "";
    }

    public static boolean _activity_keypress(int i) throws Exception {
        KeyCodes keyCodes = Common.KeyCodes;
        if (i != 4) {
            return false;
        }
        content contentVar = mostCurrent._vvv6;
        main mainVar = mostCurrent._vvv5;
        content._p_no = main._search_p_n1;
        BA ba = mostCurrent.activityBA;
        main mainVar2 = mostCurrent._vvv5;
        Common.StartActivity(ba, main._search_target1);
        mostCurrent._activity.Finish();
        return true;
    }

    public static String _activity_pause(boolean z) throws Exception {
        return "";
    }

    public static String _activity_resume() throws Exception {
        return "";
    }

    public static String _btn_search_click() throws Exception {
        SQL.CursorWrapper cursorWrapper = new SQL.CursorWrapper();
        main mainVar = mostCurrent._vvv5;
        main._txt_search = mostCurrent._edt_search.getText();
        mostCurrent._sv_list.getPanel().RemoveAllViews();
        if (mostCurrent._edt_search.getText().equals(" ") || mostCurrent._edt_search.getText().equals("")) {
            mostCurrent._lbl_find.setText("تعداد یافته ها : 0");
            return "";
        }
        String str = "select srl_content,n_content,n_fehrest from Content where n_content like \"" + ("%" + mostCurrent._edt_search.getText() + "%") + Common.QUOTE;
        main mainVar2 = mostCurrent._vvv5;
        cursorWrapper.setObject(main._v5.ExecQuery(str));
        mostCurrent._vvvvv0.HideKeyboard(mostCurrent.activityBA);
        if (cursorWrapper.getRowCount() == 0) {
            Common.ToastMessageShow("موردی یافت نشد", false);
            mostCurrent._lbl_find.setText("تعداد یافته ها : " + BA.NumberToString(cursorWrapper.getRowCount()));
            cursorWrapper.Close();
            return BA.ObjectToString(true);
        }
        _top_list = 0;
        String[] strArr = new String[cursorWrapper.getColumnCount()];
        Arrays.fill(strArr, "");
        int rowCount = cursorWrapper.getRowCount() - 1;
        for (int i = 0; i <= rowCount; i = i + 0 + 1) {
            cursorWrapper.setPosition(i);
            int columnCount = cursorWrapper.getColumnCount() - 1;
            for (int i2 = 0; i2 <= columnCount; i2 = i2 + 0 + 1) {
                strArr[i2] = cursorWrapper.GetString2(i2);
            }
            _create_panel(strArr);
        }
        mostCurrent._lbl_find.setText("تعداد یافته ها : " + BA.NumberToString(cursorWrapper.getRowCount()));
        cursorWrapper.Close();
        mostCurrent._sv_list.getPanel().setHeight(_top_list);
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String _create_panel(String[] strArr) throws Exception {
        String strSubstring;
        int iIndexOf;
        String strSubstring2;
        PanelWrapper panelWrapper = new PanelWrapper();
        LabelWrapper labelWrapper = new LabelWrapper();
        LabelWrapper labelWrapper2 = new LabelWrapper();
        LabelWrapper labelWrapper3 = new LabelWrapper();
        String text = mostCurrent._edt_search.getText();
        String strReplace = strArr[1].replace(Common.CRLF, " ");
        int iIndexOf2 = strReplace.indexOf(text) - 15;
        int length = strReplace.length();
        if (iIndexOf2 >= 0) {
            if (iIndexOf2 + 50 > length) {
                strSubstring2 = strReplace.substring(iIndexOf2, length);
            } else {
                strSubstring2 = strReplace.substring(iIndexOf2, iIndexOf2 + 50);
            }
            strSubstring = strSubstring2.substring(strSubstring2.indexOf(" ") + 1);
        } else {
            if (50 <= length) {
                strSubstring = strReplace.substring(0, 50);
            } else {
                strSubstring = strReplace.substring(0, length);
            }
            if (strSubstring.indexOf(text) > 0 && (iIndexOf = strSubstring.indexOf(" ")) < strSubstring.indexOf(text)) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
        }
        int iLastIndexOf = strSubstring.lastIndexOf(" ");
        if (iLastIndexOf > 0 && strSubstring.lastIndexOf(text) < iLastIndexOf) {
            strSubstring = strSubstring.substring(0, iLastIndexOf);
        }
        String strTrim = strSubstring.trim();
        panelWrapper.Initialize(mostCurrent.activityBA, "pnl_list");
        panelWrapper.setTag(strArr[0]);
        _vvvvv7((ConcreteViewWrapper) AbsObjectWrapper.ConvertToWrapper(new ConcreteViewWrapper(), (View) panelWrapper.getObject()), "pnl_search");
        mostCurrent._sv_list.getPanel().AddView((View) panelWrapper.getObject(), (int) (mostCurrent._sv_list.getWidth() * 0.01d), _top_list, (int) (mostCurrent._sv_list.getWidth() * 0.98d), (int) (mostCurrent._pnl_main.getHeight() * 0.15d));
        panelWrapper.setVisible(false);
        labelWrapper.Initialize(mostCurrent.activityBA, "lbl_s");
        labelWrapper2.Initialize(mostCurrent.activityBA, "lbl_f");
        labelWrapper3.Initialize(mostCurrent.activityBA, "lbl_p");
        RichStringBuilder.RichString richString = new RichStringBuilder.RichString();
        richString.Initialize(strTrim + "..");
        panelWrapper.AddView((View) labelWrapper.getObject(), (int) (panelWrapper.getWidth() * 0.1d), (int) (panelWrapper.getHeight() * 0.5d), (int) (panelWrapper.getWidth() * 0.855d), (int) (panelWrapper.getHeight() * 0.5d));
        Gravity gravity = Common.Gravity;
        Gravity gravity2 = Common.Gravity;
        labelWrapper.setGravity(21);
        int iIndexOf3 = strTrim.indexOf(text);
        if (iIndexOf3 < 0) {
            iIndexOf3 = 0;
        }
        Colors colors = Common.Colors;
        richString.Color(-65536, iIndexOf3, text.length() + iIndexOf3);
        labelWrapper.setText(richString.getObject());
        Colors colors2 = Common.Colors;
        labelWrapper.setTextColor(-16777216);
        labelWrapper.setTextSize(16.0f);
        TypefaceWrapper typefaceWrapper = Common.Typeface;
        labelWrapper.setTypeface(TypefaceWrapper.LoadFromAssets("zar.ttf"));
        String str = strArr[2];
        if (str.length() > 45) {
            String strSubstring3 = str.substring(0, 45);
            str = strSubstring3.substring(0, strSubstring3.lastIndexOf(" ")) + "..";
        }
        RichStringBuilder.RichString richString2 = new RichStringBuilder.RichString();
        richString2.Initialize(str);
        panelWrapper.AddView((View) labelWrapper2.getObject(), (int) (panelWrapper.getWidth() * 0.1d), 0, (int) (panelWrapper.getWidth() * 0.855d), (int) (panelWrapper.getHeight() * 0.5d));
        Gravity gravity3 = Common.Gravity;
        Gravity gravity4 = Common.Gravity;
        labelWrapper2.setGravity(21);
        TypefaceWrapper typefaceWrapper2 = Common.Typeface;
        richString2.Style(1, 0, richString2.getLength());
        labelWrapper2.setText(richString2.getObject());
        Colors colors3 = Common.Colors;
        labelWrapper2.setTextColor(-16777216);
        labelWrapper2.setTextSize(16.0f);
        TypefaceWrapper typefaceWrapper3 = Common.Typeface;
        labelWrapper2.setTypeface(TypefaceWrapper.LoadFromAssets("zar.ttf"));
        RichStringBuilder.RichString richString3 = new RichStringBuilder.RichString();
        richString3.Initialize(strArr[0]);
        panelWrapper.AddView((View) labelWrapper3.getObject(), (int) (panelWrapper.getWidth() * 0.03d), 0, (int) (panelWrapper.getWidth() * 0.1d), panelWrapper.getHeight());
        Gravity gravity5 = Common.Gravity;
        labelWrapper3.setGravity(17);
        TypefaceWrapper typefaceWrapper4 = Common.Typeface;
        richString2.Style(1, 0, richString3.getLength());
        labelWrapper3.setText(richString3.getObject());
        Colors colors4 = Common.Colors;
        labelWrapper3.setTextColor(-16777216);
        labelWrapper3.setTextSize(16.0f);
        TypefaceWrapper typefaceWrapper5 = Common.Typeface;
        labelWrapper3.setTypeface(TypefaceWrapper.LoadFromAssets("zar.ttf"));
        panelWrapper.setVisible(true);
        mostCurrent._vvvvvv4.InitializeAlpha(mostCurrent.activityBA, "", 0.0f, 1.0f);
        mostCurrent._vvvvvv4.setDuration(500L);
        mostCurrent._vvvvvv4.Start((View) panelWrapper.getObject());
        _top_list = (int) (_top_list + (mostCurrent._pnl_main.getHeight() * 0.152d));
        mostCurrent._sv_list.getPanel().setHeight(_top_list);
        _vvvvv2(15L);
        return "";
    }

    public static String _vvvvvv1(EditTextWrapper editTextWrapper) throws Exception {
        Reflection reflection = new Reflection();
        reflection.Target = editTextWrapper.getObject();
        reflection.RunMethod2("setImeOptions", BA.NumberToString(3), "java.lang.int");
        return "";
    }

    public static String _globals() throws Exception {
        mostCurrent._sv_list = new ScrollViewWrapper();
        mostCurrent._edt_search = new EditTextWrapper();
        mostCurrent._pnl_header = new PanelWrapper();
        mostCurrent._pnl_header2 = new PanelWrapper();
        _top_list = 0;
        mostCurrent._pnl_main = new PanelWrapper();
        mostCurrent._lbl_header = new LabelWrapper();
        mostCurrent._edt_search = new EditTextWrapper();
        mostCurrent._btn_search = new ButtonWrapper();
        mostCurrent._pnl_footer = new PanelWrapper();
        mostCurrent._lbl_find = new LabelWrapper();
        _vvvvvvv1 = 0.0f;
        _vvvvvvv2 = 0.0f;
        _vvvvvvv3 = 0.0f;
        _vvvvvvv4 = 0L;
        mostCurrent._vvvvv0 = new IME();
        mostCurrent._vvvvvv4 = new AnimationWrapper();
        return "";
    }

    public static boolean _ime1_handleaction() throws Exception {
        _btn_search_click();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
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
        switch (BA.switchObjectToInt(Integer.valueOf(i), 1, 0)) {
            case 0:
                _vvvvv7((ConcreteViewWrapper) AbsObjectWrapper.ConvertToWrapper(new ConcreteViewWrapper(), (View) panelWrapper.getObject()), "pnl_search");
                content contentVar = mostCurrent._vvv6;
                main mainVar = mostCurrent._vvv5;
                content._p_no = (int) Double.parseDouble(main._v5.ExecQuerySingleResult2("select srl_content from content where srl_content=?", new String[]{BA.ObjectToString(panelWrapper.getTag())}));
                main mainVar2 = mostCurrent._vvv5;
                content contentVar2 = mostCurrent._vvv6;
                main._content_p_n2 = content._p_no;
                main mainVar3 = mostCurrent._vvv5;
                main._content_target2 = "search";
                BA ba = mostCurrent.activityBA;
                content contentVar3 = mostCurrent._vvv6;
                Common.StartActivity(ba, content.getObject());
                mostCurrent._activity.Finish();
                break;
            case 1:
                _vvvvv7((ConcreteViewWrapper) AbsObjectWrapper.ConvertToWrapper(new ConcreteViewWrapper(), (View) panelWrapper.getObject()), "pnl_search1");
                _vvvvvvv1 = f;
                _vvvvvvv2 = f2;
                break;
            default:
                _vvvvv7((ConcreteViewWrapper) AbsObjectWrapper.ConvertToWrapper(new ConcreteViewWrapper(), (View) panelWrapper.getObject()), "pnl_search");
                break;
        }
        return BA.ObjectToString(true);
    }

    public static String _process_globals() throws Exception {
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
