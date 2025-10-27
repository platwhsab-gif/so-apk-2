package saba.steacher.ir;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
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
import anywheresoftware.b4a.objects.IntentWrapper;
import anywheresoftware.b4a.objects.LabelWrapper;
import anywheresoftware.b4a.objects.ListViewWrapper;
import anywheresoftware.b4a.objects.PanelWrapper;
import anywheresoftware.b4a.objects.ScrollViewWrapper;
import anywheresoftware.b4a.objects.ServiceHelper;
import anywheresoftware.b4a.objects.SlidingMenuWrapper;
import anywheresoftware.b4a.objects.StringUtils;
import anywheresoftware.b4a.objects.ViewWrapper;
import anywheresoftware.b4a.objects.collections.List;
import anywheresoftware.b4a.objects.drawable.BitmapDrawable;
import anywheresoftware.b4a.objects.streams.File;
import anywheresoftware.b4a.phone.Phone;
import anywheresoftware.b4a.samples.httputils2.httputils2service;
import anywheresoftware.b4a.sql.SQL;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class mataleb extends Activity implements B4AActivity {
    static boolean afterFirstLayout = false;
    public static final boolean fullScreen = true;
    public static final boolean includeTitle = false;
    public static mataleb mostCurrent;
    public static WeakReference<Activity> previousOne;
    public static BA processBA;
    ActivityWrapper _activity;
    BA activityBA;
    BALayout layout;
    ArrayList<B4AMenuItem> menuItems;
    static boolean isFirst = true;
    private static boolean processGlobalsRun = false;
    public static SQL.CursorWrapper _cur = null;
    private Boolean onKeySubExist = null;
    private Boolean onKeyUpSubExist = null;
    public Common __c = null;
    public ScrollViewWrapper _scrollview1 = null;
    public ButtonWrapper _btnshare = null;
    public ButtonWrapper _btnfav = null;
    public LabelWrapper _label1 = null;
    public List _list1 = null;
    public SlidingMenuWrapper _sm = null;
    public Phone.PhoneIntents _p = null;
    public ButtonWrapper _button2 = null;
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
    public search _search = null;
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
            processBA = new BA(getApplicationContext(), null, null, "saba.steacher.ir", "saba.steacher.ir.mataleb");
            processBA.loadHtSubs(getClass());
            BALayout.setDeviceScale(getApplicationContext().getResources().getDisplayMetrics().density);
        } else if (previousOne != null && (activity = previousOne.get()) != null && activity != this) {
            BA.LogInfo("Killing previous instance (mataleb).");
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
            if (!mataleb.afterFirstLayout && mataleb.mostCurrent != null) {
                if (mataleb.mostCurrent.layout.getWidth() == 0) {
                    BA.handler.postDelayed(this, 5L);
                    return;
                }
                mataleb.mostCurrent.layout.getLayoutParams().height = mataleb.mostCurrent.layout.getHeight();
                mataleb.mostCurrent.layout.getLayoutParams().width = mataleb.mostCurrent.layout.getWidth();
                mataleb.afterFirstLayout = true;
                mataleb.mostCurrent.afterFirstLayout();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void afterFirstLayout() {
        if (this == mostCurrent) {
            this.activityBA = new BA(this, this.layout, processBA, "saba.steacher.ir", "saba.steacher.ir.mataleb");
            processBA.sharedProcessBA.activityBA = new WeakReference<>(this.activityBA);
            ViewWrapper.lastId = 0;
            this._activity = new ActivityWrapper(this.activityBA, "activity");
            Msgbox.isDismissing = false;
            if (BA.isShellModeRuntimeCheck(processBA)) {
                if (isFirst) {
                    processBA.raiseEvent2(null, true, "SHELL", false, new Object[0]);
                }
                processBA.raiseEvent2(null, true, "CREATE", true, "saba.steacher.ir.mataleb", processBA, this.activityBA, this._activity, Float.valueOf(Common.Density), mostCurrent);
                this._activity.reinitializeForShell(this.activityBA, "activity");
            }
            initializeProcessGlobals();
            initializeGlobals();
            BA.LogInfo("** Activity (mataleb) Create, isFirst = " + isFirst + " **");
            processBA.raiseEvent2(null, true, "activity_create", false, Boolean.valueOf(isFirst));
            isFirst = false;
            if (this == mostCurrent) {
                processBA.setActivityPaused(false);
                BA.LogInfo("** Activity (mataleb) Resume **");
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
            mataleb.processBA.raiseEventFromUI(menuItem.getTitle(), this.eventName + "_click", new Object[0]);
            return true;
        }
    }

    public static Class<?> getObject() {
        return mataleb.class;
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
            Boolean bool = (Boolean) mataleb.processBA.raiseEvent2(mataleb.this._activity, false, "activity_keypress", false, Integer.valueOf(i));
            if (bool == null || bool.booleanValue()) {
                return true;
            }
            if (i != 4) {
                return false;
            }
            mataleb.this.finish();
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
            BA.LogInfo("** Activity (mataleb) Pause, UserClosed = " + this.activityBA.activity.isFinishing() + " **");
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
            if (mataleb.mostCurrent != null && mataleb.mostCurrent == this.activity.get()) {
                mataleb.processBA.setActivityPaused(false);
                BA.LogInfo("** Activity (mataleb) Resume **");
                mataleb.processBA.raiseEvent(mataleb.mostCurrent._activity, "activity_resume", (Object[]) null);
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
        mostCurrent._activity.LoadLayout("frm2", mostCurrent.activityBA);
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
        SQL.CursorWrapper cursorWrapper = _cur;
        kashf kashfVar3 = mostCurrent._kashf;
        SQL sql2 = kashf._sql1;
        StringBuilder sbAppend = new StringBuilder().append("SELECT * FROM Tbl1 WHERE id=");
        kashf kashfVar4 = mostCurrent._kashf;
        cursorWrapper.setObject(sql2.ExecQuery(sbAppend.append(kashf._fasl).toString()));
        int rowCount = _cur.getRowCount() - 1;
        for (int i = 0; i <= rowCount; i = i + 0 + 1) {
            _cur.setPosition(0);
            if (_cur.GetInt("Fav") == 0) {
                BitmapDrawable bitmapDrawable = new BitmapDrawable();
                File file7 = Common.File;
                bitmapDrawable.Initialize(Common.LoadBitmap(File.getDirAssets(), "4-Favorites.png").getObject());
                mostCurrent._btnfav.setBackground(bitmapDrawable.getObject());
            } else {
                BitmapDrawable bitmapDrawable2 = new BitmapDrawable();
                File file8 = Common.File;
                bitmapDrawable2.Initialize(Common.LoadBitmap(File.getDirAssets(), "4-Favorites1.png").getObject());
                mostCurrent._btnfav.setBackground(bitmapDrawable2.getObject());
            }
        }
        mostCurrent._label1.Initialize(mostCurrent.activityBA, "Label1");
        mostCurrent._label1.setText(BA.ObjectToCharSequence(_cur.GetString("Matn")));
        File file9 = Common.File;
        File file10 = Common.File;
        if (File.Exists(File.getDirInternal(), "Settings.stg")) {
            mostCurrent._list1 = new List();
            mataleb matalebVar = mostCurrent;
            File file11 = Common.File;
            File file12 = Common.File;
            matalebVar._list1 = File.ReadList(File.getDirInternal(), "Settings.stg");
            setting1 setting1Var = mostCurrent._setting1;
            setting1._font = BA.ObjectToString(mostCurrent._list1.Get(0));
            setting1 setting1Var2 = mostCurrent._setting1;
            setting1._size = (int) BA.ObjectToNumber(mostCurrent._list1.Get(1));
            code codeVar = mostCurrent._code;
            code._getdata(mostCurrent.activityBA, "setting.txt", "FontColor");
            LabelWrapper labelWrapper = mostCurrent._label1;
            code codeVar2 = mostCurrent._code;
            labelWrapper.setTextColor((int) Double.parseDouble(code._getdata(mostCurrent.activityBA, "setting.txt", "FontColor")));
        } else {
            setting1 setting1Var3 = mostCurrent._setting1;
            setting1._font = "BYEKAN";
            setting1 setting1Var4 = mostCurrent._setting1;
            setting1._size = 20;
        }
        LabelWrapper labelWrapper2 = mostCurrent._label1;
        Gravity gravity = Common.Gravity;
        labelWrapper2.setGravity(Gravity.FILL);
        LabelWrapper labelWrapper3 = mostCurrent._label1;
        TypefaceWrapper typefaceWrapper = Common.Typeface;
        StringBuilder sb = new StringBuilder();
        setting1 setting1Var5 = mostCurrent._setting1;
        labelWrapper3.setTypeface(TypefaceWrapper.LoadFromAssets(sb.append(setting1._font).append(".ttf").toString()));
        mostCurrent._scrollview1.getPanel().AddView((View) mostCurrent._label1.getObject(), 0, 0, mostCurrent._scrollview1.getWidth(), mostCurrent._scrollview1.getHeight());
        StringUtils stringUtils = new StringUtils();
        LabelWrapper labelWrapper4 = mostCurrent._label1;
        setting1 setting1Var6 = mostCurrent._setting1;
        labelWrapper4.setTextSize(setting1._size);
        mostCurrent._label1.setHeight(stringUtils.MeasureMultilineTextHeight((TextView) mostCurrent._label1.getObject(), BA.ObjectToCharSequence(mostCurrent._label1.getText())));
        mostCurrent._scrollview1.getPanel().setHeight(stringUtils.MeasureMultilineTextHeight((TextView) mostCurrent._label1.getObject(), BA.ObjectToCharSequence(mostCurrent._label1.getText())));
        ButtonWrapper buttonWrapper = mostCurrent._button2;
        Colors colors = Common.Colors;
        buttonWrapper.setColor(0);
        mostCurrent._activity.LoadLayout("Lsm", mostCurrent.activityBA);
        mostCurrent._sm.Initialize(mostCurrent.activityBA, "sm");
        mostCurrent._sm.setBehindOffset(Common.PerXToCurrent(35.0f, mostCurrent.activityBA));
        SlidingMenuWrapper slidingMenuWrapper = mostCurrent._sm;
        SlidingMenuWrapper slidingMenuWrapper2 = mostCurrent._sm;
        slidingMenuWrapper.setMode(SlidingMenuWrapper.RIGHT);
        PanelWrapper menu = mostCurrent._sm.getMenu();
        Colors colors2 = Common.Colors;
        menu.setColor(Colors.ARGB(225, 181, 205, 205));
        ListViewWrapper listViewWrapper = new ListViewWrapper();
        listViewWrapper.Initialize(mostCurrent.activityBA, "lv");
        listViewWrapper.getSingleLineLayout().Label.setTextSize(14.0f);
        LabelWrapper labelWrapper5 = listViewWrapper.getSingleLineLayout().Label;
        TypefaceWrapper typefaceWrapper2 = Common.Typeface;
        labelWrapper5.setTypeface(TypefaceWrapper.LoadFromAssets("BTitrBd.ttf"));
        File file13 = Common.File;
        listViewWrapper.SetBackgroundImageNew(Common.LoadBitmap(File.getDirAssets(), "menu4.jpg").getObject());
        LabelWrapper labelWrapper6 = listViewWrapper.getSingleLineLayout().Label;
        Gravity gravity2 = Common.Gravity;
        labelWrapper6.setGravity(17);
        LabelWrapper labelWrapper7 = listViewWrapper.getSingleLineLayout().Label;
        Colors colors3 = Common.Colors;
        labelWrapper7.setTextColor(Colors.ARGB(255, 82, 44, 0));
        listViewWrapper.getSingleLineLayout().setItemHeight(Common.PerYToCurrent(7.0f, mostCurrent.activityBA));
        listViewWrapper.getSingleLineLayout().Label.setLeft(-5);
        listViewWrapper.getSingleLineLayout().Label.setTop(Common.PerXToCurrent(1.0f, mostCurrent.activityBA));
        listViewWrapper.AddSingleLine2(BA.ObjectToCharSequence("نظر دادن به برنامه"), 3);
        listViewWrapper.AddSingleLine2(BA.ObjectToCharSequence("دیگر برنامه های ما"), 4);
        listViewWrapper.AddSingleLine2(BA.ObjectToCharSequence("نشان شده ها"), 8);
        listViewWrapper.AddSingleLine2(BA.ObjectToCharSequence("جستجو"), 7);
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
            return true;
        }
        return true;
    }

    public static String _activity_pause(boolean z) throws Exception {
        return "";
    }

    public static String _activity_resume() throws Exception {
        return "";
    }

    public static String _btnfav_click() throws Exception {
        _cur = new SQL.CursorWrapper();
        SQL.CursorWrapper cursorWrapper = _cur;
        kashf kashfVar = mostCurrent._kashf;
        SQL sql = kashf._sql1;
        StringBuilder sbAppend = new StringBuilder().append("SELECT * FROM Tbl1 WHERE id=");
        kashf kashfVar2 = mostCurrent._kashf;
        cursorWrapper.setObject(sql.ExecQuery(sbAppend.append(kashf._fasl).toString()));
        int rowCount = _cur.getRowCount() - 1;
        for (int i = 0; i <= rowCount; i = i + 0 + 1) {
            _cur.setPosition(i);
            if (_cur.GetInt("Fav") == 1) {
                kashf kashfVar3 = mostCurrent._kashf;
                kashf._sql1.ExecNonQuery("UPDATE Tbl1 SET Fav = 0 WHERE id = " + BA.NumberToString(_cur.GetInt("id")));
                BitmapDrawable bitmapDrawable = new BitmapDrawable();
                File file = Common.File;
                bitmapDrawable.Initialize(Common.LoadBitmap(File.getDirAssets(), "4-Favorites.png").getObject());
                mostCurrent._btnfav.setBackground(bitmapDrawable.getObject());
                Common.ToastMessageShow(BA.ObjectToCharSequence("از لیست علاقه مندی ها حذف شد"), false);
            } else {
                kashf kashfVar4 = mostCurrent._kashf;
                kashf._sql1.ExecNonQuery("UPDATE Tbl1 SET Fav = 1 WHERE id = " + BA.NumberToString(_cur.GetInt("id")));
                BitmapDrawable bitmapDrawable2 = new BitmapDrawable();
                File file2 = Common.File;
                bitmapDrawable2.Initialize(Common.LoadBitmap(File.getDirAssets(), "4-Favorites1.png").getObject());
                mostCurrent._btnfav.setBackground(bitmapDrawable2.getObject());
                Common.ToastMessageShow(BA.ObjectToCharSequence("به لیست علاقه مندی ها اضافه شد"), false);
            }
        }
        _cur.Close();
        return "";
    }

    public static String _btnshare_click() throws Exception {
        File file = Common.File;
        File file2 = Common.File;
        File.WriteString(File.getDirInternal(), "test.txt", mostCurrent._label1.getText());
        IntentWrapper intentWrapper = new IntentWrapper();
        intentWrapper.Initialize(IntentWrapper.ACTION_SEND, "");
        intentWrapper.SetType("text/plain");
        File file3 = Common.File;
        File file4 = Common.File;
        intentWrapper.PutExtra("android.intent.extra.TEXT", File.ReadString(File.getDirInternal(), "test.txt"));
        intentWrapper.WrapAsIntentChooser("داستان را به اشتراک بگذارید ...!");
        Common.StartActivity(processBA, intentWrapper.getObject());
        return "";
    }

    public static String _button2_click() throws Exception {
        mostCurrent._sm.ShowMenu();
        return "";
    }

    public static String _globals() throws Exception {
        mostCurrent._scrollview1 = new ScrollViewWrapper();
        mostCurrent._btnshare = new ButtonWrapper();
        mostCurrent._btnfav = new ButtonWrapper();
        mostCurrent._label1 = new LabelWrapper();
        mostCurrent._list1 = new List();
        mostCurrent._sm = new SlidingMenuWrapper();
        mostCurrent._p = new Phone.PhoneIntents();
        mostCurrent._button2 = new ButtonWrapper();
        return "";
    }

    public static String _lv_itemclick(int i, Object obj) throws Exception {
        switch (BA.switchObjectToInt(obj, 3, 4, 5, 6, 7, 8, 9)) {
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
                search searchVar = mostCurrent._search;
                Common.StartActivity(ba3, search.getObject());
                break;
            case 5:
                mostCurrent._activity.Finish();
                BA ba4 = processBA;
                fav favVar = mostCurrent._fav;
                Common.StartActivity(ba4, fav.getObject());
                break;
            case 6:
                mostCurrent._activity.Finish();
                BA ba5 = processBA;
                call callVar = mostCurrent._call;
                Common.StartActivity(ba5, call.getObject());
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
        _cur = new SQL.CursorWrapper();
        return "";
    }

    public static String _searchlist_click() throws Exception {
        BA ba = processBA;
        search searchVar = mostCurrent._search;
        Common.StartActivity(ba, search.getObject());
        mostCurrent._activity.Finish();
        return "";
    }

    public static String _settings_click() throws Exception {
        BA ba = processBA;
        setting1 setting1Var = mostCurrent._setting1;
        Common.StartActivity(ba, setting1.getObject());
        mostCurrent._activity.Finish();
        return "";
    }
}
