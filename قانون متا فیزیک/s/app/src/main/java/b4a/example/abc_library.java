package b4a.example;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.support.v7.widget.ActivityChooserView;
import android.view.View;
import android.widget.TextView;
import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.agraham.byteconverter.ByteConverter;
import anywheresoftware.b4a.agraham.dialogs.InputDialog;
import anywheresoftware.b4a.agraham.reflection.Reflection;
import anywheresoftware.b4a.agraham.richstring.RichStringBuilder;
import anywheresoftware.b4a.keywords.Bit;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.keywords.LayoutValues;
import anywheresoftware.b4a.keywords.Regex;
import anywheresoftware.b4a.keywords.constants.Colors;
import anywheresoftware.b4a.keywords.constants.DialogResponse;
import anywheresoftware.b4a.keywords.constants.Gravity;
import anywheresoftware.b4a.objects.CompoundButtonWrapper;
import anywheresoftware.b4a.objects.ConcreteViewWrapper;
import anywheresoftware.b4a.objects.ContentResolverWrapper;
import anywheresoftware.b4a.objects.EditTextWrapper;
import anywheresoftware.b4a.objects.HorizontalScrollViewWrapper;
import anywheresoftware.b4a.objects.ImageViewWrapper;
import anywheresoftware.b4a.objects.IntentWrapper;
import anywheresoftware.b4a.objects.LabelWrapper;
import anywheresoftware.b4a.objects.ListViewWrapper;
import anywheresoftware.b4a.objects.MediaPlayerWrapper;
import anywheresoftware.b4a.objects.ProgressBarWrapper;
import anywheresoftware.b4a.objects.ScrollViewWrapper;
import anywheresoftware.b4a.objects.SpinnerWrapper;
import anywheresoftware.b4a.objects.StringUtils;
import anywheresoftware.b4a.objects.collections.JSONParser;
import anywheresoftware.b4a.objects.collections.List;
import anywheresoftware.b4a.objects.collections.Map;
import anywheresoftware.b4a.objects.drawable.BitmapDrawable;
import anywheresoftware.b4a.objects.drawable.CanvasWrapper;
import anywheresoftware.b4a.objects.drawable.ColorDrawable;
import anywheresoftware.b4a.objects.drawable.StateListDrawable;
import anywheresoftware.b4a.objects.streams.File;
import anywheresoftware.b4a.phone.PackageManagerWrapper;
import anywheresoftware.b4a.phone.Phone;
import anywheresoftware.b4j.object.JavaObject;
import com.rootsoft.togglelibrary.ToggleLibrary;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import uk.co.martinpearman.b4a.androidresources.AndroidResources;

/* loaded from: classes.dex */
public class abc_library extends B4AClass.ImplB4AClass implements BA.SubDelegator {
    private static HashMap<String, Method> htSubs;
    public Common __c = null;
    public Phone _ytp = null;
    public int _asdasdas = 0;
    public Reflection _asdasdr = null;
    public IntentWrapper _iwqeqweqwe = null;
    public Object _contentresolverasdas = null;
    public httputils2service _httputils2service = null;

    private void innerInitialize(BA ba) throws Exception {
        if (this.ba == null) {
            this.ba = new BA(ba, this, htSubs, "b4a.example.abc_library");
            if (htSubs == null) {
                this.ba.loadHtSubs(getClass());
                htSubs = this.ba.htSubs;
            }
        }
        if (BA.isShellModeRuntimeCheck(this.ba)) {
            getClass().getMethod("_class_globals", abc_library.class).invoke(this, null);
        } else {
            this.ba.raiseEvent2(null, true, "class_globals", false, new Object[0]);
        }
    }

    public String _additemspinner(SpinnerWrapper spinnerWrapper, String str, int i, int i2) throws Exception {
        RichStringBuilder.RichString richString = new RichStringBuilder.RichString();
        richString.Initialize(BA.ObjectToCharSequence(str));
        richString.BackColor(i, 0, str.length());
        richString.Color(i2, 0, str.length());
        spinnerWrapper.AddAll(Common.ArrayToList(new Object[]{richString.getObject()}));
        return "";
    }

    public String _call(String str) throws Exception {
        IntentWrapper intentWrapper = new IntentWrapper();
        intentWrapper.Initialize(IntentWrapper.ACTION_CALL, "tel:" + str.replace("#", "%23"));
        Common common = this.__c;
        Common.StartActivity(this.ba, intentWrapper.getObject());
        return "";
    }

    public String _centerview(ConcreteViewWrapper concreteViewWrapper, ConcreteViewWrapper concreteViewWrapper2) throws Exception {
        concreteViewWrapper.setLeft((int) ((concreteViewWrapper2.getWidth() / 2.0d) - (concreteViewWrapper.getWidth() / 2.0d)));
        concreteViewWrapper.setTop((int) ((concreteViewWrapper2.getHeight() / 2.0d) - (concreteViewWrapper.getHeight() / 2.0d)));
        return "";
    }

    public String _changeprogresscolor(ProgressBarWrapper progressBarWrapper) throws Exception {
        JavaObject javaObject = new JavaObject();
        javaObject.setObject(progressBarWrapper.getObject());
        Common common = this.__c;
        javaObject.setObject(javaObject.RunMethod("getIndeterminateDrawable", (Object[]) Common.Null));
        javaObject.RunMethod("setColorFilter", new Object[]{"Theme_Header", "MULTIPLY"});
        return "";
    }

    public String _class_globals() throws Exception {
        this._ytp = new Phone();
        this._asdasdas = 0;
        this._asdasdr = new Reflection();
        this._iwqeqweqwe = new IntentWrapper();
        this._contentresolverasdas = new Object();
        return "";
    }

    public String _convertnumbers2persian(String str) throws Exception {
        String[] strArr = {"٠", "١", "٢", "٣", "٤", "٥", "٦", "٧", "٨", "٩"};
        Arrays.fill(strArr, "");
        int length = str.length() - 1;
        String strReplace = str;
        for (int i = 0; i <= length; i = i + 0 + 1) {
            strReplace = strReplace.replace(BA.ObjectToString(Character.valueOf(str.charAt(i))), strArr[(int) Double.parseDouble(str.substring(i, i + 1))]);
        }
        return strReplace;
    }

    public String _converttotimeformat(int i) throws Exception {
        Common common = this.__c;
        int iRound = (int) Common.Round((i - 500) / 1000.0d);
        Common common2 = this.__c;
        int iFloor = (int) Common.Floor(iRound / 60.0d);
        StringBuilder sb = new StringBuilder();
        Common common3 = this.__c;
        StringBuilder sbAppend = sb.append(Common.NumberFormat((int) ((i / 3600000.0d) % 60.0d), 2, 0)).append(":");
        Common common4 = this.__c;
        StringBuilder sbAppend2 = sbAppend.append(Common.NumberFormat(iFloor % 60, 2, 0)).append(":");
        Common common5 = this.__c;
        StringBuilder sbAppend3 = sbAppend2.append(Common.NumberFormat(iRound % 60, 2, 0)).append(",");
        Common common6 = this.__c;
        return sbAppend3.append(Common.NumberFormat(i % 1000, 3, 0)).toString();
    }

    public String _deletefolderrecursive(String str) throws Exception {
        Common common = this.__c;
        File file = Common.File;
        List listListFiles = File.ListFiles(str);
        int size = listListFiles.getSize();
        for (int i = 0; i < size; i++) {
            String strObjectToString = BA.ObjectToString(listListFiles.Get(i));
            Common common2 = this.__c;
            File file2 = Common.File;
            if (File.IsDirectory(str, strObjectToString)) {
                Common common3 = this.__c;
                File file3 = Common.File;
                _deletefolderrecursive(File.Combine(str, strObjectToString));
            }
            Common common4 = this.__c;
            File file4 = Common.File;
            File.Delete(str, strObjectToString);
        }
        return "";
    }

    public String _deletelinelistview(ListViewWrapper listViewWrapper, int i, int i2) throws Exception {
        Reflection reflection = new Reflection();
        reflection.Target = listViewWrapper.getObject();
        ColorDrawable colorDrawable = new ColorDrawable();
        colorDrawable.Initialize(i, 0);
        reflection.RunMethod4("setDivider", new Object[]{colorDrawable.getObject()}, new String[]{"android.graphics.drawable.Drawable"});
        reflection.RunMethod2("setDividerHeight", BA.NumberToString(i2), "java.lang.int");
        return "";
    }

    public String _directorydelete(String str, String str2) throws Exception {
        Common common = this.__c;
        File file = Common.File;
        _deletefolderrecursive(File.Combine(str, str2));
        Common common2 = this.__c;
        File file2 = Common.File;
        File.Delete(str, str2);
        return "";
    }

    public long _directorysize(String str) throws Exception {
        Common common = this.__c;
        File file = Common.File;
        List listListFiles = File.ListFiles(str);
        int size = listListFiles.getSize();
        long jSize = 0;
        for (int i = 0; i < size; i++) {
            String strObjectToString = BA.ObjectToString(listListFiles.Get(i));
            Common common2 = this.__c;
            File file2 = Common.File;
            if (File.IsDirectory(str, strObjectToString)) {
                Common common3 = this.__c;
                File file3 = Common.File;
                _directorysize(File.Combine(str, strObjectToString));
            } else {
                Common common4 = this.__c;
                File file4 = Common.File;
                jSize += File.Size(str, strObjectToString);
            }
        }
        return jSize;
    }

    public String _disablescroolbar_horizontal(HorizontalScrollViewWrapper horizontalScrollViewWrapper) throws Exception {
        Reflection reflection = new Reflection();
        reflection.Target = horizontalScrollViewWrapper.getObject();
        Common common = this.__c;
        reflection.RunMethod2("setHorizontalScrollBarEnabled", BA.ObjectToString(false), "java.lang.boolean");
        return "";
    }

    public String _disablescroolbar_vertical(ScrollViewWrapper scrollViewWrapper) throws Exception {
        Reflection reflection = new Reflection();
        reflection.Target = scrollViewWrapper.getObject();
        Common common = this.__c;
        reflection.RunMethod2("setVerticalScrollBarEnabled", BA.ObjectToString(false), "java.lang.boolean");
        return "";
    }

    public String _dontshow_suggestion(EditTextWrapper editTextWrapper) throws Exception {
        Common common = this.__c;
        Bit bit = Common.Bit;
        editTextWrapper.setInputType(Bit.Or(editTextWrapper.getInputType(), 524288));
        return "";
    }

    public String _escapeurl(String str) throws Exception {
        String strReplace = str.replace("%", "%25").replace(" ", "%20").replace("", "%3E").replace("#", "%23").replace("{", "%7B").replace("}", "%7D").replace("|", "%7C").replace("\\", "%5C").replace("^", "%5E").replace("~", "%7E").replace("[", "%5B").replace("]", "%5D").replace("`", "%60").replace(";", "%3B").replace("/", "%2F").replace("?", "%3F").replace(":", "%3A").replace("@", "%40").replace("=", "%3D").replace("&", "%26").replace("$", "%24").replace("+", "%2B").replace("-", "%2D");
        Common common = this.__c;
        return strReplace.replace(Common.CRLF, "%0D%0A");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String _fitcenterbitmap(ImageViewWrapper imageViewWrapper, String str, String str2) throws Exception {
        new CanvasWrapper.BitmapWrapper();
        Common common = this.__c;
        CanvasWrapper.BitmapWrapper bitmapWrapperLoadBitmap = Common.LoadBitmap(str, str2);
        CanvasWrapper canvasWrapper = new CanvasWrapper();
        canvasWrapper.Initialize((View) imageViewWrapper.getObject());
        CanvasWrapper.RectWrapper rectWrapper = new CanvasWrapper.RectWrapper();
        if (bitmapWrapperLoadBitmap.getWidth() / bitmapWrapperLoadBitmap.getHeight() > imageViewWrapper.getWidth() / imageViewWrapper.getHeight()) {
            int height = (int) ((imageViewWrapper.getHeight() - ((bitmapWrapperLoadBitmap.getHeight() / bitmapWrapperLoadBitmap.getWidth()) * imageViewWrapper.getWidth())) / 2.0d);
            rectWrapper.Initialize(0, height, imageViewWrapper.getWidth(), imageViewWrapper.getHeight() - height);
        } else {
            int width = (int) ((imageViewWrapper.getWidth() - ((bitmapWrapperLoadBitmap.getWidth() / bitmapWrapperLoadBitmap.getHeight()) * imageViewWrapper.getHeight())) / 2.0d);
            rectWrapper.Initialize(width, 0, imageViewWrapper.getWidth() - width, imageViewWrapper.getHeight());
        }
        Bitmap object = bitmapWrapperLoadBitmap.getObject();
        Common common2 = this.__c;
        canvasWrapper.DrawBitmap(object, (Rect) Common.Null, rectWrapper.getObject());
        imageViewWrapper.Invalidate();
        return "";
    }

    public String _formatfilesize(long j) throws Exception {
        String[] strArr = {"Byte", "KB", "MB", "GB", "TB", "PB", "EB", "ZB", "YB"};
        if (j == 0) {
            return "0 Bytes";
        }
        Common common = this.__c;
        long jAbs = (long) Common.Abs(j);
        Common common2 = this.__c;
        Common common3 = this.__c;
        int iFloor = (int) Common.Floor(Common.Logarithm(jAbs, 1024.0d));
        Common common4 = this.__c;
        double dPower = jAbs / Common.Power(1024.0d, iFloor);
        StringBuilder sb = new StringBuilder();
        Common common5 = this.__c;
        return sb.append(Common.NumberFormat(dPower, 1, 2)).append(" ").append(strArr[iFloor]).toString();
    }

    public boolean _getairplanemode() throws Exception {
        new Phone();
        return Phone.GetSettings("airplane_mode_on").equals(BA.NumberToString(1));
    }

    public CanvasWrapper.BitmapWrapper _getandroidicon(String str) throws Exception {
        try {
            new AndroidResources();
            BitmapDrawable bitmapDrawable = new BitmapDrawable();
            bitmapDrawable.setObject((android.graphics.drawable.BitmapDrawable) AndroidResources.GetAndroidDrawable(str));
            return (CanvasWrapper.BitmapWrapper) AbsObjectWrapper.ConvertToWrapper(new CanvasWrapper.BitmapWrapper(), bitmapDrawable.getBitmap());
        } catch (Exception e) {
            this.ba.setLastException(e);
            Common common = this.__c;
            Common.Log("not found icon");
            return null;
        }
    }

    public String _getcreatmobilename() throws Exception {
        new Phone();
        return Phone.getManufacturer();
    }

    public String _getdefaultlanguage() throws Exception {
        Reflection reflection = new Reflection();
        Common common = this.__c;
        Object[] objArr = (Object[]) Common.Null;
        Common common2 = this.__c;
        reflection.Target = reflection.RunStaticMethod("java.util.Locale", "getDefault", objArr, (String[]) Common.Null);
        return BA.ObjectToString(reflection.RunMethod("getDisplayName"));
    }

    public String _getdeviceid() throws Exception {
        Reflection reflection = new Reflection();
        if (((int) BA.ObjectToNumber(reflection.GetStaticField("android.os.Build$VERSION", "SDK_INT"))) < 9) {
            Common common = this.__c;
            File file = Common.File;
            Common common2 = this.__c;
            File file2 = Common.File;
            if (File.Exists(File.getDirInternal(), "__id")) {
                Common common3 = this.__c;
                File file3 = Common.File;
                Common common4 = this.__c;
                File file4 = Common.File;
                return File.ReadString(File.getDirInternal(), "__id");
            }
            Common common5 = this.__c;
            int iRnd = Common.Rnd(268435456, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED);
            Common common6 = this.__c;
            File file5 = Common.File;
            Common common7 = this.__c;
            File file6 = Common.File;
            File.WriteString(File.getDirInternal(), "__id", BA.NumberToString(iRnd));
            return BA.NumberToString(iRnd);
        }
        return BA.ObjectToString(reflection.GetStaticField("android.os.Build", "SERIAL"));
    }

    public float _getdevicephysicalsize() throws Exception {
        new LayoutValues();
        Common common = this.__c;
        LayoutValues layoutValuesGetDeviceLayoutValues = Common.GetDeviceLayoutValues(getActivityBA());
        Common common2 = this.__c;
        Common common3 = this.__c;
        double dPower = Common.Power((layoutValuesGetDeviceLayoutValues.Height / layoutValuesGetDeviceLayoutValues.Scale) / 160.0d, 2.0d);
        Common common4 = this.__c;
        return (float) Common.Sqrt(dPower + Common.Power((layoutValuesGetDeviceLayoutValues.Width / layoutValuesGetDeviceLayoutValues.Scale) / 160.0d, 2.0d));
    }

    public String _getimagepath(String str) throws Exception {
        new Regex.MatcherWrapper();
        Common common = this.__c;
        Regex regex = Common.Regex;
        Regex.MatcherWrapper matcherWrapperMatcher = Regex.Matcher("src\\s*=\\s*(.+?)\"", str);
        try {
            boolean zFind = matcherWrapperMatcher.Find();
            Common common2 = this.__c;
            if (!zFind) {
                return "";
            }
            return matcherWrapperMatcher.Group(1).substring(1);
        } catch (Exception e) {
            this.ba.setLastException(e);
            return "";
        }
    }

    public String _getpackagenamelist(List list) throws Exception {
        List listGetInstalledPackages = new PackageManagerWrapper().GetInstalledPackages();
        if (0 <= listGetInstalledPackages.getSize() - 1) {
            return BA.ObjectToString(listGetInstalledPackages.Get(0));
        }
        return "";
    }

    public boolean _gps_connection() throws Exception {
        new Phone();
        if (Phone.GetSettings("location_providers_allowed").indexOf("gps") > -1) {
            Common common = this.__c;
            return true;
        }
        Common common2 = this.__c;
        return false;
    }

    public String _initialize(BA ba) throws Exception {
        innerInitialize(ba);
        return "";
    }

    public String _inputtypes(EditTextWrapper editTextWrapper, int i) throws Exception {
        editTextWrapper.setInputType(i);
        return "";
    }

    public int _invertcolor(int i) throws Exception {
        return (-16777217) - i;
    }

    public String _isinitialized() throws Exception {
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public float _label_height(String str, LabelWrapper labelWrapper) throws Exception {
        float fMeasureMultilineTextHeight = new StringUtils().MeasureMultilineTextHeight((TextView) labelWrapper.getObject(), BA.ObjectToCharSequence(str));
        JavaObject javaObject = new JavaObject();
        javaObject.setObject(labelWrapper.getObject());
        Common common = this.__c;
        float fObjectToNumber = (float) BA.ObjectToNumber(javaObject.RunMethod("getLineHeight", (Object[]) Common.Null));
        javaObject.RunMethod("setLineSpacing", new Object[]{Float.valueOf(0.0f), Float.valueOf(1.0f)});
        Common common2 = this.__c;
        return (float) (((float) (fMeasureMultilineTextHeight * BA.ObjectToNumber(javaObject.RunMethod("getLineHeight", (Object[]) Common.Null)))) / fObjectToNumber);
    }

    public String _loadsym(String str) throws Exception {
        return str.replace("a", "α").replace("b", "в").replace("c", "c").replace("d", "∂").replace("e", "є").replace("f", "ƒ").replace("g", "g").replace("h", "н").replace("i", "ι").replace("j", "נ").replace("k", "к").replace("l", "ℓ").replace("m", "м").replace("n", "η").replace("o", "σ").replace("p", "ρ").replace("q", "q").replace("r", "я").replace("s", "ѕ").replace("t", "т").replace("u", "υ").replace("v", "ν").replace("w", "ω").replace("x", "χ").replace("y", "у").replace("z", "z").replace("A", "ƛ").replace("B", "Ɓ").replace("C", "Ƈ").replace("D", "Ɗ").replace("E", "Є").replace("F", "Ƒ").replace("G", "Ɠ").replace("H", "Ӈ").replace("I", "Ɩ").replace("J", "ʆ").replace("K", "Ƙ").replace("L", "Լ").replace("M", "M").replace("N", "Ɲ").replace("O", "Ơ").replace("P", "Ƥ").replace("Q", "Ƣ").replace("R", "Ʀ").replace("S", "Ƨ").replace("T", "Ƭ").replace("U", "Ʋ").replace("V", "Ɣ").replace("W", "Ɯ").replace("X", "Ҳ").replace("Y", "Ƴ").replace("Z", "Ȥ");
    }

    public String _mxplayer(String str) throws Exception {
        IntentWrapper intentWrapper = new IntentWrapper();
        intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, str);
        intentWrapper.SetComponent("com.mxtech.videoplayer.ad/.ActivityScreen");
        Common common = this.__c;
        Common.StartActivity(this.ba, intentWrapper.getObject());
        return "";
    }

    public String _mxplayer2() throws Exception {
        InputDialog.FileDialog fileDialog = new InputDialog.FileDialog();
        Common common = this.__c;
        fileDialog.setKeyboardPopUp(false);
        Common common2 = this.__c;
        fileDialog.setFastScroll(true);
        IntentWrapper intentWrapper = new IntentWrapper();
        String str = fileDialog.getFilePath() + "/" + fileDialog.getChosenName();
        Common common3 = this.__c;
        Common.Log(str);
        intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, str);
        intentWrapper.SetType("video/*");
        Common common4 = this.__c;
        Common.StartActivity(this.ba, intentWrapper.getObject());
        return "";
    }

    public String _opentelegram(String str) throws Exception {
        IntentWrapper intentWrapper = new IntentWrapper();
        intentWrapper.Initialize(IntentWrapper.ACTION_VIEW, "tg://resolve?domain=" + str);
        Common common = this.__c;
        Common.StartActivity(this.ba, intentWrapper.getObject());
        return "";
    }

    public String _phonewakestate(boolean z) throws Exception {
        new Phone.PhoneWakeState();
        Common common = this.__c;
        if (z) {
            BA ba = this.ba;
            Common common2 = this.__c;
            Phone.PhoneWakeState.KeepAlive(ba, true);
            return "";
        }
        Common common3 = this.__c;
        if (!z) {
            Phone.PhoneWakeState.ReleaseKeepAlive();
            return "";
        }
        return "";
    }

    public String _playringer() throws Exception {
        Reflection reflection = new Reflection();
        MediaPlayerWrapper mediaPlayerWrapper = new MediaPlayerWrapper();
        reflection.Target = File.ContentDir;
        reflection.Target = reflection.RunMethod("intern");
        mediaPlayerWrapper.Load(BA.ObjectToString(reflection.Target), "content://settings/system/ringtone");
        mediaPlayerWrapper.Play();
        return "";
    }

    public int _random(int i, int i2, List list) throws Exception {
        while (list.getSize() < (i2 - i) + 1) {
            Common common = this.__c;
            int iRnd = Common.Rnd(i, i2);
            if (list.IndexOf(Integer.valueOf(iRnd)) == -1) {
                list.Add(Integer.valueOf(iRnd));
                return iRnd;
            }
        }
        return 0;
    }

    public String _removeemoji(String str) throws Exception {
        Common common = this.__c;
        Regex regex = Common.Regex;
        return Regex.Replace("[^\\u0000-\\u00FF]", str, "");
    }

    public int[] _rgb(String str) throws Exception {
        Common common = this.__c;
        Bit bit = Common.Bit;
        int iParseInt = Bit.ParseInt(str.substring(1, 3), 16);
        Common common2 = this.__c;
        Bit bit2 = Common.Bit;
        int iParseInt2 = Bit.ParseInt(str.substring(3, 5), 16);
        Common common3 = this.__c;
        Bit bit3 = Common.Bit;
        return new int[]{iParseInt, iParseInt2, Bit.ParseInt(str.substring(5, 7), 16)};
    }

    public String _runapp(String str) throws Exception {
        new IntentWrapper();
        IntentWrapper intentWrapperGetApplicationIntent = new PackageManagerWrapper().GetApplicationIntent(str);
        if (intentWrapperGetApplicationIntent.IsInitialized()) {
            Common common = this.__c;
            Common.StartActivity(this.ba, intentWrapperGetApplicationIntent.getObject());
        }
        Common common2 = this.__c;
        Common.StartActivity(this.ba, intentWrapperGetApplicationIntent.getObject());
        return "";
    }

    public String _scrollbarcolor_horizontal(int i, HorizontalScrollViewWrapper horizontalScrollViewWrapper) throws Exception {
        ColorDrawable colorDrawable = new ColorDrawable();
        Common common = this.__c;
        int iDipToCurrent = Common.DipToCurrent(6);
        Common common2 = this.__c;
        Colors colors = Common.Colors;
        colorDrawable.Initialize2(i, 10, iDipToCurrent, 0);
        try {
            Reflection reflection = new Reflection();
            reflection.Target = horizontalScrollViewWrapper.getObject();
            reflection.Target = reflection.GetField("mScrollCache");
            reflection.Target = reflection.GetField("scrollBar");
            reflection.RunMethod4("setHorizontalThumbDrawable", new Object[]{colorDrawable.getObject()}, new String[]{"android.graphics.drawable.Drawable"});
            return "";
        } catch (Exception e) {
            this.ba.setLastException(e);
            return "";
        }
    }

    public String _scrollbarcolor_vertical(int i, ScrollViewWrapper scrollViewWrapper) throws Exception {
        ColorDrawable colorDrawable = new ColorDrawable();
        Common common = this.__c;
        int iDipToCurrent = Common.DipToCurrent(6);
        Common common2 = this.__c;
        Colors colors = Common.Colors;
        colorDrawable.Initialize2(i, 10, iDipToCurrent, 0);
        try {
            Reflection reflection = new Reflection();
            reflection.Target = scrollViewWrapper.getObject();
            reflection.Target = reflection.GetField("mScrollCache");
            reflection.Target = reflection.GetField("scrollBar");
            reflection.RunMethod4("setVerticalThumbDrawable", new Object[]{colorDrawable.getObject()}, new String[]{"android.graphics.drawable.Drawable"});
            return "";
        } catch (Exception e) {
            this.ba.setLastException(e);
            return "";
        }
    }

    public String _searchableedittext(EditTextWrapper editTextWrapper) throws Exception {
        JavaObject javaObject = new JavaObject();
        javaObject.setObject(editTextWrapper.getObject());
        javaObject.RunMethod("setImeOptions", new Object[]{3});
        return "";
    }

    public String _setairplanemode(boolean z) throws Exception {
        ToggleLibrary toggleLibrary = new ToggleLibrary();
        toggleLibrary.Initialize(this.ba);
        try {
            Common common = this.__c;
            if (!z) {
                toggleLibrary.TurnAirplaneModeOff();
            } else {
                Common common2 = this.__c;
                if (z) {
                    toggleLibrary.TurnAirplaneModeOn();
                }
            }
            return "";
        } catch (Exception e) {
            this.ba.setLastException(e);
            return "";
        }
    }

    public String _setbackground(CanvasWrapper.BitmapWrapper bitmapWrapper) throws Exception {
        try {
            Common common = this.__c;
            CharSequence charSequenceObjectToCharSequence = BA.ObjectToCharSequence("آیا مایل هستید عکس انتخاب شده به عنوان تصویر پس زمینه تنظیم گردد؟");
            CharSequence charSequenceObjectToCharSequence2 = BA.ObjectToCharSequence("");
            Common common2 = this.__c;
            int iMsgbox2 = Common.Msgbox2(charSequenceObjectToCharSequence, charSequenceObjectToCharSequence2, "بلی", "خیر", "", (Bitmap) Common.Null, getActivityBA());
            Common common3 = this.__c;
            DialogResponse dialogResponse = Common.DialogResponse;
            if (iMsgbox2 == -1) {
                Reflection reflection = new Reflection();
                reflection.Target = reflection.RunStaticMethod("android.app.WallpaperManager", "getInstance", new Object[]{reflection.GetContext(this.ba)}, new String[]{"android.content.Context"});
                reflection.RunMethod4("setBitmap", new Object[]{bitmapWrapper.getObject()}, new String[]{"android.graphics.Bitmap"});
                Common common4 = this.__c;
                CharSequence charSequenceObjectToCharSequence3 = BA.ObjectToCharSequence("عملیات با موفقیت انجام شد");
                Common common5 = this.__c;
                Common.ToastMessageShow(charSequenceObjectToCharSequence3, true);
                return "";
            }
            return "";
        } catch (Exception e) {
            this.ba.setLastException(e);
            Common common6 = this.__c;
            CharSequence charSequenceObjectToCharSequence4 = BA.ObjectToCharSequence("خطا");
            Common common7 = this.__c;
            Common.ToastMessageShow(charSequenceObjectToCharSequence4, true);
            return "";
        }
    }

    public String _setcolorlist(LabelWrapper labelWrapper, int i, int i2) throws Exception {
        new StateListDrawable();
        int[] iArr = new int[2];
        int[][] iArr2 = new int[2][];
        int length = iArr2.length;
        for (int i3 = 0; i3 < length; i3++) {
            iArr2[i3] = new int[1];
        }
        iArr[0] = i;
        iArr[1] = i2;
        iArr2[0][0] = 16842919;
        Reflection reflection = new Reflection();
        new Object();
        Object objCreateObject2 = reflection.CreateObject2("android.content.res.ColorStateList", new Object[]{iArr2, iArr}, new String[]{"[[I", "[I"});
        reflection.Target = labelWrapper.getObject();
        reflection.RunMethod4("setTextColor", new Object[]{objCreateObject2}, new String[]{"android.content.res.ColorStateList"});
        return "";
    }

    public String _setcolortintlist(CompoundButtonWrapper.CheckBoxWrapper checkBoxWrapper, int i, int i2, int i3) throws Exception {
        int[][] iArr = new int[3][];
        int length = iArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            iArr[i4] = new int[1];
        }
        iArr[0][0] = 16842912;
        iArr[1][0] = 16842910;
        iArr[2][0] = -16842910;
        JavaObject javaObject = new JavaObject();
        javaObject.InitializeNewInstance("android.content.res.ColorStateList", new Object[]{iArr, new int[]{i, i2, i3}});
        JavaObject javaObject2 = new JavaObject();
        javaObject2.setObject(checkBoxWrapper.getObject());
        javaObject2.RunMethod("setButtonTintList", new Object[]{javaObject.getObject()});
        return "";
    }

    public String _setcursorvisible(EditTextWrapper editTextWrapper, boolean z) throws Exception {
        JavaObject javaObject = new JavaObject();
        javaObject.setObject(editTextWrapper.getObject());
        javaObject.RunMethod("setCursorVisible", new Object[]{Boolean.valueOf(z)});
        return "";
    }

    public String _setdivider(ListViewWrapper listViewWrapper, int i, int i2) throws Exception {
        Reflection reflection = new Reflection();
        reflection.Target = listViewWrapper.getObject();
        ColorDrawable colorDrawable = new ColorDrawable();
        colorDrawable.Initialize(i, 0);
        reflection.RunMethod4("setDivider", new Object[]{colorDrawable.getObject()}, new String[]{"android.graphics.drawable.Drawable"});
        reflection.RunMethod2("setDividerHeight", BA.NumberToString(i2), "java.lang.int");
        return "";
    }

    public String _setimageviewalpha(ImageViewWrapper imageViewWrapper, float f) throws Exception {
        JavaObject javaObject = new JavaObject();
        javaObject.setObject(imageViewWrapper.getObject());
        javaObject.RunMethod("setImageAlpha", new Object[]{Float.valueOf(f)});
        return "";
    }

    public String _setprogressdrawable(ProgressBarWrapper progressBarWrapper, Object obj) throws Exception {
        Reflection reflection = new Reflection();
        new Object();
        Common common = this.__c;
        Gravity gravity = Common.Gravity;
        Object objCreateObject2 = reflection.CreateObject2("android.graphics.drawable.ClipDrawable", new Object[]{obj, 3, 1}, new String[]{"android.graphics.drawable.Drawable", "java.lang.int", "java.lang.int"});
        reflection.Target = progressBarWrapper.getObject();
        reflection.Target = reflection.RunMethod("getProgressDrawable");
        reflection.RunMethod4("setDrawableByLayerId", new Object[]{reflection.GetStaticField("android.R$id", "progress"), objCreateObject2}, new String[]{"java.lang.int", "android.graphics.drawable.Drawable"});
        return "";
    }

    public String _setrotation(ConcreteViewWrapper concreteViewWrapper, float f) throws Exception {
        JavaObject javaObject = new JavaObject();
        javaObject.setObject(concreteViewWrapper.getObject());
        javaObject.RunMethod("setRotation", new Object[]{Float.valueOf(f)});
        return "";
    }

    public String _setrotationx(ConcreteViewWrapper concreteViewWrapper, float f) throws Exception {
        JavaObject javaObject = new JavaObject();
        javaObject.setObject(concreteViewWrapper.getObject());
        javaObject.RunMethod("setRotationX", new Object[]{Float.valueOf(f)});
        return "";
    }

    public String _setrotationy(ConcreteViewWrapper concreteViewWrapper, float f) throws Exception {
        JavaObject javaObject = new JavaObject();
        javaObject.setObject(concreteViewWrapper.getObject());
        javaObject.RunMethod("setRotationY", new Object[]{Float.valueOf(f)});
        return "";
    }

    public String _settextisselectable(EditTextWrapper editTextWrapper, boolean z) throws Exception {
        JavaObject javaObject = new JavaObject();
        javaObject.setObject(editTextWrapper.getObject());
        javaObject.RunMethod("setTextIsSelectable", new Object[]{Boolean.valueOf(z)});
        return "";
    }

    public String _settextshadow(ConcreteViewWrapper concreteViewWrapper, float f, float f2, float f3, int i) throws Exception {
        Reflection reflection = new Reflection();
        reflection.Target = concreteViewWrapper.getObject();
        reflection.RunMethod4("setShadowLayer", new Object[]{Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3), Integer.valueOf(i)}, new String[]{"java.lang.float", "java.lang.float", "java.lang.float", "java.lang.int"});
        return "";
    }

    public String _shareinsocial(String str, String str2, String str3) throws Exception {
        ContentResolverWrapper.UriWrapper uriWrapper = new ContentResolverWrapper.UriWrapper();
        StringBuilder sbAppend = new StringBuilder().append("file://");
        Common common = this.__c;
        File file = Common.File;
        Common common2 = this.__c;
        File file2 = Common.File;
        uriWrapper.Parse(sbAppend.append(File.Combine(File.getDirRootExternal(), str2)).toString());
        IntentWrapper intentWrapper = new IntentWrapper();
        intentWrapper.Initialize(IntentWrapper.ACTION_SEND, "");
        intentWrapper.SetType("image/*");
        intentWrapper.PutExtra("android.intent.extra.STREAM", uriWrapper.getObject());
        intentWrapper.PutExtra("android.intent.extra.TEXT", str);
        if (str3.equals("instagram")) {
            intentWrapper.SetComponent("com.instagram.android/.activity.ShareHandlerActivity");
        } else {
            intentWrapper.SetComponent("com.twitter.android/.composer.ComposerActivity");
        }
        Common common3 = this.__c;
        Common.StartActivity(this.ba, intentWrapper.getObject());
        return "";
    }

    public String _showhomescreen() throws Exception {
        IntentWrapper intentWrapper = new IntentWrapper();
        intentWrapper.Initialize(IntentWrapper.ACTION_MAIN, "");
        intentWrapper.AddCategory("android.intent.category.HOME");
        intentWrapper.setFlags(268435456);
        Common common = this.__c;
        Common.StartActivity(this.ba, intentWrapper.getObject());
        return "";
    }

    public String _togglerecentapps() throws Exception {
        Reflection reflection = new Reflection();
        reflection.Target = reflection.RunStaticMethod("android.os.ServiceManager", "getService", new Object[]{"statusbar"}, new String[]{"java.lang.String"});
        reflection.Target = reflection.RunStaticMethod("com.android.internal.statusbar.IStatusBarService$Stub", "asInterface", new Object[]{reflection.Target}, new String[]{"android.os.IBinder"});
        reflection.RunMethod("toggleRecentApps");
        return "";
    }

    public String _truncatelabelcontent(LabelWrapper labelWrapper) throws Exception {
        JavaObject javaObject = new JavaObject();
        javaObject.setObject(labelWrapper.getObject());
        Common common = this.__c;
        javaObject.RunMethod("setSingleLine", new Object[]{true});
        javaObject.RunMethod("setEllipsize", new Object[]{"END"});
        return "";
    }

    public String _uts_edittext(int i) throws Exception {
        byte[] bArrIntsToBytes = new ByteConverter().IntsToBytes(new int[]{i});
        Common common = this.__c;
        return Common.BytesToString(bArrIntsToBytes, 0, 4, "UTF32");
    }

    public String _xml2json(String str) throws Exception {
        JavaObject javaObject = new JavaObject();
        JSONParser jSONParser = new JSONParser();
        JSONParser.JSONGenerator jSONGenerator = new JSONParser.JSONGenerator();
        Common common = this.__c;
        javaObject.InitializeNewInstance("org.json.XML", (Object[]) Common.Null);
        String strObjectToString = BA.ObjectToString(javaObject.RunMethod("toJSONObject", new Object[]{str}));
        new Map();
        jSONParser.Initialize(strObjectToString);
        jSONGenerator.Initialize(jSONParser.NextObject());
        return jSONGenerator.ToString();
    }

    public String _zoj_fard(int i, String str, String str2) throws Exception {
        return i % 2 == 0 ? str : str2;
    }

    @Override // anywheresoftware.b4a.BA.SubDelegator
    public Object callSub(String str, Object obj, Object[] objArr) throws Exception {
        BA.senderHolder.set(obj);
        return BA.SubDelegator.SubNotFound;
    }

    public Bitmap getTriangleShape(Bitmap bitmap) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(300, 300, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Path path = new Path();
        path.moveTo(300.0f / 2.0f, 0.0f);
        path.lineTo(300.0f, 300.0f);
        path.lineTo(0.0f, 300.0f);
        path.lineTo(300.0f / 2.0f, 0.0f);
        canvas.clipPath(path);
        canvas.drawBitmap(bitmap, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), new Rect(0, 0, 300, 300), (Paint) null);
        return bitmapCreateBitmap;
    }
}
