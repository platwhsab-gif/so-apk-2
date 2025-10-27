package saba.steacher.ir;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import anywheresoftware.b4a.B4AActivity;
import anywheresoftware.b4a.B4AMenuItem;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.Msgbox;
import anywheresoftware.b4a.agraham.dialogs.InputDialog;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.keywords.constants.Colors;
import anywheresoftware.b4a.keywords.constants.KeyCodes;
import anywheresoftware.b4a.keywords.constants.TypefaceWrapper;
import anywheresoftware.b4a.objects.ActivityWrapper;
import anywheresoftware.b4a.objects.ButtonWrapper;
import anywheresoftware.b4a.objects.LabelWrapper;
import anywheresoftware.b4a.objects.SeekBarWrapper;
import anywheresoftware.b4a.objects.ServiceHelper;
import anywheresoftware.b4a.objects.SpinnerWrapper;
import anywheresoftware.b4a.objects.ViewWrapper;
import anywheresoftware.b4a.objects.collections.List;
import anywheresoftware.b4a.objects.streams.File;
import anywheresoftware.b4a.samples.httputils2.httputils2service;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class setting1 extends Activity implements B4AActivity {
    static boolean afterFirstLayout = false;
    public static final boolean fullScreen = true;
    public static final boolean includeTitle = false;
    public static setting1 mostCurrent;
    public static WeakReference<Activity> previousOne;
    public static BA processBA;
    ActivityWrapper _activity;
    BA activityBA;
    BALayout layout;
    ArrayList<B4AMenuItem> menuItems;
    static boolean isFirst = true;
    private static boolean processGlobalsRun = false;
    public static String _font = "";
    public static int _size = 0;
    private Boolean onKeySubExist = null;
    private Boolean onKeyUpSubExist = null;
    public Common __c = null;
    public InputDialog.ColorPickerDialog _color = null;
    public SeekBarWrapper _fontsize = null;
    public SpinnerWrapper _fonttype = null;
    public LabelWrapper _label4 = null;
    public LabelWrapper _label5 = null;
    public ButtonWrapper _btncolor = null;
    public LabelWrapper _label1 = null;
    public LabelWrapper _label2 = null;
    public ButtonWrapper _btnsave = null;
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
    public code _code = null;
    public quizzemn _quizzemn = null;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) throws SecurityException {
        Activity activity;
        super.onCreate(bundle);
        mostCurrent = this;
        if (processBA == null) {
            processBA = new BA(getApplicationContext(), null, null, "saba.steacher.ir", "saba.steacher.ir.setting1");
            processBA.loadHtSubs(getClass());
            BALayout.setDeviceScale(getApplicationContext().getResources().getDisplayMetrics().density);
        } else if (previousOne != null && (activity = previousOne.get()) != null && activity != this) {
            BA.LogInfo("Killing previous instance (setting1).");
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
            if (!setting1.afterFirstLayout && setting1.mostCurrent != null) {
                if (setting1.mostCurrent.layout.getWidth() == 0) {
                    BA.handler.postDelayed(this, 5L);
                    return;
                }
                setting1.mostCurrent.layout.getLayoutParams().height = setting1.mostCurrent.layout.getHeight();
                setting1.mostCurrent.layout.getLayoutParams().width = setting1.mostCurrent.layout.getWidth();
                setting1.afterFirstLayout = true;
                setting1.mostCurrent.afterFirstLayout();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void afterFirstLayout() {
        if (this == mostCurrent) {
            this.activityBA = new BA(this, this.layout, processBA, "saba.steacher.ir", "saba.steacher.ir.setting1");
            processBA.sharedProcessBA.activityBA = new WeakReference<>(this.activityBA);
            ViewWrapper.lastId = 0;
            this._activity = new ActivityWrapper(this.activityBA, "activity");
            Msgbox.isDismissing = false;
            if (BA.isShellModeRuntimeCheck(processBA)) {
                if (isFirst) {
                    processBA.raiseEvent2(null, true, "SHELL", false, new Object[0]);
                }
                processBA.raiseEvent2(null, true, "CREATE", true, "saba.steacher.ir.setting1", processBA, this.activityBA, this._activity, Float.valueOf(Common.Density), mostCurrent);
                this._activity.reinitializeForShell(this.activityBA, "activity");
            }
            initializeProcessGlobals();
            initializeGlobals();
            BA.LogInfo("** Activity (setting1) Create, isFirst = " + isFirst + " **");
            processBA.raiseEvent2(null, true, "activity_create", false, Boolean.valueOf(isFirst));
            isFirst = false;
            if (this == mostCurrent) {
                processBA.setActivityPaused(false);
                BA.LogInfo("** Activity (setting1) Resume **");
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
            setting1.processBA.raiseEventFromUI(menuItem.getTitle(), this.eventName + "_click", new Object[0]);
            return true;
        }
    }

    public static Class<?> getObject() {
        return setting1.class;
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
            Boolean bool = (Boolean) setting1.processBA.raiseEvent2(setting1.this._activity, false, "activity_keypress", false, Integer.valueOf(i));
            if (bool == null || bool.booleanValue()) {
                return true;
            }
            if (i != 4) {
                return false;
            }
            setting1.this.finish();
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
            BA.LogInfo("** Activity (setting1) Pause, UserClosed = " + this.activityBA.activity.isFinishing() + " **");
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
            if (setting1.mostCurrent != null && setting1.mostCurrent == this.activity.get()) {
                setting1.processBA.setActivityPaused(false);
                BA.LogInfo("** Activity (setting1) Resume **");
                setting1.processBA.raiseEvent(setting1.mostCurrent._activity, "activity_resume", (Object[]) null);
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

    public static String _activity_create(boolean z) throws Exception {
        mostCurrent._activity.LoadLayout("frm5", mostCurrent.activityBA);
        mostCurrent._fonttype.AddAll(Common.ArrayToList(new String[]{"BYEKAN", "BJADIDBD", "BTITRBD", "BZAR", "BELHAM"}));
        mostCurrent._label4.setTextSize(15.0f);
        LabelWrapper labelWrapper = mostCurrent._label1;
        TypefaceWrapper typefaceWrapper = Common.Typeface;
        labelWrapper.setTypeface(TypefaceWrapper.LoadFromAssets("BYEKAN.TTF"));
        LabelWrapper labelWrapper2 = mostCurrent._label2;
        TypefaceWrapper typefaceWrapper2 = Common.Typeface;
        labelWrapper2.setTypeface(TypefaceWrapper.LoadFromAssets("BYEKAN.TTF"));
        LabelWrapper labelWrapper3 = mostCurrent._label4;
        TypefaceWrapper typefaceWrapper3 = Common.Typeface;
        labelWrapper3.setTypeface(TypefaceWrapper.LoadFromAssets("BYEKAN.TTF"));
        LabelWrapper labelWrapper4 = mostCurrent._label5;
        TypefaceWrapper typefaceWrapper4 = Common.Typeface;
        labelWrapper4.setTypeface(TypefaceWrapper.LoadFromAssets("BYEKAN.TTF"));
        InputDialog.ColorPickerDialog colorPickerDialog = mostCurrent._color;
        Colors colors = Common.Colors;
        colorPickerDialog.setRGB(-16777216);
        if (_btncolor_click().equals(BA.ObjectToString(true))) {
            mostCurrent._btnsave.setEnabled(true);
            return "";
        }
        return "";
    }

    public static boolean _activity_keypress(int i) throws Exception {
        KeyCodes keyCodes = Common.KeyCodes;
        if (i == 4) {
            BA ba = processBA;
            kashf kashfVar = mostCurrent._kashf;
            Common.StartActivity(ba, kashf.getObject());
            mostCurrent._activity.Finish();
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

    public static String _btncolor_click() throws Exception {
        InputDialog.ColorPickerDialog colorPickerDialog = mostCurrent._color;
        BA ba = mostCurrent.activityBA;
        File file = Common.File;
        colorPickerDialog.Show("کلکسیون رنگ ها", "انتخاب", "انصراف", "", ba, Common.LoadBitmap(File.getDirAssets(), "000.png").getObject());
        ButtonWrapper buttonWrapper = mostCurrent._btncolor;
        TypefaceWrapper typefaceWrapper = Common.Typeface;
        buttonWrapper.setTypeface(TypefaceWrapper.LoadFromAssets("BYEKAN.TTF"));
        code codeVar = mostCurrent._code;
        code._savedata(mostCurrent.activityBA, "setting.txt", "FontColor", BA.NumberToString(mostCurrent._color.getRGB()));
        mostCurrent._label4.setTextColor(mostCurrent._color.getRGB());
        return "";
    }

    public static String _btnsave_click() throws Exception {
        _font = mostCurrent._fonttype.getSelectedItem();
        _size = mostCurrent._fontsize.getValue();
        List list = new List();
        list.Initialize();
        list.Add(_font);
        list.Add(Integer.valueOf(_size));
        File file = Common.File;
        File file2 = Common.File;
        File.WriteList(File.getDirInternal(), "Settings.stg", list);
        Common.ToastMessageShow(BA.ObjectToCharSequence("تنظیمات با موفقیت اعمال شد"), false);
        BA ba = processBA;
        kashf kashfVar = mostCurrent._kashf;
        Common.StartActivity(ba, kashf.getObject());
        mostCurrent._activity.Finish();
        return "";
    }

    public static String _fontsize_valuechanged(int i, boolean z) throws Exception {
        mostCurrent._label4.setTextSize(i);
        mostCurrent._label5.setText(BA.ObjectToCharSequence(Integer.valueOf(i)));
        return "";
    }

    public static String _fonttype_itemclick(int i, Object obj) throws Exception {
        if (i == 0) {
            LabelWrapper labelWrapper = mostCurrent._label4;
            TypefaceWrapper typefaceWrapper = Common.Typeface;
            labelWrapper.setTypeface(TypefaceWrapper.LoadFromAssets("BYEKAN.TTF"));
        }
        if (i == 1) {
            LabelWrapper labelWrapper2 = mostCurrent._label4;
            TypefaceWrapper typefaceWrapper2 = Common.Typeface;
            labelWrapper2.setTypeface(TypefaceWrapper.LoadFromAssets("BJADIDBD.TTF"));
        }
        if (i == 2) {
            LabelWrapper labelWrapper3 = mostCurrent._label4;
            TypefaceWrapper typefaceWrapper3 = Common.Typeface;
            labelWrapper3.setTypeface(TypefaceWrapper.LoadFromAssets("BTITRBD.TTF"));
        }
        if (i == 3) {
            LabelWrapper labelWrapper4 = mostCurrent._label4;
            TypefaceWrapper typefaceWrapper4 = Common.Typeface;
            labelWrapper4.setTypeface(TypefaceWrapper.LoadFromAssets("BZAR.TTF"));
        }
        if (i == 4) {
            LabelWrapper labelWrapper5 = mostCurrent._label4;
            TypefaceWrapper typefaceWrapper5 = Common.Typeface;
            labelWrapper5.setTypeface(TypefaceWrapper.LoadFromAssets("BELHAM.TTF"));
            return "";
        }
        return "";
    }

    public static String _globals() throws Exception {
        mostCurrent._color = new InputDialog.ColorPickerDialog();
        mostCurrent._fontsize = new SeekBarWrapper();
        mostCurrent._fonttype = new SpinnerWrapper();
        mostCurrent._label4 = new LabelWrapper();
        mostCurrent._label5 = new LabelWrapper();
        mostCurrent._btncolor = new ButtonWrapper();
        mostCurrent._label1 = new LabelWrapper();
        mostCurrent._label2 = new LabelWrapper();
        mostCurrent._btnsave = new ButtonWrapper();
        return "";
    }

    public static String _process_globals() throws Exception {
        _font = "";
        _size = 0;
        return "";
    }
}
