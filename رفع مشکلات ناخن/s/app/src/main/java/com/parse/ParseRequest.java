package com.parse;

import android.content.Context;
import android.net.SSLCertificateSocketFactory;
import android.net.SSLSessionCache;
import android.net.http.AndroidHttpClient;
import com.parse.Task;
import java.io.IOException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.http.HttpEntity;
import org.apache.http.HttpHost;
import org.apache.http.HttpResponse;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.client.params.HttpClientParams;
import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.conn.params.ConnManagerParams;
import org.apache.http.conn.params.ConnPerRouteBean;
import org.apache.http.conn.scheme.PlainSocketFactory;
import org.apache.http.conn.scheme.Scheme;
import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;
import org.apache.http.params.HttpProtocolParams;

/* loaded from: classes.dex */
abstract class ParseRequest<Response, Result> {
    protected static final int DEFAULT_MAX_RETRIES = 4;
    private static final int SOCKET_OPERATION_TIMEOUT = 10000;
    private static final String USER_AGENT = "Parse Android SDK";
    private HttpClient client;
    private AtomicReference<Task<Result>.TaskCompletionSource> currentTask;
    protected int maxRetries;
    protected int method;
    private HttpUriRequest request;
    protected String url;
    private static final int CPU_COUNT = Runtime.getRuntime().availableProcessors();
    private static final int CORE_POOL_SIZE = (CPU_COUNT * 2) + 1;
    private static final int MAX_POOL_SIZE = ((CPU_COUNT * 2) * 2) + 1;
    private static final long KEEP_ALIVE_TIME = 1;
    private static final int MAX_QUEUE_SIZE = 128;
    static final ExecutorService NETWORK_EXECUTOR = newThreadPoolExecutor(CORE_POOL_SIZE, MAX_POOL_SIZE, KEEP_ALIVE_TIME, TimeUnit.SECONDS, new LinkedBlockingQueue(MAX_QUEUE_SIZE));
    private static HttpClient defaultClient = newHttpClient(null);
    private static long defaultInitialRetryDelay = 1000;

    public interface Method {
        public static final int GET = 0;
        public static final int POST = 1;
    }

    protected abstract Response onResponse(HttpResponse httpResponse, ProgressCallback progressCallback) throws ParseException, IOException;

    private static ThreadPoolExecutor newThreadPoolExecutor(int corePoolSize, int maxPoolSize, long keepAliveTime, TimeUnit timeUnit, BlockingQueue<Runnable> workQueue) {
        ThreadPoolExecutor executor = new ThreadPoolExecutor(corePoolSize, maxPoolSize, keepAliveTime, timeUnit, workQueue);
        Executors.allowCoreThreadTimeout(executor, true);
        return executor;
    }

    public static void setDefaultClient(HttpClient client) {
        defaultClient = client;
    }

    public static HttpClient getDefaultClient() {
        return defaultClient;
    }

    public static void setDefaultInitialRetryDelay(long delay) {
        defaultInitialRetryDelay = delay;
    }

    public static long getDefaultInitialRetryDelay() {
        return defaultInitialRetryDelay;
    }

    public static void initialize(Context context) {
        if (defaultClient != null) {
            if (defaultClient instanceof AndroidHttpClient) {
                ((AndroidHttpClient) defaultClient).close();
            } else {
                defaultClient.getConnectionManager().shutdown();
            }
            defaultClient = null;
        }
        defaultClient = newHttpClient(context);
    }

    private static HttpClient newHttpClient(Context context) throws NumberFormatException {
        HttpParams params = new BasicHttpParams();
        HttpConnectionParams.setStaleCheckingEnabled(params, false);
        HttpConnectionParams.setConnectionTimeout(params, SOCKET_OPERATION_TIMEOUT);
        HttpConnectionParams.setSoTimeout(params, SOCKET_OPERATION_TIMEOUT);
        HttpConnectionParams.setSocketBufferSize(params, 8192);
        HttpClientParams.setRedirecting(params, false);
        SSLSessionCache sessionCache = context == null ? null : new SSLSessionCache(context);
        HttpProtocolParams.setUserAgent(params, USER_AGENT);
        SchemeRegistry schemeRegistry = new SchemeRegistry();
        schemeRegistry.register(new Scheme("http", PlainSocketFactory.getSocketFactory(), 80));
        schemeRegistry.register(new Scheme("https", SSLCertificateSocketFactory.getHttpSocketFactory(SOCKET_OPERATION_TIMEOUT, sessionCache), 443));
        ConnManagerParams.setMaxConnectionsPerRoute(params, new ConnPerRouteBean(20));
        ConnManagerParams.setMaxTotalConnections(params, 20);
        String host = System.getProperty("http.proxyHost");
        String portString = System.getProperty("http.proxyPort");
        if (host != null && host.length() != 0 && portString != null && portString.length() != 0) {
            int port = Integer.parseInt(portString);
            HttpHost proxy = new HttpHost(host, port, "http");
            params.setParameter("http.route.default-proxy", proxy);
        }
        ClientConnectionManager manager = new ThreadSafeClientConnManager(params, schemeRegistry);
        return new DefaultHttpClient(manager, params);
    }

    public ParseRequest(String url) {
        this(0, url);
    }

    public ParseRequest(int method, String url) {
        this.maxRetries = 4;
        this.currentTask = new AtomicReference<>();
        this.client = defaultClient;
        this.method = method;
        this.url = url;
    }

    public void setClient(HttpClient client) {
        this.client = client;
    }

    public void setMethod(int method) {
        this.method = method;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setMaxRetries(int max) {
        this.maxRetries = max;
    }

    protected Task<Void> onPreExecute(Task<Void> task) {
        return null;
    }

    protected HttpEntity newEntity() {
        return null;
    }

    protected HttpUriRequest newRequest() throws ParseException {
        HttpUriRequest request;
        if (this.method == 0) {
            request = new HttpGet(this.url);
        } else if (this.method == 1) {
            String hostHeader = null;
            if (this.url.contains(".s3.amazonaws.com")) {
                Pattern s3UrlPattern = Pattern.compile("^https://([a-zA-Z0-9.]*\\.s3\\.amazonaws\\.com)/?.*");
                Matcher s3UrlMatcher = s3UrlPattern.matcher(this.url);
                if (s3UrlMatcher.matches()) {
                    String hostname = s3UrlMatcher.group(1);
                    this.url = this.url.replace(hostname, "s3.amazonaws.com");
                    hostHeader = hostname;
                }
            }
            HttpPost post = new HttpPost(this.url);
            post.setEntity(newEntity());
            if (hostHeader != null) {
                post.addHeader("Host", hostHeader);
            }
            request = post;
        } else {
            throw new IllegalStateException("Invalid method " + this.method);
        }
        AndroidHttpClient.modifyRequestToAcceptGzipResponse(request);
        return request;
    }

    protected Task<Result> onPostExecute(Task<Response> task) throws ParseException {
        return (Task<Result>) task.cast();
    }

    private Task<Response> sendOneRequestAsync(final ProgressCallback progressCallback) {
        return this.currentTask.get().getTask().isCancelled() ? Task.cancelled() : Task.call(new Callable<Response>() { // from class: com.parse.ParseRequest.1
            @Override // java.util.concurrent.Callable
            public Response call() throws Exception {
                try {
                    return (Response) ParseRequest.this.onResponse(ParseRequest.this.client.execute(ParseRequest.this.request), progressCallback);
                } catch (ClientProtocolException e) {
                    throw ParseRequest.this.connectionFailed("bad protocol", e);
                } catch (IOException e2) {
                    throw ParseRequest.this.connectionFailed("i/o failure", e2);
                }
            }
        }, ParseCommand.NETWORK_EXECUTOR);
    }

    public Task<Result> executeAsync() {
        return executeAsync(null);
    }

    public Task<Result> executeAsync(final ProgressCallback progressCallback) {
        final Task<Result>.TaskCompletionSource tcs = Task.create();
        this.currentTask.set(tcs);
        Task.forResult(null).continueWithTask(new Continuation<Void, Task<Void>>() { // from class: com.parse.ParseRequest.5
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.parse.Continuation
            public Task<Void> then(Task<Void> task) throws Exception {
                return ParseRequest.this.onPreExecute(task);
            }
        }).onSuccessTask(new Continuation<Void, Task<Response>>() { // from class: com.parse.ParseRequest.4
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.parse.Continuation
            public Task<Response> then(Task<Void> task) throws Exception {
                long delay = ParseRequest.defaultInitialRetryDelay + ((long) (ParseRequest.defaultInitialRetryDelay * Math.random()));
                if (ParseRequest.this.request == null) {
                    ParseRequest.this.request = ParseRequest.this.newRequest();
                }
                return ParseRequest.this.executeAsync(0, delay, progressCallback);
            }
        }).onSuccessTask(new Continuation<Response, Task<Result>>() { // from class: com.parse.ParseRequest.3
            @Override // com.parse.Continuation
            public Task<Result> then(Task<Response> task) throws Exception {
                return ParseRequest.this.onPostExecute(task);
            }
        }).continueWithTask(new Continuation<Result, Task<Void>>() { // from class: com.parse.ParseRequest.2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.parse.Continuation
            public Task<Void> then(Task<Result> task) throws Exception {
                if (task.isCancelled()) {
                    tcs.trySetCancelled();
                    return null;
                }
                if (task.isFaulted()) {
                    tcs.trySetError(task.getError());
                    return null;
                }
                tcs.trySetResult(task.getResult());
                return null;
            }
        });
        return tcs.getTask();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Task<Response> executeAsync(final int i, final long j, final ProgressCallback progressCallback) {
        return (Task<Response>) sendOneRequestAsync(progressCallback).continueWithTask(new Continuation<Response, Task<Response>>() { // from class: com.parse.ParseRequest.6
            @Override // com.parse.Continuation
            public Task<Response> then(Task<Response> task) throws Exception {
                if (task.isFaulted() && (task.getError() instanceof ParseException)) {
                    if (((Task.TaskCompletionSource) ParseRequest.this.currentTask.get()).getTask().isCancelled()) {
                        return Task.cancelled();
                    }
                    if (i >= ParseRequest.this.maxRetries) {
                        if (!ParseRequest.this.request.isAborted()) {
                            Parse.logI("com.parse.ParseRequest", "Request failed. Giving up.");
                            return task;
                        }
                        return task;
                    }
                    Parse.logI("com.parse.ParseRequest", "Request failed. Waiting " + j + " milliseconds before attempt #" + (i + 1));
                    final Task<Response>.TaskCompletionSource retryTask = Task.create();
                    Parse.getScheduledExecutor().schedule(new Runnable() { // from class: com.parse.ParseRequest.6.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ParseRequest.this.executeAsync(i + 1, j * 2, progressCallback).continueWithTask(new Continuation<Response, Task<Void>>() { // from class: com.parse.ParseRequest.6.1.1
                                /* JADX WARN: Can't rename method to resolve collision */
                                @Override // com.parse.Continuation
                                public Task<Void> then(Task<Response> task2) throws Exception {
                                    if (task2.isCancelled()) {
                                        retryTask.setCancelled();
                                        return null;
                                    }
                                    if (task2.isFaulted()) {
                                        retryTask.setError(task2.getError());
                                        return null;
                                    }
                                    retryTask.setResult(task2.getResult());
                                    return null;
                                }
                            });
                        }
                    }, j, TimeUnit.MILLISECONDS);
                    return retryTask.getTask();
                }
                return task;
            }
        });
    }

    public void cancel() throws UnsupportedOperationException {
        Task<Result>.TaskCompletionSource curr = this.currentTask.get();
        if (curr != null) {
            curr.trySetCancelled();
        }
        if (this.request != null) {
            this.request.abort();
        }
    }

    protected ParseException connectionFailed(String message, Exception e) {
        return new ParseException(100, message + ": " + e.getClass().getName() + ": " + e.getMessage());
    }
}
