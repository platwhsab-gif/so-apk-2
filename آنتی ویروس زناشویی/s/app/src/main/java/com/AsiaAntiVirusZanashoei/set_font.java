package com.AsiaAntiVirusZanashoei;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.view.MotionEventCompat;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.ViewGroup;
import anywheresoftware.b4a.B4AActivity;
import anywheresoftware.b4a.B4AMenuItem;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.Msgbox;
import anywheresoftware.b4a.agraham.dialogs.InputDialog;
import anywheresoftware.b4a.agraham.reflection.Reflection;
import anywheresoftware.b4a.agraham.richstring.RichStringBuilder;
import anywheresoftware.b4a.keywords.Bit;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.keywords.constants.Colors;
import anywheresoftware.b4a.keywords.constants.DialogResponse;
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
import anywheresoftware.b4a.objects.SpinnerWrapper;
import anywheresoftware.b4a.objects.ViewWrapper;
import anywheresoftware.b4a.objects.drawable.GradientDrawable;
import anywheresoftware.b4a.objects.streams.File;
import anywheresoftware.b4a.phone.Phone;
import anywheresoftware.b4a.sql.SQL;
import b4a.example.dateutils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class set_font extends Activity implements B4AActivity {
    static boolean afterFirstLayout;
    public static final boolean fullScreen = false;
    public static final boolean includeTitle = false;
    public static set_font mostCurrent;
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
    public InputDialog.ColorDialog _vvvvvvvvvvvvvvvvv1 = null;
    public LabelWrapper _label3 = null;
    public SpinnerWrapper _setfont = null;
    public LabelWrapper _label1 = null;
    public SpinnerWrapper _setsize = null;
    public LabelWrapper _label2 = null;
    public ButtonWrapper _btncolor = null;
    public ButtonWrapper _button2 = null;
    public ButtonWrapper _button3 = null;
    public ButtonWrapper _vvvvvvvvvvvvvvvvv3 = null;
    public ButtonWrapper _button4 = null;
    public PanelWrapper _panel2 = null;
    public LabelWrapper _label4 = null;
    public NotificationWrapper _vvv0 = null;
    public Phone.PhoneIntents _vvvv1 = null;
    public ButtonWrapper _vvvvvvvvvvvvvvv6 = null;
    public LabelWrapper _label5 = null;
    public ImageViewWrapper _imageview3 = null;
    public XmlLayoutBuilder _vvvvvvvvvvvvvv1 = null;
    public PanelWrapper _panel1 = null;
    public dateutils _vvvvvvvvv5 = null;
    public main _vvvvvvvvv6 = null;
    public content _vvvvvvvvv7 = null;
    public info _vvvvvvvvv0 = null;
    public reference _vvvvvvvvvv1 = null;
    public splash _vvvvvvvvvv2 = null;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) throws SecurityException {
        Activity activity;
        super.onCreate(bundle);
        if (isFirst) {
            processBA = new BA(getApplicationContext(), null, null, "com.AsiaAntiVirusZanashoei", "com.AsiaAntiVirusZanashoei.set_font");
            processBA.loadHtSubs(getClass());
            BALayout.setDeviceScale(getApplicationContext().getResources().getDisplayMetrics().density);
        } else if (previousOne != null && (activity = previousOne.get()) != null && activity != this) {
            BA.LogInfo("Killing previous instance (set_font).");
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
            if (!set_font.afterFirstLayout && set_font.mostCurrent != null) {
                if (set_font.mostCurrent.layout.getWidth() == 0) {
                    BA.handler.postDelayed(this, 5L);
                    return;
                }
                set_font.mostCurrent.layout.getLayoutParams().height = set_font.mostCurrent.layout.getHeight();
                set_font.mostCurrent.layout.getLayoutParams().width = set_font.mostCurrent.layout.getWidth();
                set_font.afterFirstLayout = true;
                set_font.mostCurrent.afterFirstLayout();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void afterFirstLayout() {
        if (this == mostCurrent) {
            this.activityBA = new BA(this, this.layout, processBA, "com.AsiaAntiVirusZanashoei", "com.AsiaAntiVirusZanashoei.set_font");
            processBA.sharedProcessBA.activityBA = new WeakReference<>(this.activityBA);
            ViewWrapper.lastId = 0;
            this._activity = new ActivityWrapper(this.activityBA, "activity");
            Msgbox.isDismissing = false;
            if (BA.isShellModeRuntimeCheck(processBA)) {
                if (isFirst) {
                    processBA.raiseEvent2(null, true, "SHELL", false, new Object[0]);
                }
                processBA.raiseEvent2(null, true, "CREATE", true, "com.AsiaAntiVirusZanashoei.set_font", processBA, this.activityBA, this._activity, Float.valueOf(Common.Density), mostCurrent);
                this._activity.reinitializeForShell(this.activityBA, "activity");
            }
            initializeProcessGlobals();
            initializeGlobals();
            BA.LogInfo("** Activity (set_font) Create, isFirst = " + isFirst + " **");
            processBA.raiseEvent2(null, true, "activity_create", false, Boolean.valueOf(isFirst));
            isFirst = false;
            if (this == mostCurrent) {
                processBA.setActivityPaused(false);
                BA.LogInfo("** Activity (set_font) Resume **");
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
            set_font.processBA.raiseEvent(menuItem.getTitle(), this.eventName + "_click", new Object[0]);
            return true;
        }
    }

    public static Class<?> getObject() {
        return set_font.class;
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
            Boolean bool = (Boolean) set_font.processBA.raiseEvent2(set_font.this._activity, false, "activity_keypress", false, Integer.valueOf(i));
            if (bool == null || bool.booleanValue()) {
                return true;
            }
            if (i != 4) {
                return false;
            }
            set_font.this.finish();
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
            BA.LogInfo("** Activity (set_font) Pause, UserClosed = " + this.activityBA.activity.isFinishing() + " **");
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
            if (set_font.mostCurrent != null && set_font.mostCurrent == this.activity.get()) {
                set_font.processBA.setActivityPaused(false);
                BA.LogInfo("** Activity (set_font) Resume **");
                set_font.processBA.raiseEvent(set_font.mostCurrent._activity, "activity_resume", (Object[]) null);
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
        mostCurrent._activity.LoadLayout("Set_Font", mostCurrent.activityBA);
        for (int i = 12; i <= 25; i = i + 0 + 1) {
            mostCurrent._setsize.Add(BA.NumberToString(i));
        }
        SQL.CursorWrapper cursorWrapper = new SQL.CursorWrapper();
        main mainVar = mostCurrent._vvvvvvvvv6;
        cursorWrapper.setObject(main._vv0.ExecQuery("SELECT Font_Show FROM Fonts "));
        int rowCount = cursorWrapper.getRowCount() - 1;
        for (int i2 = 0; i2 <= rowCount; i2 = i2 + 0 + 1) {
            cursorWrapper.setPosition(i2);
            mostCurrent._setfont.Add(cursorWrapper.GetString("Font_Show"));
        }
        cursorWrapper.Close();
        SpinnerWrapper spinnerWrapper = mostCurrent._setfont;
        SpinnerWrapper spinnerWrapper2 = mostCurrent._setfont;
        main mainVar2 = mostCurrent._vvvvvvvvv6;
        spinnerWrapper.setSelectedIndex(spinnerWrapper2.IndexOf(main._select_font));
        SpinnerWrapper spinnerWrapper3 = mostCurrent._setsize;
        SpinnerWrapper spinnerWrapper4 = mostCurrent._setsize;
        main mainVar3 = mostCurrent._vvvvvvvvv6;
        spinnerWrapper3.setSelectedIndex(spinnerWrapper4.IndexOf(BA.NumberToString(main._select_size)));
        GradientDrawable gradientDrawable = new GradientDrawable();
        Colors colors = Common.Colors;
        main mainVar4 = mostCurrent._vvvvvvvvv6;
        int i3 = main._color_r;
        main mainVar5 = mostCurrent._vvvvvvvvv6;
        int i4 = main._color_g;
        main mainVar6 = mostCurrent._vvvvvvvvv6;
        Colors colors2 = Common.Colors;
        main mainVar7 = mostCurrent._vvvvvvvvv6;
        int i5 = main._color_r;
        main mainVar8 = mostCurrent._vvvvvvvvv6;
        int i6 = main._color_g;
        main mainVar9 = mostCurrent._vvvvvvvvv6;
        gradientDrawable.Initialize((GradientDrawable.Orientation) BA.getEnumFromString(GradientDrawable.Orientation.class, "TOP_BOTTOM"), new int[]{Colors.RGB(i3, i4, main._color_b), Colors.RGB(i5, i6, main._color_b)});
        ButtonWrapper buttonWrapper = mostCurrent._btncolor;
        Colors colors3 = Common.Colors;
        main mainVar10 = mostCurrent._vvvvvvvvv6;
        int i7 = main._color_r;
        main mainVar11 = mostCurrent._vvvvvvvvv6;
        int i8 = main._color_g;
        main mainVar12 = mostCurrent._vvvvvvvvv6;
        buttonWrapper.setColor(Colors.RGB(i7, i8, main._color_b));
        SpinnerWrapper spinnerWrapper5 = mostCurrent._setfont;
        Colors colors4 = Common.Colors;
        spinnerWrapper5.setDropdownTextColor(-16777216);
        SpinnerWrapper spinnerWrapper6 = mostCurrent._setfont;
        Colors colors5 = Common.Colors;
        spinnerWrapper6.setDropdownBackgroundColor(-1);
        SpinnerWrapper spinnerWrapper7 = mostCurrent._setsize;
        Colors colors6 = Common.Colors;
        spinnerWrapper7.setDropdownTextColor(-16777216);
        SpinnerWrapper spinnerWrapper8 = mostCurrent._setsize;
        Colors colors7 = Common.Colors;
        spinnerWrapper8.setDropdownBackgroundColor(-1);
        SpinnerWrapper spinnerWrapper9 = mostCurrent._setfont;
        Colors colors8 = Common.Colors;
        spinnerWrapper9.setColor(Colors.LightGray);
        SpinnerWrapper spinnerWrapper10 = mostCurrent._setsize;
        Colors colors9 = Common.Colors;
        spinnerWrapper10.setColor(Colors.LightGray);
        RichStringBuilder.RichString richString = new RichStringBuilder.RichString();
        LabelWrapper labelWrapper = mostCurrent._label4;
        main mainVar13 = mostCurrent._vvvvvvvvv6;
        labelWrapper.setTypeface(main._select_f.getObject());
        richString.Initialize(" " + mostCurrent._label4.getText());
        TypefaceWrapper typefaceWrapper = Common.Typeface;
        richString.Style(1, 0, richString.getLength());
        mostCurrent._label4.setText(richString.getObject());
        LabelWrapper labelWrapper2 = mostCurrent._label4;
        main mainVar14 = mostCurrent._vvvvvvvvv6;
        labelWrapper2.setTextSize(main._vvv2);
        LabelWrapper labelWrapper3 = mostCurrent._label3;
        main mainVar15 = mostCurrent._vvvvvvvvv6;
        labelWrapper3.setTypeface(main._select_f.getObject());
        richString.Initialize(" " + mostCurrent._label3.getText());
        TypefaceWrapper typefaceWrapper2 = Common.Typeface;
        richString.Style(1, 0, richString.getLength());
        mostCurrent._label3.setText(richString.getObject());
        LabelWrapper labelWrapper4 = mostCurrent._label3;
        main mainVar16 = mostCurrent._vvvvvvvvv6;
        labelWrapper4.setTextSize(main._vvv2);
        LabelWrapper labelWrapper5 = mostCurrent._label1;
        main mainVar17 = mostCurrent._vvvvvvvvv6;
        labelWrapper5.setTypeface(main._select_f.getObject());
        richString.Initialize(" " + mostCurrent._label1.getText());
        TypefaceWrapper typefaceWrapper3 = Common.Typeface;
        richString.Style(1, 0, richString.getLength());
        mostCurrent._label1.setText(richString.getObject());
        LabelWrapper labelWrapper6 = mostCurrent._label1;
        main mainVar18 = mostCurrent._vvvvvvvvv6;
        labelWrapper6.setTextSize(main._vvv2);
        LabelWrapper labelWrapper7 = mostCurrent._label2;
        main mainVar19 = mostCurrent._vvvvvvvvv6;
        labelWrapper7.setTypeface(main._select_f.getObject());
        richString.Initialize(" " + mostCurrent._label2.getText());
        TypefaceWrapper typefaceWrapper4 = Common.Typeface;
        richString.Style(1, 0, richString.getLength());
        mostCurrent._label2.setText(richString.getObject());
        LabelWrapper labelWrapper8 = mostCurrent._label2;
        main mainVar20 = mostCurrent._vvvvvvvvv6;
        labelWrapper8.setTextSize(main._vvv2);
        LabelWrapper labelWrapper9 = mostCurrent._label5;
        main mainVar21 = mostCurrent._vvvvvvvvv6;
        labelWrapper9.setTypeface(main._select_f.getObject());
        richString.Initialize(" " + mostCurrent._label5.getText());
        TypefaceWrapper typefaceWrapper5 = Common.Typeface;
        richString.Style(1, 0, richString.getLength());
        mostCurrent._label5.setText(richString.getObject());
        mostCurrent._label5.setTextSize(17.0f);
        ButtonWrapper buttonWrapper2 = mostCurrent._btncolor;
        main mainVar22 = mostCurrent._vvvvvvvvv6;
        buttonWrapper2.setTypeface(main._select_f.getObject());
        ButtonWrapper buttonWrapper3 = mostCurrent._btncolor;
        Colors colors10 = Common.Colors;
        buttonWrapper3.setTextColor(-16777216);
        ButtonWrapper buttonWrapper4 = mostCurrent._button2;
        main mainVar23 = mostCurrent._vvvvvvvvv6;
        buttonWrapper4.setTypeface(main._select_f.getObject());
        ButtonWrapper buttonWrapper5 = mostCurrent._button3;
        main mainVar24 = mostCurrent._vvvvvvvvv6;
        buttonWrapper5.setTypeface(main._select_f.getObject());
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
        File file = Common.File;
        File file2 = Common.File;
        if (!File.Exists(File.getDirInternal(), "push_str_1")) {
            main mainVar = mostCurrent._vvvvvvvvv6;
            _vvvvvvvvvvvvvv2(main._push_str_1, "mak", "آموزش 50 غذا با ماکارانی", "کاملا رایگان - دانلود از کافه بازار", 5, "5");
            File file3 = Common.File;
            File file4 = Common.File;
            File.WriteString(File.getDirInternal(), "push_str_1", BA.ObjectToString(true));
        }
        _button5_click();
        return true;
    }

    public static String _activity_pause(boolean z) throws Exception {
        return "";
    }

    public static String _activity_resume() throws Exception {
        return "";
    }

    public static String _btncolor_click() throws Exception {
        mostCurrent._vvvvvvvvvvvvvvvvv1.Show("لطفا رنگ را انتخاب کنید", "انتخاب", "انصراف", "", mostCurrent.activityBA, (Bitmap) Common.Null);
        if (mostCurrent._vvvvvvvvvvvvvvvvv1.getResponse() != -3) {
            mostCurrent._btncolor.setColor(mostCurrent._vvvvvvvvvvvvvvvvv1.getRGB());
            int[] iArr = new int[0];
            int[] iArr_vvvvvvvvvvvvvvvvv2 = _vvvvvvvvvvvvvvvvv2(mostCurrent._vvvvvvvvvvvvvvvvv1.getRGB());
            main mainVar = mostCurrent._vvvvvvvvv6;
            main._color_r = iArr_vvvvvvvvvvvvvvvvv2[1];
            main mainVar2 = mostCurrent._vvvvvvvvv6;
            main._color_g = iArr_vvvvvvvvvvvvvvvvv2[2];
            main mainVar3 = mostCurrent._vvvvvvvvv6;
            main._color_b = iArr_vvvvvvvvvvvvvvvvv2[3];
            anywheresoftware.b4a.objects.drawable.GradientDrawable gradientDrawable = new anywheresoftware.b4a.objects.drawable.GradientDrawable();
            Colors colors = Common.Colors;
            main mainVar4 = mostCurrent._vvvvvvvvv6;
            int i = main._color_r;
            main mainVar5 = mostCurrent._vvvvvvvvv6;
            int i2 = main._color_g;
            main mainVar6 = mostCurrent._vvvvvvvvv6;
            Colors colors2 = Common.Colors;
            main mainVar7 = mostCurrent._vvvvvvvvv6;
            int i3 = main._color_r;
            main mainVar8 = mostCurrent._vvvvvvvvv6;
            int i4 = main._color_g;
            main mainVar9 = mostCurrent._vvvvvvvvv6;
            gradientDrawable.Initialize((GradientDrawable.Orientation) BA.getEnumFromString(GradientDrawable.Orientation.class, "TOP_BOTTOM"), new int[]{Colors.RGB(i, i2, main._color_b), Colors.RGB(i3, i4, main._color_b)});
            gradientDrawable.setCornerRadius(Common.DipToCurrent(5));
            mostCurrent._btncolor.setBackground(gradientDrawable.getObject());
            return "";
        }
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
        mostCurrent._setfont.setSelectedIndex(mostCurrent._setfont.IndexOf("Zar"));
        mostCurrent._setsize.setSelectedIndex(mostCurrent._setsize.IndexOf(BA.NumberToString(20)));
        anywheresoftware.b4a.objects.drawable.GradientDrawable gradientDrawable = new anywheresoftware.b4a.objects.drawable.GradientDrawable();
        Colors colors = Common.Colors;
        Colors colors2 = Common.Colors;
        gradientDrawable.Initialize((GradientDrawable.Orientation) BA.getEnumFromString(GradientDrawable.Orientation.class, "TOP_BOTTOM"), new int[]{Colors.RGB(0, 0, 0), Colors.RGB(0, 0, 0)});
        main mainVar = mostCurrent._vvvvvvvvv6;
        main._color_r = 0;
        main mainVar2 = mostCurrent._vvvvvvvvv6;
        main._color_g = 0;
        main mainVar3 = mostCurrent._vvvvvvvvv6;
        main._color_b = 0;
        main mainVar4 = mostCurrent._vvvvvvvvv6;
        main._select_font = mostCurrent._setfont.getSelectedItem();
        main mainVar5 = mostCurrent._vvvvvvvvv6;
        main._select_size = (int) Double.parseDouble(mostCurrent._setsize.getSelectedItem());
        return "";
    }

    public static String _button3_click() throws Exception {
        float f;
        float f2;
        main mainVar = mostCurrent._vvvvvvvvv6;
        main._select_font = mostCurrent._setfont.getSelectedItem();
        main mainVar2 = mostCurrent._vvvvvvvvv6;
        main._select_size = (int) Double.parseDouble(mostCurrent._setsize.getSelectedItem());
        main mainVar3 = mostCurrent._vvvvvvvvv6;
        SQL sql = main._vv0;
        main mainVar4 = mostCurrent._vvvvvvvvv6;
        main mainVar5 = mostCurrent._vvvvvvvvv6;
        main mainVar6 = mostCurrent._vvvvvvvvv6;
        main mainVar7 = mostCurrent._vvvvvvvvv6;
        main mainVar8 = mostCurrent._vvvvvvvvv6;
        sql.ExecNonQuery2("update Font_Select set N_Font=? ,Size_Font=? ,Color_R=?,Color_G=?,Color_B=? ", Common.ArrayToList(new Object[]{main._select_font, Integer.valueOf(main._select_size), Integer.valueOf(main._color_r), Integer.valueOf(main._color_g), Integer.valueOf(main._color_b)}));
        SQL.CursorWrapper cursorWrapper = new SQL.CursorWrapper();
        main mainVar9 = mostCurrent._vvvvvvvvv6;
        cursorWrapper.setObject(main._vv0.ExecQuery("SELECT * FROM Font_Select "));
        int rowCount = cursorWrapper.getRowCount() - 1;
        for (int i = 0; i <= rowCount; i = i + 0 + 1) {
            cursorWrapper.setPosition(i);
            main mainVar10 = mostCurrent._vvvvvvvvv6;
            main._select_font = cursorWrapper.GetString("N_Font");
            main mainVar11 = mostCurrent._vvvvvvvvv6;
            main._select_size = cursorWrapper.GetInt("Size_Font");
            main mainVar12 = mostCurrent._vvvvvvvvv6;
            main._color_r = cursorWrapper.GetInt("Color_R");
            main mainVar13 = mostCurrent._vvvvvvvvv6;
            main._color_g = cursorWrapper.GetInt("Color_G");
            main mainVar14 = mostCurrent._vvvvvvvvv6;
            main._color_b = cursorWrapper.GetInt("Color_B");
        }
        cursorWrapper.Close();
        String strGetString = "";
        main mainVar15 = mostCurrent._vvvvvvvvv6;
        SQL sql2 = main._vv0;
        main mainVar16 = mostCurrent._vvvvvvvvv6;
        cursorWrapper.setObject(sql2.ExecQuery2("SELECT Font_En FROM Fonts where Font_Show=? ", new String[]{main._select_font}));
        int rowCount2 = cursorWrapper.getRowCount() - 1;
        for (int i2 = 0; i2 <= rowCount2; i2 = i2 + 0 + 1) {
            cursorWrapper.setPosition(i2);
            strGetString = cursorWrapper.GetString("Font_En");
        }
        cursorWrapper.Close();
        main mainVar17 = mostCurrent._vvvvvvvvv6;
        if (main._select_font.equals("SANS_SERIF")) {
            main mainVar18 = mostCurrent._vvvvvvvvv6;
            TypefaceWrapper typefaceWrapper = main._select_f;
            main mainVar19 = mostCurrent._vvvvvvvvv6;
            TypefaceWrapper typefaceWrapper2 = main._select_f;
            typefaceWrapper.setObject(TypefaceWrapper.SANS_SERIF);
        } else {
            main mainVar20 = mostCurrent._vvvvvvvvv6;
            TypefaceWrapper typefaceWrapper3 = main._select_f;
            TypefaceWrapper typefaceWrapper4 = Common.Typeface;
            typefaceWrapper3.setObject(TypefaceWrapper.LoadFromAssets(strGetString));
        }
        if (Common.Density >= 2.0f) {
            f = 0.5f;
        } else if (Common.Density == 1.5d) {
            f = 0.75f;
        } else {
            f = 1.0f;
        }
        if (Common.DipToCurrent(320) + Common.DipToCurrent(480) > Common.PerXToCurrent(100.0f, mostCurrent.activityBA) + Common.PerYToCurrent(100.0f, mostCurrent.activityBA)) {
            f2 = 0.25f;
        } else {
            f2 = 0.0f;
        }
        main mainVar21 = mostCurrent._vvvvvvvvv6;
        main mainVar22 = mostCurrent._vvvvvvvvv6;
        main._vvv2 = (int) (((((Common.PerXToCurrent(100.0f, mostCurrent.activityBA) + Common.PerYToCurrent(100.0f, mostCurrent.activityBA)) / (Common.DipToCurrent(320) + Common.DipToCurrent(480))) - 1.0d) + (f - f2)) * main._select_size * 1.4d);
        main mainVar23 = mostCurrent._vvvvvvvvv6;
        main mainVar24 = mostCurrent._vvvvvvvvv6;
        main._vvv3 = (int) (((f - f2) + (((Common.PerXToCurrent(100.0f, mostCurrent.activityBA) + Common.PerYToCurrent(100.0f, mostCurrent.activityBA)) / (Common.DipToCurrent(320) + Common.DipToCurrent(480))) - 1.0d)) * main._select_size * 1.7d);
        main mainVar25 = mostCurrent._vvvvvvvvv6;
        if (main._vvv2 <= 5) {
            main mainVar26 = mostCurrent._vvvvvvvvv6;
            main mainVar27 = mostCurrent._vvvvvvvvv6;
            main._vvv2 *= 4;
        } else {
            main mainVar28 = mostCurrent._vvvvvvvvv6;
            if (main._vvv2 <= 10) {
                main mainVar29 = mostCurrent._vvvvvvvvv6;
                main mainVar30 = mostCurrent._vvvvvvvvv6;
                main._vvv2 *= 3;
            }
        }
        main mainVar31 = mostCurrent._vvvvvvvvv6;
        if (main._vvv3 <= 5) {
            main mainVar32 = mostCurrent._vvvvvvvvv6;
            main mainVar33 = mostCurrent._vvvvvvvvv6;
            main._vvv3 *= 4;
        } else {
            main mainVar34 = mostCurrent._vvvvvvvvv6;
            if (main._vvv3 <= 10) {
                main mainVar35 = mostCurrent._vvvvvvvvv6;
                main mainVar36 = mostCurrent._vvvvvvvvv6;
                main._vvv3 *= 3;
            }
        }
        BA ba = mostCurrent.activityBA;
        main mainVar37 = mostCurrent._vvvvvvvvv6;
        Common.StartActivity(ba, main.getObject());
        mostCurrent._activity.Finish();
        return "";
    }

    public static String _button4_click() throws Exception {
        _button1_click();
        return "";
    }

    public static String _button5_click() throws Exception {
        SQL.CursorWrapper cursorWrapper = new SQL.CursorWrapper();
        boolean z = true;
        main mainVar = mostCurrent._vvvvvvvvv6;
        cursorWrapper.setObject(main._vv0.ExecQuery("SELECT * FROM Font_Select "));
        int rowCount = cursorWrapper.getRowCount() - 1;
        for (int i = 0; i <= rowCount; i = i + 0 + 1) {
            cursorWrapper.setPosition(i);
            main mainVar2 = mostCurrent._vvvvvvvvv6;
            if (main._select_font.equals(cursorWrapper.GetString("N_Font"))) {
                main mainVar3 = mostCurrent._vvvvvvvvv6;
                if (main._select_size != cursorWrapper.GetInt("Size_Font")) {
                    z = false;
                } else {
                    main mainVar4 = mostCurrent._vvvvvvvvv6;
                    if (main._color_r != cursorWrapper.GetInt("Color_R")) {
                        z = false;
                    } else {
                        main mainVar5 = mostCurrent._vvvvvvvvv6;
                        if (main._color_g != cursorWrapper.GetInt("Color_G")) {
                            z = false;
                        } else {
                            main mainVar6 = mostCurrent._vvvvvvvvv6;
                            if (main._color_b != cursorWrapper.GetInt("Color_B")) {
                                z = false;
                            }
                        }
                    }
                }
            } else {
                z = false;
            }
        }
        cursorWrapper.Close();
        if (!z) {
            int iMsgbox2 = Common.Msgbox2("آیا تغییرات ذخیره گردد", "", "بله", "", "خیر", (Bitmap) Common.Null, mostCurrent.activityBA);
            DialogResponse dialogResponse = Common.DialogResponse;
            if (iMsgbox2 == -1) {
                _button3_click();
            }
        }
        BA ba = mostCurrent.activityBA;
        main mainVar7 = mostCurrent._vvvvvvvvv6;
        Common.StartActivity(ba, main.getObject());
        mostCurrent._activity.Finish();
        return "";
    }

    public static int[] _vvvvvvvvvvvvvvvvv2(int i) throws Exception {
        Bit bit = Common.Bit;
        Bit bit2 = Common.Bit;
        Bit bit3 = Common.Bit;
        Bit bit4 = Common.Bit;
        Bit bit5 = Common.Bit;
        Bit bit6 = Common.Bit;
        Bit bit7 = Common.Bit;
        return new int[]{Bit.UnsignedShiftRight(Bit.And(i, -16777216), 24), Bit.UnsignedShiftRight(Bit.And(i, 16711680), 16), Bit.UnsignedShiftRight(Bit.And(i, MotionEventCompat.ACTION_POINTER_INDEX_MASK), 8), Bit.And(i, 255)};
    }

    public static String _globals() throws Exception {
        mostCurrent._vvvvvvvvvvvvvvvvv1 = new InputDialog.ColorDialog();
        mostCurrent._label3 = new LabelWrapper();
        mostCurrent._setfont = new SpinnerWrapper();
        mostCurrent._label1 = new LabelWrapper();
        mostCurrent._setsize = new SpinnerWrapper();
        mostCurrent._label2 = new LabelWrapper();
        mostCurrent._btncolor = new ButtonWrapper();
        mostCurrent._button2 = new ButtonWrapper();
        mostCurrent._button3 = new ButtonWrapper();
        mostCurrent._vvvvvvvvvvvvvvvvv3 = new ButtonWrapper();
        mostCurrent._button4 = new ButtonWrapper();
        mostCurrent._panel2 = new PanelWrapper();
        mostCurrent._label4 = new LabelWrapper();
        mostCurrent._vvv0 = new NotificationWrapper();
        mostCurrent._vvvv1 = new Phone.PhoneIntents();
        mostCurrent._vvvvvvvvvvvvvvv6 = new ButtonWrapper();
        mostCurrent._label5 = new LabelWrapper();
        mostCurrent._imageview3 = new ImageViewWrapper();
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
