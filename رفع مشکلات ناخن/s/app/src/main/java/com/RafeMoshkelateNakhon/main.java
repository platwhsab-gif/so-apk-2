package com.RafeMoshkelateNakhon;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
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
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.keywords.DateTime;
import anywheresoftware.b4a.keywords.constants.Colors;
import anywheresoftware.b4a.keywords.constants.DialogResponse;
import anywheresoftware.b4a.keywords.constants.Gravity;
import anywheresoftware.b4a.keywords.constants.KeyCodes;
import anywheresoftware.b4a.keywords.constants.TypefaceWrapper;
import anywheresoftware.b4a.objects.ActivityWrapper;
import anywheresoftware.b4a.objects.ButtonWrapper;
import anywheresoftware.b4a.objects.ConcreteViewWrapper;
import anywheresoftware.b4a.objects.EditTextWrapper;
import anywheresoftware.b4a.objects.IME;
import anywheresoftware.b4a.objects.ImageViewWrapper;
import anywheresoftware.b4a.objects.IntentWrapper;
import anywheresoftware.b4a.objects.LabelWrapper;
import anywheresoftware.b4a.objects.ListViewWrapper;
import anywheresoftware.b4a.objects.NotificationWrapper;
import anywheresoftware.b4a.objects.PanelWrapper;
import anywheresoftware.b4a.objects.ParseObjectWrapper;
import anywheresoftware.b4a.objects.ServiceHelper;
import anywheresoftware.b4a.objects.ViewWrapper;
import anywheresoftware.b4a.objects.collections.List;
import anywheresoftware.b4a.objects.drawable.CanvasWrapper;
import anywheresoftware.b4a.objects.streams.File;
import anywheresoftware.b4a.phone.Phone;
import anywheresoftware.b4a.sql.SQL;
import b4a.example.dateutils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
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
    public static CanvasWrapper.BitmapWrapper _vv2 = null;
    public static CanvasWrapper.BitmapWrapper _vv3 = null;
    public static CanvasWrapper.BitmapWrapper _vv4 = null;
    public static CanvasWrapper.BitmapWrapper _vv5 = null;
    public static CanvasWrapper.BitmapWrapper _vv6 = null;
    public static CanvasWrapper.BitmapWrapper _vv7 = null;
    public static CanvasWrapper.BitmapWrapper _vv0 = null;
    public static CanvasWrapper.BitmapWrapper _bitm1_c = null;
    public static CanvasWrapper.BitmapWrapper _bitm2_c = null;
    public static CanvasWrapper.BitmapWrapper _bitm3_c = null;
    public static CanvasWrapper.BitmapWrapper _bitm4_c = null;
    public static CanvasWrapper.BitmapWrapper _bitm5_c = null;
    public static CanvasWrapper.BitmapWrapper _bitm6_c = null;
    public static SQL _vvv1 = null;
    public static SQL _vvv2 = null;
    public static TypefaceWrapper _select_f = null;
    public static String _select_font = "";
    public static int _select_size = 0;
    public static int _color_r = 0;
    public static int _color_g = 0;
    public static int _color_b = 0;
    public static String _select_str = "";
    public static int _vvv3 = 0;
    public static int _vvv4 = 0;
    public static int _srl_menu1 = 0;
    public static int _fill_parent = 0;
    public static int _wrap_content = 0;
    public static int _vvv5 = 0;
    public static int _top_menu = 0;
    public static long _vvv6 = 0;
    public static float _vvv7 = 0.0f;
    public static float _vvv0 = 0.0f;
    public static float _vvvv1 = 0.0f;
    public static CanvasWrapper.BitmapWrapper _vvvv2 = null;
    public static String _vvvv3 = "";
    public static String _push_str_0 = "";
    public static String _push_str_1 = "";
    public static String _push_str_2 = "";
    public static String _push_str_3 = "";
    public static String _push_str_4 = "";
    public static String _push_str_5 = "";
    public static NotificationWrapper _vvvv4 = null;
    public static Phone.PhoneIntents _vvvv5 = null;
    public static ParseObjectWrapper.ParseWrapper _vvvv6 = null;
    public static int _page_number = 0;
    public static int _top_list = 0;
    public static int _offset_all = 0;
    public static int _offset_bed = 0;
    public static int _offset_bes = 0;
    public static int _offset_bi = 0;
    public static int _offset_fav = 0;
    public static int _count_row_all = 0;
    public static int _count_row_bed = 0;
    public static int _count_row_bes = 0;
    public static int _count_row_bi = 0;
    public static int _count_row_fav = 0;
    public static int _vvvvvv7 = 0;
    public static long _vvvvvvv1 = 0;
    public static boolean _top_r_all = false;
    public static boolean _top_r_bed = false;
    public static boolean _top_r_bes = false;
    public static boolean _top_r_bi = false;
    public static boolean _top_r_fav = false;
    public static boolean _but_r = false;
    public static String _s_search_all = "";
    public static String _s_search_favor = "";
    public static int _is_search_all = 0;
    public static int _is_search_favor = 0;
    public static int _vvvvv1 = 0;
    private Boolean onKeySubExist = null;
    private Boolean onKeyUpSubExist = null;
    public Common __c = null;
    public LabelWrapper _lbl_shakhs = null;
    public ListViewWrapper _vvvvv4 = null;
    public LabelWrapper _vvvvv5 = null;
    public ImageViewWrapper _vvvvv6 = null;
    public ButtonWrapper _vvvvv7 = null;
    public ButtonWrapper _vvvvv0 = null;
    public ButtonWrapper _vvvvvv1 = null;
    public ButtonWrapper _vvvvvv2 = null;
    public ButtonWrapper _vvvvvv3 = null;
    public ButtonWrapper _vvvvvv4 = null;
    public PanelWrapper _main_panel = null;
    public ListViewWrapper _listview1 = null;
    public LabelWrapper _label1 = null;
    public ButtonWrapper _button1 = null;
    public ButtonWrapper _vvvvvv5 = null;
    public LabelWrapper _label2 = null;
    public LabelWrapper _label4 = null;
    public ImageViewWrapper _imageview3 = null;
    public PanelWrapper _pnl_menu_header = null;
    public PanelWrapper _pnl_bg = null;
    public PanelWrapper _pnl_list = null;
    public PanelWrapper _pnl_header = null;
    public ButtonWrapper _btn_menu_left = null;
    public ButtonWrapper _btn_menu_right = null;
    public ButtonWrapper _btn_search = null;
    public ImageViewWrapper _img_logo = null;
    public EditTextWrapper _edt_search = null;
    public IME _vvvvvv6 = null;
    public LabelWrapper _vvvvvv0 = null;
    public List _lst_all = null;
    public List _lst_bed = null;
    public List _lst_bes = null;
    public List _lst_bi = null;
    public List _lst_fav = null;
    public CanvasWrapper.BitmapWrapper _bitm_star1 = null;
    public CanvasWrapper.BitmapWrapper _bitm_star2 = null;
    public CanvasWrapper.BitmapWrapper _bitm_shakhs = null;
    public CanvasWrapper.BitmapWrapper _bitm_gardesh = null;
    public CanvasWrapper.BitmapWrapper _bitm_back_left = null;
    public CanvasWrapper.BitmapWrapper _bitm_menu_left = null;
    public TypefaceWrapper _typ_f = null;
    public ImageViewWrapper _imageview1 = null;
    public PanelWrapper _panel1 = null;
    public ButtonWrapper _button3 = null;
    public PanelWrapper _panel2 = null;
    public ButtonWrapper _button4 = null;
    public dateutils _vvvvvvv2 = null;
    public content _vvvvvvv3 = null;
    public info _vvvvvvv4 = null;
    public reference _vvvvvvv5 = null;
    public set_font _set_font = null;
    public splash _vvvv7 = null;
    public search _vvvvvvv6 = null;
    public favor _vvvvvvv7 = null;
    public notification _vvvv0 = null;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) throws SecurityException {
        Activity activity;
        super.onCreate(bundle);
        if (isFirst) {
            processBA = new BA(getApplicationContext(), null, null, "com.RafeMoshkelateNakhon", "com.RafeMoshkelateNakhon.main");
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
            this.activityBA = new BA(this, this.layout, processBA, "com.RafeMoshkelateNakhon", "com.RafeMoshkelateNakhon.main");
            processBA.sharedProcessBA.activityBA = new WeakReference<>(this.activityBA);
            ViewWrapper.lastId = 0;
            this._activity = new ActivityWrapper(this.activityBA, "activity");
            Msgbox.isDismissing = false;
            if (BA.isShellModeRuntimeCheck(processBA)) {
                if (isFirst) {
                    processBA.raiseEvent2(null, true, "SHELL", false, new Object[0]);
                }
                processBA.raiseEvent2(null, true, "CREATE", true, "com.RafeMoshkelateNakhon.main", processBA, this.activityBA, this._activity, Float.valueOf(Common.Density), mostCurrent);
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
        return (favor.mostCurrent != null) | false | (mostCurrent != null) | (content.mostCurrent != null) | (info.mostCurrent != null) | (reference.mostCurrent != null) | (set_font.mostCurrent != null) | (splash.mostCurrent != null) | (search.mostCurrent != null) | (notification.mostCurrent != null);
    }

    public static class _rec {
        public boolean IsInitialized;
        public int code;
        public int is_fav;
        public String name;
        public int tag;

        public void Initialize() {
            this.IsInitialized = true;
            this.tag = 0;
            this.code = 0;
            this.name = "";
            this.is_fav = 0;
        }

        public String toString() {
            return BA.TypeToString(this, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String _activity_create(boolean z) throws Exception {
        int iGetInt2;
        if (z) {
            BA ba = mostCurrent.activityBA;
            splash splashVar = mostCurrent._vvvv7;
            Common.StartActivity(ba, splash.getObject());
        }
        _push_str_0 = "bazaar://collection?slug=by_author&aid=victory-99";
        _vvvv6.TrackOpening();
        ParseObjectWrapper.ParseWrapper parseWrapper = _vvvv6;
        BA ba2 = processBA;
        notification notificationVar = mostCurrent._vvvv0;
        parseWrapper.EnableNotifications(ba2, notification.getObject());
        mostCurrent._activity.LoadLayout("l_main", mostCurrent.activityBA);
        _vvvvv1 = 1;
        if (z) {
            File file = Common.File;
            File file2 = Common.File;
            if (!File.Exists(File.getDirInternal(), "mydb.db")) {
                File file3 = Common.File;
                File file4 = Common.File;
                String dirAssets = File.getDirAssets();
                File file5 = Common.File;
                File.Copy(dirAssets, "mydb.db", File.getDirInternal(), "mydb.db");
            }
            SQL sql = _vvv1;
            File file6 = Common.File;
            sql.Initialize(File.getDirInternal(), "mydb.db", true);
        }
        SQL sql2 = new SQL();
        File file7 = Common.File;
        sql2.Initialize(File.getDirInternal(), "mydb.db", true);
        sql2.ExecNonQuery("CREATE TABLE IF NOT EXISTS \"VersionTB\"(\"version\" integer)");
        SQL.CursorWrapper cursorWrapper = new SQL.CursorWrapper();
        cursorWrapper.setObject(_vvv1.ExecQuery("SELECT * FROM VersionTB"));
        if (cursorWrapper.getRowCount() == 0) {
            _vvv1.ExecNonQuery2("insert into VersionTB(version) values(?)", Common.ArrayToList(new Object[]{"1"}));
            iGetInt2 = 1;
        } else {
            cursorWrapper.setPosition(0);
            iGetInt2 = cursorWrapper.GetInt2(0);
        }
        if (_vvvvv1 != iGetInt2) {
            File file8 = Common.File;
            File file9 = Common.File;
            if (File.Exists(File.getDirInternal(), "nazar")) {
                File file10 = Common.File;
                File file11 = Common.File;
                File.Delete(File.getDirInternal(), "nazar");
            }
            File file12 = Common.File;
            File file13 = Common.File;
            if (!File.Exists(File.getDirInternal(), "dbbackup.db")) {
                File file14 = Common.File;
                File file15 = Common.File;
                String dirAssets2 = File.getDirAssets();
                File file16 = Common.File;
                File.Copy(dirAssets2, "dbbackup.db", File.getDirInternal(), "dbbackup.db");
            }
            SQL sql3 = _vvv2;
            File file17 = Common.File;
            sql3.Initialize(File.getDirInternal(), "dbbackup.db", true);
            SQL.CursorWrapper cursorWrapper2 = new SQL.CursorWrapper();
            cursorWrapper2.setObject(_vvv2.ExecQuery("SELECT * FROM content where version>" + BA.NumberToString(iGetInt2)));
            int rowCount = cursorWrapper2.getRowCount() - 1;
            for (int i = 0; i <= rowCount; i = i + 0 + 1) {
                cursorWrapper2.setPosition(i);
                _vvv1.ExecNonQuery2("insert into content(title,n_content,pic,priority) values(?,?,?,?,?,?,?)", Common.ArrayToList(new Object[]{cursorWrapper2.GetString2(1), cursorWrapper2.GetString2(2), cursorWrapper2.GetBlob2(3), Integer.valueOf(cursorWrapper2.GetInt2(4))}));
            }
            File file18 = Common.File;
            File file19 = Common.File;
            File.Delete(File.getDirInternal(), "dbbackup.db");
            _vvv1.ExecNonQuery("update VersionTB set version=" + BA.NumberToString(_vvvvv1));
            cursorWrapper2.Close();
        }
        cursorWrapper.Close();
        SQL.CursorWrapper cursorWrapper3 = new SQL.CursorWrapper();
        cursorWrapper3.setObject(_vvv1.ExecQuery("SELECT * FROM Font_Select"));
        int rowCount2 = cursorWrapper3.getRowCount() - 1;
        for (int i2 = 0; i2 <= rowCount2; i2 = i2 + 0 + 1) {
            cursorWrapper3.setPosition(i2);
            _select_font = cursorWrapper3.GetString("N_Font");
            _select_size = cursorWrapper3.GetInt("Size_Font");
            _color_r = cursorWrapper3.GetInt("Color_R");
            _color_g = cursorWrapper3.GetInt("Color_G");
            _color_b = cursorWrapper3.GetInt("Color_B");
        }
        cursorWrapper3.Close();
        String strGetString = "";
        cursorWrapper3.setObject(_vvv1.ExecQuery2("SELECT Font_En FROM Fonts where Font_Show=? ", new String[]{_select_font}));
        int rowCount3 = cursorWrapper3.getRowCount() - 1;
        for (int i3 = 0; i3 <= rowCount3; i3 = i3 + 0 + 1) {
            cursorWrapper3.setPosition(i3);
            strGetString = cursorWrapper3.GetString("Font_En");
        }
        cursorWrapper3.Close();
        if (_select_font.equals("SANS_SERIF")) {
            TypefaceWrapper typefaceWrapper = _select_f;
            TypefaceWrapper typefaceWrapper2 = _select_f;
            typefaceWrapper.setObject(TypefaceWrapper.SANS_SERIF);
        } else {
            TypefaceWrapper typefaceWrapper3 = _select_f;
            TypefaceWrapper typefaceWrapper4 = Common.Typeface;
            typefaceWrapper3.setObject(TypefaceWrapper.LoadFromAssets(strGetString));
        }
        cursorWrapper3.setObject(_vvv1.ExecQuery2("SELECT Font_En FROM Fonts where Font_Show=? ", new String[]{_select_font}));
        int rowCount4 = cursorWrapper3.getRowCount() - 1;
        for (int i4 = 0; i4 <= rowCount4; i4 = i4 + 0 + 1) {
            cursorWrapper3.setPosition(i4);
            cursorWrapper3.GetString("Font_En");
        }
        cursorWrapper3.Close();
        _vvv3 = _select_size;
        mostCurrent._listview1.Clear();
        CanvasWrapper.BitmapWrapper bitmapWrapper = new CanvasWrapper.BitmapWrapper();
        File file20 = Common.File;
        bitmapWrapper.Initialize(File.getDirAssets(), "licon.png");
        SQL.CursorWrapper cursorWrapper4 = new SQL.CursorWrapper();
        cursorWrapper4.setObject(_vvv1.ExecQuery("SELECT * FROM content"));
        int rowCount5 = cursorWrapper4.getRowCount() - 1;
        for (int i5 = 0; i5 <= rowCount5; i5 = i5 + 0 + 1) {
            cursorWrapper4.setPosition(i5);
            mostCurrent._listview1.AddTwoLinesAndBitmap2(cursorWrapper4.GetString("title"), BA.NumberToString(cursorWrapper4.GetInt("srl_content")), bitmapWrapper.getObject(), Integer.valueOf(cursorWrapper4.GetInt("srl_content")));
        }
        cursorWrapper4.Close();
        mostCurrent._listview1.getTwoLinesAndBitmap().setItemHeight(Common.PerYToCurrent(15.0f, mostCurrent.activityBA));
        mostCurrent._listview1.getTwoLinesAndBitmap().Label.setLeft(-7);
        mostCurrent._listview1.getTwoLinesAndBitmap().Label.setTop(0);
        mostCurrent._listview1.getTwoLinesAndBitmap().Label.setWidth(mostCurrent._listview1.getWidth() - Common.DipToCurrent(57));
        mostCurrent._listview1.getTwoLinesAndBitmap().Label.setHeight(Common.PerYToCurrent(15.0f, mostCurrent.activityBA));
        LabelWrapper labelWrapper = mostCurrent._listview1.getTwoLinesAndBitmap().Label;
        Gravity gravity = Common.Gravity;
        Gravity gravity2 = Common.Gravity;
        labelWrapper.setGravity(21);
        mostCurrent._listview1.getTwoLinesAndBitmap().SecondLabel.setLeft(5);
        mostCurrent._listview1.getTwoLinesAndBitmap().SecondLabel.setWidth(mostCurrent._listview1.getWidth() - Common.DipToCurrent(50));
        mostCurrent._listview1.getTwoLinesAndBitmap().SecondLabel.setHeight(Common.PerYToCurrent(15.0f, mostCurrent.activityBA));
        mostCurrent._listview1.getTwoLinesAndBitmap().SecondLabel.setTop(45);
        LabelWrapper labelWrapper2 = mostCurrent._listview1.getTwoLinesAndBitmap().SecondLabel;
        Gravity gravity3 = Common.Gravity;
        labelWrapper2.setGravity(3);
        mostCurrent._listview1.getTwoLinesAndBitmap().Label.setTextSize(_vvv3);
        LabelWrapper labelWrapper3 = mostCurrent._listview1.getTwoLinesAndBitmap().Label;
        Colors colors = Common.Colors;
        labelWrapper3.setTextColor(Colors.RGB(_color_r, _color_g, _color_b));
        mostCurrent._listview1.getTwoLinesAndBitmap().Label.setTypeface(_select_f.getObject());
        ImageViewWrapper imageViewWrapper = mostCurrent._listview1.getTwoLinesAndBitmap().ImageView;
        Gravity gravity4 = Common.Gravity;
        imageViewWrapper.setGravity(16);
        mostCurrent._listview1.getTwoLinesAndBitmap().ImageView.setWidth(Common.DipToCurrent(57));
        mostCurrent._listview1.getTwoLinesAndBitmap().ImageView.setHeight(Common.DipToCurrent(30));
        mostCurrent._listview1.getTwoLinesAndBitmap().ImageView.SetLayout(0, (int) (mostCurrent._listview1.getTwoLinesAndBitmap().ImageView.getHeight() / 2.0d), Common.DipToCurrent(57), Common.DipToCurrent(30));
        mostCurrent._listview1.getTwoLinesAndBitmap().ImageView.setLeft(mostCurrent._listview1.getTwoLinesAndBitmap().Label.getWidth() - Common.DipToCurrent(7));
        _vvvv3 = _get_packagename();
        _top_menu = 0;
        mostCurrent._pnl_menu_header.Initialize(mostCurrent.activityBA, "pnl_menu_header");
        mostCurrent._activity.AddView((View) mostCurrent._pnl_menu_header.getObject(), (int) (mostCurrent._activity.getWidth() * 0.34d), (int) (mostCurrent._activity.getHeight() * 0.084d), (int) (mostCurrent._activity.getWidth() * 0.68d), (int) (mostCurrent._activity.getHeight() * 0.42d));
        _vvvvv2((ConcreteViewWrapper) AbsObjectWrapper.ConvertToWrapper(new ConcreteViewWrapper(), (View) mostCurrent._pnl_menu_header.getObject()), "menu_bg1");
        mostCurrent._pnl_menu_header.setVisible(false);
        mostCurrent._pnl_bg.Initialize(mostCurrent.activityBA, "pnl_bg");
        mostCurrent._activity.AddView((View) mostCurrent._pnl_bg.getObject(), 0, 0, mostCurrent._activity.getWidth(), mostCurrent._activity.getHeight());
        PanelWrapper panelWrapper = mostCurrent._pnl_bg;
        Colors colors2 = Common.Colors;
        panelWrapper.setColor(0);
        mostCurrent._pnl_bg.setVisible(false);
        _create_menu(1, "برگزیده ها", true);
        _create_menu(2, "جستجو", true);
        _create_menu(3, "تنظیمات", true);
        _create_menu(4, "ارسال به دوستان", true);
        _create_menu(5, "ثبت نظر", true);
        _create_menu(6, "دیگر برنامه ها", true);
        _create_menu(7, "منابع", true);
        _create_menu(8, "درباره برنامه", false);
        mostCurrent._pnl_menu_header.setHeight(_top_menu + Common.DipToCurrent(9));
        Reflection reflection = new Reflection();
        reflection.RunStaticMethod("ir.adad.AdadB4APlugin", "createAdView", new Object[]{reflection.GetActivity(processBA), "bottom", "center"}, new String[]{"android.app.Activity", "java.lang.String", "java.lang.String"});
        return "";
    }

    public static boolean _activity_keypress(int i) throws Exception {
        KeyCodes keyCodes = Common.KeyCodes;
        if (i != 4) {
            return false;
        }
        if (mostCurrent._pnl_bg.getVisible()) {
            mostCurrent._pnl_bg.setVisible(false);
            mostCurrent._pnl_menu_header.setVisible(false);
        } else {
            int iMsgbox2 = Common.Msgbox2("دوست عزیز،حمایت از گروه ما برای شما هیچ هزینه ای نداشته و تنها با ثبت امتیاز و دادن ستاره به ما می توانید ما را برای تهیه برنامه های بهتر یاری کنید.", "قبل از خروج به برنامه امتیاز می دهید؟", "بله،ثبت امتیاز", "", "خیر،خروج", (Bitmap) Common.Null, mostCurrent.activityBA);
            DialogResponse dialogResponse = Common.DialogResponse;
            if (iMsgbox2 == -1) {
                _sabt_nazar();
            } else {
                DialogResponse dialogResponse2 = Common.DialogResponse;
                if (iMsgbox2 == -2) {
                    File file = Common.File;
                    File file2 = Common.File;
                    if (!File.Exists(File.getDirInternal(), "push_str_0")) {
                        _vvvvv3(_push_str_0, "logo1", "دیگر برنامه های ویکتوری", "برای دانلود دیگر برنامه های رایگان از کافه بازار کلیک کنید");
                        File file3 = Common.File;
                        File file4 = Common.File;
                        File.WriteString(File.getDirInternal(), "push_str_0", BA.ObjectToString(true));
                    }
                    mostCurrent._activity.Finish();
                    Common.ExitApplication();
                }
            }
        }
        return true;
    }

    public static String _button1_click() throws Exception {
        _other_app();
        return "";
    }

    public static String _button3_click() throws Exception {
        if (mostCurrent._pnl_bg.getVisible()) {
            mostCurrent._pnl_bg.setVisible(false);
            mostCurrent._pnl_menu_header.setVisible(false);
            return "";
        }
        mostCurrent._pnl_bg.setVisible(true);
        mostCurrent._pnl_menu_header.setVisible(true);
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String _create_menu(int i, String str, boolean z) throws Exception {
        PanelWrapper panelWrapper = new PanelWrapper();
        PanelWrapper panelWrapper2 = new PanelWrapper();
        LabelWrapper labelWrapper = new LabelWrapper();
        TypefaceWrapper typefaceWrapper = new TypefaceWrapper();
        panelWrapper.Initialize(mostCurrent.activityBA, "pnl_m");
        panelWrapper.setTag(Integer.valueOf(i));
        Colors colors = Common.Colors;
        panelWrapper.setColor(-1);
        mostCurrent._pnl_menu_header.AddView((View) panelWrapper.getObject(), 0, _top_menu, (int) (mostCurrent._pnl_menu_header.getWidth() * 0.99d), Common.DipToCurrent(42));
        labelWrapper.Initialize(mostCurrent.activityBA, "lbl_m");
        panelWrapper.AddView((View) labelWrapper.getObject(), 0, 0, (int) (panelWrapper.getWidth() * 0.9d), panelWrapper.getHeight());
        Gravity gravity = Common.Gravity;
        Gravity gravity2 = Common.Gravity;
        labelWrapper.setGravity(21);
        Colors colors2 = Common.Colors;
        labelWrapper.setTextColor(Colors.Black);
        labelWrapper.setTextSize(22.0f);
        TypefaceWrapper typefaceWrapper2 = Common.Typeface;
        typefaceWrapper.setObject(TypefaceWrapper.LoadFromAssets("zar.ttf"));
        labelWrapper.setTypeface(typefaceWrapper.getObject());
        labelWrapper.setText(str);
        _top_menu += Common.DipToCurrent(42);
        if (z) {
            panelWrapper2.Initialize(mostCurrent.activityBA, "pnl_l");
            mostCurrent._pnl_menu_header.AddView((View) panelWrapper2.getObject(), 0, _top_menu, mostCurrent._pnl_menu_header.getWidth(), Common.DipToCurrent(1));
            Colors colors3 = Common.Colors;
            panelWrapper2.setColor(Colors.Gray);
            _top_menu += Common.DipToCurrent(1);
            return "";
        }
        return "";
    }

    public static String _delete_push_strs() throws Exception {
        File file = Common.File;
        File file2 = Common.File;
        if (File.Exists(File.getDirInternal(), "push_str_0")) {
            File file3 = Common.File;
            File file4 = Common.File;
            File.Delete(File.getDirInternal(), "push_str_0");
        }
        File file5 = Common.File;
        File file6 = Common.File;
        if (File.Exists(File.getDirInternal(), "push_str_1")) {
            File file7 = Common.File;
            File file8 = Common.File;
            File.Delete(File.getDirInternal(), "push_str_1");
        }
        File file9 = Common.File;
        File file10 = Common.File;
        if (File.Exists(File.getDirInternal(), "push_str_2")) {
            File file11 = Common.File;
            File file12 = Common.File;
            File.Delete(File.getDirInternal(), "push_str_2");
        }
        File file13 = Common.File;
        File file14 = Common.File;
        if (File.Exists(File.getDirInternal(), "push_str_3")) {
            File file15 = Common.File;
            File file16 = Common.File;
            File.Delete(File.getDirInternal(), "push_str_3");
        }
        File file17 = Common.File;
        File file18 = Common.File;
        if (File.Exists(File.getDirInternal(), "push_str_4")) {
            File file19 = Common.File;
            File file20 = Common.File;
            File.Delete(File.getDirInternal(), "push_str_4");
        }
        File file21 = Common.File;
        File file22 = Common.File;
        if (File.Exists(File.getDirInternal(), "push_str_5")) {
            File file23 = Common.File;
            File file24 = Common.File;
            File.Delete(File.getDirInternal(), "push_str_5");
            return "";
        }
        return "";
    }

    public static String _get_packagename() throws Exception {
        Reflection reflection = new Reflection();
        _vvvv3 = "";
        _vvvv3 = BA.ObjectToString(reflection.GetStaticField("anywheresoftware.b4a.BA", "packageName"));
        return _vvvv3;
    }

    public static String _globals() throws Exception {
        mostCurrent._lbl_shakhs = new LabelWrapper();
        mostCurrent._vvvvv4 = new ListViewWrapper();
        mostCurrent._vvvvv5 = new LabelWrapper();
        mostCurrent._vvvvv6 = new ImageViewWrapper();
        mostCurrent._vvvvv7 = new ButtonWrapper();
        mostCurrent._vvvvv0 = new ButtonWrapper();
        mostCurrent._vvvvvv1 = new ButtonWrapper();
        mostCurrent._vvvvvv2 = new ButtonWrapper();
        mostCurrent._vvvvvv3 = new ButtonWrapper();
        mostCurrent._vvvvvv4 = new ButtonWrapper();
        mostCurrent._main_panel = new PanelWrapper();
        _page_number = 0;
        mostCurrent._listview1 = new ListViewWrapper();
        mostCurrent._label1 = new LabelWrapper();
        mostCurrent._button1 = new ButtonWrapper();
        _srl_menu1 = 0;
        mostCurrent._vvvvvv5 = new ButtonWrapper();
        mostCurrent._label2 = new LabelWrapper();
        mostCurrent._label4 = new LabelWrapper();
        mostCurrent._imageview3 = new ImageViewWrapper();
        mostCurrent._pnl_menu_header = new PanelWrapper();
        mostCurrent._pnl_bg = new PanelWrapper();
        mostCurrent._pnl_list = new PanelWrapper();
        _top_list = 0;
        _top_list = Common.DipToCurrent(4);
        mostCurrent._pnl_header = new PanelWrapper();
        mostCurrent._btn_menu_left = new ButtonWrapper();
        mostCurrent._btn_menu_right = new ButtonWrapper();
        mostCurrent._btn_search = new ButtonWrapper();
        mostCurrent._img_logo = new ImageViewWrapper();
        mostCurrent._edt_search = new EditTextWrapper();
        mostCurrent._vvvvvv6 = new IME();
        _offset_all = 0;
        _offset_bed = 0;
        _offset_bes = 0;
        _offset_bi = 0;
        _offset_fav = 0;
        _count_row_all = 0;
        _count_row_bed = 0;
        _count_row_bes = 0;
        _count_row_bi = 0;
        _count_row_fav = 0;
        _vvvvvv7 = 0;
        mostCurrent._vvvvvv0 = new LabelWrapper();
        mostCurrent._lst_all = new List();
        mostCurrent._lst_bed = new List();
        mostCurrent._lst_bes = new List();
        mostCurrent._lst_bi = new List();
        mostCurrent._lst_fav = new List();
        _vvvvvvv1 = 0L;
        _top_r_all = false;
        _top_r_bed = false;
        _top_r_bes = false;
        _top_r_bi = false;
        _top_r_fav = false;
        _but_r = false;
        mostCurrent._bitm_star1 = new CanvasWrapper.BitmapWrapper();
        mostCurrent._bitm_star2 = new CanvasWrapper.BitmapWrapper();
        mostCurrent._bitm_shakhs = new CanvasWrapper.BitmapWrapper();
        mostCurrent._bitm_gardesh = new CanvasWrapper.BitmapWrapper();
        mostCurrent._bitm_back_left = new CanvasWrapper.BitmapWrapper();
        mostCurrent._bitm_menu_left = new CanvasWrapper.BitmapWrapper();
        main mainVar = mostCurrent;
        _s_search_all = "";
        main mainVar2 = mostCurrent;
        _s_search_favor = "";
        _is_search_all = 0;
        _is_search_favor = 0;
        mostCurrent._typ_f = new TypefaceWrapper();
        mostCurrent._imageview1 = new ImageViewWrapper();
        mostCurrent._panel1 = new PanelWrapper();
        mostCurrent._label1 = new LabelWrapper();
        mostCurrent._button3 = new ButtonWrapper();
        mostCurrent._panel2 = new PanelWrapper();
        mostCurrent._button4 = new ButtonWrapper();
        _vvvvv1 = 0;
        return "";
    }

    public static String _imageview1_click() throws Exception {
        _sabt_nazar();
        return "";
    }

    public static String _listview1_itemclick(int i, Object obj) throws Exception {
        content contentVar = mostCurrent._vvvvvvv3;
        content._v6 = (int) BA.ObjectToNumber(obj);
        BA ba = mostCurrent.activityBA;
        content contentVar2 = mostCurrent._vvvvvvv3;
        Common.StartActivity(ba, content.getObject());
        return "";
    }

    public static String _other_app() throws Exception {
        _vvvv5 = new Phone.PhoneIntents();
        BA ba = mostCurrent.activityBA;
        Phone.PhoneIntents phoneIntents = _vvvv5;
        Common.StartActivity(ba, Phone.PhoneIntents.OpenBrowser("bazaar://collection?slug=by_author&aid=victory-99"));
        return "";
    }

    public static String _pnl_m_touch(int i, float f, float f2) throws Exception {
        ActivityWrapper activityWrapper = mostCurrent._activity;
        if (i == 2) {
            DateTime dateTime = Common.DateTime;
            if (DateTime.getNow() - _vvv6 < 20 || Common.Abs(Common.Round(f) - _vvvv1) < Common.DipToCurrent(1)) {
                return "";
            }
        }
        PanelWrapper panelWrapper = new PanelWrapper();
        panelWrapper.setObject((ViewGroup) Common.Sender(mostCurrent.activityBA));
        Integer numValueOf = Integer.valueOf(i);
        ActivityWrapper activityWrapper2 = mostCurrent._activity;
        switch (BA.switchObjectToInt(numValueOf, 1, 0, 2)) {
            case 0:
                Colors colors = Common.Colors;
                panelWrapper.setColor(-1);
                if (f < 0.0f || f2 < 0.0f || f2 > panelWrapper.getHeight()) {
                    return BA.ObjectToString(true);
                }
                if (panelWrapper.getTag().equals(1)) {
                    BA ba = mostCurrent.activityBA;
                    favor favorVar = mostCurrent._vvvvvvv7;
                    Common.StartActivity(ba, favor.getObject());
                }
                if (panelWrapper.getTag().equals(2)) {
                    BA ba2 = mostCurrent.activityBA;
                    search searchVar = mostCurrent._vvvvvvv6;
                    Common.StartActivity(ba2, search.getObject());
                }
                if (panelWrapper.getTag().equals(3)) {
                    BA ba3 = mostCurrent.activityBA;
                    set_font set_fontVar = mostCurrent._set_font;
                    Common.StartActivity(ba3, set_font.getObject());
                    _delete_push_strs();
                    mostCurrent._activity.Finish();
                }
                if (panelWrapper.getTag().equals(4)) {
                    _delete_push_strs();
                    _share_freinds();
                }
                if (panelWrapper.getTag().equals(5)) {
                    _sabt_nazar();
                }
                if (panelWrapper.getTag().equals(6)) {
                    _other_app();
                }
                if (panelWrapper.getTag().equals(7)) {
                    _delete_push_strs();
                    BA ba4 = mostCurrent.activityBA;
                    reference referenceVar = mostCurrent._vvvvvvv5;
                    Common.StartActivity(ba4, reference.getObject());
                }
                if (panelWrapper.getTag().equals(8)) {
                    _delete_push_strs();
                    BA ba5 = mostCurrent.activityBA;
                    info infoVar = mostCurrent._vvvvvvv4;
                    Common.StartActivity(ba5, info.getObject());
                    break;
                }
                break;
            case 1:
                Colors colors2 = Common.Colors;
                panelWrapper.setColor(Colors.LightGray);
                _vvv7 = f;
                _vvv0 = f2;
                _vvvv1 = Common.Round(f);
                break;
            case 2:
                DateTime dateTime2 = Common.DateTime;
                _vvv6 = DateTime.getNow();
                break;
            default:
                Colors colors3 = Common.Colors;
                panelWrapper.setColor(Colors.LightGray);
                break;
        }
        return BA.ObjectToString(true);
    }

    public static void initializeProcessGlobals() {
        if (!processGlobalsRun) {
            processGlobalsRun = true;
            try {
                dateutils._process_globals();
                _process_globals();
                content._process_globals();
                info._process_globals();
                reference._process_globals();
                set_font._process_globals();
                splash._process_globals();
                search._process_globals();
                favor._process_globals();
                notification._process_globals();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static String _process_globals() throws Exception {
        _vv2 = new CanvasWrapper.BitmapWrapper();
        _vv3 = new CanvasWrapper.BitmapWrapper();
        _vv4 = new CanvasWrapper.BitmapWrapper();
        _vv5 = new CanvasWrapper.BitmapWrapper();
        _vv6 = new CanvasWrapper.BitmapWrapper();
        _vv7 = new CanvasWrapper.BitmapWrapper();
        _vv0 = new CanvasWrapper.BitmapWrapper();
        _bitm1_c = new CanvasWrapper.BitmapWrapper();
        _bitm2_c = new CanvasWrapper.BitmapWrapper();
        _bitm3_c = new CanvasWrapper.BitmapWrapper();
        _bitm4_c = new CanvasWrapper.BitmapWrapper();
        _bitm5_c = new CanvasWrapper.BitmapWrapper();
        _bitm6_c = new CanvasWrapper.BitmapWrapper();
        _vvv1 = new SQL();
        _vvv2 = new SQL();
        _select_f = new TypefaceWrapper();
        _select_font = "";
        _select_size = 0;
        _color_r = 0;
        _color_g = 0;
        _color_b = 0;
        _select_str = "";
        _vvv3 = 0;
        _vvv4 = 0;
        _srl_menu1 = 0;
        _fill_parent = 0;
        _fill_parent = -1;
        _wrap_content = 0;
        _wrap_content = -2;
        _vvv5 = 0;
        _top_menu = 0;
        _vvv6 = 0L;
        _vvv7 = 0.0f;
        _vvv0 = 0.0f;
        _vvvv1 = 0.0f;
        _vvvv2 = new CanvasWrapper.BitmapWrapper();
        _vvvv3 = "";
        _push_str_0 = "";
        _push_str_1 = "";
        _push_str_2 = "";
        _push_str_3 = "";
        _push_str_4 = "";
        _push_str_5 = "";
        _vvvv4 = new NotificationWrapper();
        _vvvv5 = new Phone.PhoneIntents();
        _vvvv6 = new ParseObjectWrapper.ParseWrapper();
        return "";
    }

    public static String _vvvvv3(String str, String str2, String str3, String str4) throws Exception {
        _vvvv4.Initialize();
        _vvvv4.setSound(false);
        _vvvv4.setVibrate(false);
        _vvvv4.setAutoCancel(true);
        _vvvv4.setIcon(str2);
        _vvvv4.setLight(true);
        _vvvv4.setNumber((int) Double.parseDouble("1"));
        NotificationWrapper notificationWrapper = _vvvv4;
        BA ba = processBA;
        Phone.PhoneIntents phoneIntents = _vvvv5;
        notificationWrapper.SetInfo(ba, str3, str4, Phone.PhoneIntents.OpenBrowser(str));
        _vvvv4.setSound(false);
        _vvvv4.setVibrate(false);
        _vvvv4.Notify(1);
        return "";
    }

    public static String _sabt_nazar() throws Exception {
        IntentWrapper intentWrapper = new IntentWrapper();
        intentWrapper.Initialize(IntentWrapper.ACTION_EDIT, "bazaar://details?id=" + _vvvv3);
        Common.StartActivity(mostCurrent.activityBA, intentWrapper.getObject());
        return "";
    }

    public static String _vvvvv2(ConcreteViewWrapper concreteViewWrapper, String str) throws Exception {
        Reflection reflection = new Reflection();
        int iObjectToNumber = (int) BA.ObjectToNumber(reflection.GetStaticField(BA.ObjectToString(reflection.GetStaticField("anywheresoftware.b4a.BA", "packageName")) + ".R$drawable", str));
        reflection.Target = reflection.GetContext(processBA);
        reflection.Target = reflection.RunMethod("getResources");
        concreteViewWrapper.setBackground((Drawable) reflection.RunMethod2("getDrawable", BA.NumberToString(iObjectToNumber), "java.lang.int"));
        return "";
    }

    public static String _share_freinds() throws Exception {
        String str = "رفع مشکلات ناخن\nhttp://cafebazaar.ir/app/?id=" + _vvvv3;
        IntentWrapper intentWrapper = new IntentWrapper();
        intentWrapper.Initialize(IntentWrapper.ACTION_SEND, "");
        intentWrapper.SetType("text/plain");
        intentWrapper.PutExtra("android.intent.extra.TEXT", str);
        intentWrapper.WrapAsIntentChooser("ارسال از طریق:");
        Common.StartActivity(mostCurrent.activityBA, intentWrapper.getObject());
        return "";
    }
}
