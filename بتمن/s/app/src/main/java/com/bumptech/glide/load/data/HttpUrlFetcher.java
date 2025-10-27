package com.bumptech.glide.load.data;

import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.util.ContentLengthInputStream;
import com.bumptech.glide.util.LogTime;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* loaded from: classes.dex */
public class HttpUrlFetcher implements DataFetcher<InputStream> {

    /* renamed from: m, reason: collision with root package name */
    static final b f3400m = new a();

    /* renamed from: g, reason: collision with root package name */
    private final GlideUrl f3401g;

    /* renamed from: h, reason: collision with root package name */
    private final int f3402h;

    /* renamed from: i, reason: collision with root package name */
    private final b f3403i;

    /* renamed from: j, reason: collision with root package name */
    private HttpURLConnection f3404j;

    /* renamed from: k, reason: collision with root package name */
    private InputStream f3405k;

    /* renamed from: l, reason: collision with root package name */
    private volatile boolean f3406l;

    private static class a implements b {
        a() {
        }

        @Override // com.bumptech.glide.load.data.HttpUrlFetcher.b
        public HttpURLConnection a(URL url) throws IOException {
            return (HttpURLConnection) url.openConnection();
        }
    }

    interface b {
        HttpURLConnection a(URL url) throws IOException;
    }

    public HttpUrlFetcher(GlideUrl glideUrl, int i8) {
        this(glideUrl, i8, f3400m);
    }

    HttpUrlFetcher(GlideUrl glideUrl, int i8, b bVar) {
        this.f3401g = glideUrl;
        this.f3402h = i8;
        this.f3403i = bVar;
    }

    private HttpURLConnection c(URL url, Map<String, String> map) throws HttpException {
        try {
            HttpURLConnection httpURLConnectionA = this.f3403i.a(url);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                httpURLConnectionA.addRequestProperty(entry.getKey(), entry.getValue());
            }
            httpURLConnectionA.setConnectTimeout(this.f3402h);
            httpURLConnectionA.setReadTimeout(this.f3402h);
            httpURLConnectionA.setUseCaches(false);
            httpURLConnectionA.setDoInput(true);
            httpURLConnectionA.setInstanceFollowRedirects(false);
            return httpURLConnectionA;
        } catch (IOException e8) {
            throw new HttpException("URL.openConnection threw", 0, e8);
        }
    }

    private static int d(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException e8) {
            if (!Log.isLoggable("HttpUrlFetcher", 3)) {
                return -1;
            }
            Log.d("HttpUrlFetcher", "Failed to get a response code", e8);
            return -1;
        }
    }

    private InputStream g(HttpURLConnection httpURLConnection) throws HttpException {
        InputStream inputStream;
        try {
            if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                inputStream = ContentLengthInputStream.b(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
            } else {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection.getContentEncoding());
                }
                inputStream = httpURLConnection.getInputStream();
            }
            this.f3405k = inputStream;
            return this.f3405k;
        } catch (IOException e8) {
            throw new HttpException("Failed to obtain InputStream", d(httpURLConnection), e8);
        }
    }

    private static boolean h(int i8) {
        return i8 / 100 == 2;
    }

    private static boolean i(int i8) {
        return i8 / 100 == 3;
    }

    private InputStream j(URL url, int i8, URL url2, Map<String, String> map) throws HttpException {
        if (i8 >= 5) {
            throw new HttpException("Too many (> 5) redirects!", -1);
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new HttpException("In re-direct loop", -1);
                }
            } catch (URISyntaxException unused) {
            }
        }
        HttpURLConnection httpURLConnectionC = c(url, map);
        this.f3404j = httpURLConnectionC;
        try {
            httpURLConnectionC.connect();
            this.f3405k = this.f3404j.getInputStream();
            if (this.f3406l) {
                return null;
            }
            int iD = d(this.f3404j);
            if (h(iD)) {
                return g(this.f3404j);
            }
            if (!i(iD)) {
                if (iD == -1) {
                    throw new HttpException(iD);
                }
                try {
                    throw new HttpException(this.f3404j.getResponseMessage(), iD);
                } catch (IOException e8) {
                    throw new HttpException("Failed to get a response message", iD, e8);
                }
            }
            String headerField = this.f3404j.getHeaderField("Location");
            if (TextUtils.isEmpty(headerField)) {
                throw new HttpException("Received empty or null redirect url", iD);
            }
            try {
                URL url3 = new URL(url, headerField);
                b();
                return j(url3, i8 + 1, url, map);
            } catch (MalformedURLException e9) {
                throw new HttpException("Bad redirect url: " + headerField, iD, e9);
            }
        } catch (IOException e10) {
            throw new HttpException("Failed to connect or obtain data", d(this.f3404j), e10);
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void b() {
        InputStream inputStream = this.f3405k;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f3404j;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f3404j = null;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
        this.f3406l = true;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public DataSource e() {
        return DataSource.REMOTE;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void f(Priority priority, DataFetcher.DataCallback<? super InputStream> dataCallback) {
        StringBuilder sb;
        long jB = LogTime.b();
        try {
            try {
                dataCallback.d(j(this.f3401g.i(), 0, null, this.f3401g.e()));
            } catch (IOException e8) {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Failed to load data for url", e8);
                }
                dataCallback.c(e8);
                if (!Log.isLoggable("HttpUrlFetcher", 2)) {
                    return;
                } else {
                    sb = new StringBuilder();
                }
            }
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                sb = new StringBuilder();
                sb.append("Finished http url fetcher fetch in ");
                sb.append(LogTime.a(jB));
                Log.v("HttpUrlFetcher", sb.toString());
            }
        } catch (Throwable th) {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + LogTime.a(jB));
            }
            throw th;
        }
    }
}
