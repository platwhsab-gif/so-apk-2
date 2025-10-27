package com.bumptech.glide.load.model;

import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.util.Preconditions;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;

/* loaded from: classes.dex */
public class GlideUrl implements Key {

    /* renamed from: b, reason: collision with root package name */
    private final Headers f3759b;

    /* renamed from: c, reason: collision with root package name */
    private final URL f3760c;

    /* renamed from: d, reason: collision with root package name */
    private final String f3761d;

    /* renamed from: e, reason: collision with root package name */
    private String f3762e;

    /* renamed from: f, reason: collision with root package name */
    private URL f3763f;

    /* renamed from: g, reason: collision with root package name */
    private volatile byte[] f3764g;

    /* renamed from: h, reason: collision with root package name */
    private int f3765h;

    public GlideUrl(String str) {
        this(str, Headers.f3767b);
    }

    public GlideUrl(String str, Headers headers) {
        this.f3760c = null;
        this.f3761d = Preconditions.b(str);
        this.f3759b = (Headers) Preconditions.d(headers);
    }

    public GlideUrl(URL url) {
        this(url, Headers.f3767b);
    }

    public GlideUrl(URL url, Headers headers) {
        this.f3760c = (URL) Preconditions.d(url);
        this.f3761d = null;
        this.f3759b = (Headers) Preconditions.d(headers);
    }

    private byte[] d() {
        if (this.f3764g == null) {
            this.f3764g = c().getBytes(Key.f3377a);
        }
        return this.f3764g;
    }

    private String f() {
        if (TextUtils.isEmpty(this.f3762e)) {
            String string = this.f3761d;
            if (TextUtils.isEmpty(string)) {
                string = ((URL) Preconditions.d(this.f3760c)).toString();
            }
            this.f3762e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$");
        }
        return this.f3762e;
    }

    private URL g() throws MalformedURLException {
        if (this.f3763f == null) {
            this.f3763f = new URL(f());
        }
        return this.f3763f;
    }

    @Override // com.bumptech.glide.load.Key
    public void a(MessageDigest messageDigest) {
        messageDigest.update(d());
    }

    public String c() {
        String str = this.f3761d;
        return str != null ? str : ((URL) Preconditions.d(this.f3760c)).toString();
    }

    public Map<String, String> e() {
        return this.f3759b.a();
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (!(obj instanceof GlideUrl)) {
            return false;
        }
        GlideUrl glideUrl = (GlideUrl) obj;
        return c().equals(glideUrl.c()) && this.f3759b.equals(glideUrl.f3759b);
    }

    public String h() {
        return f();
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        if (this.f3765h == 0) {
            int iHashCode = c().hashCode();
            this.f3765h = iHashCode;
            this.f3765h = (iHashCode * 31) + this.f3759b.hashCode();
        }
        return this.f3765h;
    }

    public URL i() throws MalformedURLException {
        return g();
    }

    public String toString() {
        return c();
    }
}
