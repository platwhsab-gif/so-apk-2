package anywheresoftware.b4a.keywords;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.PendingIntent;
import android.app.ProgressDialog;
import android.app.Service;
import android.content.ComponentName;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.support.v4.app.NotificationCompatApi21;
import android.util.DisplayMetrics;
import android.widget.RemoteViews;
import android.widget.Toast;
import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.Msgbox;
import anywheresoftware.b4a.ObjectWrapper;
import anywheresoftware.b4a.keywords.constants.Colors;
import anywheresoftware.b4a.keywords.constants.DialogResponse;
import anywheresoftware.b4a.keywords.constants.Gravity;
import anywheresoftware.b4a.keywords.constants.KeyCodes;
import anywheresoftware.b4a.keywords.constants.TypefaceWrapper;
import anywheresoftware.b4a.objects.B4AException;
import anywheresoftware.b4a.objects.LabelWrapper;
import anywheresoftware.b4a.objects.PanelWrapper;
import anywheresoftware.b4a.objects.collections.List;
import anywheresoftware.b4a.objects.collections.Map;
import anywheresoftware.b4a.objects.drawable.BitmapDrawable;
import anywheresoftware.b4a.objects.drawable.CanvasWrapper;
import anywheresoftware.b4a.objects.streams.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.text.NumberFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.Random;

@BA.Version(8.0f)
@BA.ActivityObject
/* loaded from: classes.dex */
public class Common {
    public static final String CRLF = "\n";
    public static final boolean False = false;
    public static final String QUOTE = "\"";
    public static final String TAB = "\t";
    public static final boolean True = true;
    public static final double cE = 2.718281828459045d;
    public static final double cPI = 3.141592653589793d;
    private static Random random;
    public static final Object Null = null;
    public static KeyCodes KeyCodes = null;
    public static final float Density = BA.density;
    public static final Colors Colors = null;
    public static final Gravity Gravity = null;
    public static final File File = null;
    public static final B4AApplication Application = null;
    public static final Bit Bit = null;
    public static final TypefaceWrapper Typeface = null;
    public static final DateTime DateTime = null;
    public static final DialogResponse DialogResponse = null;
    public static final Regex Regex = null;

    @BA.Hide
    public interface DesignerCustomView {
        void DesignerCreateView(PanelWrapper panelWrapper, LabelWrapper labelWrapper, Map map);

        void _initialize(BA ba, Object obj, String str);
    }

    public static String NumberFormat(double Number, int MinimumIntegers, int MaximumFractions) {
        if (BA.numberFormat == null) {
            BA.numberFormat = NumberFormat.getInstance(Locale.US);
        }
        BA.numberFormat.setMaximumFractionDigits(MaximumFractions);
        BA.numberFormat.setMinimumIntegerDigits(MinimumIntegers);
        return BA.numberFormat.format(Number);
    }

    public static String NumberFormat2(double Number, int MinimumIntegers, int MaximumFractions, int MinimumFractions, boolean GroupingUsed) {
        if (BA.numberFormat2 == null) {
            BA.numberFormat2 = NumberFormat.getInstance(Locale.US);
        }
        BA.numberFormat2.setMaximumFractionDigits(MaximumFractions);
        BA.numberFormat2.setMinimumIntegerDigits(MinimumIntegers);
        BA.numberFormat2.setMinimumFractionDigits(MinimumFractions);
        BA.numberFormat2.setGroupingUsed(GroupingUsed);
        return BA.numberFormat2.format(Number);
    }

    public static void Log(String Message) {
        BA.Log(Message);
    }

    public static void LogColor(String Message, int Color) {
        BA.addLogPrefix("c" + Color, Message);
    }

    public static Object Sender(BA ba) {
        return ba.getSender();
    }

    public static boolean Not(boolean Value) {
        return !Value;
    }

    public static void RndSeed(long Seed) {
        if (random == null) {
            random = new Random(Seed);
        } else {
            random.setSeed(Seed);
        }
    }

    public static int Rnd(int Min, int Max) {
        if (random == null) {
            random = new Random();
        }
        return random.nextInt(Max - Min) + Min;
    }

    public static double Abs(double Number) {
        return Math.abs(Number);
    }

    @BA.Hide
    public static int Abs(int Number) {
        return Math.abs(Number);
    }

    public static double Max(double Number1, double Number2) {
        return Math.max(Number1, Number2);
    }

    @BA.Hide
    public static double Max(int Number1, int Number2) {
        return Math.max(Number1, Number2);
    }

    public static double Min(double Number1, double Number2) {
        return Math.min(Number1, Number2);
    }

    @BA.Hide
    public static double Min(int Number1, int Number2) {
        return Math.min(Number1, Number2);
    }

    public static double Sin(double Radians) {
        return Math.sin(Radians);
    }

    public static double SinD(double Degrees) {
        return Math.sin((Degrees / 180.0d) * 3.141592653589793d);
    }

    public static double Cos(double Radians) {
        return Math.cos(Radians);
    }

    public static double CosD(double Degrees) {
        return Math.cos((Degrees / 180.0d) * 3.141592653589793d);
    }

    public static double Tan(double Radians) {
        return Math.tan(Radians);
    }

    public static double TanD(double Degrees) {
        return Math.tan((Degrees / 180.0d) * 3.141592653589793d);
    }

    public static double Power(double Base, double Exponent) {
        return Math.pow(Base, Exponent);
    }

    public static double Sqrt(double Value) {
        return Math.sqrt(Value);
    }

    public static double ASin(double Value) {
        return Math.asin(Value);
    }

    public static double ASinD(double Value) {
        return (Math.asin(Value) / 3.141592653589793d) * 180.0d;
    }

    public static double ACos(double Value) {
        return Math.acos(Value);
    }

    public static double ACosD(double Value) {
        return (Math.acos(Value) / 3.141592653589793d) * 180.0d;
    }

    public static double ATan(double Value) {
        return Math.atan(Value);
    }

    public static double ATanD(double Value) {
        return (Math.atan(Value) / 3.141592653589793d) * 180.0d;
    }

    public static double ATan2(double Y, double X) {
        return Math.atan2(Y, X);
    }

    public static double ATan2D(double Y, double X) {
        return (Math.atan2(Y, X) / 3.141592653589793d) * 180.0d;
    }

    public static double Logarithm(double Number, double Base) {
        return Math.log(Number) / Math.log(Base);
    }

    public static long Round(double Number) {
        return Math.round(Number);
    }

    public static double Round2(double Number, int DecimalPlaces) {
        double shift = Math.pow(10.0d, DecimalPlaces);
        return Math.round(Number * shift) / shift;
    }

    public static double Floor(double Number) {
        return Math.floor(Number);
    }

    public static double Ceil(double Number) {
        return Math.ceil(Number);
    }

    public static int Asc(char Char) {
        return Char;
    }

    public static char Chr(int UnicodeValue) {
        return (char) UnicodeValue;
    }

    @BA.RaisesSynchronousEvents
    public static void DoEvents() {
        Msgbox.sendCloseMyLoopMessage();
        Msgbox.waitForMessage(false, true);
    }

    public static void ToastMessageShow(CharSequence Message, boolean LongDuration) {
        Toast.makeText(BA.applicationContext, Message, LongDuration ? 1 : 0).show();
    }

    @BA.RaisesSynchronousEvents
    public static void Msgbox(CharSequence Message, CharSequence Title, BA ba) {
        Msgbox2(Message, Title, "OK", "", "", null, ba);
    }

    @BA.RaisesSynchronousEvents
    public static int Msgbox2(CharSequence Message, CharSequence Title, String Positive, String Cancel, String Negative, Bitmap Icon, BA ba) {
        Msgbox.DialogResponse dr = new Msgbox.DialogResponse(false);
        Msgbox.msgbox(createMsgboxAlertDialog(Message, Title, Positive, Cancel, Negative, Icon, ba, dr), false);
        return dr.res;
    }

    public static void MsgboxAsync(CharSequence Message, CharSequence Title, BA mine) {
        Msgbox2Async(Message, Title, "OK", "", "", null, mine, true);
    }

    public static Object Msgbox2Async(CharSequence Message, CharSequence Title, String Positive, String Cancel, String Negative, CanvasWrapper.BitmapWrapper Icon, final BA mine, boolean Cancelable) {
        AlertDialog ad = createMsgboxAlertDialog(Message, Title, Positive, Cancel, Negative, Icon == null ? null : Icon.getObjectOrNull(), mine.sharedProcessBA.activityBA.get(), new DialogInterface.OnClickListener() { // from class: anywheresoftware.b4a.keywords.Common.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                mine.raiseEvent(dialog, "msgbox_result", Integer.valueOf(which));
            }
        });
        ad.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: anywheresoftware.b4a.keywords.Common.2
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialog) {
                mine.raiseEvent(dialog, "msgbox_result", -3);
            }
        });
        return showAndTrackDialog(ad, Cancelable);
    }

    private static AlertDialog createMsgboxAlertDialog(CharSequence Message, CharSequence Title, String Positive, String Cancel, String Negative, Bitmap Icon, BA ba, DialogInterface.OnClickListener listener) {
        AlertDialog.Builder b = new AlertDialog.Builder(ba.context);
        b.setTitle(Title).setMessage(Message);
        if (Positive.length() > 0) {
            b.setPositiveButton(Positive, listener);
        }
        if (Negative.length() > 0) {
            b.setNegativeButton(Negative, listener);
        }
        if (Cancel.length() > 0) {
            b.setNeutralButton(Cancel, listener);
        }
        if (Icon != null) {
            BitmapDrawable bd = new BitmapDrawable();
            bd.Initialize(Icon);
            b.setIcon(bd.getObject());
        }
        return b.create();
    }

    @BA.RaisesSynchronousEvents
    public static int InputList(List Items, CharSequence Title, int CheckedItem, BA ba) {
        Msgbox.DialogResponse dr = new Msgbox.DialogResponse(true);
        Msgbox.msgbox(createInputList(Items, Title, CheckedItem, ba, dr), false);
        return dr.res;
    }

    public static Object InputListAsync(List Items, CharSequence Title, int CheckedItem, final BA mine, boolean Cancelable) {
        AlertDialog ad = createInputList(Items, Title, CheckedItem, mine.sharedProcessBA.activityBA.get(), new DialogInterface.OnClickListener() { // from class: anywheresoftware.b4a.keywords.Common.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                mine.raiseEvent(dialog, "inputlist_result", Integer.valueOf(which));
            }
        });
        ad.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: anywheresoftware.b4a.keywords.Common.4
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialog) {
                mine.raiseEvent(dialog, "inputlist_result", -3);
            }
        });
        return showAndTrackDialog(ad, Cancelable);
    }

    private static AlertDialog createInputList(List Items, CharSequence Title, int CheckedItem, BA ba, DialogInterface.OnClickListener listener) {
        AlertDialog.Builder b = new AlertDialog.Builder(ba.context);
        CharSequence[] items = new CharSequence[Items.getSize()];
        for (int i = 0; i < Items.getSize(); i++) {
            Object o = Items.Get(i);
            if (o instanceof CharSequence) {
                items[i] = (CharSequence) o;
            } else {
                items[i] = String.valueOf(o);
            }
        }
        b.setSingleChoiceItems(items, CheckedItem, listener);
        b.setTitle(Title);
        return b.create();
    }

    @BA.Hide
    public static Dialog showAndTrackDialog(Dialog ad, boolean Cancelable) {
        ad.setCancelable(Cancelable);
        ad.setCanceledOnTouchOutside(Cancelable);
        ad.show();
        Msgbox.trackAsyncDialog(ad);
        return ad;
    }

    @BA.RaisesSynchronousEvents
    public static void InputMap(Map Items, CharSequence Title, BA ba) {
        Msgbox.DialogResponse dr = new Msgbox.DialogResponse(false);
        Msgbox.msgbox(createInputMap(Items, Title, ba, dr), false);
    }

    public static Object InputMapAsync(Map Items, CharSequence Title, final BA mine, boolean Cancelable) {
        AlertDialog ad = createInputMap(Items, Title, mine.sharedProcessBA.activityBA.get(), new DialogInterface.OnClickListener() { // from class: anywheresoftware.b4a.keywords.Common.5
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                mine.raiseEvent(dialog, "inputmap_result", new Object[0]);
            }
        });
        ad.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: anywheresoftware.b4a.keywords.Common.6
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialog) {
                mine.raiseEvent(dialog, "inputmap_result", new Object[0]);
            }
        });
        return showAndTrackDialog(ad, Cancelable);
    }

    private static AlertDialog createInputMap(final Map Items, CharSequence Title, BA ba, DialogInterface.OnClickListener listener) {
        AlertDialog.Builder b = new AlertDialog.Builder(ba.context);
        final CharSequence[] items = new CharSequence[Items.getSize()];
        boolean[] checked = new boolean[Items.getSize()];
        int i = 0;
        for (Map.Entry<Object, Object> e : Items.getObject().entrySet()) {
            if (!(e.getKey() instanceof String)) {
                throw new RuntimeException("Keys must be strings.");
            }
            items[i] = (String) e.getKey();
            Object o = e.getValue();
            if (o instanceof Boolean) {
                checked[i] = ((Boolean) o).booleanValue();
            } else {
                checked[i] = Boolean.parseBoolean(String.valueOf(o));
            }
            i++;
        }
        b.setMultiChoiceItems(items, checked, new DialogInterface.OnMultiChoiceClickListener() { // from class: anywheresoftware.b4a.keywords.Common.7
            @Override // android.content.DialogInterface.OnMultiChoiceClickListener
            public void onClick(DialogInterface dialog, int which, boolean isChecked) {
                if (isChecked) {
                    Items.Put(items[which], true);
                } else {
                    Items.Put(items[which], false);
                }
            }
        });
        b.setTitle(Title);
        b.setPositiveButton("Ok", listener);
        return b.create();
    }

    @BA.RaisesSynchronousEvents
    public static List InputMultiList(List Items, CharSequence Title, BA ba) {
        AlertDialog.Builder b = new AlertDialog.Builder(ba.context);
        CharSequence[] items = new CharSequence[Items.getSize()];
        for (int i = 0; i < Items.getSize(); i++) {
            Object o = Items.Get(i);
            if (o instanceof CharSequence) {
                items[i] = (CharSequence) o;
            } else {
                items[i] = String.valueOf(o);
            }
        }
        Msgbox.DialogResponse dr = new Msgbox.DialogResponse(false);
        final List result = new List();
        result.Initialize();
        b.setMultiChoiceItems(items, (boolean[]) null, new DialogInterface.OnMultiChoiceClickListener() { // from class: anywheresoftware.b4a.keywords.Common.8
            @Override // android.content.DialogInterface.OnMultiChoiceClickListener
            public void onClick(DialogInterface dialog, int which, boolean isChecked) {
                if (isChecked) {
                    result.Add(Integer.valueOf(which));
                } else {
                    int i2 = result.IndexOf(Integer.valueOf(which));
                    result.RemoveAt(i2);
                }
            }
        });
        b.setTitle(Title);
        b.setPositiveButton("Ok", dr);
        Msgbox.msgbox(b.create(), false);
        if (dr.res != -1) {
            result.Clear();
        } else {
            result.Sort(true);
        }
        return result;
    }

    public static void ProgressDialogShow(BA ba, CharSequence Text) {
        ProgressDialogShow2(ba, Text, true);
    }

    public static void ProgressDialogShow2(BA ba, CharSequence Text, boolean Cancelable) {
        ProgressDialogHide();
        Msgbox.pd = new WeakReference<>(ProgressDialog.show(ba.context, "", Text, true, Cancelable));
    }

    public static void ProgressDialogHide() {
        Msgbox.dismissProgressDialog();
    }

    public static String GetType(Object object) {
        return object.getClass().getName();
    }

    public static boolean IsDevTool(String ToolName) {
        return ToolName.toLowerCase(BA.cul).equals("b4a");
    }

    public static int DipToCurrent(int Length) {
        return (int) (Density * Length);
    }

    public static int PerXToCurrent(float Percentage, BA ba) {
        return (int) ((Percentage / 100.0f) * ba.vg.getWidth());
    }

    public static int PerYToCurrent(float Percentage, BA ba) {
        return (int) ((Percentage / 100.0f) * ba.vg.getHeight());
    }

    public static boolean IsNumber(String Text) {
        try {
            Double.parseDouble(Text);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static B4AException LastException(BA ba) {
        B4AException e = new B4AException();
        e.setObject(ba.getLastException());
        return e;
    }

    public static LayoutValues GetDeviceLayoutValues(BA ba) {
        DisplayMetrics dm = BA.applicationContext.getResources().getDisplayMetrics();
        LayoutValues deviceValues = new LayoutValues();
        deviceValues.Scale = dm.density;
        deviceValues.Width = dm.widthPixels;
        deviceValues.Height = dm.heightPixels;
        return deviceValues;
    }

    public static void StartActivity(BA mine, Object Activity) throws ClassNotFoundException {
        Intent i = getComponentIntent(mine, Activity);
        BA activityBA = null;
        if (mine.sharedProcessBA.activityBA != null) {
            BA activityBA2 = mine.sharedProcessBA.activityBA.get();
            activityBA = activityBA2;
        }
        if (activityBA != null) {
            i.addFlags(131072);
            activityBA.context.startActivity(i);
        } else {
            i.addFlags(268435456);
            mine.context.startActivity(i);
        }
    }

    public static void StartService(final BA mine, final Object Service) throws ClassNotFoundException {
        if (BA.shellMode) {
            BA.handler.post(new BA.B4ARunnable() { // from class: anywheresoftware.b4a.keywords.Common.9
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        mine.context.startService(Common.getComponentIntent(mine, Service));
                    } catch (ClassNotFoundException e) {
                        throw new RuntimeException(e);
                    }
                }
            });
            return;
        }
        BA.handler.post(new Runnable() { // from class: anywheresoftware.b4a.keywords.Common.10
            @Override // java.lang.Runnable
            public void run() {
                Msgbox.isDismissing = false;
            }
        });
        mine.context.startService(getComponentIntent(mine, Service));
        Msgbox.isDismissing = true;
    }

    public static void StartServiceAt(BA mine, Object Service, long Time, boolean DuringSleep) throws ClassNotFoundException {
        AlarmManager am = (AlarmManager) BA.applicationContext.getSystemService(NotificationCompatApi21.CATEGORY_ALARM);
        PendingIntent pi = createPendingIntentForAlarmManager(mine, Service);
        if (Build.VERSION.SDK_INT >= 23 && DuringSleep) {
            am.setAndAllowWhileIdle(0, Time, pi);
        } else {
            am.set(DuringSleep ? 0 : 1, Time, pi);
        }
    }

    public static void StartServiceAtExact(BA mine, Object Service, long Time, boolean DuringSleep) throws Exception {
        AlarmManager am = (AlarmManager) BA.applicationContext.getSystemService(NotificationCompatApi21.CATEGORY_ALARM);
        PendingIntent pi = createPendingIntentForAlarmManager(mine, Service);
        if (Build.VERSION.SDK_INT >= 23 && DuringSleep) {
            am.setExactAndAllowWhileIdle(0, Time, pi);
        } else if (Build.VERSION.SDK_INT >= 19) {
            am.setExact(DuringSleep ? 0 : 1, Time, pi);
        } else {
            am.set(DuringSleep ? 0 : 1, Time, pi);
        }
    }

    private static PendingIntent createPendingIntentForAlarmManager(BA mine, Object Service) throws ClassNotFoundException {
        Intent in = new Intent(BA.applicationContext, getComponentClass(mine, Service, true));
        return PendingIntent.getBroadcast(mine.context, 1, in, 134217728);
    }

    public static void CancelScheduledService(BA mine, Object Service) throws ClassNotFoundException {
        AlarmManager am = (AlarmManager) BA.applicationContext.getSystemService(NotificationCompatApi21.CATEGORY_ALARM);
        am.cancel(createPendingIntentForAlarmManager(mine, Service));
    }

    @BA.Hide
    public static Class<?> getComponentClass(BA mine, Object component, boolean receiver) throws ClassNotFoundException {
        Class<?> resClass = null;
        if (component instanceof Class) {
            resClass = (Class) component;
        } else if (component == null || component.toString().length() == 0) {
            resClass = Class.forName(mine.className);
        } else if (component instanceof String) {
            resClass = Class.forName(String.valueOf(BA.packageName) + "." + ((String) component).toLowerCase(BA.cul));
        }
        if (resClass == null) {
            return null;
        }
        if (receiver) {
            String serviceName = resClass.getName().substring(resClass.getName().lastIndexOf(".") + 1);
            resClass = Class.forName(String.valueOf(resClass.getName()) + "$" + serviceName + "_BR");
        }
        return resClass;
    }

    @BA.Hide
    public static Intent getComponentIntent(BA mine, Object component) throws ClassNotFoundException {
        Class<?> cls = getComponentClass(mine, component, false);
        if (cls != null) {
            Intent i = new Intent(mine.context, cls);
            return i;
        }
        Intent i2 = (Intent) component;
        return i2;
    }

    public static void StopService(BA mine, Object Service) throws ClassNotFoundException {
        mine.context.stopService(getComponentIntent(mine, Service));
    }

    public static boolean SubExists(BA mine, Object Object, String Sub) throws IllegalAccessException, NoSuchFieldException, SecurityException, ClassNotFoundException, IllegalArgumentException {
        BA ba;
        if (Object == null || (ba = getComponentBA(mine, Object)) == null) {
            return false;
        }
        return ba.subExists(Sub.toLowerCase(BA.cul));
    }

    @BA.RaisesSynchronousEvents
    @BA.DesignerName("CallSub")
    public static Object CallSubNew(BA mine, Object Component, String Sub) throws Exception {
        return CallSub4(false, mine, Component, Sub, null);
    }

    @BA.RaisesSynchronousEvents
    @BA.DesignerName("CallSub2")
    public static Object CallSubNew2(BA mine, Object Component, String Sub, Object Argument) throws Exception {
        return CallSub4(false, mine, Component, Sub, new Object[]{Argument});
    }

    @BA.RaisesSynchronousEvents
    @BA.DesignerName("CallSub3")
    public static Object CallSubNew3(BA mine, Object Component, String Sub, Object Argument1, Object Argument2) throws Exception {
        return CallSub4(false, mine, Component, Sub, new Object[]{Argument1, Argument2});
    }

    @BA.Hide
    public static Object CallSubDebug(BA mine, Object Component, String Sub) throws Exception {
        return Class.forName("anywheresoftware.b4a.debug.Debug").getDeclaredMethod("CallSubNew", BA.class, Object.class, String.class).invoke(null, mine, Component, Sub);
    }

    @BA.Hide
    public static Object CallSubDebug2(BA mine, Object Component, String Sub, Object Argument) throws Exception {
        return Class.forName("anywheresoftware.b4a.debug.Debug").getDeclaredMethod("CallSubNew2", BA.class, Object.class, String.class, Object.class).invoke(null, mine, Component, Sub, Argument);
    }

    @BA.Hide
    public static Object CallSubDebug3(BA mine, Object Component, String Sub, Object Argument1, Object Argument2) throws Exception {
        return Class.forName("anywheresoftware.b4a.debug.Debug").getDeclaredMethod("CallSubNew3", BA.class, Object.class, String.class, Object.class, Object.class).invoke(null, mine, Component, Sub, Argument1, Argument2);
    }

    private static Object CallSub4(boolean old, BA mine, Object Component, String Sub, Object[] Arguments) throws Exception {
        Object o = null;
        if (Component instanceof BA.SubDelegator) {
            Object o2 = ((BA.SubDelegator) Component).callSub(Sub, mine.eventsTarget, Arguments);
            if (o2 != BA.SubDelegator.SubNotFound) {
                if (o2 != null && (o2 instanceof ObjectWrapper)) {
                    return ((ObjectWrapper) o2).getObject();
                }
                return o2;
            }
            o = null;
        }
        BA ba = getComponentBA(mine, Component);
        if (ba != null) {
            boolean isTargetClass = Component instanceof B4AClass;
            o = ba.raiseEvent2(mine.eventsTarget, isTargetClass, Sub.toLowerCase(BA.cul), isTargetClass, Arguments);
        }
        if (old) {
            if (o == null) {
                o = "";
            }
            return String.valueOf(o);
        }
        if (o != null && (o instanceof ObjectWrapper)) {
            return ((ObjectWrapper) o).getObject();
        }
        return o;
    }

    public static void CallSubDelayed(BA mine, Object Component, String Sub) {
        CallSubDelayed4(mine, Component, Sub, null);
    }

    public static void CallSubDelayed2(BA mine, Object Component, String Sub, Object Argument) {
        CallSubDelayed4(mine, Component, Sub, new Object[]{Argument});
    }

    public static void CallSubDelayed3(BA mine, Object Component, String Sub, Object Argument1, Object Argument2) {
        CallSubDelayed4(mine, Component, Sub, new Object[]{Argument1, Argument2});
    }

    private static void CallSubDelayed4(final BA mine, final Object Component, final String Sub, final Object[] Arguments) {
        final Runnable runnable = new Runnable() { // from class: anywheresoftware.b4a.keywords.Common.11
            int retries = 5;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    final BA ba = Common.getComponentBA(mine, Component);
                    final Object sender = mine.eventsTarget;
                    if (ba == null || ba.isActivityPaused()) {
                        if (Component instanceof B4AClass) {
                            Common.Log("Object context is paused. Ignoring CallSubDelayed: " + Sub);
                            return;
                        }
                        Intent i = Common.getComponentIntent(mine, Component);
                        ComponentName cn = i.getComponent();
                        if (cn == null) {
                            Common.Log("ComponentName = null");
                            return;
                        }
                        Class<?> cls = Class.forName(cn.getClassName());
                        Field f = cls.getDeclaredField("mostCurrent");
                        f.setAccessible(true);
                        if (f.get(null) == null && this.retries == 5) {
                            if (Activity.class.isAssignableFrom(cls)) {
                                if (BA.isAnyActivityVisible()) {
                                    Common.StartActivity(mine, Component);
                                } else {
                                    this.retries = 0;
                                }
                            } else if (Service.class.isAssignableFrom(cls)) {
                                Common.StartService(mine, Component);
                            }
                        }
                        int i2 = this.retries - 1;
                        this.retries = i2;
                        if (i2 > 0) {
                            BA.handler.postDelayed(this, 100L);
                            return;
                        }
                        if (ba != null) {
                            final String str = Sub;
                            final Object[] objArr = Arguments;
                            Runnable msg = new Runnable() { // from class: anywheresoftware.b4a.keywords.Common.11.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    ba.raiseEvent2(sender, true, str.toLowerCase(BA.cul), true, objArr);
                                }
                            };
                            ba.addMessageToPausedMessageQueue("CallSubDelayed - " + Sub, msg);
                            return;
                        }
                        BA.addMessageToUninitializeActivity(cn.getClassName(), Sub.toLowerCase(BA.cul), sender, Arguments);
                        return;
                    }
                    if (BA.shellMode) {
                        ba.raiseEventFromDifferentThread(sender, null, 0, Sub.toLowerCase(BA.cul), false, Arguments);
                    } else {
                        ba.raiseEvent2(sender, true, Sub.toLowerCase(BA.cul), false, Arguments);
                    }
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
        };
        if (!BA.shellMode) {
            BA.handler.post(runnable);
        } else {
            BA.handler.post(new BA.B4ARunnable() { // from class: anywheresoftware.b4a.keywords.Common.12
                @Override // java.lang.Runnable
                public void run() {
                    runnable.run();
                }
            });
        }
    }

    public static boolean IsPaused(BA mine, Object Component) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, SecurityException, IllegalArgumentException {
        BA ba = getComponentBA(mine, Component);
        return ba == null || ba.isActivityPaused();
    }

    @BA.Hide
    public static BA getComponentBA(BA mine, Object Component) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, SecurityException, IllegalArgumentException {
        Class<?> c;
        if (Component instanceof Class) {
            c = (Class) Component;
        } else {
            if (Component instanceof B4AClass) {
                return ((B4AClass) Component).getBA();
            }
            if (Component == null || Component.toString().length() == 0) {
                return mine;
            }
            c = Class.forName(String.valueOf(BA.packageName) + "." + ((String) Component).toLowerCase(BA.cul));
        }
        return (BA) c.getField("processBA").get(null);
    }

    public static String CharsToString(char[] Chars, int StartOffset, int Length) {
        return new String(Chars, StartOffset, Length);
    }

    public static String BytesToString(byte[] Data, int StartOffset, int Length, String CharSet) throws UnsupportedEncodingException {
        return new String(Data, StartOffset, Length, CharSet);
    }

    @BA.Hide
    public static anywheresoftware.b4a.objects.collections.Map createMap(Object[] data) {
        anywheresoftware.b4a.objects.collections.Map m = new anywheresoftware.b4a.objects.collections.Map();
        m.Initialize();
        for (int i = 0; i < data.length; i += 2) {
            m.Put(data[i], data[i + 1]);
        }
        return m;
    }

    @BA.Hide
    public static List ArrayToList(Object[] Array) {
        List list = new List();
        list.setObject(Arrays.asList(Array));
        return list;
    }

    @BA.Hide
    public static List ArrayToList(int[] Array) {
        List list = new List();
        Object[] o = new Object[Array.length];
        for (int i = 0; i < Array.length; i++) {
            o[i] = Integer.valueOf(Array[i]);
        }
        list.setObject(Arrays.asList(o));
        return list;
    }

    @BA.Hide
    public static List ArrayToList(long[] Array) {
        List list = new List();
        Object[] o = new Object[Array.length];
        for (int i = 0; i < Array.length; i++) {
            o[i] = Long.valueOf(Array[i]);
        }
        list.setObject(Arrays.asList(o));
        return list;
    }

    @BA.Hide
    public static List ArrayToList(float[] Array) {
        List list = new List();
        Object[] o = new Object[Array.length];
        for (int i = 0; i < Array.length; i++) {
            o[i] = Float.valueOf(Array[i]);
        }
        list.setObject(Arrays.asList(o));
        return list;
    }

    @BA.Hide
    public static List ArrayToList(double[] Array) {
        List list = new List();
        Object[] o = new Object[Array.length];
        for (int i = 0; i < Array.length; i++) {
            o[i] = Double.valueOf(Array[i]);
        }
        list.setObject(Arrays.asList(o));
        return list;
    }

    @BA.Hide
    public static List ArrayToList(boolean[] Array) {
        List list = new List();
        Object[] o = new Object[Array.length];
        for (int i = 0; i < Array.length; i++) {
            o[i] = Boolean.valueOf(Array[i]);
        }
        list.setObject(Arrays.asList(o));
        return list;
    }

    @BA.Hide
    public static List ArrayToList(short[] Array) {
        List list = new List();
        Object[] o = new Object[Array.length];
        for (int i = 0; i < Array.length; i++) {
            o[i] = Short.valueOf(Array[i]);
        }
        list.setObject(Arrays.asList(o));
        return list;
    }

    @BA.Hide
    public static List ArrayToList(byte[] Array) {
        List list = new List();
        Object[] o = new Object[Array.length];
        for (int i = 0; i < Array.length; i++) {
            o[i] = Byte.valueOf(Array[i]);
        }
        list.setObject(Arrays.asList(o));
        return list;
    }

    public static boolean IsBackgroundTaskRunning(BA ba, Object ContainerObject, int TaskId) {
        return BA.isTaskRunning(ContainerObject, TaskId);
    }

    public static CanvasWrapper.BitmapWrapper LoadBitmap(String Dir, String FileName) throws IOException {
        CanvasWrapper.BitmapWrapper bw = new CanvasWrapper.BitmapWrapper();
        bw.Initialize(Dir, FileName);
        return bw;
    }

    public static CanvasWrapper.BitmapWrapper LoadBitmapSample(String Dir, String FileName, @BA.Pixel int MaxWidth, @BA.Pixel int MaxHeight) throws IOException {
        CanvasWrapper.BitmapWrapper bw = new CanvasWrapper.BitmapWrapper();
        bw.InitializeSample(Dir, FileName, MaxWidth, MaxHeight);
        return bw;
    }

    public static CanvasWrapper.BitmapWrapper LoadBitmapResize(String Dir, String FileName, @BA.Pixel int Width, @BA.Pixel int Height, boolean KeepAspectRatio) throws IOException {
        CanvasWrapper.BitmapWrapper bw = new CanvasWrapper.BitmapWrapper();
        bw.InitializeResize(Dir, FileName, Width, Height, KeepAspectRatio);
        return bw;
    }

    public static String SmartStringFormatter(String Format, Object Value) throws NumberFormatException {
        int minInts;
        int maxFracs;
        if (Format.length() == 0) {
            return BA.ObjectToString(Value);
        }
        if (Format.equals("date")) {
            return DateTime.Date(BA.ObjectToLongNumber(Value));
        }
        if (Format.equals("datetime")) {
            long l = BA.ObjectToLongNumber(Value);
            return String.valueOf(DateTime.Date(l)) + " " + DateTime.Time(l);
        }
        if (Format.equals("time")) {
            return DateTime.Time(BA.ObjectToLongNumber(Value));
        }
        if (Format.equals("xml")) {
            StringBuilder sb = new StringBuilder();
            String s = String.valueOf(Value);
            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                switch (c) {
                    case KeyCodes.KEYCODE_F /* 34 */:
                        sb.append("&quot;");
                        break;
                    case KeyCodes.KEYCODE_J /* 38 */:
                        sb.append("&amp;");
                        break;
                    case KeyCodes.KEYCODE_K /* 39 */:
                        sb.append("&#39;");
                        break;
                    case KeyCodes.KEYCODE_SHIFT_RIGHT /* 60 */:
                        sb.append("&lt;");
                        break;
                    case KeyCodes.KEYCODE_SPACE /* 62 */:
                        sb.append("&gt;");
                        break;
                    default:
                        sb.append(c);
                        break;
                }
            }
            return sb.toString();
        }
        int i2 = Format.indexOf(".");
        if (i2 > -1) {
            minInts = Integer.parseInt(Format.substring(0, i2));
            maxFracs = Integer.parseInt(Format.substring(i2 + 1));
        } else {
            minInts = Integer.parseInt(Format);
            maxFracs = Integer.MAX_VALUE;
        }
        try {
            return NumberFormat(BA.ObjectToNumber(Value), minInts, maxFracs);
        } catch (Exception e) {
            return "NaN";
        }
    }

    public static void Array() {
    }

    public static void CreateMap() {
    }

    public static void If() {
    }

    public static void Try() {
    }

    public static void Catch() {
    }

    public static void Dim() {
    }

    public static void While() {
    }

    public static void Until() {
    }

    public static void For() {
    }

    public static void Type() {
    }

    public static void Return() {
    }

    public static void Sub() {
    }

    public static void Exit() {
    }

    public static void Continue() {
    }

    public static void Select() {
    }

    public static void Is() {
    }

    public static void ExitApplication() {
        System.exit(0);
    }

    public static RemoteViews ConfigureHomeWidget(String LayoutFile, String EventName, int UpdateIntervalMinutes, String WidgetName, boolean CenterWidget) {
        return null;
    }

    public static Object Me(BA ba) {
        return null;
    }

    public static void Sleep(int Milliseconds) {
    }

    @BA.Hide
    public static void Sleep(final BA ba, final BA.ResumableSub rs, int Milliseconds) {
        BA.handler.postDelayed(new Runnable() { // from class: anywheresoftware.b4a.keywords.Common.13
            @Override // java.lang.Runnable
            public void run() {
                boolean isActivity = ba.processBA != null;
                if (isActivity && (ba.processBA.sharedProcessBA.activityBA == null || ba != ba.processBA.sharedProcessBA.activityBA.get())) {
                    BA.LogInfo("Sleep not resumed (context destroyed): " + rs.getClass().getName());
                    return;
                }
                if (ba.isActivityPaused()) {
                    if (isActivity) {
                        ba.processBA.addMessageToPausedMessageQueue("sleep", this);
                        return;
                    } else {
                        BA.LogInfo("Sleep not resumed (context is paused): " + rs.getClass().getName());
                        return;
                    }
                }
                try {
                    rs.resume(ba, null);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
        }, Milliseconds);
    }

    @BA.Hide
    public static void WaitFor(String SubName, BA ba, BA.ResumableSub rs, Object SenderFilter) {
        Object o;
        if (ba.waitForEvents == null) {
            ba.waitForEvents = new HashMap<>();
        }
        if (SenderFilter instanceof ObjectWrapper) {
            o = ((ObjectWrapper) SenderFilter).getObject();
        } else {
            o = SenderFilter;
        }
        if (o instanceof BA.ResumableSub) {
            BA.ResumableSub rsSenderFilter = (BA.ResumableSub) o;
            if (rsSenderFilter.completed) {
                throw new RuntimeException("Resumable sub already completed");
            }
            rsSenderFilter.waitForBA = ba;
        }
        LinkedList<BA.WaitForEvent> ll = ba.waitForEvents.get(SubName);
        if (ll == null) {
            ll = new LinkedList<>();
            ba.waitForEvents.put(SubName, ll);
        }
        boolean added = false;
        Iterator<BA.WaitForEvent> it = ll.iterator();
        while (it.hasNext()) {
            BA.WaitForEvent wfe = it.next();
            if (!added && ((o == null && wfe.noFilter()) || (o != null && o == wfe.senderFilter.get()))) {
                added = true;
                wfe.rs = rs;
            } else if (wfe.cleared()) {
                it.remove();
            }
        }
        if (!added) {
            BA.WaitForEvent wfe2 = new BA.WaitForEvent(rs, o);
            if (wfe2.noFilter()) {
                ll.addLast(wfe2);
            } else {
                ll.addFirst(wfe2);
            }
        }
    }

    @BA.Hide
    public static void ReturnFromResumableSub(final BA.ResumableSub rs, final Object returnValue) {
        BA.handler.post(new Runnable() { // from class: anywheresoftware.b4a.keywords.Common.14
            @Override // java.lang.Runnable
            public void run() {
                rs.completed = true;
                if (rs.waitForBA != null) {
                    rs.waitForBA.raiseEvent(rs, "complete", returnValue);
                }
            }
        });
    }

    @BA.ShortName("ResumableSub")
    public static class ResumableSubWrapper extends AbsObjectWrapper<BA.ResumableSub> {
        public boolean getCompleted() {
            return getObject().completed;
        }
    }
}
