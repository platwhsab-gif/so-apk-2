package b4a.example;

import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.objects.collections.Map;
import anywheresoftware.b4a.phone.Phone;
import java.lang.reflect.Method;
import java.util.HashMap;

/* loaded from: classes.dex */
public class abc_sdk extends B4AClass.ImplB4AClass implements BA.SubDelegator {
    private static HashMap<String, Method> htSubs;
    public Common __c = null;
    public httputils2service _httputils2service = null;

    private void innerInitialize(BA ba) throws Exception {
        if (this.ba == null) {
            this.ba = new BA(ba, this, htSubs, "b4a.example.abc_sdk");
            if (htSubs == null) {
                this.ba.loadHtSubs(getClass());
                htSubs = this.ba.htSubs;
            }
        }
        if (BA.isShellModeRuntimeCheck(this.ba)) {
            getClass().getMethod("_class_globals", abc_sdk.class).invoke(this, null);
        } else {
            this.ba.raiseEvent2(null, true, "class_globals", false, new Object[0]);
        }
    }

    public String _class_globals() throws Exception {
        return "";
    }

    public String _getsdkname() throws Exception {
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

    public String _getsdkversion() throws Exception {
        Map map = new Map();
        map.Initialize();
        map.Put(3, "1.5");
        map.Put(4, "1.6");
        map.Put(7, "2.1");
        map.Put(8, "2.2");
        map.Put(10, "2.3.3");
        map.Put(11, "3.0");
        map.Put(12, "3.1");
        map.Put(13, "3.2");
        map.Put(14, "4.0");
        map.Put(15, "4.0.3");
        map.Put(16, "4.1.2");
        map.Put(17, "4.2.2");
        map.Put(18, "4.3");
        map.Put(19, "4.4.2");
        map.Put(20, "5.0p");
        map.Put(21, "5.0");
        map.Put(22, "5.1");
        map.Put(23, "6.0");
        new Phone();
        return BA.ObjectToString(map.Get(Integer.valueOf(Phone.getSdkVersion())));
    }

    public String _initialize(BA ba) throws Exception {
        innerInitialize(ba);
        return "";
    }

    public String _isinitialized() throws Exception {
        return "";
    }

    @Override // anywheresoftware.b4a.BA.SubDelegator
    public Object callSub(String str, Object obj, Object[] objArr) throws Exception {
        BA.senderHolder.set(obj);
        return BA.SubDelegator.SubNotFound;
    }
}
