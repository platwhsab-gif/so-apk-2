package b4a.example;

import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.Common;
import java.lang.reflect.Method;
import java.util.HashMap;

/* loaded from: classes.dex */
public class abc_barcode extends B4AClass.ImplB4AClass implements BA.SubDelegator {
    private static HashMap<String, Method> htSubs;
    public Common __c = null;
    public abc_httputils _job1 = null;
    public String _ev = "";
    public Object _target = null;
    public httputils2service _httputils2service = null;

    private void innerInitialize(BA ba) throws Exception {
        if (this.ba == null) {
            this.ba = new BA(ba, this, htSubs, "b4a.example.abc_barcode");
            if (htSubs == null) {
                this.ba.loadHtSubs(getClass());
                htSubs = this.ba.htSubs;
            }
        }
        if (BA.isShellModeRuntimeCheck(this.ba)) {
            getClass().getMethod("_class_globals", abc_barcode.class).invoke(this, null);
        } else {
            this.ba.raiseEvent2(null, true, "class_globals", false, new Object[0]);
        }
    }

    public String _class_globals() throws Exception {
        this._job1 = new abc_httputils();
        this._ev = "";
        this._target = new Object();
        return "";
    }

    public String _getbarcode(String str) throws Exception {
        String strReplace = str.replace(" ", "%20");
        Common common = this.__c;
        this._job1._poststring("http://qr-code.ir/api/qr-code?s=8&e=Q&t=P&d=" + strReplace.replace(Common.CRLF, "/n"), "amir");
        return "";
    }

    public String _initialize(BA ba, String str, Object obj) throws Exception {
        innerInitialize(ba);
        this._job1._initialize(this.ba, "job1", this);
        this._ev = str;
        this._target = obj;
        return "";
    }

    public String _isinitialized() throws Exception {
        return "";
    }

    public String _jobdone(abc_httputils abc_httputilsVar) throws Exception {
        if (abc_httputilsVar._success) {
            Common common = this.__c;
            Common.CallSubDelayed2(this.ba, this._target, this._ev + "_Done", abc_httputilsVar._getbitmap());
            return "";
        }
        return "";
    }

    @Override // anywheresoftware.b4a.BA.SubDelegator
    public Object callSub(String str, Object obj, Object[] objArr) throws Exception {
        BA.senderHolder.set(obj);
        return BA.fastSubCompare(str, "JOBDONE") ? _jobdone((abc_httputils) objArr[0]) : BA.SubDelegator.SubNotFound;
    }
}
