package anywheresoftware.b4a.http;

import android.util.Log;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.collections.Map;
import anywheresoftware.b4a.objects.streams.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import org.apache.http.Header;
import org.apache.http.HttpHost;
import org.apache.http.HttpResponse;
import org.apache.http.ParseException;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.client.methods.HttpDelete;
import org.apache.http.client.methods.HttpEntityEnclosingRequestBase;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpHead;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpPut;
import org.apache.http.client.methods.HttpRequestBase;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.conn.ConnectionPoolTimeoutException;
import org.apache.http.conn.params.ConnManagerParams;
import org.apache.http.conn.params.ConnPerRoute;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.conn.scheme.PlainSocketFactory;
import org.apache.http.conn.scheme.Scheme;
import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.apache.http.entity.AbstractHttpEntity;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.entity.InputStreamEntity;
import org.apache.http.impl.auth.BasicScheme;
import org.apache.http.impl.auth.DigestScheme;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;
import org.apache.http.util.EntityUtils;

@BA.Version(1.36f)
@BA.ShortName("HttpClient")
/* loaded from: classes.dex */
public class HttpClientWrapper implements BA.CheckForReinitialize {
    private static final int maxConnectionToRoute = 5;

    @BA.Hide
    public DefaultHttpClient client;
    private String eventName;

    public static void LIBRARY_DOC() {
    }

    public void Initialize(String EventName) throws IOException {
        initializeShared(EventName, SSLSocketFactory.getSocketFactory());
    }

    private void initializeShared(String EventName, SSLSocketFactory ssl) {
        this.eventName = EventName.toLowerCase(BA.cul);
        SchemeRegistry schemeRegistry = new SchemeRegistry();
        schemeRegistry.register(new Scheme("http", PlainSocketFactory.getSocketFactory(), 80));
        schemeRegistry.register(new Scheme("https", ssl, 443));
        HttpParams params = new BasicHttpParams();
        ConnManagerParams.setMaxConnectionsPerRoute(params, new ConnPerRoute() { // from class: anywheresoftware.b4a.http.HttpClientWrapper.1
            @Override // org.apache.http.conn.params.ConnPerRoute
            public int getMaxForRoute(HttpRoute route) {
                return 5;
            }
        });
        ConnManagerParams.setTimeout(params, 100L);
        ThreadSafeClientConnManager cm = new ThreadSafeClientConnManager(params, schemeRegistry);
        this.client = new DefaultHttpClient(cm, params);
    }

    public void InitializeAcceptAll(String EventName) throws IllegalAccessException, NoSuchMethodException, NoSuchAlgorithmException, InstantiationException, SecurityException, KeyManagementException, IllegalArgumentException, InvocationTargetException {
        TrustManager[] tm = {new NaiveTrustManager(null)};
        SSLContext context = SSLContext.getInstance("TLS");
        context.init(new KeyManager[0], tm, new SecureRandom());
        Constructor<SSLSocketFactory> c = SSLSocketFactory.class.getConstructor(javax.net.ssl.SSLSocketFactory.class);
        SSLSocketFactory ssl = c.newInstance(context.getSocketFactory());
        ssl.setHostnameVerifier(SSLSocketFactory.ALLOW_ALL_HOSTNAME_VERIFIER);
        initializeShared(EventName, ssl);
    }

    @Override // anywheresoftware.b4a.BA.CheckForReinitialize
    public boolean IsInitialized() {
        return this.client != null;
    }

    public void SetHttpParameter(String Name, Object Value) {
        this.client.getParams().setParameter(Name, Value);
    }

    public void SetProxy(String Host, int Port, String Scheme) {
        HttpHost hh = new HttpHost(Host, Port, Scheme);
        this.client.getParams().setParameter("http.route.default-proxy", hh);
    }

    public void SetProxy2(String Host, int Port, String Scheme, String Username, String Password) {
        HttpHost hh = new HttpHost(Host, Port, Scheme);
        this.client.getCredentialsProvider().setCredentials(new AuthScope(Host, Port), new UsernamePasswordCredentials(Username, Password));
        this.client.getParams().setParameter("http.route.default-proxy", hh);
    }

    public boolean Execute(BA ba, HttpUriRequestWrapper HttpRequest, int TaskId) throws IOException {
        return ExecuteCredentials(ba, HttpRequest, TaskId, null, null);
    }

    public boolean ExecuteCredentials(BA ba, HttpUriRequestWrapper HttpRequest, int TaskId, String UserName, String Password) throws IOException {
        if (BA.isTaskRunning(this, TaskId)) {
            return false;
        }
        Runnable runnable = new ExecuteHelper(ba, HttpRequest, TaskId, UserName, Password);
        BA.submitRunnable(runnable, this, TaskId);
        return true;
    }

    class ExecuteHelper implements Runnable {
        private HttpUriRequestWrapper HttpRequest;
        private String Password;
        private int TaskId;
        private String UserName;
        private BA ba;

        public ExecuteHelper(BA ba, HttpUriRequestWrapper HttpRequest, int TaskId, String UserName, String Password) {
            this.ba = ba;
            this.HttpRequest = HttpRequest;
            this.TaskId = TaskId;
            this.UserName = UserName;
            this.Password = Password;
        }

        @Override // java.lang.Runnable
        public void run() {
            String reason;
            int statusCode;
            Object[] args;
            HttpResponse response = null;
            try {
                if ((this.HttpRequest.req instanceof HttpEntityEnclosingRequestBase) && this.UserName != null && this.UserName.length() > 0) {
                    HttpEntityEnclosingRequestBase base = (HttpEntityEnclosingRequestBase) this.HttpRequest.req;
                    if (base.getEntity() != null && !base.getEntity().isRepeatable()) {
                        UsernamePasswordCredentials credentials = new UsernamePasswordCredentials(this.UserName, this.Password);
                        BasicScheme scheme = new BasicScheme();
                        Header authorizationHeader = scheme.authenticate(credentials, this.HttpRequest.req);
                        this.HttpRequest.req.addHeader(authorizationHeader);
                    }
                }
                HttpResponse response2 = HttpClientWrapper.this.executeWithTimeout(this, this.HttpRequest.req, this.ba, this.TaskId);
                if (response2 != null) {
                    if (response2.getStatusLine().getStatusCode() == 401 && this.UserName != null && this.UserName.length() > 0) {
                        boolean basic = false;
                        boolean digest = false;
                        Header challenge = null;
                        for (Header h : response2.getHeaders("WWW-Authenticate")) {
                            String v = h.getValue().toLowerCase(BA.cul);
                            if (v.contains("basic")) {
                                basic = true;
                            } else if (v.contains("digest")) {
                                digest = true;
                                challenge = h;
                            }
                        }
                        UsernamePasswordCredentials credentials2 = new UsernamePasswordCredentials(this.UserName, this.Password);
                        if (response2.getEntity() != null) {
                            response2.getEntity().consumeContent();
                        }
                        if (digest) {
                            DigestScheme ds = new DigestScheme();
                            ds.processChallenge(challenge);
                            this.HttpRequest.req.addHeader(ds.authenticate(credentials2, this.HttpRequest.req));
                            response2 = HttpClientWrapper.this.executeWithTimeout(this, this.HttpRequest.req, this.ba, this.TaskId);
                            if (response2 == null) {
                                return;
                            }
                        } else if (basic) {
                            BasicScheme scheme2 = new BasicScheme();
                            Header authorizationHeader2 = scheme2.authenticate(credentials2, this.HttpRequest.req);
                            this.HttpRequest.req.addHeader(authorizationHeader2);
                            response2 = HttpClientWrapper.this.executeWithTimeout(this, this.HttpRequest.req, this.ba, this.TaskId);
                            if (response2 == null) {
                                return;
                            }
                        }
                    }
                    if (response2.getStatusLine().getStatusCode() / 100 != 2) {
                        throw new Exception();
                    }
                    HttpResponeWrapper res = new HttpResponeWrapper();
                    res.innerInitialize(HttpClientWrapper.this);
                    res.response = response2;
                    this.ba.raiseEventFromDifferentThread(HttpClientWrapper.this.client, HttpClientWrapper.this, this.TaskId, String.valueOf(HttpClientWrapper.this.eventName) + "_responsesuccess", true, new Object[]{res, Integer.valueOf(this.TaskId)});
                }
            } catch (Exception e) {
                if (0 != 0) {
                    reason = response.getStatusLine().getReasonPhrase();
                    statusCode = response.getStatusLine().getStatusCode();
                } else {
                    e.printStackTrace();
                    reason = e.toString();
                    statusCode = -1;
                }
                Method m = this.ba.htSubs.get(String.valueOf(HttpClientWrapper.this.eventName) + "_responseerror");
                boolean shouldClose = true;
                if (m != null) {
                    if (m.getParameterTypes().length == 4 || BA.shellMode) {
                        HttpResponeWrapper res2 = null;
                        if (0 != 0) {
                            res2 = new HttpResponeWrapper();
                            res2.innerInitialize(HttpClientWrapper.this);
                            res2.response = null;
                            try {
                                response.setEntity(new ByteArrayEntity(EntityUtils.toByteArray(response.getEntity())));
                            } catch (Exception ee) {
                                ee.printStackTrace();
                            }
                        }
                        args = new Object[]{res2, reason, Integer.valueOf(statusCode), Integer.valueOf(this.TaskId)};
                    } else {
                        args = new Object[]{reason, Integer.valueOf(statusCode), Integer.valueOf(this.TaskId)};
                    }
                    shouldClose = false;
                    this.ba.raiseEventFromDifferentThread(HttpClientWrapper.this.client, HttpClientWrapper.this, this.TaskId, String.valueOf(HttpClientWrapper.this.eventName) + "_responseerror", false, args);
                }
                if (shouldClose && 0 != 0 && response.getEntity() != null) {
                    try {
                        response.getEntity().consumeContent();
                    } catch (IOException e1) {
                        Log.w("B4A", e1);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HttpResponse executeWithTimeout(final Runnable handler, HttpUriRequest req, BA ba, final int TaskId) throws IOException {
        try {
            return this.client.execute(req);
        } catch (ConnectionPoolTimeoutException e) {
            BA.handler.postDelayed(new Runnable() { // from class: anywheresoftware.b4a.http.HttpClientWrapper.2
                @Override // java.lang.Runnable
                public void run() {
                    BA.submitRunnable(handler, HttpClientWrapper.this, TaskId);
                }
            }, 2000L);
            return null;
        }
    }

    @BA.ShortName("HttpRequest")
    public static class HttpUriRequestWrapper {
        private boolean POST;
        private AbstractHttpEntity entity;

        @BA.Hide
        public HttpRequestBase req;

        public void InitializeGet(String URL) {
            this.req = new HttpGet(URL);
            this.POST = false;
            sharedInit();
        }

        public void InitializeHead(String URL) {
            this.req = new HttpHead(URL);
            this.POST = false;
            sharedInit();
        }

        public void InitializeDelete(String URL) {
            this.req = new HttpDelete(URL);
            this.POST = false;
            sharedInit();
        }

        public void InitializePost(String URL, InputStream InputStream, int Length) {
            HttpPost post = new HttpPost(URL);
            this.req = post;
            this.entity = new InputStreamEntity(InputStream, Length);
            post.setEntity(this.entity);
            this.entity.setContentType("application/x-www-form-urlencoded");
            this.POST = true;
            sharedInit();
        }

        public void InitializePut(String URL, InputStream InputStream, int Length) {
            HttpPut post = new HttpPut(URL);
            this.req = post;
            this.entity = new InputStreamEntity(InputStream, Length);
            post.setEntity(this.entity);
            this.entity.setContentType("application/x-www-form-urlencoded");
            this.POST = true;
            sharedInit();
        }

        public void InitializePost2(String URL, byte[] Data) {
            HttpPost post = new HttpPost(URL);
            this.req = post;
            this.entity = new ByteArrayEntity(Data);
            post.setEntity(this.entity);
            this.entity.setContentType("application/x-www-form-urlencoded");
            this.POST = true;
            sharedInit();
        }

        public void InitializePut2(String URL, byte[] Data) {
            HttpPut post = new HttpPut(URL);
            this.req = post;
            this.entity = new ByteArrayEntity(Data);
            post.setEntity(this.entity);
            this.entity.setContentType("application/x-www-form-urlencoded");
            this.POST = true;
            sharedInit();
        }

        private void sharedInit() {
            setTimeout(30000);
        }

        public void SetContentType(String ContentType) {
            if (!this.POST) {
                throw new RuntimeException("Only Post / Put requests support this method.");
            }
            this.entity.setContentType(ContentType);
        }

        public void SetContentEncoding(String Encoding) {
            if (!this.POST) {
                throw new RuntimeException("Only Post / Put requests support this method.");
            }
            this.entity.setContentEncoding(Encoding);
        }

        public void setTimeout(int Timeout) {
            HttpConnectionParams.setConnectionTimeout(this.req.getParams(), Timeout);
            HttpConnectionParams.setSoTimeout(this.req.getParams(), Timeout);
        }

        public void SetHeader(String Name, String Value) {
            this.req.setHeader(Name, Value);
        }

        public void RemoveHeaders(String Name) {
            this.req.removeHeaders(Name);
        }
    }

    @BA.ShortName("HttpResponse")
    public static class HttpResponeWrapper {
        private HttpClientWrapper parent;
        private HttpResponse response;

        /* JADX INFO: Access modifiers changed from: private */
        public void innerInitialize(HttpClientWrapper parent) {
            this.parent = parent;
        }

        public File.InputStreamWrapper GetInputStream() throws IllegalStateException, IOException {
            File.InputStreamWrapper isw = new File.InputStreamWrapper();
            isw.setObject(this.response.getEntity().getContent());
            return isw;
        }

        public String GetString(String DefaultCharset) throws ParseException, IOException {
            return this.response.getEntity() == null ? "" : EntityUtils.toString(this.response.getEntity(), DefaultCharset);
        }

        public Map GetHeaders() {
            return convertHeaders(this.response.getAllHeaders());
        }

        static Map convertHeaders(Header[] headers) {
            Map m = new Map();
            m.Initialize();
            for (Header h : headers) {
                List<Object> l = (List) m.Get(h.getName());
                if (l == null) {
                    anywheresoftware.b4a.objects.collections.List ll = new anywheresoftware.b4a.objects.collections.List();
                    ll.Initialize();
                    l = ll.getObject();
                    m.Put(h.getName(), l);
                }
                l.add(h.getValue());
            }
            return m;
        }

        public String getContentType() {
            return this.response.getEntity().getContentType().getValue();
        }

        public void Release() throws IOException {
            if (this.response != null && this.response.getEntity() != null) {
                this.response.getEntity().consumeContent();
            }
        }

        public String getContentEncoding() {
            return this.response.getEntity().getContentEncoding().getValue();
        }

        public long getContentLength() {
            return this.response.getEntity().getContentLength();
        }

        public int getStatusCode() {
            return this.response.getStatusLine().getStatusCode();
        }

        public boolean GetAsynchronously(final BA ba, final String EventName, final OutputStream Output, final boolean CloseOutput, final int TaskId) throws IOException {
            if (BA.isTaskRunning(this.parent, TaskId)) {
                Release();
                return false;
            }
            Runnable runnable = new Runnable() { // from class: anywheresoftware.b4a.http.HttpClientWrapper.HttpResponeWrapper.1
                /* JADX WARN: Removed duplicated region for block: B:17:0x00cf A[Catch: IOException -> 0x00dd, TRY_ENTER, TRY_LEAVE, TryCatch #2 {IOException -> 0x00dd, blocks: (B:8:0x0061, B:10:0x006f, B:17:0x00cf), top: B:28:0x0061 }] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public void run() {
                    /*
                        r14 = this;
                        r13 = 2
                        r12 = 0
                        r11 = 1
                        r7 = 0
                        anywheresoftware.b4a.http.HttpClientWrapper$HttpResponeWrapper r0 = anywheresoftware.b4a.http.HttpClientWrapper.HttpResponeWrapper.this     // Catch: java.io.IOException -> L7f
                        org.apache.http.HttpResponse r0 = anywheresoftware.b4a.http.HttpClientWrapper.HttpResponeWrapper.access$2(r0)     // Catch: java.io.IOException -> L7f
                        org.apache.http.HttpEntity r0 = r0.getEntity()     // Catch: java.io.IOException -> L7f
                        java.io.OutputStream r1 = r2     // Catch: java.io.IOException -> L7f
                        r0.writeTo(r1)     // Catch: java.io.IOException -> L7f
                        boolean r0 = r3     // Catch: java.io.IOException -> L7f
                        if (r0 == 0) goto L1c
                        java.io.OutputStream r0 = r2     // Catch: java.io.IOException -> L7f
                        r0.close()     // Catch: java.io.IOException -> L7f
                    L1c:
                        anywheresoftware.b4a.BA r0 = r4     // Catch: java.io.IOException -> L7f
                        anywheresoftware.b4a.http.HttpClientWrapper$HttpResponeWrapper r1 = anywheresoftware.b4a.http.HttpClientWrapper.HttpResponeWrapper.this     // Catch: java.io.IOException -> L7f
                        org.apache.http.HttpResponse r1 = anywheresoftware.b4a.http.HttpClientWrapper.HttpResponeWrapper.access$2(r1)     // Catch: java.io.IOException -> L7f
                        anywheresoftware.b4a.http.HttpClientWrapper$HttpResponeWrapper r2 = anywheresoftware.b4a.http.HttpClientWrapper.HttpResponeWrapper.this     // Catch: java.io.IOException -> L7f
                        anywheresoftware.b4a.http.HttpClientWrapper r2 = anywheresoftware.b4a.http.HttpClientWrapper.HttpResponeWrapper.access$3(r2)     // Catch: java.io.IOException -> L7f
                        int r3 = r5     // Catch: java.io.IOException -> L7f
                        java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L7f
                        java.lang.String r5 = r6     // Catch: java.io.IOException -> L7f
                        java.util.Locale r6 = anywheresoftware.b4a.BA.cul     // Catch: java.io.IOException -> L7f
                        java.lang.String r5 = r5.toLowerCase(r6)     // Catch: java.io.IOException -> L7f
                        java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch: java.io.IOException -> L7f
                        r4.<init>(r5)     // Catch: java.io.IOException -> L7f
                        java.lang.String r5 = "_streamfinish"
                        java.lang.StringBuilder r4 = r4.append(r5)     // Catch: java.io.IOException -> L7f
                        java.lang.String r4 = r4.toString()     // Catch: java.io.IOException -> L7f
                        r5 = 1
                        r6 = 2
                        java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: java.io.IOException -> L7f
                        r9 = 0
                        r10 = 1
                        java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)     // Catch: java.io.IOException -> L7f
                        r6[r9] = r10     // Catch: java.io.IOException -> L7f
                        r9 = 1
                        int r10 = r5     // Catch: java.io.IOException -> L7f
                        java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch: java.io.IOException -> L7f
                        r6[r9] = r10     // Catch: java.io.IOException -> L7f
                        r0.raiseEventFromDifferentThread(r1, r2, r3, r4, r5, r6)     // Catch: java.io.IOException -> L7f
                    L5f:
                        if (r7 == 0) goto Lcf
                        anywheresoftware.b4a.http.HttpClientWrapper$HttpResponeWrapper r0 = anywheresoftware.b4a.http.HttpClientWrapper.HttpResponeWrapper.this     // Catch: java.io.IOException -> Ldd
                        org.apache.http.HttpResponse r0 = anywheresoftware.b4a.http.HttpClientWrapper.HttpResponeWrapper.access$2(r0)     // Catch: java.io.IOException -> Ldd
                        org.apache.http.HttpEntity r0 = r0.getEntity()     // Catch: java.io.IOException -> Ldd
                        boolean r0 = r0 instanceof org.apache.http.conn.ConnectionReleaseTrigger     // Catch: java.io.IOException -> Ldd
                        if (r0 == 0) goto Lcf
                        anywheresoftware.b4a.http.HttpClientWrapper$HttpResponeWrapper r0 = anywheresoftware.b4a.http.HttpClientWrapper.HttpResponeWrapper.this     // Catch: java.io.IOException -> Ldd
                        org.apache.http.HttpResponse r0 = anywheresoftware.b4a.http.HttpClientWrapper.HttpResponeWrapper.access$2(r0)     // Catch: java.io.IOException -> Ldd
                        org.apache.http.HttpEntity r0 = r0.getEntity()     // Catch: java.io.IOException -> Ldd
                        org.apache.http.conn.ConnectionReleaseTrigger r0 = (org.apache.http.conn.ConnectionReleaseTrigger) r0     // Catch: java.io.IOException -> Ldd
                        r0.abortConnection()     // Catch: java.io.IOException -> Ldd
                    L7e:
                        return
                    L7f:
                        r8 = move-exception
                        r7 = 1
                        anywheresoftware.b4a.BA r0 = r4
                        r0.setLastException(r8)
                        boolean r0 = r3
                        if (r0 == 0) goto L8f
                        java.io.OutputStream r0 = r2     // Catch: java.io.IOException -> Le4
                        r0.close()     // Catch: java.io.IOException -> Le4
                    L8f:
                        anywheresoftware.b4a.BA r0 = r4
                        anywheresoftware.b4a.http.HttpClientWrapper$HttpResponeWrapper r1 = anywheresoftware.b4a.http.HttpClientWrapper.HttpResponeWrapper.this
                        org.apache.http.HttpResponse r1 = anywheresoftware.b4a.http.HttpClientWrapper.HttpResponeWrapper.access$2(r1)
                        anywheresoftware.b4a.http.HttpClientWrapper$HttpResponeWrapper r2 = anywheresoftware.b4a.http.HttpClientWrapper.HttpResponeWrapper.this
                        anywheresoftware.b4a.http.HttpClientWrapper r2 = anywheresoftware.b4a.http.HttpClientWrapper.HttpResponeWrapper.access$3(r2)
                        int r3 = r5
                        java.lang.StringBuilder r4 = new java.lang.StringBuilder
                        java.lang.String r5 = r6
                        java.util.Locale r6 = anywheresoftware.b4a.BA.cul
                        java.lang.String r5 = r5.toLowerCase(r6)
                        java.lang.String r5 = java.lang.String.valueOf(r5)
                        r4.<init>(r5)
                        java.lang.String r5 = "_streamfinish"
                        java.lang.StringBuilder r4 = r4.append(r5)
                        java.lang.String r4 = r4.toString()
                        java.lang.Object[] r6 = new java.lang.Object[r13]
                        java.lang.Boolean r5 = java.lang.Boolean.valueOf(r12)
                        r6[r12] = r5
                        int r5 = r5
                        java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                        r6[r11] = r5
                        r5 = r11
                        r0.raiseEventFromDifferentThread(r1, r2, r3, r4, r5, r6)
                        goto L5f
                    Lcf:
                        anywheresoftware.b4a.http.HttpClientWrapper$HttpResponeWrapper r0 = anywheresoftware.b4a.http.HttpClientWrapper.HttpResponeWrapper.this     // Catch: java.io.IOException -> Ldd
                        org.apache.http.HttpResponse r0 = anywheresoftware.b4a.http.HttpClientWrapper.HttpResponeWrapper.access$2(r0)     // Catch: java.io.IOException -> Ldd
                        org.apache.http.HttpEntity r0 = r0.getEntity()     // Catch: java.io.IOException -> Ldd
                        r0.consumeContent()     // Catch: java.io.IOException -> Ldd
                        goto L7e
                    Ldd:
                        r8 = move-exception
                        java.lang.String r0 = "B4A"
                        android.util.Log.w(r0, r8)
                        goto L7e
                    Le4:
                        r0 = move-exception
                        goto L8f
                    */
                    throw new UnsupportedOperationException("Method not decompiled: anywheresoftware.b4a.http.HttpClientWrapper.HttpResponeWrapper.AnonymousClass1.run():void");
                }
            };
            BA.submitRunnable(runnable, this.parent, TaskId);
            return true;
        }
    }

    private static class NaiveTrustManager implements X509TrustManager {
        private NaiveTrustManager() {
        }

        /* synthetic */ NaiveTrustManager(NaiveTrustManager naiveTrustManager) {
            this();
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] cert, String authType) throws CertificateException {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] cert, String authType) throws CertificateException {
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return null;
        }
    }
}
