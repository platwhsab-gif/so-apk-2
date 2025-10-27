package com.pushpole.sdk.internal.log;

import android.content.Context;
import android.util.Log;
import g4.o;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: e, reason: collision with root package name */
    private static f f10882e;

    /* renamed from: b, reason: collision with root package name */
    private boolean f10884b;

    /* renamed from: d, reason: collision with root package name */
    private boolean f10886d = false;

    /* renamed from: a, reason: collision with root package name */
    private Map<d, e> f10883a = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private e f10885c = e.ERROR;

    private f() {
    }

    private void A(String str, c cVar) {
        f(e.ERROR, cVar, str, new Object[0]);
    }

    private void B(String str, Object... objArr) {
        f(e.ERROR, null, str, objArr);
    }

    public static f a() {
        if (f10882e == null) {
            b(null);
        }
        return f10882e;
    }

    public static synchronized void b(Context context) {
        if (f10882e == null) {
            f10882e = new f();
        }
        if (!f10882e.f10886d && context != null) {
            try {
                a.a(context);
                a.d(Thread.getDefaultUncaughtExceptionHandler());
                String str = null;
                String strD = y3.b.e(context).d("user_sentry_report_dsn", null);
                if ((strD == null || strD.isEmpty()) && ((strD = y3.b.e(context).d("user_sentry_report_manifest_dsn", null)) == null || strD.isEmpty())) {
                    strD = i(context);
                }
                if (strD == null || strD.startsWith("http")) {
                    str = strD;
                }
                if (str != null) {
                    g.e(context, str);
                }
                a.f(context);
            } catch (Exception e8) {
                Log.e("PushPole", "Error occurred while initializing PushPole", e8);
            }
            f10882e.n(context);
            f10882e.f10886d = true;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051 A[Catch: all -> 0x0064, TryCatch #0 {, blocks: (B:3:0x0001, B:4:0x0012, B:27:0x0054, B:31:0x005f, B:28:0x0057, B:29:0x005a, B:30:0x005d, B:26:0x0051, B:6:0x0016, B:9:0x0020, B:12:0x002a, B:15:0x0034, B:18:0x003e), top: B:37:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized void e(com.pushpole.sdk.internal.log.d r7, java.lang.String r8) {
        /*
            r6 = this;
            monitor-enter(r6)
            java.lang.String r8 = r8.toLowerCase()     // Catch: java.lang.Throwable -> L64
            java.lang.String r8 = r8.trim()     // Catch: java.lang.Throwable -> L64
            r0 = -1
            int r1 = r8.hashCode()     // Catch: java.lang.Throwable -> L64
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            switch(r1) {
                case 3237038: goto L3e;
                case 95458899: goto L34;
                case 96784904: goto L2a;
                case 97203460: goto L20;
                case 1124446108: goto L16;
                default: goto L15;
            }     // Catch: java.lang.Throwable -> L64
        L15:
            goto L47
        L16:
            java.lang.String r1 = "warning"
            boolean r8 = r8.equals(r1)     // Catch: java.lang.Throwable -> L64
            if (r8 == 0) goto L47
            r0 = 4
            goto L47
        L20:
            java.lang.String r1 = "fatal"
            boolean r8 = r8.equals(r1)     // Catch: java.lang.Throwable -> L64
            if (r8 == 0) goto L47
            r0 = 2
            goto L47
        L2a:
            java.lang.String r1 = "error"
            boolean r8 = r8.equals(r1)     // Catch: java.lang.Throwable -> L64
            if (r8 == 0) goto L47
            r0 = 1
            goto L47
        L34:
            java.lang.String r1 = "debug"
            boolean r8 = r8.equals(r1)     // Catch: java.lang.Throwable -> L64
            if (r8 == 0) goto L47
            r0 = 0
            goto L47
        L3e:
            java.lang.String r1 = "info"
            boolean r8 = r8.equals(r1)     // Catch: java.lang.Throwable -> L64
            if (r8 == 0) goto L47
            r0 = 3
        L47:
            if (r0 == 0) goto L51
            if (r0 == r5) goto L5d
            if (r0 == r4) goto L5a
            if (r0 == r3) goto L57
            if (r0 == r2) goto L54
        L51:
            com.pushpole.sdk.internal.log.e r8 = com.pushpole.sdk.internal.log.e.DEBUG     // Catch: java.lang.Throwable -> L64
            goto L5f
        L54:
            com.pushpole.sdk.internal.log.e r8 = com.pushpole.sdk.internal.log.e.WARN     // Catch: java.lang.Throwable -> L64
            goto L5f
        L57:
            com.pushpole.sdk.internal.log.e r8 = com.pushpole.sdk.internal.log.e.INFO     // Catch: java.lang.Throwable -> L64
            goto L5f
        L5a:
            com.pushpole.sdk.internal.log.e r8 = com.pushpole.sdk.internal.log.e.FATAL     // Catch: java.lang.Throwable -> L64
            goto L5f
        L5d:
            com.pushpole.sdk.internal.log.e r8 = com.pushpole.sdk.internal.log.e.ERROR     // Catch: java.lang.Throwable -> L64
        L5f:
            r6.d(r7, r8)     // Catch: java.lang.Throwable -> L64
            monitor-exit(r6)
            return
        L64:
            r7 = move-exception
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pushpole.sdk.internal.log.f.e(com.pushpole.sdk.internal.log.d, java.lang.String):void");
    }

    private void f(e eVar, c cVar, String str, Object... objArr) {
        if (this.f10884b) {
            if (eVar == null || eVar.ordinal() >= this.f10885c.ordinal()) {
                b bVar = new b();
                bVar.f10867b = eVar;
                bVar.f10869d = str;
                bVar.f10870e = objArr;
                bVar.f10866a = cVar;
                bVar.f10872g = new Date().getTime();
                for (Object obj : objArr) {
                    if (obj instanceof Throwable) {
                        bVar.f10871f = (Throwable) obj;
                    }
                }
                r(bVar);
            }
        }
    }

    public static void g(String str, c cVar) {
        a().u(str, cVar);
    }

    public static void h(String str, Object... objArr) {
        a().v(str, objArr);
    }

    private static String i(Context context) {
        String string;
        try {
            string = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getString("com.pushpole.sdk.cr");
        } catch (Exception e8) {
            Log.e("PushPole", "Initializing Crash-Reporter failed.", e8);
            string = null;
        }
        if (string == null || string.isEmpty()) {
            return null;
        }
        String strC = o.c(string);
        y3.b.e(context).k("user_sentry_report_manifest_dsn", strC);
        return strC;
    }

    public static void l(String str, c cVar) {
        a().w(str, cVar);
    }

    public static void m(String str, Object... objArr) {
        a().x(str, objArr);
    }

    private synchronized void n(Context context) {
        JSONArray jSONArray;
        this.f10884b = true;
        StringBuilder sb = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getResources().openRawResource(context.getResources().getIdentifier("log_handlers", "raw", context.getPackageName())), "UTF-8"), 8);
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb.append(line);
                sb.append('\n');
            }
            String string = sb.toString();
            if (!string.isEmpty() && (jSONArray = new JSONObject(string).getJSONArray("logHandlers")) != null && jSONArray.length() > 0) {
                for (int i8 = 0; i8 < jSONArray.length(); i8++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i8);
                    String string2 = jSONObject.getString("logHandlerClass");
                    String string3 = jSONObject.getString("logLevel");
                    Object objNewInstance = Class.forName(string2).getConstructor(Context.class).newInstance(context);
                    if (objNewInstance instanceof d) {
                        e((d) objNewInstance, string3);
                    } else {
                        Log.e("PushPole", string2 + ", used in log_handlers.json as a handler, is not a subClass of LogHandler");
                    }
                }
            }
        } catch (FileNotFoundException e8) {
            e = e8;
            Log.e("PushPole", "Exception in readAndInitHandlers() ", e);
        } catch (UnsupportedEncodingException e9) {
            e = e9;
            Log.e("PushPole", "Exception in readAndInitHandlers() ", e);
        } catch (IOException e10) {
            Log.e("PushPole", "IOException in readAndInitHandlers() ", e10);
        } catch (ClassCastException e11) {
            e = e11;
            Log.e("PushPole", "Exception in readAndInitHandlers() ", e);
        } catch (ClassNotFoundException e12) {
            e = e12;
            Log.e("PushPole", "Exception in readAndInitHandlers() ", e);
        } catch (IllegalAccessException e13) {
            e = e13;
            Log.e("PushPole", "Exception in readAndInitHandlers() ", e);
        } catch (InstantiationException e14) {
            e = e14;
            Log.e("PushPole", "Exception in readAndInitHandlers() ", e);
        } catch (NoSuchMethodException e15) {
            e = e15;
            Log.e("PushPole", "Exception in readAndInitHandlers() ", e);
        } catch (InvocationTargetException e16) {
            e = e16;
            Log.e("PushPole", "Exception in readAndInitHandlers() ", e);
        } catch (JSONException e17) {
            e = e17;
            Log.e("PushPole", "Exception in readAndInitHandlers() ", e);
        }
    }

    public static void p(String str, c cVar) {
        a().y(str, cVar);
    }

    public static void q(String str, Object... objArr) {
        a().z(str, objArr);
    }

    private synchronized void r(b bVar) {
        if (this.f10884b) {
            for (d dVar : this.f10883a.keySet()) {
                e eVar = this.f10883a.get(dVar);
                if (eVar != null && eVar.ordinal() <= bVar.a().ordinal()) {
                    dVar.onLog(bVar);
                }
            }
        }
    }

    public static void s(String str, c cVar) {
        a().A(str, cVar);
    }

    public static void t(String str, Object... objArr) {
        a().B(str, objArr);
    }

    private void u(String str, c cVar) {
        f(e.DEBUG, cVar, str, new Object[0]);
    }

    private void v(String str, Object... objArr) {
        f(e.DEBUG, null, str, objArr);
    }

    private void w(String str, c cVar) {
        f(e.INFO, cVar, str, new Object[0]);
    }

    private void x(String str, Object... objArr) {
        f(e.INFO, null, str, objArr);
    }

    private void y(String str, c cVar) {
        f(e.WARN, cVar, str, new Object[0]);
    }

    private void z(String str, Object... objArr) {
        f(e.WARN, null, str, objArr);
    }

    public final void c(b bVar) {
        bVar.f10867b = e.WARN;
        r(bVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0011 A[Catch: all -> 0x001a, TryCatch #0 {, blocks: (B:4:0x0003, B:5:0x0005, B:7:0x0011, B:8:0x0013), top: B:14:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void d(com.pushpole.sdk.internal.log.d r3, com.pushpole.sdk.internal.log.e r4) {
        /*
            r2 = this;
            monitor-enter(r2)
            if (r4 != 0) goto L5
            com.pushpole.sdk.internal.log.e r4 = com.pushpole.sdk.internal.log.e.ERROR     // Catch: java.lang.Throwable -> L1a
        L5:
            int r0 = r4.ordinal()     // Catch: java.lang.Throwable -> L1a
            com.pushpole.sdk.internal.log.e r1 = r2.f10885c     // Catch: java.lang.Throwable -> L1a
            int r1 = r1.ordinal()     // Catch: java.lang.Throwable -> L1a
            if (r0 >= r1) goto L13
            r2.f10885c = r4     // Catch: java.lang.Throwable -> L1a
        L13:
            java.util.Map<com.pushpole.sdk.internal.log.d, com.pushpole.sdk.internal.log.e> r0 = r2.f10883a     // Catch: java.lang.Throwable -> L1a
            r0.put(r3, r4)     // Catch: java.lang.Throwable -> L1a
            monitor-exit(r2)
            return
        L1a:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pushpole.sdk.internal.log.f.d(com.pushpole.sdk.internal.log.d, com.pushpole.sdk.internal.log.e):void");
    }

    public final Set<d> j() {
        return this.f10883a.keySet();
    }

    public final void k(b bVar) {
        bVar.f10867b = e.ERROR;
        r(bVar);
    }

    public final void o(b bVar) {
        bVar.f10867b = e.FATAL;
        r(bVar);
    }
}
