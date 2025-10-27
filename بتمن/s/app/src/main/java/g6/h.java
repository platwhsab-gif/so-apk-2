package g6;

import android.text.TextUtils;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

/* loaded from: classes.dex */
public class h implements p {

    /* renamed from: a, reason: collision with root package name */
    private final j6.c f11853a;

    /* renamed from: b, reason: collision with root package name */
    private final i6.b f11854b;

    /* renamed from: c, reason: collision with root package name */
    private q f11855c;

    /* renamed from: d, reason: collision with root package name */
    private HttpURLConnection f11856d;

    /* renamed from: e, reason: collision with root package name */
    private InputStream f11857e;

    public h(h hVar) {
        this.f11855c = hVar.f11855c;
        this.f11853a = hVar.f11853a;
        this.f11854b = hVar.f11854b;
    }

    public h(String str) {
        this(str, j6.d.a());
    }

    public h(String str, j6.c cVar) {
        this(str, cVar, new i6.a());
    }

    public h(String str, j6.c cVar, i6.b bVar) {
        this.f11853a = (j6.c) l.a(cVar);
        this.f11854b = (i6.b) l.a(bVar);
        q qVarB = cVar.b(str);
        this.f11855c = qVarB == null ? new q(str, -2147483648L, o.g(str)) : qVarB;
    }

    private long d(HttpURLConnection httpURLConnection) {
        String headerField = httpURLConnection.getHeaderField("Content-Length");
        if (headerField == null) {
            return -1L;
        }
        return Long.parseLong(headerField);
    }

    private long e(HttpURLConnection httpURLConnection, long j8, int i8) {
        long jD = d(httpURLConnection);
        return i8 == 200 ? jD : i8 == 206 ? jD + j8 : this.f11855c.f11876b;
    }

    private HttpURLConnection f(long j8, int i8) throws n, IOException {
        String str;
        HttpURLConnection httpURLConnection;
        boolean z8;
        String headerField = this.f11855c.f11875a;
        int i9 = 0;
        do {
            StringBuilder sb = new StringBuilder();
            sb.append("Open connection ");
            if (j8 > 0) {
                str = " with offset " + j8;
            } else {
                str = "";
            }
            sb.append(str);
            sb.append(" to ");
            sb.append(headerField);
            b6.b.d(sb.toString());
            httpURLConnection = (HttpURLConnection) new URL(headerField).openConnection();
            g(httpURLConnection, headerField);
            if (j8 > 0) {
                httpURLConnection.setRequestProperty("Range", "bytes=" + j8 + "-");
            }
            if (i8 > 0) {
                httpURLConnection.setConnectTimeout(i8);
                httpURLConnection.setReadTimeout(i8);
            }
            int responseCode = httpURLConnection.getResponseCode();
            z8 = responseCode == 301 || responseCode == 302 || responseCode == 303;
            if (z8) {
                headerField = httpURLConnection.getHeaderField("Location");
                i9++;
                httpURLConnection.disconnect();
            }
            if (i9 > 5) {
                throw new n("Too many redirects: " + i9);
            }
        } while (z8);
        return httpURLConnection;
    }

    private void g(HttpURLConnection httpURLConnection, String str) {
        for (Map.Entry<String, String> entry : this.f11854b.b(str).entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void h() throws java.lang.Throwable {
        /*
            r8 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Read content info from "
            r0.append(r1)
            g6.q r1 = r8.f11855c
            java.lang.String r1 = r1.f11875a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            b6.b.d(r0)
            r0 = 0
            r2 = 10000(0x2710, float:1.4013E-41)
            r3 = 0
            java.net.HttpURLConnection r0 = r8.f(r0, r2)     // Catch: java.lang.Throwable -> L66 java.io.IOException -> L69
            long r1 = r8.d(r0)     // Catch: java.lang.Throwable -> L5c java.io.IOException -> L61
            java.lang.String r4 = r0.getContentType()     // Catch: java.lang.Throwable -> L5c java.io.IOException -> L61
            java.io.InputStream r3 = r0.getInputStream()     // Catch: java.lang.Throwable -> L5c java.io.IOException -> L61
            g6.q r5 = new g6.q     // Catch: java.lang.Throwable -> L5c java.io.IOException -> L61
            g6.q r6 = r8.f11855c     // Catch: java.lang.Throwable -> L5c java.io.IOException -> L61
            java.lang.String r6 = r6.f11875a     // Catch: java.lang.Throwable -> L5c java.io.IOException -> L61
            r5.<init>(r6, r1, r4)     // Catch: java.lang.Throwable -> L5c java.io.IOException -> L61
            r8.f11855c = r5     // Catch: java.lang.Throwable -> L5c java.io.IOException -> L61
            j6.c r1 = r8.f11853a     // Catch: java.lang.Throwable -> L5c java.io.IOException -> L61
            java.lang.String r2 = r5.f11875a     // Catch: java.lang.Throwable -> L5c java.io.IOException -> L61
            r1.a(r2, r5)     // Catch: java.lang.Throwable -> L5c java.io.IOException -> L61
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5c java.io.IOException -> L61
            r1.<init>()     // Catch: java.lang.Throwable -> L5c java.io.IOException -> L61
            java.lang.String r2 = "Source info fetched: "
            r1.append(r2)     // Catch: java.lang.Throwable -> L5c java.io.IOException -> L61
            g6.q r2 = r8.f11855c     // Catch: java.lang.Throwable -> L5c java.io.IOException -> L61
            r1.append(r2)     // Catch: java.lang.Throwable -> L5c java.io.IOException -> L61
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L5c java.io.IOException -> L61
            b6.b.d(r1)     // Catch: java.lang.Throwable -> L5c java.io.IOException -> L61
            g6.o.c(r3)
            r0.disconnect()
            goto L8e
        L5c:
            r1 = move-exception
            r7 = r3
            r3 = r0
            r0 = r7
            goto L90
        L61:
            r1 = move-exception
            r7 = r3
            r3 = r0
            r0 = r7
            goto L6b
        L66:
            r1 = move-exception
            r0 = r3
            goto L90
        L69:
            r1 = move-exception
            r0 = r3
        L6b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8f
            r2.<init>()     // Catch: java.lang.Throwable -> L8f
            java.lang.String r4 = "Error fetching info from "
            r2.append(r4)     // Catch: java.lang.Throwable -> L8f
            g6.q r4 = r8.f11855c     // Catch: java.lang.Throwable -> L8f
            java.lang.String r4 = r4.f11875a     // Catch: java.lang.Throwable -> L8f
            r2.append(r4)     // Catch: java.lang.Throwable -> L8f
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L8f
            b6.b.p(r2)     // Catch: java.lang.Throwable -> L8f
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L8f
            g6.o.c(r0)
            if (r3 == 0) goto L8e
            r3.disconnect()
        L8e:
            return
        L8f:
            r1 = move-exception
        L90:
            g6.o.c(r0)
            if (r3 == 0) goto L98
            r3.disconnect()
        L98:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: g6.h.h():void");
    }

    @Override // g6.p
    public synchronized long a() {
        if (this.f11855c.f11876b == -2147483648L) {
            h();
        }
        return this.f11855c.f11876b;
    }

    @Override // g6.p
    public void b(long j8) throws n {
        try {
            HttpURLConnection httpURLConnectionF = f(j8, -1);
            this.f11856d = httpURLConnectionF;
            String contentType = httpURLConnectionF.getContentType();
            this.f11857e = new BufferedInputStream(this.f11856d.getInputStream(), 8192);
            HttpURLConnection httpURLConnection = this.f11856d;
            q qVar = new q(this.f11855c.f11875a, e(httpURLConnection, j8, httpURLConnection.getResponseCode()), contentType);
            this.f11855c = qVar;
            this.f11853a.a(qVar.f11875a, qVar);
        } catch (IOException e8) {
            throw new n("Error opening connection for " + this.f11855c.f11875a + " with offset " + j8, e8);
        }
    }

    @Override // g6.p
    public int c(byte[] bArr) throws n {
        InputStream inputStream = this.f11857e;
        if (inputStream == null) {
            throw new n("Error reading data from " + this.f11855c.f11875a + ": connection is absent!");
        }
        try {
            return inputStream.read(bArr, 0, bArr.length);
        } catch (InterruptedIOException e8) {
            throw new j("Reading source " + this.f11855c.f11875a + " is interrupted", e8);
        } catch (IOException e9) {
            throw new n("Error reading data from " + this.f11855c.f11875a, e9);
        }
    }

    @Override // g6.p
    public void close() {
        HttpURLConnection httpURLConnection = this.f11856d;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (ArrayIndexOutOfBoundsException e8) {
                b6.b.p("Error closing connection correctly. Should happen only on Android L. If anybody know how to fix it, please visit https://github.com/danikula/AndroidVideoCache/issues/88. Until good solution is not know, just ignore this issue :(");
                e8.printStackTrace();
            } catch (IllegalArgumentException e9) {
                e = e9;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me danikula@gmail.com or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e);
            } catch (NullPointerException e10) {
                e = e10;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me danikula@gmail.com or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e);
            }
        }
    }

    public synchronized String i() {
        if (TextUtils.isEmpty(this.f11855c.f11877c)) {
            h();
        }
        return this.f11855c.f11877c;
    }

    public String j() {
        return this.f11855c.f11875a;
    }

    public String toString() {
        return "HttpUrlSource{sourceInfo='" + this.f11855c + "}";
    }
}
