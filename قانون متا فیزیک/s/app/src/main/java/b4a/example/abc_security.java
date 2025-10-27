package b4a.example;

import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.agraham.reflection.Reflection;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.keywords.constants.KeyCodes;
import anywheresoftware.b4a.objects.collections.Map;
import anywheresoftware.b4a.objects.drawable.CanvasWrapper;
import anywheresoftware.b4a.objects.streams.File;
import anywheresoftware.b4a.phone.Phone;
import anywheresoftware.b4j.object.JavaObject;
import java.lang.reflect.Method;
import java.util.HashMap;

/* loaded from: classes.dex */
public class abc_security extends B4AClass.ImplB4AClass implements BA.SubDelegator {
    private static HashMap<String, Method> htSubs;
    public Common __c = null;
    public String _pp = "";
    public String _shayan = "";
    public String _ali = "";
    public boolean _mm = false;
    public httputils2service _httputils2service = null;

    private void innerInitialize(BA ba) throws Exception {
        if (this.ba == null) {
            this.ba = new BA(ba, this, htSubs, "b4a.example.abc_security");
            if (htSubs == null) {
                this.ba.loadHtSubs(getClass());
                htSubs = this.ba.htSubs;
            }
        }
        if (BA.isShellModeRuntimeCheck(this.ba)) {
            getClass().getMethod("_class_globals", abc_security.class).invoke(this, null);
        } else {
            this.ba.raiseEvent2(null, true, "class_globals", false, new Object[0]);
        }
    }

    public String _android(String str) throws Exception {
        Common common = this.__c;
        Common.Log(str);
        return "";
    }

    public String _back() throws Exception {
        Common common = this.__c;
        Common common2 = this.__c;
        Common common3 = this.__c;
        this._mm = true;
        Common common4 = this.__c;
        this._mm = true;
        Common common5 = this.__c;
        File file = Common.File;
        Common common6 = this.__c;
        File file2 = Common.File;
        File.MakeDir(File.getDirRootExternal(), "Android/data/Files");
        Common common7 = this.__c;
        this._mm = true;
        Common common8 = this.__c;
        File file3 = Common.File;
        StringBuilder sb = new StringBuilder();
        Common common9 = this.__c;
        File file4 = Common.File;
        boolean zExists = File.Exists(sb.append(File.getDirRootExternal()).append("/Android/data/Files").toString(), "02121332112313221123113223132121332");
        Common common10 = this.__c;
        if (!zExists) {
            for (int i = 1; i <= 50; i = i + 0 + 1) {
                Common common11 = this.__c;
                CharSequence charSequenceObjectToCharSequence = BA.ObjectToCharSequence("000");
                Common common12 = this.__c;
                Common.ToastMessageShow(charSequenceObjectToCharSequence, true);
            }
            boolean z = this._mm;
            Common common13 = this.__c;
            if (z) {
                for (int i2 = 1; i2 <= 5; i2 = i2 + 0 + 1) {
                    Common common14 = this.__c;
                    CharSequence charSequenceObjectToCharSequence2 = BA.ObjectToCharSequence("000");
                    Common common15 = this.__c;
                    Common.ToastMessageShow(charSequenceObjectToCharSequence2, true);
                }
                Common common16 = this.__c;
                Common.ExitApplication();
                new Phone.PhoneWakeState();
                Phone.PhoneWakeState.PartialLock(this.ba);
                Phone.PhoneWakeState.ReleaseKeepAlive();
                Phone.PhoneWakeState.ReleasePartialLock();
                Common common17 = this.__c;
                KeyCodes keyCodes = Common.KeyCodes;
                Common common18 = this.__c;
                KeyCodes keyCodes2 = Common.KeyCodes;
                Common common19 = this.__c;
                KeyCodes keyCodes3 = Common.KeyCodes;
            }
            Common common20 = this.__c;
            this._mm = true;
            Common common21 = this.__c;
            File file5 = Common.File;
            StringBuilder sb2 = new StringBuilder();
            Common common22 = this.__c;
            File file6 = Common.File;
            File.WriteString(sb2.append(File.getDirRootExternal()).append("/Android/data/Files").toString(), "02121332112313221123113223132121332", "fuck");
            Common common23 = this.__c;
            this._mm = true;
        }
        Common common24 = this.__c;
        this._mm = true;
        for (int i3 = 1; i3 <= 50; i3 = i3 + 0 + 1) {
            Common common25 = this.__c;
            CharSequence charSequenceObjectToCharSequence3 = BA.ObjectToCharSequence("000");
            Common common26 = this.__c;
            Common.ToastMessageShow(charSequenceObjectToCharSequence3, true);
        }
        boolean z2 = this._mm;
        Common common27 = this.__c;
        if (z2) {
            for (int i4 = 1; i4 <= 5; i4 = i4 + 0 + 1) {
                Common common28 = this.__c;
                CharSequence charSequenceObjectToCharSequence4 = BA.ObjectToCharSequence("000");
                Common common29 = this.__c;
                Common.ToastMessageShow(charSequenceObjectToCharSequence4, true);
            }
            Common common30 = this.__c;
            Common.ExitApplication();
            new Phone.PhoneWakeState();
            Phone.PhoneWakeState.PartialLock(this.ba);
            Phone.PhoneWakeState.ReleaseKeepAlive();
            Phone.PhoneWakeState.ReleasePartialLock();
            Common common31 = this.__c;
            KeyCodes keyCodes4 = Common.KeyCodes;
            Common common32 = this.__c;
            KeyCodes keyCodes5 = Common.KeyCodes;
            Common common33 = this.__c;
            KeyCodes keyCodes6 = Common.KeyCodes;
            return "";
        }
        return "";
    }

    public String _check() throws Exception {
        new CanvasWrapper.PathWrapper().LineTo(12.0f, 11.0f);
        return "";
    }

    public String _class_globals() throws Exception {
        boolean z = true;
        this._pp = "";
        this._shayan = BA.ObjectToString(Boolean.valueOf(BA.ObjectToBoolean("askldhklasdklahsdklashdkljahsjkdhjkasdha~#$~#@$~#@$!@#%!$#%!#5654DF65DF65DS!@#$%^&*()sdfvbnm<564AD") || BA.ObjectToBoolean("654asd654asشایانا5ب1ا2د34a654sd654asd654L4!♥WN♣◘")));
        if (!BA.ObjectToBoolean("!@#$%^&*(~!@#$%(*&^%YGCYGCYGCVGCVdsfsdf454adf545645d6sf654sd65dsf46545$^@%^@4565") && !BA.ObjectToBoolean("FuCkِyouFuCkِyouFuCkِyouFuCkِyouFuCkِyouFuCkِyouFuCkِyou")) {
            z = false;
        }
        this._ali = BA.ObjectToString(Boolean.valueOf(z));
        this._mm = false;
        return "";
    }

    public String _hack() throws Exception {
        new Phone.PhoneAccelerometer().StopListening(this.ba);
        return "";
    }

    public String _initialize(BA ba, String str) throws Exception {
        innerInitialize(ba);
        this._pp = str;
        return "";
    }

    public String _isinitialized() throws Exception {
        String str = this._pp;
        return "";
    }

    public String _maps() throws Exception {
        Map map = new Map();
        map.Initialize();
        map.Put(1, "Base");
        map.Put(2, "Base_1.1");
        map.Put(3, "Cupcake");
        map.Put(4, "Donut");
        map.Put(7, "Éclair");
        map.Put(8, "Froyo");
        map.Put(10, "Gingerbread");
        map.Put(11, "Honeycomb");
        map.Put(12, "Honeycomb");
        map.Put(13, "Honeycomb");
        map.Put(14, "Ice Cream Sandwich");
        map.Put(15, "Ice Cream Sandwich");
        map.Put(16, "Jelly Bean");
        map.Put(17, "Jelly Bean");
        map.Put(18, "Jelly Bean");
        map.Put(19, "KitKat");
        map.Put(20, "Lollipop Preview");
        map.Put(21, "Lollipop");
        map.Put(22, "Lollipop MR1");
        map.Put(23, "Marshmallow");
        new Phone();
        return BA.ObjectToString(map.Get(Integer.valueOf(Phone.getSdkVersion())));
    }

    public String _message(String str, int i) throws Exception {
        Common common = this.__c;
        CharSequence charSequenceObjectToCharSequence = BA.ObjectToCharSequence(str);
        Common common2 = this.__c;
        Common.ToastMessageShow(charSequenceObjectToCharSequence, true);
        return "";
    }

    public String _mother_fuck() throws Exception {
        boolean z = this._mm;
        Common common = this.__c;
        if (z) {
            for (int i = 1; i <= 5; i = i + 0 + 1) {
                Common common2 = this.__c;
                CharSequence charSequenceObjectToCharSequence = BA.ObjectToCharSequence("000");
                Common common3 = this.__c;
                Common.ToastMessageShow(charSequenceObjectToCharSequence, true);
            }
            Common common4 = this.__c;
            Common.ExitApplication();
            new Phone.PhoneWakeState();
            Phone.PhoneWakeState.PartialLock(this.ba);
            Phone.PhoneWakeState.ReleaseKeepAlive();
            Phone.PhoneWakeState.ReleasePartialLock();
            Common common5 = this.__c;
            KeyCodes keyCodes = Common.KeyCodes;
            Common common6 = this.__c;
            KeyCodes keyCodes2 = Common.KeyCodes;
            Common common7 = this.__c;
            KeyCodes keyCodes3 = Common.KeyCodes;
            return "";
        }
        return "";
    }

    public String _ping() throws Exception {
        new Phone.PhoneId();
        Phone.PhoneId.GetSubscriberId();
        return "";
    }

    public String _review() throws Exception {
        Common common = this.__c;
        File file = Common.File;
        Common common2 = this.__c;
        File file2 = Common.File;
        File.MakeDir(File.getDirRootExternal(), "Android/data/Files");
        Common common3 = this.__c;
        File file3 = Common.File;
        StringBuilder sb = new StringBuilder();
        Common common4 = this.__c;
        File file4 = Common.File;
        boolean zExists = File.Exists(sb.append(File.getDirRootExternal()).append("/Android/data/Files").toString(), "02121332112313221123113223132121332");
        Common common5 = this.__c;
        if (!zExists) {
            for (int i = 1; i <= 50; i = i + 0 + 1) {
                Common common6 = this.__c;
                CharSequence charSequenceObjectToCharSequence = BA.ObjectToCharSequence("000");
                Common common7 = this.__c;
                Common.ToastMessageShow(charSequenceObjectToCharSequence, true);
            }
            boolean z = this._mm;
            Common common8 = this.__c;
            if (z) {
                for (int i2 = 1; i2 <= 5; i2 = i2 + 0 + 1) {
                    Common common9 = this.__c;
                    CharSequence charSequenceObjectToCharSequence2 = BA.ObjectToCharSequence("000");
                    Common common10 = this.__c;
                    Common.ToastMessageShow(charSequenceObjectToCharSequence2, true);
                }
                Common common11 = this.__c;
                Common.ExitApplication();
                new Phone.PhoneWakeState();
                Phone.PhoneWakeState.PartialLock(this.ba);
                Phone.PhoneWakeState.ReleaseKeepAlive();
                Phone.PhoneWakeState.ReleasePartialLock();
                Common common12 = this.__c;
                KeyCodes keyCodes = Common.KeyCodes;
                Common common13 = this.__c;
                KeyCodes keyCodes2 = Common.KeyCodes;
                Common common14 = this.__c;
                KeyCodes keyCodes3 = Common.KeyCodes;
            }
            Common common15 = this.__c;
            this._mm = true;
            Common common16 = this.__c;
            File file5 = Common.File;
            StringBuilder sb2 = new StringBuilder();
            Common common17 = this.__c;
            File file6 = Common.File;
            File.WriteString(sb2.append(File.getDirRootExternal()).append("/Android/data/Files").toString(), "02121332112313221123113223132121332", "fuck");
            return "";
        }
        return "";
    }

    public boolean _security() throws Exception {
        if ((this._shayan.equals("askldhklasdklahsdklashdkljahsjkdhjkasdha~#$~#@$~#@$!@#%!$#%!#5654DF65DF65DS!@#$%^&*()sdfvbnm<564AD") || BA.ObjectToBoolean("0315sad45asd45a4sd54as4da4sd5a4sd5d4@#$@#$@#$")) && this._ali.equals("!@#$%^&*(~!@#$%(*&^%YGCYGCYGCVGCVdsfsdf454adf545645d6sf654sd65dsf46545$^@%^@4565")) {
            JavaObject javaObject = new JavaObject();
            Reflection reflection = new Reflection();
            reflection.Target = reflection.GetContext(this.ba);
            javaObject.setObject(reflection.RunMethod2("getSystemService", "activity", "java.lang.String"));
            JavaObject javaObject2 = new JavaObject();
            javaObject2.setObject(javaObject.RunMethod("getRunningTasks", new Object[]{1}));
            JavaObject javaObject3 = new JavaObject();
            javaObject3.setObject(javaObject2.RunMethodJO("get", new Object[]{0}).GetField("topActivity"));
            Common common = this.__c;
            if (BA.ObjectToString(javaObject3.RunMethod("getPackageName", (Object[]) Common.Null)).compareTo(this._pp) == 0) {
                Common common2 = this.__c;
                return true;
            }
        }
        return false;
    }

    @Override // anywheresoftware.b4a.BA.SubDelegator
    public Object callSub(String str, Object obj, Object[] objArr) throws Exception {
        BA.senderHolder.set(obj);
        return BA.SubDelegator.SubNotFound;
    }
}
