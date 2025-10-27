package esfand.dessert;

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
import android.widget.EditText;
import android.widget.TextView;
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
import anywheresoftware.b4a.objects.ImageViewWrapper;
import anywheresoftware.b4a.objects.IntentWrapper;
import anywheresoftware.b4a.objects.LabelWrapper;
import anywheresoftware.b4a.objects.PanelWrapper;
import anywheresoftware.b4a.objects.ScrollViewWrapper;
import anywheresoftware.b4a.objects.ServiceHelper;
import anywheresoftware.b4a.objects.StringUtils;
import anywheresoftware.b4a.objects.ViewWrapper;
import anywheresoftware.b4a.objects.drawable.CanvasWrapper;
import anywheresoftware.b4a.objects.drawable.GradientDrawable;
import anywheresoftware.b4a.objects.streams.File;
import anywheresoftware.b4a.phone.Phone;
import anywheresoftware.b4a.sql.SQL;
import de.amberhome.viewpager.PageContainerAdapter;
import de.amberhome.viewpager.VPager;
import flm.b4a.animationplus.AnimationPlusWrapper;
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
    public static int _p_no = 0;
    public static int _top_menu = 0;
    public static int _top_i = 0;
    public static byte[] _vvvvvv5 = null;
    public static int _max_page = 0;
    public static int _min_page = 0;
    public static int _cur_page = 0;
    public static int _max_size = 0;
    public static int _min_size = 0;
    public static int _add_size = 0;
    public static String _txt_for_share = "";
    public static int[] _pnl_a = null;
    public static float _vvvvvvv1 = 0.0f;
    public static float _vvvvvvv2 = 0.0f;
    public static float _vvvvvvv3 = 0.0f;
    public static long _vvvvvvv4 = 0;
    private Boolean onKeySubExist = null;
    private Boolean onKeyUpSubExist = null;
    public Common __c = null;
    public CanvasWrapper.BitmapWrapper _vvvvv6 = null;
    public PanelWrapper _pnl_main = null;
    public PanelWrapper _pnl_header = null;
    public PanelWrapper _pnl_header_line = null;
    public PanelWrapper _pnl_footer = null;
    public ButtonWrapper _btn_menu_header = null;
    public PanelWrapper _pnl_menu_header = null;
    public PanelWrapper _pnl_bg = null;
    public Phone.PhoneWakeState _vvvvv5 = null;
    public AnimationWrapper _vvvvvv4 = null;
    public AnimationPlusWrapper _vvvvv1 = null;
    public LabelWrapper _lbl_header = null;
    public LabelWrapper _lbl_page = null;
    public TypefaceWrapper _select_f = null;
    public ImageViewWrapper _img_sign = null;
    public EditTextWrapper _edt_f = null;
    public IME _vvvvv0 = null;
    public PanelWrapper _pnl_content = null;
    public PanelWrapper _pnl_tele = null;
    public PageContainerAdapter _vvvvvv2 = null;
    public VPager _vvvvvv3 = null;
    public StringUtils _vvvvvv0 = null;
    public File.InputStreamWrapper _vvvvvv6 = null;
    public CanvasWrapper.BitmapWrapper _vvvvvv7 = null;
    public ButtonWrapper _btn_r1 = null;
    public ButtonWrapper _btn_l1 = null;
    public XmlLayoutBuilder _vvvvv3 = null;
    public PanelWrapper _panel1 = null;
    public PanelWrapper _kh_pnl = null;
    public ButtonWrapper _kh_btn = null;
    public PanelWrapper _vvvvvvv5 = null;
    public main _vvv5 = null;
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
            processBA = new BA(getApplicationContext(), null, null, "esfand.dessert", "esfand.dessert.content");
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
            this.activityBA = new BA(this, this.layout, processBA, "esfand.dessert", "esfand.dessert.content");
            processBA.sharedProcessBA.activityBA = new WeakReference<>(this.activityBA);
            ViewWrapper.lastId = 0;
            this._activity = new ActivityWrapper(this.activityBA, "activity");
            Msgbox.isDismissing = false;
            if (BA.isShellModeRuntimeCheck(processBA)) {
                if (isFirst) {
                    processBA.raiseEvent2(null, true, "SHELL", false, new Object[0]);
                }
                processBA.raiseEvent2(null, true, "CREATE", true, "esfand.dessert.content", processBA, this.activityBA, this._activity, Float.valueOf(Common.Density), mostCurrent);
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
        main mainVar = mostCurrent._vvv5;
        switch (BA.switchObjectToInt(Integer.valueOf(main._v7), 2)) {
            case 0:
                main mainVar2 = mostCurrent._vvv5;
                main._v0 = 1;
                if (z) {
                    BA ba = mostCurrent.activityBA;
                    splash splashVar = mostCurrent._vvvv5;
                    Common.StartActivity(ba, splash.getObject());
                    break;
                }
                break;
        }
        mostCurrent._activity.LoadLayout("content", mostCurrent.activityBA);
        _top_menu = 0;
        _add_size = 0;
        Phone.PhoneWakeState phoneWakeState = mostCurrent._vvvvv5;
        BA ba2 = processBA;
        main mainVar3 = mostCurrent._vvv5;
        Phone.PhoneWakeState.KeepAlive(ba2, main._chb_light);
        main mainVar4 = mostCurrent._vvv5;
        SQL sql = main._v5;
        main mainVar5 = mostCurrent._vvv5;
        String strExecQuerySingleResult2 = sql.ExecQuerySingleResult2("select pic_name from texture where srl_texture=?", new String[]{BA.NumberToString(main._srl_texture)});
        main mainVar6 = mostCurrent._vvv5;
        _max_page = (int) Double.parseDouble(main._v5.ExecQuerySingleResult("select max(srl_content) from content "));
        main mainVar7 = mostCurrent._vvv5;
        _min_page = (int) Double.parseDouble(main._v5.ExecQuerySingleResult("select min(srl_content) from content "));
        _cur_page = _p_no - 1;
        CanvasWrapper.BitmapWrapper bitmapWrapper = mostCurrent._vvvvv6;
        File file = Common.File;
        bitmapWrapper.Initialize(File.getDirInternal(), strExecQuerySingleResult2);
        main mainVar8 = mostCurrent._vvv5;
        if (main._chb_rotate) {
            ActivityWrapper activityWrapper = mostCurrent._activity;
            Colors colors = Common.Colors;
            activityWrapper.setColor(-16777216);
        } else {
            mostCurrent._activity.SetBackgroundImage(mostCurrent._vvvvv6.getObject());
        }
        mostCurrent._pnl_header.Initialize(mostCurrent.activityBA, "pnl_header");
        mostCurrent._activity.AddView((View) mostCurrent._pnl_header.getObject(), 0, 0, mostCurrent._activity.getWidth(), (int) (mostCurrent._activity.getHeight() * 0.08d));
        PanelWrapper panelWrapper = mostCurrent._pnl_header;
        Colors colors2 = Common.Colors;
        panelWrapper.setColor(0);
        mostCurrent._btn_menu_header.Initialize(mostCurrent.activityBA, "btn_menu_header");
        mostCurrent._pnl_header.AddView((View) mostCurrent._btn_menu_header.getObject(), (int) (mostCurrent._pnl_header.getWidth() * 0.89d), (int) (mostCurrent._pnl_header.getHeight() * 0.05d), (int) (mostCurrent._pnl_header.getHeight() * 0.8d), (int) (mostCurrent._pnl_header.getHeight() * 0.8d));
        CanvasWrapper.BitmapWrapper bitmapWrapper2 = mostCurrent._vvvvv6;
        File file2 = Common.File;
        bitmapWrapper2.Initialize(File.getDirAssets(), "header_menu1.png");
        mostCurrent._btn_menu_header.SetBackgroundImage(mostCurrent._vvvvv6.getObject());
        GradientDrawable gradientDrawable = new GradientDrawable();
        Colors colors3 = Common.Colors;
        Colors colors4 = Common.Colors;
        gradientDrawable.Initialize((GradientDrawable.Orientation) BA.getEnumFromString(GradientDrawable.Orientation.class, "RIGHT_LEFT"), new int[]{Colors.Gray, Colors.LightGray});
        gradientDrawable.setCornerRadius(Common.DipToCurrent(5));
        mostCurrent._pnl_header_line.Initialize(mostCurrent.activityBA, "pnl_header_line");
        mostCurrent._activity.AddView((View) mostCurrent._pnl_header_line.getObject(), 0, (int) (mostCurrent._activity.getHeight() * 0.08d), mostCurrent._activity.getWidth(), (int) (mostCurrent._activity.getHeight() * 0.005d));
        mostCurrent._pnl_header_line.setBackground(gradientDrawable.getObject());
        mostCurrent._pnl_main.Initialize(mostCurrent.activityBA, "pnl_main");
        mostCurrent._activity.AddView((View) mostCurrent._pnl_main.getObject(), (int) (mostCurrent._activity.getWidth() * 0.01d), (int) (mostCurrent._activity.getHeight() * 0.08d), (int) (mostCurrent._activity.getWidth() * 0.98d), (int) (mostCurrent._activity.getHeight() * 0.84d));
        PanelWrapper panelWrapper2 = mostCurrent._pnl_main;
        Colors colors5 = Common.Colors;
        panelWrapper2.setColor(0);
        mostCurrent._pnl_bg.Initialize(mostCurrent.activityBA, "pnl_bg");
        mostCurrent._activity.AddView((View) mostCurrent._pnl_bg.getObject(), 0, 0, mostCurrent._activity.getWidth(), mostCurrent._activity.getHeight());
        PanelWrapper panelWrapper3 = mostCurrent._pnl_bg;
        Colors colors6 = Common.Colors;
        panelWrapper3.setColor(0);
        mostCurrent._pnl_bg.setVisible(false);
        mostCurrent._pnl_menu_header.Initialize(mostCurrent.activityBA, "pnl_menu_header");
        mostCurrent._activity.AddView((View) mostCurrent._pnl_menu_header.getObject(), (int) (mostCurrent._activity.getWidth() * 0.5d), (int) (mostCurrent._activity.getHeight() * 0.084d), (int) (mostCurrent._activity.getWidth() * 0.51d), (int) (mostCurrent._activity.getHeight() * 0.42d));
        _vvvvv7((ConcreteViewWrapper) AbsObjectWrapper.ConvertToWrapper(new ConcreteViewWrapper(), (View) mostCurrent._pnl_menu_header.getObject()), "menu_bg1");
        mostCurrent._pnl_menu_header.setVisible(false);
        _create_menu(1, "صفحه اصلی", true);
        _create_menu(2, "فهرست", true);
        _create_menu(3, "تنظیمات", true);
        _create_menu(4, "جستجو در متن", true);
        _create_menu(5, "برگزیده ها", true);
        _create_menu(6, "افزودن به برگزیده ها", true);
        _create_menu(8, "برو به صفحه", true);
        _create_menu(9, "به اشتراک گذاری", true);
        _create_menu(10, "صفحه قبل", true);
        _create_menu(11, "صفحه بعد", true);
        _create_menu(12, "بزرگ نمایی", true);
        _create_menu(13, "کوچک نمایی", false);
        mostCurrent._pnl_menu_header.setHeight(_top_menu + Common.DipToCurrent(9));
        TypefaceWrapper typefaceWrapper = mostCurrent._select_f;
        TypefaceWrapper typefaceWrapper2 = Common.Typeface;
        typefaceWrapper.setObject(TypefaceWrapper.LoadFromAssets("zar.ttf"));
        mostCurrent._pnl_footer.Initialize(mostCurrent.activityBA, "pnl_footer");
        mostCurrent._activity.AddView((View) mostCurrent._pnl_footer.getObject(), 0, (int) (mostCurrent._activity.getHeight() * 0.92d), mostCurrent._activity.getWidth(), (int) (mostCurrent._activity.getHeight() * 0.08d));
        PanelWrapper panelWrapper4 = mostCurrent._pnl_footer;
        Colors colors7 = Common.Colors;
        panelWrapper4.setColor(Colors.RGB(255, 255, 255));
        ButtonWrapper buttonWrapper = new ButtonWrapper();
        CanvasWrapper.BitmapWrapper bitmapWrapper3 = new CanvasWrapper.BitmapWrapper();
        File file3 = Common.File;
        bitmapWrapper3.Initialize(File.getDirAssets(), "left_page.png");
        buttonWrapper.Initialize(mostCurrent.activityBA, "btn_left");
        buttonWrapper.SetBackgroundImage(bitmapWrapper3.getObject());
        Gravity gravity = Common.Gravity;
        buttonWrapper.setGravity(Gravity.FILL);
        mostCurrent._pnl_footer.AddView((View) buttonWrapper.getObject(), (int) (mostCurrent._pnl_footer.getWidth() * 0.05d), (int) (mostCurrent._pnl_footer.getHeight() * 0.05d), (int) (mostCurrent._pnl_footer.getHeight() * 0.9d), (int) (mostCurrent._pnl_footer.getHeight() * 0.9d));
        ButtonWrapper buttonWrapper2 = new ButtonWrapper();
        CanvasWrapper.BitmapWrapper bitmapWrapper4 = new CanvasWrapper.BitmapWrapper();
        File file4 = Common.File;
        bitmapWrapper4.Initialize(File.getDirAssets(), "right_page.png");
        buttonWrapper2.Initialize(mostCurrent.activityBA, "btn_right");
        buttonWrapper2.SetBackgroundImage(bitmapWrapper4.getObject());
        Gravity gravity2 = Common.Gravity;
        buttonWrapper2.setGravity(Gravity.FILL);
        mostCurrent._pnl_footer.AddView((View) buttonWrapper2.getObject(), (int) ((mostCurrent._pnl_footer.getWidth() * 0.1d) + (1.0d * mostCurrent._pnl_footer.getHeight() * 0.9d)), (int) (mostCurrent._pnl_footer.getHeight() * 0.05d), (int) (mostCurrent._pnl_footer.getHeight() * 0.9d), (int) (mostCurrent._pnl_footer.getHeight() * 0.9d));
        ButtonWrapper buttonWrapper3 = new ButtonWrapper();
        CanvasWrapper.BitmapWrapper bitmapWrapper5 = new CanvasWrapper.BitmapWrapper();
        File file5 = Common.File;
        bitmapWrapper5.Initialize(File.getDirAssets(), "zoom_in.png");
        buttonWrapper3.Initialize(mostCurrent.activityBA, "btn_zoomin");
        buttonWrapper3.SetBackgroundImage(bitmapWrapper5.getObject());
        Gravity gravity3 = Common.Gravity;
        buttonWrapper3.setGravity(Gravity.FILL);
        mostCurrent._pnl_footer.AddView((View) buttonWrapper3.getObject(), (int) ((mostCurrent._pnl_footer.getWidth() * 0.15000000000000002d) + (2.0d * mostCurrent._pnl_footer.getHeight() * 0.9d)), (int) (mostCurrent._pnl_footer.getHeight() * 0.05d), (int) (mostCurrent._pnl_footer.getHeight() * 0.9d), (int) (mostCurrent._pnl_footer.getHeight() * 0.9d));
        ButtonWrapper buttonWrapper4 = new ButtonWrapper();
        CanvasWrapper.BitmapWrapper bitmapWrapper6 = new CanvasWrapper.BitmapWrapper();
        File file6 = Common.File;
        bitmapWrapper6.Initialize(File.getDirAssets(), "zoom_out.png");
        buttonWrapper4.Initialize(mostCurrent.activityBA, "btn_zoomout");
        buttonWrapper4.SetBackgroundImage(bitmapWrapper6.getObject());
        Gravity gravity4 = Common.Gravity;
        buttonWrapper4.setGravity(Gravity.FILL);
        mostCurrent._pnl_footer.AddView((View) buttonWrapper4.getObject(), (int) ((mostCurrent._pnl_footer.getWidth() * 0.2d) + (3.0d * mostCurrent._pnl_footer.getHeight() * 0.9d)), (int) (mostCurrent._pnl_footer.getHeight() * 0.05d), (int) (mostCurrent._pnl_footer.getHeight() * 0.9d), (int) (mostCurrent._pnl_footer.getHeight() * 0.9d));
        ButtonWrapper buttonWrapper5 = new ButtonWrapper();
        CanvasWrapper.BitmapWrapper bitmapWrapper7 = new CanvasWrapper.BitmapWrapper();
        File file7 = Common.File;
        bitmapWrapper7.Initialize(File.getDirAssets(), "favor.png");
        buttonWrapper5.Initialize(mostCurrent.activityBA, "btn_favor");
        buttonWrapper5.SetBackgroundImage(bitmapWrapper7.getObject());
        Gravity gravity5 = Common.Gravity;
        buttonWrapper5.setGravity(Gravity.FILL);
        mostCurrent._pnl_footer.AddView((View) buttonWrapper5.getObject(), (int) ((mostCurrent._pnl_footer.getWidth() * 0.25d) + (4.0d * mostCurrent._pnl_footer.getHeight() * 0.9d)), (int) (mostCurrent._pnl_footer.getHeight() * 0.05d), (int) (mostCurrent._pnl_footer.getHeight() * 0.9d), (int) (mostCurrent._pnl_footer.getHeight() * 0.9d));
        ButtonWrapper buttonWrapper6 = new ButtonWrapper();
        CanvasWrapper.BitmapWrapper bitmapWrapper8 = new CanvasWrapper.BitmapWrapper();
        File file8 = Common.File;
        bitmapWrapper8.Initialize(File.getDirAssets(), "share.png");
        buttonWrapper6.Initialize(mostCurrent.activityBA, "btn_share");
        buttonWrapper6.SetBackgroundImage(bitmapWrapper8.getObject());
        Gravity gravity6 = Common.Gravity;
        buttonWrapper6.setGravity(Gravity.FILL);
        mostCurrent._pnl_footer.AddView((View) buttonWrapper6.getObject(), (int) ((mostCurrent._pnl_footer.getWidth() * 0.30000000000000004d) + (5.0d * mostCurrent._pnl_footer.getHeight() * 0.9d)), (int) (mostCurrent._pnl_footer.getHeight() * 0.05d), (int) (mostCurrent._pnl_footer.getHeight() * 0.9d), (int) (mostCurrent._pnl_footer.getHeight() * 0.9d));
        mostCurrent._pnl_tele.Initialize(mostCurrent.activityBA, "pnl_tele");
        mostCurrent._activity.AddView((View) mostCurrent._pnl_tele.getObject(), 0, (int) ((mostCurrent._activity.getHeight() * 0.9d) - mostCurrent._pnl_footer.getHeight()), mostCurrent._activity.getWidth(), (int) (mostCurrent._activity.getHeight() * 0.1d));
        PanelWrapper panelWrapper5 = mostCurrent._pnl_tele;
        Colors colors8 = Common.Colors;
        panelWrapper5.setColor(Colors.RGB(180, 200, 210));
        ButtonWrapper buttonWrapper7 = new ButtonWrapper();
        CanvasWrapper.BitmapWrapper bitmapWrapper9 = new CanvasWrapper.BitmapWrapper();
        File file9 = Common.File;
        bitmapWrapper9.Initialize(File.getDirAssets(), "telegram-icon-1.png");
        buttonWrapper7.Initialize(mostCurrent.activityBA, "btn_tele");
        buttonWrapper7.SetBackgroundImage(bitmapWrapper9.getObject());
        Gravity gravity7 = Common.Gravity;
        buttonWrapper7.setGravity(Gravity.FILL);
        mostCurrent._pnl_tele.AddView((View) buttonWrapper7.getObject(), (int) (mostCurrent._pnl_tele.getWidth() * 0.05d), (int) (mostCurrent._pnl_tele.getHeight() * 0.05d), (int) (mostCurrent._pnl_tele.getHeight() * 0.9d), (int) (mostCurrent._pnl_tele.getHeight() * 0.9d));
        LabelWrapper labelWrapper = new LabelWrapper();
        labelWrapper.Initialize(mostCurrent.activityBA, "lbl_tele");
        labelWrapper.setText("ارسال این مطلب به دوستان از طریق تلگرام");
        Gravity gravity8 = Common.Gravity;
        labelWrapper.setGravity(17);
        labelWrapper.setTextSize(19.0f);
        Colors colors9 = Common.Colors;
        labelWrapper.setTextColor(-16777216);
        labelWrapper.setTypeface(mostCurrent._select_f.getObject());
        mostCurrent._pnl_tele.AddView((View) labelWrapper.getObject(), (int) ((mostCurrent._pnl_tele.getWidth() * 0.1d) + (1.0d * mostCurrent._pnl_tele.getHeight() * 0.9d)), (int) (mostCurrent._pnl_tele.getHeight() * 0.05d), (int) (mostCurrent._pnl_tele.getWidth() - ((mostCurrent._pnl_tele.getHeight() * 0.9d) + (mostCurrent._pnl_tele.getWidth() * 0.095d))), (int) (mostCurrent._pnl_tele.getHeight() * 0.9d));
        mostCurrent._lbl_header.Initialize(mostCurrent.activityBA, "lbl_header");
        mostCurrent._pnl_header.AddView((View) mostCurrent._lbl_header.getObject(), (int) (mostCurrent._pnl_header.getWidth() * 0.18d), (int) (mostCurrent._pnl_header.getHeight() * 0.05d), (int) (mostCurrent._pnl_header.getWidth() * 0.7d), (int) (mostCurrent._pnl_header.getHeight() * 0.9d));
        LabelWrapper labelWrapper2 = mostCurrent._lbl_header;
        Gravity gravity9 = Common.Gravity;
        Gravity gravity10 = Common.Gravity;
        labelWrapper2.setGravity(21);
        main mainVar9 = mostCurrent._vvv5;
        if (main._chb_rotate) {
            LabelWrapper labelWrapper3 = mostCurrent._lbl_header;
            Colors colors10 = Common.Colors;
            labelWrapper3.setTextColor(-1);
        } else {
            LabelWrapper labelWrapper4 = mostCurrent._lbl_header;
            Colors colors11 = Common.Colors;
            labelWrapper4.setTextColor(-16777216);
        }
        RichStringBuilder.RichString richString = new RichStringBuilder.RichString();
        richString.Initialize("");
        TypefaceWrapper typefaceWrapper3 = Common.Typeface;
        richString.Style(1, 0, richString.getLength());
        new TypefaceWrapper();
        TypefaceWrapper typefaceWrapper4 = new TypefaceWrapper();
        TypefaceWrapper typefaceWrapper5 = Common.Typeface;
        main mainVar10 = mostCurrent._vvv5;
        typefaceWrapper4.setObject(TypefaceWrapper.LoadFromAssets(main._s_f2));
        mostCurrent._lbl_header.setTypeface(TypefaceWrapper.LoadFromAssets("zar.ttf"));
        mostCurrent._lbl_header.setTextSize(19.0f);
        mostCurrent._lbl_header.setText(" " + BA.ObjectToString(richString));
        mostCurrent._lbl_page.Initialize(mostCurrent.activityBA, "lbl_page");
        mostCurrent._lbl_page.setTextSize(16.0f);
        mostCurrent._pnl_header.AddView((View) mostCurrent._lbl_page.getObject(), (int) (mostCurrent._pnl_header.getWidth() * 0.08d), (int) (mostCurrent._pnl_header.getHeight() * 0.05d), (int) (mostCurrent._pnl_header.getWidth() * 0.1d), (int) (mostCurrent._pnl_header.getHeight() * 0.9d));
        LabelWrapper labelWrapper5 = mostCurrent._lbl_page;
        Gravity gravity11 = Common.Gravity;
        labelWrapper5.setGravity(17);
        mostCurrent._lbl_page.setTypeface(mostCurrent._select_f.getObject());
        main mainVar11 = mostCurrent._vvv5;
        if (main._chb_rotate) {
            LabelWrapper labelWrapper6 = mostCurrent._lbl_page;
            Colors colors12 = Common.Colors;
            labelWrapper6.setTextColor(-1);
        } else {
            LabelWrapper labelWrapper7 = mostCurrent._lbl_page;
            Colors colors13 = Common.Colors;
            labelWrapper7.setTextColor(-16777216);
        }
        mostCurrent._lbl_page.setText(richString.getObject());
        mostCurrent._img_sign.Initialize(mostCurrent.activityBA, "img_sign");
        mostCurrent._activity.AddView((View) mostCurrent._img_sign.getObject(), (int) (mostCurrent._activity.getWidth() * 0.015d), (int) ((-mostCurrent._activity.getHeight()) * 0.055d), (int) (mostCurrent._activity.getWidth() * 0.06d), (int) (mostCurrent._activity.getHeight() * 0.1d));
        CanvasWrapper.BitmapWrapper bitmapWrapper10 = mostCurrent._vvvvv6;
        File file10 = Common.File;
        bitmapWrapper10.Initialize(File.getDirAssets(), "sign.png");
        mostCurrent._img_sign.setBitmap(mostCurrent._vvvvv6.getObject());
        ImageViewWrapper imageViewWrapper = mostCurrent._img_sign;
        Gravity gravity12 = Common.Gravity;
        imageViewWrapper.setGravity(Gravity.FILL);
        mostCurrent._pnl_footer.Initialize(mostCurrent.activityBA, "pnl_footer");
        mostCurrent._activity.AddView((View) mostCurrent._pnl_footer.getObject(), 0, mostCurrent._activity.getHeight(), mostCurrent._activity.getWidth(), (int) (mostCurrent._activity.getHeight() * 0.072d));
        PanelWrapper panelWrapper6 = mostCurrent._pnl_footer;
        Colors colors14 = Common.Colors;
        panelWrapper6.setColor(Colors.LightGray);
        mostCurrent._edt_f.Initialize(mostCurrent.activityBA, "edt_f");
        mostCurrent._pnl_footer.AddView((View) mostCurrent._edt_f.getObject(), (int) (mostCurrent._pnl_footer.getWidth() * 0.2d), (int) (mostCurrent._pnl_footer.getHeight() * 0.09d), (int) (mostCurrent._pnl_footer.getWidth() * 0.6d), (int) (mostCurrent._pnl_footer.getHeight() * 0.88d));
        _vvvvv7((ConcreteViewWrapper) AbsObjectWrapper.ConvertToWrapper(new ConcreteViewWrapper(), (View) mostCurrent._edt_f.getObject()), "label_bg");
        new TypefaceWrapper();
        mostCurrent._edt_f.setTextSize(17.0f);
        mostCurrent._edt_f.setTypeface(TypefaceWrapper.LoadFromAssets("zar.ttf"));
        EditTextWrapper editTextWrapper = mostCurrent._edt_f;
        Colors colors15 = Common.Colors;
        editTextWrapper.setTextColor(-16777216);
        mostCurrent._edt_f.setHint("برو به صفحه");
        mostCurrent._vvvvv0.Initialize("IME1");
        mostCurrent._vvvvv0.AddHeightChangedEvent(mostCurrent.activityBA);
        mostCurrent._vvvvv0.AddHandleActionEvent((EditText) mostCurrent._edt_f.getObject(), mostCurrent.activityBA);
        IME ime = mostCurrent._vvvvv0;
        EditText editText = (EditText) mostCurrent._edt_f.getObject();
        EditTextWrapper editTextWrapper2 = mostCurrent._edt_f;
        ime.SetCustomFilter(editText, 2, "0123456789");
        _vvvvvv1(mostCurrent._edt_f);
        mostCurrent._vvvvvv2.Initialize(mostCurrent.activityBA);
        int[] iArr = new int[_max_page + 1];
        int i = _max_page;
        for (int i2 = 0; i2 <= i; i2 = i2 + 0 + 1) {
            new PanelWrapper();
            mostCurrent._vvvvvv2.AddPage((View) _create_content(i2).getObject(), "Page " + BA.NumberToString(i2));
            iArr[i2] = 0;
        }
        _pnl_a = iArr;
        mostCurrent._vvvvvv3.Initialize(mostCurrent.activityBA, mostCurrent._vvvvvv2, "Pager");
        mostCurrent._pnl_main.AddView((View) mostCurrent._vvvvvv3.getObject(), 0, 0, mostCurrent._pnl_main.getWidth(), mostCurrent._pnl_main.getHeight());
        _max_size = 28;
        _min_size = 12;
        mostCurrent._vvvvvv3.GotoPage(_cur_page, true);
        _pager_pagechanged(_cur_page);
        Reflection reflection = new Reflection();
        reflection.RunStaticMethod("ir.adad.AdadB4APlugin", "createAdView", new Object[]{reflection.GetActivity(processBA), "bottom", "center"}, new String[]{"android.app.Activity", "java.lang.String", "java.lang.String"});
        main mainVar12 = mostCurrent._vvv5;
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
        if (mostCurrent._pnl_bg.getVisible()) {
            mostCurrent._pnl_bg.setVisible(false);
            mostCurrent._pnl_menu_header.setVisible(false);
            return true;
        }
        main mainVar = mostCurrent._vvv5;
        if (!main._content_target2.equals("")) {
            BA ba = mostCurrent.activityBA;
            main mainVar2 = mostCurrent._vvv5;
            Common.StartActivity(ba, main._content_target2);
            main mainVar3 = mostCurrent._vvv5;
            main._content_p_n2 = 0;
            main mainVar4 = mostCurrent._vvv5;
            main._content_target2 = "";
            mostCurrent._activity.Finish();
            return true;
        }
        BA ba2 = mostCurrent.activityBA;
        main mainVar5 = mostCurrent._vvv5;
        Common.StartActivity(ba2, main._content_target1);
        main mainVar6 = mostCurrent._vvv5;
        main._content_p_n1 = 0;
        main mainVar7 = mostCurrent._vvv5;
        main._content_target1 = "";
        mostCurrent._activity.Finish();
        return true;
    }

    public static String _activity_pause(boolean z) throws Exception {
        if (z) {
            Phone.PhoneWakeState phoneWakeState = mostCurrent._vvvvv5;
            Phone.PhoneWakeState.ReleaseKeepAlive();
            return "";
        }
        return "";
    }

    public static String _activity_resume() throws Exception {
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String _btn_favor_click() throws Exception {
        ButtonWrapper buttonWrapper = new ButtonWrapper();
        buttonWrapper.setObject((Button) Common.Sender(mostCurrent.activityBA));
        mostCurrent._vvvvv1.InitializeScaleCenter(mostCurrent.activityBA, "AnimPlus", 0.0f, 0.0f, 1.0f, 1.0f, (View) buttonWrapper.getObject());
        AnimationPlusWrapper animationPlusWrapper = mostCurrent._vvvvv1;
        AnimationPlusWrapper animationPlusWrapper2 = mostCurrent._vvvvv1;
        animationPlusWrapper.SetInterpolator(3);
        mostCurrent._vvvvv1.setDuration(500L);
        mostCurrent._vvvvv1.Start((View) buttonWrapper.getObject());
        main mainVar = mostCurrent._vvv5;
        int i = (int) Double.parseDouble(main._v5.ExecQuerySingleResult2("select srl_content from content where srl_content = ? ", new String[]{BA.NumberToString(_cur_page + 1)}));
        main mainVar2 = mostCurrent._vvv5;
        int i2 = (int) Double.parseDouble(main._v5.ExecQuerySingleResult2("select count(srl_content) from Favor where srl_content = ? ", new String[]{BA.NumberToString(i)}));
        mostCurrent._pnl_bg.setVisible(false);
        mostCurrent._pnl_menu_header.setVisible(false);
        CanvasWrapper.BitmapWrapper bitmapWrapper = mostCurrent._vvvvv6;
        File file = Common.File;
        bitmapWrapper.Initialize(File.getDirAssets(), "header_menu1.png");
        mostCurrent._btn_menu_header.SetBackgroundImage(mostCurrent._vvvvv6.getObject());
        if (i2 > 0) {
            Common.ToastMessageShow("این صفحه قبلا در لیست برگزیده ها قرار گرفته است", false);
            return "";
        }
        main mainVar3 = mostCurrent._vvv5;
        main._v5.ExecNonQuery2("insert into Favor(srl_content) values(?)", Common.ArrayToList(new String[]{BA.NumberToString(i)}));
        Common.ToastMessageShow("این صفحه در لیست برگزیده ها قرار گرفت", false);
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String _btn_left_click() throws Exception {
        ButtonWrapper buttonWrapper = new ButtonWrapper();
        buttonWrapper.setObject((Button) Common.Sender(mostCurrent.activityBA));
        mostCurrent._vvvvv1.InitializeScaleCenter(mostCurrent.activityBA, "AnimPlus", 0.0f, 0.0f, 1.0f, 1.0f, (View) buttonWrapper.getObject());
        AnimationPlusWrapper animationPlusWrapper = mostCurrent._vvvvv1;
        AnimationPlusWrapper animationPlusWrapper2 = mostCurrent._vvvvv1;
        animationPlusWrapper.SetInterpolator(3);
        mostCurrent._vvvvv1.setDuration(500L);
        mostCurrent._vvvvv1.Start((View) buttonWrapper.getObject());
        if (_cur_page > _min_page - 1) {
            _cur_page--;
            mostCurrent._vvvvvv3.GotoPage(_cur_page, true);
            return "";
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String _btn_menu_header_click() throws Exception {
        if (mostCurrent._pnl_bg.getVisible()) {
            CanvasWrapper.BitmapWrapper bitmapWrapper = mostCurrent._vvvvv6;
            File file = Common.File;
            bitmapWrapper.Initialize(File.getDirAssets(), "header_menu1.png");
            mostCurrent._btn_menu_header.SetBackgroundImage(mostCurrent._vvvvv6.getObject());
            mostCurrent._pnl_bg.setVisible(false);
            mostCurrent._pnl_menu_header.setVisible(false);
            return "";
        }
        CanvasWrapper.BitmapWrapper bitmapWrapper2 = mostCurrent._vvvvv6;
        File file2 = Common.File;
        bitmapWrapper2.Initialize(File.getDirAssets(), "header_menu2.png");
        mostCurrent._btn_menu_header.SetBackgroundImage(mostCurrent._vvvvv6.getObject());
        mostCurrent._vvvvvv4 = new AnimationWrapper();
        mostCurrent._vvvvvv4.InitializeAlpha(mostCurrent.activityBA, "", 0.0f, 1.0f);
        mostCurrent._vvvvvv4.setDuration(200L);
        mostCurrent._vvvvvv4.Start((View) mostCurrent._pnl_menu_header.getObject());
        mostCurrent._pnl_bg.setVisible(true);
        mostCurrent._pnl_menu_header.setVisible(true);
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String _btn_right_click() throws Exception {
        ButtonWrapper buttonWrapper = new ButtonWrapper();
        buttonWrapper.setObject((Button) Common.Sender(mostCurrent.activityBA));
        mostCurrent._vvvvv1.InitializeScaleCenter(mostCurrent.activityBA, "AnimPlus", 0.0f, 0.0f, 1.0f, 1.0f, (View) buttonWrapper.getObject());
        AnimationPlusWrapper animationPlusWrapper = mostCurrent._vvvvv1;
        AnimationPlusWrapper animationPlusWrapper2 = mostCurrent._vvvvv1;
        animationPlusWrapper.SetInterpolator(3);
        mostCurrent._vvvvv1.setDuration(500L);
        mostCurrent._vvvvv1.Start((View) buttonWrapper.getObject());
        if (_cur_page < _max_page - 1) {
            _cur_page++;
            mostCurrent._vvvvvv3.GotoPage(_cur_page, true);
            return "";
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String _btn_share_click() throws Exception {
        ButtonWrapper buttonWrapper = new ButtonWrapper();
        buttonWrapper.setObject((Button) Common.Sender(mostCurrent.activityBA));
        mostCurrent._vvvvv1.InitializeScaleCenter(mostCurrent.activityBA, "AnimPlus", 0.0f, 0.0f, 1.0f, 1.0f, (View) buttonWrapper.getObject());
        AnimationPlusWrapper animationPlusWrapper = mostCurrent._vvvvv1;
        AnimationPlusWrapper animationPlusWrapper2 = mostCurrent._vvvvv1;
        animationPlusWrapper.SetInterpolator(3);
        mostCurrent._vvvvv1.setDuration(500L);
        mostCurrent._vvvvv1.Start((View) buttonWrapper.getObject());
        _sh_are();
        return "";
    }

    public static String _btn_tele_click() throws Exception {
        _sh_are();
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String _btn_zoomin_click() throws Exception {
        ButtonWrapper buttonWrapper = new ButtonWrapper();
        buttonWrapper.setObject((Button) Common.Sender(mostCurrent.activityBA));
        mostCurrent._vvvvv1.InitializeScaleCenter(mostCurrent.activityBA, "AnimPlus", 0.0f, 0.0f, 1.0f, 1.0f, (View) buttonWrapper.getObject());
        AnimationPlusWrapper animationPlusWrapper = mostCurrent._vvvvv1;
        AnimationPlusWrapper animationPlusWrapper2 = mostCurrent._vvvvv1;
        animationPlusWrapper.SetInterpolator(3);
        mostCurrent._vvvvv1.setDuration(500L);
        mostCurrent._vvvvv1.Start((View) buttonWrapper.getObject());
        _add_size++;
        PanelWrapper panelWrapper = new PanelWrapper();
        panelWrapper.setObject((ViewGroup) mostCurrent._vvvvvv2.GetPageObject(_cur_page));
        panelWrapper.RemoveAllViews();
        _pnl_a[_cur_page] = 0;
        _create_pan_content(_cur_page);
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String _btn_zoomout_click() throws Exception {
        ButtonWrapper buttonWrapper = new ButtonWrapper();
        buttonWrapper.setObject((Button) Common.Sender(mostCurrent.activityBA));
        mostCurrent._vvvvv1.InitializeScaleCenter(mostCurrent.activityBA, "AnimPlus", 0.0f, 0.0f, 1.0f, 1.0f, (View) buttonWrapper.getObject());
        AnimationPlusWrapper animationPlusWrapper = mostCurrent._vvvvv1;
        AnimationPlusWrapper animationPlusWrapper2 = mostCurrent._vvvvv1;
        animationPlusWrapper.SetInterpolator(3);
        mostCurrent._vvvvv1.setDuration(500L);
        mostCurrent._vvvvv1.Start((View) buttonWrapper.getObject());
        _add_size--;
        PanelWrapper panelWrapper = new PanelWrapper();
        panelWrapper.setObject((ViewGroup) mostCurrent._vvvvvv2.GetPageObject(_cur_page));
        panelWrapper.RemoveAllViews();
        _pnl_a[_cur_page] = 0;
        _create_pan_content(_cur_page);
        return "";
    }

    public static PanelWrapper _create_content(int i) throws Exception {
        PanelWrapper panelWrapper = new PanelWrapper();
        panelWrapper.Initialize(mostCurrent.activityBA, "pan");
        panelWrapper.setTag(Integer.valueOf(i));
        return panelWrapper;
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
        mostCurrent._pnl_menu_header.AddView((View) panelWrapper.getObject(), 0, _top_menu, mostCurrent._pnl_menu_header.getWidth(), Common.DipToCurrent(32));
        labelWrapper.Initialize(mostCurrent.activityBA, "lbl_m");
        panelWrapper.AddView((View) labelWrapper.getObject(), 0, 0, (int) (panelWrapper.getWidth() * 0.9d), panelWrapper.getHeight());
        Gravity gravity = Common.Gravity;
        Gravity gravity2 = Common.Gravity;
        labelWrapper.setGravity(21);
        Colors colors2 = Common.Colors;
        labelWrapper.setTextColor(-16777216);
        labelWrapper.setTextSize(16.0f);
        TypefaceWrapper typefaceWrapper2 = Common.Typeface;
        typefaceWrapper.setObject(TypefaceWrapper.LoadFromAssets("zar.ttf"));
        labelWrapper.setTypeface(typefaceWrapper.getObject());
        labelWrapper.setText(str);
        _top_menu += Common.DipToCurrent(32);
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

    /* JADX WARN: Multi-variable type inference failed */
    public static String _create_pan_content(int i) throws Exception {
        _top_i = Common.DipToCurrent(2);
        RichStringBuilder.RichString richString = new RichStringBuilder.RichString();
        PanelWrapper panelWrapper = new PanelWrapper();
        ScrollViewWrapper scrollViewWrapper = new ScrollViewWrapper();
        content contentVar = mostCurrent;
        _txt_for_share = "";
        scrollViewWrapper.Initialize2(mostCurrent.activityBA, 0, "scvText");
        scrollViewWrapper.getPanel().RemoveAllViews();
        panelWrapper.setObject((ViewGroup) mostCurrent._vvvvvv2.GetPageObject(i));
        panelWrapper.RemoveAllViews();
        panelWrapper.AddView((View) scrollViewWrapper.getObject(), 0, 0, mostCurrent._pnl_main.getWidth(), mostCurrent._pnl_main.getHeight());
        SQL.CursorWrapper cursorWrapper = new SQL.CursorWrapper();
        main mainVar = mostCurrent._vvv5;
        cursorWrapper.setObject(main._v5.ExecQuery2("SELECT * FROM content where srl_content=?", new String[]{BA.NumberToString(i + 1)}));
        int rowCount = cursorWrapper.getRowCount() - 1;
        int i2 = 0;
        int height = 0;
        while (i2 <= rowCount) {
            cursorWrapper.setPosition(i2);
            ImageViewWrapper imageViewWrapper = new ImageViewWrapper();
            imageViewWrapper.Initialize(mostCurrent.activityBA, "");
            Gravity gravity = Common.Gravity;
            imageViewWrapper.setGravity(Gravity.FILL);
            _vvvvvv5 = cursorWrapper.GetBlob("pic");
            if (_vvvvvv5 != null) {
                mostCurrent._vvvvvv6.InitializeFromBytesArray(_vvvvvv5, 0, _vvvvvv5.length);
                mostCurrent._vvvvvv7.Initialize2(mostCurrent._vvvvvv6.getObject());
                mostCurrent._vvvvvv6.Close();
                if (mostCurrent._vvvvvv7 != null) {
                    imageViewWrapper.setBitmap(mostCurrent._vvvvvv7.getObject());
                    height = (int) (mostCurrent._vvvvvv7.getHeight() / (mostCurrent._vvvvvv7.getWidth() / scrollViewWrapper.getWidth()));
                }
                scrollViewWrapper.getPanel().AddView((View) imageViewWrapper.getObject(), Common.DipToCurrent(1), _top_i, scrollViewWrapper.getWidth() - Common.DipToCurrent(2), height);
                double d = _top_i;
                main mainVar2 = mostCurrent._vvv5;
                _top_i = (int) (d + (main._space_line / 2.0d) + height);
                scrollViewWrapper.getPanel().setHeight(_top_i);
            }
            int i3 = height;
            LabelWrapper labelWrapper = new LabelWrapper();
            labelWrapper.Initialize(mostCurrent.activityBA, "lbl1");
            String strGetString = cursorWrapper.GetString("n_content");
            labelWrapper.setText(strGetString);
            richString.Initialize(strGetString);
            TypefaceWrapper typefaceWrapper = Common.Typeface;
            richString.Style(1, 0, richString.getLength());
            scrollViewWrapper.getPanel().AddView((View) labelWrapper.getObject(), Common.DipToCurrent(4), _top_i, scrollViewWrapper.getWidth() - Common.DipToCurrent(8), Common.DipToCurrent(10));
            main mainVar3 = mostCurrent._vvv5;
            if (main._chb_rotate) {
                Colors colors = Common.Colors;
                labelWrapper.setTextColor(-1);
            } else {
                Colors colors2 = Common.Colors;
                main mainVar4 = mostCurrent._vvv5;
                int i4 = main._color_r1;
                main mainVar5 = mostCurrent._vvv5;
                int i5 = main._color_g1;
                main mainVar6 = mostCurrent._vvv5;
                labelWrapper.setTextColor(Colors.RGB(i4, i5, main._color_b1));
            }
            main mainVar7 = mostCurrent._vvv5;
            labelWrapper.setTextSize(main._select_size1 + _add_size);
            TypefaceWrapper typefaceWrapper2 = mostCurrent._select_f;
            TypefaceWrapper typefaceWrapper3 = Common.Typeface;
            main mainVar8 = mostCurrent._vvv5;
            typefaceWrapper2.setObject(TypefaceWrapper.LoadFromAssets(main._s_f1));
            Gravity gravity2 = Common.Gravity;
            labelWrapper.setGravity(5);
            labelWrapper.setTypeface(mostCurrent._select_f.getObject());
            int iMeasureMultilineTextHeight = mostCurrent._vvvvvv0.MeasureMultilineTextHeight((TextView) labelWrapper.getObject(), strGetString);
            Reflection reflection = new Reflection();
            reflection.Target = labelWrapper.getObject();
            int iObjectToNumber = (int) BA.ObjectToNumber(reflection.RunMethod("getLineHeight"));
            Reflection reflection2 = new Reflection();
            reflection2.Target = labelWrapper.getObject();
            String strNumberToString = BA.NumberToString(1);
            main mainVar9 = mostCurrent._vvv5;
            reflection2.RunMethod3("setLineSpacing", strNumberToString, "java.lang.float", BA.NumberToString(main._space_line + 0.5d), "java.lang.float");
            float fObjectToNumber = (float) (BA.ObjectToNumber(reflection2.RunMethod("getLineHeight")) / iObjectToNumber);
            Reflection reflection3 = new Reflection();
            reflection3.Target = labelWrapper.getObject();
            String strNumberToString2 = BA.NumberToString(1);
            main mainVar10 = mostCurrent._vvv5;
            reflection3.RunMethod3("setLineSpacing", strNumberToString2, "java.lang.float", BA.NumberToString(main._space_line + 0.5d), "java.lang.float");
            labelWrapper.setHeight((int) (iMeasureMultilineTextHeight * fObjectToNumber));
            double d2 = _top_i;
            main mainVar11 = mostCurrent._vvv5;
            _top_i = (int) (d2 + (main._space_line / 2.0d) + labelWrapper.getHeight());
            scrollViewWrapper.getPanel().setHeight(_top_i);
            i2 = i2 + 0 + 1;
            height = i3;
        }
        return "";
    }

    public static String _edt_f_focuschanged(boolean z) throws Exception {
        if (z) {
            _ime1_heightchanged(Common.PerYToCurrent(100.0f, mostCurrent.activityBA), 0);
            return "";
        }
        return "";
    }

    public static String _vvvvvv1(EditTextWrapper editTextWrapper) throws Exception {
        Reflection reflection = new Reflection();
        reflection.Target = editTextWrapper.getObject();
        reflection.RunMethod2("setImeOptions", BA.NumberToString(2), "java.lang.int");
        return "";
    }

    public static String _globals() throws Exception {
        mostCurrent._vvvvv6 = new CanvasWrapper.BitmapWrapper();
        mostCurrent._pnl_main = new PanelWrapper();
        mostCurrent._pnl_header = new PanelWrapper();
        mostCurrent._pnl_header_line = new PanelWrapper();
        mostCurrent._pnl_footer = new PanelWrapper();
        mostCurrent._btn_menu_header = new ButtonWrapper();
        mostCurrent._pnl_menu_header = new PanelWrapper();
        mostCurrent._pnl_bg = new PanelWrapper();
        mostCurrent._vvvvv5 = new Phone.PhoneWakeState();
        _top_menu = 0;
        mostCurrent._vvvvvv4 = new AnimationWrapper();
        mostCurrent._vvvvv1 = new AnimationPlusWrapper();
        mostCurrent._lbl_header = new LabelWrapper();
        mostCurrent._lbl_page = new LabelWrapper();
        mostCurrent._select_f = new TypefaceWrapper();
        mostCurrent._img_sign = new ImageViewWrapper();
        mostCurrent._edt_f = new EditTextWrapper();
        mostCurrent._vvvvv0 = new IME();
        mostCurrent._pnl_content = new PanelWrapper();
        mostCurrent._pnl_tele = new PanelWrapper();
        mostCurrent._vvvvvv2 = new PageContainerAdapter();
        mostCurrent._vvvvvv3 = new VPager();
        _top_i = 0;
        _top_i = Common.DipToCurrent(0);
        mostCurrent._vvvvvv0 = new StringUtils();
        _vvvvvv5 = new byte[0];
        mostCurrent._vvvvvv6 = new File.InputStreamWrapper();
        mostCurrent._vvvvvv7 = new CanvasWrapper.BitmapWrapper();
        _max_page = 0;
        _min_page = 0;
        _cur_page = 0;
        mostCurrent._btn_r1 = new ButtonWrapper();
        mostCurrent._btn_l1 = new ButtonWrapper();
        _max_size = 0;
        _min_size = 0;
        _add_size = 0;
        content contentVar = mostCurrent;
        _txt_for_share = "";
        _pnl_a = new int[0];
        _vvvvvvv1 = 0.0f;
        _vvvvvvv2 = 0.0f;
        _vvvvvvv3 = 0.0f;
        _vvvvvvv4 = 0L;
        mostCurrent._vvvvv3 = new XmlLayoutBuilder();
        mostCurrent._panel1 = new PanelWrapper();
        mostCurrent._kh_pnl = new PanelWrapper();
        mostCurrent._kh_btn = new ButtonWrapper();
        mostCurrent._vvvvvvv5 = new PanelWrapper();
        return "";
    }

    public static String _goto_page() throws Exception {
        if (mostCurrent._edt_f.getText().equals("")) {
            return BA.ObjectToString(true);
        }
        int i = (int) Double.parseDouble(mostCurrent._edt_f.getText());
        if (i > _max_page) {
            i = _max_page;
        }
        mostCurrent._vvvvvv3.GotoPage(i - 1, true);
        if (i > _max_page) {
            _cur_page = _max_page - 1;
        }
        if (i < 1) {
            _cur_page = 0;
        }
        mostCurrent._vvvvv0.HideKeyboard(mostCurrent.activityBA);
        return "";
    }

    public static boolean _ime1_handleaction() throws Exception {
        _goto_page();
        return true;
    }

    public static String _ime1_heightchanged(int i, int i2) throws Exception {
        if (i2 > i) {
            mostCurrent._pnl_footer.setTop(i - mostCurrent._pnl_footer.getHeight());
            return "";
        }
        mostCurrent._pnl_footer.setTop(mostCurrent._activity.getHeight());
        mostCurrent._edt_f.setText("");
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String _img_sign_click() throws Exception {
        if (mostCurrent._img_sign.getTop() <= (-mostCurrent._activity.getHeight()) * 0.01d) {
            mostCurrent._img_sign.setVisible(false);
            mostCurrent._img_sign.setTop((int) ((-mostCurrent._activity.getHeight()) * 0.01d));
            mostCurrent._img_sign.setVisible(true);
            mostCurrent._vvvvvv4.InitializeTranslate(mostCurrent.activityBA, "", 0.0f, -mostCurrent._img_sign.getHeight(), 0.0f, 0.0f);
            mostCurrent._vvvvvv4.setDuration(400L);
            mostCurrent._vvvvvv4.Start((View) mostCurrent._img_sign.getObject());
            main mainVar = mostCurrent._vvv5;
            main._v5.ExecNonQuery2("update setting set sign=? where srl_setting = 2", Common.ArrayToList(new String[]{mostCurrent._lbl_page.getText()}));
            Common.ToastMessageShow("این صفحه نشانه گذاری شد", false);
            return "";
        }
        mostCurrent._img_sign.setVisible(false);
        mostCurrent._img_sign.setTop((int) ((-mostCurrent._activity.getHeight()) * 0.055d));
        mostCurrent._img_sign.setVisible(true);
        mostCurrent._vvvvvv4.InitializeTranslate(mostCurrent.activityBA, "", 0.0f, -mostCurrent._img_sign.getHeight(), 0.0f, 0.0f);
        mostCurrent._vvvvvv4.setDuration(400L);
        mostCurrent._vvvvvv4.Start((View) mostCurrent._img_sign.getObject());
        main mainVar2 = mostCurrent._vvv5;
        main._v5.ExecNonQuery("update setting set sign=0 where srl_setting = 2");
        return "";
    }

    public static String _kh_btn_click() throws Exception {
        mostCurrent._kh_pnl.setVisible(false);
        return "";
    }

    public static String _lbl_tele_click() throws Exception {
        _sh_are();
        return "";
    }

    public static String _pager_pagechanged(int i) throws Exception {
        _add_size = 0;
        if (i >= _max_page) {
            mostCurrent._vvvvvv3.GotoPage(_max_page - 1, false);
        }
        if (_pnl_a[i] == 0) {
            _create_pan_content(i);
            _pnl_a[i] = 1;
        }
        _cur_page = i;
        if (_cur_page >= _max_page) {
            _cur_page = _max_page - 1;
        }
        mostCurrent._lbl_page.setText(Integer.valueOf(_cur_page + 1));
        if (Double.parseDouble(mostCurrent._lbl_page.getText()) > _max_page) {
            mostCurrent._lbl_page.setText(Integer.valueOf(_max_page));
        }
        int i2 = (int) Double.parseDouble(mostCurrent._lbl_page.getText());
        LabelWrapper labelWrapper = mostCurrent._lbl_header;
        main mainVar = mostCurrent._vvv5;
        labelWrapper.setText(main._v5.ExecQuerySingleResult2("select n_fehrest from content where srl_content = ?", new String[]{BA.NumberToString(i2)}));
        main mainVar2 = mostCurrent._vvv5;
        if (main._v5.ExecQuerySingleResult("select sign from setting where srl_setting=2").equals(mostCurrent._lbl_page.getText())) {
            mostCurrent._img_sign.setTop((int) ((-mostCurrent._activity.getHeight()) * 0.01d));
            return "";
        }
        mostCurrent._img_sign.setTop((int) ((-mostCurrent._activity.getHeight()) * 0.055d));
        return "";
    }

    public static String _pnl_bg_touch(int i, float f, float f2) throws Exception {
        Integer numValueOf = Integer.valueOf(i);
        PanelWrapper panelWrapper = mostCurrent._pnl_bg;
        switch (BA.switchObjectToInt(numValueOf, 1)) {
            case 0:
                if (mostCurrent._pnl_bg.getVisible()) {
                    CanvasWrapper.BitmapWrapper bitmapWrapper = mostCurrent._vvvvv6;
                    File file = Common.File;
                    bitmapWrapper.Initialize(File.getDirAssets(), "header_menu1.png");
                    mostCurrent._btn_menu_header.SetBackgroundImage(mostCurrent._vvvvv6.getObject());
                    mostCurrent._pnl_bg.setVisible(false);
                    mostCurrent._pnl_menu_header.setVisible(false);
                    break;
                } else {
                    CanvasWrapper.BitmapWrapper bitmapWrapper2 = mostCurrent._vvvvv6;
                    File file2 = Common.File;
                    bitmapWrapper2.Initialize(File.getDirAssets(), "header_menu2.png");
                    mostCurrent._btn_menu_header.SetBackgroundImage(mostCurrent._vvvvv6.getObject());
                    mostCurrent._pnl_bg.setVisible(true);
                    mostCurrent._pnl_menu_header.setVisible(true);
                    break;
                }
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String _pnl_m_touch(int i, float f, float f2) throws Exception {
        ActivityWrapper activityWrapper = mostCurrent._activity;
        if (i == 2) {
            DateTime dateTime = Common.DateTime;
            if (DateTime.getNow() - _vvvvvvv4 < 20 || Common.Abs(Common.Round(f) - _vvvvvvv3) < Common.DipToCurrent(1)) {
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
                    main mainVar = mostCurrent._vvv5;
                    Common.StartActivity(ba, main.getObject());
                    mostCurrent._activity.Finish();
                }
                if (panelWrapper.getTag().equals(2)) {
                    BA ba2 = mostCurrent.activityBA;
                    fehrest fehrestVar = mostCurrent._vvv0;
                    Common.StartActivity(ba2, fehrest.getObject());
                    mostCurrent._activity.Finish();
                }
                if (panelWrapper.getTag().equals(3)) {
                    main mainVar2 = mostCurrent._vvv5;
                    main._page_num = _cur_page + 1;
                    main mainVar3 = mostCurrent._vvv5;
                    main._page_target = "content";
                    BA ba3 = mostCurrent.activityBA;
                    setting settingVar = mostCurrent._vvvv2;
                    Common.StartActivity(ba3, setting.getObject());
                    mostCurrent._activity.Finish();
                }
                if (panelWrapper.getTag().equals(4)) {
                    main mainVar4 = mostCurrent._vvv5;
                    main._search_p_n1 = _cur_page + 1;
                    main mainVar5 = mostCurrent._vvv5;
                    main._search_target1 = "content";
                    BA ba4 = mostCurrent.activityBA;
                    search searchVar = mostCurrent._vvvv1;
                    Common.StartActivity(ba4, search.getObject());
                    mostCurrent._activity.Finish();
                }
                if (panelWrapper.getTag().equals(5)) {
                    main mainVar6 = mostCurrent._vvv5;
                    main._favor_p_n1 = _cur_page + 1;
                    main mainVar7 = mostCurrent._vvv5;
                    main._favor_target1 = "content";
                    BA ba5 = mostCurrent.activityBA;
                    favorite favoriteVar = mostCurrent._vvv7;
                    Common.StartActivity(ba5, favorite.getObject());
                    mostCurrent._activity.Finish();
                }
                if (panelWrapper.getTag().equals(6)) {
                    main mainVar8 = mostCurrent._vvv5;
                    int i2 = (int) Double.parseDouble(main._v5.ExecQuerySingleResult2("select srl_content from content where srl_content = ? ", new String[]{BA.NumberToString(_cur_page + 1)}));
                    main mainVar9 = mostCurrent._vvv5;
                    int i3 = (int) Double.parseDouble(main._v5.ExecQuerySingleResult2("select count(srl_content) from Favor where srl_content = ? ", new String[]{BA.NumberToString(i2)}));
                    mostCurrent._pnl_bg.setVisible(false);
                    mostCurrent._pnl_menu_header.setVisible(false);
                    CanvasWrapper.BitmapWrapper bitmapWrapper = mostCurrent._vvvvv6;
                    File file = Common.File;
                    bitmapWrapper.Initialize(File.getDirAssets(), "header_menu1.png");
                    mostCurrent._btn_menu_header.SetBackgroundImage(mostCurrent._vvvvv6.getObject());
                    if (i3 > 0) {
                        Common.ToastMessageShow("این صفحه قبلا در لیست برگزیده ها قرار گرفته است", false);
                    } else {
                        main mainVar10 = mostCurrent._vvv5;
                        main._v5.ExecNonQuery2("insert into Favor(srl_content) values(?)", Common.ArrayToList(new String[]{BA.NumberToString(i2)}));
                        Common.ToastMessageShow("این صفحه در لیست برگزیده ها قرار گرفت", false);
                    }
                }
                if (panelWrapper.getTag().equals(7)) {
                    mostCurrent._pnl_bg.setVisible(false);
                    mostCurrent._pnl_menu_header.setVisible(false);
                    CanvasWrapper.BitmapWrapper bitmapWrapper2 = mostCurrent._vvvvv6;
                    File file2 = Common.File;
                    bitmapWrapper2.Initialize(File.getDirAssets(), "header_menu1.png");
                    mostCurrent._btn_menu_header.SetBackgroundImage(mostCurrent._vvvvv6.getObject());
                    main mainVar11 = mostCurrent._vvv5;
                    int i4 = (int) Double.parseDouble(main._v5.ExecQuerySingleResult("select sign from setting where srl_setting = 2"));
                    if (i4 == 0) {
                        Common.ToastMessageShow("نشانه گذاری نشده است", false);
                    } else {
                        _cur_page = i4 - 1;
                        mostCurrent._vvvvvv3.GotoPage(_cur_page, true);
                    }
                }
                if (panelWrapper.getTag().equals(8)) {
                    mostCurrent._pnl_bg.setVisible(false);
                    mostCurrent._pnl_menu_header.setVisible(false);
                    CanvasWrapper.BitmapWrapper bitmapWrapper3 = mostCurrent._vvvvv6;
                    File file3 = Common.File;
                    bitmapWrapper3.Initialize(File.getDirAssets(), "header_menu1.png");
                    mostCurrent._btn_menu_header.SetBackgroundImage(mostCurrent._vvvvv6.getObject());
                    mostCurrent._pnl_footer.setVisible(true);
                    mostCurrent._vvvvv0.ShowKeyboard((View) mostCurrent._edt_f.getObject());
                }
                content contentVar = mostCurrent;
                _txt_for_share = "";
                if (panelWrapper.getTag().equals(9)) {
                    SQL.CursorWrapper cursorWrapper = new SQL.CursorWrapper();
                    content contentVar2 = mostCurrent;
                    _txt_for_share = "";
                    main mainVar12 = mostCurrent._vvv5;
                    cursorWrapper.setObject(main._v5.ExecQuery2("SELECT * FROM content where srl_content=?", new String[]{BA.NumberToString(_cur_page + 1)}));
                    int rowCount = cursorWrapper.getRowCount() - 1;
                    for (int i5 = 0; i5 <= rowCount; i5 = i5 + 0 + 1) {
                        cursorWrapper.setPosition(i5);
                        content contentVar3 = mostCurrent;
                        StringBuilder sb = new StringBuilder();
                        content contentVar4 = mostCurrent;
                        _txt_for_share = sb.append(_txt_for_share).append(cursorWrapper.GetString("n_content")).append(Common.CRLF).toString();
                    }
                    content contentVar5 = mostCurrent;
                    StringBuilder sbAppend = new StringBuilder().append(cursorWrapper.GetString("n_fehrest")).append(Common.CRLF);
                    content contentVar6 = mostCurrent;
                    _txt_for_share = sbAppend.append(_txt_for_share).toString();
                    cursorWrapper.Close();
                    IntentWrapper intentWrapper = new IntentWrapper();
                    intentWrapper.Initialize(IntentWrapper.ACTION_SEND, "");
                    intentWrapper.SetType("text/plain");
                    content contentVar7 = mostCurrent;
                    intentWrapper.PutExtra("android.intent.extra.TEXT", _txt_for_share);
                    intentWrapper.WrapAsIntentChooser("اشتراک گذاری از طریق :");
                    Common.StartActivity(mostCurrent.activityBA, intentWrapper.getObject());
                }
                if (panelWrapper.getTag().equals(10) && _cur_page > _min_page - 1) {
                    _cur_page--;
                    mostCurrent._vvvvvv3.GotoPage(_cur_page, true);
                }
                if (panelWrapper.getTag().equals(11) && _cur_page < _max_page - 1) {
                    _cur_page++;
                    mostCurrent._vvvvvv3.GotoPage(_cur_page, true);
                }
                if (panelWrapper.getTag().equals(12)) {
                    _add_size++;
                    PanelWrapper panelWrapper2 = new PanelWrapper();
                    panelWrapper2.setObject((ViewGroup) mostCurrent._vvvvvv2.GetPageObject(_cur_page));
                    panelWrapper2.RemoveAllViews();
                    _pnl_a[_cur_page] = 0;
                    _create_pan_content(_cur_page);
                }
                if (panelWrapper.getTag().equals(13)) {
                    _add_size--;
                    PanelWrapper panelWrapper3 = new PanelWrapper();
                    panelWrapper3.setObject((ViewGroup) mostCurrent._vvvvvv2.GetPageObject(_cur_page));
                    panelWrapper3.RemoveAllViews();
                    _pnl_a[_cur_page] = 0;
                    _create_pan_content(_cur_page);
                    break;
                }
                break;
            case 1:
                Colors colors2 = Common.Colors;
                panelWrapper.setColor(Colors.LightGray);
                _vvvvvvv1 = f;
                _vvvvvvv2 = f2;
                _vvvvvvv3 = Common.Round(f);
                break;
            case 2:
                DateTime dateTime2 = Common.DateTime;
                _vvvvvvv4 = DateTime.getNow();
                break;
            default:
                Colors colors3 = Common.Colors;
                panelWrapper.setColor(Colors.LightGray);
                break;
        }
        return BA.ObjectToString(true);
    }

    public static String _pnl_menu_header_touch(int i, float f, float f2) throws Exception {
        return "";
    }

    public static String _pnl_tele_click() throws Exception {
        _sh_are();
        return "";
    }

    public static String _process_globals() throws Exception {
        _p_no = 0;
        return "";
    }

    public static String _scvtext_scrollchanged(int i) throws Exception {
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

    public static String _sh_are() throws Exception {
        SQL.CursorWrapper cursorWrapper = new SQL.CursorWrapper();
        StringBuilder sbAppend = new StringBuilder().append(" دیگر مطالب در اپلیکیشن اپلیکیشن دسر ، دانلود از لینک زیر :\nhttp://cafebazaar.ir/app/?id=");
        main mainVar = mostCurrent._vvv5;
        String string = sbAppend.append(main._v6).toString();
        main mainVar2 = mostCurrent._vvv5;
        cursorWrapper.setObject(main._v5.ExecQuery2("SELECT * FROM content where srl_content=?", new String[]{BA.NumberToString(_cur_page + 1)}));
        int rowCount = cursorWrapper.getRowCount() - 1;
        for (int i = 0; i <= rowCount; i = i + 0 + 1) {
            cursorWrapper.setPosition(i);
            content contentVar = mostCurrent;
            StringBuilder sb = new StringBuilder();
            content contentVar2 = mostCurrent;
            _txt_for_share = sb.append(_txt_for_share).append(cursorWrapper.GetString("n_content")).append(Common.CRLF).toString();
        }
        content contentVar3 = mostCurrent;
        StringBuilder sbAppend2 = new StringBuilder().append(cursorWrapper.GetString("n_fehrest")).append(Common.CRLF).append(string).append(Common.CRLF);
        content contentVar4 = mostCurrent;
        _txt_for_share = sbAppend2.append(_txt_for_share).toString();
        content contentVar5 = mostCurrent;
        StringBuilder sb2 = new StringBuilder();
        content contentVar6 = mostCurrent;
        _txt_for_share = sb2.append(_txt_for_share).append(Common.CRLF).append(string).toString();
        cursorWrapper.Close();
        IntentWrapper intentWrapper = new IntentWrapper();
        intentWrapper.Initialize(IntentWrapper.ACTION_SEND, "");
        intentWrapper.SetType("text/plain");
        content contentVar7 = mostCurrent;
        intentWrapper.PutExtra("android.intent.extra.TEXT", _txt_for_share);
        intentWrapper.WrapAsIntentChooser("ارسال به دوستان-تلگرام");
        Common.StartActivity(mostCurrent.activityBA, intentWrapper.getObject());
        return "";
    }

    public static String _vvvvv2(long j) throws Exception {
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
