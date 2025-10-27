package saba.steacher.ir;

import android.app.Activity;
import android.content.Intent;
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
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.keywords.constants.Colors;
import anywheresoftware.b4a.keywords.constants.Gravity;
import anywheresoftware.b4a.keywords.constants.KeyCodes;
import anywheresoftware.b4a.keywords.constants.TypefaceWrapper;
import anywheresoftware.b4a.objects.ActivityWrapper;
import anywheresoftware.b4a.objects.ButtonWrapper;
import anywheresoftware.b4a.objects.CompoundButtonWrapper;
import anywheresoftware.b4a.objects.EditTextWrapper;
import anywheresoftware.b4a.objects.IntentWrapper;
import anywheresoftware.b4a.objects.LabelWrapper;
import anywheresoftware.b4a.objects.ListViewWrapper;
import anywheresoftware.b4a.objects.PanelWrapper;
import anywheresoftware.b4a.objects.ServiceHelper;
import anywheresoftware.b4a.objects.SlidingMenuWrapper;
import anywheresoftware.b4a.objects.ViewWrapper;
import anywheresoftware.b4a.objects.drawable.BitmapDrawable;
import anywheresoftware.b4a.objects.streams.File;
import anywheresoftware.b4a.phone.Phone;
import anywheresoftware.b4a.samples.httputils2.httputils2service;
import anywheresoftware.b4a.sql.SQL;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class search extends Activity implements B4AActivity {
    static boolean afterFirstLayout = false;
    public static final boolean fullScreen = true;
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
    private Boolean onKeySubExist = null;
    private Boolean onKeyUpSubExist = null;
    public Common __c = null;
    public EditTextWrapper _edittext1 = null;
    public ListViewWrapper _listview1 = null;
    public CompoundButtonWrapper.RadioButtonWrapper _radiobutton1 = null;
    public CompoundButtonWrapper.RadioButtonWrapper _radiobutton2 = null;
    public EditTextWrapper _edittext2 = null;
    public ButtonWrapper _button1 = null;
    public ButtonWrapper _button2 = null;
    public SlidingMenuWrapper _sm = null;
    public Phone.PhoneIntents _p = null;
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
    public footballspinner _footballspinner = null;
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
            processBA = new BA(getApplicationContext(), null, null, "saba.steacher.ir", "saba.steacher.ir.search");
            processBA.loadHtSubs(getClass());
            BALayout.setDeviceScale(getApplicationContext().getResources().getDisplayMetrics().density);
        } else if (previousOne != null && (activity = previousOne.get()) != null && activity != this) {
            BA.LogInfo("Killing previous instance (search).");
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
            this.activityBA = new BA(this, this.layout, processBA, "saba.steacher.ir", "saba.steacher.ir.search");
            processBA.sharedProcessBA.activityBA = new WeakReference<>(this.activityBA);
            ViewWrapper.lastId = 0;
            this._activity = new ActivityWrapper(this.activityBA, "activity");
            Msgbox.isDismissing = false;
            if (BA.isShellModeRuntimeCheck(processBA)) {
                if (isFirst) {
                    processBA.raiseEvent2(null, true, "SHELL", false, new Object[0]);
                }
                processBA.raiseEvent2(null, true, "CREATE", true, "saba.steacher.ir.search", processBA, this.activityBA, this._activity, Float.valueOf(Common.Density), mostCurrent);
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
            search.processBA.raiseEventFromUI(menuItem.getTitle(), this.eventName + "_click", new Object[0]);
            return true;
        }
    }

    public static Class<?> getObject() {
        return search.class;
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
            BA.LogInfo("** Activity (search) Pause, UserClosed = " + this.activityBA.activity.isFinishing() + " **");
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
        mostCurrent._activity.LoadLayout("frm3", mostCurrent.activityBA);
        File file = Common.File;
        File file2 = Common.File;
        if (!File.Exists(File.getDirInternal(), "dbbook.db")) {
            File file3 = Common.File;
            File file4 = Common.File;
            String dirAssets = File.getDirAssets();
            File file5 = Common.File;
            File.Copy(dirAssets, "dbbook.db", File.getDirInternal(), "dbbook.db");
        }
        kashf kashfVar = mostCurrent._kashf;
        if (!kashf._sql1.IsInitialized()) {
            kashf kashfVar2 = mostCurrent._kashf;
            SQL sql = kashf._sql1;
            File file6 = Common.File;
            sql.Initialize(File.getDirInternal(), "dbbook.db", false);
        }
        SQL.CursorWrapper cursorWrapper = new SQL.CursorWrapper();
        kashf kashfVar3 = mostCurrent._kashf;
        cursorWrapper.setObject(kashf._sql1.ExecQuery("SELECT * FROM Tbl1"));
        int rowCount = cursorWrapper.getRowCount() - 1;
        for (int i = 0; i <= rowCount; i = i + 0 + 1) {
            cursorWrapper.setPosition(i);
            mostCurrent._listview1.AddSingleLine2(BA.ObjectToCharSequence(cursorWrapper.GetString("Fasl")), Integer.valueOf(cursorWrapper.GetInt("id")));
            LabelWrapper labelWrapper = mostCurrent._listview1.getSingleLineLayout().Label;
            Gravity gravity = Common.Gravity;
            labelWrapper.setGravity(17);
            BitmapDrawable bitmapDrawable = new BitmapDrawable();
            File file7 = Common.File;
            bitmapDrawable.Initialize(Common.LoadBitmap(File.getDirAssets(), "3-List.png").getObject());
            mostCurrent._listview1.getSingleLineLayout().Background = bitmapDrawable.getObject();
            LabelWrapper labelWrapper2 = mostCurrent._listview1.getSingleLineLayout().Label;
            Colors colors = Common.Colors;
            labelWrapper2.setTextColor(Colors.ARGB(255, 82, 44, 0));
            mostCurrent._listview1.getSingleLineLayout().Label.setTextSize(12.0f);
            TypefaceWrapper typefaceWrapper = new TypefaceWrapper();
            TypefaceWrapper typefaceWrapper2 = Common.Typeface;
            typefaceWrapper.setObject(TypefaceWrapper.LoadFromAssets("BYEKAN.ttf"));
            mostCurrent._listview1.getSingleLineLayout().Label.setTypeface(typefaceWrapper.getObject());
        }
        mostCurrent._edittext2.setVisible(false);
        EditTextWrapper editTextWrapper = mostCurrent._edittext1;
        TypefaceWrapper typefaceWrapper3 = Common.Typeface;
        editTextWrapper.setTypeface(TypefaceWrapper.LoadFromAssets("BYEKAN.TTF"));
        EditTextWrapper editTextWrapper2 = mostCurrent._edittext2;
        TypefaceWrapper typefaceWrapper4 = Common.Typeface;
        editTextWrapper2.setTypeface(TypefaceWrapper.LoadFromAssets("BYEKAN.TTF"));
        CompoundButtonWrapper.RadioButtonWrapper radioButtonWrapper = mostCurrent._radiobutton1;
        TypefaceWrapper typefaceWrapper5 = Common.Typeface;
        radioButtonWrapper.setTypeface(TypefaceWrapper.LoadFromAssets("BYEKAN.TTF"));
        CompoundButtonWrapper.RadioButtonWrapper radioButtonWrapper2 = mostCurrent._radiobutton2;
        TypefaceWrapper typefaceWrapper6 = Common.Typeface;
        radioButtonWrapper2.setTypeface(TypefaceWrapper.LoadFromAssets("BYEKAN.TTF"));
        ButtonWrapper buttonWrapper = mostCurrent._button1;
        Colors colors2 = Common.Colors;
        buttonWrapper.setColor(0);
        ButtonWrapper buttonWrapper2 = mostCurrent._button2;
        Colors colors3 = Common.Colors;
        buttonWrapper2.setColor(0);
        mostCurrent._activity.LoadLayout("Lsm", mostCurrent.activityBA);
        mostCurrent._sm.Initialize(mostCurrent.activityBA, "sm");
        mostCurrent._sm.setBehindOffset(Common.PerXToCurrent(35.0f, mostCurrent.activityBA));
        SlidingMenuWrapper slidingMenuWrapper = mostCurrent._sm;
        SlidingMenuWrapper slidingMenuWrapper2 = mostCurrent._sm;
        slidingMenuWrapper.setMode(SlidingMenuWrapper.RIGHT);
        PanelWrapper menu = mostCurrent._sm.getMenu();
        Colors colors4 = Common.Colors;
        menu.setColor(Colors.ARGB(225, 181, 205, 205));
        ListViewWrapper listViewWrapper = new ListViewWrapper();
        listViewWrapper.Initialize(mostCurrent.activityBA, "lv");
        listViewWrapper.getSingleLineLayout().Label.setTextSize(14.0f);
        LabelWrapper labelWrapper3 = listViewWrapper.getSingleLineLayout().Label;
        TypefaceWrapper typefaceWrapper7 = Common.Typeface;
        labelWrapper3.setTypeface(TypefaceWrapper.LoadFromAssets("BTitrBd.ttf"));
        File file8 = Common.File;
        listViewWrapper.SetBackgroundImageNew(Common.LoadBitmap(File.getDirAssets(), "menu4.jpg").getObject());
        LabelWrapper labelWrapper4 = listViewWrapper.getSingleLineLayout().Label;
        Gravity gravity2 = Common.Gravity;
        labelWrapper4.setGravity(17);
        LabelWrapper labelWrapper5 = listViewWrapper.getSingleLineLayout().Label;
        Colors colors5 = Common.Colors;
        labelWrapper5.setTextColor(Colors.ARGB(255, 82, 44, 0));
        listViewWrapper.getSingleLineLayout().setItemHeight(Common.PerYToCurrent(7.0f, mostCurrent.activityBA));
        listViewWrapper.getSingleLineLayout().Label.setLeft(-5);
        listViewWrapper.getSingleLineLayout().Label.setTop(Common.PerXToCurrent(1.0f, mostCurrent.activityBA));
        listViewWrapper.AddSingleLine2(BA.ObjectToCharSequence("نظر دادن به برنامه"), 3);
        listViewWrapper.AddSingleLine2(BA.ObjectToCharSequence("دیگر برنامه های ما"), 4);
        listViewWrapper.AddSingleLine2(BA.ObjectToCharSequence("نشان شده ها"), 8);
        listViewWrapper.AddSingleLine2(BA.ObjectToCharSequence("تنظیمات"), 6);
        listViewWrapper.AddSingleLine2(BA.ObjectToCharSequence("خروج"), 5);
        mostCurrent._sm.getMenu().AddView((View) listViewWrapper.getObject(), 0, 0, Common.PerXToCurrent(70.0f, mostCurrent.activityBA), Common.PerYToCurrent(100.0f, mostCurrent.activityBA));
        return "";
    }

    public static boolean _activity_keypress(int i) throws Exception {
        KeyCodes keyCodes = Common.KeyCodes;
        if (i == 82) {
            if (!mostCurrent._sm.getVisible()) {
                mostCurrent._sm.ShowMenu();
            } else {
                mostCurrent._sm.HideMenus();
            }
        }
        KeyCodes keyCodes2 = Common.KeyCodes;
        if (i == 4) {
            mostCurrent._activity.Finish();
            BA ba = processBA;
            kashf kashfVar = mostCurrent._kashf;
            Common.StartActivity(ba, kashf.getObject());
        }
        return true;
    }

    public static String _activity_pause(boolean z) throws Exception {
        return "";
    }

    public static String _activity_resume() throws Exception {
        return "";
    }

    public static String _btn_click() throws Exception {
        ButtonWrapper buttonWrapper = new ButtonWrapper();
        buttonWrapper.setObject((Button) Common.Sender(mostCurrent.activityBA));
        kashf kashfVar = mostCurrent._kashf;
        kashf._fasl = BA.ObjectToString(buttonWrapper.getTag());
        BA ba = processBA;
        mataleb matalebVar = mostCurrent._mataleb;
        Common.StartActivity(ba, mataleb.getObject());
        mostCurrent._activity.Finish();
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

    public static String _edittext1_textchanged(String str, String str2) throws Exception {
        mostCurrent._listview1.Clear();
        if (mostCurrent._radiobutton1.getChecked()) {
            SQL.CursorWrapper cursorWrapper = new SQL.CursorWrapper();
            kashf kashfVar = mostCurrent._kashf;
            cursorWrapper.setObject(kashf._sql1.ExecQuery("SELECT * FROM Tbl1 WHERE Fasl LIKE '%" + mostCurrent._edittext1.getText() + "%'"));
            int rowCount = cursorWrapper.getRowCount() - 1;
            for (int i = 0; i <= rowCount; i = i + 0 + 1) {
                cursorWrapper.setPosition(i);
                mostCurrent._listview1.AddSingleLine2(BA.ObjectToCharSequence(cursorWrapper.GetString("Fasl")), Integer.valueOf(cursorWrapper.GetInt("id")));
                LabelWrapper labelWrapper = mostCurrent._listview1.getSingleLineLayout().Label;
                Gravity gravity = Common.Gravity;
                labelWrapper.setGravity(17);
                BitmapDrawable bitmapDrawable = new BitmapDrawable();
                File file = Common.File;
                bitmapDrawable.Initialize(Common.LoadBitmap(File.getDirAssets(), "3-List.png").getObject());
                mostCurrent._listview1.getSingleLineLayout().Background = bitmapDrawable.getObject();
                LabelWrapper labelWrapper2 = mostCurrent._listview1.getSingleLineLayout().Label;
                Colors colors = Common.Colors;
                labelWrapper2.setTextColor(Colors.ARGB(255, 82, 44, 0));
                mostCurrent._listview1.getSingleLineLayout().Label.setTextSize(12.0f);
                TypefaceWrapper typefaceWrapper = new TypefaceWrapper();
                TypefaceWrapper typefaceWrapper2 = Common.Typeface;
                typefaceWrapper.setObject(TypefaceWrapper.LoadFromAssets("BYEKAN.ttf"));
                mostCurrent._listview1.getSingleLineLayout().Label.setTypeface(typefaceWrapper.getObject());
            }
            return "";
        }
        return "";
    }

    public static String _edittext2_textchanged(String str, String str2) throws Exception {
        mostCurrent._listview1.Clear();
        SQL.CursorWrapper cursorWrapper = new SQL.CursorWrapper();
        if (mostCurrent._radiobutton2.getChecked()) {
            kashf kashfVar = mostCurrent._kashf;
            cursorWrapper.setObject(kashf._sql1.ExecQuery("SELECT * FROM Tbl1 WHERE Matn LIKE '%" + mostCurrent._edittext2.getText() + "%'"));
            int rowCount = cursorWrapper.getRowCount() - 1;
            for (int i = 0; i <= rowCount; i = i + 0 + 1) {
                cursorWrapper.setPosition(i);
                mostCurrent._listview1.AddSingleLine2(BA.ObjectToCharSequence(cursorWrapper.GetString("Fasl")), Integer.valueOf(cursorWrapper.GetInt("id")));
                LabelWrapper labelWrapper = mostCurrent._listview1.getSingleLineLayout().Label;
                Gravity gravity = Common.Gravity;
                labelWrapper.setGravity(17);
                BitmapDrawable bitmapDrawable = new BitmapDrawable();
                File file = Common.File;
                bitmapDrawable.Initialize(Common.LoadBitmap(File.getDirAssets(), "3-List.png").getObject());
                mostCurrent._listview1.getSingleLineLayout().Background = bitmapDrawable.getObject();
                LabelWrapper labelWrapper2 = mostCurrent._listview1.getSingleLineLayout().Label;
                Colors colors = Common.Colors;
                labelWrapper2.setTextColor(Colors.ARGB(255, 82, 44, 0));
                mostCurrent._listview1.getSingleLineLayout().Label.setTextSize(12.0f);
                TypefaceWrapper typefaceWrapper = new TypefaceWrapper();
                TypefaceWrapper typefaceWrapper2 = Common.Typeface;
                typefaceWrapper.setObject(TypefaceWrapper.LoadFromAssets("BYEKAN.ttf"));
                mostCurrent._listview1.getSingleLineLayout().Label.setTypeface(typefaceWrapper.getObject());
            }
            return "";
        }
        return "";
    }

    public static String _globals() throws Exception {
        mostCurrent._edittext1 = new EditTextWrapper();
        mostCurrent._listview1 = new ListViewWrapper();
        mostCurrent._radiobutton1 = new CompoundButtonWrapper.RadioButtonWrapper();
        mostCurrent._radiobutton2 = new CompoundButtonWrapper.RadioButtonWrapper();
        mostCurrent._edittext2 = new EditTextWrapper();
        mostCurrent._button1 = new ButtonWrapper();
        mostCurrent._button2 = new ButtonWrapper();
        mostCurrent._sm = new SlidingMenuWrapper();
        mostCurrent._p = new Phone.PhoneIntents();
        return "";
    }

    public static String _listview1_itemclick(int i, Object obj) throws Exception {
        kashf kashfVar = mostCurrent._kashf;
        kashf._fasl = BA.ObjectToString(obj);
        BA ba = processBA;
        mataleb matalebVar = mostCurrent._mataleb;
        Common.StartActivity(ba, mataleb.getObject());
        mostCurrent._activity.Finish();
        return "";
    }

    public static String _lv_itemclick(int i, Object obj) throws Exception {
        switch (BA.switchObjectToInt(obj, 3, 4, 5, 6, 8, 9)) {
            case 0:
                IntentWrapper intentWrapper = new IntentWrapper();
                intentWrapper.Initialize(IntentWrapper.ACTION_EDIT, "bazaar://details?id=saba.steacher.ir");
                Common.StartActivity(processBA, intentWrapper.getObject());
                break;
            case 1:
                BA ba = processBA;
                Phone.PhoneIntents phoneIntents = mostCurrent._p;
                Common.StartActivity(ba, Phone.PhoneIntents.OpenBrowser("http://cafebazaar.ir/developer/sabarayaneh"));
                break;
            case 2:
                Common.ExitApplication();
                break;
            case 3:
                mostCurrent._activity.Finish();
                BA ba2 = processBA;
                setting1 setting1Var = mostCurrent._setting1;
                Common.StartActivity(ba2, setting1.getObject());
                break;
            case 4:
                mostCurrent._activity.Finish();
                BA ba3 = processBA;
                fav favVar = mostCurrent._fav;
                Common.StartActivity(ba3, fav.getObject());
                break;
            case 5:
                mostCurrent._activity.Finish();
                BA ba4 = processBA;
                call callVar = mostCurrent._call;
                Common.StartActivity(ba4, call.getObject());
                break;
        }
        return "";
    }

    public static String _openlist_click() throws Exception {
        BA ba = processBA;
        homefree homefreeVar = mostCurrent._homefree;
        Common.StartActivity(ba, homefree.getObject());
        mostCurrent._activity.Finish();
        return "";
    }

    public static String _process_globals() throws Exception {
        return "";
    }

    public static String _radiobutton1_checkedchange(boolean z) throws Exception {
        mostCurrent._edittext1.setVisible(true);
        mostCurrent._edittext1.setText(BA.ObjectToCharSequence(""));
        mostCurrent._edittext2.setVisible(false);
        return "";
    }

    public static String _radiobutton2_checkedchange(boolean z) throws Exception {
        mostCurrent._edittext2.setVisible(true);
        mostCurrent._edittext2.setText(BA.ObjectToCharSequence(""));
        mostCurrent._edittext1.setVisible(false);
        return "";
    }
}
