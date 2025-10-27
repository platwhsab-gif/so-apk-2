package ir.Radan.MetaP;

import android.app.Activity;
import android.content.Intent;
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
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.keywords.constants.Colors;
import anywheresoftware.b4a.keywords.constants.Gravity;
import anywheresoftware.b4a.keywords.constants.TypefaceWrapper;
import anywheresoftware.b4a.objects.ActivityWrapper;
import anywheresoftware.b4a.objects.ImageViewWrapper;
import anywheresoftware.b4a.objects.LabelWrapper;
import anywheresoftware.b4a.objects.ServiceHelper;
import anywheresoftware.b4a.objects.ViewWrapper;
import anywheresoftware.b4a.objects.streams.File;
import anywheresoftware.b4a.phone.Phone;
import anywheresoftware.b4a.sql.SQL;
import b4a.example.httputils2service;
import com.cjj.CircleProgressBar;
import de.amberhome.appcompat.toolbarmenuexample.parsrtltoolbar;
import de.amberhome.objects.appcompat.ACSearchViewWrapper;
import de.amberhome.objects.appcompat.ACToolbarLightWrapper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import wir.hitex.recycler.Hitex_RecyclerListView;
import wrap.Wrap;

/* loaded from: classes.dex */
public class list2 extends AppCompatActivity implements B4AActivity {
    static boolean afterFirstLayout = false;
    public static final boolean fullScreen = false;
    public static final boolean includeTitle = true;
    public static list2 mostCurrent;
    public static WeakReference<Activity> previousOne;
    public static BA processBA;
    ActivityWrapper _activity;
    BA activityBA;

    /* renamed from: layout, reason: collision with root package name */
    BALayout f21layout;
    ArrayList<B4AMenuItem> menuItems;
    static boolean isFirst = true;
    private static boolean processGlobalsRun = false;
    public static SQL _sql1 = null;
    public static SQL.CursorWrapper _cur = null;
    public static SQL.CursorWrapper _curr = null;
    public static String _titles = "";
    public static String _context = "";
    private Boolean onKeySubExist = null;
    private Boolean onKeyUpSubExist = null;
    public Common __c = null;
    public ACToolbarLightWrapper _toolbar = null;
    public Hitex_RecyclerListView _rlv = null;
    public TypefaceWrapper _font1 = null;
    public TypefaceWrapper _font2 = null;
    public httputils2service _httputils2service = null;
    public main _main = null;
    public starter _starter = null;
    public list _list = null;
    public content _content = null;
    public list3 _list3 = null;

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.BaseFragmentActivityGingerbread, android.app.Activity
    public void onCreate(Bundle bundle) throws SecurityException {
        Activity activity;
        super.onCreate(bundle);
        if (isFirst) {
            processBA = new BA(getApplicationContext(), null, null, "ir.Radan.MetaP", "ir.Radan.MetaP.list2");
            processBA.loadHtSubs(getClass());
            BALayout.setDeviceScale(getApplicationContext().getResources().getDisplayMetrics().density);
        } else if (previousOne != null && (activity = previousOne.get()) != null && activity != this) {
            BA.LogInfo("Killing previous instance (list2).");
            activity.finish();
        }
        processBA.runHook("oncreate", this, null);
        mostCurrent = this;
        processBA.sharedProcessBA.activityBA = null;
        this.f21layout = new BALayout(this);
        setContentView(this.f21layout);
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
            if (!list2.afterFirstLayout && list2.mostCurrent != null) {
                if (list2.mostCurrent.f21layout.getWidth() == 0) {
                    BA.handler.postDelayed(this, 5L);
                    return;
                }
                list2.mostCurrent.f21layout.getLayoutParams().height = list2.mostCurrent.f21layout.getHeight();
                list2.mostCurrent.f21layout.getLayoutParams().width = list2.mostCurrent.f21layout.getWidth();
                list2.afterFirstLayout = true;
                list2.mostCurrent.afterFirstLayout();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void afterFirstLayout() {
        if (this == mostCurrent) {
            this.activityBA = new BA(this, this.f21layout, processBA, "ir.Radan.MetaP", "ir.Radan.MetaP.list2");
            processBA.sharedProcessBA.activityBA = new WeakReference<>(this.activityBA);
            ViewWrapper.lastId = 0;
            this._activity = new ActivityWrapper(this.activityBA, "activity");
            Msgbox.isDismissing = false;
            if (BA.isShellModeRuntimeCheck(processBA)) {
                if (isFirst) {
                    processBA.raiseEvent2(null, true, "SHELL", false, new Object[0]);
                }
                processBA.raiseEvent2(null, true, "CREATE", true, "ir.Radan.MetaP.list2", processBA, this.activityBA, this._activity, Float.valueOf(Common.Density), mostCurrent);
                this._activity.reinitializeForShell(this.activityBA, "activity");
            }
            initializeProcessGlobals();
            initializeGlobals();
            BA.LogInfo("** Activity (list2) Create, isFirst = " + isFirst + " **");
            processBA.raiseEvent2(null, true, "activity_create", false, Boolean.valueOf(isFirst));
            isFirst = false;
            if (this == mostCurrent) {
                processBA.setActivityPaused(false);
                BA.LogInfo("** Activity (list2) Resume **");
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
            list2.processBA.raiseEventFromUI(menuItem.getTitle(), this.eventName + "_click", new Object[0]);
            return true;
        }
    }

    public static Class<?> getObject() {
        return list2.class;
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
            Boolean bool = (Boolean) list2.processBA.raiseEvent2(list2.this._activity, false, "activity_keypress", false, Integer.valueOf(i));
            if (bool == null || bool.booleanValue()) {
                return true;
            }
            if (i != 4) {
                return false;
            }
            list2.this.finish();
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
            BA.LogInfo("** Activity (list2) Pause, UserClosed = " + this.activityBA.activity.isFinishing() + " **");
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
            if (list2.mostCurrent != null && list2.mostCurrent == this.activity.get()) {
                list2.processBA.setActivityPaused(false);
                BA.LogInfo("** Activity (list2) Resume **");
                list2.processBA.raiseEvent(list2.mostCurrent._activity, "activity_resume", (Object[]) null);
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

    public static void initializeProcessGlobals() {
        try {
            Class.forName(BA.applicationContext.getPackageName() + ".main").getMethod("initializeProcessGlobals", new Class[0]).invoke(null, null);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static String _activity_create(boolean z) throws Exception {
        new Phone();
        if (Phone.getSdkVersion() >= 19) {
            Wrap wrap2 = new Wrap();
            wrap2.Initialize(mostCurrent.activityBA);
            wrap2.setStatusBarColor(-16760779);
        }
        mostCurrent._activity.LoadLayout("Fehrest", mostCurrent.activityBA);
        mostCurrent._toolbar.SetAsActionBar(mostCurrent.activityBA);
        mostCurrent._toolbar.setTitleTextColor(-1315861);
        mostCurrent._toolbar.setSubTitleTextColor(-1315861);
        mostCurrent._toolbar.setColor(-16760779);
        mostCurrent._toolbar.setElevation(Common.DipToCurrent(5));
        mostCurrent._toolbar.setHeight(Common.DipToCurrent(56));
        ACSearchViewWrapper aCSearchViewWrapper = new ACSearchViewWrapper();
        aCSearchViewWrapper.Initialize(mostCurrent.activityBA, "search");
        mostCurrent._toolbar.setTitle(BA.ObjectToCharSequence("فهرست مطالب"));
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
        mostCurrent._activity.setColor(CircleProgressBar.DEFAULT_CIRCLE_BG_LIGHT);
        Hitex_RecyclerListView hitex_RecyclerListView = mostCurrent._rlv;
        Gravity gravity = Common.Gravity;
        hitex_RecyclerListView.setGravity(5);
        File file = Common.File;
        File file2 = Common.File;
        if (!File.Exists(File.getDirInternal(), "mp.db")) {
            File file3 = Common.File;
            File file4 = Common.File;
            String dirAssets = File.getDirAssets();
            File file5 = Common.File;
            File.Copy(dirAssets, "mp.db", File.getDirInternal(), "mp.db");
        }
        SQL sql = _sql1;
        File file6 = Common.File;
        sql.Initialize(File.getDirInternal(), "mp.db", true);
        _cur.setObject(_sql1.ExecQuery("SELECT * FROM medi"));
        int rowCount = _cur.getRowCount() - 1;
        for (int i = 0; i <= rowCount; i = i + 0 + 1) {
            _cur.setPosition(i);
            Hitex_RecyclerListView hitex_RecyclerListView2 = mostCurrent._rlv;
            String strGetString = _cur.GetString("title");
            File file7 = Common.File;
            File file8 = Common.File;
            hitex_RecyclerListView2.AddTwoLinesAndImage2(strGetString, "مدیتیشن", File.Combine(File.getDirAssets(), "logo.png"), Integer.valueOf(_cur.GetInt("id")));
        }
        _cur.Close();
        mostCurrent._rlv.FastScroller();
        mostCurrent._rlv.Show(mostCurrent._rlv.ANIMATION_ALPHAIN, 1000, false);
        return "";
    }

    public static String _activity_pause(boolean z) throws Exception {
        return "";
    }

    public static String _activity_resume() throws Exception {
        return "";
    }

    public static String _globals() throws Exception {
        mostCurrent._toolbar = new ACToolbarLightWrapper();
        mostCurrent._rlv = new Hitex_RecyclerListView();
        mostCurrent._font1 = new TypefaceWrapper();
        TypefaceWrapper typefaceWrapper = mostCurrent._font1;
        TypefaceWrapper typefaceWrapper2 = Common.Typeface;
        typefaceWrapper.setObject(TypefaceWrapper.LoadFromAssets("iransansweb(fanum)_bold.ttf"));
        mostCurrent._font2 = new TypefaceWrapper();
        TypefaceWrapper typefaceWrapper3 = mostCurrent._font2;
        TypefaceWrapper typefaceWrapper4 = Common.Typeface;
        typefaceWrapper3.setObject(TypefaceWrapper.LoadFromAssets("iransansweb(fanum)_ultralight.ttf"));
        list2 list2Var = mostCurrent;
        _titles = "";
        list2 list2Var2 = mostCurrent;
        _context = "";
        return "";
    }

    public static String _process_globals() throws Exception {
        _sql1 = new SQL();
        _cur = new SQL.CursorWrapper();
        _curr = new SQL.CursorWrapper();
        return "";
    }

    public static String _rlv_itemclick(int i, String str, Object obj) throws Exception {
        _curr.setObject(_sql1.ExecQuery("SELECT title,content FROM medi WHERE id='" + BA.ObjectToString(obj) + "'"));
        _curr.setPosition(0);
        list2 list2Var = mostCurrent;
        _titles = _curr.GetString("title");
        list2 list2Var2 = mostCurrent;
        _context = _curr.GetString("content");
        BA ba = mostCurrent.activityBA;
        content contentVar = mostCurrent._content;
        Common.CallSubDelayed2(ba, content.getObject(), "TitleSu", str);
        BA ba2 = mostCurrent.activityBA;
        content contentVar2 = mostCurrent._content;
        Class<?> object = content.getObject();
        list2 list2Var3 = mostCurrent;
        Common.CallSubDelayed2(ba2, object, "TextSu", _context);
        BA ba3 = mostCurrent.activityBA;
        content contentVar3 = mostCurrent._content;
        Common.StartActivity(ba3, content.getObject());
        return "";
    }

    public static String _rlv_twolinesandimage(LabelWrapper labelWrapper, LabelWrapper labelWrapper2, ImageViewWrapper imageViewWrapper) throws Exception {
        labelWrapper.setTextSize(16.0f);
        labelWrapper.setTypeface(mostCurrent._font1.getObject());
        labelWrapper2.setTypeface(mostCurrent._font2.getObject());
        labelWrapper2.setTextSize(14.0f);
        return "";
    }
}
