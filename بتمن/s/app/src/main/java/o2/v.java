package o2;

import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import o2.l;
import o2.v;

/* loaded from: classes.dex */
public class v extends g {

    /* renamed from: e, reason: collision with root package name */
    private final boolean f15332e;

    /* renamed from: f, reason: collision with root package name */
    private final int f15333f;

    /* renamed from: g, reason: collision with root package name */
    private final int f15334g;

    /* renamed from: h, reason: collision with root package name */
    private final String f15335h;

    /* renamed from: i, reason: collision with root package name */
    private final e0 f15336i;

    /* renamed from: j, reason: collision with root package name */
    private final e0 f15337j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f15338k;

    /* renamed from: l, reason: collision with root package name */
    private s2.k<String> f15339l;

    /* renamed from: m, reason: collision with root package name */
    private p f15340m;

    /* renamed from: n, reason: collision with root package name */
    private HttpURLConnection f15341n;

    /* renamed from: o, reason: collision with root package name */
    private InputStream f15342o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f15343p;

    /* renamed from: q, reason: collision with root package name */
    private int f15344q;

    /* renamed from: r, reason: collision with root package name */
    private long f15345r;

    /* renamed from: s, reason: collision with root package name */
    private long f15346s;

    public static final class b implements l.a {

        /* renamed from: b, reason: collision with root package name */
        private q0 f15348b;

        /* renamed from: c, reason: collision with root package name */
        private s2.k<String> f15349c;

        /* renamed from: d, reason: collision with root package name */
        private String f15350d;

        /* renamed from: g, reason: collision with root package name */
        private boolean f15353g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f15354h;

        /* renamed from: a, reason: collision with root package name */
        private final e0 f15347a = new e0();

        /* renamed from: e, reason: collision with root package name */
        private int f15351e = 8000;

        /* renamed from: f, reason: collision with root package name */
        private int f15352f = 8000;

        @Override // o2.l.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public v a() {
            v vVar = new v(this.f15350d, this.f15351e, this.f15352f, this.f15353g, this.f15347a, this.f15349c, this.f15354h);
            q0 q0Var = this.f15348b;
            if (q0Var != null) {
                vVar.c(q0Var);
            }
            return vVar;
        }

        public b c(boolean z8) {
            this.f15353g = z8;
            return this;
        }

        public final b d(Map<String, String> map) {
            this.f15347a.a(map);
            return this;
        }

        public b e(String str) {
            this.f15350d = str;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class c extends com.google.common.collect.l<String, List<String>> {

        /* renamed from: g, reason: collision with root package name */
        private final Map<String, List<String>> f15355g;

        public c(Map<String, List<String>> map) {
            this.f15355g = map;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean i(Map.Entry entry) {
            return entry.getKey() != null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean j(String str) {
            return str != null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.m
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map<String, List<String>> a() {
            return this.f15355g;
        }

        @Override // com.google.common.collect.l, java.util.Map
        public boolean containsKey(Object obj) {
            return obj != null && super.containsKey(obj);
        }

        @Override // java.util.Map
        public boolean containsValue(Object obj) {
            return super.c(obj);
        }

        @Override // com.google.common.collect.l, java.util.Map
        public Set<Map.Entry<String, List<String>>> entrySet() {
            return com.google.common.collect.p0.b(super.entrySet(), new s2.k() { // from class: o2.x
                @Override // s2.k
                public final boolean apply(Object obj) {
                    return v.c.i((Map.Entry) obj);
                }
            });
        }

        @Override // java.util.Map
        public boolean equals(Object obj) {
            return obj != null && super.d(obj);
        }

        @Override // com.google.common.collect.l, java.util.Map
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public List<String> get(Object obj) {
            if (obj == null) {
                return null;
            }
            return (List) super.get(obj);
        }

        @Override // java.util.Map
        public int hashCode() {
            return super.e();
        }

        @Override // com.google.common.collect.l, java.util.Map
        public boolean isEmpty() {
            if (super.isEmpty()) {
                return true;
            }
            return super.size() == 1 && super.containsKey(null);
        }

        @Override // com.google.common.collect.l, java.util.Map
        public Set<String> keySet() {
            return com.google.common.collect.p0.b(super.keySet(), new s2.k() { // from class: o2.w
                @Override // s2.k
                public final boolean apply(Object obj) {
                    return v.c.j((String) obj);
                }
            });
        }

        @Override // com.google.common.collect.l, java.util.Map
        public int size() {
            return super.size() - (super.containsKey(null) ? 1 : 0);
        }
    }

    private v(String str, int i8, int i9, boolean z8, e0 e0Var, s2.k<String> kVar, boolean z9) {
        super(true);
        this.f15335h = str;
        this.f15333f = i8;
        this.f15334g = i9;
        this.f15332e = z8;
        this.f15336i = e0Var;
        this.f15339l = kVar;
        this.f15337j = new e0();
        this.f15338k = z9;
    }

    private void A(long j8, p pVar) throws IOException {
        if (j8 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j8 > 0) {
            int i8 = ((InputStream) p2.m0.j(this.f15342o)).read(bArr, 0, (int) Math.min(j8, 4096));
            if (Thread.currentThread().isInterrupted()) {
                throw new b0(new InterruptedIOException(), pVar, 2000, 1);
            }
            if (i8 == -1) {
                throw new b0(pVar, 2008, 1);
            }
            j8 -= i8;
            o(i8);
        }
    }

    private void s() {
        HttpURLConnection httpURLConnection = this.f15341n;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e8) {
                p2.r.d("DefaultHttpDataSource", "Unexpected error while disconnecting", e8);
            }
            this.f15341n = null;
        }
    }

    private URL t(URL url, String str, p pVar) throws b0 {
        if (str == null) {
            throw new b0("Null location redirect", pVar, 2001, 1);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !"http".equals(protocol)) {
                throw new b0("Unsupported protocol redirect: " + protocol, pVar, 2001, 1);
            }
            if (this.f15332e || protocol.equals(url.getProtocol())) {
                return url2;
            }
            throw new b0("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", pVar, 2001, 1);
        } catch (MalformedURLException e8) {
            throw new b0(e8, pVar, 2001, 1);
        }
    }

    private static boolean u(HttpURLConnection httpURLConnection) {
        return "gzip".equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }

    private HttpURLConnection v(URL url, int i8, byte[] bArr, long j8, long j9, boolean z8, boolean z9, Map<String, String> map) throws IOException {
        HttpURLConnection httpURLConnectionY = y(url);
        httpURLConnectionY.setConnectTimeout(this.f15333f);
        httpURLConnectionY.setReadTimeout(this.f15334g);
        HashMap map2 = new HashMap();
        e0 e0Var = this.f15336i;
        if (e0Var != null) {
            map2.putAll(e0Var.b());
        }
        map2.putAll(this.f15337j.b());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnectionY.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String strA = f0.a(j8, j9);
        if (strA != null) {
            httpURLConnectionY.setRequestProperty("Range", strA);
        }
        String str = this.f15335h;
        if (str != null) {
            httpURLConnectionY.setRequestProperty("User-Agent", str);
        }
        httpURLConnectionY.setRequestProperty("Accept-Encoding", z8 ? "gzip" : "identity");
        httpURLConnectionY.setInstanceFollowRedirects(z9);
        httpURLConnectionY.setDoOutput(bArr != null);
        httpURLConnectionY.setRequestMethod(p.c(i8));
        if (bArr != null) {
            httpURLConnectionY.setFixedLengthStreamingMode(bArr.length);
            httpURLConnectionY.connect();
            OutputStream outputStream = httpURLConnectionY.getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
        } else {
            httpURLConnectionY.connect();
        }
        return httpURLConnectionY;
    }

    private HttpURLConnection w(p pVar) throws IOException {
        HttpURLConnection httpURLConnectionV;
        URL url = new URL(pVar.f15246a.toString());
        int i8 = pVar.f15248c;
        byte[] bArr = pVar.f15249d;
        long j8 = pVar.f15252g;
        long j9 = pVar.f15253h;
        boolean zD = pVar.d(1);
        if (!this.f15332e && !this.f15338k) {
            return v(url, i8, bArr, j8, j9, zD, true, pVar.f15250e);
        }
        URL urlT = url;
        int i9 = i8;
        byte[] bArr2 = bArr;
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            if (i10 > 20) {
                throw new b0(new NoRouteToHostException("Too many redirects: " + i11), pVar, 2001, 1);
            }
            int i12 = i9;
            long j10 = j8;
            URL url2 = urlT;
            long j11 = j9;
            httpURLConnectionV = v(urlT, i9, bArr2, j8, j9, zD, false, pVar.f15250e);
            int responseCode = httpURLConnectionV.getResponseCode();
            String headerField = httpURLConnectionV.getHeaderField("Location");
            if ((i12 == 1 || i12 == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                httpURLConnectionV.disconnect();
                urlT = t(url2, headerField, pVar);
                i9 = i12;
            } else {
                if (i12 != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    break;
                }
                httpURLConnectionV.disconnect();
                if (this.f15338k && responseCode == 302) {
                    i9 = i12;
                } else {
                    bArr2 = null;
                    i9 = 1;
                }
                urlT = t(url2, headerField, pVar);
            }
            i10 = i11;
            j8 = j10;
            j9 = j11;
        }
        return httpURLConnectionV;
    }

    private static void x(HttpURLConnection httpURLConnection, long j8) {
        int i8;
        if (httpURLConnection == null || (i8 = p2.m0.f15859a) < 19 || i8 > 20) {
            return;
        }
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            if (j8 == -1) {
                if (inputStream.read() == -1) {
                    return;
                }
            } else if (j8 <= 2048) {
                return;
            }
            String name = inputStream.getClass().getName();
            if ("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name) || "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(name)) {
                Method declaredMethod = ((Class) p2.a.e(inputStream.getClass().getSuperclass())).getDeclaredMethod("unexpectedEndOfInput", new Class[0]);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(inputStream, new Object[0]);
            }
        } catch (Exception unused) {
        }
    }

    private int z(byte[] bArr, int i8, int i9) throws IOException {
        if (i9 == 0) {
            return 0;
        }
        long j8 = this.f15345r;
        if (j8 != -1) {
            long j9 = j8 - this.f15346s;
            if (j9 == 0) {
                return -1;
            }
            i9 = (int) Math.min(i9, j9);
        }
        int i10 = ((InputStream) p2.m0.j(this.f15342o)).read(bArr, i8, i9);
        if (i10 == -1) {
            return -1;
        }
        this.f15346s += i10;
        o(i10);
        return i10;
    }

    @Override // o2.l
    public Uri U0() {
        HttpURLConnection httpURLConnection = this.f15341n;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // o2.l
    public void close() throws b0 {
        try {
            InputStream inputStream = this.f15342o;
            if (inputStream != null) {
                long j8 = this.f15345r;
                long j9 = -1;
                if (j8 != -1) {
                    j9 = j8 - this.f15346s;
                }
                x(this.f15341n, j9);
                try {
                    inputStream.close();
                } catch (IOException e8) {
                    throw new b0(e8, (p) p2.m0.j(this.f15340m), 2000, 3);
                }
            }
        } finally {
            this.f15342o = null;
            s();
            if (this.f15343p) {
                this.f15343p = false;
                p();
            }
        }
    }

    @Override // o2.g, o2.l
    public Map<String, List<String>> i() {
        HttpURLConnection httpURLConnection = this.f15341n;
        return httpURLConnection == null ? com.google.common.collect.r.j() : new c(httpURLConnection.getHeaderFields());
    }

    @Override // o2.l
    public long j(p pVar) throws b0 {
        byte[] bArrU0;
        this.f15340m = pVar;
        long j8 = 0;
        this.f15346s = 0L;
        this.f15345r = 0L;
        q(pVar);
        try {
            HttpURLConnection httpURLConnectionW = w(pVar);
            this.f15341n = httpURLConnectionW;
            this.f15344q = httpURLConnectionW.getResponseCode();
            String responseMessage = httpURLConnectionW.getResponseMessage();
            int i8 = this.f15344q;
            if (i8 < 200 || i8 > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionW.getHeaderFields();
                if (this.f15344q == 416) {
                    if (pVar.f15252g == f0.c(httpURLConnectionW.getHeaderField("Content-Range"))) {
                        this.f15343p = true;
                        r(pVar);
                        long j9 = pVar.f15253h;
                        if (j9 != -1) {
                            return j9;
                        }
                        return 0L;
                    }
                }
                InputStream errorStream = httpURLConnectionW.getErrorStream();
                try {
                    bArrU0 = errorStream != null ? p2.m0.U0(errorStream) : p2.m0.f15864f;
                } catch (IOException unused) {
                    bArrU0 = p2.m0.f15864f;
                }
                byte[] bArr = bArrU0;
                s();
                throw new d0(this.f15344q, responseMessage, this.f15344q == 416 ? new m(2008) : null, headerFields, pVar, bArr);
            }
            String contentType = httpURLConnectionW.getContentType();
            s2.k<String> kVar = this.f15339l;
            if (kVar != null && !kVar.apply(contentType)) {
                s();
                throw new c0(contentType, pVar);
            }
            if (this.f15344q == 200) {
                long j10 = pVar.f15252g;
                if (j10 != 0) {
                    j8 = j10;
                }
            }
            boolean zU = u(httpURLConnectionW);
            if (zU) {
                this.f15345r = pVar.f15253h;
            } else {
                long j11 = pVar.f15253h;
                if (j11 != -1) {
                    this.f15345r = j11;
                } else {
                    long jB = f0.b(httpURLConnectionW.getHeaderField("Content-Length"), httpURLConnectionW.getHeaderField("Content-Range"));
                    this.f15345r = jB != -1 ? jB - j8 : -1L;
                }
            }
            try {
                this.f15342o = httpURLConnectionW.getInputStream();
                if (zU) {
                    this.f15342o = new GZIPInputStream(this.f15342o);
                }
                this.f15343p = true;
                r(pVar);
                try {
                    A(j8, pVar);
                    return this.f15345r;
                } catch (IOException e8) {
                    s();
                    if (e8 instanceof b0) {
                        throw ((b0) e8);
                    }
                    throw new b0(e8, pVar, 2000, 1);
                }
            } catch (IOException e9) {
                s();
                throw new b0(e9, pVar, 2000, 1);
            }
        } catch (IOException e10) {
            s();
            throw b0.c(e10, pVar, 1);
        }
    }

    @Override // o2.i
    public int read(byte[] bArr, int i8, int i9) throws b0 {
        try {
            return z(bArr, i8, i9);
        } catch (IOException e8) {
            throw b0.c(e8, (p) p2.m0.j(this.f15340m), 2);
        }
    }

    HttpURLConnection y(URL url) throws IOException {
        return (HttpURLConnection) url.openConnection();
    }
}
