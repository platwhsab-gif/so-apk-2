package b4a.example;

import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.objects.Timer;
import java.lang.reflect.Method;
import java.util.HashMap;

/* loaded from: classes.dex */
public class abc_doubleclicktaptoclose extends B4AClass.ImplB4AClass implements BA.SubDelegator {
    private static HashMap<String, Method> htSubs;
    public Common __c = null;
    public Timer _ti = null;
    public Timer _timr = null;
    public float _i = 0.0f;
    public String _tt = "";
    public httputils2service _httputils2service = null;

    private void innerInitialize(BA ba) throws Exception {
        if (this.ba == null) {
            this.ba = new BA(ba, this, htSubs, "b4a.example.abc_doubleclicktaptoclose");
            if (htSubs == null) {
                this.ba.loadHtSubs(getClass());
                htSubs = this.ba.htSubs;
            }
        }
        if (BA.isShellModeRuntimeCheck(this.ba)) {
            getClass().getMethod("_class_globals", abc_doubleclicktaptoclose.class).invoke(this, null);
        } else {
            this.ba.raiseEvent2(null, true, "class_globals", false, new Object[0]);
        }
    }

    public String _class_globals() throws Exception {
        this._ti = new Timer();
        this._timr = new Timer();
        this._i = 0.0f;
        this._tt = "";
        return "";
    }

    public String _initialize(BA ba, String str) throws Exception {
        innerInitialize(ba);
        this._i = 0.0f;
        this._ti.Initialize(this.ba, "Ti", 1000L);
        Timer timer = this._ti;
        Common common = this.__c;
        timer.setEnabled(true);
        this._timr.Initialize(this.ba, "Timr", 100L);
        Timer timer2 = this._timr;
        Common common2 = this.__c;
        timer2.setEnabled(true);
        this._tt = str;
        return "";
    }

    public String _isinitialized() throws Exception {
        return "";
    }

    public String _lockoneclose(boolean z) throws Exception {
        Common common = this.__c;
        Common.ToastMessageShow(BA.ObjectToCharSequence(this._tt), z);
        this._i = (float) (this._i + 1.3d);
        return "";
    }

    public String _ti_tick() throws Exception {
        if (this._i > 0.0f) {
            this._i = (float) (this._i - 0.49d);
            return "";
        }
        return "";
    }

    public String _timr_tick() throws Exception {
        if (this._i >= 2.0f) {
            Common common = this.__c;
            Common.ExitApplication();
            return "";
        }
        return "";
    }

    @Override // anywheresoftware.b4a.BA.SubDelegator
    public Object callSub(String str, Object obj, Object[] objArr) throws Exception {
        BA.senderHolder.set(obj);
        return BA.SubDelegator.SubNotFound;
    }
}
