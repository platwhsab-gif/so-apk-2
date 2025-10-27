package com.google.android.gms.internal.ads;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.KeyguardManager;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.AdapterView;
import android.widget.PopupWindow;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.util.CrashUtils;
import com.google.android.gms.common.util.IOUtils;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.wrappers.Wrappers;
import java.io.ByteArrayInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzakk {

    /* renamed from: h, reason: collision with root package name */
    public static final Handler f8052h = new zzakc(Looper.getMainLooper());

    /* renamed from: c, reason: collision with root package name */
    private String f8055c;

    /* renamed from: f, reason: collision with root package name */
    private Pattern f8058f;

    /* renamed from: g, reason: collision with root package name */
    private Pattern f8059g;

    /* renamed from: a, reason: collision with root package name */
    private final Object f8053a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private boolean f8054b = true;

    /* renamed from: d, reason: collision with root package name */
    private boolean f8056d = false;

    /* renamed from: e, reason: collision with root package name */
    private boolean f8057e = false;

    @VisibleForTesting
    protected static String B(Context context) {
        try {
            return new WebView(context).getSettings().getUserAgentString();
        } catch (Throwable unused) {
            return h0();
        }
    }

    public static AlertDialog.Builder C(Context context) {
        return new AlertDialog.Builder(context);
    }

    public static zzmw D(Context context) {
        return new zzmw(context);
    }

    private static String E(Context context) {
        List<ActivityManager.RunningTaskInfo> runningTasks;
        ActivityManager.RunningTaskInfo runningTaskInfo;
        ComponentName componentName;
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null && (runningTasks = activityManager.getRunningTasks(1)) != null && !runningTasks.isEmpty() && (runningTaskInfo = runningTasks.get(0)) != null && (componentName = runningTaskInfo.topActivity) != null) {
                return componentName.getClassName();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
    
        if (r3.importance != 100) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003f, code lost:
    
        if (r2.inKeyguardRestrictedInputMode() != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        r6 = (android.os.PowerManager) r6.getSystemService("power");
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0049, code lost:
    
        if (r6 != null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004d, code lost:
    
        r6 = r6.isScreenOn();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
    
        if (r6 == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean F(android.content.Context r6) {
        /*
            r0 = 0
            java.lang.String r1 = "activity"
            java.lang.Object r1 = r6.getSystemService(r1)     // Catch: java.lang.Throwable -> L55
            android.app.ActivityManager r1 = (android.app.ActivityManager) r1     // Catch: java.lang.Throwable -> L55
            java.lang.String r2 = "keyguard"
            java.lang.Object r2 = r6.getSystemService(r2)     // Catch: java.lang.Throwable -> L55
            android.app.KeyguardManager r2 = (android.app.KeyguardManager) r2     // Catch: java.lang.Throwable -> L55
            if (r1 == 0) goto L55
            if (r2 != 0) goto L16
            goto L55
        L16:
            java.util.List r1 = r1.getRunningAppProcesses()     // Catch: java.lang.Throwable -> L55
            if (r1 != 0) goto L1d
            return r0
        L1d:
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L55
        L21:
            boolean r3 = r1.hasNext()     // Catch: java.lang.Throwable -> L55
            if (r3 == 0) goto L55
            java.lang.Object r3 = r1.next()     // Catch: java.lang.Throwable -> L55
            android.app.ActivityManager$RunningAppProcessInfo r3 = (android.app.ActivityManager.RunningAppProcessInfo) r3     // Catch: java.lang.Throwable -> L55
            int r4 = android.os.Process.myPid()     // Catch: java.lang.Throwable -> L55
            int r5 = r3.pid     // Catch: java.lang.Throwable -> L55
            if (r4 != r5) goto L21
            int r1 = r3.importance     // Catch: java.lang.Throwable -> L55
            r3 = 100
            if (r1 != r3) goto L55
            boolean r1 = r2.inKeyguardRestrictedInputMode()     // Catch: java.lang.Throwable -> L55
            if (r1 != 0) goto L55
            java.lang.String r1 = "power"
            java.lang.Object r6 = r6.getSystemService(r1)     // Catch: java.lang.Throwable -> L55
            android.os.PowerManager r6 = (android.os.PowerManager) r6     // Catch: java.lang.Throwable -> L55
            if (r6 != 0) goto L4d
            r6 = 0
            goto L51
        L4d:
            boolean r6 = r6.isScreenOn()     // Catch: java.lang.Throwable -> L55
        L51:
            if (r6 == 0) goto L55
            r6 = 1
            return r6
        L55:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzakk.F(android.content.Context):boolean");
    }

    public static Bitmap G(Context context) {
        Bitmap bitmapO0 = null;
        if (!(context instanceof Activity)) {
            return null;
        }
        try {
            if (((Boolean) zzkb.g().c(zznk.H2)).booleanValue()) {
                Window window = ((Activity) context).getWindow();
                if (window != null) {
                    bitmapO0 = p0(window.getDecorView().getRootView());
                }
            } else {
                bitmapO0 = o0(((Activity) context).getWindow().getDecorView());
            }
        } catch (RuntimeException e8) {
            zzane.d("Fail to capture screen shot", e8);
        }
        return bitmapO0;
    }

    public static int H(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        if (applicationInfo == null) {
            return 0;
        }
        return applicationInfo.targetSdkVersion;
    }

    private static KeyguardManager I(Context context) {
        Object systemService = context.getSystemService("keyguard");
        if (systemService == null || !(systemService instanceof KeyguardManager)) {
            return null;
        }
        return (KeyguardManager) systemService;
    }

    @TargetApi(16)
    public static boolean J(Context context) {
        KeyguardManager keyguardManagerI;
        return context != null && PlatformVersion.d() && (keyguardManagerI = I(context)) != null && keyguardManagerI.isKeyguardLocked();
    }

    public static boolean K(Context context) {
        try {
            context.getClassLoader().loadClass("com.google.android.gms.ads.internal.ClientApi");
            return false;
        } catch (ClassNotFoundException unused) {
            return true;
        } catch (Throwable th) {
            zzane.d("Error loading class.", th);
            zzbv.j().g(th, "AdUtil.isLiteSdk");
            return false;
        }
    }

    public static WebResourceResponse L(HttpURLConnection httpURLConnection) throws IOException {
        zzbv.f();
        String contentType = httpURLConnection.getContentType();
        String strTrim = "";
        String strTrim2 = TextUtils.isEmpty(contentType) ? "" : contentType.split(";")[0].trim();
        zzbv.f();
        String contentType2 = httpURLConnection.getContentType();
        if (!TextUtils.isEmpty(contentType2)) {
            String[] strArrSplit = contentType2.split(";");
            if (strArrSplit.length != 1) {
                int i8 = 1;
                while (true) {
                    if (i8 >= strArrSplit.length) {
                        break;
                    }
                    if (strArrSplit[i8].trim().startsWith("charset")) {
                        String[] strArrSplit2 = strArrSplit[i8].trim().split("=");
                        if (strArrSplit2.length > 1) {
                            strTrim = strArrSplit2[1].trim();
                            break;
                        }
                    }
                    i8++;
                }
            }
        }
        String str = strTrim;
        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
        HashMap map = new HashMap(headerFields.size());
        for (Map.Entry<String, List<String>> entry : headerFields.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null && entry.getValue().size() > 0) {
                map.put(entry.getKey(), entry.getValue().get(0));
            }
        }
        return zzbv.h().e(strTrim2, str, httpURLConnection.getResponseCode(), httpURLConnection.getResponseMessage(), map, httpURLConnection.getInputStream());
    }

    @TargetApi(18)
    public static void M(Context context, Intent intent) {
        if (intent != null && PlatformVersion.f()) {
            Bundle extras = intent.getExtras() != null ? intent.getExtras() : new Bundle();
            extras.putBinder("android.support.customtabs.extra.SESSION", null);
            extras.putString("com.android.browser.application_id", context.getPackageName());
            intent.putExtras(extras);
        }
    }

    @VisibleForTesting
    private static boolean O(int i8, int i9, int i10) {
        return Math.abs(i8 - i9) <= i10;
    }

    public static String P(String str) {
        return Uri.parse(str).buildUpon().query(null).build().toString();
    }

    public static int Q(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e8) {
            String strValueOf = String.valueOf(e8);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 22);
            sb.append("Could not parse value:");
            sb.append(strValueOf);
            zzane.i(sb.toString());
            return 0;
        }
    }

    public static boolean R(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.matches("([^\\s]+(\\.(?i)(jpg|png|gif|bmp|webp))$)");
    }

    public static void U(Context context, String str, String str2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        n(context, str, arrayList);
    }

    public static void V(Runnable runnable) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            runnable.run();
        } else {
            zzaki.b(runnable);
        }
    }

    public static void W(Context context, String str, String str2) {
        try {
            FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput(str, 0);
            fileOutputStreamOpenFileOutput.write(str2.getBytes("UTF-8"));
            fileOutputStreamOpenFileOutput.close();
        } catch (Exception e8) {
            zzane.d("Error writing to file in internal storage.", e8);
        }
    }

    public static WebResourceResponse X(Context context, String str, String str2) {
        try {
            HashMap map = new HashMap();
            map.put("User-Agent", zzbv.f().e0(context, str));
            map.put("Cache-Control", "max-stale=3600");
            String str3 = new zzalt(context).d(str2, map).get(60L, TimeUnit.SECONDS);
            if (str3 != null) {
                return new WebResourceResponse("application/javascript", "UTF-8", new ByteArrayInputStream(str3.getBytes("UTF-8")));
            }
            return null;
        } catch (IOException | InterruptedException | ExecutionException | TimeoutException e8) {
            zzane.e("Could not fetch MRAID JS.", e8);
            return null;
        }
    }

    private final JSONObject Y(Bundle bundle) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (String str : bundle.keySet()) {
            s(jSONObject, str, bundle.get(str));
        }
        return jSONObject;
    }

    public static int[] Z(Activity activity) {
        View viewFindViewById;
        Window window = activity.getWindow();
        return (window == null || (viewFindViewById = window.findViewById(R.id.content)) == null) ? k0() : new int[]{viewFindViewById.getWidth(), viewFindViewById.getHeight()};
    }

    @VisibleForTesting
    public static Bundle a(zzgk zzgkVar) {
        String strF0;
        String strH0;
        String strH;
        if (zzgkVar == null) {
            return null;
        }
        zzna<Boolean> zznaVar = zznk.f9539q0;
        if (!((Boolean) zzkb.g().c(zznaVar)).booleanValue()) {
            if (!((Boolean) zzkb.g().c(zznk.f9551s0)).booleanValue()) {
                return null;
            }
        }
        if (zzbv.j().z().e0() && zzbv.j().z().g0()) {
            return null;
        }
        if (zzgkVar.h()) {
            zzgkVar.a();
        }
        zzge zzgeVarF = zzgkVar.f();
        if (zzgeVarF != null) {
            strF0 = zzgeVarF.b();
            strH = zzgeVarF.h();
            strH0 = zzgeVarF.i();
            if (strF0 != null) {
                zzbv.j().z().B(strF0);
            }
            if (strH0 != null) {
                zzbv.j().z().C(strH0);
            }
        } else {
            strF0 = zzbv.j().z().f0();
            strH0 = zzbv.j().z().h0();
            strH = null;
        }
        Bundle bundle = new Bundle(1);
        if (strH0 != null) {
            if (((Boolean) zzkb.g().c(zznk.f9551s0)).booleanValue() && !zzbv.j().z().g0()) {
                bundle.putString("v_fp_vertical", strH0);
            }
        }
        if (strF0 != null && ((Boolean) zzkb.g().c(zznaVar)).booleanValue() && !zzbv.j().z().e0()) {
            bundle.putString("fingerprint", strF0);
            if (!strF0.equals(strH)) {
                bundle.putString("v_fp", strH);
            }
        }
        if (bundle.isEmpty()) {
            return null;
        }
        return bundle;
    }

    public static Map<String, String> a0(Uri uri) {
        if (uri == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (String str : zzbv.h().n(uri)) {
            map.put(str, uri.getQueryParameter(str));
        }
        return map;
    }

    public static DisplayMetrics b(WindowManager windowManager) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics;
    }

    public static PopupWindow c(View view, int i8, int i9, boolean z8) {
        return new PopupWindow(view, i8, i9, false);
    }

    public static boolean d0(Context context, String str) {
        return Wrappers.a(context).b(str, context.getPackageName()) == 0;
    }

    public static String e(Context context, View view, zzjn zzjnVar) {
        if (!((Boolean) zzkb.g().c(zznk.I0)).booleanValue()) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("width", zzjnVar.f9319k);
            jSONObject2.put("height", zzjnVar.f9316h);
            jSONObject.put("size", jSONObject2);
            jSONObject.put("activity", E(context));
            if (!zzjnVar.f9318j) {
                JSONArray jSONArray = new JSONArray();
                while (view != null) {
                    Object parent = view.getParent();
                    if (parent != null) {
                        int iIndexOfChild = parent instanceof ViewGroup ? ((ViewGroup) parent).indexOfChild(view) : -1;
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("type", parent.getClass().getName());
                        jSONObject3.put("index_of_child", iIndexOfChild);
                        jSONArray.put(jSONObject3);
                    }
                    view = (parent == null || !(parent instanceof View)) ? null : (View) parent;
                }
                if (jSONArray.length() > 0) {
                    jSONObject.put("parents", jSONArray);
                }
            }
            return jSONObject.toString();
        } catch (JSONException e8) {
            zzane.e("Fail to get view hierarchy json", e8);
            return null;
        }
    }

    public static String f0(Context context, String str) {
        try {
            return new String(IOUtils.c(context.openFileInput(str), true), "UTF-8");
        } catch (IOException unused) {
            zzane.f("Error reading from internal storage.");
            return "";
        }
    }

    public static String g(InputStreamReader inputStreamReader) throws IOException {
        StringBuilder sb = new StringBuilder(8192);
        char[] cArr = new char[2048];
        while (true) {
            int i8 = inputStreamReader.read(cArr);
            if (i8 == -1) {
                return sb.toString();
            }
            sb.append(cArr, 0, i8);
        }
    }

    private final JSONArray h(Collection<?> collection) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            r(jSONArray, it.next());
        }
        return jSONArray;
    }

    private static String h0() {
        StringBuilder sb = new StringBuilder(256);
        sb.append("Mozilla/5.0 (Linux; U; Android");
        String str = Build.VERSION.RELEASE;
        if (str != null) {
            sb.append(" ");
            sb.append(str);
        }
        sb.append("; ");
        sb.append(Locale.getDefault());
        String str2 = Build.DEVICE;
        if (str2 != null) {
            sb.append("; ");
            sb.append(str2);
            String str3 = Build.DISPLAY;
            if (str3 != null) {
                sb.append(" Build/");
                sb.append(str3);
            }
        }
        sb.append(") AppleWebKit/533 Version/4.0 Safari/533");
        return sb.toString();
    }

    public static String i0() {
        return UUID.randomUUID().toString();
    }

    public static void j(Context context, Intent intent) {
        try {
            context.startActivity(intent);
        } catch (Throwable unused) {
            intent.addFlags(268435456);
            context.startActivity(intent);
        }
    }

    public static String j0() {
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        if (str2.startsWith(str)) {
            return str2;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + str2.length());
        sb.append(str);
        sb.append(" ");
        sb.append(str2);
        return sb.toString();
    }

    @TargetApi(18)
    public static void k(Context context, Uri uri) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            Bundle bundle = new Bundle();
            intent.putExtras(bundle);
            if (((Boolean) zzkb.g().c(zznk.Y3)).booleanValue()) {
                M(context, intent);
            }
            bundle.putString("com.android.browser.application_id", context.getPackageName());
            context.startActivity(intent);
            String string = uri.toString();
            StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 26);
            sb.append("Opening ");
            sb.append(string);
            sb.append(" in a new browser.");
            zzane.f(sb.toString());
        } catch (ActivityNotFoundException e8) {
            zzane.d("No browser is found.", e8);
        }
    }

    private static int[] k0() {
        return new int[]{0, 0};
    }

    public static Bundle l0() {
        Bundle bundle = new Bundle();
        try {
            if (((Boolean) zzkb.g().c(zznk.M)).booleanValue()) {
                Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
                Debug.getMemoryInfo(memoryInfo);
                bundle.putParcelable("debug_memory_info", memoryInfo);
            }
            if (((Boolean) zzkb.g().c(zznk.N)).booleanValue()) {
                Runtime runtime = Runtime.getRuntime();
                bundle.putLong("runtime_free_memory", runtime.freeMemory());
                bundle.putLong("runtime_max_memory", runtime.maxMemory());
                bundle.putLong("runtime_total_memory", runtime.totalMemory());
            }
            bundle.putInt("web_view_count", zzbv.j().y());
        } catch (Exception e8) {
            zzane.e("Unable to gather memory stats", e8);
        }
        return bundle;
    }

    public static Bitmap m0(View view) {
        view.setDrawingCacheEnabled(true);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getDrawingCache());
        view.setDrawingCacheEnabled(false);
        return bitmapCreateBitmap;
    }

    public static void n(Context context, String str, List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            new zzami(context, str, it.next()).d();
        }
    }

    public static Bitmap n0(View view) {
        if (view == null) {
            return null;
        }
        Bitmap bitmapP0 = p0(view);
        return bitmapP0 == null ? o0(view) : bitmapP0;
    }

    private static Bitmap o0(View view) {
        try {
            int width = view.getWidth();
            int height = view.getHeight();
            if (width != 0 && height != 0) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                view.layout(0, 0, width, height);
                view.draw(canvas);
                return bitmapCreateBitmap;
            }
            zzane.i("Width or height of view is zero");
            return null;
        } catch (RuntimeException e8) {
            zzane.d("Fail to capture the webview", e8);
            return null;
        }
    }

    public static void p(Context context, Throwable th) {
        if (context == null) {
            return;
        }
        boolean zBooleanValue = false;
        try {
            zBooleanValue = ((Boolean) zzkb.g().c(zznk.f9490i)).booleanValue();
        } catch (IllegalStateException unused) {
        }
        if (zBooleanValue) {
            CrashUtils.a(context, th);
        }
    }

    private static Bitmap p0(View view) {
        try {
            boolean zIsDrawingCacheEnabled = view.isDrawingCacheEnabled();
            view.setDrawingCacheEnabled(true);
            Bitmap drawingCache = view.getDrawingCache();
            bitmapCreateBitmap = drawingCache != null ? Bitmap.createBitmap(drawingCache) : null;
            view.setDrawingCacheEnabled(zIsDrawingCacheEnabled);
        } catch (RuntimeException e8) {
            zzane.d("Fail to capture the web view", e8);
        }
        return bitmapCreateBitmap;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean q0(android.view.View r2) {
        /*
            android.view.View r2 = r2.getRootView()
            r0 = 0
            if (r2 == 0) goto L12
            android.content.Context r2 = r2.getContext()
            boolean r1 = r2 instanceof android.app.Activity
            if (r1 == 0) goto L12
            android.app.Activity r2 = (android.app.Activity) r2
            goto L13
        L12:
            r2 = r0
        L13:
            r1 = 0
            if (r2 != 0) goto L17
            return r1
        L17:
            android.view.Window r2 = r2.getWindow()
            if (r2 != 0) goto L1e
            goto L22
        L1e:
            android.view.WindowManager$LayoutParams r0 = r2.getAttributes()
        L22:
            if (r0 == 0) goto L2d
            int r2 = r0.flags
            r0 = 524288(0x80000, float:7.34684E-40)
            r2 = r2 & r0
            if (r2 == 0) goto L2d
            r2 = 1
            return r2
        L2d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzakk.q0(android.view.View):boolean");
    }

    private final void r(JSONArray jSONArray, Object obj) throws JSONException {
        Object objH;
        if (obj instanceof Bundle) {
            objH = Y((Bundle) obj);
        } else if (obj instanceof Map) {
            objH = g0((Map) obj);
        } else {
            if (!(obj instanceof Collection)) {
                if (!(obj instanceof Object[])) {
                    jSONArray.put(obj);
                    return;
                }
                JSONArray jSONArray2 = new JSONArray();
                for (Object obj2 : (Object[]) obj) {
                    r(jSONArray2, obj2);
                }
                jSONArray.put(jSONArray2);
                return;
            }
            objH = h((Collection) obj);
        }
        jSONArray.put(objH);
    }

    public static int r0(View view) {
        if (view == null) {
            return -1;
        }
        ViewParent parent = view.getParent();
        while (parent != null && !(parent instanceof AdapterView)) {
            parent = parent.getParent();
        }
        if (parent == null) {
            return -1;
        }
        return ((AdapterView) parent).getPositionForView(view);
    }

    private final void s(JSONObject jSONObject, String str, Object obj) throws JSONException {
        Collection<?> collectionAsList;
        Object objH;
        if (obj instanceof Bundle) {
            objH = Y((Bundle) obj);
        } else if (obj instanceof Map) {
            objH = g0((Map) obj);
        } else {
            if (obj instanceof Collection) {
                if (str == null) {
                    str = "null";
                }
                collectionAsList = (Collection) obj;
            } else {
                if (!(obj instanceof Object[])) {
                    jSONObject.put(str, obj);
                    return;
                }
                collectionAsList = Arrays.asList((Object[]) obj);
            }
            objH = h(collectionAsList);
        }
        jSONObject.put(str, objH);
    }

    @TargetApi(24)
    public static boolean t(Activity activity, Configuration configuration) {
        zzkb.b();
        int iA = zzamu.a(activity, configuration.screenHeightDp);
        int iA2 = zzamu.a(activity, configuration.screenWidthDp);
        DisplayMetrics displayMetricsB = b((WindowManager) activity.getApplicationContext().getSystemService("window"));
        int i8 = displayMetricsB.heightPixels;
        int i9 = displayMetricsB.widthPixels;
        int identifier = activity.getResources().getIdentifier("status_bar_height", "dimen", "android");
        int dimensionPixelSize = identifier > 0 ? activity.getResources().getDimensionPixelSize(identifier) : 0;
        double d8 = activity.getResources().getDisplayMetrics().density;
        Double.isNaN(d8);
        int iRound = ((int) Math.round(d8 + 0.5d)) * ((Integer) zzkb.g().c(zznk.f9507k4)).intValue();
        return O(i8, iA + dimensionPixelSize, iRound) && O(i9, iA2, iRound);
    }

    public static boolean x(ClassLoader classLoader, Class<?> cls, String str) {
        try {
            return cls.isAssignableFrom(Class.forName(str, false, classLoader));
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean y(Context context) {
        String str;
        ActivityInfo activityInfo;
        boolean z8;
        Intent intent = new Intent();
        intent.setClassName(context, "com.google.android.gms.ads.AdActivity");
        try {
            ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, 65536);
            if (resolveInfoResolveActivity == null || (activityInfo = resolveInfoResolveActivity.activityInfo) == null) {
                str = "Could not find com.google.android.gms.ads.AdActivity, please make sure it is declared in AndroidManifest.xml.";
            } else {
                if ((activityInfo.configChanges & 16) == 0) {
                    zzane.i(String.format("com.google.android.gms.ads.AdActivity requires the android:configChanges value to contain \"%s\".", "keyboard"));
                    z8 = false;
                } else {
                    z8 = true;
                }
                if ((resolveInfoResolveActivity.activityInfo.configChanges & 32) == 0) {
                    zzane.i(String.format("com.google.android.gms.ads.AdActivity requires the android:configChanges value to contain \"%s\".", "keyboardHidden"));
                    z8 = false;
                }
                if ((resolveInfoResolveActivity.activityInfo.configChanges & 128) == 0) {
                    zzane.i(String.format("com.google.android.gms.ads.AdActivity requires the android:configChanges value to contain \"%s\".", "orientation"));
                    z8 = false;
                }
                if ((resolveInfoResolveActivity.activityInfo.configChanges & 256) == 0) {
                    zzane.i(String.format("com.google.android.gms.ads.AdActivity requires the android:configChanges value to contain \"%s\".", "screenLayout"));
                    z8 = false;
                }
                if ((resolveInfoResolveActivity.activityInfo.configChanges & 512) == 0) {
                    zzane.i(String.format("com.google.android.gms.ads.AdActivity requires the android:configChanges value to contain \"%s\".", "uiMode"));
                    z8 = false;
                }
                if ((resolveInfoResolveActivity.activityInfo.configChanges & 1024) == 0) {
                    zzane.i(String.format("com.google.android.gms.ads.AdActivity requires the android:configChanges value to contain \"%s\".", "screenSize"));
                    z8 = false;
                }
                if ((resolveInfoResolveActivity.activityInfo.configChanges & 2048) != 0) {
                    return z8;
                }
                str = String.format("com.google.android.gms.ads.AdActivity requires the android:configChanges value to contain \"%s\".", "smallestScreenSize");
            }
            zzane.i(str);
            return false;
        } catch (Exception e8) {
            zzane.e("Could not verify that com.google.android.gms.ads.AdActivity is declared in AndroidManifest.xml", e8);
            zzbv.j().g(e8, "AdUtil.hasAdActivity");
            return false;
        }
    }

    public final boolean A(Context context) {
        if (this.f8057e) {
            return false;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.google.android.ads.intent.DEBUG_LOGGING_ENABLEMENT_CHANGED");
        context.getApplicationContext().registerReceiver(new v2(this, null), intentFilter);
        this.f8057e = true;
        return true;
    }

    public final void N(Context context, String str, String str2, Bundle bundle, boolean z8) {
        if (((Boolean) zzkb.g().c(zznk.X1)).booleanValue()) {
            m(context, str, str2, bundle, z8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025 A[Catch: all -> 0x0043, TryCatch #0 {, blocks: (B:6:0x0009, B:8:0x000d, B:11:0x0037, B:12:0x0041, B:10:0x0025), top: B:18:0x0009, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean S(java.lang.String r4) {
        /*
            r3 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            monitor-enter(r3)     // Catch: java.util.regex.PatternSyntaxException -> L46
            java.util.regex.Pattern r0 = r3.f8058f     // Catch: java.lang.Throwable -> L43
            if (r0 == 0) goto L25
            com.google.android.gms.internal.ads.zzna<java.lang.String> r0 = com.google.android.gms.internal.ads.zznk.O0     // Catch: java.lang.Throwable -> L43
            com.google.android.gms.internal.ads.zzni r2 = com.google.android.gms.internal.ads.zzkb.g()     // Catch: java.lang.Throwable -> L43
            java.lang.Object r0 = r2.c(r0)     // Catch: java.lang.Throwable -> L43
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L43
            java.util.regex.Pattern r2 = r3.f8058f     // Catch: java.lang.Throwable -> L43
            java.lang.String r2 = r2.pattern()     // Catch: java.lang.Throwable -> L43
            boolean r0 = r0.equals(r2)     // Catch: java.lang.Throwable -> L43
            if (r0 != 0) goto L37
        L25:
            com.google.android.gms.internal.ads.zzna<java.lang.String> r0 = com.google.android.gms.internal.ads.zznk.O0     // Catch: java.lang.Throwable -> L43
            com.google.android.gms.internal.ads.zzni r2 = com.google.android.gms.internal.ads.zzkb.g()     // Catch: java.lang.Throwable -> L43
            java.lang.Object r0 = r2.c(r0)     // Catch: java.lang.Throwable -> L43
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L43
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)     // Catch: java.lang.Throwable -> L43
            r3.f8058f = r0     // Catch: java.lang.Throwable -> L43
        L37:
            java.util.regex.Pattern r0 = r3.f8058f     // Catch: java.lang.Throwable -> L43
            java.util.regex.Matcher r4 = r0.matcher(r4)     // Catch: java.lang.Throwable -> L43
            boolean r4 = r4.matches()     // Catch: java.lang.Throwable -> L43
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L43
            return r4
        L43:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L43
            throw r4     // Catch: java.util.regex.PatternSyntaxException -> L46
        L46:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzakk.S(java.lang.String):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025 A[Catch: all -> 0x0043, TryCatch #0 {, blocks: (B:6:0x0009, B:8:0x000d, B:11:0x0037, B:12:0x0041, B:10:0x0025), top: B:18:0x0009, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean T(java.lang.String r4) {
        /*
            r3 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            monitor-enter(r3)     // Catch: java.util.regex.PatternSyntaxException -> L46
            java.util.regex.Pattern r0 = r3.f8059g     // Catch: java.lang.Throwable -> L43
            if (r0 == 0) goto L25
            com.google.android.gms.internal.ads.zzna<java.lang.String> r0 = com.google.android.gms.internal.ads.zznk.P0     // Catch: java.lang.Throwable -> L43
            com.google.android.gms.internal.ads.zzni r2 = com.google.android.gms.internal.ads.zzkb.g()     // Catch: java.lang.Throwable -> L43
            java.lang.Object r0 = r2.c(r0)     // Catch: java.lang.Throwable -> L43
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L43
            java.util.regex.Pattern r2 = r3.f8059g     // Catch: java.lang.Throwable -> L43
            java.lang.String r2 = r2.pattern()     // Catch: java.lang.Throwable -> L43
            boolean r0 = r0.equals(r2)     // Catch: java.lang.Throwable -> L43
            if (r0 != 0) goto L37
        L25:
            com.google.android.gms.internal.ads.zzna<java.lang.String> r0 = com.google.android.gms.internal.ads.zznk.P0     // Catch: java.lang.Throwable -> L43
            com.google.android.gms.internal.ads.zzni r2 = com.google.android.gms.internal.ads.zzkb.g()     // Catch: java.lang.Throwable -> L43
            java.lang.Object r0 = r2.c(r0)     // Catch: java.lang.Throwable -> L43
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L43
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)     // Catch: java.lang.Throwable -> L43
            r3.f8059g = r0     // Catch: java.lang.Throwable -> L43
        L37:
            java.util.regex.Pattern r0 = r3.f8059g     // Catch: java.lang.Throwable -> L43
            java.util.regex.Matcher r4 = r0.matcher(r4)     // Catch: java.lang.Throwable -> L43
            boolean r4 = r4.matches()     // Catch: java.lang.Throwable -> L43
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L43
            return r4
        L43:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L43
            throw r4     // Catch: java.util.regex.PatternSyntaxException -> L46
        L46:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzakk.T(java.lang.String):boolean");
    }

    public final int[] b0(Activity activity) {
        int[] iArrZ = Z(activity);
        zzkb.b();
        zzkb.b();
        return new int[]{zzamu.j(activity, iArrZ[0]), zzamu.j(activity, iArrZ[1])};
    }

    public final int[] c0(Activity activity) {
        View viewFindViewById;
        Window window = activity.getWindow();
        int[] iArrK0 = (window == null || (viewFindViewById = window.findViewById(R.id.content)) == null) ? k0() : new int[]{viewFindViewById.getTop(), viewFindViewById.getBottom()};
        zzkb.b();
        zzkb.b();
        return new int[]{zzamu.j(activity, iArrK0[0]), zzamu.j(activity, iArrK0[1])};
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x009a A[Catch: Exception -> 0x00a9, all -> 0x00c3, TRY_LEAVE, TryCatch #3 {Exception -> 0x00a9, blocks: (B:29:0x0090, B:31:0x009a), top: B:49:0x0090, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String e0(android.content.Context r5, java.lang.String r6) {
        /*
            r4 = this;
            java.lang.Object r0 = r4.f8053a
            monitor-enter(r0)
            java.lang.String r1 = r4.f8055c     // Catch: java.lang.Throwable -> Lc3
            if (r1 == 0) goto L9
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc3
            return r1
        L9:
            if (r6 != 0) goto L11
            java.lang.String r5 = h0()     // Catch: java.lang.Throwable -> Lc3
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc3
            return r5
        L11:
            com.google.android.gms.internal.ads.zzakq r1 = com.google.android.gms.ads.internal.zzbv.h()     // Catch: java.lang.Exception -> L1b java.lang.Throwable -> Lc3
            java.lang.String r1 = r1.a(r5)     // Catch: java.lang.Exception -> L1b java.lang.Throwable -> Lc3
            r4.f8055c = r1     // Catch: java.lang.Exception -> L1b java.lang.Throwable -> Lc3
        L1b:
            java.lang.String r1 = r4.f8055c     // Catch: java.lang.Throwable -> Lc3
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> Lc3
            if (r1 == 0) goto L69
            com.google.android.gms.internal.ads.zzkb.b()     // Catch: java.lang.Throwable -> Lc3
            boolean r1 = com.google.android.gms.internal.ads.zzamu.y()     // Catch: java.lang.Throwable -> Lc3
            if (r1 != 0) goto L63
            r1 = 0
            r4.f8055c = r1     // Catch: java.lang.Throwable -> Lc3
            android.os.Handler r1 = com.google.android.gms.internal.ads.zzakk.f8052h     // Catch: java.lang.Throwable -> Lc3
            com.google.android.gms.internal.ads.t2 r2 = new com.google.android.gms.internal.ads.t2     // Catch: java.lang.Throwable -> Lc3
            r2.<init>(r4, r5)     // Catch: java.lang.Throwable -> Lc3
            r1.post(r2)     // Catch: java.lang.Throwable -> Lc3
        L39:
            java.lang.String r1 = r4.f8055c     // Catch: java.lang.Throwable -> Lc3
            if (r1 != 0) goto L69
            java.lang.Object r1 = r4.f8053a     // Catch: java.lang.InterruptedException -> L43 java.lang.Throwable -> Lc3
            r1.wait()     // Catch: java.lang.InterruptedException -> L43 java.lang.Throwable -> Lc3
            goto L39
        L43:
            java.lang.String r1 = h0()     // Catch: java.lang.Throwable -> Lc3
            r4.f8055c = r1     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r2 = "Interrupted, use default user agent: "
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch: java.lang.Throwable -> Lc3
            int r3 = r1.length()     // Catch: java.lang.Throwable -> Lc3
            if (r3 == 0) goto L5a
            java.lang.String r1 = r2.concat(r1)     // Catch: java.lang.Throwable -> Lc3
            goto L5f
        L5a:
            java.lang.String r1 = new java.lang.String     // Catch: java.lang.Throwable -> Lc3
            r1.<init>(r2)     // Catch: java.lang.Throwable -> Lc3
        L5f:
            com.google.android.gms.internal.ads.zzane.i(r1)     // Catch: java.lang.Throwable -> Lc3
            goto L39
        L63:
            java.lang.String r1 = B(r5)     // Catch: java.lang.Throwable -> Lc3
            r4.f8055c = r1     // Catch: java.lang.Throwable -> Lc3
        L69:
            java.lang.String r1 = r4.f8055c     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch: java.lang.Throwable -> Lc3
            int r2 = r1.length()     // Catch: java.lang.Throwable -> Lc3
            int r2 = r2 + 10
            int r3 = r6.length()     // Catch: java.lang.Throwable -> Lc3
            int r2 = r2 + r3
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc3
            r3.<init>(r2)     // Catch: java.lang.Throwable -> Lc3
            r3.append(r1)     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r1 = " (Mobile; "
            r3.append(r1)     // Catch: java.lang.Throwable -> Lc3
            r3.append(r6)     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r6 = r3.toString()     // Catch: java.lang.Throwable -> Lc3
            r4.f8055c = r6     // Catch: java.lang.Throwable -> Lc3
            com.google.android.gms.common.wrappers.PackageManagerWrapper r5 = com.google.android.gms.common.wrappers.Wrappers.a(r5)     // Catch: java.lang.Exception -> La9 java.lang.Throwable -> Lc3
            boolean r5 = r5.f()     // Catch: java.lang.Exception -> La9 java.lang.Throwable -> Lc3
            if (r5 == 0) goto Lb3
            java.lang.String r5 = r4.f8055c     // Catch: java.lang.Exception -> La9 java.lang.Throwable -> Lc3
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch: java.lang.Exception -> La9 java.lang.Throwable -> Lc3
            java.lang.String r6 = ";aia"
            java.lang.String r5 = r5.concat(r6)     // Catch: java.lang.Exception -> La9 java.lang.Throwable -> Lc3
            r4.f8055c = r5     // Catch: java.lang.Exception -> La9 java.lang.Throwable -> Lc3
            goto Lb3
        La9:
            r5 = move-exception
            com.google.android.gms.internal.ads.zzajm r6 = com.google.android.gms.ads.internal.zzbv.j()     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r1 = "AdUtil.getUserAgent"
            r6.g(r5, r1)     // Catch: java.lang.Throwable -> Lc3
        Lb3:
            java.lang.String r5 = r4.f8055c     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r6 = ")"
            java.lang.String r5 = r5.concat(r6)     // Catch: java.lang.Throwable -> Lc3
            r4.f8055c = r5     // Catch: java.lang.Throwable -> Lc3
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc3
            return r5
        Lc3:
            r5 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc3
            goto Lc7
        Lc6:
            throw r5
        Lc7:
            goto Lc6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzakk.e0(android.content.Context, java.lang.String):java.lang.String");
    }

    public final JSONObject g0(Map<String, ?> map) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            for (String str : map.keySet()) {
                s(jSONObject, str, map.get(str));
            }
            return jSONObject;
        } catch (ClassCastException e8) {
            String strValueOf = String.valueOf(e8.getMessage());
            throw new JSONException(strValueOf.length() != 0 ? "Could not convert map to JSON: ".concat(strValueOf) : new String("Could not convert map to JSON: "));
        }
    }

    public final JSONObject i(Bundle bundle, JSONObject jSONObject) {
        if (bundle != null) {
            try {
                return Y(bundle);
            } catch (JSONException e8) {
                zzane.d("Error converting Bundle to JSON", e8);
            }
        }
        return null;
    }

    public final void l(Context context, String str, WebSettings webSettings) {
        webSettings.setUserAgentString(e0(context, str));
    }

    public final void m(Context context, String str, String str2, Bundle bundle, boolean z8) {
        if (z8) {
            zzbv.f();
            bundle.putString("device", j0());
            bundle.putString("eids", TextUtils.join(",", zznk.c()));
        }
        zzkb.b();
        zzamu.e(context, str, str2, bundle, z8, new u2(this, context, str));
    }

    public final void o(Context context, String str, boolean z8, HttpURLConnection httpURLConnection) {
        httpURLConnection.setConnectTimeout(60000);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setReadTimeout(60000);
        httpURLConnection.setRequestProperty("User-Agent", e0(context, str));
        httpURLConnection.setUseCaches(false);
    }

    public final void q(Context context, List<String> list) {
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (TextUtils.isEmpty(zzbfw.a(activity))) {
                return;
            }
            if (list == null) {
                zzakb.l("Cannot ping urls: empty list.");
            } else {
                if (!zzoh.g(context)) {
                    zzakb.l("Cannot ping url because custom tabs is not supported");
                    return;
                }
                zzoh zzohVar = new zzoh();
                zzohVar.d(new s2(this, list, zzohVar, context));
                zzohVar.f(activity);
            }
        }
    }

    public final boolean u(View view, Context context) {
        Context applicationContext = context.getApplicationContext();
        return v(view, applicationContext != null ? (PowerManager) applicationContext.getSystemService("power") : null, I(context));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean v(android.view.View r4, android.os.PowerManager r5, android.app.KeyguardManager r6) {
        /*
            r3 = this;
            com.google.android.gms.internal.ads.zzakk r0 = com.google.android.gms.ads.internal.zzbv.f()
            boolean r0 = r0.f8054b
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L2f
            if (r6 != 0) goto Le
            r6 = 0
            goto L12
        Le:
            boolean r6 = r6.inKeyguardRestrictedInputMode()
        L12:
            if (r6 == 0) goto L2f
            com.google.android.gms.internal.ads.zzna<java.lang.Boolean> r6 = com.google.android.gms.internal.ads.zznk.U1
            com.google.android.gms.internal.ads.zzni r0 = com.google.android.gms.internal.ads.zzkb.g()
            java.lang.Object r6 = r0.c(r6)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L2d
            boolean r6 = q0(r4)
            if (r6 == 0) goto L2d
            goto L2f
        L2d:
            r6 = 0
            goto L30
        L2f:
            r6 = 1
        L30:
            int r0 = r4.getVisibility()
            if (r0 != 0) goto L75
            boolean r0 = r4.isShown()
            if (r0 == 0) goto L75
            if (r5 == 0) goto L47
            boolean r5 = r5.isScreenOn()
            if (r5 == 0) goto L45
            goto L47
        L45:
            r5 = 0
            goto L48
        L47:
            r5 = 1
        L48:
            if (r5 == 0) goto L75
            if (r6 == 0) goto L75
            com.google.android.gms.internal.ads.zzna<java.lang.Boolean> r5 = com.google.android.gms.internal.ads.zznk.S1
            com.google.android.gms.internal.ads.zzni r6 = com.google.android.gms.internal.ads.zzkb.g()
            java.lang.Object r5 = r6.c(r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L74
            android.graphics.Rect r5 = new android.graphics.Rect
            r5.<init>()
            boolean r5 = r4.getLocalVisibleRect(r5)
            if (r5 != 0) goto L74
            android.graphics.Rect r5 = new android.graphics.Rect
            r5.<init>()
            boolean r4 = r4.getGlobalVisibleRect(r5)
            if (r4 == 0) goto L75
        L74:
            return r1
        L75:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzakk.v(android.view.View, android.os.PowerManager, android.app.KeyguardManager):boolean");
    }

    public final boolean z(Context context) {
        if (this.f8056d) {
            return false;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        context.getApplicationContext().registerReceiver(new w2(this, null), intentFilter);
        this.f8056d = true;
        return true;
    }
}
