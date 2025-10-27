package com.AsiaGhazahayeKamZarar;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.view.MotionEventCompat;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.B4AActivity;
import anywheresoftware.b4a.B4AMenuItem;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.Msgbox;
import anywheresoftware.b4a.agraham.reflection.Reflection;
import anywheresoftware.b4a.keywords.Common;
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
import anywheresoftware.b4a.objects.drawable.GradientDrawable;
import anywheresoftware.b4a.objects.streams.File;
import anywheresoftware.b4a.phone.Phone;
import anywheresoftware.b4a.sql.SQL;
import b4a.example.dateutils;
import com.parse.ParseException;
import de.amberhome.viewpager.PageContainerAdapter;
import de.amberhome.viewpager.ViewPagerTabsWrapper;
import de.amberhome.viewpager.ViewPagerWrapper;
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
    public static int _vvv6 = 0;
    public static boolean _vvv7 = false;
    public static String _vvv0 = "";
    public static String _push_str_0 = "";
    public static String _push_str_1 = "";
    public static String _push_str_2 = "";
    public static String _push_str_3 = "";
    public static String _push_str_4 = "";
    public static String _push_str_5 = "";
    public static NotificationWrapper _vvvv1 = null;
    public static Phone.PhoneIntents _vvvv2 = null;
    public static ParseObjectWrapper.ParseWrapper _vvvv3 = null;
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
    public static int _vvvvvvvvvvvvvvvv1 = 0;
    public static long _vvvvvvvvvvvvvvvv3 = 0;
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
    private Boolean onKeySubExist = null;
    private Boolean onKeyUpSubExist = null;
    public Common __c = null;
    public LabelWrapper _lbl_shakhs = null;
    public clsslidingsidebar _vvvvvvvvvvvvv5 = null;
    public ListViewWrapper _vvvvvvvvvvvvvv7 = null;
    public LabelWrapper _vvvvvvvvvvvvvv0 = null;
    public ImageViewWrapper _vvvvvvvvvvvvvv2 = null;
    public ButtonWrapper _vvvvvvvvvvvvvvv1 = null;
    public ButtonWrapper _vvvvvvvvvvvvvvv2 = null;
    public ButtonWrapper _vvvvvvvvvvvvvvv3 = null;
    public ButtonWrapper _vvvvvvvvvvvvvvv4 = null;
    public ButtonWrapper _vvvvvvvvvvvvvvv5 = null;
    public ButtonWrapper _vvvvvvvvvvvvvvv6 = null;
    public PanelWrapper _main_panel = null;
    public ListViewWrapper _vvvvvvvvvvvvvvv7 = null;
    public LabelWrapper _label1 = null;
    public ButtonWrapper _button1 = null;
    public ViewPagerWrapper _vvvvvvvvvvvvv0 = null;
    public ButtonWrapper _vvvvvvvvvvvvvvv0 = null;
    public LabelWrapper _label2 = null;
    public LabelWrapper _label4 = null;
    public ImageViewWrapper _imageview3 = null;
    public PanelWrapper _pnl_list = null;
    public PageContainerAdapter _vvvvvvvvvvvvv7 = null;
    public ViewPagerTabsWrapper _vvvvvvvvvvvvvv1 = null;
    public PanelWrapper _pnl_header = null;
    public ButtonWrapper _btn_menu_left = null;
    public ButtonWrapper _btn_menu_right = null;
    public ButtonWrapper _btn_search = null;
    public ImageViewWrapper _img_logo = null;
    public EditTextWrapper _edt_search = null;
    public IME _vvvvvvvvvvvvvv5 = null;
    public customlistview _scvtext = null;
    public customlistview _scvtext_bed = null;
    public customlistview _scvtext_bes = null;
    public customlistview _scvtext_bi = null;
    public customlistview _scvtext_fav = null;
    public LabelWrapper _vvvvvvvvvvvvvvvv2 = null;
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
    public PanelWrapper _pnl_left_menu = null;
    public PanelWrapper _vvvvvvvvvvvvvvvv4 = null;
    public ImageViewWrapper _img_add = null;
    public ImageViewWrapper _img_del = null;
    public ImageViewWrapper _img_buy = null;
    public ImageViewWrapper _img_setting = null;
    public ImageViewWrapper _img_nazar = null;
    public ImageViewWrapper _img_other = null;
    public ImageViewWrapper _img_info = null;
    public ImageViewWrapper _img_exit = null;
    public ImageViewWrapper _img_tablig = null;
    public LabelWrapper _l_add = null;
    public LabelWrapper _l_del = null;
    public LabelWrapper _l_buy = null;
    public LabelWrapper _l_setting = null;
    public LabelWrapper _l_nazar = null;
    public LabelWrapper _l_other = null;
    public LabelWrapper _l_info = null;
    public LabelWrapper _l_exit = null;
    public dateutils _vvvvvvvvv7 = null;
    public content _vvvvvvvvvv1 = null;
    public info _vvvvvvvvvv2 = null;
    public reference _vvvvvvvvvv3 = null;
    public set_font _set_font = null;
    public splash _vvvvvvvvvv4 = null;
    public notification _vvvvvvvvvv5 = null;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) throws SecurityException {
        Activity activity;
        super.onCreate(bundle);
        if (isFirst) {
            processBA = new BA(getApplicationContext(), null, null, "com.AsiaGhazahayeKamZarar", "com.AsiaGhazahayeKamZarar.main");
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
            this.activityBA = new BA(this, this.layout, processBA, "com.AsiaGhazahayeKamZarar", "com.AsiaGhazahayeKamZarar.main");
            processBA.sharedProcessBA.activityBA = new WeakReference<>(this.activityBA);
            ViewWrapper.lastId = 0;
            this._activity = new ActivityWrapper(this.activityBA, "activity");
            Msgbox.isDismissing = false;
            if (BA.isShellModeRuntimeCheck(processBA)) {
                if (isFirst) {
                    processBA.raiseEvent2(null, true, "SHELL", false, new Object[0]);
                }
                processBA.raiseEvent2(null, true, "CREATE", true, "com.AsiaGhazahayeKamZarar.main", processBA, this.activityBA, this._activity, Float.valueOf(Common.Density), mostCurrent);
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
        return (splash.mostCurrent != null) | false | (mostCurrent != null) | (content.mostCurrent != null) | (info.mostCurrent != null) | (reference.mostCurrent != null) | (set_font.mostCurrent != null) | (notification.mostCurrent != null);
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
        if (z) {
            BA ba = mostCurrent.activityBA;
            splash splashVar = mostCurrent._vvvvvvvvvv4;
            Common.StartActivity(ba, splash.getObject());
        }
        _push_str_0 = "bazaar://collection?slug=by_author&aid=asiapardazeh";
        _push_str_1 = "com.Asia50GhazaBaMakarani";
        _push_str_2 = "com.Asia100GhazayeSonatiMahali";
        _push_str_3 = "com.AsiaRafeEzterabVaEstres";
        _push_str_4 = "com.AsiaBayadNabayadArayesh";
        _push_str_5 = "com.Asia50SoupKhas";
        _vvvv3.TrackOpening();
        ParseObjectWrapper.ParseWrapper parseWrapper = _vvvv3;
        BA ba2 = processBA;
        notification notificationVar = mostCurrent._vvvvvvvvvv5;
        parseWrapper.EnableNotifications(ba2, notification.getObject());
        TypefaceWrapper typefaceWrapper = mostCurrent._typ_f;
        TypefaceWrapper typefaceWrapper2 = Common.Typeface;
        typefaceWrapper.setObject(TypefaceWrapper.LoadFromAssets("byekan.ttf"));
        _get_packagename();
        mostCurrent._activity.LoadLayout("firstpage", mostCurrent.activityBA);
        _vvv6 = 1;
        File file = Common.File;
        File file2 = Common.File;
        if (File.Exists(File.getDirInternal(), "nazar")) {
            _vvv7 = true;
        } else {
            _vvv7 = false;
            Common.ToastMessageShow("لطفا با ثبت نظر از ما حمایت نمایید", true);
        }
        if (z) {
            File file3 = Common.File;
            File file4 = Common.File;
            if (!File.Exists(File.getDirInternal(), "file.db")) {
                File file5 = Common.File;
                File file6 = Common.File;
                String dirAssets = File.getDirAssets();
                File file7 = Common.File;
                File.Copy(dirAssets, "file.db", File.getDirInternal(), "file.db");
            }
            SQL sql = _vvv1;
            File file8 = Common.File;
            sql.Initialize(File.getDirInternal(), "file.db", true);
        }
        SQL.CursorWrapper cursorWrapper = new SQL.CursorWrapper();
        cursorWrapper.setObject(_vvv1.ExecQuery("SELECT * FROM VersionTB"));
        cursorWrapper.setPosition(0);
        int iGetInt2 = cursorWrapper.GetInt2(0);
        if (_vvv6 != iGetInt2) {
            File file9 = Common.File;
            File file10 = Common.File;
            if (File.Exists(File.getDirInternal(), "nazar")) {
                File file11 = Common.File;
                File file12 = Common.File;
                File.Delete(File.getDirInternal(), "nazar");
            }
            File file13 = Common.File;
            File file14 = Common.File;
            if (!File.Exists(File.getDirInternal(), "dbbackup.db")) {
                File file15 = Common.File;
                File file16 = Common.File;
                String dirAssets2 = File.getDirAssets();
                File file17 = Common.File;
                File.Copy(dirAssets2, "dbbackup.db", File.getDirInternal(), "dbbackup.db");
            }
            SQL sql2 = _vvv2;
            File file18 = Common.File;
            sql2.Initialize(File.getDirInternal(), "dbbackup.db", true);
            SQL.CursorWrapper cursorWrapper2 = new SQL.CursorWrapper();
            cursorWrapper2.setObject(_vvv2.ExecQuery("SELECT * FROM content where version>" + BA.NumberToString(iGetInt2)));
            int rowCount = cursorWrapper2.getRowCount() - 1;
            for (int i = 0; i <= rowCount; i = i + 0 + 1) {
                cursorWrapper2.setPosition(i);
                _vvv1.ExecNonQuery2("insert into content(title,n_content,pic,priority) values(?,?,?,?)", Common.ArrayToList(new Object[]{cursorWrapper2.GetString2(1), cursorWrapper2.GetString2(2), cursorWrapper2.GetBlob2(3), Integer.valueOf(cursorWrapper2.GetInt2(4))}));
            }
            File file19 = Common.File;
            File file20 = Common.File;
            File.Delete(File.getDirInternal(), "dbbackup.db");
            _vvv1.ExecNonQuery("update VersionTB set version=" + BA.NumberToString(_vvv6));
            cursorWrapper2.Close();
        }
        cursorWrapper.Close();
        mostCurrent._main_panel.Initialize(mostCurrent.activityBA, "main_panel");
        mostCurrent._activity.AddView((View) mostCurrent._main_panel.getObject(), 0, mostCurrent._panel1.getHeight(), mostCurrent._activity.getWidth(), mostCurrent._activity.getHeight() - mostCurrent._panel1.getHeight());
        PanelWrapper panelWrapper = mostCurrent._main_panel;
        Colors colors = Common.Colors;
        panelWrapper.setColor(-65536);
        SQL.CursorWrapper cursorWrapper3 = new SQL.CursorWrapper();
        cursorWrapper3.setObject(_vvv1.ExecQuery("SELECT * FROM Font_Select "));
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
            TypefaceWrapper typefaceWrapper3 = _select_f;
            TypefaceWrapper typefaceWrapper4 = _select_f;
            typefaceWrapper3.setObject(TypefaceWrapper.SANS_SERIF);
        } else {
            TypefaceWrapper typefaceWrapper5 = _select_f;
            TypefaceWrapper typefaceWrapper6 = Common.Typeface;
            typefaceWrapper5.setObject(TypefaceWrapper.LoadFromAssets(strGetString));
        }
        cursorWrapper3.setObject(_vvv1.ExecQuery2("SELECT Font_En FROM Fonts where Font_Show=? ", new String[]{_select_font}));
        int rowCount4 = cursorWrapper3.getRowCount() - 1;
        for (int i4 = 0; i4 <= rowCount4; i4 = i4 + 0 + 1) {
            cursorWrapper3.setPosition(i4);
            cursorWrapper3.GetString("Font_En");
        }
        cursorWrapper3.Close();
        _vvv3 = _select_size;
        Colors colors2 = Common.Colors;
        Colors colors3 = Common.Colors;
        new GradientDrawable().Initialize((GradientDrawable.Orientation) BA.getEnumFromString(GradientDrawable.Orientation.class, "LEFT_RIGHT"), new int[]{0, 0});
        mostCurrent._vvvvvvvvvvvvv5._initialize(mostCurrent.activityBA, mostCurrent._main_panel, Common.DipToCurrent(150), (byte) 1, (byte) 1, 400, 400);
        PanelWrapper panelWrapper_vvvv0 = mostCurrent._vvvvvvvvvvvvv5._vvvv0();
        Colors colors4 = Common.Colors;
        panelWrapper_vvvv0.setColor(Colors.RGB(0, 168, 89));
        PanelWrapper panelWrapper_vvvvvv2 = mostCurrent._vvvvvvvvvvvvv5._vvvvvv2();
        Colors colors5 = Common.Colors;
        panelWrapper_vvvvvv2.setColor(Colors.RGB(0, 168, 89));
        mostCurrent._vvvvvvvvvvvvv5._vvvvv0(getObject(), "Menu_onFullyOpen", "Menu_onFullyClosed", "Menu_onMove");
        mostCurrent._pnl_left_menu.Initialize(mostCurrent.activityBA, "pnl_left_menu");
        PanelWrapper panelWrapper2 = mostCurrent._pnl_left_menu;
        Colors colors6 = Common.Colors;
        panelWrapper2.setColor(Colors.RGB(0, 99, ParseException.DUPLICATE_VALUE));
        mostCurrent._vvvvvvvvvvvvv5._vvvvvv2().setWidth((int) (mostCurrent._vvvvvvvvvvvvv5._vvvvvv2().getWidth() + (mostCurrent._vvvvvvvvvvvvv5._vvvvvv2().getWidth() * 0.2d)));
        mostCurrent._vvvvvvvvvvvvv5._vvvvvv2().AddView((View) mostCurrent._pnl_left_menu.getObject(), 0, 0, mostCurrent._vvvvvvvvvvvvv5._vvvvvv2().getWidth(), mostCurrent._vvvvvvvvvvvvv5._vvvvvv2().getHeight());
        mostCurrent._img_add.Initialize(mostCurrent.activityBA, "img_add");
        mostCurrent._img_add.setTag(0);
        ImageViewWrapper imageViewWrapper = mostCurrent._img_add;
        Gravity gravity = Common.Gravity;
        imageViewWrapper.setGravity(119);
        ImageViewWrapper imageViewWrapper2 = mostCurrent._img_add;
        File file21 = Common.File;
        imageViewWrapper2.SetBackgroundImage(Common.LoadBitmap(File.getDirAssets(), "ras_add.png").getObject());
        mostCurrent._pnl_left_menu.AddView((View) mostCurrent._img_add.getObject(), (int) (mostCurrent._pnl_left_menu.getWidth() * 0.8d), (int) (mostCurrent._pnl_left_menu.getHeight() * 0.03d), (int) (mostCurrent._pnl_left_menu.getWidth() * 0.15d), (int) (mostCurrent._pnl_left_menu.getWidth() * 0.15d));
        mostCurrent._l_add.Initialize(mostCurrent.activityBA, "l_add");
        LabelWrapper labelWrapper = mostCurrent._l_add;
        Gravity gravity2 = Common.Gravity;
        Gravity gravity3 = Common.Gravity;
        labelWrapper.setGravity(21);
        LabelWrapper labelWrapper2 = mostCurrent._l_add;
        Colors colors7 = Common.Colors;
        labelWrapper2.setTextColor(-1);
        mostCurrent._l_add.setTextSize(17.0f);
        mostCurrent._l_add.setTypeface(mostCurrent._typ_f.getObject());
        mostCurrent._l_add.setTag(0);
        mostCurrent._l_add.setText("  تنظیمات");
        mostCurrent._pnl_left_menu.AddView((View) mostCurrent._l_add.getObject(), (int) (mostCurrent._pnl_left_menu.getWidth() * 0.005d), (int) (mostCurrent._pnl_left_menu.getHeight() * 0.03d), (int) (mostCurrent._pnl_left_menu.getWidth() * 0.77d), (int) (mostCurrent._pnl_left_menu.getHeight() * 0.07d));
        mostCurrent._img_del.Initialize(mostCurrent.activityBA, "img_add");
        mostCurrent._img_del.setTag(1);
        ImageViewWrapper imageViewWrapper3 = mostCurrent._img_del;
        Gravity gravity4 = Common.Gravity;
        imageViewWrapper3.setGravity(119);
        ImageViewWrapper imageViewWrapper4 = mostCurrent._img_del;
        File file22 = Common.File;
        imageViewWrapper4.SetBackgroundImage(Common.LoadBitmap(File.getDirAssets(), "ras_delete.png").getObject());
        mostCurrent._pnl_left_menu.AddView((View) mostCurrent._img_del.getObject(), (int) (mostCurrent._pnl_left_menu.getWidth() * 0.8d), (int) ((2.0d * mostCurrent._pnl_left_menu.getHeight() * 0.03d) + (mostCurrent._pnl_left_menu.getHeight() * 0.075d)), (int) (mostCurrent._pnl_left_menu.getWidth() * 0.15d), (int) (mostCurrent._pnl_left_menu.getWidth() * 0.15d));
        mostCurrent._l_del.Initialize(mostCurrent.activityBA, "l_add");
        LabelWrapper labelWrapper3 = mostCurrent._l_del;
        Gravity gravity5 = Common.Gravity;
        Gravity gravity6 = Common.Gravity;
        labelWrapper3.setGravity(21);
        LabelWrapper labelWrapper4 = mostCurrent._l_del;
        Colors colors8 = Common.Colors;
        labelWrapper4.setTextColor(-1);
        mostCurrent._l_del.setTextSize(17.0f);
        mostCurrent._l_del.setTypeface(mostCurrent._typ_f.getObject());
        mostCurrent._l_del.setTag(1);
        mostCurrent._l_del.setText("  دیگر برنامه ها");
        mostCurrent._pnl_left_menu.AddView((View) mostCurrent._l_del.getObject(), (int) (mostCurrent._pnl_left_menu.getWidth() * 0.005d), (int) ((2.0d * mostCurrent._pnl_left_menu.getHeight() * 0.03d) + (mostCurrent._pnl_left_menu.getHeight() * 0.075d)), (int) (mostCurrent._pnl_left_menu.getWidth() * 0.77d), (int) (mostCurrent._pnl_left_menu.getHeight() * 0.07d));
        mostCurrent._img_buy.Initialize(mostCurrent.activityBA, "img_add");
        mostCurrent._img_buy.setTag(2);
        ImageViewWrapper imageViewWrapper5 = mostCurrent._img_buy;
        Gravity gravity7 = Common.Gravity;
        imageViewWrapper5.setGravity(119);
        ImageViewWrapper imageViewWrapper6 = mostCurrent._img_buy;
        File file23 = Common.File;
        imageViewWrapper6.SetBackgroundImage(Common.LoadBitmap(File.getDirAssets(), "kharid.png").getObject());
        mostCurrent._pnl_left_menu.AddView((View) mostCurrent._img_buy.getObject(), (int) (mostCurrent._pnl_left_menu.getWidth() * 0.8d), (int) ((3.0d * mostCurrent._pnl_left_menu.getHeight() * 0.03d) + (2.0d * mostCurrent._pnl_left_menu.getHeight() * 0.075d)), (int) (mostCurrent._pnl_left_menu.getWidth() * 0.15d), (int) (mostCurrent._pnl_left_menu.getWidth() * 0.15d));
        mostCurrent._l_buy.Initialize(mostCurrent.activityBA, "l_add");
        LabelWrapper labelWrapper5 = mostCurrent._l_buy;
        Gravity gravity8 = Common.Gravity;
        Gravity gravity9 = Common.Gravity;
        labelWrapper5.setGravity(21);
        LabelWrapper labelWrapper6 = mostCurrent._l_buy;
        Colors colors9 = Common.Colors;
        labelWrapper6.setTextColor(-1);
        mostCurrent._l_buy.setTextSize(17.0f);
        mostCurrent._l_buy.setTypeface(mostCurrent._typ_f.getObject());
        mostCurrent._l_buy.setTag(2);
        mostCurrent._l_buy.setText("  ثبت نظر");
        mostCurrent._pnl_left_menu.AddView((View) mostCurrent._l_buy.getObject(), (int) (mostCurrent._pnl_left_menu.getWidth() * 0.005d), (int) ((3.0d * mostCurrent._pnl_left_menu.getHeight() * 0.03d) + (2.0d * mostCurrent._pnl_left_menu.getHeight() * 0.075d)), (int) (mostCurrent._pnl_left_menu.getWidth() * 0.77d), (int) (mostCurrent._pnl_left_menu.getHeight() * 0.07d));
        mostCurrent._img_setting.Initialize(mostCurrent.activityBA, "img_add");
        mostCurrent._img_setting.setTag(3);
        ImageViewWrapper imageViewWrapper7 = mostCurrent._img_setting;
        Gravity gravity10 = Common.Gravity;
        imageViewWrapper7.setGravity(119);
        ImageViewWrapper imageViewWrapper8 = mostCurrent._img_setting;
        File file24 = Common.File;
        imageViewWrapper8.SetBackgroundImage(Common.LoadBitmap(File.getDirAssets(), "setting.png").getObject());
        mostCurrent._pnl_left_menu.AddView((View) mostCurrent._img_setting.getObject(), (int) (mostCurrent._pnl_left_menu.getWidth() * 0.8d), (int) ((4.0d * mostCurrent._pnl_left_menu.getHeight() * 0.03d) + (3.0d * mostCurrent._pnl_left_menu.getHeight() * 0.075d)), (int) (mostCurrent._pnl_left_menu.getWidth() * 0.15d), (int) (mostCurrent._pnl_left_menu.getWidth() * 0.15d));
        mostCurrent._l_setting.Initialize(mostCurrent.activityBA, "l_add");
        LabelWrapper labelWrapper7 = mostCurrent._l_setting;
        Gravity gravity11 = Common.Gravity;
        Gravity gravity12 = Common.Gravity;
        labelWrapper7.setGravity(21);
        LabelWrapper labelWrapper8 = mostCurrent._l_setting;
        Colors colors10 = Common.Colors;
        labelWrapper8.setTextColor(-1);
        mostCurrent._l_setting.setTextSize(17.0f);
        mostCurrent._l_setting.setTypeface(mostCurrent._typ_f.getObject());
        mostCurrent._l_setting.setTag(3);
        mostCurrent._l_setting.setText("  منابع");
        mostCurrent._pnl_left_menu.AddView((View) mostCurrent._l_setting.getObject(), (int) (mostCurrent._pnl_left_menu.getWidth() * 0.005d), (int) ((4.0d * mostCurrent._pnl_left_menu.getHeight() * 0.03d) + (3.0d * mostCurrent._pnl_left_menu.getHeight() * 0.075d)), (int) (mostCurrent._pnl_left_menu.getWidth() * 0.77d), (int) (mostCurrent._pnl_left_menu.getHeight() * 0.07d));
        mostCurrent._img_nazar.Initialize(mostCurrent.activityBA, "img_add");
        mostCurrent._img_nazar.setTag(4);
        ImageViewWrapper imageViewWrapper9 = mostCurrent._img_nazar;
        Gravity gravity13 = Common.Gravity;
        imageViewWrapper9.setGravity(119);
        ImageViewWrapper imageViewWrapper10 = mostCurrent._img_nazar;
        File file25 = Common.File;
        imageViewWrapper10.SetBackgroundImage(Common.LoadBitmap(File.getDirAssets(), "nazar.png").getObject());
        mostCurrent._pnl_left_menu.AddView((View) mostCurrent._img_nazar.getObject(), (int) (mostCurrent._pnl_left_menu.getWidth() * 0.8d), (int) ((5.0d * mostCurrent._pnl_left_menu.getHeight() * 0.03d) + (4.0d * mostCurrent._pnl_left_menu.getHeight() * 0.075d)), (int) (mostCurrent._pnl_left_menu.getWidth() * 0.15d), (int) (mostCurrent._pnl_left_menu.getWidth() * 0.15d));
        mostCurrent._l_nazar.Initialize(mostCurrent.activityBA, "l_add");
        LabelWrapper labelWrapper9 = mostCurrent._l_nazar;
        Gravity gravity14 = Common.Gravity;
        Gravity gravity15 = Common.Gravity;
        labelWrapper9.setGravity(21);
        LabelWrapper labelWrapper10 = mostCurrent._l_nazar;
        Colors colors11 = Common.Colors;
        labelWrapper10.setTextColor(-1);
        mostCurrent._l_nazar.setTextSize(17.0f);
        mostCurrent._l_nazar.setTypeface(mostCurrent._typ_f.getObject());
        mostCurrent._l_nazar.setTag(4);
        mostCurrent._l_nazar.setText("  درباره برنامه");
        mostCurrent._pnl_left_menu.AddView((View) mostCurrent._l_nazar.getObject(), (int) (mostCurrent._pnl_left_menu.getWidth() * 0.005d), (int) ((5.0d * mostCurrent._pnl_left_menu.getHeight() * 0.03d) + (4.0d * mostCurrent._pnl_left_menu.getHeight() * 0.075d)), (int) (mostCurrent._pnl_left_menu.getWidth() * 0.77d), (int) (mostCurrent._pnl_left_menu.getHeight() * 0.07d));
        mostCurrent._img_other.Initialize(mostCurrent.activityBA, "img_add");
        mostCurrent._img_other.setTag(5);
        ImageViewWrapper imageViewWrapper11 = mostCurrent._img_other;
        Gravity gravity16 = Common.Gravity;
        imageViewWrapper11.setGravity(119);
        ImageViewWrapper imageViewWrapper12 = mostCurrent._img_other;
        File file26 = Common.File;
        imageViewWrapper12.SetBackgroundImage(Common.LoadBitmap(File.getDirAssets(), "other.png").getObject());
        mostCurrent._pnl_left_menu.AddView((View) mostCurrent._img_other.getObject(), (int) (mostCurrent._pnl_left_menu.getWidth() * 0.8d), (int) ((6.0d * mostCurrent._pnl_left_menu.getHeight() * 0.03d) + (5.0d * mostCurrent._pnl_left_menu.getHeight() * 0.075d)), (int) (mostCurrent._pnl_left_menu.getWidth() * 0.15d), (int) (mostCurrent._pnl_left_menu.getWidth() * 0.15d));
        mostCurrent._l_other.Initialize(mostCurrent.activityBA, "l_add");
        LabelWrapper labelWrapper11 = mostCurrent._l_other;
        Gravity gravity17 = Common.Gravity;
        Gravity gravity18 = Common.Gravity;
        labelWrapper11.setGravity(21);
        LabelWrapper labelWrapper12 = mostCurrent._l_other;
        Colors colors12 = Common.Colors;
        labelWrapper12.setTextColor(-1);
        mostCurrent._l_other.setTextSize(17.0f);
        mostCurrent._l_other.setTypeface(mostCurrent._typ_f.getObject());
        mostCurrent._l_other.setTag(5);
        mostCurrent._l_other.setText("  معرفی به دوستان");
        mostCurrent._pnl_left_menu.AddView((View) mostCurrent._l_other.getObject(), (int) (mostCurrent._pnl_left_menu.getWidth() * 0.005d), (int) ((6.0d * mostCurrent._pnl_left_menu.getHeight() * 0.03d) + (5.0d * mostCurrent._pnl_left_menu.getHeight() * 0.075d)), (int) (mostCurrent._pnl_left_menu.getWidth() * 0.77d), (int) (mostCurrent._pnl_left_menu.getHeight() * 0.07d));
        mostCurrent._img_info.Initialize(mostCurrent.activityBA, "img_add");
        mostCurrent._img_info.setTag(6);
        ImageViewWrapper imageViewWrapper13 = mostCurrent._img_info;
        Gravity gravity19 = Common.Gravity;
        imageViewWrapper13.setGravity(119);
        ImageViewWrapper imageViewWrapper14 = mostCurrent._img_info;
        File file27 = Common.File;
        imageViewWrapper14.SetBackgroundImage(Common.LoadBitmap(File.getDirAssets(), "info.png").getObject());
        mostCurrent._pnl_left_menu.AddView((View) mostCurrent._img_info.getObject(), (int) (mostCurrent._pnl_left_menu.getWidth() * 0.8d), (int) ((7.0d * mostCurrent._pnl_left_menu.getHeight() * 0.03d) + (6.0d * mostCurrent._pnl_left_menu.getHeight() * 0.075d)), (int) (mostCurrent._pnl_left_menu.getWidth() * 0.15d), (int) (mostCurrent._pnl_left_menu.getWidth() * 0.15d));
        mostCurrent._l_info.Initialize(mostCurrent.activityBA, "l_add");
        LabelWrapper labelWrapper13 = mostCurrent._l_info;
        Gravity gravity20 = Common.Gravity;
        Gravity gravity21 = Common.Gravity;
        labelWrapper13.setGravity(21);
        LabelWrapper labelWrapper14 = mostCurrent._l_info;
        Colors colors13 = Common.Colors;
        labelWrapper14.setTextColor(-1);
        mostCurrent._l_info.setTextSize(17.0f);
        mostCurrent._l_info.setTypeface(mostCurrent._typ_f.getObject());
        mostCurrent._l_info.setTag(6);
        mostCurrent._l_info.setText("  خروج");
        mostCurrent._pnl_left_menu.AddView((View) mostCurrent._l_info.getObject(), (int) (mostCurrent._pnl_left_menu.getWidth() * 0.005d), (int) ((7.0d * mostCurrent._pnl_left_menu.getHeight() * 0.03d) + (6.0d * mostCurrent._pnl_left_menu.getHeight() * 0.075d)), (int) (mostCurrent._pnl_left_menu.getWidth() * 0.77d), (int) (mostCurrent._pnl_left_menu.getHeight() * 0.07d));
        mostCurrent._edt_search.Initialize(mostCurrent.activityBA, "edt_search");
        EditTextWrapper editTextWrapper = mostCurrent._edt_search;
        Colors colors14 = Common.Colors;
        editTextWrapper.setTextColor(-16777216);
        mostCurrent._edt_search.setHint("جستجو");
        mostCurrent._edt_search.setTextSize(15.0f);
        mostCurrent._edt_search.setSingleLine(true);
        _vvvvvvvvvvvvv6((ConcreteViewWrapper) AbsObjectWrapper.ConvertToWrapper(new ConcreteViewWrapper(), (View) mostCurrent._edt_search.getObject()), "edt_search");
        mostCurrent._panel1.AddView((View) mostCurrent._edt_search.getObject(), (int) ((mostCurrent._panel1.getWidth() * 0.09d) + (mostCurrent._panel1.getHeight() * 0.09d * 3.0d)), mostCurrent._button4.getTop(), (int) (mostCurrent._panel1.getWidth() - (mostCurrent._button4.getWidth() + ((mostCurrent._panel1.getWidth() * 0.09d) + ((mostCurrent._panel1.getHeight() * 0.09d) * 3.0d)))), (int) (mostCurrent._panel1.getHeight() * 0.5d));
        mostCurrent._edt_search.setVisible(false);
        CanvasWrapper.BitmapWrapper bitmapWrapper = mostCurrent._bitm_shakhs;
        File file28 = Common.File;
        bitmapWrapper.Initialize(File.getDirAssets(), "shakhs.png");
        CanvasWrapper.BitmapWrapper bitmapWrapper2 = mostCurrent._bitm_gardesh;
        File file29 = Common.File;
        bitmapWrapper2.Initialize(File.getDirAssets(), "gardesh.png");
        mostCurrent._vvvvvvvvvvvvv7.Initialize(mostCurrent.activityBA);
        int i5 = 0;
        while (true) {
            int i6 = i5;
            if (i6 <= 2) {
                new PanelWrapper();
                switch (i6) {
                    case 0:
                        mostCurrent._vvvvvvvvvvvvv7.AddPage((View) _create_page(i6).getObject(), "l فهرست مطالب l");
                        _create_list(i6, 0);
                        break;
                    case 1:
                        mostCurrent._vvvvvvvvvvvvv7.AddPage((View) _create_page(i6).getObject(), "l علاقه مندیها l");
                        _create_list(i6, 0);
                        break;
                }
                i5 = i6 + 0 + 1;
            } else {
                mostCurrent._vvvvvvvvvvvvv0.Initialize(mostCurrent.activityBA, mostCurrent._vvvvvvvvvvvvv7, "Pager");
                mostCurrent._vvvvvvvvvvvvvv1.Initialize(mostCurrent.activityBA, mostCurrent._vvvvvvvvvvvvv0);
                mostCurrent._vvvvvvvvvvvvvv1.setTextSize(_vvv3);
                if (mostCurrent._vvvvvvvvvvvvvv1.getTextSize() > 20.0f) {
                    mostCurrent._vvvvvvvvvvvvvv1.setTabPaddingTop(Common.DipToCurrent(1));
                }
                if (mostCurrent._vvvvvvvvvvvvvv1.getTextSize() < 16.0f) {
                    mostCurrent._vvvvvvvvvvvvvv1.setTabPaddingTop(Common.DipToCurrent(10));
                } else {
                    mostCurrent._vvvvvvvvvvvvvv1.setTabPaddingTop(Common.DipToCurrent(5));
                }
                mostCurrent._vvvvvvvvvvvvvv1.setLineHeight(Common.DipToCurrent(5));
                ViewPagerTabsWrapper viewPagerTabsWrapper = mostCurrent._vvvvvvvvvvvvvv1;
                Colors colors15 = Common.Colors;
                viewPagerTabsWrapper.setColor(Colors.RGB(0, 99, ParseException.DUPLICATE_VALUE));
                ViewPagerTabsWrapper viewPagerTabsWrapper2 = mostCurrent._vvvvvvvvvvvvvv1;
                Colors colors16 = Common.Colors;
                viewPagerTabsWrapper2.setTextColor(-1);
                ViewPagerTabsWrapper viewPagerTabsWrapper3 = mostCurrent._vvvvvvvvvvvvvv1;
                Colors colors17 = Common.Colors;
                viewPagerTabsWrapper3.setTextColorCenter(Colors.RGB(236, MotionEventCompat.ACTION_MASK, 191));
                ViewPagerTabsWrapper viewPagerTabsWrapper4 = mostCurrent._vvvvvvvvvvvvvv1;
                Colors colors18 = Common.Colors;
                viewPagerTabsWrapper4.setLineColorCenter(Colors.RGB(236, MotionEventCompat.ACTION_MASK, 191));
                _top_r_all = false;
                _top_r_bed = false;
                _top_r_bes = false;
                _top_r_bi = false;
                _top_r_fav = false;
                _but_r = false;
                mostCurrent._main_panel.AddView((View) mostCurrent._vvvvvvvvvvvvvv1.getObject(), 0, 0, _fill_parent, Common.DipToCurrent(40));
                mostCurrent._vvvvvvvvvvvvv5._vvvv0().AddView((View) mostCurrent._vvvvvvvvvvvvv0.getObject(), 0, 0, mostCurrent._vvvvvvvvvvvvv5._vvvv0().getWidth(), mostCurrent._vvvvvvvvvvvvv5._vvvv0().getHeight() - _wrap_content);
                mostCurrent._vvvvvvvvvvvvv5._vvvvvv2().setTop(mostCurrent._vvvvvvvvvvvvvv1.getHeight());
                mostCurrent._vvvvvvvvvvvvvv2.Initialize(mostCurrent.activityBA, "");
                mostCurrent._vvvvvvvvvvvvvv2.setBackground((Drawable) _vvvvvvvvvvvvvv3("left_shadow"));
                ImageViewWrapper imageViewWrapper15 = mostCurrent._vvvvvvvvvvvvvv2;
                Gravity gravity22 = Common.Gravity;
                imageViewWrapper15.setGravity(17);
                mostCurrent._vvvvvvvvvvvvv5._vvvvvv2().AddView((View) mostCurrent._vvvvvvvvvvvvvv2.getObject(), 0, 0, Common.DipToCurrent(20), -1);
                mostCurrent._vvvvvvvvvvvvv5._vvvvv1(true, Common.DipToCurrent(100), (byte) 1);
                _vvv5 = 0;
                float fPerXToCurrent = (((float) (((Common.PerXToCurrent(100.0f, mostCurrent.activityBA) + Common.PerYToCurrent(100.0f, mostCurrent.activityBA)) / (Common.DipToCurrent(320) + Common.DipToCurrent(430))) - 1.0d)) * 0.3f) + 1.0f;
                Reflection reflection = new Reflection();
                reflection.RunStaticMethod("ir.adad.AdadB4APlugin", "createAdView", new Object[]{reflection.GetActivity(processBA), "bottom", "center"}, new String[]{"android.app.Activity", "java.lang.String", "java.lang.String"});
                return "";
            }
        }
    }

    public static boolean _activity_keypress(int i) throws Exception {
        KeyCodes keyCodes = Common.KeyCodes;
        if (i == 4) {
            int iMsgbox2 = Common.Msgbox2("دوست عزیز لطفا برای حمایت و کمک به تیم ما برای تولید برنامه های بهتر ، انتقادات و پیشنهادات خود را همراه با ثبت امتیاز با ما در میان بگذارید،در ضمن این ثبت نظر برای شما هیچ هزینه ای نداشته و صرفا به بهبود کار ما کمک خواهد کرد . با تشکر آسیا پردازه", "قبل از خروج به برنامه امتیاز می دهید؟", "بله،ثبت امتیاز", "", "خیر،خروج", (Bitmap) Common.Null, mostCurrent.activityBA);
            DialogResponse dialogResponse = Common.DialogResponse;
            if (iMsgbox2 == -1) {
                _sabt_nazar();
            } else {
                DialogResponse dialogResponse2 = Common.DialogResponse;
                if (iMsgbox2 == -2) {
                    File file = Common.File;
                    File file2 = Common.File;
                    if (!File.Exists(File.getDirInternal(), "push_str_0")) {
                        _vvvvvvvvvvvvvv4(_push_str_0, "logo1", "برنامه های کاربردی و رایگان", "دانلود دیگر برنامه های رایگان ما از کافه بازار");
                        File file3 = Common.File;
                        File file4 = Common.File;
                        File.WriteString(File.getDirInternal(), "push_str_0", BA.ObjectToString(true));
                    }
                    mostCurrent._activity.Finish();
                    Common.ExitApplication();
                }
            }
            return true;
        }
        return false;
    }

    public static String _activity_pause(boolean z) throws Exception {
        return "";
    }

    public static String _activity_resume() throws Exception {
        _vvv5 = 0;
        return "";
    }

    public static String _btn_gardesh_click() throws Exception {
        ButtonWrapper buttonWrapper = new ButtonWrapper();
        buttonWrapper.setObject((Button) Common.Sender(mostCurrent.activityBA));
        switch (_page_number) {
            case 0:
                if (((int) Double.parseDouble(_vvv1.ExecQuerySingleResult2("SELECT count(*) FROM Favor where Srl_Content=?", new String[]{BA.ObjectToString(buttonWrapper.getTag())}))) == 0) {
                    _vvv1.ExecNonQuery2("insert into Favor(Srl_Content) values(?) ", Common.ArrayToList(new Object[]{buttonWrapper.getTag()}));
                    Common.ToastMessageShow("این مطلب در لیست علاقه مندی ها قرار گرفت", false);
                } else {
                    Common.ToastMessageShow("این مطلب قبلا در لیست علاقه مندی ها قرار گرفته است", false);
                }
                _create_list(1, 0);
                break;
            case 1:
                _vvv1.ExecNonQuery2("delete from favor where srl_content=?", Common.ArrayToList(new String[]{BA.ObjectToString(buttonWrapper.getTag())}));
                Common.ToastMessageShow("این مطلب از لیست علاقه مندیها حذف شد", false);
                _create_list(1, 0);
                break;
        }
        return "";
    }

    public static String _btn_shakhs_click() throws Exception {
        ButtonWrapper buttonWrapper = new ButtonWrapper();
        SQL.CursorWrapper cursorWrapper = new SQL.CursorWrapper();
        buttonWrapper.setObject((Button) Common.Sender(mostCurrent.activityBA));
        cursorWrapper.setObject(_vvv1.ExecQuery2("SELECT * FROM content where srl_content=?", new String[]{BA.ObjectToString(buttonWrapper.getTag())}));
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

    public static String _button1_click() throws Exception {
        _sabt_nazar();
        return "";
    }

    public static String _button3_click() throws Exception {
        if (mostCurrent._vvvvvvvvvvvvv5._vvvvv4()) {
            mostCurrent._vvvvvvvvvvvvv5._vvvv7();
            return "";
        }
        mostCurrent._vvvvvvvvvvvvv5._vvvvv6();
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String _button4_click() throws Exception {
        if (!mostCurrent._edt_search.getVisible()) {
            mostCurrent._edt_search.setText("");
            mostCurrent._edt_search.setVisible(true);
            mostCurrent._vvvvvvvvvvvvvv5.Initialize("IME");
            mostCurrent._vvvvvvvvvvvvvv5.AddHandleActionEvent((EditText) mostCurrent._edt_search.getObject(), mostCurrent.activityBA);
            _vvvvvvvvvvvvvv6(mostCurrent._edt_search);
            mostCurrent._vvvvvvvvvvvvvv5.ShowKeyboard((View) mostCurrent._edt_search.getObject());
            return "";
        }
        mostCurrent._edt_search.setVisible(false);
        mostCurrent._edt_search.setText("");
        int currentPage = mostCurrent._vvvvvvvvvvvvv0.getCurrentPage();
        switch (currentPage) {
            case 0:
                _create_list(currentPage, 0);
                _is_search_all = 0;
                main mainVar = mostCurrent;
                _s_search_all = mostCurrent._edt_search.getText();
                break;
            case 1:
                _create_list(currentPage, 0);
                _is_search_favor = 0;
                main mainVar2 = mostCurrent;
                _s_search_favor = mostCurrent._edt_search.getText();
                break;
        }
        mostCurrent._vvvvvvvvvvvvvv5.HideKeyboard(mostCurrent.activityBA);
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String _create_list(int i, int i2) throws Exception {
        String str;
        int i3 = 0;
        PanelWrapper panelWrapper = new PanelWrapper();
        Arrays.fill(new String[5], "");
        if (i2 != 1) {
            str = "";
        } else {
            str = "%" + mostCurrent._edt_search.getText() + "%";
        }
        panelWrapper.setObject((ViewGroup) mostCurrent._vvvvvvvvvvvvv7.GetPageObject(i));
        panelWrapper.RemoveAllViews();
        SQL.CursorWrapper cursorWrapper = new SQL.CursorWrapper();
        switch (i) {
            case 0:
                mostCurrent._scvtext._initialize(mostCurrent.activityBA, getObject(), "scvText");
                panelWrapper.AddView((View) mostCurrent._scvtext._vvvvvvvvvv0().getObject(), 0, Common.DipToCurrent(40), mostCurrent._vvvvvvvvvvvvv5._vvvv0().getWidth(), mostCurrent._vvvvvvvvvvvvv5._vvvv0().getHeight() - Common.DipToCurrent(40));
                if (i2 == 0) {
                    cursorWrapper.setObject(_vvv1.ExecQuery("SELECT * FROM content"));
                } else {
                    cursorWrapper.setObject(_vvv1.ExecQuery("SELECT *  FROM content where title like \"" + str + Common.QUOTE + " order by srl_content "));
                }
                _count_row_all = cursorWrapper.getRowCount();
                break;
            case 1:
                mostCurrent._scvtext_fav._initialize(mostCurrent.activityBA, getObject(), "scvtext_fav");
                panelWrapper.AddView((View) mostCurrent._scvtext_fav._vvvvvvvvvv0().getObject(), 0, Common.DipToCurrent(40), mostCurrent._vvvvvvvvvvvvv5._vvvv0().getWidth(), mostCurrent._vvvvvvvvvvvvv5._vvvv0().getHeight() - Common.DipToCurrent(40));
                if (i2 == 0) {
                    cursorWrapper.setObject(_vvv1.ExecQuery("SELECT * FROM favor,content where content.srl_content=favor.srl_content"));
                } else {
                    cursorWrapper.setObject(_vvv1.ExecQuery("SELECT *  FROM favor,content where content.srl_content=favor.srl_content and content.title like \"" + str + Common.QUOTE + " order by srl_content "));
                }
                _count_row_fav = cursorWrapper.getRowCount();
                break;
        }
        switch (i) {
            case 0:
                mostCurrent._lst_all.Initialize();
                int i4 = _count_row_all - 1;
                for (int i5 = 0; i5 <= i4; i5 = i5 + 0 + 1) {
                    cursorWrapper.setPosition(i5);
                    _rec _recVar = new _rec();
                    _recVar.Initialize();
                    _recVar.tag = i5;
                    _recVar.code = cursorWrapper.GetInt("srl_content");
                    _recVar.name = cursorWrapper.GetString("title");
                    _recVar.is_fav = 0;
                    mostCurrent._lst_all.Add(_recVar);
                }
                break;
            case 1:
                mostCurrent._lst_fav.Initialize();
                int i6 = _count_row_fav - 1;
                for (int i7 = 0; i7 <= i6; i7 = i7 + 0 + 1) {
                    cursorWrapper.setPosition(i7);
                    _rec _recVar2 = new _rec();
                    _recVar2.Initialize();
                    _recVar2.tag = i7;
                    _recVar2.code = cursorWrapper.GetInt("srl_content");
                    _recVar2.name = cursorWrapper.GetString("title");
                    mostCurrent._lst_fav.Add(_recVar2);
                }
                break;
        }
        cursorWrapper.Close();
        new _rec();
        switch (i) {
            case 0:
                int i8 = _count_row_all - 1;
                while (i3 <= i8) {
                    _create_panel((_rec) mostCurrent._lst_all.Get(i3), i);
                    i3 = i3 + 0 + 1;
                }
                _offset_all = 1;
                break;
            case 1:
                int i9 = _count_row_fav - 1;
                while (i3 <= i9) {
                    _create_panel((_rec) mostCurrent._lst_fav.Get(i3), i);
                    i3 = i3 + 0 + 1;
                }
                _offset_fav = 1;
                break;
        }
        return "";
    }

    public static PanelWrapper _create_page(int i) throws Exception {
        PanelWrapper panelWrapper = new PanelWrapper();
        panelWrapper.Initialize(mostCurrent.activityBA, "");
        panelWrapper.setTag(Integer.valueOf(i));
        return panelWrapper;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String _create_panel(_rec _recVar, int i) throws Exception {
        ButtonWrapper buttonWrapper = new ButtonWrapper();
        ButtonWrapper buttonWrapper2 = new ButtonWrapper();
        mostCurrent._pnl_list.Initialize(mostCurrent.activityBA, "pnl_list");
        buttonWrapper2.Initialize(mostCurrent.activityBA, "btn_gardesh");
        buttonWrapper.Initialize(mostCurrent.activityBA, "btn_shakhs");
        buttonWrapper.SetBackgroundImage(mostCurrent._bitm_shakhs.getObject());
        Gravity gravity = Common.Gravity;
        buttonWrapper.setGravity(119);
        buttonWrapper.setTag(Integer.valueOf(_recVar.code));
        buttonWrapper2.SetBackgroundImage(mostCurrent._bitm_gardesh.getObject());
        Gravity gravity2 = Common.Gravity;
        buttonWrapper2.setGravity(119);
        buttonWrapper2.setTag(Integer.valueOf(_recVar.code));
        switch (i) {
            case 0:
                mostCurrent._scvtext._vvvvvvvvvv6(mostCurrent._pnl_list, Common.DipToCurrent(85), "");
                break;
            case 1:
                mostCurrent._scvtext_fav._vvvvvvvvvv6(mostCurrent._pnl_list, Common.DipToCurrent(85), "");
                break;
        }
        mostCurrent._pnl_list.setTag(Integer.valueOf(_recVar.code));
        _vvvvvvvvvvvvv6((ConcreteViewWrapper) AbsObjectWrapper.ConvertToWrapper(new ConcreteViewWrapper(), (View) mostCurrent._pnl_list.getObject()), "bg_pnl");
        mostCurrent._pnl_list.AddView((View) buttonWrapper2.getObject(), (int) (mostCurrent._pnl_list.getWidth() * 0.002d), (int) (mostCurrent._pnl_list.getHeight() * 0.56d), Common.DipToCurrent(35), Common.DipToCurrent(35));
        mostCurrent._pnl_list.AddView((View) buttonWrapper.getObject(), (int) (mostCurrent._pnl_list.getHeight() * 0.43d), (int) (mostCurrent._pnl_list.getHeight() * 0.56d), Common.DipToCurrent(35), Common.DipToCurrent(35));
        PanelWrapper panelWrapper = mostCurrent._pnl_list;
        Colors colors = Common.Colors;
        panelWrapper.setColor(Colors.RGB(246, 246, 246));
        mostCurrent._lbl_shakhs.Initialize(mostCurrent.activityBA, "lbl_shakhs");
        LabelWrapper labelWrapper = mostCurrent._lbl_shakhs;
        Gravity gravity3 = Common.Gravity;
        Gravity gravity4 = Common.Gravity;
        labelWrapper.setGravity(53);
        mostCurrent._lbl_shakhs.setTextSize(_vvv3);
        LabelWrapper labelWrapper2 = mostCurrent._lbl_shakhs;
        Colors colors2 = Common.Colors;
        labelWrapper2.setColor(0);
        mostCurrent._lbl_shakhs.setTypeface(_select_f.getObject());
        mostCurrent._lbl_shakhs.setText(_recVar.name);
        LabelWrapper labelWrapper3 = mostCurrent._lbl_shakhs;
        Colors colors3 = Common.Colors;
        labelWrapper3.setTextColor(Colors.RGB(_color_r, _color_g, _color_b));
        mostCurrent._pnl_list.AddView((View) mostCurrent._lbl_shakhs.getObject(), (int) (mostCurrent._pnl_list.getWidth() * 0.1d), (int) (mostCurrent._pnl_list.getHeight() * 0.04d), (int) (mostCurrent._pnl_list.getWidth() * 0.87d), (int) (mostCurrent._pnl_list.getHeight() * 0.8d));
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

    public static String _exit_0() throws Exception {
        KeyCodes keyCodes = Common.KeyCodes;
        _activity_keypress(4);
        return "";
    }

    public static String _vvvvvvvvvvvvvv6(EditTextWrapper editTextWrapper) throws Exception {
        Reflection reflection = new Reflection();
        reflection.Target = editTextWrapper.getObject();
        reflection.RunMethod2("setImeOptions", BA.NumberToString(3), "java.lang.int");
        return "";
    }

    public static String _get_packagename() throws Exception {
        Reflection reflection = new Reflection();
        _vvv0 = "";
        _vvv0 = BA.ObjectToString(reflection.GetStaticField("anywheresoftware.b4a.BA", "packageName"));
        return _vvv0;
    }

    public static String _globals() throws Exception {
        mostCurrent._lbl_shakhs = new LabelWrapper();
        mostCurrent._vvvvvvvvvvvvv5 = new clsslidingsidebar();
        mostCurrent._vvvvvvvvvvvvvv7 = new ListViewWrapper();
        mostCurrent._vvvvvvvvvvvvvv0 = new LabelWrapper();
        mostCurrent._vvvvvvvvvvvvvv2 = new ImageViewWrapper();
        mostCurrent._vvvvvvvvvvvvvvv1 = new ButtonWrapper();
        mostCurrent._vvvvvvvvvvvvvvv2 = new ButtonWrapper();
        mostCurrent._vvvvvvvvvvvvvvv3 = new ButtonWrapper();
        mostCurrent._vvvvvvvvvvvvvvv4 = new ButtonWrapper();
        mostCurrent._vvvvvvvvvvvvvvv5 = new ButtonWrapper();
        mostCurrent._vvvvvvvvvvvvvvv6 = new ButtonWrapper();
        mostCurrent._main_panel = new PanelWrapper();
        _page_number = 0;
        mostCurrent._vvvvvvvvvvvvvvv7 = new ListViewWrapper();
        mostCurrent._label1 = new LabelWrapper();
        mostCurrent._button1 = new ButtonWrapper();
        mostCurrent._vvvvvvvvvvvvv0 = new ViewPagerWrapper();
        _srl_menu1 = 0;
        mostCurrent._vvvvvvvvvvvvvvv0 = new ButtonWrapper();
        mostCurrent._label2 = new LabelWrapper();
        mostCurrent._label4 = new LabelWrapper();
        mostCurrent._imageview3 = new ImageViewWrapper();
        mostCurrent._pnl_list = new PanelWrapper();
        mostCurrent._vvvvvvvvvvvvv7 = new PageContainerAdapter();
        mostCurrent._vvvvvvvvvvvvvv1 = new ViewPagerTabsWrapper();
        _top_list = 0;
        _top_list = Common.DipToCurrent(4);
        mostCurrent._pnl_header = new PanelWrapper();
        mostCurrent._btn_menu_left = new ButtonWrapper();
        mostCurrent._btn_menu_right = new ButtonWrapper();
        mostCurrent._btn_search = new ButtonWrapper();
        mostCurrent._img_logo = new ImageViewWrapper();
        mostCurrent._edt_search = new EditTextWrapper();
        mostCurrent._vvvvvvvvvvvvvv5 = new IME();
        mostCurrent._scvtext = new customlistview();
        mostCurrent._scvtext_bed = new customlistview();
        mostCurrent._scvtext_bes = new customlistview();
        mostCurrent._scvtext_bi = new customlistview();
        mostCurrent._scvtext_fav = new customlistview();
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
        _vvvvvvvvvvvvvvvv1 = 0;
        mostCurrent._vvvvvvvvvvvvvvvv2 = new LabelWrapper();
        mostCurrent._lst_all = new List();
        mostCurrent._lst_bed = new List();
        mostCurrent._lst_bes = new List();
        mostCurrent._lst_bi = new List();
        mostCurrent._lst_fav = new List();
        _vvvvvvvvvvvvvvvv3 = 0L;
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
        mostCurrent._pnl_left_menu = new PanelWrapper();
        mostCurrent._vvvvvvvvvvvvvvvv4 = new PanelWrapper();
        mostCurrent._img_add = new ImageViewWrapper();
        mostCurrent._img_del = new ImageViewWrapper();
        mostCurrent._img_buy = new ImageViewWrapper();
        mostCurrent._img_setting = new ImageViewWrapper();
        mostCurrent._img_nazar = new ImageViewWrapper();
        mostCurrent._img_other = new ImageViewWrapper();
        mostCurrent._img_info = new ImageViewWrapper();
        mostCurrent._img_exit = new ImageViewWrapper();
        mostCurrent._img_tablig = new ImageViewWrapper();
        mostCurrent._l_add = new LabelWrapper();
        mostCurrent._l_del = new LabelWrapper();
        mostCurrent._l_buy = new LabelWrapper();
        mostCurrent._l_setting = new LabelWrapper();
        mostCurrent._l_nazar = new LabelWrapper();
        mostCurrent._l_other = new LabelWrapper();
        mostCurrent._l_info = new LabelWrapper();
        mostCurrent._l_exit = new LabelWrapper();
        mostCurrent._typ_f = new TypefaceWrapper();
        return "";
    }

    public static boolean _ime_handleaction() throws Exception {
        int currentPage = mostCurrent._vvvvvvvvvvvvv0.getCurrentPage();
        switch (currentPage) {
            case 0:
                _create_list(currentPage, 1);
                _is_search_all = 1;
                main mainVar = mostCurrent;
                _s_search_all = mostCurrent._edt_search.getText();
                break;
            case 1:
                _create_list(currentPage, 1);
                _is_search_favor = 1;
                main mainVar2 = mostCurrent;
                _s_search_favor = mostCurrent._edt_search.getText();
                break;
        }
        mostCurrent._vvvvvvvvvvvvvv5.HideKeyboard(mostCurrent.activityBA);
        return true;
    }

    public static String _img_add_click() throws Exception {
        ImageViewWrapper imageViewWrapper = new ImageViewWrapper();
        imageViewWrapper.setObject((ImageView) Common.Sender(mostCurrent.activityBA));
        switch (BA.switchObjectToInt(imageViewWrapper.getTag(), 0, 1, 2, 3, 4, 5, 6)) {
            case 0:
                _setting_0();
                break;
            case 1:
                _delete_push_strs();
                _other_app();
                break;
            case 2:
                _sabt_nazar();
                break;
            case 3:
                _ref_0();
                break;
            case 4:
                _delete_push_strs();
                _info_0();
                break;
            case 5:
                _delete_push_strs();
                _share_freinds();
                break;
            case 6:
                _delete_push_strs();
                _exit_0();
                break;
        }
        return "";
    }

    public static String _info_0() throws Exception {
        Common.StartActivity(mostCurrent.activityBA, "Info");
        return "";
    }

    public static String _l_add_click() throws Exception {
        LabelWrapper labelWrapper = new LabelWrapper();
        labelWrapper.setObject((TextView) Common.Sender(mostCurrent.activityBA));
        switch (BA.switchObjectToInt(labelWrapper.getTag(), 0, 1, 2, 3, 4, 5, 6)) {
            case 0:
                _setting_0();
                break;
            case 1:
                _delete_push_strs();
                _other_app();
                break;
            case 2:
                _sabt_nazar();
                break;
            case 3:
                _ref_0();
                break;
            case 4:
                _delete_push_strs();
                _info_0();
                break;
            case 5:
                _delete_push_strs();
                _share_freinds();
                break;
            case 6:
                _delete_push_strs();
                _exit_0();
                break;
        }
        return "";
    }

    public static Object _vvvvvvvvvvvvvv3(String str) throws Exception {
        Reflection reflection = new Reflection();
        int iObjectToNumber = (int) BA.ObjectToNumber(reflection.GetStaticField(BA.ObjectToString(reflection.GetStaticField("anywheresoftware.b4a.BA", "packageName")) + ".R$drawable", str));
        reflection.Target = reflection.GetContext(processBA);
        reflection.Target = reflection.RunMethod("getResources");
        return reflection.RunMethod2("getDrawable", BA.NumberToString(iObjectToNumber), "java.lang.int");
    }

    public static String _other_app() throws Exception {
        _vvvv2 = new Phone.PhoneIntents();
        BA ba = mostCurrent.activityBA;
        Phone.PhoneIntents phoneIntents = _vvvv2;
        Common.StartActivity(ba, Phone.PhoneIntents.OpenBrowser("bazaar://collection?slug=by_author&aid=asiapardazeh"));
        return "";
    }

    public static String _pager_pagechanged(int i) throws Exception {
        switch (i) {
            case 0:
                _page_number = 0;
                if (_is_search_all == 1) {
                    mostCurrent._edt_search.setVisible(true);
                    EditTextWrapper editTextWrapper = mostCurrent._edt_search;
                    main mainVar = mostCurrent;
                    editTextWrapper.setText(_s_search_all);
                    break;
                } else {
                    mostCurrent._edt_search.setVisible(false);
                    break;
                }
            case 1:
                _page_number = 1;
                if (_is_search_favor == 1) {
                    mostCurrent._edt_search.setVisible(true);
                    EditTextWrapper editTextWrapper2 = mostCurrent._edt_search;
                    main mainVar2 = mostCurrent;
                    editTextWrapper2.setText(_s_search_favor);
                    break;
                } else {
                    mostCurrent._edt_search.setVisible(false);
                    break;
                }
        }
        return "";
    }

    public static String _pnl_list_click() throws Exception {
        PanelWrapper panelWrapper = new PanelWrapper();
        panelWrapper.setObject((ViewGroup) Common.Sender(mostCurrent.activityBA));
        content contentVar = mostCurrent._vvvvvvvvvv1;
        content._v6 = (int) BA.ObjectToNumber(panelWrapper.getTag());
        BA ba = mostCurrent.activityBA;
        content contentVar2 = mostCurrent._vvvvvvvvvv1;
        Common.StartActivity(ba, content.getObject());
        return "";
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
        _vvv6 = 0;
        _vvv7 = false;
        _vvv0 = "";
        _push_str_0 = "";
        _push_str_1 = "";
        _push_str_2 = "";
        _push_str_3 = "";
        _push_str_4 = "";
        _push_str_5 = "";
        _vvvv1 = new NotificationWrapper();
        _vvvv2 = new Phone.PhoneIntents();
        _vvvv3 = new ParseObjectWrapper.ParseWrapper();
        return "";
    }

    public static String _vvvvvvvvvvvvvv4(String str, String str2, String str3, String str4) throws Exception {
        _vvvv1.Initialize();
        _vvvv1.setSound(false);
        _vvvv1.setVibrate(false);
        _vvvv1.setAutoCancel(true);
        _vvvv1.setIcon(str2);
        _vvvv1.setLight(true);
        _vvvv1.setNumber((int) Double.parseDouble("1"));
        NotificationWrapper notificationWrapper = _vvvv1;
        BA ba = processBA;
        Phone.PhoneIntents phoneIntents = _vvvv2;
        notificationWrapper.SetInfo(ba, str3, str4, Phone.PhoneIntents.OpenBrowser(str));
        _vvvv1.setSound(false);
        _vvvv1.setVibrate(false);
        _vvvv1.Notify(1);
        return "";
    }

    public static String _ref_0() throws Exception {
        Common.StartActivity(mostCurrent.activityBA, "reference");
        return "";
    }

    public static String _sabt_nazar() throws Exception {
        IntentWrapper intentWrapper = new IntentWrapper();
        intentWrapper.Initialize(IntentWrapper.ACTION_EDIT, "bazaar://details?id=" + _vvv0);
        Common.StartActivity(mostCurrent.activityBA, intentWrapper.getObject());
        return "";
    }

    public static String _vvvvvvvvvvvvv6(ConcreteViewWrapper concreteViewWrapper, String str) throws Exception {
        Reflection reflection = new Reflection();
        int iObjectToNumber = (int) BA.ObjectToNumber(reflection.GetStaticField(BA.ObjectToString(reflection.GetStaticField("anywheresoftware.b4a.BA", "packageName")) + ".R$drawable", str));
        reflection.Target = reflection.GetContext(processBA);
        reflection.Target = reflection.RunMethod("getResources");
        concreteViewWrapper.setBackground((Drawable) reflection.RunMethod2("getDrawable", BA.NumberToString(iObjectToNumber), "java.lang.int"));
        return "";
    }

    public static String _setting_0() throws Exception {
        Common.StartActivity(mostCurrent.activityBA, "set_font");
        mostCurrent._activity.Finish();
        return "";
    }

    public static String _share_freinds() throws Exception {
        String str = "غذاهای کم ضرر\nhttp://cafebazaar.ir/app/?id=" + _vvv0;
        IntentWrapper intentWrapper = new IntentWrapper();
        intentWrapper.Initialize(IntentWrapper.ACTION_SEND, "");
        intentWrapper.SetType("text/plain");
        intentWrapper.PutExtra("android.intent.extra.TEXT", str);
        intentWrapper.WrapAsIntentChooser("ارسال از طریق:");
        Common.StartActivity(mostCurrent.activityBA, intentWrapper.getObject());
        return "";
    }

    public static String _sidebar_onfullyclosed() throws Exception {
        return "";
    }

    public static String _sidebar_onfullyopen() throws Exception {
        mostCurrent._vvvvvvvvvvvvvv2.setVisible(false);
        return "";
    }

    public static String _sidebar_onmove(boolean z) throws Exception {
        return "";
    }
}
