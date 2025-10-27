package b4a.example;

import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.objects.IntentWrapper;
import anywheresoftware.b4a.objects.ServiceHelper;
import anywheresoftware.b4a.objects.collections.Map;
import anywheresoftware.b4a.objects.streams.File;
import anywheresoftware.b4h.okhttp.OkHttpClientWrapper;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class httputils2service extends Service {
    static httputils2service mostCurrent;
    public static BA processBA;
    public Common __c = null;
    private ServiceHelper _service;
    public static OkHttpClientWrapper _hc = null;
    public static Map _taskidtojob = null;
    public static String _tempfolder = "";
    public static int _taskcounter = 0;

    public static class httputils2service_BR extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Intent intent2 = new Intent(context, (Class<?>) httputils2service.class);
            if (intent != null) {
                intent2.putExtra("b4a_internal_intent", intent);
            }
            context.startService(intent2);
        }
    }

    public static Class<?> getObject() {
        return httputils2service.class;
    }

    @Override // android.app.Service
    public void onCreate() throws SecurityException {
        super.onCreate();
        mostCurrent = this;
        if (processBA == null) {
            processBA = new BA(this, null, null, "b4a.example", "b4a.example.httputils2service");
            if (BA.isShellModeRuntimeCheck(processBA)) {
                processBA.raiseEvent2(null, true, "SHELL", false, new Object[0]);
            }
            try {
                Class.forName(BA.applicationContext.getPackageName() + ".main").getMethod("initializeProcessGlobals", new Class[0]).invoke(null, null);
                processBA.loadHtSubs(getClass());
                ServiceHelper.init();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        this._service = new ServiceHelper(this);
        processBA.service = this;
        if (BA.isShellModeRuntimeCheck(processBA)) {
            processBA.raiseEvent2(null, true, "CREATE", true, "b4a.example.httputils2service", processBA, this._service, Float.valueOf(Common.Density));
        }
        if (ServiceHelper.StarterHelper.startFromServiceCreate(processBA, false)) {
            processBA.setActivityPaused(false);
            BA.LogInfo("*** Service (httputils2service) Create ***");
            processBA.raiseEvent(null, "service_create", new Object[0]);
        }
        processBA.runHook("oncreate", this, null);
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i) {
        onStartCommand(intent, 0, 0);
    }

    @Override // android.app.Service
    public int onStartCommand(final Intent intent, int i, int i2) {
        if (!ServiceHelper.StarterHelper.onStartCommand(processBA, new Runnable() { // from class: b4a.example.httputils2service.1
            @Override // java.lang.Runnable
            public void run() {
                httputils2service.this.handleStart(intent);
            }
        })) {
            ServiceHelper.StarterHelper.addWaitForLayout(new Runnable() { // from class: b4a.example.httputils2service.2
                @Override // java.lang.Runnable
                public void run() {
                    httputils2service.processBA.setActivityPaused(false);
                    BA.LogInfo("** Service (httputils2service) Create **");
                    httputils2service.processBA.raiseEvent(null, "service_create", new Object[0]);
                    httputils2service.this.handleStart(intent);
                    ServiceHelper.StarterHelper.removeWaitForLayout();
                }
            });
        }
        processBA.runHook("onstartcommand", this, new Object[]{intent, Integer.valueOf(i), Integer.valueOf(i2)});
        return 2;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        super.onTaskRemoved(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleStart(Intent intent) {
        BA.LogInfo("** Service (httputils2service) Start **");
        Method method = processBA.htSubs.get("service_start");
        if (method != null) {
            if (method.getParameterTypes().length > 0) {
                IntentWrapper intentWrapper = new IntentWrapper();
                if (intent != null) {
                    if (intent.hasExtra("b4a_internal_intent")) {
                        intentWrapper.setObject((Intent) intent.getParcelableExtra("b4a_internal_intent"));
                    } else {
                        intentWrapper.setObject(intent);
                    }
                }
                processBA.raiseEvent(null, "service_start", intentWrapper);
                return;
            }
            processBA.raiseEvent(null, "service_start", new Object[0]);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        BA.LogInfo("** Service (httputils2service) Destroy **");
        processBA.raiseEvent(null, "service_destroy", new Object[0]);
        processBA.service = null;
        mostCurrent = null;
        processBA.setActivityPaused(true);
        processBA.runHook("ondestroy", this, null);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    public static String _completejob(int i, boolean z, String str) throws Exception {
        abc_httputils abc_httputilsVar = (abc_httputils) _taskidtojob.Get(Integer.valueOf(i));
        _taskidtojob.Remove(Integer.valueOf(i));
        abc_httputilsVar._success = z;
        abc_httputilsVar._errormessage = str;
        abc_httputilsVar._complete(i);
        return "";
    }

    public static String _hc_responseerror(OkHttpClientWrapper.OkHttpResponse okHttpResponse, String str, int i, int i2) throws Exception {
        if (okHttpResponse != null) {
            Common.Log(okHttpResponse.getErrorResponse());
            okHttpResponse.Release();
        }
        _completejob(i2, false, str);
        return "";
    }

    public static String _hc_responsesuccess(OkHttpClientWrapper.OkHttpResponse okHttpResponse, int i) throws Exception {
        BA ba = processBA;
        File file = Common.File;
        okHttpResponse.GetAsynchronously(ba, "response", File.OpenOutput(_tempfolder, BA.NumberToString(i), false).getObject(), true, i);
        return "";
    }

    public static String _process_globals() throws Exception {
        _hc = new OkHttpClientWrapper();
        _taskidtojob = new Map();
        _tempfolder = "";
        _taskcounter = 0;
        return "";
    }

    public static String _response_streamfinish(boolean z, int i) throws Exception {
        if (z) {
            _completejob(i, z, "");
            return "";
        }
        _completejob(i, z, Common.LastException(processBA).getMessage());
        return "";
    }

    public static String _service_create() throws Exception {
        File file = Common.File;
        _tempfolder = File.getDirInternalCache();
        _hc.Initialize("hc");
        _taskidtojob.Initialize();
        return "";
    }

    public static String _service_destroy() throws Exception {
        return "";
    }

    public static String _service_start(IntentWrapper intentWrapper) throws Exception {
        return "";
    }

    public static int _submitjob(abc_httputils abc_httputilsVar) throws Exception {
        _taskcounter++;
        _taskidtojob.Put(Integer.valueOf(_taskcounter), abc_httputilsVar);
        if (!abc_httputilsVar._username.equals("") && !abc_httputilsVar._password.equals("")) {
            _hc.ExecuteCredentials(processBA, abc_httputilsVar._getrequest(), _taskcounter, abc_httputilsVar._username, abc_httputilsVar._password);
        } else {
            _hc.Execute(processBA, abc_httputilsVar._getrequest(), _taskcounter);
        }
        return _taskcounter;
    }
}
