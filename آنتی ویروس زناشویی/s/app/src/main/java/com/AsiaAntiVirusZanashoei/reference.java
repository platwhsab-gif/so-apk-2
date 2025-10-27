package com.AsiaAntiVirusZanashoei;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.ViewGroup;
import anywheresoftware.b4a.B4AActivity;
import anywheresoftware.b4a.B4AMenuItem;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.Msgbox;
import anywheresoftware.b4a.agraham.reflection.Reflection;
import anywheresoftware.b4a.agraham.richstring.RichStringBuilder;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.keywords.constants.KeyCodes;
import anywheresoftware.b4a.keywords.constants.TypefaceWrapper;
import anywheresoftware.b4a.object.XmlLayoutBuilder;
import anywheresoftware.b4a.objects.ActivityWrapper;
import anywheresoftware.b4a.objects.ButtonWrapper;
import anywheresoftware.b4a.objects.ImageViewWrapper;
import anywheresoftware.b4a.objects.IntentWrapper;
import anywheresoftware.b4a.objects.LabelWrapper;
import anywheresoftware.b4a.objects.NotificationWrapper;
import anywheresoftware.b4a.objects.PanelWrapper;
import anywheresoftware.b4a.objects.ServiceHelper;
import anywheresoftware.b4a.objects.ViewWrapper;
import anywheresoftware.b4a.objects.streams.File;
import anywheresoftware.b4a.phone.Phone;
import b4a.example.dateutils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class reference extends Activity implements B4AActivity {
    static boolean afterFirstLayout;
    public static final boolean fullScreen = false;
    public static final boolean includeTitle = false;
    public static reference mostCurrent;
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
    public ButtonWrapper _button1 = null;
    public LabelWrapper _label1 = null;
    public LabelWrapper _label2 = null;
    public NotificationWrapper _vvv0 = null;
    public Phone.PhoneIntents _vvvv1 = null;
    public LabelWrapper _vvvvvvvvvvvvvvvv0 = null;
    public ImageViewWrapper _imageview3 = null;
    public LabelWrapper _label5 = null;
    public LabelWrapper _label3 = null;
    public LabelWrapper _label4 = null;
    public LabelWrapper _label6 = null;
    public XmlLayoutBuilder _vvvvvvvvvvvvvv1 = null;
    public PanelWrapper _panel1 = null;
    public dateutils _vvvvvvvvv5 = null;
    public main _vvvvvvvvv6 = null;
    public content _vvvvvvvvv7 = null;
    public info _vvvvvvvvv0 = null;
    public set_font _set_font = null;
    public splash _vvvvvvvvvv2 = null;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) throws SecurityException {
        Activity activity;
        super.onCreate(bundle);
        if (isFirst) {
            processBA = new BA(getApplicationContext(), null, null, "com.AsiaAntiVirusZanashoei", "com.AsiaAntiVirusZanashoei.reference");
            processBA.loadHtSubs(getClass());
            BALayout.setDeviceScale(getApplicationContext().getResources().getDisplayMetrics().density);
        } else if (previousOne != null && (activity = previousOne.get()) != null && activity != this) {
            BA.LogInfo("Killing previous instance (reference).");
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
            if (!reference.afterFirstLayout && reference.mostCurrent != null) {
                if (reference.mostCurrent.layout.getWidth() == 0) {
                    BA.handler.postDelayed(this, 5L);
                    return;
                }
                reference.mostCurrent.layout.getLayoutParams().height = reference.mostCurrent.layout.getHeight();
                reference.mostCurrent.layout.getLayoutParams().width = reference.mostCurrent.layout.getWidth();
                reference.afterFirstLayout = true;
                reference.mostCurrent.afterFirstLayout();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void afterFirstLayout() {
        if (this == mostCurrent) {
            this.activityBA = new BA(this, this.layout, processBA, "com.AsiaAntiVirusZanashoei", "com.AsiaAntiVirusZanashoei.reference");
            processBA.sharedProcessBA.activityBA = new WeakReference<>(this.activityBA);
            ViewWrapper.lastId = 0;
            this._activity = new ActivityWrapper(this.activityBA, "activity");
            Msgbox.isDismissing = false;
            if (BA.isShellModeRuntimeCheck(processBA)) {
                if (isFirst) {
                    processBA.raiseEvent2(null, true, "SHELL", false, new Object[0]);
                }
                processBA.raiseEvent2(null, true, "CREATE", true, "com.AsiaAntiVirusZanashoei.reference", processBA, this.activityBA, this._activity, Float.valueOf(Common.Density), mostCurrent);
                this._activity.reinitializeForShell(this.activityBA, "activity");
            }
            initializeProcessGlobals();
            initializeGlobals();
            BA.LogInfo("** Activity (reference) Create, isFirst = " + isFirst + " **");
            processBA.raiseEvent2(null, true, "activity_create", false, Boolean.valueOf(isFirst));
            isFirst = false;
            if (this == mostCurrent) {
                processBA.setActivityPaused(false);
                BA.LogInfo("** Activity (reference) Resume **");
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
            reference.processBA.raiseEvent(menuItem.getTitle(), this.eventName + "_click", new Object[0]);
            return true;
        }
    }

    public static Class<?> getObject() {
        return reference.class;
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
            Boolean bool = (Boolean) reference.processBA.raiseEvent2(reference.this._activity, false, "activity_keypress", false, Integer.valueOf(i));
            if (bool == null || bool.booleanValue()) {
                return true;
            }
            if (i != 4) {
                return false;
            }
            reference.this.finish();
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
            BA.LogInfo("** Activity (reference) Pause, UserClosed = " + this.activityBA.activity.isFinishing() + " **");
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
            if (reference.mostCurrent != null && reference.mostCurrent == this.activity.get()) {
                reference.processBA.setActivityPaused(false);
                BA.LogInfo("** Activity (reference) Resume **");
                reference.processBA.raiseEvent(reference.mostCurrent._activity, "activity_resume", (Object[]) null);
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
        mostCurrent._activity.LoadLayout("reference", mostCurrent.activityBA);
        RichStringBuilder.RichString richString = new RichStringBuilder.RichString();
        LabelWrapper labelWrapper = mostCurrent._label2;
        main mainVar = mostCurrent._vvvvvvvvv6;
        labelWrapper.setTypeface(main._select_f.getObject());
        richString.Initialize(" " + mostCurrent._label2.getText());
        TypefaceWrapper typefaceWrapper = Common.Typeface;
        richString.Style(1, 0, richString.getLength());
        mostCurrent._label2.setText(richString.getObject());
        LabelWrapper labelWrapper2 = mostCurrent._label2;
        main mainVar2 = mostCurrent._vvvvvvvvv6;
        labelWrapper2.setTextSize(main._vvv2);
        LabelWrapper labelWrapper3 = mostCurrent._label1;
        main mainVar3 = mostCurrent._vvvvvvvvv6;
        labelWrapper3.setTypeface(main._select_f.getObject());
        richString.Initialize(" " + mostCurrent._label1.getText());
        TypefaceWrapper typefaceWrapper2 = Common.Typeface;
        richString.Style(1, 0, richString.getLength());
        mostCurrent._label1.setText(richString.getObject());
        mostCurrent._label1.setTextSize(18.0f);
        LabelWrapper labelWrapper4 = mostCurrent._label3;
        main mainVar4 = mostCurrent._vvvvvvvvv6;
        labelWrapper4.setTypeface(main._select_f.getObject());
        richString.Initialize(" " + mostCurrent._label3.getText());
        TypefaceWrapper typefaceWrapper3 = Common.Typeface;
        richString.Style(1, 0, richString.getLength());
        mostCurrent._label3.setText(richString.getObject());
        mostCurrent._label3.setTextSize(18.0f);
        LabelWrapper labelWrapper5 = mostCurrent._label4;
        main mainVar5 = mostCurrent._vvvvvvvvv6;
        labelWrapper5.setTypeface(main._select_f.getObject());
        richString.Initialize(" " + mostCurrent._label4.getText());
        TypefaceWrapper typefaceWrapper4 = Common.Typeface;
        richString.Style(1, 0, richString.getLength());
        mostCurrent._label4.setText(richString.getObject());
        mostCurrent._label4.setTextSize(18.0f);
        LabelWrapper labelWrapper6 = mostCurrent._label6;
        main mainVar6 = mostCurrent._vvvvvvvvv6;
        labelWrapper6.setTypeface(main._select_f.getObject());
        richString.Initialize(" " + mostCurrent._label6.getText());
        TypefaceWrapper typefaceWrapper5 = Common.Typeface;
        richString.Style(1, 0, richString.getLength());
        mostCurrent._label6.setText(richString.getObject());
        mostCurrent._label6.setTextSize(18.0f);
        LabelWrapper labelWrapper7 = mostCurrent._label5;
        main mainVar7 = mostCurrent._vvvvvvvvv6;
        labelWrapper7.setTypeface(main._select_f.getObject());
        richString.Initialize(" " + mostCurrent._label5.getText());
        TypefaceWrapper typefaceWrapper6 = Common.Typeface;
        richString.Style(1, 0, richString.getLength());
        mostCurrent._label5.setText(richString.getObject());
        mostCurrent._label5.setTextSize(17.0f);
        Reflection reflection = new Reflection();
        reflection.RunStaticMethod("ir.adad.AdadB4APlugin", "createAdView", new Object[]{reflection.GetActivity(processBA), "bottom", "center"}, new String[]{"android.app.Activity", "java.lang.String", "java.lang.String"});
        mostCurrent._vvvvvvvvvvvvvv1.LoadXmlLayout(mostCurrent.activityBA, (ViewGroup) mostCurrent._panel1.getObject(), "adad");
        return "";
    }

    public static boolean _activity_keypress(int i) throws Exception {
        KeyCodes keyCodes = Common.KeyCodes;
        if (i != 4) {
            return false;
        }
        BA ba = mostCurrent.activityBA;
        main mainVar = mostCurrent._vvvvvvvvv6;
        Common.StartActivity(ba, main.getObject());
        File file = Common.File;
        File file2 = Common.File;
        if (!File.Exists(File.getDirInternal(), "push_str_3")) {
            main mainVar2 = mostCurrent._vvvvvvvvv6;
            _vvvvvvvvvvvvvv2(main._push_str_3, "ezterab", "رفع اضطراب و استرس فوری", "کاملا رایگان - دانلود از کافه بازار", 4, "4");
            File file3 = Common.File;
            File file4 = Common.File;
            File.WriteString(File.getDirInternal(), "push_str_3", BA.ObjectToString(true));
        }
        mostCurrent._activity.Finish();
        return true;
    }

    public static String _activity_pause(boolean z) throws Exception {
        return "";
    }

    public static String _activity_resume() throws Exception {
        return "";
    }

    public static String _button1_click() throws Exception {
        IntentWrapper intentWrapper = new IntentWrapper();
        StringBuilder sbAppend = new StringBuilder().append("bazaar://details?id=");
        main mainVar = mostCurrent._vvvvvvvvv6;
        intentWrapper.Initialize(IntentWrapper.ACTION_EDIT, sbAppend.append(main._vvv7).toString());
        Common.StartActivity(mostCurrent.activityBA, intentWrapper.getObject());
        return "";
    }

    public static String _button2_click() throws Exception {
        _button1_click();
        return "";
    }

    public static String _globals() throws Exception {
        mostCurrent._button1 = new ButtonWrapper();
        mostCurrent._label1 = new LabelWrapper();
        mostCurrent._label2 = new LabelWrapper();
        mostCurrent._vvv0 = new NotificationWrapper();
        mostCurrent._vvvv1 = new Phone.PhoneIntents();
        mostCurrent._vvvvvvvvvvvvvvvv0 = new LabelWrapper();
        mostCurrent._imageview3 = new ImageViewWrapper();
        mostCurrent._label5 = new LabelWrapper();
        mostCurrent._label3 = new LabelWrapper();
        mostCurrent._label4 = new LabelWrapper();
        mostCurrent._label6 = new LabelWrapper();
        mostCurrent._vvvvvvvvvvvvvv1 = new XmlLayoutBuilder();
        mostCurrent._panel1 = new PanelWrapper();
        return "";
    }

    public static String _imageview2_click() throws Exception {
        mostCurrent._vvvv1 = new Phone.PhoneIntents();
        BA ba = mostCurrent.activityBA;
        Phone.PhoneIntents phoneIntents = mostCurrent._vvvv1;
        Common.StartActivity(ba, Phone.PhoneIntents.OpenBrowser("bazaar://collection?slug=by_author&aid=asiapardazeh"));
        return "";
    }

    public static String _process_globals() throws Exception {
        return "";
    }

    public static String _vvvvvvvvvvvvvv2(String str, String str2, String str3, String str4, int i, String str5) throws Exception {
        mostCurrent._vvv0.Initialize();
        mostCurrent._vvv0.setSound(false);
        mostCurrent._vvv0.setVibrate(false);
        mostCurrent._vvv0.setAutoCancel(true);
        mostCurrent._vvv0.setIcon(str2);
        mostCurrent._vvv0.setLight(true);
        mostCurrent._vvv0.setNumber((int) Double.parseDouble(str5));
        NotificationWrapper notificationWrapper = mostCurrent._vvv0;
        BA ba = processBA;
        Phone.PhoneIntents phoneIntents = mostCurrent._vvvv1;
        notificationWrapper.SetInfo(ba, str3, str4, Phone.PhoneIntents.OpenBrowser("bazaar://details?id=" + str));
        mostCurrent._vvv0.setSound(false);
        mostCurrent._vvv0.setVibrate(false);
        mostCurrent._vvv0.Notify(i);
        return "";
    }
}
