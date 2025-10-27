package ir.Radan.MetaP;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.B4AActivity;
import anywheresoftware.b4a.B4AMenuItem;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.Msgbox;
import anywheresoftware.b4a.ariagplib.AriaMarkets;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.keywords.constants.Colors;
import anywheresoftware.b4a.keywords.constants.DialogResponse;
import anywheresoftware.b4a.keywords.constants.TypefaceWrapper;
import anywheresoftware.b4a.object.XmlLayoutBuilder;
import anywheresoftware.b4a.objects.ActivityWrapper;
import anywheresoftware.b4a.objects.ButtonWrapper;
import anywheresoftware.b4a.objects.ServiceHelper;
import anywheresoftware.b4a.objects.ViewWrapper;
import anywheresoftware.b4a.objects.drawable.BitmapDrawable;
import anywheresoftware.b4a.phone.Phone;
import anywheresoftware.b4a.sql.SQL;
import b4a.example.httputils2service;
import b4a.example.irpermissions;
import com.porya.bottomdialog.Porya_CustomBottomDialog;
import de.amberhome.appcompat.toolbarmenuexample.parsrtltoolbar;
import de.amberhome.objects.appcompat.ACSearchViewWrapper;
import de.amberhome.objects.appcompat.ACToolbarLightWrapper;
import de.donmanfred.MaterialDialogBuilder;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import wrap.Wrap;

/* loaded from: classes.dex */
public class main extends AppCompatActivity implements B4AActivity {
    static boolean afterFirstLayout = false;
    public static final boolean fullScreen = false;
    public static final boolean includeTitle = true;
    public static main mostCurrent;
    public static WeakReference<Activity> previousOne;
    public static BA processBA;
    ActivityWrapper _activity;
    BA activityBA;

    /* renamed from: layout, reason: collision with root package name */
    BALayout f23layout;
    ArrayList<B4AMenuItem> menuItems;
    static boolean isFirst = true;
    private static boolean processGlobalsRun = false;
    public static SQL _sql = null;
    public static SQL.CursorWrapper _cur = null;
    public static String _tts = "";
    private Boolean onKeySubExist = null;
    private Boolean onKeyUpSubExist = null;
    public Common __c = null;
    public ACToolbarLightWrapper _toolbar = null;
    public ButtonWrapper _btn_meta = null;
    public Porya_CustomBottomDialog _p1 = null;
    public httputils2service _httputils2service = null;
    public starter _starter = null;
    public list _list = null;
    public content _content = null;
    public list2 _list2 = null;
    public list3 _list3 = null;

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.BaseFragmentActivityGingerbread, android.app.Activity
    public void onCreate(Bundle bundle) throws SecurityException {
        Activity activity;
        super.onCreate(bundle);
        if (isFirst) {
            processBA = new BA(getApplicationContext(), null, null, "ir.Radan.MetaP", "ir.Radan.MetaP.main");
            processBA.loadHtSubs(getClass());
            BALayout.setDeviceScale(getApplicationContext().getResources().getDisplayMetrics().density);
        } else if (previousOne != null && (activity = previousOne.get()) != null && activity != this) {
            BA.LogInfo("Killing previous instance (main).");
            activity.finish();
        }
        processBA.runHook("oncreate", this, null);
        mostCurrent = this;
        processBA.sharedProcessBA.activityBA = null;
        this.f23layout = new BALayout(this);
        setContentView(this.f23layout);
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
            if (!main.afterFirstLayout && main.mostCurrent != null) {
                if (main.mostCurrent.f23layout.getWidth() == 0) {
                    BA.handler.postDelayed(this, 5L);
                    return;
                }
                main.mostCurrent.f23layout.getLayoutParams().height = main.mostCurrent.f23layout.getHeight();
                main.mostCurrent.f23layout.getLayoutParams().width = main.mostCurrent.f23layout.getWidth();
                main.afterFirstLayout = true;
                main.mostCurrent.afterFirstLayout();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void afterFirstLayout() {
        if (this == mostCurrent) {
            this.activityBA = new BA(this, this.f23layout, processBA, "ir.Radan.MetaP", "ir.Radan.MetaP.main");
            processBA.sharedProcessBA.activityBA = new WeakReference<>(this.activityBA);
            ViewWrapper.lastId = 0;
            this._activity = new ActivityWrapper(this.activityBA, "activity");
            Msgbox.isDismissing = false;
            if (BA.isShellModeRuntimeCheck(processBA)) {
                if (isFirst) {
                    processBA.raiseEvent2(null, true, "SHELL", false, new Object[0]);
                }
                processBA.raiseEvent2(null, true, "CREATE", true, "ir.Radan.MetaP.main", processBA, this.activityBA, this._activity, Float.valueOf(Common.Density), mostCurrent);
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

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        processBA.runHook("onstart", this, null);
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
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
            main.processBA.raiseEventFromUI(menuItem.getTitle(), this.eventName + "_click", new Object[0]);
            return true;
        }
    }

    public static Class<?> getObject() {
        return main.class;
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

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        processBA.runHook("onnewintent", this, new Object[]{intent});
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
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

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        previousOne = null;
        processBA.runHook("ondestroy", this, null);
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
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

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        processBA.onActivityResult(i, i2, intent);
        processBA.runHook("onactivityresult", this, new Object[]{Integer.valueOf(i), Integer.valueOf(i2)});
    }

    private static void initializeGlobals() {
        processBA.raiseEvent2(null, true, "globals", false, (Object[]) null);
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity, android.support.v4.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        for (int i2 = 0; i2 < strArr.length; i2++) {
            Object[] objArr = new Object[2];
            objArr[0] = strArr[i2];
            objArr[1] = Boolean.valueOf(iArr[i2] == 0);
            processBA.raiseEventFromDifferentThread(null, null, 0, "activity_permissionresult", true, objArr);
        }
    }

    public static boolean isAnyActivityVisible() {
        return (list2.mostCurrent != null) | false | (mostCurrent != null) | (list.mostCurrent != null) | (content.mostCurrent != null) | (list3.mostCurrent != null);
    }

    public static String _activity_create(boolean z) throws Exception {
        new Phone();
        if (Phone.getSdkVersion() >= 19) {
            Wrap wrap2 = new Wrap();
            wrap2.Initialize(mostCurrent.activityBA);
            wrap2.setStatusBarColor(-16760779);
        }
        mostCurrent._activity.LoadLayout("l1", mostCurrent.activityBA);
        mostCurrent._toolbar.SetAsActionBar(mostCurrent.activityBA);
        mostCurrent._toolbar.setTitleTextColor(-1315861);
        mostCurrent._toolbar.setSubTitleTextColor(-1315861);
        mostCurrent._toolbar.setColor(-16760779);
        mostCurrent._toolbar.setElevation(Common.DipToCurrent(5));
        mostCurrent._toolbar.setHeight(Common.DipToCurrent(56));
        ACSearchViewWrapper aCSearchViewWrapper = new ACSearchViewWrapper();
        aCSearchViewWrapper.Initialize(mostCurrent.activityBA, "search");
        mostCurrent._toolbar.setTitle(BA.ObjectToCharSequence("اسرار متافیزیک"));
        parsrtltoolbar parsrtltoolbarVar = new parsrtltoolbar();
        ACToolbarLightWrapper aCToolbarLightWrapper = mostCurrent._toolbar;
        TypefaceWrapper typefaceWrapper = new TypefaceWrapper();
        TypefaceWrapper typefaceWrapper2 = Common.Typeface;
        TypefaceWrapper typefaceWrapper3 = (TypefaceWrapper) AbsObjectWrapper.ConvertToWrapper(typefaceWrapper, TypefaceWrapper.LoadFromAssets("iransansweb(fanum)_bold.ttf"));
        Colors colors = Common.Colors;
        parsrtltoolbarVar._initacsearchviewlight(aCToolbarLightWrapper, aCSearchViewWrapper, 15.0f, typefaceWrapper3, -1);
        ACToolbarLightWrapper aCToolbarLightWrapper2 = mostCurrent._toolbar;
        TypefaceWrapper typefaceWrapper4 = new TypefaceWrapper();
        TypefaceWrapper typefaceWrapper5 = Common.Typeface;
        TypefaceWrapper typefaceWrapper6 = (TypefaceWrapper) AbsObjectWrapper.ConvertToWrapper(typefaceWrapper4, TypefaceWrapper.LoadFromAssets("iransansweb(fanum)_bold.ttf"));
        Colors colors2 = Common.Colors;
        parsrtltoolbarVar._titleactoolbarlight(aCToolbarLightWrapper2, 22.0f, typefaceWrapper6, -1);
        XmlLayoutBuilder xmlLayoutBuilder = new XmlLayoutBuilder();
        BitmapDrawable bitmapDrawable = new BitmapDrawable();
        bitmapDrawable.setObject((android.graphics.drawable.BitmapDrawable) xmlLayoutBuilder.GetDrawable("ic_info"));
        mostCurrent._activity.AddMenuItem3(BA.ObjectToCharSequence("Info"), "Info", bitmapDrawable.getBitmap(), true);
        irpermissions irpermissionsVar = new irpermissions();
        irpermissionsVar._initialize(processBA);
        if (!irpermissionsVar._checkpermission("android.permission.WRITE_EXTERNAL_STORAGE")) {
            irpermissionsVar._requestpermission("android.permission.WRITE_EXTERNAL_STORAGE");
            return "";
        }
        return "";
    }

    public static boolean _activity_keypress(int i) throws Exception {
        int iMsgbox2 = Common.Msgbox2(BA.ObjectToCharSequence("آیا قصد خروج از برنامه را دارید؟ لطفا در کافه بازار با نظرات خود ما را همراهی کنید."), BA.ObjectToCharSequence("خروج از برنامه"), "ثبت نظر", "فعلا نه", "بله", (Bitmap) Common.Null, mostCurrent.activityBA);
        DialogResponse dialogResponse = Common.DialogResponse;
        if (iMsgbox2 == -2) {
            mostCurrent._activity.Finish();
        }
        DialogResponse dialogResponse2 = Common.DialogResponse;
        if (iMsgbox2 == -1) {
            try {
                new AriaMarkets().Cafebazaar_SafheNazar("ir.Radan.MetaP");
                return false;
            } catch (Exception e) {
                processBA.setLastException(e);
                Common.Msgbox(BA.ObjectToCharSequence("اپلیکیشن بازار نصب نیست"), BA.ObjectToCharSequence("خطا"), mostCurrent.activityBA);
                return false;
            }
        }
        return false;
    }

    public static String _activity_pause(boolean z) throws Exception {
        return "";
    }

    public static String _activity_resume() throws Exception {
        return "";
    }

    public static String _btn_man_click() throws Exception {
        MaterialDialogBuilder materialDialogBuilder = new MaterialDialogBuilder();
        materialDialogBuilder.Initialize(mostCurrent.activityBA, "md9");
        materialDialogBuilder.title(BA.ObjectToCharSequence("منابع"));
        materialDialogBuilder.content(BA.ObjectToCharSequence("پایگاه اطلاع رسانی حوزه نت , وبسایت شگفتی ها"));
        Colors colors = Common.Colors;
        materialDialogBuilder.contentColor(-16777216);
        Colors colors2 = Common.Colors;
        materialDialogBuilder.titleColor(-16777216);
        TypefaceWrapper typefaceWrapper = Common.Typeface;
        Typeface typefaceLoadFromAssets = TypefaceWrapper.LoadFromAssets("iransansweb(fanum)_bold.ttf");
        TypefaceWrapper typefaceWrapper2 = Common.Typeface;
        materialDialogBuilder.typeface(typefaceLoadFromAssets, TypefaceWrapper.LoadFromAssets("iransansweb(fanum)_ultralight.ttf"));
        materialDialogBuilder.positiveText(BA.ObjectToCharSequence("خُب"));
        Colors colors3 = Common.Colors;
        materialDialogBuilder.buttonRippleColor(Colors.RGB(14, 100, 155));
        Colors colors4 = Common.Colors;
        materialDialogBuilder.positiveColor(Colors.RGB(14, 100, 155));
        Colors colors5 = Common.Colors;
        materialDialogBuilder.negativeColor(Colors.RGB(14, 100, 155));
        materialDialogBuilder.show();
        return "";
    }

    public static String _btn_medi_click() throws Exception {
        BA ba = mostCurrent.activityBA;
        list2 list2Var = mostCurrent._list2;
        Common.StartActivity(ba, list2.getObject());
        return "";
    }

    public static String _btn_meta_click() throws Exception {
        BA ba = mostCurrent.activityBA;
        list listVar = mostCurrent._list;
        Common.StartActivity(ba, list.getObject());
        return "";
    }

    public static String _btn_re_click() throws Exception {
        BA ba = mostCurrent.activityBA;
        list3 list3Var = mostCurrent._list3;
        Common.StartActivity(ba, list3.getObject());
        return "";
    }

    public static String _globals() throws Exception {
        mostCurrent._toolbar = new ACToolbarLightWrapper();
        mostCurrent._btn_meta = new ButtonWrapper();
        mostCurrent._p1 = new Porya_CustomBottomDialog();
        main mainVar = mostCurrent;
        _tts = "";
        return "";
    }

    public static String _info_click() throws Exception {
        MaterialDialogBuilder materialDialogBuilder = new MaterialDialogBuilder();
        materialDialogBuilder.Initialize(mostCurrent.activityBA, "md9");
        materialDialogBuilder.title(BA.ObjectToCharSequence("درباره "));
        materialDialogBuilder.content(BA.ObjectToCharSequence("طراحـی و توسعـه توسـط تیـم نادیاسـ"));
        Colors colors = Common.Colors;
        materialDialogBuilder.contentColor(-16777216);
        Colors colors2 = Common.Colors;
        materialDialogBuilder.titleColor(-16777216);
        TypefaceWrapper typefaceWrapper = Common.Typeface;
        Typeface typefaceLoadFromAssets = TypefaceWrapper.LoadFromAssets("iransansweb(fanum)_bold.ttf");
        TypefaceWrapper typefaceWrapper2 = Common.Typeface;
        materialDialogBuilder.typeface(typefaceLoadFromAssets, TypefaceWrapper.LoadFromAssets("iransansweb(fanum)_ultralight.ttf"));
        materialDialogBuilder.positiveText(BA.ObjectToCharSequence("خُب"));
        Colors colors3 = Common.Colors;
        materialDialogBuilder.buttonRippleColor(Colors.RGB(14, 100, 155));
        Colors colors4 = Common.Colors;
        materialDialogBuilder.positiveColor(Colors.RGB(14, 100, 155));
        Colors colors5 = Common.Colors;
        materialDialogBuilder.negativeColor(Colors.RGB(14, 100, 155));
        materialDialogBuilder.show();
        return "";
    }

    public static void initializeProcessGlobals() {
        if (!processGlobalsRun) {
            processGlobalsRun = true;
            try {
                httputils2service._process_globals();
                _process_globals();
                starter._process_globals();
                list._process_globals();
                content._process_globals();
                list2._process_globals();
                list3._process_globals();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static String _process_globals() throws Exception {
        _sql = new SQL();
        _cur = new SQL.CursorWrapper();
        return "";
    }
}
