package b4a.example;

import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.agraham.reflection.Reflection;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.net.SMTPWrapper;
import anywheresoftware.b4a.objects.IntentWrapper;
import anywheresoftware.b4a.phone.Phone;
import java.lang.reflect.Method;
import java.util.HashMap;

/* loaded from: classes.dex */
public class abc_email extends B4AClass.ImplB4AClass implements BA.SubDelegator {
    private static HashMap<String, Method> htSubs;
    public Common __c = null;
    public Phone.Email _mail = null;
    public httputils2service _httputils2service = null;

    private void innerInitialize(BA ba) throws Exception {
        if (this.ba == null) {
            this.ba = new BA(ba, this, htSubs, "b4a.example.abc_email");
            if (htSubs == null) {
                this.ba.loadHtSubs(getClass());
                htSubs = this.ba.htSubs;
            }
        }
        if (BA.isShellModeRuntimeCheck(this.ba)) {
            getClass().getMethod("_class_globals", abc_email.class).invoke(this, null);
        } else {
            this.ba.raiseEvent2(null, true, "class_globals", false, new Object[0]);
        }
    }

    public String _class_globals() throws Exception {
        this._mail = new Phone.Email();
        return "";
    }

    public String _initialize(BA ba, String str, String str2, String str3) throws Exception {
        innerInitialize(ba);
        this._mail.To.Add(str);
        this._mail.Subject = str2;
        this._mail.Body = str3;
        return "";
    }

    public String _isinitialized() throws Exception {
        return "";
    }

    public String _send_email() throws Exception {
        Common common = this.__c;
        Common.StartActivity(this.ba, this._mail.GetIntent());
        return "";
    }

    public String _send_email_inapp(String str, String str2, String str3, String str4, String str5, String str6, String str7) throws Exception {
        SMTPWrapper sMTPWrapper = new SMTPWrapper();
        sMTPWrapper.Initialize(str, (int) Double.parseDouble(str2), str3, str4, "SMTP");
        Common common = this.__c;
        sMTPWrapper.setUseSSL(false);
        Common common2 = this.__c;
        sMTPWrapper.setStartTLSMode(false);
        sMTPWrapper.getTo().Add(str5);
        sMTPWrapper.setSubject(str6);
        sMTPWrapper.setBody(str7);
        sMTPWrapper.Send(this.ba);
        return "";
    }

    public String _send_file(String str, String str2) throws Exception {
        Reflection reflection = new Reflection();
        new Object();
        Object objCreateObject2 = reflection.CreateObject2("java.io.File", new Object[]{str}, new String[]{"java.lang.String"});
        IntentWrapper intentWrapper = new IntentWrapper();
        intentWrapper.Initialize(IntentWrapper.ACTION_SEND, "");
        intentWrapper.SetType("*/*");
        intentWrapper.PutExtra("android.intent.extra.STREAM", reflection.RunStaticMethod("android.net.Uri", "fromFile", new Object[]{objCreateObject2}, new String[]{"java.io.File"}));
        intentWrapper.WrapAsIntentChooser(str2);
        Common common = this.__c;
        Common.StartActivity(this.ba, intentWrapper.getObject());
        return "";
    }

    @Override // anywheresoftware.b4a.BA.SubDelegator
    public Object callSub(String str, Object obj, Object[] objArr) throws Exception {
        BA.senderHolder.set(obj);
        return BA.SubDelegator.SubNotFound;
    }
}
