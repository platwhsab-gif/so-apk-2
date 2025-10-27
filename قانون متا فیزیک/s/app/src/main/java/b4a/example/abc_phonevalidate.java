package b4a.example;

import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.objects.collections.JSONParser;
import anywheresoftware.b4a.objects.collections.Map;
import java.lang.reflect.Method;
import java.util.HashMap;

/* loaded from: classes.dex */
public class abc_phonevalidate extends B4AClass.ImplB4AClass implements BA.SubDelegator {
    private static HashMap<String, Method> htSubs;
    public Common __c = null;
    public Object _mn = null;
    public String _en = "";
    public _typelevel _valore = null;
    public httputils2service _httputils2service = null;

    private void innerInitialize(BA ba) throws Exception {
        if (this.ba == null) {
            this.ba = new BA(ba, this, htSubs, "b4a.example.abc_phonevalidate");
            if (htSubs == null) {
                this.ba.loadHtSubs(getClass());
                htSubs = this.ba.htSubs;
            }
        }
        if (BA.isShellModeRuntimeCheck(this.ba)) {
            getClass().getMethod("_class_globals", abc_phonevalidate.class).invoke(this, null);
        } else {
            this.ba.raiseEvent2(null, true, "class_globals", false, new Object[0]);
        }
    }

    public static class _typelevel {
        public boolean IsInitialized;
        public boolean Is_Mobile;
        public String TypePhone;
        public String country_code;
        public String error;
        public String local_number;
        public String location;
        public boolean valid;

        public void Initialize() {
            this.IsInitialized = true;
            this.error = "";
            this.valid = false;
            this.location = "";
            this.TypePhone = "";
            this.Is_Mobile = false;
            this.local_number = "";
            this.country_code = "";
        }

        public String toString() {
            return BA.TypeToString(this, false);
        }
    }

    public String _class_globals() throws Exception {
        this._mn = new Object();
        this._en = "";
        this._valore = new _typelevel();
        return "";
    }

    public String _initialize(BA ba, String str, String str2, Object obj, String str3) throws Exception {
        innerInitialize(ba);
        try {
            abc_httputils abc_httputilsVar = new abc_httputils();
            abc_httputilsVar._initialize(this.ba, "MyJob", this);
            abc_httputilsVar._poststring("https://neutrinoapi-phone-validate.p.mashape.com/phone-validate", "number=" + str);
            abc_httputilsVar._getrequest().SetHeader("X-Mashape-Key", str2);
            abc_httputilsVar._getrequest().SetHeader("Content-Type", "application/json");
            abc_httputilsVar._getrequest().SetContentEncoding("text/plain");
            this._mn = obj;
            this._en = str3;
            return "";
        } catch (Exception e) {
            this.ba.setLastException(e);
            return "";
        }
    }

    public String _jobdone(abc_httputils abc_httputilsVar) throws Exception {
        try {
            if (abc_httputilsVar._success) {
                String str_getstring = abc_httputilsVar._getstring();
                Common common = this.__c;
                Common.Log("Response from server: " + str_getstring);
                JSONParser jSONParser = new JSONParser();
                jSONParser.Initialize(str_getstring);
                new Map().Initialize();
                Map mapNextObject = jSONParser.NextObject();
                this._valore.error = BA.ObjectToString(mapNextObject.Get("api-error-msg"));
                if (BA.ObjectToString(mapNextObject.Get("api-error-msg")).equals("null")) {
                    this._valore.valid = BA.ObjectToBoolean(mapNextObject.Get("valid"));
                    boolean zObjectToBoolean = BA.ObjectToBoolean(mapNextObject.Get("valid"));
                    Common common2 = this.__c;
                    if (zObjectToBoolean) {
                        this._valore.location = BA.ObjectToString(mapNextObject.Get("location"));
                        this._valore.TypePhone = BA.ObjectToString(mapNextObject.Get("type"));
                        this._valore.Is_Mobile = BA.ObjectToBoolean(mapNextObject.Get("is-mobile"));
                        this._valore.local_number = BA.ObjectToString(mapNextObject.Get("local-number"));
                        this._valore.country_code = BA.ObjectToString(mapNextObject.Get("country-code"));
                    }
                }
            } else {
                Common common3 = this.__c;
                CharSequence charSequenceObjectToCharSequence = BA.ObjectToCharSequence("Error: " + abc_httputilsVar._errormessage);
                Common common4 = this.__c;
                Common.ToastMessageShow(charSequenceObjectToCharSequence, true);
            }
            abc_httputilsVar._release();
            return "";
        } catch (Exception e) {
            this.ba.setLastException(e);
            return "";
        }
    }

    @Override // anywheresoftware.b4a.BA.SubDelegator
    public Object callSub(String str, Object obj, Object[] objArr) throws Exception {
        BA.senderHolder.set(obj);
        return BA.fastSubCompare(str, "JOBDONE") ? _jobdone((abc_httputils) objArr[0]) : BA.SubDelegator.SubNotFound;
    }
}
