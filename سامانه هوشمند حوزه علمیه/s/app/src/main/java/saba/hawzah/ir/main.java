package saba.hawzah.ir;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import anywheresoftware.b4a.B4AActivity;
import anywheresoftware.b4a.B4AMenuItem;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.Msgbox;
import anywheresoftware.b4a.agraham.reflection.Reflection;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.objects.ActivityWrapper;
import anywheresoftware.b4a.objects.AnimationWrapper;
import anywheresoftware.b4a.objects.NotificationWrapper;
import anywheresoftware.b4a.objects.ServiceHelper;
import anywheresoftware.b4a.objects.Timer;
import anywheresoftware.b4a.objects.ViewWrapper;
import anywheresoftware.b4a.objects.streams.File;
import anywheresoftware.b4a.phone.Phone;
import anywheresoftware.b4a.samples.httputils2.httputils2service;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class main extends Activity implements B4AActivity {
    static boolean afterFirstLayout = false;
    public static final boolean fullScreen = true;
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
    public static Phone.PhoneWakeState _pw = null;
    public static Timer _timer1 = null;
    private Boolean onKeySubExist = null;
    private Boolean onKeyUpSubExist = null;
    public Common __c = null;
    public NotificationWrapper _n1 = null;
    public AnimationWrapper _btnanim = null;
    public httputils2service _httputils2service = null;
    public starter _starter = null;
    public homefree _homefree = null;
    public home _home = null;
    public p9 _p9 = null;
    public p3 _p3 = null;
    public p10 _p10 = null;
    public samin _samin = null;
    public p4 _p4 = null;
    public p1 _p1 = null;
    public p5 _p5 = null;
    public p8 _p8 = null;
    public p2 _p2 = null;
    public p6 _p6 = null;
    public p7 _p7 = null;
    public mataleb _mataleb = null;
    public call _call = null;
    public search _search = null;
    public nemonesoal _nemonesoal = null;
    public maraje _maraje = null;
    public amozesh _amozesh = null;
    public fav _fav = null;
    public manteghspinner _manteghspinner = null;
    public sarfspinner _sarfspinner = null;
    public nahvspinner _nahvspinner = null;
    public ahkamspinner _ahkamspinner = null;
    public otherspinner _otherspinner = null;
    public setting1 _setting1 = null;
    public code _code = null;
    public ganjine _ganjine = null;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) throws SecurityException {
        Activity activity;
        super.onCreate(bundle);
        mostCurrent = this;
        if (processBA == null) {
            processBA = new BA(getApplicationContext(), null, null, "saba.hawzah.ir", "saba.hawzah.ir.main");
            processBA.loadHtSubs(getClass());
            BALayout.setDeviceScale(getApplicationContext().getResources().getDisplayMetrics().density);
        } else if (previousOne != null && (activity = previousOne.get()) != null && activity != this) {
            BA.LogInfo("Killing previous instance (main).");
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
            this.activityBA = new BA(this, this.layout, processBA, "saba.hawzah.ir", "saba.hawzah.ir.main");
            processBA.sharedProcessBA.activityBA = new WeakReference<>(this.activityBA);
            ViewWrapper.lastId = 0;
            this._activity = new ActivityWrapper(this.activityBA, "activity");
            Msgbox.isDismissing = false;
            if (BA.isShellModeRuntimeCheck(processBA)) {
                if (isFirst) {
                    processBA.raiseEvent2(null, true, "SHELL", false, new Object[0]);
                }
                processBA.raiseEvent2(null, true, "CREATE", true, "saba.hawzah.ir.main", processBA, this.activityBA, this._activity, Float.valueOf(Common.Density), mostCurrent);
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
            BA.LogInfo("** Activity (main) Pause, UserClosed = " + this.activityBA.activity.isFinishing() + " **");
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

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        for (int i2 = 0; i2 < strArr.length; i2++) {
            Object[] objArr = new Object[2];
            objArr[0] = strArr[i2];
            objArr[1] = Boolean.valueOf(iArr[i2] == 0);
            processBA.raiseEventFromDifferentThread(null, null, 0, "activity_permissionresult", true, objArr);
        }
    }

    public static boolean isAnyActivityVisible() {
        return (setting1.mostCurrent != null) | false | (mostCurrent != null) | (homefree.mostCurrent != null) | (home.mostCurrent != null) | (p9.mostCurrent != null) | (p3.mostCurrent != null) | (p10.mostCurrent != null) | (samin.mostCurrent != null) | (p4.mostCurrent != null) | (p1.mostCurrent != null) | (p5.mostCurrent != null) | (p8.mostCurrent != null) | (p2.mostCurrent != null) | (p6.mostCurrent != null) | (p7.mostCurrent != null) | (mataleb.mostCurrent != null) | (call.mostCurrent != null) | (search.mostCurrent != null) | (nemonesoal.mostCurrent != null) | (maraje.mostCurrent != null) | (amozesh.mostCurrent != null) | (fav.mostCurrent != null) | (manteghspinner.mostCurrent != null) | (sarfspinner.mostCurrent != null) | (nahvspinner.mostCurrent != null) | (ahkamspinner.mostCurrent != null) | (otherspinner.mostCurrent != null) | (ganjine.mostCurrent != null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String _activity_create(boolean z) throws Exception {
        mostCurrent._activity.LoadLayout("LMain", mostCurrent.activityBA);
        mostCurrent._btnanim.InitializeScaleCenter(mostCurrent.activityBA, "", 0.0f, 0.0f, 1.0f, 1.0f, (View) mostCurrent._activity.getObject());
        mostCurrent._btnanim.setDuration(500L);
        mostCurrent._btnanim.Start((View) mostCurrent._activity.getObject());
        Phone.PhoneWakeState phoneWakeState = _pw;
        Phone.PhoneWakeState.KeepAlive(processBA, true);
        _timer1.Initialize(processBA, "timer1", 5000L);
        _timer1.setEnabled(true);
        mostCurrent._n1.Initialize();
        mostCurrent._n1.setIcon("icon");
        NotificationWrapper notificationWrapper = mostCurrent._n1;
        BA ba = processBA;
        CharSequence charSequenceObjectToCharSequence = BA.ObjectToCharSequence("سامانه هوشمند حوزه علمیه (غیر رسمی)");
        CharSequence charSequenceObjectToCharSequence2 = BA.ObjectToCharSequence("با دادن نظر و امتیاز به برنامه ما را در تولید نسخه های بعدی این برنامه یاری دهید");
        homefree homefreeVar = mostCurrent._homefree;
        notificationWrapper.SetInfoNew(ba, charSequenceObjectToCharSequence, charSequenceObjectToCharSequence2, homefree.getObject());
        mostCurrent._n1.Notify(1);
        _setanimation("file2", "file3");
        if (z) {
            StringBuilder sb = new StringBuilder();
            File file = Common.File;
            sb.append(File.getDirDefaultExternal()).append("/hawzah").toString();
            StringBuilder sb2 = new StringBuilder();
            File file2 = Common.File;
            sb2.append(File.getDirDefaultExternal()).append("/hawzah/1").toString();
            StringBuilder sb3 = new StringBuilder();
            File file3 = Common.File;
            sb3.append(File.getDirDefaultExternal()).append("/hawzah/2").toString();
            StringBuilder sb4 = new StringBuilder();
            File file4 = Common.File;
            sb4.append(File.getDirDefaultExternal()).append("/hawzah/3").toString();
            StringBuilder sb5 = new StringBuilder();
            File file5 = Common.File;
            sb5.append(File.getDirDefaultExternal()).append("/hawzah/4").toString();
            StringBuilder sb6 = new StringBuilder();
            File file6 = Common.File;
            sb6.append(File.getDirDefaultExternal()).append("/hawzah/5").toString();
            StringBuilder sb7 = new StringBuilder();
            File file7 = Common.File;
            sb7.append(File.getDirDefaultExternal()).append("/hawzah/6").toString();
            StringBuilder sb8 = new StringBuilder();
            File file8 = Common.File;
            sb8.append(File.getDirDefaultExternal()).append("/hawzah/7").toString();
            StringBuilder sb9 = new StringBuilder();
            File file9 = Common.File;
            sb9.append(File.getDirDefaultExternal()).append("/hawzah/8").toString();
            StringBuilder sb10 = new StringBuilder();
            File file10 = Common.File;
            sb10.append(File.getDirDefaultExternal()).append("/hawzah/9").toString();
            StringBuilder sb11 = new StringBuilder();
            File file11 = Common.File;
            String string = sb11.append(File.getDirDefaultExternal()).append("/hawzah/10").toString();
            File file12 = Common.File;
            if (!File.Exists(string, "")) {
                File file13 = Common.File;
                File file14 = Common.File;
                File.MakeDir(File.getDirDefaultExternal(), "hawzah");
                File file15 = Common.File;
                File file16 = Common.File;
                File.MakeDir(File.getDirDefaultExternal(), "hawzah/1");
                File file17 = Common.File;
                File file18 = Common.File;
                File.MakeDir(File.getDirDefaultExternal(), "hawzah/2");
                File file19 = Common.File;
                File file20 = Common.File;
                File.MakeDir(File.getDirDefaultExternal(), "hawzah/3");
                File file21 = Common.File;
                File file22 = Common.File;
                File.MakeDir(File.getDirDefaultExternal(), "hawzah/4");
                File file23 = Common.File;
                File file24 = Common.File;
                File.MakeDir(File.getDirDefaultExternal(), "hawzah/5");
                File file25 = Common.File;
                File file26 = Common.File;
                File.MakeDir(File.getDirDefaultExternal(), "hawzah/6");
                File file27 = Common.File;
                File file28 = Common.File;
                File.MakeDir(File.getDirDefaultExternal(), "hawzah/7");
                File file29 = Common.File;
                File file30 = Common.File;
                File.MakeDir(File.getDirDefaultExternal(), "hawzah/8");
                File file31 = Common.File;
                File file32 = Common.File;
                File.MakeDir(File.getDirDefaultExternal(), "hawzah/9");
                File file33 = Common.File;
                File file34 = Common.File;
                File.MakeDir(File.getDirDefaultExternal(), "hawzah/10");
                return "";
            }
            return "";
        }
        return "";
    }

    public static String _activity_pause(boolean z) throws Exception {
        mostCurrent._activity.Finish();
        return "";
    }

    public static String _activity_resume() throws Exception {
        return "";
    }

    public static String _globals() throws Exception {
        mostCurrent._n1 = new NotificationWrapper();
        mostCurrent._btnanim = new AnimationWrapper();
        return "";
    }

    public static void initializeProcessGlobals() {
        if (!processGlobalsRun) {
            processGlobalsRun = true;
            try {
                httputils2service._process_globals();
                _process_globals();
                starter._process_globals();
                homefree._process_globals();
                home._process_globals();
                p9._process_globals();
                p3._process_globals();
                p10._process_globals();
                samin._process_globals();
                p4._process_globals();
                p1._process_globals();
                p5._process_globals();
                p8._process_globals();
                p2._process_globals();
                p6._process_globals();
                p7._process_globals();
                mataleb._process_globals();
                call._process_globals();
                search._process_globals();
                nemonesoal._process_globals();
                maraje._process_globals();
                amozesh._process_globals();
                fav._process_globals();
                manteghspinner._process_globals();
                sarfspinner._process_globals();
                nahvspinner._process_globals();
                ahkamspinner._process_globals();
                otherspinner._process_globals();
                setting1._process_globals();
                code._process_globals();
                ganjine._process_globals();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static String _process_globals() throws Exception {
        _pw = new Phone.PhoneWakeState();
        _timer1 = new Timer();
        return "";
    }

    public static String _setanimation(String str, String str2) throws Exception {
        Reflection reflection = new Reflection();
        String strObjectToString = BA.ObjectToString(reflection.GetStaticField("anywheresoftware.b4a.BA", "packageName"));
        int iObjectToNumber = (int) BA.ObjectToNumber(reflection.GetStaticField(strObjectToString + ".R$anim", str));
        int iObjectToNumber2 = (int) BA.ObjectToNumber(reflection.GetStaticField(strObjectToString + ".R$anim", str2));
        reflection.Target = reflection.GetActivity(processBA);
        reflection.RunMethod4("overridePendingTransition", new Object[]{Integer.valueOf(iObjectToNumber), Integer.valueOf(iObjectToNumber2)}, new String[]{"java.lang.int", "java.lang.int"});
        return "";
    }

    public static String _timer1_tick() throws Exception {
        _timer1.setEnabled(false);
        mostCurrent._activity.Finish();
        Common.StartActivity(processBA, "Homefree");
        return "";
    }
}
