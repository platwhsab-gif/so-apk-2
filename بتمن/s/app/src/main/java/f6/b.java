package f6;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.format.Time;
import ir.tapsell.sdk.sentry.model.SentryEventPayload;
import ir.tapsell.sdk.sentry.model.TagsModel;
import ir.tapsell.sdk.sentry.model.contexts.AppContextModel;
import ir.tapsell.sdk.sentry.model.contexts.ContextsInterface;
import ir.tapsell.sdk.sentry.model.contexts.DeviceContextModel;
import ir.tapsell.sdk.sentry.model.contexts.OSContextModel;
import ir.tapsell.sdk.sentry.model.contexts.TapsellSDKContextModel;
import ir.tapsell.sdk.sentry.model.exception.ExceptionInterface;
import ir.tapsell.sdk.sentry.model.exception.ExceptionModel;
import ir.tapsell.sdk.sentry.model.message.MessageInterface;
import ir.tapsell.sdk.sentry.model.sdk.SDKInterface;
import ir.tapsell.sdk.sentry.model.stacktrace.StackFrameModel;
import ir.tapsell.sdk.sentry.model.stacktrace.StackTraceInterface;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;
import java.util.UUID;

/* loaded from: classes.dex */
public class b {
    private AppContextModel c(Context context) {
        return new AppContextModel.Builder().setAppName(q(context)).setAppIdentifier(context.getPackageName()).setAppVersion(s(context)).build();
    }

    private OSContextModel d() {
        return new OSContextModel.Builder().setBuild(Build.DISPLAY).setName("Android").setVersion(Build.VERSION.RELEASE).setRooted(w()).setKernelVersion(System.getProperty("os.version")).build();
    }

    private ExceptionInterface e(Throwable th) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(h(th));
        return new ExceptionInterface.Builder().setValues(arrayList).build();
    }

    private void f(DeviceContextModel deviceContextModel, Context context) {
        ActivityManager.MemoryInfo memoryInfoV = v(context);
        if (memoryInfoV != null) {
            deviceContextModel.setFreeMemory(memoryInfoV.availMem);
            if (Build.VERSION.SDK_INT >= 16) {
                deviceContextModel.setMemorySize(memoryInfoV.totalMem);
            }
            deviceContextModel.setLowMemory(memoryInfoV.lowMemory);
        }
    }

    private ContextsInterface g(Context context) {
        return new ContextsInterface.Builder().setDevice(j(context)).setApp(c(context)).setOs(d()).setTapsellSDK(k()).build();
    }

    private ExceptionModel h(Throwable th) {
        ExceptionModel.Builder type;
        String message;
        if (th.getCause() == null) {
            type = new ExceptionModel.Builder().setType(th.getClass().getCanonicalName());
            message = th.getMessage();
        } else {
            type = new ExceptionModel.Builder().setType(th.getCause().getClass().getCanonicalName());
            message = th.getCause().getMessage();
        }
        return type.setValue(message).setStacktrace(l(th)).build();
    }

    private SDKInterface i() {
        return new SDKInterface.Builder().setName("sentry.java").setVersion("1.7.14").build();
    }

    private DeviceContextModel j(Context context) {
        DeviceContextModel.Builder builder = new DeviceContextModel.Builder();
        String str = Build.MODEL;
        DeviceContextModel deviceContextModelBuild = builder.setName(str).setOrientation(x(context)).setSimulator(u().booleanValue()).setModelId(Build.ID).setManufacturer(Build.MANUFACTURER).setOnline(z(context)).setModel(str).setBrand(Build.BRAND).setCharging(y(context)).setBatteryLevel(t(context)).setScreenDensity(context.getResources().getDisplayMetrics().density).setScreenDpi(context.getResources().getDisplayMetrics().densityDpi).setTimezone(Time.getCurrentTimezone()).build();
        f(deviceContextModelBuild, context);
        return deviceContextModelBuild;
    }

    private TapsellSDKContextModel k() {
        return new TapsellSDKContextModel.Builder().setSdkVersionName("4.7.5-rc01").setSdkVersionCode(ir.tapsell.sdk.a.f13017a.intValue()).setSdkBuildType("release").setSdkPluginVersion(ir.tapsell.sdk.b.f13162a).setSdkPlatform("android").build();
    }

    private StackTraceInterface l(Throwable th) {
        if (th.getCause() != null) {
            th = th.getCause();
        }
        StackTraceElement[] stackTrace = th.getStackTrace();
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTrace) {
            arrayList.add(new StackFrameModel.Builder().setFilename(stackTraceElement.getFileName()).setFunction(stackTraceElement.getMethodName()).setLineno(stackTraceElement.getLineNumber()).setModule(stackTraceElement.getClassName()).setInApp(stackTraceElement.isNativeMethod()).build());
        }
        return new StackTraceInterface.Builder().setFrames(arrayList).build();
    }

    private TagsModel m(Context context) {
        try {
            return new TagsModel.Builder().setAppID(context.getPackageName()).setAppTarget(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.targetSdkVersion).setBrand(Build.BRAND).setSdkPlatform("android").setSdkVersion("4.7.5-rc01").build();
        } catch (PackageManager.NameNotFoundException unused) {
            return new TagsModel.Builder().setAppID(context.getPackageName()).setBrand(Build.BRAND).setSdkPlatform("android").setSdkVersion("4.7.5-rc01").build();
        }
    }

    private String n() {
        return UUID.randomUUID().toString();
    }

    private String o(Throwable th) {
        return th.getCause() == null ? th.getMessage() : th.getCause().getMessage();
    }

    private String p() {
        return "java";
    }

    private String q(Context context) {
        CharSequence charSequence = context.getApplicationInfo().nonLocalizedLabel;
        return charSequence != null ? charSequence.toString() : "";
    }

    private String r() {
        return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.ENGLISH).format(Calendar.getInstance().getTime());
    }

    private String s(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 1).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    private float t(Context context) {
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        return (intentRegisterReceiver.getIntExtra("level", -1) * 100) / intentRegisterReceiver.getIntExtra("scale", -1);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.Boolean u() {
        /*
            r4 = this;
            java.lang.String r0 = "google_sdk"
            java.lang.String r1 = "generic"
            java.lang.String r2 = android.os.Build.FINGERPRINT     // Catch: java.lang.Exception -> L57
            boolean r3 = r2.startsWith(r1)     // Catch: java.lang.Exception -> L57
            if (r3 != 0) goto L51
            java.lang.String r3 = "unknown"
            boolean r2 = r2.startsWith(r3)     // Catch: java.lang.Exception -> L57
            if (r2 != 0) goto L51
            java.lang.String r2 = android.os.Build.MODEL     // Catch: java.lang.Exception -> L57
            boolean r3 = r2.contains(r0)     // Catch: java.lang.Exception -> L57
            if (r3 != 0) goto L51
            java.lang.String r3 = "Emulator"
            boolean r3 = r2.contains(r3)     // Catch: java.lang.Exception -> L57
            if (r3 != 0) goto L51
            java.lang.String r3 = "Android SDK built for x86"
            boolean r2 = r2.contains(r3)     // Catch: java.lang.Exception -> L57
            if (r2 != 0) goto L51
            java.lang.String r2 = android.os.Build.MANUFACTURER     // Catch: java.lang.Exception -> L57
            java.lang.String r3 = "Genymotion"
            boolean r2 = r2.contains(r3)     // Catch: java.lang.Exception -> L57
            if (r2 != 0) goto L51
            java.lang.String r2 = android.os.Build.BRAND     // Catch: java.lang.Exception -> L57
            boolean r2 = r2.startsWith(r1)     // Catch: java.lang.Exception -> L57
            if (r2 == 0) goto L46
            java.lang.String r2 = android.os.Build.DEVICE     // Catch: java.lang.Exception -> L57
            boolean r1 = r2.startsWith(r1)     // Catch: java.lang.Exception -> L57
            if (r1 != 0) goto L51
        L46:
            java.lang.String r1 = android.os.Build.PRODUCT     // Catch: java.lang.Exception -> L57
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L57
            if (r0 == 0) goto L4f
            goto L51
        L4f:
            r0 = 0
            goto L52
        L51:
            r0 = 1
        L52:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Exception -> L57
            return r0
        L57:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: f6.b.u():java.lang.Boolean");
    }

    private ActivityManager.MemoryInfo v(Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            return memoryInfo;
        } catch (Exception unused) {
            return null;
        }
    }

    private boolean w() {
        String str = Build.TAGS;
        if (str != null && str.contains("test-keys")) {
            return true;
        }
        String[] strArr = {"/data/local/bin/su", "/data/local/su", "/data/local/xbin/su", "/sbin/su", "/su/bin", "/su/bin/su", "/system/app/SuperSU", "/system/app/SuperSU.apk", "/system/app/Superuser", "/system/app/Superuser.apk", "/system/bin/failsafe/su", "/system/bin/su", "/system/sd/xbin/su", "/system/xbin/daemonsu", "/system/xbin/su"};
        for (int i8 = 0; i8 < 15; i8++) {
            if (new File(strArr[i8]).exists()) {
                return true;
            }
        }
        return false;
    }

    private String x(Context context) {
        try {
            int i8 = context.getResources().getConfiguration().orientation;
            if (i8 == 1) {
                return "portrait";
            }
            if (i8 != 2) {
                return null;
            }
            return "landscape";
        } catch (Exception unused) {
            return "";
        }
    }

    private boolean y(Context context) {
        int intExtra = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED")).getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5;
    }

    private boolean z(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public SentryEventPayload a(Context context, String str, a aVar) {
        return new SentryEventPayload.Builder().setEventID(n()).setTimestamp(r()).setPlatform(p()).setLevel(aVar.getValue()).setSdk(i()).setContexts(g(context)).setMessage(new MessageInterface.Builder().setMessage(str).build()).setTags(m(context)).build();
    }

    public SentryEventPayload b(Context context, Throwable th, a aVar) {
        return new SentryEventPayload.Builder().setEventID(n()).setTimestamp(r()).setPlatform(p()).setLevel(aVar.getValue()).setSdk(i()).setException(e(th)).setContexts(g(context)).setMessage(new MessageInterface.Builder().setMessage(o(th)).build()).setTags(m(context)).build();
    }
}
