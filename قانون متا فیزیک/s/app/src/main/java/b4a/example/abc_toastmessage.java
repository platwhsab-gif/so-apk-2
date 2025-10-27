package b4a.example;

import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.Bit;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.keywords.constants.Gravity;
import anywheresoftware.b4j.object.JavaObject;
import java.lang.reflect.Method;
import java.util.HashMap;

/* loaded from: classes.dex */
public class abc_toastmessage extends B4AClass.ImplB4AClass implements BA.SubDelegator {
    private static HashMap<String, Method> htSubs;
    public Common __c = null;
    public JavaObject _toastjo = null;
    public JavaObject _ctxt = null;
    public httputils2service _httputils2service = null;

    private void innerInitialize(BA ba) throws Exception {
        if (this.ba == null) {
            this.ba = new BA(ba, this, htSubs, "b4a.example.abc_toastmessage");
            if (htSubs == null) {
                this.ba.loadHtSubs(getClass());
                htSubs = this.ba.htSubs;
            }
        }
        if (BA.isShellModeRuntimeCheck(this.ba)) {
            getClass().getMethod("_class_globals", abc_toastmessage.class).invoke(this, null);
        } else {
            this.ba.raiseEvent2(null, true, "class_globals", false, new Object[0]);
        }
    }

    public String _class_globals() throws Exception {
        this._toastjo = new JavaObject();
        this._ctxt = new JavaObject();
        return "";
    }

    public String _initialize(BA ba) throws Exception {
        innerInitialize(ba);
        this._toastjo.InitializeContext(this.ba);
        this._ctxt.InitializeContext(this.ba);
        return "";
    }

    public String _isinitialized() throws Exception {
        return "";
    }

    public String _showtoastat(int i, int i2, String str, boolean z) throws Exception {
        Common common = this.__c;
        int i3 = z ? 1 : 0;
        this._ctxt.InitializeContext(this.ba);
        this._toastjo.setObject(this._toastjo.InitializeStatic("android.widget.Toast").RunMethod("makeText", new Object[]{this._ctxt.getObject(), str, Integer.valueOf(i3)}));
        JavaObject javaObject = this._toastjo;
        Common common2 = this.__c;
        Bit bit = Common.Bit;
        Common common3 = this.__c;
        Gravity gravity = Common.Gravity;
        Common common4 = this.__c;
        Gravity gravity2 = Common.Gravity;
        javaObject.RunMethod("setGravity", new Object[]{Integer.valueOf(Bit.Or(48, 3)), Integer.valueOf(i), Integer.valueOf(i2)});
        JavaObject javaObject2 = this._toastjo;
        Common common5 = this.__c;
        javaObject2.RunMethod("show", (Object[]) Common.Null);
        return "";
    }

    @Override // anywheresoftware.b4a.BA.SubDelegator
    public Object callSub(String str, Object obj, Object[] objArr) throws Exception {
        BA.senderHolder.set(obj);
        return BA.SubDelegator.SubNotFound;
    }
}
