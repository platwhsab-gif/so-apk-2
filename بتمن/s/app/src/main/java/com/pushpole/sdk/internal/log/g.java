package com.pushpole.sdk.internal.log;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.Thread;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: j, reason: collision with root package name */
    public static boolean f10887j = false;

    /* renamed from: a, reason: collision with root package name */
    Context f10888a;

    /* renamed from: b, reason: collision with root package name */
    String f10889b;

    /* renamed from: c, reason: collision with root package name */
    Uri f10890c;

    /* renamed from: d, reason: collision with root package name */
    public e f10891d;

    /* renamed from: e, reason: collision with root package name */
    boolean f10892e;

    /* renamed from: f, reason: collision with root package name */
    public k f10893f;

    /* renamed from: g, reason: collision with root package name */
    public JSONObject f10894g;

    /* renamed from: h, reason: collision with root package name */
    private Executor f10895h;

    /* renamed from: i, reason: collision with root package name */
    public final C0091g f10896i;

    static class a implements ThreadFactory {

        /* renamed from: a, reason: collision with root package name */
        private final AtomicLong f10897a = new AtomicLong();

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format(Locale.US, "Sentry HTTP Thread %d", Long.valueOf(this.f10897a.incrementAndGet())));
            return thread;
        }
    }

    static class b implements X509TrustManager {
        b() {
        }

        @Override // javax.net.ssl.X509TrustManager
        public final void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        @Override // javax.net.ssl.X509TrustManager
        public final void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        @Override // javax.net.ssl.X509TrustManager
        public final X509Certificate[] getAcceptedIssuers() {
            return null;
        }
    }

    static class c implements HostnameVerifier {
        c() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public final boolean verify(String str, SSLSession sSLSession) {
            return true;
        }
    }

    final class d implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ m f10898g;

        d(m mVar) {
            this.f10898g = mVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                String path = g.this.f10890c.getPath();
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(g.this.f10889b + "/api/" + Integer.parseInt(path.substring(path.lastIndexOf("/") + 1)) + "/store/").openConnection();
                if (!g.this.f10892e && (httpURLConnection instanceof HttpsURLConnection)) {
                    try {
                        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
                        b bVar = new b();
                        SSLContext sSLContext = SSLContext.getInstance("TLS");
                        sSLContext.init(null, new TrustManager[]{bVar}, null);
                        httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
                        httpsURLConnection.setHostnameVerifier(new c());
                    } catch (Exception e8) {
                        com.pushpole.sdk.internal.log.f.q("CrashReporting: Error bypassing SSL validation", e8);
                    }
                }
                int millis = (int) TimeUnit.SECONDS.toMillis(10L);
                httpURLConnection.setConnectTimeout(millis);
                httpURLConnection.setReadTimeout(millis);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setDoInput(false);
                httpURLConnection.setRequestMethod("POST");
                Uri uri = g.this.f10890c;
                StringBuilder sb = new StringBuilder();
                String[] strArrSplit = uri.getAuthority().replace("@" + uri.getHost(), "").split(":");
                String str = strArrSplit[0];
                String str2 = strArrSplit[1];
                sb.append("Sentry ");
                sb.append(String.format("sentry_version=%s,", "7"));
                sb.append(String.format("sentry_key=%s,", str));
                sb.append(String.format("sentry_secret=%s", str2));
                httpURLConnection.setRequestProperty("X-Sentry-Auth", sb.toString());
                httpURLConnection.setRequestProperty("User-Agent", "sentry-android/");
                httpURLConnection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
                OutputStream outputStream = httpURLConnection.getOutputStream();
                outputStream.write(this.f10898g.f10930g.getBytes("UTF-8"));
                outputStream.close();
                int responseCode = httpURLConnection.getResponseCode();
                boolean z8 = responseCode == 200;
                httpURLConnection.disconnect();
                g.h("SendEvent status=".concat(String.valueOf(responseCode)));
                if (z8) {
                    h.a.f10919a.e(this.f10898g);
                } else {
                    h.a.f10919a.d(this.f10898g);
                }
            } catch (Exception e9) {
                com.pushpole.sdk.internal.log.f.h("CrashReporting: Error sending event", e9);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final class e {

        /* renamed from: d, reason: collision with root package name */
        static final e f10900d = new e("", "", 0);

        /* renamed from: a, reason: collision with root package name */
        final String f10901a;

        /* renamed from: b, reason: collision with root package name */
        final String f10902b;

        /* renamed from: c, reason: collision with root package name */
        final int f10903c;

        private e(String str, String str2, int i8) {
            this.f10901a = str;
            this.f10902b = str2;
            this.f10903c = i8;
        }

        static e a(Context context) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                return new e(packageInfo.packageName, packageInfo.versionName, packageInfo.versionCode);
            } catch (Exception e8) {
                com.pushpole.sdk.internal.log.f.q("CrashReporting: Error reading package context", e8);
                return f10900d;
            }
        }
    }

    static final class f {

        /* renamed from: a, reason: collision with root package name */
        final long f10904a;

        /* renamed from: b, reason: collision with root package name */
        final a f10905b;

        /* renamed from: c, reason: collision with root package name */
        final String f10906c;

        /* renamed from: d, reason: collision with root package name */
        final String f10907d;

        /* renamed from: e, reason: collision with root package name */
        final l f10908e;

        /* renamed from: f, reason: collision with root package name */
        final Map<String, String> f10909f;

        enum a {
            Default("default"),
            HTTP("http"),
            Navigation("navigation");


            /* renamed from: d, reason: collision with root package name */
            final String f10914d;

            a(String str) {
                this.f10914d = str;
            }
        }
    }

    /* renamed from: com.pushpole.sdk.internal.log.g$g, reason: collision with other inner class name */
    public static class C0091g {

        /* renamed from: a, reason: collision with root package name */
        final AtomicInteger f10915a = new AtomicInteger(100);

        /* renamed from: b, reason: collision with root package name */
        final LinkedList<f> f10916b = new LinkedList<>();

        /* renamed from: c, reason: collision with root package name */
        final ReadWriteLock f10917c = new ReentrantReadWriteLock();

        C0091g() {
        }

        public final JSONArray a() {
            JSONArray jSONArray = new JSONArray();
            try {
                try {
                    this.f10917c.readLock().lock();
                    Iterator<f> it = this.f10916b.iterator();
                    while (it.hasNext()) {
                        f next = it.next();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("timestamp", next.f10904a);
                        jSONObject.put("type", next.f10905b.f10914d);
                        jSONObject.put("message", next.f10906c);
                        jSONObject.put("category", next.f10907d);
                        jSONObject.put("level", next.f10908e.f10929f);
                        jSONObject.put("data", new JSONObject(next.f10909f));
                        jSONArray.put(jSONObject);
                    }
                } catch (Exception e8) {
                    com.pushpole.sdk.internal.log.f.q("CrashReporting: Error serializing breadcrumbs", e8);
                }
                return jSONArray;
            } finally {
                this.f10917c.readLock().unlock();
            }
        }
    }

    static class h {

        /* renamed from: a, reason: collision with root package name */
        private final List<m> f10918a;

        static class a {

            /* renamed from: a, reason: collision with root package name */
            static final h f10919a = new h(0);
        }

        private h() {
            Context context = i.f10920a.f10888a;
            try {
                if (!new File(context.getFilesDir(), "unsent_requests").exists()) {
                    c(context, new ArrayList());
                }
            } catch (Exception e8) {
                com.pushpole.sdk.internal.log.f.q("CrashReporting: Error initializing storage", e8);
            }
            this.f10918a = b(context);
        }

        /* synthetic */ h(byte b8) {
            this();
        }

        private static List<m> b(Context context) {
            try {
                FileInputStream fileInputStreamOpenFileInput = context.openFileInput("unsent_requests");
                ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStreamOpenFileInput);
                ArrayList arrayList = (ArrayList) objectInputStream.readObject();
                objectInputStream.close();
                fileInputStreamOpenFileInput.close();
                return arrayList;
            } catch (IOException | ClassNotFoundException e8) {
                com.pushpole.sdk.internal.log.f.q("CrashReporting: Error loading from storage", e8);
                return new ArrayList();
            }
        }

        private static void c(Context context, List<m> list) {
            try {
                FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput("unsent_requests", 0);
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStreamOpenFileOutput);
                objectOutputStream.writeObject(list);
                objectOutputStream.close();
                fileOutputStreamOpenFileOutput.close();
            } catch (IOException e8) {
                com.pushpole.sdk.internal.log.f.q("CrashReporting: Error saving to storage", e8);
            }
        }

        public final List<m> a() {
            ArrayList arrayList = new ArrayList();
            synchronized (this) {
                arrayList.addAll(this.f10918a);
            }
            return arrayList;
        }

        public final void d(m mVar) {
            synchronized (this) {
                g.h("Adding request - " + mVar.f10931h);
                if (!this.f10918a.contains(mVar)) {
                    this.f10918a.add(mVar);
                    c(i.f10920a.f10888a, this.f10918a);
                }
            }
        }

        public final void e(m mVar) {
            synchronized (this) {
                g.h("Removing request - " + mVar.f10931h);
                this.f10918a.remove(mVar);
                c(i.f10920a.f10888a, this.f10918a);
            }
        }
    }

    public static class i {

        /* renamed from: a, reason: collision with root package name */
        public static final g f10920a = new g(0);
    }

    public static class j implements Serializable {

        /* renamed from: h, reason: collision with root package name */
        private static final DateFormat f10921h;

        /* renamed from: g, reason: collision with root package name */
        public final Map<String, Object> f10922g;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            f10921h = simpleDateFormat;
        }

        public j() {
            HashMap map = new HashMap();
            this.f10922g = map;
            map.put("event_id", UUID.randomUUID().toString().replace("-", ""));
            map.put("platform", "java");
            a(System.currentTimeMillis());
        }

        public j(Throwable th, l lVar) {
            this();
            String message = th.getMessage();
            String str = i.f10920a.f10891d.f10901a;
            StackTraceElement[] stackTrace = th.getStackTrace();
            int length = stackTrace.length;
            int i8 = 0;
            while (true) {
                if (i8 >= length) {
                    break;
                }
                StackTraceElement stackTraceElement = stackTrace[i8];
                if (stackTraceElement.toString().contains(str)) {
                    message = stackTraceElement.toString();
                    break;
                }
                i8++;
            }
            c(th.getMessage()).f(message).b(lVar).d(th);
        }

        private static JSONObject e(StackTraceElement[] stackTraceElementArr) {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONArray jSONArray = new JSONArray();
                for (int length = stackTraceElementArr.length - 1; length >= 0; length--) {
                    StackTraceElement stackTraceElement = stackTraceElementArr[length];
                    JSONObject jSONObject2 = new JSONObject();
                    String methodName = stackTraceElement.getMethodName();
                    if (g.k(methodName)) {
                        jSONObject2.put("function", methodName);
                    }
                    String fileName = stackTraceElement.getFileName();
                    if (g.k(fileName)) {
                        jSONObject2.put("filename", fileName);
                    }
                    int lineNumber = stackTraceElement.getLineNumber();
                    if (!stackTraceElement.isNativeMethod() && lineNumber >= 0) {
                        jSONObject2.put("lineno", lineNumber);
                    }
                    String className = stackTraceElement.getClassName();
                    jSONObject2.put("module", className);
                    jSONObject2.put("in_app", !className.matches("^(java|android|com\\.android|com\\.google\\.android|dalvik\\.system)\\..*"));
                    jSONArray.put(jSONObject2);
                }
                jSONObject.put("frames", jSONArray);
            } catch (JSONException e8) {
                com.pushpole.sdk.internal.log.f.q("CrashReporting: Error serializing stack frames", e8);
            }
            return jSONObject;
        }

        public final j a(long j8) {
            this.f10922g.put("timestamp", f10921h.format(new Date(j8)));
            return this;
        }

        public final j b(l lVar) {
            this.f10922g.put("level", lVar.f10929f);
            return this;
        }

        public final j c(String str) {
            this.f10922g.put("message", str);
            return this;
        }

        public final j d(Throwable th) {
            JSONArray jSONArray = new JSONArray();
            while (th != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("type", th.getClass().getSimpleName());
                    jSONObject.put("value", th.getMessage());
                    jSONObject.put("module", th.getClass().getPackage().getName());
                    jSONObject.put("stacktrace", e(th.getStackTrace()));
                    jSONArray.put(jSONObject);
                } catch (JSONException e8) {
                    com.pushpole.sdk.internal.log.f.q("CrashReporting: Failed to build sentry report for ".concat(String.valueOf(th)), e8);
                }
                th = th.getCause();
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("values", jSONArray);
                this.f10922g.put("exception", jSONObject2);
            } catch (JSONException e9) {
                com.pushpole.sdk.internal.log.f.q("CrashReporting: Unable to attach exception to event ".concat(String.valueOf(jSONArray)), e9);
            }
            return this;
        }

        public final j f(String str) {
            this.f10922g.put("culprit", str);
            return this;
        }

        public final j g(String str) {
            this.f10922g.put("release", str);
            return this;
        }
    }

    public interface k {
        j a();
    }

    public enum l {
        FATAL("fatal"),
        ERROR("error"),
        WARNING("warning"),
        INFO("info"),
        DEBUG("debug");


        /* renamed from: f, reason: collision with root package name */
        final String f10929f;

        l(String str) {
            this.f10929f = str;
        }
    }

    public static class m implements Serializable {

        /* renamed from: g, reason: collision with root package name */
        public final String f10930g;

        /* renamed from: h, reason: collision with root package name */
        final UUID f10931h = UUID.randomUUID();

        public m(j jVar) {
            this.f10930g = new JSONObject(jVar.f10922g).toString();
        }

        public final boolean equals(Object obj) {
            return (obj instanceof m) && this.f10931h == ((m) obj).f10931h;
        }
    }

    static class n implements Thread.UncaughtExceptionHandler {

        /* renamed from: a, reason: collision with root package name */
        private final h f10932a;

        /* renamed from: b, reason: collision with root package name */
        private final Thread.UncaughtExceptionHandler f10933b;

        public n(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, h hVar) {
            this.f10933b = uncaughtExceptionHandler;
            this.f10932a = hVar;
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public final void uncaughtException(Thread thread, Throwable th) {
            g gVar = i.f10920a;
            j jVar = new j(th, l.FATAL);
            g.f(jVar, gVar.f10891d);
            jVar.f10922g.put("breadcrumbs", gVar.f10896i.a());
            k kVar = gVar.f10893f;
            if (kVar != null) {
                jVar = kVar.a();
            }
            if (jVar != null) {
                jVar.f10922g.put("contexts", gVar.f10894g);
                this.f10932a.d(new m(jVar));
            } else {
                com.pushpole.sdk.internal.log.f.q("CrashReporting: SentryEventBuilder in uncaughtException is null", new Object[0]);
            }
            this.f10933b.uncaughtException(thread, th);
        }
    }

    private g() {
        this.f10891d = e.f10900d;
        this.f10894g = new JSONObject();
        this.f10896i = new C0091g();
    }

    /* synthetic */ g(byte b8) {
        this();
    }

    private static Executor a() {
        return new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new ArrayBlockingQueue(50), new a(), new ThreadPoolExecutor.DiscardPolicy());
    }

    private static JSONObject b(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("family", Build.BRAND);
            jSONObject.put("model", Build.PRODUCT);
            jSONObject.put("model_id", Build.MODEL);
            String property = System.getProperty("os.arch");
            if (k(property)) {
                jSONObject.put("arch", property);
            }
            jSONObject.put("orientation", context.getResources().getConfiguration().orientation == 2 ? "landscape" : "portrait");
            Object systemService = context.getSystemService("window");
            if (systemService != null && (systemService instanceof WindowManager)) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
                jSONObject.put("screen_resolution", String.format("%sx%s", Integer.valueOf(Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels)), Integer.valueOf(Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels))));
            }
        } catch (Exception e8) {
            com.pushpole.sdk.internal.log.f.q("CrashReporting: Error reading device context", e8);
        }
        return jSONObject;
    }

    private static JSONObject c(Context context, e eVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("os", o());
            jSONObject.put("device", b(context));
            jSONObject.put("package", d(eVar));
        } catch (JSONException e8) {
            com.pushpole.sdk.internal.log.f.q("CrashReporting: Failed to build device contexts", e8);
        }
        return jSONObject;
    }

    private static JSONObject d(e eVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "package");
            jSONObject.put("name", eVar.f10901a);
            jSONObject.put("version_name", eVar.f10902b);
            jSONObject.put("version_code", Integer.toString(eVar.f10903c));
        } catch (JSONException e8) {
            com.pushpole.sdk.internal.log.f.q("CrashReporting: Error reading package context", e8);
        }
        return jSONObject;
    }

    public static void e(Context context, String str) {
        String str2;
        g gVar = i.f10920a;
        gVar.f10888a = context.getApplicationContext();
        Uri uri = Uri.parse(str);
        if (uri.getPort() >= 0) {
            str2 = ":" + uri.getPort();
        } else {
            str2 = "";
        }
        gVar.f10889b = uri.getScheme() + "://" + uri.getHost() + str2;
        gVar.f10890c = uri;
        gVar.f10891d = e.a(gVar.f10888a);
        gVar.f10892e = m(str);
        gVar.f10894g = c(gVar.f10888a, gVar.f10891d);
        gVar.f10895h = a();
        j();
    }

    public static void f(j jVar, e eVar) {
        if (jVar.f10922g.containsKey("release")) {
            return;
        }
        jVar.g(eVar.f10902b);
    }

    public static void g(m mVar) {
        g gVar = i.f10920a;
        if (gVar.n()) {
            gVar.f10895h.execute(gVar.i(mVar));
        } else {
            h.a.f10919a.d(mVar);
        }
    }

    public static void h(String str) {
        if (f10887j) {
            com.pushpole.sdk.internal.log.f.h("CrashReporting: ".concat(String.valueOf(str)), new Object[0]);
        }
    }

    private Runnable i(m mVar) {
        return new d(mVar);
    }

    private static void j() {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler != null) {
            h("current handler class=" + defaultUncaughtExceptionHandler.getClass().getName());
        }
        if (!(defaultUncaughtExceptionHandler instanceof n)) {
            Thread.setDefaultUncaughtExceptionHandler(new n(defaultUncaughtExceptionHandler, h.a.f10919a));
        }
        l();
    }

    static boolean k(String str) {
        return str != null && str.length() > 0;
    }

    private static void l() {
        List<m> listA = h.a.f10919a.a();
        h("Sending up " + listA.size() + " cached response(s)");
        Iterator<m> it = listA.iterator();
        while (it.hasNext()) {
            g(it.next());
        }
    }

    private static boolean m(String str) {
        try {
            String queryParameter = Uri.parse(str).getQueryParameter("verify_ssl");
            if (queryParameter != null) {
                if (Integer.parseInt(queryParameter) == 0) {
                    return false;
                }
            }
            return true;
        } catch (Exception e8) {
            com.pushpole.sdk.internal.log.f.q("CrashReporting: Could not parse verify_ssl correctly", e8);
            return true;
        }
    }

    private boolean n() {
        NetworkInfo activeNetworkInfo;
        return this.f10888a.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", this.f10888a.getPackageName()) == 0 && (activeNetworkInfo = ((ConnectivityManager) this.f10888a.getSystemService("connectivity")).getActiveNetworkInfo()) != null && activeNetworkInfo.isConnected();
    }

    private static JSONObject o() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "os");
            jSONObject.put("name", "Android");
            jSONObject.put("version", Build.VERSION.RELEASE);
            jSONObject.put("build", Integer.toString(Build.VERSION.SDK_INT));
            String property = System.getProperty("os.version");
            if (k(property)) {
                jSONObject.put("kernel_version", property);
            }
        } catch (Exception e8) {
            com.pushpole.sdk.internal.log.f.q("CrashReporting: Error reading OS context", e8);
        }
        return jSONObject;
    }
}
