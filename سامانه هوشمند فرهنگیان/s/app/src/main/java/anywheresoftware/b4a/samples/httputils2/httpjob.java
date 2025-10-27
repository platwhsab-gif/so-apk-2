package anywheresoftware.b4a.samples.httputils2;

import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.http.HttpClientWrapper;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.keywords.StringBuilderWrapper;
import anywheresoftware.b4a.objects.StringUtils;
import anywheresoftware.b4a.objects.drawable.CanvasWrapper;
import anywheresoftware.b4a.objects.streams.File;
import java.lang.reflect.Method;
import java.util.HashMap;

/* loaded from: classes.dex */
public class httpjob extends B4AClass.ImplB4AClass implements BA.SubDelegator {
    private static HashMap<String, Method> htSubs;
    public Common __c = null;
    public String _jobname = "";
    public boolean _success = false;
    public String _username = "";
    public String _password = "";
    public String _errormessage = "";
    public Object _target = null;
    public String _taskid = "";
    public HttpClientWrapper.HttpUriRequestWrapper _req = null;
    public Object _tag = null;
    public httputils2service _httputils2service = null;

    private void innerInitialize(BA ba) throws Exception {
        if (this.ba == null) {
            this.ba = new BA(ba, this, htSubs, "anywheresoftware.b4a.samples.httputils2.httpjob");
            if (htSubs == null) {
                this.ba.loadHtSubs(getClass());
                htSubs = this.ba.htSubs;
            }
        }
        if (BA.isShellModeRuntimeCheck(this.ba)) {
            getClass().getMethod("_class_globals", httpjob.class).invoke(this, null);
        } else {
            this.ba.raiseEvent2(null, true, "class_globals", false, new Object[0]);
        }
    }

    public String _class_globals() throws Exception {
        this._jobname = "";
        this._success = false;
        this._username = "";
        this._password = "";
        this._errormessage = "";
        this._target = new Object();
        this._taskid = "";
        this._req = new HttpClientWrapper.HttpUriRequestWrapper();
        this._tag = new Object();
        return "";
    }

    public String _complete(int i) throws Exception {
        this._taskid = BA.NumberToString(i);
        Common common = this.__c;
        Common.CallSubDelayed2(this.ba, this._target, "JobDone", this);
        return "";
    }

    public String _download(String str) throws Exception {
        this._req.InitializeGet(str);
        Common common = this.__c;
        BA ba = this.ba;
        httputils2service httputils2serviceVar = this._httputils2service;
        Common.CallSubDelayed2(ba, httputils2service.getObject(), "SubmitJob", this);
        return "";
    }

    public String _download2(String str, String[] strArr) throws Exception {
        StringBuilderWrapper stringBuilderWrapper = new StringBuilderWrapper();
        stringBuilderWrapper.Initialize();
        stringBuilderWrapper.Append(str);
        if (strArr.length > 0) {
            stringBuilderWrapper.Append("?");
        }
        StringUtils stringUtils = new StringUtils();
        int length = strArr.length - 1;
        for (int i = 0; i <= length; i = i + 0 + 2) {
            if (i > 0) {
                stringBuilderWrapper.Append("&");
            }
            stringBuilderWrapper.Append(stringUtils.EncodeUrl(strArr[i], "UTF8")).Append("=");
            stringBuilderWrapper.Append(stringUtils.EncodeUrl(strArr[i + 1], "UTF8"));
        }
        this._req.InitializeGet(stringBuilderWrapper.ToString());
        Common common = this.__c;
        BA ba = this.ba;
        httputils2service httputils2serviceVar = this._httputils2service;
        Common.CallSubDelayed2(ba, httputils2service.getObject(), "SubmitJob", this);
        return "";
    }

    public CanvasWrapper.BitmapWrapper _getbitmap() throws Exception {
        new CanvasWrapper.BitmapWrapper();
        Common common = this.__c;
        httputils2service httputils2serviceVar = this._httputils2service;
        return Common.LoadBitmap(httputils2service._tempfolder, this._taskid);
    }

    public File.InputStreamWrapper _getinputstream() throws Exception {
        new File.InputStreamWrapper();
        Common common = this.__c;
        File file = Common.File;
        httputils2service httputils2serviceVar = this._httputils2service;
        return File.OpenInput(httputils2service._tempfolder, this._taskid);
    }

    public HttpClientWrapper.HttpUriRequestWrapper _getrequest() throws Exception {
        return this._req;
    }

    public String _getstring() throws Exception {
        return _getstring2("UTF8");
    }

    public String _getstring2(String str) throws Exception {
        File.TextReaderWrapper textReaderWrapper = new File.TextReaderWrapper();
        Common common = this.__c;
        File file = Common.File;
        httputils2service httputils2serviceVar = this._httputils2service;
        textReaderWrapper.Initialize2(File.OpenInput(httputils2service._tempfolder, this._taskid).getObject(), str);
        String strReadAll = textReaderWrapper.ReadAll();
        textReaderWrapper.Close();
        return strReadAll;
    }

    public String _initialize(BA ba, String str, Object obj) throws Exception {
        innerInitialize(ba);
        this._jobname = str;
        this._target = obj;
        return "";
    }

    public String _postbytes(String str, byte[] bArr) throws Exception {
        this._req.InitializePost2(str, bArr);
        Common common = this.__c;
        BA ba = this.ba;
        httputils2service httputils2serviceVar = this._httputils2service;
        Common.CallSubDelayed2(ba, httputils2service.getObject(), "SubmitJob", this);
        return "";
    }

    public String _postfile(String str, String str2, String str3) throws Exception {
        Common common = this.__c;
        File file = Common.File;
        if (str2.equals(File.getDirAssets())) {
            Common common2 = this.__c;
            Common.Log("Cannot send files from the assets folder.");
            return "";
        }
        Common common3 = this.__c;
        File file2 = Common.File;
        int iSize = (int) File.Size(str2, str3);
        new File.InputStreamWrapper();
        Common common4 = this.__c;
        File file3 = Common.File;
        File.InputStreamWrapper inputStreamWrapperOpenInput = File.OpenInput(str2, str3);
        if (iSize < 1000000) {
            File.OutputStreamWrapper outputStreamWrapper = new File.OutputStreamWrapper();
            outputStreamWrapper.InitializeToBytesArray(iSize);
            Common common5 = this.__c;
            File file4 = Common.File;
            File.Copy2(inputStreamWrapperOpenInput.getObject(), outputStreamWrapper.getObject());
            _postbytes(str, outputStreamWrapper.ToBytesArray());
        } else {
            this._req.InitializePost(str, inputStreamWrapperOpenInput.getObject(), iSize);
            Common common6 = this.__c;
            BA ba = this.ba;
            httputils2service httputils2serviceVar = this._httputils2service;
            Common.CallSubDelayed2(ba, httputils2service.getObject(), "SubmitJob", this);
        }
        return "";
    }

    public String _poststring(String str, String str2) throws Exception {
        _postbytes(str, str2.getBytes("UTF8"));
        return "";
    }

    public String _release() throws Exception {
        Common common = this.__c;
        File file = Common.File;
        httputils2service httputils2serviceVar = this._httputils2service;
        File.Delete(httputils2service._tempfolder, this._taskid);
        return "";
    }

    @Override // anywheresoftware.b4a.BA.SubDelegator
    public Object callSub(String str, Object obj, Object[] objArr) throws Exception {
        BA.senderHolder.set(obj);
        return BA.SubDelegator.SubNotFound;
    }
}
