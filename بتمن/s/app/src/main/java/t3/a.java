package t3;

import com.pushpole.sdk.Constants;
import t3.h;

/* loaded from: classes.dex */
public final class a extends h {

    /* renamed from: c, reason: collision with root package name */
    public String f16514c;

    /* renamed from: d, reason: collision with root package name */
    public String f16515d;

    /* renamed from: e, reason: collision with root package name */
    public String f16516e;

    /* renamed from: f, reason: collision with root package name */
    public String f16517f;

    /* renamed from: g, reason: collision with root package name */
    public String f16518g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f16519h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f16520i;

    /* renamed from: j, reason: collision with root package name */
    public int f16521j;

    /* renamed from: t3.a$a, reason: collision with other inner class name */
    public static class C0199a extends i {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:44:0x008a A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static g4.j c(java.lang.String r8) throws java.lang.Throwable {
            /*
                g4.j r0 = new g4.j
                r0.<init>()
                r1 = 0
                r2 = 1
                r3 = 0
                java.net.URL r4 = new java.net.URL     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L60 java.io.IOException -> L73 java.net.MalformedURLException -> L93
                r4.<init>(r8)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L60 java.io.IOException -> L73 java.net.MalformedURLException -> L93
                java.net.URLConnection r8 = r4.openConnection()     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L60 java.io.IOException -> L73 java.net.MalformedURLException -> L93
                javax.net.ssl.HttpsURLConnection r8 = (javax.net.ssl.HttpsURLConnection) r8     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L60 java.io.IOException -> L73 java.net.MalformedURLException -> L93
                r8.connect()     // Catch: java.lang.Exception -> L58 java.io.IOException -> L5a java.net.MalformedURLException -> L5c java.lang.Throwable -> L86
                java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: java.lang.Exception -> L58 java.io.IOException -> L5a java.net.MalformedURLException -> L5c java.lang.Throwable -> L86
                java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch: java.lang.Exception -> L58 java.io.IOException -> L5a java.net.MalformedURLException -> L5c java.lang.Throwable -> L86
                java.io.InputStream r5 = r8.getInputStream()     // Catch: java.lang.Exception -> L58 java.io.IOException -> L5a java.net.MalformedURLException -> L5c java.lang.Throwable -> L86
                r4.<init>(r5)     // Catch: java.lang.Exception -> L58 java.io.IOException -> L5a java.net.MalformedURLException -> L5c java.lang.Throwable -> L86
                r3.<init>(r4)     // Catch: java.lang.Exception -> L58 java.io.IOException -> L5a java.net.MalformedURLException -> L5c java.lang.Throwable -> L86
                java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L58 java.io.IOException -> L5a java.net.MalformedURLException -> L5c java.lang.Throwable -> L86
                r4.<init>()     // Catch: java.lang.Exception -> L58 java.io.IOException -> L5a java.net.MalformedURLException -> L5c java.lang.Throwable -> L86
            L29:
                java.lang.String r5 = r3.readLine()     // Catch: java.lang.Exception -> L58 java.io.IOException -> L5a java.net.MalformedURLException -> L5c java.lang.Throwable -> L86
                if (r5 == 0) goto L44
                java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L58 java.io.IOException -> L5a java.net.MalformedURLException -> L5c java.lang.Throwable -> L86
                r6.<init>()     // Catch: java.lang.Exception -> L58 java.io.IOException -> L5a java.net.MalformedURLException -> L5c java.lang.Throwable -> L86
                r6.append(r5)     // Catch: java.lang.Exception -> L58 java.io.IOException -> L5a java.net.MalformedURLException -> L5c java.lang.Throwable -> L86
                java.lang.String r5 = "\n"
                r6.append(r5)     // Catch: java.lang.Exception -> L58 java.io.IOException -> L5a java.net.MalformedURLException -> L5c java.lang.Throwable -> L86
                java.lang.String r5 = r6.toString()     // Catch: java.lang.Exception -> L58 java.io.IOException -> L5a java.net.MalformedURLException -> L5c java.lang.Throwable -> L86
                r4.append(r5)     // Catch: java.lang.Exception -> L58 java.io.IOException -> L5a java.net.MalformedURLException -> L5c java.lang.Throwable -> L86
                goto L29
            L44:
                r3.close()     // Catch: java.lang.Exception -> L58 java.io.IOException -> L5a java.net.MalformedURLException -> L5c java.lang.Throwable -> L86
                java.lang.String r3 = r4.toString()     // Catch: java.lang.Exception -> L58 java.io.IOException -> L5a java.net.MalformedURLException -> L5c java.lang.Throwable -> L86
                g4.j r0 = g4.j.d(r3)     // Catch: java.lang.Exception -> L58 java.io.IOException -> L5a java.net.MalformedURLException -> L5c java.lang.Throwable -> L86
                r8.disconnect()     // Catch: java.lang.Exception -> L53
                goto L99
            L53:
                r8 = move-exception
                r8.printStackTrace()
                goto L99
            L58:
                r3 = move-exception
                goto L64
            L5a:
                r3 = move-exception
                goto L77
            L5c:
                r3 = r8
                goto L94
            L5e:
                r0 = move-exception
                goto L88
            L60:
                r8 = move-exception
                r7 = r3
                r3 = r8
                r8 = r7
            L64:
                java.lang.String r4 = "url problem: "
                java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L86
                r2[r1] = r3     // Catch: java.lang.Throwable -> L86
                com.pushpole.sdk.internal.log.f.q(r4, r2)     // Catch: java.lang.Throwable -> L86
                if (r8 == 0) goto L99
                r8.disconnect()     // Catch: java.lang.Exception -> L53
                goto L99
            L73:
                r8 = move-exception
                r7 = r3
                r3 = r8
                r8 = r7
            L77:
                java.lang.String r4 = "problem: "
                java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L86
                r2[r1] = r3     // Catch: java.lang.Throwable -> L86
                com.pushpole.sdk.internal.log.f.q(r4, r2)     // Catch: java.lang.Throwable -> L86
                if (r8 == 0) goto L99
                r8.disconnect()     // Catch: java.lang.Exception -> L53
                goto L99
            L86:
                r0 = move-exception
                r3 = r8
            L88:
                if (r3 == 0) goto L92
                r3.disconnect()     // Catch: java.lang.Exception -> L8e
                goto L92
            L8e:
                r8 = move-exception
                r8.printStackTrace()
            L92:
                throw r0
            L93:
            L94:
                if (r3 == 0) goto L99
                r3.disconnect()     // Catch: java.lang.Exception -> L53
            L99:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: t3.a.C0199a.c(java.lang.String):g4.j");
        }

        @Override // t3.i
        public final h a(g4.j jVar) throws Throwable {
            String strH = jVar.h(Constants.a("\u0087EJr\u0088\u0085\u007f"), "");
            a aVar = new a();
            if (strH != null && !strH.isEmpty()) {
                g4.j jVarC = c(strH);
                aVar.f16514c = jVarC.h(Constants.a("\u0083\u0085|\u0089tv\u008cr\u0080\u0086z"), null);
                aVar.f16515d = jVarC.h(Constants.a("\u0083\u0085|\u0089tv\u008cr\u0087|\u0087\u007fx"), null);
                aVar.f16516e = jVarC.h(Constants.a("|v\u0082\u0081"), "");
                aVar.f16519h = jVarC.k(Constants.a("\u0086{\u0082\u008art\u0081\u008c\u008at\u008c"), false);
                aVar.f16521j = jVarC.c(Constants.a("\u0089x\u0085\u0086|\u0082\u0081"), -1);
                aVar.f16517f = jVarC.h(Constants.a("\u0082~ru\u0087\u0081"), "");
                aVar.f16518g = jVarC.h(Constants.a("vt\u0081vx\u007fru\u0087\u0081"), "");
                aVar.f16520i = jVarC.k(Constants.a("\u0086x\u0087r\u0082yy"), false);
            }
            return aVar;
        }
    }

    @Override // t3.h
    public final h.a c() {
        return h.a.ASK_IMEI_PERMISSION;
    }
}
